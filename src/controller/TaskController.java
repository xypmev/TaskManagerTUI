package controller;

import entity.Task;
import service.TaskService;

public class TaskController {

    private final TaskService taskService;

    public enum taskValidationStatus {
        OK,
        NOT_FOUND,
        WRONG_INPUT,
        ERROR;
    }

    public TaskController (TaskService taskService) {
        this.taskService = taskService;
    }

    public void createNewTask(String taskName, String taskDescription) {
        Task task = new Task(taskName, taskDescription);
        taskService.addNewTask(task);
    }

    public taskValidationStatus taskValidationById (Long id) {
        boolean foundTask = false;
        if ((id == 0)) {
            return taskValidationStatus.WRONG_INPUT;
        }
        if (id > 0) {
            foundTask = taskService.taskIsFounded(id);
            if (foundTask) {
                return taskValidationStatus.OK;
            } else {
                return taskValidationStatus.NOT_FOUND;
            }
        }
        return taskValidationStatus.ERROR;
    }

//    public Task getTaskById(Long id) {
//        Task foundTask = null;
//        if (id > 0) {
//            return foundTask = taskService.taskIsFounded(id);
//        }
//        if ((id == 0) || (foundTask == null)) {
//            return;
//        }
//    }
}
