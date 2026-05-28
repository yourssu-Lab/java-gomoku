package com.yourssu.console;

import java.util.Arrays;

enum Stone {
	BLACK, WHITE, EMPTY;

	public Stone opposite() {
		if (this == BLACK) {
			return WHITE;
		}
		return BLACK;
	}
}
public class Board {
	private final Stone[][] board;

	public Board(){
		this.board = new Stone[15][15];
		for(int i =0 ; i<15; i++){
			Arrays.fill(board[i], Stone.EMPTY);
		}
	}

	public Stone get(int row, int col){
		return board[row][col];
	}

	public void place(int row, int col, Stone stone){
		if(board[row][col] != Stone.EMPTY){
			throw new IllegalArgumentException("Already Done");
		}
		board[row][col] = stone;
	}
	public void print(){
		printLine();
		for(int row = 14 ; row >0 ; row--){
			System.out.printf("%2d", row+1);
			for(int col = 0 ; col < 15; col++){
				System.out.print(convertToCharacter(board[row][col])+" ");
			}
			System.out.println();
		}
		printLine();
	}

	private void printLine(){
		System.out.print("   ");
		for (int i =0 ; i<15 ;i++){
			char c = (char)('A'+i);
			System.out.print(c+" ");
		}
	}

	private String convertToCharacter(Stone stone){
		switch (stone){
			case BLACK : return  "O";
			case WHITE : return "X";
			default : return "#";
		}

	}
}
