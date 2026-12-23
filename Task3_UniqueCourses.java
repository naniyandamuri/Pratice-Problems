import java.util.HashSet;

public class Task3_UniqueCourses {
    public static void main(String[] args) {
        HashSet<String> courses = new HashSet<>();

        courses.add("Java");
        courses.add("Python");
        courses.add("SQL");
        courses.add("Web Development");
        courses.add("Java");
        courses.add("Cloud Computing");
        courses.add("Python");
        courses.add("Data Structures");

        System.out.println("Unique courses: " + courses);
        System.out.println("Java exists: " + courses.contains("Java"));
        System.out.println("Number of unique courses: " + courses.size());
    }
}
