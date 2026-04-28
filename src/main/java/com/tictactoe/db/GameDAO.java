package com.tictactoe.db;

import com.tictactoe.model.Game;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class GameDAO {

    public boolean saveGame(Game game) {
        Connection conn = DatabaseManager.getInstance().getConnection();
        if (conn == null) return true;

        String query = "INSERT INTO games (game_id, user_id, outcome) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
             
            stmt.setString(1, game.getGameId());
            stmt.setString(2, game.getUserId());
            stmt.setString(3, game.getOutcome());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Map<String, Integer> getUserStats(String userId) {
        Map<String, Integer> stats = new HashMap<>();
        stats.put("WIN", 0);
        stats.put("LOSS", 0);
        stats.put("DRAW", 0);
        stats.put("TOTAL", 0);

        Connection conn = DatabaseManager.getInstance().getConnection();
        if (conn == null) return stats;

        String query = "SELECT outcome, COUNT(*) as count FROM games WHERE user_id = ? GROUP BY outcome";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
             
            stmt.setString(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            int total = 0;
            while (rs.next()) {
                String outcome = rs.getString("outcome");
                int count = rs.getInt("count");
                stats.put(outcome, count);
                total += count;
            }
            stats.put("TOTAL", total);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return stats;
    }
}
