package com.gridduel.game.abstracts;

import com.gridduel.game.engines.GameEngine;
import com.gridduel.game.WinLine;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
@Component
public abstract class AbstractLineGameEngine implements GameEngine {
    private static final int[][] DIRECTIONS = {
            {0,1},
            {1,0},
            {1,1},
            {1,-1},
    };

    protected int winLength() {
        return 0;
    }

    @Override
    public Optional<WinLine> findWinner(String board){
        for(int row=0;row<this.rows();row++){
            for(int col=0;col<this.cols();col++) {
                char piece = board.charAt(index(row,col));
                if (piece == EMPTY) continue;
                for (int[] direction: DIRECTIONS){
                    List<Integer> line = lineFrom(board, row, col, direction[0], direction[1],piece);
                    if(line!=null){
                        return Optional.of(new WinLine(String.valueOf(piece),line));
                    }
                }
            }
        }
        return Optional.empty();
    }

    private List<Integer> lineFrom(String board, int row, int col, int directionRow, int directionCol, char piece){
        List<Integer> cells = new ArrayList<>(winLength());
        for(int step = 0;step<winLength();step++){
            int r = row+directionRow*step;
            int c = col+directionCol*step;
            if(r<0||r>=this.rows()||c<0||c>=this.cols()||board.charAt(index(r,c))!=piece){
                return null;
            }
            cells.add(index(r,c));
        }
        return cells;
    }
    protected int index(int row, int column){
        return row * this.cols()+column;
    }

}