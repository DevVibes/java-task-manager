package week1;

import java.util.Scanner;

public class Main
{

    public void showTaskMenu()
    {
         TaskList list = new TaskList();
        Scanner sc = new Scanner(System.in);
        
        while(true)
        {
            System.out.println("======Task Manager=======");
            System.out.println("1.add task\n2.list tasks\n3.mark complete\n4.Return to main menu");
            System.out.println("Enter your choice(1-4)");
            int ch = sc.nextInt();
            sc.nextLine();
            
                switch (ch) {
                    case 1:
                        System.out.println("Enter task title");
                        String title = sc.nextLine();
                        System.out.println("Enter task priority:");
                        String priority = sc.next();
                        System.out.println("Enter task category:");
                        sc.nextLine();
                        String category = sc.nextLine();
                        try{
                            list.addTask(title, Priority.valueOf(priority.toUpperCase()),category);
                        }
                        catch(Exception e){
                            System.out.println("Enter valid priotity!!! (low/medium/high)");
                        }
                        
                        break;
                    
                    case 2:
                        list.listTask();
                        break;
                    
                    case 3:
                        System.out.println("Enter task id to mark complete:");
                        int task = sc.nextInt();
                        list.markComplete(task);
                        break;
                    case 4:
                        System.out.println("\nQuitting...");
                        sc.close();
                        return;
                    default:
                        System.out.println("Enter valid choice!");
                        break;
                }
        }         

    }
    




    public void showHabitMenu()
    {
        Scanner sc = new Scanner(System.in);
        HabitTracker tracker = new HabitTracker();
        
        int ch;

        while(true){

        
        System.out.println("========= Habit Tracker =========");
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
                sc.close();
                return;

            default:
                System.out.println("Enter valid choice!");
                break;
            }
            
        sc.close();
        }
         
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Main newMain = new Main();

        while(true)
       {
            System.out.println("1.Task Manager\n2.Habit Tracker\n3.Exit");
            System.out.println("Enter choice:");

            int ch = sc.nextInt();
            
            switch (ch) {
                case 1:
                    newMain.showTaskMenu();
                    break;
                case 2:
                    newMain.showHabitMenu();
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