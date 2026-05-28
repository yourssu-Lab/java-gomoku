import type { GameState, Player } from '../types/game';

interface GameInfoProps {
  gameState: GameState | null;
  currentPlayer: Player;
  onPlayerChange: (player: Player) => void;
}

export function GameInfo({ gameState, currentPlayer, onPlayerChange }: GameInfoProps) {
  if (!gameState) {
    return null;
  }

  const getStatusText = () => {
    if (gameState.status === 'COMPLETED' && gameState.winner) {
      const winnerName = gameState.winner === 'BLACK' ? '흑돌(BLACK)' : '백돌(WHITE)';
      return `🎉 대국 종료! ${winnerName} 승리`;
    }
    if (gameState.status === 'DRAW') {
      return '🤝 무승부로 대국이 종료되었습니다.';
    }
    const turnName = gameState.currentTurn === 'BLACK' ? '흑돌(BLACK)' : '백돌(WHITE)';
    return `${turnName} 차례`;
  };

  const getStatusColor = () => {
    if (gameState.status === 'COMPLETED') {
      return 'text-emerald-400 font-extrabold';
    }
    if (gameState.status === 'DRAW') {
      return 'text-amber-400 font-extrabold';
    }
    return 'text-indigo-400 font-bold';
  };

  return (
    <div className="bg-slate-800/80 backdrop-blur-md rounded-2xl shadow-xl p-6 border border-slate-700/60 text-slate-200 space-y-5">
      <h3 className="text-lg font-bold text-white border-b border-slate-700/50 pb-2">대국 정보</h3>
      
      <div className="space-y-3 font-medium">
        <div className="flex items-center justify-between text-sm">
          <span className="text-slate-400">대국 ID</span>
          <span className="font-mono text-indigo-300 font-bold px-2 py-0.5 bg-slate-900 border border-slate-700/50 rounded-md">
            #{gameState.gameId}
          </span>
        </div>

        <div className="flex items-center justify-between text-sm">
          <span className="text-slate-400">보드 크기</span>
          <span className="text-slate-100 font-semibold">{gameState.boardSize} × {gameState.boardSize}</span>
        </div>

        <div className="flex items-center justify-between text-sm">
          <span className="text-slate-400">진행 상황</span>
          <span className={`${getStatusColor()}`}>
            {getStatusText()}
          </span>
        </div>

        <div className="flex items-center justify-between text-sm">
          <span className="text-slate-400">놓인 돌 개수</span>
          <span className="text-slate-100 font-bold">{gameState.stones.length} 수</span>
        </div>
      </div>

      <div className="border-t border-slate-700/50 pt-4">
        <label className="block text-xs font-semibold text-slate-400 uppercase tracking-wider mb-2.5">
          내 플레이 돌 색상 설정
        </label>
        <div className="flex gap-2">
          <button
            onClick={() => onPlayerChange('BLACK')}
            className={`flex-1 py-2 px-3 rounded-xl font-bold transition-all border flex items-center justify-center gap-1.5 cursor-pointer ${
              currentPlayer === 'BLACK'
                ? 'bg-black text-white border-neutral-600 shadow-lg shadow-black/30'
                : 'bg-slate-900/60 text-slate-400 border-slate-800 hover:text-slate-300 hover:bg-slate-900'
            }`}
          >
            <span className="text-[10px]">⚫</span> BLACK
          </button>
          <button
            onClick={() => onPlayerChange('WHITE')}
            className={`flex-1 py-2 px-3 rounded-xl font-bold transition-all border flex items-center justify-center gap-1.5 cursor-pointer ${
              currentPlayer === 'WHITE'
                ? 'bg-white text-slate-950 border-neutral-300 shadow-lg shadow-white/10'
                : 'bg-slate-900/60 text-slate-400 border-slate-800 hover:text-slate-300 hover:bg-slate-900'
            }`}
          >
            <span className="text-[10px]">⚪</span> WHITE
          </button>
        </div>
      </div>
    </div>
  );
}
