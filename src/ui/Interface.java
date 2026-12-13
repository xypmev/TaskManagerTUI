package ui;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

import java.util.Scanner;

import entity.Task;
import service.TaskService;

public class Interface {
    private final TaskService taskService = new TaskService();
    private final Scanner scanner = new Scanner(System.in);

    private boolean isRunning = true;

    public void runUi() {
        System.out.println("TaskManagerTUI");
        while (isRunning) {
            System.out.println("Введите действие (? - справка)");
            String choice = scanner.nextLine().trim().toLowerCase();
            switch (choice) {
                case "1" -> enterTaskInfo();
                case "2" -> printAllTasks();
                case "3" -> changeTaskInfo();
                case "4" -> setTaskComplete();
                case "5" -> removeTask();
                case "0" -> exitUi();
                case "?" -> getInfo();
                default -> invalidCommand();
            }
        }
    }

    private void enterTaskInfo() {
        System.out.println("---Создание задачи---");
        System.out.print("Введите название задачи: ");
        String taskName = scanner.nextLine();
        System.out.print("Введите описание задачи: ");
        String taskDescription = scanner.nextLine();
        if (!taskName.isEmpty() && !taskDescription.isEmpty()) {
            createNewTask(taskName, taskDescription);
            System.out.println("Задача успешно создана!");
        } else {
            System.out.println("Название или описание задачи пустое. Попробуйте снова");
        }
    }

    private void createNewTask(String taskName, String taskDescription) {
        Task task = new Task(taskName, taskDescription);
        taskService.addNewTask(task);
    }

    private void changeTaskInfo() {
        System.out.println("---Изменение задачи---");
        if (!tasksListIsEmpty()) {
            System.out.print("Введите ID задачи которую хотите изменить: ");
            Task foundTask = null;
            Long id = taskService.inputTaskId();
            if (id > 0) {
                foundTask = taskService.findTaskById(id);
            }
            if (foundTask != null) {
                System.out.print("Введите новое название задачи: ");
                String taskName = scanner.nextLine().trim();
                System.out.print("Введите новое описание задачи: ");
                String taskDescription = scanner.nextLine().trim();
                Task task = new Task(taskName, taskDescription);
                taskService.changeTask(id, task);
                System.out.println("Задача успешно изменена!");
            } else if (id == 0) {
                System.out.println("ID должен быть цифрой или числом");
            } else {
                System.out.println("Задача не найдена:(");
            }

        } else {
            System.out.println("Список задач пуст");
        }
    }

    private void removeTask() {
        System.out.println("---Удаление задачи---");
        if (!tasksListIsEmpty()) {
            System.out.print("Введите ID задачи которую хотите удалить: ");
            Task foundTask = null;
            Long id = taskService.inputTaskId();
            if (id > 0) {
                foundTask = taskService.findTaskById(id);
            }
            if (foundTask != null) {
                taskService.deleteTask(id);
                System.out.println("Задача успешно удалена!");
            } else if (id == 0) {
                System.out.println("ID должен быть цифрой или числом");
            } else {
                System.out.println("Задача не найдена:(");
            }
        } else {
            System.out.println("Список задач пуст");
        }
    }

    private void setTaskComplete() {
        System.out.println("---Изменение статуса задачи---");
        if (!tasksListIsEmpty()) {
            Task foundTask = null;
            System.out.print("Введите ID задачи, статус которой хотите изменить: ");
            Long id = taskService.inputTaskId();
            foundTask = taskService.findTaskById(id);
            if (foundTask != null) {
                System.out.print("Введите статус задачи (Да - выполнено | Нет - невыполнено): ");
                String taskIsComplete = scanner.nextLine().trim();
                if ("Да".equals(taskIsComplete) || "да".equals(taskIsComplete)) {
                    taskService.setTaskComplete(id, true);
                    System.out.println("Статус задачи успешно изменен!");
                } else if ("Нет".equals(taskIsComplete) || "нет".equals(taskIsComplete)) {
                    taskService.setTaskComplete(id, false);
                    System.out.println("Статус задачи успешно изменен!");
                } else {
                    System.out.println("Введены неверные параметры, попробуйте снова");
                }
            } else {
                System.out.println("Задача не найдена");
            }
        } else {
            System.out.println("Список задач пуст:(");
        }
    }

    private void printAllTasks() {
        if (!tasksListIsEmpty()) {
            String taskIsComplete = null;
            for (Task task : taskService.getTasksList()) {
                System.out.println("---Просмотр задачи---");
                System.out.println("Название: " + task.getTaskName());
                System.out.println("Описание: " + task.getTaskDescription());
                if (task.getTaskIsComplete() == true) {
                    taskIsComplete = "Выполнено";
                }
                if (task.getTaskIsComplete() == false) {
                    taskIsComplete = "Невыполнено";
                }
                System.out.println("Статус задачи: " + taskIsComplete);
                System.out.println("ID: " + task.getTaskId());
            }
        } else {
            System.out.println("Список задач пуст:(");
        }
    }

    private void getInfo() {
        System.out.println("""
                ---Справка---
                1 - Создать задачу
                2 - Просмотр всех задач
                3 - Изменить задачу
                4 - Пометить выполнение задачи (да/нет)
                5 - Удалить задачу
                0 - Выход
                ? - Информация (Вы уже здесь)
                """);
    }

    private boolean tasksListIsEmpty() {
        return taskService.getTasksList().isEmpty();
    }

    private void invalidCommand() {
        System.out.println("Неверная команда");
    }

    private void exitUi() {
        System.out.println("Выход из программы...");
        isRunning = false;
    }

}
