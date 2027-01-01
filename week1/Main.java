package week1;

import java.io.IOException;
import java.util.Scanner;

public class Main
{

    
public void showTaskMenu(Scanner sc, TaskList list, FileStorage storage)
{
    while(true)
    {
        System.out.println("\n====== Task Manager =======");
        System.out.println("1. Add task");
        System.out.println("2. List tasks");
        System.out.println("3. Mark complete");
        System.out.println("4. Filter tasks");
        System.out.println("5. Return to main menu");

        System.out.println("Enter your choice (1-5):");
        int ch = sc.nextInt();
        sc.nextLine();

        switch (ch) {
            case 1:
                System.out.println("Enter task title:");
                String title = sc.nextLine();

                System.out.println("Enter task priority:");
                String priority = sc.nextLine();

                System.out.println("Enter task category:");
                String category = sc.nextLine();

                try {
                    list.addTask(title,
                        Priority.valueOf(priority.trim().toUpperCase()),
                        category);
                }
                catch(IllegalArgumentException e) {
                    System.out.println("Enter valid priority! (low/medium/high)");
                }
                break;

            case 2:
                list.listTask();
                break;

            case 3:
                System.out.println("Enter task id to mark complete:");
                int task = sc.nextInt();
                sc.nextLine();
                list.markComplete(task);
                break;

            case 4:
                System.out.println("\n====== Filter Tasks ======");
                System.out.println("1. Filter by category");
                System.out.println("2. Filter by priority");
                System.out.println("3. Back");

                System.out.println("Enter choice:");
                int filterChoice = sc.nextInt();
                sc.nextLine();

                switch(filterChoice) {
                    case 1:
                        System.out.println("Enter category:");
                        String filterCategory = sc.nextLine();
                        list.filterByCategory(filterCategory);
                        break;

                    case 2:
                        System.out.println("Enter priority (LOW/MEDIUM/HIGH):");
                        String filterPriority = sc.nextLine();

                        try {
                            Priority p = Priority.valueOf(
                                filterPriority.trim().toUpperCase());
                            list.filterByPriority(p);
                        }
                        catch(IllegalArgumentException e) {
                            System.out.println("Invalid priority!");
                        }
                        break;

                    case 3:
                        break;

                    default:
                        System.out.println("Enter valid choice!");
                        break;
                }
                break;

            case 5:
                try {
                    storage.storeTasks(list);
                }
                catch(IOException e) {
                    System.out.println("Failed to save!");
                }
                return;

            default:
                System.out.println("Enter valid choice!");
                break;
        }
    }
}

    




    public void showHabitMenu(Scanner sc,HabitTracker tracker,FileStorage storage)
    {
        
        int ch;

        while(true){

        
        System.out.println("\n========= Habit Tracker =========\n");
        System.out.println("1.Add habit\n2.Mark Done\n3.List Habits\n4.Return to main menu");
        System.out.println("Enter choice:");

        ch = sc.nextInt();
        sc.nextLine();

        switch (ch) {
            case 1:
                System.out.println("Enter habit name:");
                String name = sc.nextLine();
                tracker.addHabit(name);
                break;
            
            case 2:
                System.out.println("Enter id to mark done:");
                int id = sc.nextInt();
                tracker.markTodayComplete(id);
                break;

            case 3:
                tracker.listHabits();
                break;

            case 4:
                try{
                    storage.storeHabits(tracker);
                }
                catch(IOException e)
                {
                    System.out.println("Failed to save!");;
                }
                return;

            default:
                System.out.println("Enter valid choice!");
                break;
            }
            
        }
         
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Main newMain = new Main();
        HabitTracker tracker = new HabitTracker();
        TaskList list = new TaskList();
        FileStorage storage = new FileStorage();

        try{
            storage.loadTasks(list);
            storage.loadHabits(tracker);
        }
        catch(IOException e)
        {
            System.out.println("Failed to load");
        }

        while(true)
       {
            System.out.println("\n############\n");
            System.out.println("1.Task Manager\n2.Habit Tracker\n3.Exit");
            System.out.println("Enter choice:");

            int ch = sc.nextInt();
            
            switch (ch) {
                case 1:
                    newMain.showTaskMenu(sc,list,storage);
                    break;
                case 2:
                    newMain.showHabitMenu(sc,tracker,storage);
                    break;
                case 3:
                    sc.close();
                    return ;
                default:
                    System.out.println("Enter valid choice!");
                    break;
            }
       }
    }  
}