package repository;

import entity.Task;

import java.util.List;
import java.util.ArrayList;
import java.util.TreeMap;

public class TaskRepository implements CRUDRepository<Task> {
    private final TreeMap<Long, Task> map = new TreeMap<>();

    public TaskRepository() {

    }

    @Override
    public void save(Task task) {
        if (map.isEmpty()) {
            task.setTaskId(1L);
            map.put(task.getTaskId(), task);
        } else {
            Long lastId = map.lastKey();
            task.setTaskId(lastId + 1L);
            map.put(task.getTaskId(), task);
        }
    }

    @Override
    public Task findById(Long id) {
        return map.get(id);
    }

    @Override
    public void changeById(Long id, Task task) {
        map.put(id, task);
    }

    @Override
    public void deleteById(Long id) {
        map.remove(id);
    }

    @Override
    public List<Task> getAll() {
        return new ArrayList<>(map.values());
    }

    @Override //idk
    public boolean exitById(Long id) {
        return false;
    }

    @Override
    public String getFullName() {
        return "xypm";
    }
}
