package week1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;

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


    public void loadHabits(HabitTracker tracker) throws IOException
    {
        try(BufferedReader reader = new BufferedReader(new FileReader("habits.txt")))
        {
            String line;

            while((line = reader.readLine())!=null)
            {
                String[] fields = line.split("\\|");

                int id = Integer.parseInt(fields[0]);
                String name = fields[1];
                int currentStreak = Integer.parseInt(fields[2]);
                LocalDate lastCompletionDate = (fields[3].equals("null")) ? null : LocalDate.parse(fields[3]);
                int longestStreak = Integer.parseInt(fields[4]);
                
                Habit habit = new Habit(id, name, currentStreak,
                    lastCompletionDate, longestStreak);

                tracker.habitList.add(habit);
                tracker.nextId = Math.max(tracker.nextId, id);
            }
        }
    }
}
