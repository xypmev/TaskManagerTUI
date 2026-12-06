package service;

import entity.Task;
import repository.TaskRepository;

import javax.lang.model.type.NullType;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

import java.util.Random;

public class TaskService {
    private TaskRepository taskRepository = new TaskRepository();

    public void addNewTask(Task task) {
        taskRepository.save(task);
    }

    public void changeTask(Long id, Task task) {
        task.setTaskId(id);
        taskRepository.changeById(task.getTaskId(), task);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    public List<Task> getTasksList() {
        return taskRepository.getAll();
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

