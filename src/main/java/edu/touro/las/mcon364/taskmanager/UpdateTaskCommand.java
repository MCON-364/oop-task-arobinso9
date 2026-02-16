package edu.touro.las.mcon364.taskmanager;

import java.util.Optional;

//we need to add either final, sealed, or non-sealed into classes that are permitted to extend
//our sealed interface Command
public final class UpdateTaskCommand implements Command {
    private final TaskRegistry registry;
    private final String taskName;
    private final Priority newPriority;

    public UpdateTaskCommand(TaskRegistry registry, String taskName, Priority newPriority) {
        this.registry = registry;
        this.taskName = taskName;
        this.newPriority = newPriority;
    }

    // registry.get(taskName)	Returns an Optional<Task> (the "box").
    // .orElseThrow(...)	Java checks if the box contains a value.
    //.orElseThrow() tells Java: Try to open the box. If there is a task inside, give it to me.
    // If the box is empty, stop everything and throw this specific exception.
    public void execute() {
        // NOTE: This demonstrates old-style null checking
        // Students should refactor to use Optional and custom exceptions
        Task existing = registry.get(taskName)
                .orElseThrow(() -> new TaskNotFoundException("Task '" + taskName + "' not found"));
        //Since the Task is now a Record, we need to use .name instead of getName()
        // Create a new task with updated priority (tasks are immutable)
        Task updated = new Task(existing.name(), newPriority);
        registry.add(updated);  // This replaces the old task
    }
}

//BEFORE
//public void execute() {
//    // NOTE: This demonstrates old-style null checking
//    // Students should refactor to use Optional and custom exceptions
//    Task existing = registry.get(taskName);
//    if (existing == null) {
//        // Currently just silently fails - should throw a custom exception!
//        System.err.println("Warning: Task '" + taskName + "' not found. Update ignored.");
//        return;
//    }
// Create a new task with updated priority (tasks are immutable)
//     Task updated = new Task(existing.getName(), newPriority);
//     registry.add(updated);  // This replaces the old task
//    }
