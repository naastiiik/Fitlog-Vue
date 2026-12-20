package com.fitlog.servlet;

import com.fitlog.config.DatabaseConfig;
import com.fitlog.dao.WorkoutDao;
import com.fitlog.model.Workout;
import com.fitlog.service.WorkoutService;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.jdbc.core.JdbcTemplate;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Map;

@WebServlet("/api/workouts/*")
public class WorkoutServlet extends HttpServlet {
    private final Gson gson = new Gson();
    private WorkoutService workoutService;

    @Override
    public void init() {
        JdbcTemplate jdbcTemplate = new JdbcTemplate(DatabaseConfig.getDataSource());
        workoutService = new WorkoutService(new WorkoutDao(jdbcTemplate));
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {
        try {
            String userName = request.getParameter("userName");
            sendJson(response, HttpServletResponse.SC_OK,
                    workoutService.getWorkoutsByUser(userName));
        } catch (IllegalArgumentException exception) {
            sendError(response, HttpServletResponse.SC_BAD_REQUEST, exception.getMessage());
        } catch (Exception exception) {
            log("Не удалось загрузить тренировки", exception);
            sendError(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Не удалось загрузить тренировки");
        }
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {
        try {
            StringBuilder body = new StringBuilder();

            try (BufferedReader reader = request.getReader()) {
                String line;
                while ((line = reader.readLine()) != null) {
                    body.append(line);
                }
            }

            Workout workout = gson.fromJson(body.toString(), Workout.class);
            if (workout == null) {
                throw new IllegalArgumentException("Переданы пустые данные");
            }

            Workout created = workoutService.createWorkout(
                    workout.getTitle(),
                    workout.getDate(),
                    workout.getUserName()
            );

            sendJson(response, HttpServletResponse.SC_CREATED, created);
        } catch (JsonSyntaxException | IllegalArgumentException exception) {
            sendError(response, HttpServletResponse.SC_BAD_REQUEST,
                    exception.getMessage());
        } catch (Exception exception) {
            log("Не удалось добавить тренировку", exception);
            sendError(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Не удалось добавить тренировку");
        }
    }

    @Override
    protected void doDelete(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {
        try {
            String pathInfo = request.getPathInfo();
            String userName = request.getParameter("userName");

            if (pathInfo == null || pathInfo.length() <= 1) {
                throw new IllegalArgumentException("Не указан ID тренировки");
            }

            long id = Long.parseLong(pathInfo.substring(1));
            boolean deleted = workoutService.deleteWorkout(id, userName);

            if (!deleted) {
                sendError(response, HttpServletResponse.SC_NOT_FOUND,
                        "Тренировка не найдена");
                return;
            }

            sendJson(response, HttpServletResponse.SC_OK,
                    Map.of("message", "Тренировка удалена"));
        } catch (NumberFormatException exception) {
            sendError(response, HttpServletResponse.SC_BAD_REQUEST,
                    "ID тренировки должен быть числом");
        } catch (IllegalArgumentException exception) {
            sendError(response, HttpServletResponse.SC_BAD_REQUEST,
                    exception.getMessage());
        } catch (Exception exception) {
            log("Не удалось удалить тренировку", exception);
            sendError(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Не удалось удалить тренировку");
        }
    }

    private void sendJson(
            HttpServletResponse response,
            int status,
            Object body
    ) throws IOException {
        response.setStatus(status);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(gson.toJson(body));
    }

    private void sendError(
            HttpServletResponse response,
            int status,
            String message
    ) throws IOException {
        sendJson(response, status, Map.of("error", message));
    }
}
