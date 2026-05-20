package com.yourssu.gomoku.game.dto;

import com.yourssu.model.Piece;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@Getter
@AllArgsConstructor
public class GomokuResponse {
    private Piece nextTurn;
    private Boolean isFinished;
    private Piece board[][];

    public void setIsFinished(boolean isFinished){this.isFinished = isFinished;}

    public void setNextTurn(Piece nextTurn){this.nextTurn = nextTurn;}
}
