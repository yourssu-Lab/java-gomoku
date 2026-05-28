package com.yourssu.console;

public class Rule {
	public boolean isWin(Board board, int row, int col, Stone stone){
		return 5 <= count(board, row, col, stone, 1, 0) || // 가로
				5 <= count(board, row, col, stone, 1, 1) || // 윗 대ㄱ가선
				5 <= count(board, row, col, stone, 0, 1) || // 세로
				5 <= count(board, row, col, stone, -1, 1); // 아래 대각선
	}
	private int count(Board board, int row, int col, Stone stone, int dx, int dy){
		int count =1;

		int r = row + dy;
		int c = col + dx;
		while(isInRange(r,c) && board.get(r,c)== stone){
			count ++ ;
			r+= dy;
			c += dx;
		}

		r= row - dy;
		c = col - dx;
		while(isInRange(r,c) && board.get(r,c)== stone){
			count ++;
			r -= dy;
			c -= dx;
		}
		return count;

	}

	private boolean isInRange(int row, int col){
		return 0<=row && row <15 && 0<=col && col <15;
	}
}
