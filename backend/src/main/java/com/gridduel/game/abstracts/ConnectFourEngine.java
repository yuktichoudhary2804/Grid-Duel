package com.gridduel.game.abstracts;

import com.gridduel.domain.GameType;
import com.gridduel.exception.GameException;
import org.springframework.stereotype.Component;

@Component
public abstract class ConnectFourEngine extends AbstractLineGameEngine{
    @Override
    public GameType type() {
        return GameType.CONNECT_FOUR;
    }
    @Override
    public int rows() {
        return 6;
    }
    @Override
    public int cols() {
        return 7;
    }
    @Override
    protected int winLength() {
        return 4;
    }

    @Override
    public int resolveMove(String board, int column){
        if(column<0||column>=cols()){
            throw new GameException("Invalid column"+column);
        }
        for(int row=rows()-1;row>=0;row--){
            int idx = index(row,column);
            if(board.charAt(idx)==EMPTY){
                return idx;
            }
        }
        throw new GameException("That column is full");
    }
}
