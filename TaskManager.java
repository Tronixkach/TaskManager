package javaLearning.TaskManager;

import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TaskManager {

    private final  Map<Integer, Task> tasks = new HashMap<>();
    private final Storage storage;
    private int notedTask =0;
    TaskManager(Storage storage){ this.storage = storage;}

    void addTask(String title)
    {
        notedTask++;
        Task task = new Task(notedTask, title);
        tasks.put(notedTask, task);
    }

    void remove(int id) throws TaskNotFoundException {
        try {
            if (!tasks.containsKey(id)) {
                throw new TaskNotFoundException(id);
            }
            tasks.remove(id);
        }catch (TaskNotFoundException e){}
    }

    void changeStatus(int id, Status status) throws TaskNotFoundException {
        try {
            Task task = tasks.get(id);
            if (task == null) {
                throw new TaskNotFoundException(id);
            } else {
                task.setTaskStatus(status);
                tasks.replace(task.getID(), task);
            }
        }catch(TaskNotFoundException e) {}
        }
    public Collection<Task> getAll()
    {
        return tasks.values();
    }

    public void load() throws IOException {
        List<Task> loaded = storage.load();
        tasks.clear();
        notedTask = 0;
        for (Task task : loaded) {
            tasks.put(task.getID(), task);
            if (task.getID() > notedTask) {
                notedTask = task.getID();
            }
        }
        for(Task task : tasks.values())
        {
            System.out.println(task);
        }

    }

    public void save() throws IOException { storage.save(tasks.values()); }
}
