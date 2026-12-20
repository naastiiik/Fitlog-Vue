package com.fitlog.dao;

import com.fitlog.model.Workout;
import org.springframework.jdbc.core.JdbcTemplate;

import java.sql.Date;
import java.util.List;

public class WorkoutDao {
    private final JdbcTemplate jdbcTemplate;

    public WorkoutDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Workout> findByUserName(String userName) {
        String sql = """
                SELECT id, title, workout_date, user_name
                FROM workouts
                WHERE user_name = ?
                ORDER BY workout_date DESC, id DESC
                """;

        return jdbcTemplate.query(sql, (resultSet, rowNum) -> new Workout(
                resultSet.getLong("id"),
                resultSet.getString("title"),
                resultSet.getDate("workout_date").toLocalDate().toString(),
                resultSet.getString("user_name")
        ), userName);
    }

    public Workout save(String title, String date, String userName) {
        String sql = """
                INSERT INTO workouts (title, workout_date, user_name)
                VALUES (?, ?, ?)
                RETURNING id
                """;

        Long id = jdbcTemplate.queryForObject(
                sql,
                Long.class,
                title,
                Date.valueOf(date),
                userName
        );

        return new Workout(id, title, date, userName);
    }

    public boolean deleteByIdAndUserName(long id, String userName) {
        String sql = "DELETE FROM workouts WHERE id = ? AND user_name = ?";
        return jdbcTemplate.update(sql, id, userName) > 0;
    }
}
