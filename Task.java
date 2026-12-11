package javaLearning.TaskManager;

public class Task {
    private int id;
    private Status taskStatus;
    private String title;

    Task(int id,  String title)
    {

        this.id = id;
        this.taskStatus = Status.TODO;
        this.title = title;
    }
    Task(int id, String title, Status taskStatus)
    {
        this.id = id;
        this.title = title;
        this.taskStatus = taskStatus;
    }

    public int getID() {return id;}
    public Status getTaskStatus() {return taskStatus;}
    public String getTitle(){return title;}
    void setTaskStatus(Status status){this.taskStatus = status;}

    @Override
    public String toString()
    {
        return this.id + " | " + this.title + " ( " + this.taskStatus + " )";
    }
}
