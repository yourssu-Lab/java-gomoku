package com.yourssu.model.implement;

import com.yourssu.model.Board;
import com.yourssu.model.Piece;

import java.util.Arrays;

import static com.yourssu.view.implement.GomokuUIConstants.*;

public class GameBoard implements Board {
    static final private int[] DX = {1, 1, 0, -1, -1, -1, 0, 1};
    static final private int[] DY = {0, -1, -1, -1, 0, 1, 1, 1};
    final private Piece[] data;

    public GameBoard() {
        data = new Piece[BOARD_SIZE * BOARD_SIZE];
        Arrays.fill(data, Piece.EMPTY);
    }

    @Override
    public Piece getPiece(int row, int column) {
        int index = row * BOARD_SIZE + column;
        if (index < 0 || index >= data.length) throw new IllegalArgumentException();
        return data[index];
    }

    @Override
    public void placePiece(int row, int column, Piece piece) {
        int index = row * BOARD_SIZE + column;
        if (index < 0 || index >= data.length) throw new IllegalArgumentException();
        data[index] = piece;
    }

    @Override
    public boolean hasWinner() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (checkAt(i, j)) return true;
            }
        }
        return false;
    }

    private boolean checkAt(int x, int y) {
        Piece p = getPiece(x, y);
        if (p == Piece.EMPTY) return false;
        for (int i = 0; i < 8; i++) {
            if (checkDirection(x, y, i)) return true;
        }
        return false;
    }

    private boolean checkDirection(int x, int y, int d) {
        int nx = x + DX[d] * 4;
        int ny = y + DY[d] * 4;
        if (nx < 0 || ny < 0 || nx >= BOARD_SIZE || ny >= BOARD_SIZE) return false;

        boolean result = true;
        for (int i = 1; i < 5; i++) {
            if (getPiece(x + DX[d] * i, y + DY[d] * i) != getPiece(x, y)) {
                result = false;
                break;
            }
        }
        return result;
    }
}
