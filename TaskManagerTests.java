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
    void save_thenLoad_keepsAllFields() throws StorageException {
        Storage storage = new FileStorage(filePath);
        storage.save(List.of(new Task(7, "Buy milk; and bread", Status.DONE)));

        Task loaded = storage.load().get(0);
        Assertions.assertEquals(7, loaded.getID());
        Assertions.assertEquals("Buy milk; and bread", loaded.getTitle());
        Assertions.assertEquals(Status.DONE, loaded.getTaskStatus());
    }


    @Test
    void changeStatus_updatesStatus() throws Exception {
        taskManager.addTask("A");
        taskManager.changeStatus(1, Status.DONE);
        Assertions.assertEquals(Status.DONE, taskManager.getAll().iterator().next().getTaskStatus());
    }

    @Test
    void saveAndLoad_continuesIdsAfterReload() throws Exception {
        taskManager.addTask("A");
        taskManager.addTask("B");
        taskManager.save();

        TaskManager reloaded = new TaskManager(new FileStorage(filePath));
        reloaded.load();
        reloaded.addTask("C");

        Assertions.assertEquals(3, reloaded.getAll().size()); // без виправлення id було б 2
    }
}