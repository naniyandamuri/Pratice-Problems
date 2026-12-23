import java.util.HashMap;
import java.util.HashSet;
// import java.util.Map;
import java.util.Scanner;

class Student {
    private int id;
    private String name;
    private String course;
    private int age;

    Student(int id, String name, String course, int age) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.age = age;
    }

    int getId() { return id; }
    String getCourse() { return course; }

    String getDetails() {
        StringBuilder sb = new StringBuilder();
        sb.append("ID: ").append(id)
          .append(" | Name: ").append(name)
          .append(" | Course: ").append(course)
          .append(" | Age: ").append(age);
        return sb.toString();
    }
}

public class Task6_StudentRecordManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, Student> students = new HashMap<>();
        boolean running = true;

        while (running) {
            System.out.println("\\n===== Student Record Manager =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Remove Student");
            System.out.println("5. Display Unique Courses");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Student ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        if (id <= 0) {
                            System.out.println("Student ID must be positive.");
                            break;
                        }
                        if (students.containsKey(id)) {
                            System.out.println("This Student ID already exists.");
                            break;
                        }
                        System.out.print("Student Name: ");
                        String name = sc.nextLine().trim();
                        System.out.print("Course: ");
                        String course = sc.nextLine().trim();
                        System.out.print("Age: ");
                        int age = Integer.parseInt(sc.nextLine());
                        if (name.isEmpty() || course.isEmpty() || age <= 0) {
                            System.out.println("Enter valid name, course and age.");
                            break;
                        }
                        students.put(id, new Student(id, name, course, age));
                        System.out.println("Student added successfully.");
                        break;

                    case 2:
                        if (students.isEmpty()) {
                            System.out.println("No student records found.");
                        } else {
                            System.out.println("\\nStudent Records:");
                            for (Student s : students.values()) {
                                System.out.println(s.getDetails());
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Enter Student ID to search: ");
                        int searchId = Integer.parseInt(sc.nextLine());
                        Student found = students.get(searchId);
                        if (found == null) {
                            System.out.println("Student not found.");
                        } else {
                            System.out.println(found.getDetails());
                        }
                        break;

                    case 4:
                        System.out.print("Enter Student ID to remove: ");
                        int removeId = Integer.parseInt(sc.nextLine());
                        if (students.remove(removeId) != null) {
                            System.out.println("Student removed successfully.");
                        } else {
                            System.out.println("Student ID not found.");
                        }
                        break;

                    case 5:
                        HashSet<String> uniqueCourses = new HashSet<>();
                        for (Student s : students.values()) {
                            uniqueCourses.add(s.getCourse());
                        }
                        System.out.println("Unique courses: " + uniqueCourses);
                        break;

                    case 6:
                        running = false;
                        System.out.println("Thank you for using Student Record Manager.");
                        break;

                    default:
                        System.out.println("Invalid menu choice. Select 1 to 6.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid numeric input. Please enter a whole number.");
            } catch (Exception e) {
                System.out.println("Something went wrong: " + e.getMessage());
            }
        }
        sc.close();
    }
}
