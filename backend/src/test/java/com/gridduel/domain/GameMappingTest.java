package com.gridduel.domain;

import com.gridduel.game.Game;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class GameMappingTest {
    @Autowired
    private TestEntityManager entityManager;

    @Test
    void loadSeededGame(){
        Game g = entityManager.getEntityManager()
                .createQuery("SELECT g FROM Game g WHERE g.code = 'SEEDAA'", Game.class)
                .getSingleResult();
    }
}
