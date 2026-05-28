import type {
  GameState,
  GomokuResponseDto,
  Player,
  Position,
  Stone
} from '../types/game';
import { getBackendUrl } from '../config/settings';

// 백엔드 coordinates (row, col 0~14) -> 프론트 Position (column 'A'~'O', row 1~15)
function convertBoardToStones(board: (Player | null)[][]): Stone[] {
  const stones: Stone[] = [];
  for (let r = 0; r < board.length; r++) {
    for (let c = 0; c < board[r].length; c++) {
      const player = board[r][c];
      if (player) {
        stones.push({
          position: {
            column: String.fromCharCode('A'.charCodeAt(0) + c),
            row: r + 1,
          },
          player,
        });
      }
    }
  }
  return stones;
}

function mapResponseToGameState(gameId: string, res: GomokuResponseDto): GameState {
  const stones = convertBoardToStones(res.board);
  const status = res.isFinished ? 'COMPLETED' : (stones.length === 225 ? 'DRAW' : 'IN_PROGRESS');
  return {
    gameId,
    boardSize: 15, // 백엔드는 15x15 고정
    currentTurn: res.nextTurn,
    status,
    winner: res.isFinished ? res.nextTurn : undefined,
    stones,
  };
}

class ApiClient {
  private getBaseUrl(): string {
    return getBackendUrl();
  }

  private async request<T>(
    endpoint: string,
    options: RequestInit = {}
  ): Promise<T> {
    const response = await fetch(`${this.getBaseUrl()}${endpoint}`, {
      ...options,
      headers: {
        'Content-Type': 'application/json',
        ...options.headers,
      },
    });

    if (!response.ok) {
      let errorMessage = `HTTP error! status: ${response.status}`;
      try {
        const errorData = await response.json();
        errorMessage = errorData.error || errorMessage;
      } catch (e) {
        try {
          const errorText = await response.text();
          if (errorText) errorMessage = errorText;
        } catch (_) {}
      }
      throw new Error(errorMessage);
    }

    const text = await response.text();
    try {
      return JSON.parse(text) as T;
    } catch (e) {
      return text as unknown as T;
    }
  }

  async createGame(): Promise<GameState> {
    const id = await this.request<number>('/start', {
      method: 'POST',
    });
    
    return {
      gameId: String(id),
      boardSize: 15,
      currentTurn: 'BLACK',
      status: 'IN_PROGRESS',
      stones: [],
    };
  }

  async getGameStatus(gameId: string): Promise<GameState> {
    const res = await this.request<GomokuResponseDto>(`/status/${gameId}`);
    return mapResponseToGameState(gameId, res);
  }

  async placeStone(
    gameId: string,
    player: Player,
    position: Position
  ): Promise<GameState> {
    const x = position.row - 1;
    const y = position.column.charCodeAt(0) - 'A'.charCodeAt(0);

    const res = await this.request<GomokuResponseDto>('/place', {
      method: 'POST',
      body: JSON.stringify({
        id: Number(gameId),
        x,
        y,
        turn: player,
      }),
    });

    return mapResponseToGameState(gameId, res);
  }
}

export const apiClient = new ApiClient();
