package javaLearning.TaskManager;

public class TaskNotFoundException extends Exception {
    public TaskNotFoundException(int id) {
        super("Task " + id + " not found");
    }
}
