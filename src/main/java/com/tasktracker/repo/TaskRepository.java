
package com.tasktracker.repo;

import com.tasktracker.model.Task;
import java.util.List;

public interface TaskRepository {

    void save(Task task);
    Task findById(int id);
    List<Task> findAll();
    void delete(int id);
    void updateStatus(int id, String status);
}
