package com.yourssu;

import com.yourssu.controller.Controller;
import com.yourssu.controller.implement.BoardGameController;
import com.yourssu.model.implement.GameBoard;
import com.yourssu.view.implement.ConsoleInputView;
import com.yourssu.view.implement.ConsoleOutputView;

public class Application {
    public static void main(String[] args) {
        Controller controller = new BoardGameController(new ConsoleInputView(), new ConsoleOutputView(), new GameBoard());
        controller.run();
    }
}
