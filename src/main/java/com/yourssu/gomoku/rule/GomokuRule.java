package com.yourssu.gomoku.rule;

import com.yourssu.model.Piece;

public interface GomokuRule {
	boolean isValidMove(Piece[][] board, int row,
		int col, Piece stone);

	boolean isWin(Piece[][] board, int row, int
		col, Piece stone);
}
