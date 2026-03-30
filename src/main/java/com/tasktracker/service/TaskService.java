
package com.tasktracker.service;

import com.tasktracker.model.Task;
import com.tasktracker.repo.TaskRepository;

import java.util.List;

public class TaskService {

    private final TaskRepository repo;
    private int idCounter = 1;

    public TaskService(TaskRepository repo) { this.repo = repo; }

    public void addTask(String title, String desc) {
        repo.save(new Task(idCounter++, title, desc, "PENDING"));
    }

    public List<Task> getTasks() {
        return repo.findAll();
    }

    public void markCompleted(int id) {
        Task task = repo.findById(id);
        if (task == null) {
            System.out.println("Task not found!");
            return;
        }
        repo.updateStatus(id, "COMPLETED");
        System.out.println("Task Completed!");
    }

    public void delete(int id) {
        Task task = repo.findById(id);
        if (task == null) {
            System.out.println("Task not found!");
            return;
        }
        repo.delete(id);
        System.out.println("Task Deleted!");
    }
}
