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
        filePath = tempDir.resolve("Test.txt").toString();
        taskManager = new TaskManager(new FileStorage(filePath));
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

    @Test
    public void load_Loading_Tasks() throws StorageException {
        Storage storage = new FileStorage(filePath);
        List<Task> tasks = new ArrayList<>();
        Assertions.assertEquals(tasks,storage.load(), "Something wrong with load");
    }

    @Test
    public void save_Saving_Tasks() throws StorageException {
        List<Task> tasks = new ArrayList<>(List.of(new Task(1, "adasda")));

        Storage storage = new FileStorage(filePath);
        Assertions.assertDoesNotThrow(() -> storage.save(tasks));

        Assertions.assertEquals(1, storage.load().size(), "Problem with saving");
    }
}