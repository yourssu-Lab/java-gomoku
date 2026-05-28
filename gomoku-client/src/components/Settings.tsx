import { useState } from 'react';
import {
  getUseMock,
  setUseMock,
  getBackendUrl,
  setBackendUrl,
  DEFAULT_BACKEND_URL,
} from '../config/settings';

interface SettingsProps {
  onClose: () => void;
}

export function Settings({ onClose }: SettingsProps) {
  const [useMock, setUseMockState] = useState(getUseMock());
  const [backendUrl, setBackendUrlState] = useState(getBackendUrl());
  const [showSaved, setShowSaved] = useState(false);

  const handleToggleMock = () => {
    const newValue = !useMock;
    setUseMock(newValue);
    setUseMockState(newValue);
  };

  const handleSaveUrl = () => {
    setBackendUrl(backendUrl);
    setShowSaved(true);
    setTimeout(() => setShowSaved(false), 2000);
  };

  const handleReset = () => {
    setBackendUrlState(DEFAULT_BACKEND_URL);
    setBackendUrl(DEFAULT_BACKEND_URL);
  };

  return (
    <div className="fixed inset-0 bg-slate-950/70 backdrop-blur-sm flex items-center justify-center z-50">
      <div className="bg-slate-900 border border-slate-800 text-slate-100 rounded-2xl shadow-2xl p-6 max-w-md w-full mx-4 animate-in fade-in zoom-in-95 duration-200">
        
        {/* Header */}
        <div className="flex items-center justify-between mb-6 pb-3 border-b border-slate-800">
          <h2 className="text-xl font-bold text-white flex items-center gap-2">
            ⚙️ 설정 (Settings)
          </h2>
          <button
            onClick={onClose}
            className="text-slate-400 hover:text-white text-2xl leading-none transition-colors"
          >
            ×
          </button>
        </div>

        <div className="space-y-6">
          {/* MSW Toggle */}
          <div className="border-b border-slate-800 pb-5">
            <div className="flex items-center justify-between">
              <div>
                <h3 className="font-semibold text-slate-200">가상 API 사용 (Mock API)</h3>
                <p className="text-xs text-slate-400 mt-1 leading-relaxed">
                  백엔드 서버 없이 프론트 단독 테스트를 수행할 때 켭니다. (MSW Mock 활성화)
                </p>
              </div>
              <button
                onClick={handleToggleMock}
                className={`relative inline-flex h-6.5 w-12 items-center rounded-full transition-colors cursor-pointer ${
                  useMock ? 'bg-indigo-600' : 'bg-slate-700'
                }`}
              >
                <span
                  className={`inline-block h-4.5 w-4.5 transform rounded-full bg-white transition-transform ${
                    useMock ? 'translate-x-6.5' : 'translate-x-1'
                  }`}
                />
              </button>
            </div>
            {!useMock && (
              <div className="mt-3 p-2 bg-indigo-950/30 border border-indigo-900/40 rounded-xl text-xs text-indigo-300">
                ⚠️ 변경 시 화면이 자동으로 다시 로드됩니다.
              </div>
            )}
          </div>

          {/* Backend URL */}
          <div>
            <h3 className="font-semibold text-slate-200 mb-1">백엔드 API 서버 URL</h3>
            <p className="text-xs text-slate-400 mb-3 leading-relaxed">
              {useMock
                ? '현재 가상 API 모드가 활성화되어 설정이 무시됩니다.'
                : '리액트 클라이언트가 통신할 스프링 부트 주소를 입력하세요.'}
            </p>
            <input
              type="text"
              value={backendUrl}
              onChange={(e) => setBackendUrlState(e.target.value)}
              disabled={useMock}
              placeholder="http://localhost:8080/api"
              className="w-full bg-slate-950 border border-slate-800 rounded-xl px-4 py-2.5 text-slate-100 font-mono text-sm focus:outline-none focus:ring-2 focus:ring-indigo-500 disabled:opacity-40 disabled:cursor-not-allowed transition-all"
            />
            <div className="flex gap-2 mt-4">
              <button
                onClick={handleSaveUrl}
                disabled={useMock}
                className="flex-1 bg-indigo-600 hover:bg-indigo-500 text-white py-2 px-4 rounded-xl text-sm font-semibold transition-colors disabled:opacity-40 disabled:cursor-not-allowed cursor-pointer"
              >
                저장하기
              </button>
              <button
                onClick={handleReset}
                disabled={useMock}
                className="px-4 py-2 bg-slate-800 hover:bg-slate-700 text-slate-300 rounded-xl text-sm font-semibold transition-colors disabled:opacity-40 disabled:cursor-not-allowed cursor-pointer"
              >
                초기화
              </button>
            </div>
            {showSaved && (
              <div className="mt-3 p-2 bg-emerald-950/30 border border-emerald-900/40 rounded-xl text-xs text-emerald-300 text-center">
                백엔드 서버 URL이 성공적으로 저장되었습니다!
              </div>
            )}
          </div>

          {/* Info */}
          <div className="bg-slate-950 border border-slate-850 rounded-xl p-3.5 text-xs text-slate-400 space-y-1 font-mono">
            <div>
              <strong className="text-indigo-400">Mode:</strong> {useMock ? 'Mock API' : 'Real Backend'}
            </div>
            <div className="truncate">
              <strong className="text-indigo-400">Endpoint:</strong>{' '}
              <code className="bg-slate-900 text-slate-300 px-1 py-0.5 rounded">
                {useMock ? '/api/v1' : backendUrl}
              </code>
            </div>
          </div>
        </div>

        <div className="mt-6 pt-4 border-t border-slate-800">
          <button
            onClick={onClose}
            className="w-full bg-slate-800 hover:bg-slate-700 text-slate-200 py-3 rounded-xl font-semibold transition-colors cursor-pointer"
          >
            닫기
          </button>
        </div>
      </div>
    </div>
  );
}
