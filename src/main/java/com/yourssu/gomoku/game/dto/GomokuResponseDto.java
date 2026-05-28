package com.yourssu.gomoku.game.dto;

import com.yourssu.gomoku.game.entity.Board;
import com.yourssu.model.Piece;

public record GomokuResponseDto(
    Piece nextTurn,
    Boolean isFinished,
    Piece[][] board
) {
    public static GomokuResponseDto from(Board board) {
        return new GomokuResponseDto(
            board.getTurn(),
            board.isFinished(),
            board.getBoardAsArray()
        );
    }
}
