package com.yourssu.gomoku.game.service;

import com.yourssu.gomoku.game.domain.GomokuRule;
import com.yourssu.gomoku.game.dto.GomokuResponseDto;
import com.yourssu.gomoku.game.dto.PlaceRequestDto;
import com.yourssu.gomoku.game.entity.Board;
import com.yourssu.gomoku.game.entity.BoardRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
public class GameServiceImpl implements GameService {
    private final BoardRepository boardRepository;
    private final GomokuRule rule;

    public GameServiceImpl(BoardRepository boardRepository, GomokuRule rule) {
        this.boardRepository = boardRepository;
        this.rule = rule;
    }

    @Override
    public Long startGame() {
        Board board = new Board();
        Board newGame = boardRepository.save(board);
        return newGame.getId();
    }
    
    @Override
    @Transactional(readOnly = true)
    public GomokuResponseDto getBoard(Long id) {
        Board board = findBoardById(id);
        return GomokuResponseDto.from(board);
    }

    @Override
    @Transactional
    public GomokuResponseDto place(PlaceRequestDto dto) {
        Board board = findBoardById(dto.id());
        board.place(dto.x(), dto.y(), dto.turn(), rule);
        return GomokuResponseDto.from(board);
    }

    private Board findBoardById(Long id) {
        return boardRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 게임방입니다."));
    }
}
