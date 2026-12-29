package week1;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Habit {
    int id;
    String name;
    int currentStreak;
    LocalDate lastCompletionDate;
    int longestStreak;
    
    Habit(int id, String name)
    { 
        this.id = id;
        this.name = name;
        this.currentStreak = 0;
        this.lastCompletionDate = null;
        this.longestStreak = 0;

    }

    Habit(int id, String name, int currentStreak, LocalDate lastCompletionDate, int longestStreak)
    {
        this.id = id;
        this.name = name;
        this.currentStreak = currentStreak;
        this.lastCompletionDate = lastCompletionDate;
        this.longestStreak = longestStreak;
    } 


    public void markComplete()
    { 
        LocalDate today = LocalDate.now();
        if(lastCompletionDate == null)
        {
            lastCompletionDate =  today;
            currentStreak++;
        }

        else
        {
            long gap = ChronoUnit.DAYS.between(lastCompletionDate,today);

        if(gap == 0)
        {
            System.out.println("Already marked completed!");
            return ;
        }
            

        else if(gap ==1){
            currentStreak++;
        }

        else    
        {
            currentStreak=1;
        }
            System.out.println("Marked Comple");

            lastCompletionDate = today;
        }
        
        if(currentStreak > longestStreak)
                longestStreak = currentStreak;
    }    
}
    