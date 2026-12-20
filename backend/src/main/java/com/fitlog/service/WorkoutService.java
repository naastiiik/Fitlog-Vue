package com.fitlog.service;

import com.fitlog.dao.WorkoutDao;
import com.fitlog.model.Workout;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class WorkoutService {
    private final WorkoutDao workoutDao;

    public WorkoutService(WorkoutDao workoutDao) {
        this.workoutDao = workoutDao;
    }

    public List<Workout> getWorkoutsByUser(String userName) {
        validateUserName(userName);
        return workoutDao.findByUserName(userName.trim());
    }

    public Workout createWorkout(String title, String date, String userName) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название тренировки не может быть пустым");
        }
        if (title.trim().length() > 100) {
            throw new IllegalArgumentException("Название должно быть не длиннее 100 символов");
        }
        if (date == null || date.isBlank()) {
            throw new IllegalArgumentException("Укажите дату тренировки");
        }
        if (userName == null || userName.isBlank()) {
            throw new IllegalArgumentException("Укажите имя пользователя");
        }
        if (userName.trim().length() > 30) {
            throw new IllegalArgumentException("Имя должно быть не длиннее 30 символов");
        }

        try {
            LocalDate.parse(date);
        } catch (DateTimeParseException exception) {
            throw new IllegalArgumentException("Дата должна быть в формате ГГГГ-ММ-ДД");
        }

        return workoutDao.save(title.trim(), date, userName.trim());
    }

    public boolean deleteWorkout(long id, String userName) {
        if (id <= 0) {
            throw new IllegalArgumentException("Неверный ID тренировки");
        }
        validateUserName(userName);
        return workoutDao.deleteByIdAndUserName(id, userName.trim());
    }

    private void validateUserName(String userName) {
        if (userName == null || userName.isBlank()) {
            throw new IllegalArgumentException("Укажите имя пользователя");
        }
    }
}
