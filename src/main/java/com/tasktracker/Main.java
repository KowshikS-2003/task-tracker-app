package com.tasktracker;

import com.tasktracker.model.Task;
import com.tasktracker.repo.TaskRepositoryImpl;
import com.tasktracker.service.TaskService;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setUrl("jdbc:h2:mem:taskdb;DB_CLOSE_DELAY=-1;DATABASE_TO_UPPER=false");
        ds.setDriverClassName("org.h2.Driver");

        JdbcTemplate jdbc = new JdbcTemplate(ds);

        jdbc.execute(
                "CREATE TABLE IF NOT EXISTS task (" +
                        "id INT PRIMARY KEY, " +
                        "title VARCHAR(255), " +
                        "description VARCHAR(255), " +
                        "status VARCHAR(50))"
        );

        TaskRepositoryImpl repo = new TaskRepositoryImpl(jdbc);
        TaskService service = new TaskService(repo);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Task Tracker Running...\n");

        while (true) {
            System.out.println("====== MENU ======");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int ch = readInt(scanner);

            switch (ch) {

                case 1:
                    System.out.print("Title: ");
                    String title = scanner.nextLine();

                    System.out.print("Description: ");
                    String desc = scanner.nextLine();

                    service.addTask(title, desc);
                    System.out.println("Task added!\n");
                    break;

                case 2:
                    System.out.println("---- Tasks ----");
                    List<Task> tasks = service.getTasks();

                    if (tasks.isEmpty()) {
                        System.out.println("No tasks available.\n");
                        break;
                    }

                    tasks.forEach(task ->
                            System.out.println(task.getId() + " | " + task.getTitle() + " | " + task.getStatus())
                    );
                    System.out.println();
                    break;

                case 3:
                    System.out.print("Task ID to complete: ");
                    service.markCompleted(readInt(scanner));
                    System.out.println();
                    break;

                case 4:
                    System.out.print("Task ID to delete: ");
                    service.delete(readInt(scanner));
                    System.out.println();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!\n");
            }
        }
    }

    private static int readInt(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            return -1;
        }
    }
}