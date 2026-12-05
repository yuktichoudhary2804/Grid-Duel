INSERT INTO games(code, game_type,status,board,current_turn,player_x,player_x_token,player_o,player_o_token,winner_symbol,winner_name,last_move_index,move_count,created_at,finished_at)
VALUES ('SEEDAA', 'TIC_TAC_TOE', 'FINISHED', 'XXXOO....', 'X',
        'YUKTI', '00000000-0000-0000-0000-0000000000a1', 'ROHIT', '00000000-0000-0000-0000-0000000000a2',
        'X', 'YUKTI', 2, 5, '2026-11-20 10:00:00+05:30', '2026-11-20 10:02:00+05:30');

INSERT INTO games (code, game_type, status, board, current_turn, player_x, player_x_token, player_o, player_o_token,winner_symbol, winner_name, last_move_index, move_count, created_at, finished_at)
VALUES ('SEEDBB', 'TIC_TAC_TOE', 'FINISHED', 'XOXXOOOXX', 'X',
        'ROHIT', '00000000-0000-0000-0000-0000000000b1', 'YUKTI', '00000000-0000-0000-0000-0000000000b2',
        NULL, NULL, 8, 9, '2026-11-21 18:30:00+05:30', '2026-11-21 18:34:00+05:30');

-- 3) Connect Four: YUKTI (O) wins vertically in column 3
INSERT INTO games (code, game_type, status, board, current_turn, player_x, player_x_token, player_o, player_o_token,winner_symbol, winner_name, last_move_index, move_count, created_at, finished_at)
VALUES ('SEEDCC', 'CONNECT_FOUR', 'FINISHED',
        '.......' || '.......' || '...O...' || '...O...' || 'XX.O...' || 'XX.O...', 'O',
        'KINSHUK', '00000000-0000-0000-0000-0000000000c1', 'YUKTI', '00000000-0000-0000-0000-0000000000c2',
        'O', 'YUKTI', 17, 8, '2026-11-22 21:00:00+05:30', '2026-11-22 21:05:00+05:30');

-- 4) Open room waiting for player O
INSERT INTO games (code, game_type, status, board, current_turn, player_x, player_x_token, move_count, created_at)
VALUES ('SEEDDD', 'TIC_TAC_TOE', 'WAITING', '.........', 'X',
        'aman', '00000000-0000-0000-0000-0000000000d1', 0, '2026-11-25 17:00:00+05:30');

-- Moves for game 1: X0, O3, X1, O4, X2
INSERT INTO moves (game_id, move_number, symbol, player_name, cell_index, created_at)
SELECT g.id, m.n, m.s, m.p, m.c, TIMESTAMP WITH TIME ZONE '2026-11-20 10:01:00+05:30'
FROM games g,
    (VALUES (1,'X','YUKTI',0), (2,'O','ROHIT',3), (3,'X','YUKTI',1), (4,'O','ROHIT',4), (5,'X','YUKTI',2))
    AS m(n, s, p, c)
WHERE g.code = 'SEEDAA';

-- Moves for game 2 (draw): X0, O1, X2, O4, X3, O5, X7, O6, X8
INSERT INTO moves (game_id, move_number, symbol, player_name, cell_index, created_at)
SELECT g.id, m.n, m.s, m.p, m.c, TIMESTAMP WITH TIME ZONE '2026-11-21 18:32:00+05:30'
FROM games g,
    (VALUES (1,'X','ROHIT',0), (2,'O','YUKTI',1), (3,'X','ROHIT',2), (4,'O','YUKTI',4), (5,'X','ROHIT',3),
    (6,'O','YUKTI',5), (7,'X','ROHIT',7), (8,'O','YUKTI',6), (9,'X','ROHIT',8))
    AS m(n, s, p, c)
WHERE g.code = 'SEEDBB';

-- Moves for game 3 (cell index = where the disc landed): X35, O38, X28, O31, X36, O24, X29, O17
INSERT INTO moves (game_id, move_number, symbol, player_name, cell_index, created_at)
SELECT g.id, m.n, m.s, m.p, m.c, TIMESTAMP WITH TIME ZONE '2026-11-22 21:03:00+05:30'
FROM games g,
    (VALUES (1,'X','KINSHUK',35), (2,'O','YUKTI',38), (3,'X','KINSHUK',28), (4,'O','YUKTI',31),
    (5,'X','KINSHUK',36), (6,'O','YUKTI',24), (7,'X','KINSHUK',29), (8,'O','YUKTI',17))
    AS m(n, s, p, c)
WHERE g.code = 'SEEDCC';