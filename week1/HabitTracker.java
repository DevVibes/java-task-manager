package week1;

import java.util.*;

public class HabitTracker {

    List<Habit> habitList = new ArrayList<>();
    int nextId = 0;

    public void addHabit(String name)
    {
        Habit habit = new Habit(++nextId, name);
        habitList.add(habit);
    }

    public void markTodayComplete(int id)
    {
        for(Habit habit : habitList)
        {
            if(habit.id == id)
            {
                habit.markComplete();
                return ;
            }
        }
    }
    

    public void listHabits(){
        if(habitList.size()!=0)
        {
            System.out.println("\n\n========HABITS=========");
            for(Habit habit: habitList)
            {
                System.out.printf("\nId:"+habit.id+" | Name:"+habit.name+" | Streak:"+
                    habit.currentStreak+" | Last Completion Date:"+habit.lastCompletionDate.toString()
                    +" | Longest Streak:"+habit.longestStreak
                );
            }
        }


    }
}
