package com.gridduel.game;

import com.gridduel.domain.GameType;
import com.gridduel.game.engines.GameEngine;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
@Component
public class GameEngineFactory {
    private final Map<GameType, GameEngine> engines = new EnumMap<>(GameType.class);

    public GameEngineFactory(List<GameEngine> allEngines){
        allEngines.forEach(gameEngine -> engines.put(gameEngine.type(),gameEngine));
    }
    public GameEngine get(GameType type){
        GameEngine gameEngine = engines.get(type);
        if(gameEngine == null){
            throw new IllegalStateException("No engine registered for"+type);
        }
    return gameEngine;
    }
}
