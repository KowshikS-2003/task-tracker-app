
package com.tasktracker.repo;

import com.tasktracker.model.Task;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.util.List;

public class TaskRepositoryImpl implements TaskRepository {

    private final JdbcTemplate jdbc;

    public TaskRepositoryImpl(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    private final RowMapper<Task> mapper = (rs, row) -> new Task(
            rs.getInt("id"),
            rs.getString("title"),
            rs.getString("description"),
            rs.getString("status")
    );

    @Override
    public void save(Task task) {
        jdbc.update("INSERT INTO task (id, title, description, status) VALUES (?, ?, ?, ?)",
                task.getId(), task.getTitle(), task.getDescription(), task.getStatus());
    }

    @Override
    public Task findById(int id) {
        List<Task> result = jdbc.query("SELECT * FROM task WHERE id=?", mapper, id);
        return result.isEmpty() ? null : result.get(0);
    }

    @Override
    public List<Task> findAll() {
        return jdbc.query("SELECT * FROM task", mapper);
    }

    @Override
    public void delete(int id) {
        jdbc.update("DELETE FROM task WHERE id=?", id);
    }

    @Override
    public void updateStatus(int id, String status) {
        jdbc.update("UPDATE task SET status=? WHERE id=?", status, id);
    }
}
