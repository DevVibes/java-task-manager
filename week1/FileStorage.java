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

    
}
