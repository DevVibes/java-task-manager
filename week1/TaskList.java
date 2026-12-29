package week1;

import java.util.ArrayList;
import java.util.Comparator;


class CompareStatus implements Comparator<Task>
{
    @Override
    public int compare(Task t1, Task t2)
    {
        if(t1.completed == t2.completed)
            return 0;
        else if(t1.completed== false && t2.completed == true)
            return -1;
        else
            return 1;
    }
}


public class TaskList {
    ArrayList<Task> taskList;
    int taskCount;

    TaskList() {
        taskList = new ArrayList<>();
        taskCount = 0;

    }

    public void addTask(String title, Priority priority, String category) {
        int nextId = ++taskCount;
        Task task = new Task(nextId, title, priority, false, category);
        taskList.add(task);
        System.out.println("Task added Successfully!");
        
    }

    public void listTask() {
        if (taskCount == 0)
            System.out.println("No Task in List!");

        else {

            taskList.sort(new CompareStatus());

            System.out.println("======Tasks=====");

            for (Task task : taskList) {
                System.out.print("ID: " + task.id);
                System.out.print(" | Title: " + task.title);
                System.out.print(" | Priority: " + task.priority);
                System.out.print(" | Status: " + 
                (task.completed ? "[DONE]" : "[PENDING]")+"\n");
            }
        }
    }


    public void markComplete(int id) {
        for (Task task : taskList) {
            if (task.id == id) {
                if (!task.completed) {
                    task.completed = true;
                    System.out.println("Task marked as completed!");
                    return;
                } else {
                    System.out.println("Task is already completed!");
                    return;
                }
            }
        }
        System.out.println("Task not found!");
    }
}
