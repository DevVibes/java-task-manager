# Java Task Manager & Habit Tracker

A console-based Task Manager and Habit Tracker application developed using Java as part of my Skill-Me internship.

## Features

### Week 1 – Task Manager

- Add tasks with unique IDs.
- Assign priorities (HIGH, MEDIUM, LOW).
- Display all tasks.
- Mark tasks as completed.
- Display pending tasks before completed tasks.
- Handle invalid inputs and task IDs.
- Prevent marking an already completed task again.

### Week 2 – Categories, Streaks and File Storage

- Assign categories to tasks.
- Filter tasks by category or priority.
- Track daily habits.
- Maintain current and longest habit streaks.
- Prevent marking the same habit as completed multiple times on the same day.
- Automatically update streaks based on consecutive completion dates.
- Save tasks and habits to text files.
- Load previously saved tasks and habits when the application starts.
- Handle file-related exceptions using Java exception handling.

## Technologies Used

- Java
- Object-Oriented Programming
- ArrayList and Collections
- Comparator
- Java Date and Time API (`LocalDate`, `ChronoUnit`)
- File Handling (`BufferedReader`, `BufferedWriter`)
- Exception Handling

## Project Structure

```text
week1/
├── Main.java
├── Task.java
├── TaskList.java
├── Priority.java
├── Habit.java
├── HabitTracker.java
└── FileStorage.java

tasks.txt
habits.txt
```

## How to Run

Clone the repository:

```bash
git clone https://github.com/YOUR_USERNAME/java-task-manager.git
```

Navigate to the project directory:

```bash
cd java-task-manager
```

Compile:

```bash
javac week1/*.java
```

Run:

```bash
java week1.Main
```

The application automatically loads previously saved tasks and habits from the respective text files when started.

## Author

Developed as part of the Skill-Me internship.

## Internship

This project was built during the remote [Spring Boot internship](https://www.skill-me.intern.in/internships/java-spring-boot?utm_source=github&utm_medium=readme&utm_campaign=project_readme) at [SkillMe](https://www.skill-me.intern.in/?utm_source=github&utm_medium=readme). Each weekly milestone was reviewed and approved by the SkillMe team.

[![SkillMe Spring Boot internship](https://img.shields.io/static/v1?label=SkillMe&message=Spring%20Boot%20internship&color=4f46e5)](https://www.skill-me.in/portfolio.html?student_id=1442)

Verified Proof of Work: https://www.skill-me.in/portfolio.html?student_id=1442