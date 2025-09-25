import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;

class Course {
    private String name;
    private java.util.List<Course> prerequisites;
    private int year;
    private int semester;

    public Course(String name, int year, int semester) {
        this.name = name;
        this.year = year;
        this.semester = semester;
        this.prerequisites = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addPrerequisite(Course course) {
        prerequisites.add(course);
    }

    public java.util.List<Course> getPrerequisites() {
        return prerequisites;
    }

    public int getYear() {
        return year;
    }

    public int getSemester() {
        return semester;
    }
}

class Graph {
    private Map<Course, Map<Course, Integer>> adjacencyList;

    public Graph() {
        this.adjacencyList = new HashMap<>();
    }

    public void addEdge(Course source, Course destination, int weight) {
        adjacencyList.computeIfAbsent(source, k -> new HashMap<>()).put(destination, weight);
        adjacencyList.computeIfAbsent(destination, k -> new HashMap<>()).put(source, weight); // for undirected graph
    }

    public Map<Course, Integer> getAdjacentVertices(Course vertex) {
        return adjacencyList.getOrDefault(vertex, new HashMap<>());
    }

    public java.util.Set<Course> getAllVertices() {
        return adjacencyList.keySet();
    }
}

public class PrerequisiteChecker extends JFrame {
    private java.util.List<Course> courses;
    private Graph graph;

    private JTextField courseNameField;
    private JTextField prerequisiteField;
    private JTextField yearField;
    private JTextField semesterField;
    private JTextField startCourseField;
    private JTextField endCourseField;
    private JTextArea outputArea;

    public PrerequisiteChecker() {
        this.courses = new ArrayList<>();
        this.graph = new Graph();
        initPredefinedCourses(); // Initialize some predefined courses
        initComponents();
    }

    private void initPredefinedCourses() {
        // Add some predefined courses for every semester
        // Year 1
// Year 1
addCourse("Mathematics 1", 1, 1);
addCourse("Physics 1", 1, 1);
addCourse("Chemistry 1", 1, 1);
addCourse("Biology 1", 1, 1);

addCourse("English 1", 1, 2);
addCourse("History 1", 1, 2);
addCourse("Computer Science 1", 1, 2);
addCourse("Economics 1", 1, 2);

// Year 2
addCourse("Mathematics 2", 2, 3);
addCourse("Physics 2", 2, 3);
addCourse("Chemistry 2", 2, 3);
addCourse("Biology 2", 2, 3);

addCourse("English 2", 2, 4);
addCourse("History 2", 2, 4);
addCourse("Computer Science 2", 2, 4);
addCourse("Economics 2", 2, 4);

// Year 3
addCourse("Mathematics 3", 3, 5);
addCourse("Physics 3", 3, 5);
addCourse("Chemistry 3", 3, 5);
addCourse("Biology 3", 3, 5);

addCourse("English 3", 3, 6);
addCourse("History 3", 3, 6);
addCourse("Computer Science 3", 3, 6);
addCourse("Economics 3", 3, 6);

// Year 4
addCourse("Mathematics 4", 4, 7);
addCourse("Physics 4", 4, 7);
addCourse("Chemistry 4", 4, 7);
addCourse("Biology 4", 4, 7);

addCourse("English 4", 4, 8);
addCourse("History 4", 4, 8);
addCourse("Computer Science 4", 4, 8);
addCourse("Economics 4", 4, 8);

    }

    private void initComponents() {
        setTitle("Prerequisite Checker");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create components
        outputArea = new JTextArea(20, 40);
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        JPanel buttonPanel = new JPanel(new GridLayout(10, 1, 5, 5));

        JButton viewAllCoursesButton = new JButton("1. View All Courses");
        JButton viewCoursePrerequisitesButton = new JButton("2. View Course Prerequisites");
        JButton addCourseButton = new JButton("3. Add a Course");
        JButton addPrerequisiteButton = new JButton("4. Add Prerequisite to a Course");
        JButton suggestCoursesButton = new JButton("5. Suggest Courses In Order");
        JButton sortSemesterWiseButton = new JButton("6. Sort Semester Wise");
        JButton showFutureCoursesButton = new JButton("7. Show Future Courses");
        JButton findShortestPathButton = new JButton("8. Find Shortest Path between Courses");
        JButton viewSemesterWiseButton = new JButton("9. View Semester-wise Courses");
        JButton viewYearWiseButton = new JButton("10. View Year-wise Courses");
        JButton exitButton = new JButton("0. Exit");

        buttonPanel.add(viewAllCoursesButton);
        buttonPanel.add(viewCoursePrerequisitesButton);
        buttonPanel.add(addCourseButton);
        buttonPanel.add(addPrerequisiteButton);
        buttonPanel.add(suggestCoursesButton);
        buttonPanel.add(sortSemesterWiseButton);
        buttonPanel.add(showFutureCoursesButton);
        buttonPanel.add(findShortestPathButton);
        buttonPanel.add(viewSemesterWiseButton);
        buttonPanel.add(viewYearWiseButton);
        buttonPanel.add(exitButton);

        add(buttonPanel, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);

        // Add action listeners
        viewAllCoursesButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                viewAllCourses();
            }
        });

        viewCoursePrerequisitesButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                viewCoursePrerequisites();
            }
        });

        addCourseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addCourseDialog();
            }
        });

        addPrerequisiteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addPrerequisiteDialog();
            }
        });

        suggestCoursesButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                suggestCoursesInOrder();
            }
        });

        sortSemesterWiseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                sortSemesterWise();
            }
        });

        showFutureCoursesButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showFutureCoursesDialog();
            }
        });

        findShortestPathButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                findShortestPathDialog();
            }
        });

        viewSemesterWiseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                drawSemesterWiseCourses();
            }
        });

        viewYearWiseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                drawYearWiseCourses();
            }
        });

        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }

    private void viewAllCourses() {
        outputArea.setText("All courses:\n");
        for (Course course : courses) {
            outputArea.append(course.getName() + " (Year " + course.getYear() + ", Semester " + course.getSemester() + ")\n");
        }
    }

    private void viewCoursePrerequisites() {
        String courseName = JOptionPane.showInputDialog(this, "Enter course name:");
        Course course = getCourse(courseName);
        if (course == null) {
            outputArea.setText("Course not found.\n");
            return;
        }
        outputArea.setText("Prerequisites for " + courseName + ":\n");
        for (Course prerequisite : course.getPrerequisites()) {
            outputArea.append(prerequisite.getName() + "\n");
        }
    }
   private void addCourseDialog() {
        JPanel inputPanel = new JPanel(new GridLayout(3, 2));
        JTextField courseNameField = new JTextField(20);
        JTextField yearField = new JTextField(5);
        JTextField semesterField = new JTextField(5);

        inputPanel.add(new JLabel("Course Name:"));
        inputPanel.add(courseNameField);
        inputPanel.add(new JLabel("Year:"));
        inputPanel.add(yearField);
        inputPanel.add(new JLabel("Semester:"));
        inputPanel.add(semesterField);

        int result = JOptionPane.showConfirmDialog(this, inputPanel, "Add Course", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String courseName = courseNameField.getText();
            int year = Integer.parseInt(yearField.getText());
            int semester = Integer.parseInt(semesterField.getText());
            addCourse(courseName, year, semester);
            outputArea.setText("Course '" + courseName + "' added.\n");
        }
    }

    private void addPrerequisiteDialog() {
        JPanel inputPanel = new JPanel(new GridLayout(2, 2));
        JTextField courseNameField = new JTextField(20);
        JTextField prerequisiteField = new JTextField(20);

        inputPanel.add(new JLabel("Course Name:"));
        inputPanel.add(courseNameField);
        inputPanel.add(new JLabel("Prerequisite Name:"));
        inputPanel.add(prerequisiteField);

        int result = JOptionPane.showConfirmDialog(this, inputPanel, "Add Prerequisite", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String courseName = courseNameField.getText();
            String prerequisiteName = prerequisiteField.getText();
            addPrerequisite(courseName, prerequisiteName);
            outputArea.setText("Prerequisite '" + prerequisiteName + "' added to course '" + courseName + "'.\n");
        }
    }

    private void addCourse(String courseName, int year, int semester) {
        Course newCourse = new Course(courseName, year, semester);
        courses.add(newCourse);
        updateGraph(newCourse);
    }

    private void addPrerequisite(String courseName, String prerequisiteName) {
        Course course = getCourse(courseName);
        Course prerequisite = getCourse(prerequisiteName);
        if (course != null && prerequisite != null) {
            course.addPrerequisite(prerequisite);
            updateGraph(course);
        } else {
            outputArea.setText("Course or prerequisite not found.\n");
        }
    }

    private void updateGraph(Course course) {
        for (Course prerequisite : course.getPrerequisites()) {
            graph.addEdge(prerequisite, course, 1); // Assuming weight of 1 for all edges
        }
    }

    private Course getCourse(String courseName) {
        for (Course course : courses) {
            if (course.getName().equals(courseName)) {
                return course;
            }
        }
        return null;
    }

    private void suggestCoursesInOrder() {
        outputArea.setText("Suggested courses in order of prerequisites:\n");
        java.util.List<Course> orderedCourses = new ArrayList<>();
        java.util.Set<Course> visited = new HashSet<>();
        for (Course course : courses) {
            visit(course, visited, orderedCourses);
        }
        for (Course course : orderedCourses) {
            outputArea.append(course.getName() + "\n");
        }
    }

    private void visit(Course course, java.util.Set<Course> visited, java.util.List<Course> orderedCourses) {
        if (!visited.contains(course)) {
            visited.add(course);
            for (Course prerequisite : course.getPrerequisites()) {
                visit(prerequisite, visited, orderedCourses);
            }
            orderedCourses.add(course);
        }
    }

    private void sortSemesterWise() {
        courses.sort(Comparator.comparingInt(Course::getYear).thenComparingInt(Course::getSemester));
        outputArea.setText("Courses sorted by semester:\n");
        for (Course course : courses) {
            outputArea.append(course.getName() + " (Year " + course.getYear() + ", Semester " + course.getSemester() + ")\n");
        }
    }

    private void showFutureCoursesDialog() {
        String courseName = JOptionPane.showInputDialog(this, "Enter course name:");
        Course course = getCourse(courseName);
        if (course == null) {
            outputArea.setText("Course not found.\n");
            return;
        }

        java.util.Set<Course> futureCourses = new HashSet<>();
        findFutureCourses(course, futureCourses);
        outputArea.setText("Future courses after " + courseName + ":\n");
        for (Course futureCourse : futureCourses) {
            outputArea.append(futureCourse.getName() + "\n");
        }
    }

    private void findFutureCourses(Course course, java.util.Set<Course> futureCourses) {
        for (Map.Entry<Course, Integer> neighborEntry : graph.getAdjacentVertices(course).entrySet()) {
            Course neighbor = neighborEntry.getKey();
            if (!futureCourses.contains(neighbor) && !course.getPrerequisites().contains(neighbor)) {
                futureCourses.add(neighbor);
                findFutureCourses(neighbor, futureCourses);
            }
        }
    }

    private void findShortestPathDialog() {
        JPanel inputPanel = new JPanel(new GridLayout(2, 2));
        JTextField startCourseField = new JTextField(20);
        JTextField endCourseField = new JTextField(20);

        inputPanel.add(new JLabel("Start Course Name:"));
        inputPanel.add(startCourseField);
        inputPanel.add(new JLabel("End Course Name:"));
        inputPanel.add(endCourseField);

        int result = JOptionPane.showConfirmDialog(this, inputPanel, "Find Shortest Path", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String startCourseName = startCourseField.getText();
            String endCourseName = endCourseField.getText();
            findShortestPath(startCourseName, endCourseName);
        }
    }

    private void findShortestPath(String startCourseName, String endCourseName) {
        Course startCourse = getCourse(startCourseName);
        Course endCourse = getCourse(endCourseName);
        if (startCourse == null || endCourse == null) {
            outputArea.setText("Course not found.\n");
            return;
        }

        // Dijkstra's algorithm
        Map<Course, Integer> distances = new HashMap<>();
        Map<Course, Course> previous = new HashMap<>();
        PriorityQueue<Course> pq = new PriorityQueue<>(Comparator.comparingInt(distances::get));

        for (Course course : courses) {
            distances.put(course, Integer.MAX_VALUE);
        }
        distances.put(startCourse, 0);
        pq.add(startCourse);

        while (!pq.isEmpty()) {
            Course current = pq.poll();
            for (Map.Entry<Course, Integer> neighborEntry : graph.getAdjacentVertices(current).entrySet()) {
                Course neighbor = neighborEntry.getKey();
                int weight = neighborEntry.getValue();
                int altDist = distances.get(current) + weight;

                if (altDist < distances.get(neighbor)) {
                    distances.put(neighbor, altDist);
                    previous.put(neighbor, current);
                    pq.add(neighbor);
                }
            }
        }

        if (!previous.containsKey(endCourse)) {
            outputArea.setText("No path found between " + startCourseName + " and " + endCourseName + ".\n");
            return;
        }

        java.util.List<Course> path = new ArrayList<>();
        for (Course at = endCourse; at != null; at = previous.get(at)) {
            path.add(at);
        }
        Collections.reverse(path);

        outputArea.setText("Shortest path from " + startCourseName + " to " + endCourseName + ":\n");
        for (Course course : path) {
            outputArea.append(course.getName() + "\n");
        }
    }

    private void drawSemesterWiseCourses() {
        JFrame frame = new JFrame("Semester-wise Courses");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Map<Integer, java.util.List<Course>> semesterMap = new HashMap<>();
        for (Course course : courses) {
            semesterMap.computeIfAbsent(course.getSemester(),
                    sem -> new ArrayList<>()).add(course);
        }

        JPanel mainPanel = new JPanel(new GridLayout(1, semesterMap.size()));

        for (int semester : semesterMap.keySet()) {
            java.util.List<Course> coursesInSemester = semesterMap.get(semester);
            JPanel semesterPanel = new JPanel(new GridLayout(coursesInSemester.size() + 1, 1));
            semesterPanel.add(new JLabel("Semester " + semester));
            for (Course course : coursesInSemester) {
                semesterPanel.add(new JLabel(course.getName()));
            }
            mainPanel.add(semesterPanel);
        }

        frame.getContentPane().add(mainPanel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void drawYearWiseCourses() {
        JFrame frame = new JFrame("Year-wise Courses");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Map<Integer, java.util.List<Course>> yearMap = new HashMap<>();
        for (Course course : courses) {
            yearMap.computeIfAbsent(course.getYear(),
                    yr -> new ArrayList<>()).add(course);
        }

        JPanel mainPanel = new JPanel(new GridLayout(1, yearMap.size()));

        for (int year : yearMap.keySet()) {
            java.util.List<Course> coursesInYear = yearMap.get(year);
            JPanel yearPanel = new JPanel(new GridLayout(coursesInYear.size() + 1, 1));
            yearPanel.add(new JLabel("Year " + year));
            for (Course course : coursesInYear) {
                yearPanel.add(new JLabel(course.getName()));
            }
            mainPanel.add(yearPanel);
        }

        frame.getContentPane().add(mainPanel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new PrerequisiteChecker().setVisible(true);
            }
        });
    }
}