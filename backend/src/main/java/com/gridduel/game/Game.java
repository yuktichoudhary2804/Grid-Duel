package com.gridduel.game;

import com.gridduel.domain.GameType;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.Instant;

@Data
@EqualsAndHashCode
@Entity
@Table(name="games")
public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Version
    private Long version;

    @Column(nullable = false, unique = true, length = 8)
    private String code;

    @Enumerated(EnumType.STRING)
    @Column(name = "game_type", nullable = false, length = 20)
    private GameType type;

    @Column(nullable = false, length = 64)
    private String board;

    @Column(name = "current_turn", nullable = false, length = 1)
    private String currentTurn;

    @Column(name = "player_x", nullable = false, length = 30)
    private String playerX;

    @Column(name = "player_x_token", nullable = false, length = 36)
    private String playerXToken;

    @Column(name = "player_o", length = 30)
    private String playerO;

    @Column(name = "player_o_token", length = 36)
    private String playerOToken;

    @Column(name = "winner_symbol", length = 1)
    private String winnerSymbol;

    @Column(name = "winner_name", length = 30)
    private String winnerName;

    @Column(name = "last_move_index")
    private Integer lastMoveIndex;

    @Column(name = "move_count", nullable = false)
    private int moveCount;

    @Column(name = "rematch_code", length = 8)
    private String rematchCode;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "finished_at")
    private Instant finishedAt;

}
