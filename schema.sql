CREATE DATABASE IF NOT EXISTS tictactoe_db;
USE tictactoe_db;

CREATE TABLE IF NOT EXISTS users (
    user_id VARCHAR(36) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INT,
    place VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS games (
    game_id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36),
    outcome ENUM('WIN', 'LOSS', 'DRAW') NOT NULL,
    timestamp DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);
