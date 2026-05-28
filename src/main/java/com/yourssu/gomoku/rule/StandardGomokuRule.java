package com.yourssu.gomoku.rule;


import com.yourssu.model.Piece;

public class StandardGomokuRule implements GomokuRule {
	private static final int BOARD_SIZE = 15;

	@Override
	public boolean isValidMove(Piece[][] board,
		int row, int col, Piece stone) {
		return isInRange(row, col) &&
			board[row][col] == null;
	}

	@Override
	public boolean isWin(Piece[][] board, int row,
		int col, Piece stone) {
		return 5 <= count(board, row, col, stone,
			1, 0) || // 가로
			5 <= count(board, row, col, stone,
				0, 1) || // 세로
			5 <= count(board, row, col, stone,
				1, 1) || // 우하향 대각선
			5 <= count(board, row, col, stone,
				1, -1);  // 우상향 대각선
	}

	private int count(Piece[][] board, int row,
		int col, Piece stone, int dx, int dy) {
		int count = 1;

		// 양방향 탐색
		count += countDirection(board, row, col,
			stone, dx, dy);
		count += countDirection(board, row, col,
			stone, -dx, -dy);

		return count;
	}

	private int countDirection(Piece[][] board,
		int row, int col, Piece stone, int dx, int dy) {
		int count = 0;
		int r = row + dy;
		int c = col + dx;

		while (isInRange(r, c) && board[r][c] ==
			stone) {
			count++;
			r += dy;
			c += dx;
		}
		return count;
	}

	private boolean isInRange(int row, int col) {
		return 0 <= row && row < BOARD_SIZE && 0
			<= col && col < BOARD_SIZE;
	}
}

