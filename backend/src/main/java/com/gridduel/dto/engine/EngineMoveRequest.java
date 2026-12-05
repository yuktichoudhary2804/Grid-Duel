package com.gridduel.dto.engine;

public record EngineMoveRequest(
        String board,
        int input,
        String symbol
) {
}
