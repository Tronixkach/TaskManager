package javaLearning.TaskManager;

import java.util.Collection;
import java.util.List;

public interface Storage {
    List<Task> load() throws StorageException;
    void save(Collection<Task> tasks) throws StorageException;
}
