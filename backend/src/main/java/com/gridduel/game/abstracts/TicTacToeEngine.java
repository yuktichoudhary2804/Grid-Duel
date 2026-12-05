package com.gridduel.game.abstracts;

import com.gridduel.domain.GameType;
import com.gridduel.exception.GameException;
import org.springframework.stereotype.Component;

@Component
public class TicTacToeEngine extends AbstractLineGameEngine {
    @Override
    public GameType type() {
        return GameType.TIC_TAC_TOE;
    }

    @Override
    public int rows() {
        return 3;
    }
    @Override
    public int cols() {
        return 3;
    }
    @Override
    protected int winLength() {
        return 3;
    }

    @Override
    public int resolveMove(String board, int cell){
        if(cell<0 ||cell>=this.rows()*this.cols()){
            throw new GameException("Invalid cell: "+cell);
        }
        if(board.charAt(cell)!=EMPTY){
            throw new GameException("That cell is already taken");
        }
        return cell;
    }
}
