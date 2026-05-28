package com.yourssu.gomoku.game.dto;

import com.yourssu.model.Piece;

public record PlaceRequestDto(
	Long id,
	int x,
	int y,
	Piece turn
) {
}
