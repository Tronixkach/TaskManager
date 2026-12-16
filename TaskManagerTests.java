package javaLearning.TaskManager;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;

class TaskManagerTests {

    @TempDir
    Path tempDir;


    private TaskManager taskManager ;
    private String filePath;

    @BeforeEach
    void setUp() {
        String filePath = tempDir.resolve("Test.txt").toString();
        taskManager = new TaskManager(new FileStorage(filePath));
        filePath = tempDir.resolve("Test.txt").toString();
    }



    @Test
    public void remove_throwsWhenIdNotFound()
    {
        int id = 3;

        Exception exception = assertThrows(TaskNotFoundException.class, () ->{
            taskManager.remove(id);
        });
        Assertions.assertEquals("Task " + id + " not found", exception.getMessage());
    }

    @Test
    public void changeStatusException()
    {
        int id = 3;

        Exception exception = assertThrows(TaskNotFoundException.class, () ->{
            taskManager.changeStatus(id, Status.DONE);
        });
        Assertions.assertEquals("Task " + id + " not found", exception.getMessage());
    }

    @Test
    public void saveException()
    {
        String badPath = tempDir.resolve("no_such_folder").resolve("Test.txt").toString();
        Storage badStorage = new FileStorage(badPath);
        List<Task> tasks = new ArrayList<>();

        StorageException exception = assertThrows(StorageException.class, () -> {
           badStorage.save(tasks);
        });
        Assertions.assertEquals("Could not write " + badPath, exception.getMessage());
        Assertions.assertInstanceOf(IOException.class, exception.getCause());
    }
}