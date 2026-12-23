package week1;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TaskList list = new TaskList();

         int ch ;
        while(true)
        {
            System.out.println("======Task Manager=======");
            System.out.println("1.add task\n2.list tasks\n3.mark complete\n4.exit");
            System.out.println("Enter your choice(1-4)");
            ch = sc.nextInt();
            sc.nextLine();
            if(!(ch>=1 && ch <=4))
            {
                System.out.println("Enter valid choice!");
                continue;
            }   
            else
            {
                switch (ch) {
                    case 1:
                        System.out.println("Enter task title");
                        String title = sc.nextLine();
                        System.out.println("Enter task priority:");
                        String priority = sc.next();
                        list.addTask(title, priority);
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
                        System.out.println("Quitting");
                        sc.close();
                        return;
                    default:
                        break;
                }
            }         
        }
    }
}