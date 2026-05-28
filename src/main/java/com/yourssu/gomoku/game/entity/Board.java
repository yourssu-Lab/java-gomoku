package com.yourssu.gomoku.game.entity;

import com.yourssu.gomoku.game.domain.GomokuRule;
import com.yourssu.model.Piece;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Board {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Piece turn;
    private String board;
    private boolean isFinished;
    public Board(){
        this.board = "#".repeat(225);
        this.turn = Piece.BLACK;
    }

    public Piece[][] getBoardAsArray() {
        Piece[][] pieceMap = new Piece[15][15];
        String map = this.board;

        for (int i = 0; i < 225; i++) {
            int row = i / 15;
            int col = i % 15;
            char c = map.charAt(i);
            if (c == 'O') {
                pieceMap[row][col] = Piece.BLACK;
            } else if (c == 'X') {
                pieceMap[row][col] = Piece.WHITE;
            } else {
                pieceMap[row][col] = null;
            }
        }
        return pieceMap;
    }

    public void setBoardFromMap(Piece[][] map) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 15; i++) {
            for (int j = 0; j < 15; j++) {
                Piece piece = map[i][j];
                if (piece == Piece.BLACK) {
                    sb.append("O");
                } else if (piece == Piece.WHITE) {
                    sb.append("X");
                } else {
                    sb.append("#");
                }
            }
        }
        this.board = sb.toString();
    }

    public void place(int x, int y, Piece playerTurn, GomokuRule rule) {
        validateTurn(playerTurn);
        Piece[][] map = getBoardAsArray();
        validateMove(map, x, y, playerTurn, rule);
        
        map[x][y] = playerTurn;
        
        if (rule.isWin(map, x, y, playerTurn)) {
            this.isFinished = true;
        } else {
            this.turn = (playerTurn == Piece.BLACK) ? Piece.WHITE : Piece.BLACK;
        }
        setBoardFromMap(map);
    }

    private void validateTurn(Piece playerTurn) {
        if (playerTurn != this.turn) {
            throw new IllegalArgumentException("현재 차례가 아닙니다.");
        }
    }

    private void validateMove(Piece[][] map, int x, int y, Piece turn, GomokuRule rule) {
        if (!rule.isValidMove(map, x, y, turn)) {
            throw new IllegalArgumentException("올바르지 않은 착수 위치입니다.");
        }
    }
}
