package week1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class FileStorage {

public void storeTasks(TaskList list) throws IOException
    {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("tasks.txt")))
        {
            for (Task task : list.taskList) {
                String line = task.id +"|"
                                +task.title+"|"
                                +task.priority+"|"
                                +task.completed+"|"
                                +task.category+"\n";
                writer.write(line);
            }
        }
    }


    public void storeHabits(HabitTracker tracker) throws IOException
    {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("habits.txt")))
        {
            for(Habit habit:tracker.habitList)
            {
                String line = habit.id+"|"+
                                habit.name+"|"+
                                habit.currentStreak+"|"+
                                habit.lastCompletionDate+"|"+
                                habit.longestStreak+"\n";
                
                writer.write(line);
            }
            

        }
    }

    public  void loadTasks(TaskList list) throws IOException
    {
        try(BufferedReader reader = new BufferedReader(new FileReader("tasks.txt"))) 
        {
            String line ;
            while ( ( line = reader.readLine()) != null) {
                
                String[] fields = line.split("\\|");

                int id = (Integer.parseInt(fields[0]));
                String title = fields[1];
                Priority priority = Priority.valueOf(fields[2]);
                boolean completed = Boolean.parseBoolean(fields[3]);
                String category = fields[4];
                 
                Task task = new Task(id, title, priority, completed, category);
                list.taskList.add(task);
                list.taskCount++;
                
            }
            System.out.println("Tasks loaded from file!");
        }
    }
}
