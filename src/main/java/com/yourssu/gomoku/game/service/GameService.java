package com.yourssu.gomoku.game.service;


import com.yourssu.gomoku.game.dto.GomokuResponse;
import com.yourssu.gomoku.game.entity.Board;
import com.yourssu.gomoku.game.entity.BoardRepository;
import com.yourssu.model.Piece;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
public class GameService {
    private final BoardRepository boardRepository;

    public GameService(BoardRepository boardRepository) {
        this.boardRepository = boardRepository;
    }

    public Long startGame(){
        Board board = new Board();
        Board newGame = boardRepository.save(board);
        return newGame.getId();
    }
    
    public GomokuResponse getBoard(Long id){
        Board board = boardRepository.findById(id).orElseThrow();
        GomokuResponse response = new GomokuResponse();
        
        Piece turn = board.getTurn();
        String map = board.getBoard();
        boolean isFinished = board.isFinished();
        String boardMap = board.getBoard();
        Piece[][] pieceMap = convertMap(boardMap);


        return GomokuResponse.builder().isFinished(isFinished).nextTurn(turn).board(pieceMap).build();
    }

    @Transactional
    public GomokuResponse place(Long id, int x, int y, Piece turn) {
        Board board = boardRepository.findById(id).orElseThrow(()->new IllegalArgumentException("게임 없음"));
        String state = board.getBoard();
        Piece currentTurn = board.getTurn();
        Piece map[][];
        if (turn != currentTurn) {throw new IllegalArgumentException("턴 불일치");}

        map = convertMap(state);
        map[x][y] = turn;

        boolean win = isWin(map, x, y, turn);
        GomokuResponse response =  GomokuResponse.builder().build();
        if(win){
            response.setIsFinished(true);
        }else{
            if (turn == Piece.BLACK){turn = Piece.WHITE;}
            else {turn = Piece.BLACK;}
            response.setNextTurn(turn);
            board.setTurn(turn);
        }
        board.setBoard(mapToString(map));

        return response;
    }


    private Piece[][] convertMap(String map){
        Piece[][] pieceMap = new Piece[15][15];

        for(int i = 0 ; i<225; i++){
            int row = i/15;
            int col = i%15;
            char c = map.charAt(i);
            if(c == 'O'){
                pieceMap[row][col] = Piece.BLACK;
            }
            else if (c=='X'){
                pieceMap[row][col] = Piece.WHITE;
            }
            else{
                pieceMap[row][col] = null;
            }
        }
        return pieceMap;
    }

    private String mapToString(Piece[][] map) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 15; i++) {
            for (int j = 0; j < 15; j++) {
                sb.append(map[i][j]);
            }
        }
        return sb.toString();
    }

    public boolean isWin(Piece[][] board, int row, int col, Piece stone){
        return 5 <= count(board, row, col, stone, 1, 0) || // 가로
                5 <= count(board, row, col, stone, 1, 1) || // 윗 대ㄱ가선
                5 <= count(board, row, col, stone, 0, 1) || // 세로
                5 <= count(board, row, col, stone, -1, 1); // 아래 대각선
    }
    private int count(Piece[][] board, int row, int col, Piece stone, int dx, int dy){
        int count =1;

        int r = row + dy;
        int c = col + dx;
        while(isInRange(r,c) && board[row][col]== stone){
            count ++ ;
            r+= dy;
            c += dx;
        }

        r= row - dy;
        c = col - dx;
        while(isInRange(r,c) && board[row][col]== stone){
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
