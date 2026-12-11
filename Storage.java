package javaLearning.TaskManager;

import java.io.IOException;
import java.util.Collection;
import java.util.List;

public interface Storage {
    List<Task> load();
    void save(Collection<Task> tasks) throws IOException;
}
