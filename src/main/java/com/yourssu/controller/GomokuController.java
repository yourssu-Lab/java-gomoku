package com.yourssu.controller;

import com.yourssu.gomoku.game.dto.GomokuResponseDto;
import com.yourssu.gomoku.game.dto.PlaceRequestDto;
import com.yourssu.gomoku.game.service.GameService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Gomoku Game API", description = "오목 게임 시작, 돌 놓기, 상태 조회 API")
@RestController
@RequestMapping("/api")
public class GomokuController {
    private final GameService service;

    public GomokuController(GameService service) {
        this.service = service;
    }

    @Operation(summary = "새 오목 게임 생성", description = "새로운 오목 게임을 생성하고 생성된 게임 ID를 반환합니다.")
    @PostMapping("/start")
    public Long startGame(){
        return service.startGame();
    }

    @Operation(summary = "돌 놓기", description = "지정된 좌표에 돌을 놓습니다. 턴 불일치 혹은 잘못된 위치인 경우 오류가 발생합니다.")
    @PostMapping("/place")
    public GomokuResponseDto place(@RequestBody PlaceRequestDto dto){
        return service.place(dto);
    }

    @Operation(summary = "보드 상태 및 게임 결과 조회", description = "지정된 게임 ID의 보드 판 상태 및 현재 턴 정보를 가져옵니다.")
    @GetMapping("/status/{id}")
    public GomokuResponseDto status(
            @Parameter(description = "게임 ID", required = true) @PathVariable Long id){
        return service.getBoard(id);
    }
}
