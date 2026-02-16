package edu.touro.las.mcon364.taskmanager;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Command implementations.
 * After sealing the Command interface and refactoring, these tests should still pass.
 */
// since we refactored and now return Optional <Task> instead of regular task:
// we need to "unwrap" the Optional in the tests using .get() (since these are tests
// and we expect the value to be there) or .orElseThrow().
// so we change this: assertEquals(Priority.HIGH, registry.get("Task").priority(), ...);
// to this: assertEquals(Priority.HIGH, registry.get("Task").get().priority(), ...);
// change any asserNulls , to assertTrue or something else bc we are dealing with Optional boxes
class CommandTest {
    private TaskRegistry registry;

    @BeforeEach
    void setUp() {
        registry = new TaskRegistry();
    }

    @Test
    @DisplayName("AddTaskCommand should add task to registry")
    void testAddTaskCommand() {
        Task task = new Task("New task", Priority.MEDIUM);
        Command command = new AddTaskCommand(registry, task);

        command.execute();
        Optional <Task> retrieved= registry.get("New task");
        assertTrue(retrieved.isPresent(), "Task should be in registry after AddTaskCommand");
        assertEquals(task, retrieved.get(), "Added task should match");
    }

    @Test
    @DisplayName("AddTaskCommand should replace existing task with same name")
    // Since I made an exception for this, an exception will be thrown for adding duplicate tasks
    void testAddTaskCommandReplacement() {
        Task originalTask = new Task("Task", Priority.LOW);
        Task replacementTask = new Task("Task", Priority.HIGH);

        new AddTaskCommand(registry, originalTask).execute();
        assertThrows(DuplicateTaskException.class, () -> {
            new AddTaskCommand(registry, replacementTask).execute();
        });

    }

    @Test
    @DisplayName("RemoveTaskCommand should remove task from registry")
    void testRemoveTaskCommand() {
        registry.add(new Task("To be removed", Priority.HIGH));

        Command command = new RemoveTaskCommand(registry, "To be removed");
        command.execute();

        assertTrue(registry.get("To be removed").isEmpty(), "Task should be removed from registry");
    }

    @Test
    @DisplayName("RemoveTaskCommand on non-existent task should not throw")
    void testRemoveTaskCommandNonExistent() {
        Command command = new RemoveTaskCommand(registry, "Non-existent");

        assertThrows(TaskNotFoundException.class, () -> command.execute());
    }

    @Test
    @DisplayName("UpdateTaskCommand should update existing task priority")
    void testUpdateTaskCommand() {
        registry.add(new Task("Update me", Priority.LOW));

        Command command = new UpdateTaskCommand(registry, "Update me", Priority.HIGH);
        command.execute();

        Optional<Task> updated = registry.get("Update me");
        assertTrue(registry.get("Non-existent").isEmpty());
        assertEquals(Priority.HIGH, updated.get().priority(), "Priority should be updated to HIGH");
    }

    @Test
    @DisplayName("UpdateTaskCommand should preserve task name")
    void testUpdateTaskCommandPreservesName() {
        registry.add(new Task("Important task", Priority.MEDIUM));

        Command command = new UpdateTaskCommand(registry, "Important task", Priority.LOW);
        command.execute();

        Task updated = registry.get("Important task").get();
        assertEquals("Important task", updated.name(), "Task name should be preserved");
    }

    @Test
    @DisplayName("UpdateTaskCommand on non-existent task should not throw (pre-refactor)")
    void testUpdateTaskCommandNonExistent() {
        Command command = new UpdateTaskCommand(registry, "Non-existent", Priority.HIGH);

        // Pre-refactor: this should not throw, just print a warning
        // after refacroring: we change the assertDoesNotThrow to assertThrows
        assertThrows(TaskNotFoundException.class, () -> command.execute());

        // Task should not be created
        assertTrue(registry.get("Non-existent").isEmpty(),
                "Non-existent task should not be created by update");
    }

    @Test
    @DisplayName("UpdateTaskCommand should allow changing priority from HIGH to LOW")
    void testUpdateTaskCommandPriorityDecrease() {
        registry.add(new Task("Flexible", Priority.HIGH));

        new UpdateTaskCommand(registry, "Flexible", Priority.LOW).execute();

        assertEquals(Priority.LOW, registry.get("Flexible").get().priority(),
                "Should allow decreasing priority");
    }

    @Test
    @DisplayName("UpdateTaskCommand should allow changing priority from LOW to HIGH")
    void testUpdateTaskCommandPriorityIncrease() {
        registry.add(new Task("Urgent", Priority.LOW));

        new UpdateTaskCommand(registry, "Urgent", Priority.HIGH).execute();

        assertEquals(Priority.HIGH, registry.get("Urgent").get().priority(),
                "Should allow increasing priority");
    }
}

