import { useState, useEffect, useRef } from 'react';
import { Board } from './components/Board';
import { GameInfo } from './components/GameInfo';
import { Settings } from './components/Settings';
import { apiClient } from './services/api';
import type { GameState, Player, Position } from './types/game';

function App() {
  const [gameState, setGameState] = useState<GameState | null>(null);
  const [currentPlayer, setCurrentPlayer] = useState<Player>('BLACK');
  const [joinGameId, setJoinGameId] = useState<string>('');
  const [error, setError] = useState<string>('');
  const [loading, setLoading] = useState(false);
  const [success, setSuccess] = useState<string>('');
  const [showSettings, setShowSettings] = useState(false);

  // 리액트 타이머 클로저 문제 예방을 위한 레퍼런스 유지
  const gameStateRef = useRef<GameState | null>(null);
  useEffect(() => {
    gameStateRef.current = gameState;
  }, [gameState]);

  const showMessage = (message: string, type: 'error' | 'success') => {
    if (type === 'error') {
      setError(message);
      setTimeout(() => setError(''), 5000);
    } else {
      setSuccess(message);
      setTimeout(() => setSuccess(''), 3000);
    }
  };

  const createNewGame = async () => {
    try {
      setLoading(true);
      setError('');
      const newGame = await apiClient.createGame();
      setGameState(newGame);
      setCurrentPlayer('BLACK'); // 생성한 사람은 흑(BLACK)으로 시작
      showMessage('새로운 오목 방이 개설되었습니다!', 'success');
    } catch (err) {
      showMessage(err instanceof Error ? err.message : '게임방 개설에 실패했습니다.', 'error');
    } finally {
      setLoading(false);
    }
  };

  const joinExistingGame = async () => {
    const trimmedId = joinGameId.trim();
    if (!trimmedId || isNaN(Number(trimmedId))) {
      showMessage('올바른 숫자 형식의 Game ID를 입력해주세요.', 'error');
      return;
    }
    try {
      setLoading(true);
      setError('');
      const joinedGame = await apiClient.getGameStatus(trimmedId);
      setGameState(joinedGame);
      setCurrentPlayer('WHITE'); // 참여한 사람은 백(WHITE)으로 지정
      showMessage(`게임방 #${trimmedId}에 참여했습니다!`, 'success');
    } catch (err) {
      showMessage(err instanceof Error ? err.message : '방에 입장하지 못했습니다. ID를 확인해주세요.', 'error');
    } finally {
      setLoading(false);
    }
  };

  const refreshGameState = async (silent = false) => {
    const currentGameState = gameStateRef.current;
    if (!currentGameState) return;
    try {
      if (!silent) setLoading(true);
      const updatedGame = await apiClient.getGameStatus(currentGameState.gameId);
      setGameState(updatedGame);
      if (!silent) showMessage('보드 상태를 최신화했습니다.', 'success');
    } catch (err) {
      if (!silent) {
        showMessage(err instanceof Error ? err.message : '보드 갱신 실패', 'error');
      }
    } finally {
      if (!silent) setLoading(false);
    }
  };

  // 실시간 Polling 갱신
  useEffect(() => {
    if (!gameState || gameState.status !== 'IN_PROGRESS') return;

    // 상대방이 돌을 놓으면 내 화면에 실시간으로 반영되도록 1.2초마다 백그라운드 갱신
    const timer = setInterval(async () => {
      const currentGameState = gameStateRef.current;
      if (!currentGameState || currentGameState.status !== 'IN_PROGRESS') {
        clearInterval(timer);
        return;
      }
      try {
        const updatedGame = await apiClient.getGameStatus(currentGameState.gameId);
        setGameState(updatedGame);
      } catch (err) {
        console.error('Polling 갱신 실패:', err);
      }
    }, 1200);

    return () => clearInterval(timer);
  }, [gameState?.gameId, gameState?.status]);

  const handleCellClick = async (position: Position) => {
    if (!gameState || gameState.status !== 'IN_PROGRESS') return;

    // 본인 차례 검증
    if (gameState.currentTurn !== currentPlayer) {
      showMessage('상대방의 차례입니다! 기다려주세요.', 'error');
      return;
    }

    try {
      setLoading(true);
      setError('');
      const updatedGame = await apiClient.placeStone(
        gameState.gameId,
        currentPlayer,
        position
      );
      setGameState(updatedGame);
      showMessage(`${position.column}${position.row}에 착수했습니다.`, 'success');
    } catch (err) {
      showMessage(err instanceof Error ? err.message : '착수 오류가 발생했습니다.', 'error');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="min-h-screen bg-gradient-to-br from-slate-900 via-slate-800 to-indigo-950 py-8 px-4 text-slate-100 flex flex-col items-center justify-start">
      <div className="max-w-6xl w-full mx-auto">
        
        {/* Header */}
        <header className="flex items-center justify-between mb-10 pb-6 border-b border-slate-700/50">
          <div className="flex items-center gap-3">
            <span className="text-3xl">⚫⚪</span>
            <h1 className="text-3xl font-extrabold bg-gradient-to-r from-blue-400 to-indigo-300 bg-clip-text text-transparent">
              GOMOKU MULTIPLAYER
            </h1>
          </div>
          <button
            onClick={() => setShowSettings(true)}
            className="bg-slate-800/80 hover:bg-slate-700/90 text-slate-200 px-4 py-2 rounded-xl shadow-lg border border-slate-700 hover:border-slate-500 font-semibold transition-all flex items-center gap-2"
          >
            <svg className="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M10.325 4.317c.426-1.756 2.924-1.756 3.35 0a1.724 1.724 0 002.573 1.066c1.543-.94 3.31.826 2.37 2.37a1.724 1.724 0 001.065 2.572c1.756.426 1.756 2.924 0 3.35a1.724 1.724 0 00-1.066 2.573c.94 1.543-.826 3.31-2.37 2.37a1.724 1.724 0 00-2.572 1.065c-.426 1.756-2.924 1.756-3.35 0a1.724 1.724 0 00-2.573-1.066c-1.543.94-3.31-.826-2.37-2.37a1.724 1.724 0 00-1.065-2.572c-1.756-.426-1.756-2.924 0-3.35a1.724 1.724 0 001.066-2.573c-.94-1.543.826-3.31 2.37-2.37.996.608 2.296.07 2.572-1.065z" />
              <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M15 12a3 3 0 11-6 0 3 3 0 016 0z" />
            </svg>
            설정
          </button>
        </header>

        {/* Alerts */}
        <div className="w-full max-w-xl mx-auto mb-6">
          {error && (
            <div className="p-4 bg-red-950/80 border border-red-500/50 text-red-200 rounded-xl flex items-center gap-3 animate-pulse shadow-lg">
              <span className="text-xl">⚠️</span>
              <p className="text-sm font-medium">{error}</p>
            </div>
          )}
          {success && (
            <div className="p-4 bg-green-950/80 border border-green-500/50 text-green-200 rounded-xl flex items-center gap-3 shadow-lg">
              <span className="text-xl">✅</span>
              <p className="text-sm font-medium">{success}</p>
            </div>
          )}
        </div>

        {/* Game Lobby (방 생성 / 참가) */}
        {!gameState && (
          <div className="grid md:grid-cols-2 gap-8 max-w-4xl mx-auto mt-10">
            {/* Create Room */}
            <div className="bg-slate-800/50 backdrop-blur-md rounded-2xl p-8 border border-slate-700/50 flex flex-col justify-between shadow-2xl hover:border-slate-600 transition-all">
              <div>
                <h2 className="text-2xl font-bold text-white mb-2">새로운 오목 대국 개설</h2>
                <p className="text-slate-400 text-sm mb-6 leading-relaxed">
                  직접 새로운 대국을 시작하여 오목 방을 개설합니다. 생성된 방의 Game ID를 상대방에게 전달하여 입장하도록 하세요.
                </p>
              </div>
              <button
                onClick={createNewGame}
                disabled={loading}
                className="w-full bg-indigo-600 hover:bg-indigo-500 text-white font-bold py-3.5 px-6 rounded-xl transition-all shadow-lg hover:shadow-indigo-500/20 disabled:opacity-50 disabled:cursor-not-allowed text-lg cursor-pointer"
              >
                {loading ? '생성 중...' : '새로운 방 생성 (흑돌)'}
              </button>
            </div>

            {/* Join Room */}
            <div className="bg-slate-800/50 backdrop-blur-md rounded-2xl p-8 border border-slate-700/50 flex flex-col justify-between shadow-2xl hover:border-slate-600 transition-all">
              <div>
                <h2 className="text-2xl font-bold text-white mb-2">진행 중인 대국 참가</h2>
                <p className="text-slate-400 text-sm mb-6 leading-relaxed">
                  상대방이 생성한 오목 방의 고유 Game ID(숫자)를 입력하여 대국에 참가합니다. 입장 시 기본적으로 백돌을 플레이하게 됩니다.
                </p>
                <div className="mb-6">
                  <label className="block text-xs font-semibold text-indigo-300 uppercase tracking-wider mb-2">
                    대국 Game ID 입력
                  </label>
                  <input
                    type="text"
                    placeholder="예시: 1"
                    value={joinGameId}
                    onChange={(e) => setJoinGameId(e.target.value)}
                    className="w-full bg-slate-900 border border-slate-700 rounded-xl px-4 py-3 text-slate-100 font-mono text-lg focus:outline-none focus:ring-2 focus:ring-indigo-500 focus:border-transparent transition-all"
                  />
                </div>
              </div>
              <button
                onClick={joinExistingGame}
                disabled={loading}
                className="w-full bg-emerald-600 hover:bg-emerald-500 text-white font-bold py-3.5 px-6 rounded-xl transition-all shadow-lg hover:shadow-emerald-500/20 disabled:opacity-50 disabled:cursor-not-allowed text-lg cursor-pointer"
              >
                {loading ? '참여 중...' : '대국 참여하기 (백돌)'}
              </button>
            </div>
          </div>
        )}

        {/* Game Play Board Area */}
        {gameState && (
          <div className="grid lg:grid-cols-[1fr,350px] gap-8 mt-4">
            
            {/* Left Column: Goban (Board) */}
            <div className="flex flex-col items-center bg-slate-800/30 backdrop-blur-sm rounded-3xl p-6 border border-slate-700/40 shadow-xl">
              <Board
                size={gameState.boardSize}
                stones={gameState.stones}
                onCellClick={handleCellClick}
                disabled={
                  loading ||
                  gameState.status !== 'IN_PROGRESS' ||
                  gameState.currentTurn !== currentPlayer
                }
              />
              
              {/* Turn Banner */}
              {gameState.status === 'IN_PROGRESS' && (
                <div className="mt-6 w-full max-w-md">
                  {gameState.currentTurn === currentPlayer ? (
                    <div className="bg-indigo-600/30 border border-indigo-500/50 text-indigo-200 px-6 py-3.5 rounded-2xl text-center font-bold text-base shadow-lg animate-pulse">
                      🎯 나의 차례입니다. 바둑판에 돌을 두세요.
                    </div>
                  ) : (
                    <div className="bg-slate-800/80 border border-slate-700/60 text-slate-400 px-6 py-3.5 rounded-2xl text-center font-medium text-base shadow-md">
                      ⏳ 상대방의 착수를 대기 중입니다... (자동 최신화 중)
                    </div>
                  )}
                </div>
              )}
            </div>

            {/* Right Column: Game Management Info */}
            <div className="space-y-6 flex flex-col justify-between">
              <div className="space-y-6">
                <GameInfo
                  gameState={gameState}
                  currentPlayer={currentPlayer}
                  onPlayerChange={setCurrentPlayer}
                />
              </div>

              {/* Action Buttons */}
              <div className="space-y-3 bg-slate-800/30 p-5 rounded-2xl border border-slate-700/40 shadow-lg">
                <button
                  onClick={() => refreshGameState(false)}
                  disabled={loading}
                  className="w-full bg-slate-800 hover:bg-slate-700 text-slate-200 py-3 px-4 rounded-xl border border-slate-700 font-semibold shadow transition-all flex items-center justify-center gap-2 disabled:opacity-50"
                >
                  <svg className="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M4 4v5h.582m15.356 2A8.001 8.001 0 1121.21 8H17.5" />
                  </svg>
                  수동 보드 최신화
                </button>
                <button
                  onClick={() => setGameState(null)}
                  className="w-full bg-rose-950/40 hover:bg-rose-900/60 text-rose-300 py-3 px-4 rounded-xl border border-rose-900/50 font-semibold transition-all"
                >
                  대국 종료 후 메인으로
                </button>
              </div>
            </div>
          </div>
        )}

        {/* Settings Modal */}
        {showSettings && <Settings onClose={() => setShowSettings(false)} />}
      </div>
    </div>
  );
}

export default App;
