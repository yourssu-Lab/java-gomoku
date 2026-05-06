package com.yourssu.console;

import java.util.Scanner;

public class Game {
	private final Board board;
	private final Rule rule;
	private final Scanner scanner = new Scanner(System.in);

	public Game(Board board, Rule rule) {
		this.board = board;
		this.rule = rule;
	}

	private Stone currentStone = Stone.BLACK;
	private int turn = 1;

	public void run() {
		while (true) {
			System.out.println("Turn " + turn);
			board.print();
			String input = readInput();
			if (input.equalsIgnoreCase("q")) {
				System.out.println("게임이 종료되었습니다.");
				return;
			}
			int[] position = parse(input);
			board.place(position[0], position[1], currentStone);
			if (rule.isWin(board, position[0], position[1], currentStone)) {
				printResult();
				return;
			}
			if (isDraw()) {
				printResult();
				System.out.println("Draw!");
				return;
			}
			switchTurn();
			turn++;
		}
	}

	private String readInput(){
		String prompt = (currentStone == Stone.BLACK) ? "흑(X)" : "백(O)";
		System.out.print(prompt+ "의 차례입니다. 위치를 윕력하세요 (예: A1) 또는 'q'로 종료");
		return scanner.nextLine();
	}

	private void printResult() {
		System.out.println("Result");
		board.print();
		String winner = (currentStone == Stone.BLACK) ? "BLACK" : "WHITE";
		System.out.println(winner + " wins!");
	}
	// private int[] parse(String input){
	// 	input = input.trim().toUpperCase();
	//
	// 	char colChar = input.charAt(0);
	// 	if(colChar <'A'|| colChar>'O'){
	// 		throw new IllegalArgumentException("please input right form");
	// 	}
	// 	int col = colChar-'A';
	// 	int row = Integer.parseInt(input.substring(1));
	// 	return new int[]{row-1, col};
	// }

	private int[] parse(String input){
		input = input.trim().toUpperCase();
		char colChar = input.charAt(0);

		if(colChar < 'A' || colChar>'O'){
			throw new IllegalArgumentException("please input right form");
		}
		int col = colChar -'A';
		int row = Integer.parseInt(input.substring(1));
		return new int[]{row-1, col};
	}

	private void switchTurn() {
		currentStone = currentStone.opposite();
	}

	private boolean isDraw() {
		for (int r = 0; r < 15; r++) {
			for (int c = 0; c < 15; c++) {
				if (board.get(r, c) == Stone.EMPTY) {
					return false;
				}
			}
		}
		return true;
	}

}
