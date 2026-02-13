package edu.touro.las.mcon364.taskmanager;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
//UP TO 4.3
public class TaskRegistry {
    private final Map<String, Task> tasks = new HashMap<>();

    public void add(Task task) {
        tasks.put(task.getName(), task);
    }

    //we MUST use the get method ( part of collections framework) for maps and lists in Java.
    //we use [ ] in Python to access values in Maps and Dicts, but in Java we
    // only use [ ] for arrays
    // AFTER:
    public Optional<Task> get(String name) {
        return Optional.ofNullable(tasks.get(name));
    }

    public void remove(String name) {
        tasks.remove(name);
    }

    public Map<String, Task> getAll() {
        return tasks;
    }
}
//BEFORE
//public Task get(String name) {
//    return tasks.get(name);
//}