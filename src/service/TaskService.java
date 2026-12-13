package service;

import entity.Task;
import repository.TaskRepository;

import javax.lang.model.type.NullType;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

import java.util.Scanner;

public class TaskService {
    private TaskRepository taskRepository = new TaskRepository();
    private Scanner scanner = new Scanner(System.in);

    public void addNewTask(Task task) {
        taskRepository.save(task);
    }

    public void changeTask(Long id, Task task) {
        task.setTaskId(id);
        taskRepository.changeById(task.getTaskId(), task);
    }

    public void setTaskComplete(Long id, boolean taskIsComplete) {
        Task task = findTaskById(id);
        task.setTaskIsComplete(taskIsComplete);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    public List<Task> getTasksList() {
        return taskRepository.getAll();
    }

    public Long inputTaskId() {
        while (true) {
            if (scanner.hasNextLong()) {
                Long id = scanner.nextLong();
                scanner.nextLine();
                return id;
            } else {
                scanner.nextLine();
                return 0L;
            }
        }
    }

    public Task findTaskById(Long id) {
        for (Task task : getTasksList()) {
            if (task.getTaskId() == id) {
                return task;
            }
        }
        return null;
    }
}

