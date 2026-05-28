package com.yourssu.gomoku.game.service;

import com.yourssu.gomoku.game.dto.GomokuResponseDto;
import com.yourssu.gomoku.game.dto.PlaceRequestDto;

public interface GameService {
	Long startGame();
	GomokuResponseDto place(PlaceRequestDto dto);
	GomokuResponseDto getBoard(Long id);
}

