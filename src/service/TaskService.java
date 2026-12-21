package service;

import entity.Task;
import repository.TaskRepository;

import java.util.Objects;

import java.util.List;

import java.util.Scanner;

public class TaskService {
    private TaskRepository taskRepository = new TaskRepository();

    public void addNewTask(Task task) {
        taskRepository.save(task);
    }

    public void changeTask(Long id, Task task) {
        task.setTaskId(id);
        taskRepository.changeById(task.getTaskId(), task);
    }

    public void setTaskComplete(Long id, boolean taskIsComplete) {
        for (Task task : getTasksList()) {
            if (Objects.equals(task.getTaskId(), id)) {
                task.setTaskIsComplete(taskIsComplete);
            }
        }
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    public List<Task> getTasksList() {
        return taskRepository.getAll();
    }

    public Long inputTaskId(Scanner scanner) {
        while (true) {
            if (scanner.hasNextLong()) {
                Long id = scanner.nextLong();
                scanner.nextLine();
                return id;
            } else {
                scanner.nextLine(); // 0 - Task not found
                return 0L;
            }
        }
    }

    public boolean taskIsFounded(Long id) {
        for (Task task : getTasksList()) {
            if (Objects.equals(task.getTaskId(), id)) {
                return true;
            }
        }
        return false;
    }
}

