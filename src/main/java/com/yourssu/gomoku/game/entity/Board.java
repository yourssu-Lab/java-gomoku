package com.yourssu.gomoku.game.entity;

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
        this.board = "#".repeat(255);
        this.turn = Piece.BLACK;
    }
}
