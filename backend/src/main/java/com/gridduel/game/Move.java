package com.gridduel.game;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.Instant;

@Data
@EqualsAndHashCode
@Entity
@Table(name = "moves")
public class Move {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "game_id", nullable = false)
    private Game game;

    @Column(nullable = false, length = 1)
    private String symbol;

    @Column(name = "player_name", nullable = false,length = 30)
    private String playerName;

    @Column(name = "cell_index", nullable = false)
    private int cellIndex;

    @Column(name = "created_at",nullable = false)
    private Instant createdAt;

}
