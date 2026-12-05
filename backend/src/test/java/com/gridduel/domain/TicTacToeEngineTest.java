package com.gridduel.domain;

import com.gridduel.game.WinLine;
import com.gridduel.game.abstracts.TicTacToeEngine;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public abstract class TicTacToeEngineTest {
    private final TicTacToeEngine engine = new TicTacToeEngine();

    @Test
    void detectsRowWin() {
        WinLine win = engine.findWinner("XXX" + "OO." + "...").orElseThrow();
        assertThat(win.symbol()).isEqualTo("X");
        assertThat(win.cells()).containsExactly(0, 1, 2);
    }
}
