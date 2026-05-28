package com.yourssu;

import com.yourssu.console.Board;
import com.yourssu.console.Game;
import com.yourssu.console.Rule;
import com.yourssu.controller.Controller;

public class Application {
    public static void main(String[] args) {
//        Controller controller = new BoardGameController();
//        controller.run();

        Board board = new Board();
        Rule rule = new Rule();
        Game game   = new Game(board, rule);
        game.run();
    }
}
