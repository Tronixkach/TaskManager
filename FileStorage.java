package javaLearning.TaskManager;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class FileStorage implements  Storage{
    private Path path;


    FileStorage(String path)
    {
        this.path = Path.of(path);
    }
    @Override
    public List<Task> load(){
        List<Task> tasks = new ArrayList<>();
        Task task;
        if(Files.notExists(path) || !Files.isRegularFile(path))
        {
            System.out.println("File not found");
        }
        else {
            try (BufferedReader reader = new BufferedReader(new FileReader(path.toFile()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if(line.isBlank()){continue;}
                    String[] pairs = line.split(";", 3);
                    task = new Task(Integer.parseInt(pairs[0]), pairs[2], Status.valueOf(pairs[1]));
                    tasks.add(task);
                }
            } catch (FileNotFoundException e) {
                System.out.println("File not found");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return tasks;
    }


    @Override
    public void save(Collection<Task> tasks) throws IOException {
        if(Files.notExists(path) || !Files.isRegularFile(path))
        {
            Files.createFile(path);
        }
        try(BufferedWriter writer = Files.newBufferedWriter(path))
        {
            for(Task task : tasks)
            {
                writer.write(task.getID() +";" + task.getTaskStatus() + ";" + task.getTitle());
                writer.newLine();
            }
        }catch(IOException e)
        {
            System.out.println("Could not write " );
        }

    }
}
