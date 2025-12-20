# 📚 Course Prerequisite Checker  
### Java Swing–Based Academic Course Planning System

The **Course Prerequisite Checker** is a **Java desktop application** built using **Swing** that helps students and academic planners **analyze course prerequisites, plan semester-wise progression, and find optimal course paths** using graph algorithms.

This project demonstrates strong understanding of **Object-Oriented Programming, data structures, graph theory, and GUI development** in Java.

---

## 🎯 Project Purpose

In academic programs, students often struggle to:
- Understand prerequisite dependencies
- Plan courses semester-wise or year-wise
- Identify future courses unlocked by a completed course
- Find the shortest prerequisite path between two courses

This application solves these problems through a **visual, interactive, and algorithm-driven system**.

---

## ✨ Key Features

### 📘 Course Management
- View all available courses with year & semester
- Add new courses dynamically
- Add prerequisites to existing courses

### 🔗 Prerequisite Analysis
- View prerequisites for any course
- Suggest valid course completion order (Topological-style traversal)
- Identify future courses unlocked by a selected course

### 🧠 Graph & Algorithm Features
- Graph-based course dependency modeling
- **Shortest path detection using Dijkstra’s Algorithm**
- Semester-wise and year-wise course sorting
- Weighted edges for extensible dependency modeling

### 🖥️ Graphical User Interface (GUI)
- Java Swing–based interactive UI
- Menu-driven operations
- Dialog-based user input
- Separate visual views for:
  - Semester-wise courses
  - Year-wise courses

---

## 🧩 Technical Highlights (For Recruiters)

- **Object-Oriented Design**
  - Encapsulated `Course` and `Graph` classes
  - Clear separation of concerns

- **Data Structures**
  - `ArrayList`, `HashMap`, `HashSet`
  - Adjacency list representation for graphs

- **Algorithms**
  - Dijkstra’s algorithm for shortest path
  - Depth-first traversal for prerequisite ordering
  - Sorting with custom comparators

- **GUI Development**
  - Java Swing (`JFrame`, `JPanel`, `JButton`, `JTextArea`)
  - Event-driven programming using ActionListeners

> This project reflects **core CS fundamentals**, not just UI coding.

---

## 🏗️ Project Structure


---

## 🚀 How to Run

### ✅ Requirements
- Java JDK 8 or higher
- Any Java IDE (IntelliJ IDEA / Eclipse / NetBeans)

### ▶️ Run Steps
1. Open the project in your IDE  
2. Compile and run:
   ```bash
   javac PrerequisiteChecker.java
   java PrerequisiteChecker

The GUI window will launch automatically

🧪 Predefined Data

The application initializes with:

4 academic years

8 semesters

Core subjects such as:

Mathematics

Physics

Chemistry

Biology

Computer Science

Economics

English

History

This allows immediate testing without manual setup.

🎓 Academic & Practical Use Cases

University course planning tools

Academic advising systems

Curriculum dependency analysis

Data structures & algorithms coursework

Java Swing practice projects

Portfolio demonstration for internships

🔮 Possible Enhancements

Persistent storage (file or database)

Graph visualization (nodes & edges)

Cycle detection in prerequisites

Export course plans as PDF

Web-based version (JavaFX / Spring Boot)

👨‍💻 Author
"MD SAKIB HASAN EMON"

Developed as an academic and learning-focused Java project
to demonstrate algorithmic thinking, OOP design, and GUI development.

⭐ Support

If you find this project useful:

⭐ Star the repository

🍴 Fork and extend

🧠 Use it for learning & practice

