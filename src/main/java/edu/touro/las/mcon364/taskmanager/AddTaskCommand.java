package edu.touro.las.mcon364.taskmanager;

//we need to add either final, sealed, or non-sealed into classes that are permitted to extend
//our sealed interface Command
public final class AddTaskCommand implements Command {
    private final TaskRegistry registry;
    private final Task task;

    public AddTaskCommand(TaskRegistry registry, Task task) {
        this.registry = registry;
        this.task = task;
    }

    public void execute() {
        if (registry.get(task.name()).isPresent()){
            throw new DuplicateTaskException("Task '" + task + "' already exists");
        }
        registry.add(task);
    }
}
