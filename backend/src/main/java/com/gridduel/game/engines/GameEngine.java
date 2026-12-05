package com.gridduel.game.engines;

import com.gridduel.domain.GameType;
import com.gridduel.game.WinLine;

import java.util.Optional;

public interface GameEngine {
    char EMPTY = '.';
    GameType type();

    int rows();

    int cols();

    int resolveMove(String board, int input);

    Optional<WinLine> findWinner(String board);
    default String emptyBoard(){
        return String.valueOf(EMPTY).repeat(rows()*cols());
    }

    default boolean isFull(String board){
        return board.indexOf(EMPTY) < 0;
    }
}
