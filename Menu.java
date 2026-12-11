package javaLearning.TaskManager;

public class Menu {

    void getMenu()
    {
        System.out.println("\n               MENU");
        System.out.println("1.View all tasks ");
        System.out.println("2.Create new task");
        System.out.println("3.Change the status of a task");
        System.out.println("4.Delete task");
        System.out.println();
        System.out.println("***************************************************");
        System.out.println("5.Save all tasks \n" +
                            "(Use this when you changed status or add new task) ");
        System.out.println("\n6.Exit");
    }
}
