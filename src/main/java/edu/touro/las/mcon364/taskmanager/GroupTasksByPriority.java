package edu.touro.las.mcon364.taskmanager;

import java.util.*;
import java.util.stream.Collectors;

public final class GroupTasksByPriority implements Command{
    TaskRegistry registry;
    public GroupTasksByPriority(TaskRegistry registry){
          this.registry = registry;
    }

    public void execute() {
        Map<Priority, List<Task>> groupedByPriority = registry.getTasksByPriority();
        groupedByPriority.forEach((priority, taskList) ->
                System.out.println(priority + ": " + taskList));
    }
}


// BEFORE I CONVERTED INTO ONE LINE ( in TaskManager )
//public  void execute(){
//    // we need to create a Map that will store our Tasks grouped by Priority
//    // so the Key will be the Priority, and the value will be a List of Tasks
//    Map<Priority, List<Task>> groupedByPriority= new HashMap<>();
//    // we need to get all the tasks from the registry
//    Map<String, Task> OG_task_Map = registry.getAll();
//    // we are looping thru and getting all the tasks (which is why we did .values()).
//    // we dont care about the names now...
//    for (Task task:  OG_task_Map.values()){
//        // we get the priority of the current task
//        Priority p = task.priority();
//        // if we already have a list started for this priority then we add the Task
//        // to the List associated with it. if not- we create a new list and add it
//        if (groupedByPriority.containsKey(p)) {
//            List<Task> existingList = groupedByPriority.get(p);
//            existingList.add(task);
//        } else {
//            List<Task> newList = new ArrayList<>();
//            newList.add(task);
//            groupedByPriority.put(p, newList);
//        }

