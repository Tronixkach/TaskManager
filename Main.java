package javaLearning.TaskManager;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws StorageException, InputMismatchException, TaskNotFoundException {
        boolean isRunning = true;
        Menu menu = new Menu();
        int choice = 0;
        String filePath = "javaLearning/TaskManager/Tasks.txt";
        FileStorage fileStorage = new FileStorage(filePath);
        TaskManager taskManager = new TaskManager(fileStorage);
        Scanner scanner = new Scanner(System.in);
        int id;

        System.out.println("**********************************");
        System.out.println("           TASK MANAGER");
        System.out.println("**********************************");

        try {
            taskManager.load();
        } catch (IOException e) {
            System.out.println("Could not load tasks: " + e.getMessage());
        }

        while(isRunning)
        {
            menu.getMenu();
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            }catch(Exception e)
            {
                System.err.println(e.getMessage());
                continue;
            }
            switch(choice)
            {
                case 1:
                    if (taskManager.getAll().isEmpty()) {
                        System.out.println("No saved tasks yet.");
                    }
                    else
                    {
                        System.out.println("\n*************************");
                        for(Task task : taskManager.getAll())
                        {

                            System.out.println(task);
                        }
                        System.out.println("*************************\n");
                    }
                    break;
                case 2:
                    System.out.print("Enter the task: ");
                    String title = scanner.nextLine();
                    if(!title.isBlank()) {
                        taskManager.addTask(title);
                    }
                    else
                    {
                        System.out.println("Title is empty");
                    }
                    break;
                case 3:
                    try {
                        System.out.print("Enter id: ");
                        id = Integer.parseInt(scanner.nextLine().trim());

                        System.out.print("Enter the status (1. DONE, 2. TODO, 3. IN_PROGRESS): ");
                        int sts = Integer.parseInt(scanner.nextLine().trim());

                        Status newStatus = switch (sts) {
                            case 1 -> Status.DONE;
                            case 2 -> Status.TODO;
                            case 3 -> Status.IN_PROGRESS;
                            default -> null;
                        };

                        if (newStatus == null) {
                            System.out.println("Write only 1, 2 or 3");
                            break;
                        }

                        taskManager.changeStatus(id, newStatus);
                        System.out.println("Status changed");
                    } catch (NumberFormatException e) {
                        System.out.println("Write a number");
                    } catch (TaskNotFoundException e) {
                        System.out.println(e.getMessage());   // Task 4 not found
                    }
                    break;
                case 4:
                    try {
                        System.out.print("Enter which task you want to delete(id): ");
                        id = Integer.parseInt(scanner.nextLine().trim());
                        taskManager.remove(id);
                    } catch (NumberFormatException e) {
                        System.out.println("Write a number");
                    } catch (TaskNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 5:
                    try {
                        taskManager.save();
                        System.out.println("These tasks is saved");
                    } catch (StorageException | IOException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 6:
                    isRunning = false;
                    break;
                default:
                    System.out.println("Write right number \n");
            }

        }

        System.out.println("\n\n***Thanks you for using my programme***");
    }
}
