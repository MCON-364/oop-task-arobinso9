package edu.touro.las.mcon364.taskmanager;
//BEFORE

//public interface Command {
//    void execute();
//}

//AFTER
// sealing is safer bc we are specifying exactly who can extend the interface

public sealed interface Command
    permits AddTaskCommand, RemoveTaskCommand, UpdateTaskCommand, GroupTasksByPriority {
    void execute();
}
