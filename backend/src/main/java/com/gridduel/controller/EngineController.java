package com.gridduel.controller;

import com.gridduel.domain.GameType;
import com.gridduel.dto.engine.EngineCheckRequest;
import com.gridduel.dto.engine.EngineMoveRequest;
import com.gridduel.dto.engine.EngineResponse;
import com.gridduel.exception.GameException;
import com.gridduel.game.GameEngineFactory;
import com.gridduel.game.WinLine;
import com.gridduel.game.abstracts.ConnectFourEngine;
import com.gridduel.game.engines.GameEngine;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@RestController
@RequestMapping("/api/engine")
public class EngineController {
    private final GameEngineFactory engineFactory;

    public EngineController(GameEngineFactory engineFactory) {
        this.engineFactory = engineFactory;
    }

    @GetMapping("/{type}/new")
    public EngineResponse newBoard(@PathVariable GameType type) {
        GameEngine engine = engineFactory.get(type);
        return toEngineResponse(engine, engine.emptyBoard(), null);
    }

    @PostMapping("/{type}/move")
    public EngineResponse move(@PathVariable GameType type, @RequestBody EngineMoveRequest request) {
        GameEngine engine = engineFactory.get(type);

        validateBoard(engine, request.board());
        if (!Objects.equals(request.symbol(), "X") && !Objects.equals(request.symbol(), "O")) {
            throw new GameException("Symbol must be X or O");
        }
        if (engine.findWinner(request.board()).isPresent()) {
            throw new GameException("This board already has a winner");
        }
        int cell = engine.resolveMove(request.board(), request.input());

        StringBuilder boardString = new StringBuilder(request.board());
        boardString.setCharAt(cell, request.symbol().charAt(0));
        String updatedBoard = boardString.toString();
        return toEngineResponse(engine, updatedBoard, cell);
    }

    @PostMapping("/{type}/check")
    public EngineResponse check(@PathVariable GameType type, @RequestBody EngineCheckRequest request) {
        GameEngine engine = engineFactory.get(type);
        validateBoard(engine, request.board());
        return toEngineResponse(engine, request.board(), null);
    }

    private void validateBoard(GameEngine engine, String board) {
        int expected = engine.rows() * engine.cols();
        if (board == null || board.length() != expected) {
            throw new GameException("Board must be exactly " + expected + " characters");
        }
        if (!board.matches("[.XO]+")) {
            throw new GameException("Board may only contain '.', 'X' and 'O'");
        }
    }

    private EngineResponse toEngineResponse(GameEngine engine, String board, Integer placedAt){
        Optional<WinLine> win = engine.findWinner(board);
        return new EngineResponse(
                engine.type(),
                engine.rows(),
                engine.cols(),
                board,
                placedAt,
                win.map(WinLine::symbol).orElse(null),
                win.map(WinLine::cells).orElse(List.of()),
                engine.isFull(board)
        );
    }
}
