package javaLearning.TaskManager;

public class TaskNotFoundException extends Throwable {
    public TaskNotFoundException(int id)
    {
        System.out.println("\n **** CANNOT FIND " + id + " ****");
    }
}
