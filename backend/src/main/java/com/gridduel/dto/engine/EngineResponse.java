package com.gridduel.dto.engine;

import com.gridduel.domain.GameType;

import java.util.List;

public record EngineResponse(
        GameType type,
        int rows,
        int cols,
        String board,
        Integer placedAt,
        String winner,
        List<Integer> winningCells,
        boolean full
) {
}
