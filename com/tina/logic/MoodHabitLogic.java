package com.tina.logic;

import java.sql.*;
import java.util.*;
import java.util.UUID;

public class MoodHabitLogic {
    private final Connection conn = DB_Connect.getConnection();
    String user_id=Session.getCurrUID();
    // ============ MOODS ============

    // Strict version (with moodId)
    public void insertMood(String moodId, String userId, String moodText) throws SQLException {
        String sql = "{CALL InsertMood(?, ?, ?, NOW())}";
        try (CallableStatement stmt = conn.prepareCall(sql)) {
            stmt.setString(1, moodId);
            stmt.setString(2, userId);
            stmt.setString(3, moodText);
            stmt.executeUpdate();
        }
    }

    // Overload for UI (auto-generate moodId)
    public void insertMood(String moodText) throws SQLException {
        insertMood(UUID.randomUUID().toString(), user_id, moodText);
    }

    public Map<String, Integer> getMoodAnalytics(String userId, String range) throws SQLException {
        Map<String, Integer> results = new LinkedHashMap<>();
        String sql = "{CALL GetMoodAnalytics(?, ?)}";
        try (CallableStatement stmt = conn.prepareCall(sql)) {
            stmt.setString(1, userId);
            stmt.setString(2, range.toUpperCase());
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    results.put(rs.getString("category"), rs.getInt("cnt"));
                }
            }
        }
        return results;
    }

    // ============ HABITS ============

    // Strict version (with habitId)
    public void insertHabit(String habitId, String userId, String name) throws SQLException {
        String sql = "{CALL InsertHabit(?, ?, ?)}";
        try (CallableStatement stmt = conn.prepareCall(sql)) {
            stmt.setString(1, habitId);
            stmt.setString(2, userId);
            stmt.setString(3, name);
            stmt.executeUpdate();
        }
    }

    // Overload for UI (auto-generate habitId)
    public void addHabit(String userId, String name) throws SQLException {
        insertHabit(UUID.randomUUID().toString(), userId, name);
    }

    /*// Strict delete
    public void deleteHabit1(String habitId, String userId) throws SQLException {
        String sql = "{CALL DeleteHabit(?, ?)}";
        try (CallableStatement stmt = conn.prepareCall(sql)) {
            stmt.setString(1, habitId);
            stmt.setString(2, userId);
            stmt.executeUpdate();
        }
    }*/

    // Overload for UI (delete by name)
    public void deleteHabit(String userId, String name) throws SQLException {
        // First lookup habitId by name for this user
        String sql = "SELECT id FROM habits WHERE user_id = ? AND name = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, userId);
            stmt.setString(2, name);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String habitId = rs.getString("habit_id");
                    deleteHabit(habitId, userId);
                }
            }
        }
    }

    public List<String> getHabitsForUser(String userId) throws SQLException {
        List<String> habits = new ArrayList<>();
        String sql = "{CALL GetHabitsForUser(?)}";
        try (CallableStatement stmt = conn.prepareCall(sql)) {
            stmt.setString(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    habits.add(rs.getString("name"));
                }
            }
        }
        return habits;
    }

    public void upsertHabitLog(String habitId, java.sql.Date forDate, boolean done) throws SQLException {
        String sql = "{CALL UpsertHabitLog(?, ?, ?)}";
        try (CallableStatement stmt = conn.prepareCall(sql)) {
            stmt.setString(1, habitId);
            stmt.setDate(2, forDate);
            stmt.setInt(3, done ? 1 : 0);
            stmt.executeUpdate();
        }
    }

    public List<Map<String, Object>> getHabitLogs(String userId, java.sql.Date from, java.sql.Date to) throws SQLException {
        List<Map<String, Object>> logs = new ArrayList<>();
        String sql = "{CALL GetHabitLogs(?, ?, ?)}";
        try (CallableStatement stmt = conn.prepareCall(sql)) {
            stmt.setString(1, userId);
            stmt.setDate(2, from);
            stmt.setDate(3, to);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Map<String, Object> row = new HashMap<>();
                    row.put("habit_id", rs.getString("habit_id"));
                    row.put("name", rs.getString("name"));
                    row.put("for_date", rs.getDate("for_date"));
                    row.put("done", rs.getInt("done"));
                    logs.add(row);
                }
            }
        }
        return logs;
    }
}
