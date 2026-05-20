package com.yourssu.controller;


import com.yourssu.gomoku.game.dto.GomokuResponse;
import com.yourssu.gomoku.game.service.GameService;
import com.yourssu.model.Piece;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class GomokuController {
    private final GameService service;

    public GomokuController(GameService service) {
        this.service = service;
    }

    @PostMapping("/start")
    public Long startGame(){
        return service.startGame();
    }

    @PostMapping("/place/{id}/{x}/{y}/{turn}")
    public GomokuResponse place(@PathVariable Long id, @PathVariable int x, @PathVariable int y, @PathVariable Piece turn){
        return service.place(id, x, y, turn);
    }

    @GetMapping("/status")
    public GomokuResponse status(@PathVariable Long id){
        return service.getBoard(id);

    }
}
