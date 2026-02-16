package edu.touro.las.mcon364.taskmanager;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class TaskRegistry {
    private final Map<String, Task> tasks = new HashMap<>();

    public void add(Task task) {
        tasks.put(task.name(), task);
    }

    //we MUST use the get method ( part of collections framework) for maps and lists in Java.
    //we use [ ] in Python to access values in Maps and Dicts, but in Java we
    // only use [ ] for arrays
    // we are getting th Task associated with a certain name
    // AFTER:
    public Optional<Task> get(String name) {
        return Optional.ofNullable(tasks.get(name));
    }

    public void remove(String name) {
        if(!tasks.containsKey(name)){
            throw new TaskNotFoundException(String.format("Task with name %s not found", name));
        }
        tasks.remove(name);
    }

    /*
    We use Optional to represent a single value that might be missing.
    However, we almost never return an Optional<Map> or Optional<List>.
    An Optional is a box used to avoid null.
    But a Map already has a built-in way to say "I have nothing": the empty Map ({})
    Optional: You have to check isPresent() before doing anything.
    Empty Map: You can loop over it, get its size (0), or check isEmpty() immediately without risk of a crash.
     */
    public Map<String, Task> getAll() {
        return tasks;
    }

    /*
     added for the GroupTasksByPriority.java
     task.values() -> Accesses the collection of Task objects in your HashMap
     .stream() -> Converts that collection into a Stream- like a moving conveyor belt
     .collect() -> gathers/collects the items from the stream
     Collectors -> a utility class with build in sorting strategies
     .groupingBy() -> a specific strategy that organizes items into a Map based on a classifier
     Task::priority -> a  Method Reference. It tells the collector which label to use for grouping.
     in this case - look at the priority() field of each task to decide which pile it goes in
     */
    public Map<Priority, List<Task>> getTasksByPriority() {
        return tasks.values().stream()
                .collect(Collectors.groupingBy(Task::priority));
    }
}
//BEFORE
//public Task get(String name) {
//    return tasks.get(name);
//}