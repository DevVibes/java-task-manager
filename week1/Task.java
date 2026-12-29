package week1;

public class Task {
     int id;
     String title;
     Priority priority;
     boolean completed;
     String category;

     Task(int id, String title, Priority priority, boolean completed, String category)
     {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.completed = completed;
        this.category = category;
     }
}
