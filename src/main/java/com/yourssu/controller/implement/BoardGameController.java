package com.yourssu.controller.implement;

import com.yourssu.controller.Controller;
import com.yourssu.model.Board;
import com.yourssu.model.Piece;
import com.yourssu.view.InputView;
import com.yourssu.view.OutputView;
import com.yourssu.view.dto.CoordinateDTO;
import com.yourssu.view.implement.Symbol;

public class BoardGameController implements Controller {
    private final InputView inputView;
    private final OutputView outputView;
    private final Board board;

    public BoardGameController(InputView inputView, OutputView outputView, Board board) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.board = board;
    }

    @Override
    public void run() {
        int turnCount = 1;
        Piece currentTurn = Piece.BLACK;
        while (true) {
            displayStatus(turnCount, currentTurn);
            if (!ProcessTurn(currentTurn)) break;
            turnCount += 1;
            currentTurn = GetNextTurn(currentTurn);
        }
        outputView.printGameOverMessage();
    }

    private void displayStatus(int count, Piece turn) {
        outputView.printTurn(count);
        outputView.printBoard(board);
        outputView.printCurrentPlayer(turn);
    }

    private CoordinateDTO getValidMove() {
        CoordinateDTO dto = inputView.getInputForCoordinate();
        if (dto != null && board.getPiece(dto.row(), dto.column()) != Piece.EMPTY) {
            throw new IllegalArgumentException("이미 돌이 있는 자리입니다.");
        }
        return dto;
    }

    private boolean ProcessTurn(Piece currentTurn) {
        CoordinateDTO move = getValidMove();
        if (move == null) return false;
        board.placePiece(move.row(), move.column(), currentTurn);
        if (board.hasWinner()) {
            outputView.printWinner(board, Symbol.of(currentTurn));
            return false;
        }
        return true;
    }

    Piece GetNextTurn(Piece p) {
        if (p == Piece.BLACK) return Piece.WHITE;
        if (p == Piece.WHITE) return Piece.BLACK;
        throw new IllegalArgumentException();
    }
}
