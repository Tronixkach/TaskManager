package javaLearning.TaskManager;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InputMismatchException, TaskNotFoundException {
        boolean isRunning = true;
        Menu menu = new Menu();
        int choice = 0;
        int howMuchTasks = 0;
        String filePath = "javaLearning/TaskManager/Tasks.txt";
        Status status = Status.valueOf("TODO");
        FileStorage fileStorage = new FileStorage(filePath);
        TaskManager taskManager = new TaskManager(fileStorage);
        Scanner scanner = new Scanner(System.in);
        int id;

        System.out.println("**********************************");
        System.out.println("           TASK MANAGER");
        System.out.println("**********************************");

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
                    taskManager.load();
                    break;
                case 2:
                    System.out.print("Enter the task: ");
                    String title = scanner.nextLine();
                    taskManager.addTask(title);

                    break;
                case 3:
                    System.out.println("Enter which task you want change(id) and status ");
                    System.out.print("Enter id: ");
                    try {
                        id = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Enter the status(1. DONE, 2. TODO, 3. IN_PROGRESS) Write number: ");
                        int sts = Integer.parseInt(scanner.nextLine().trim());
                        switch (sts) {
                            case 1:
                                status = Status.valueOf("DONE");
                                taskManager.changeStatus(id, status);
                                break;
                            case 2:
                                status = Status.valueOf("TODO");
                                taskManager.changeStatus(id, status);
                                break;
                            case 3:
                                status = Status.valueOf("IN_PROGRESS");
                                taskManager.changeStatus(id, status);
                                break;
                            default:
                                System.out.println("In the next time write only 1, 2, 3");
                                continue;
                        }
                    }catch(Exception e )
                    {
                        System.out.println("Write number \n");
                    }
                    break;
                case 4:
                    try {
                        System.out.print("Enter which task you want to delete(id): ");
                        id = Integer.parseInt(scanner.nextLine().trim());
                        taskManager.remove(id);
                    }catch(Exception e )
                    {
                        System.out.println("Write number \n");
                    }
                    break;
                case 5:
                    taskManager.save();
                    System.out.println("These tasks is saved");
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
