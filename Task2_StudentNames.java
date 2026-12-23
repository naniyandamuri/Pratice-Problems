import java.util.ArrayList;
// import java.util.Collections;

public class Task2_StudentNames {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();

        students.add("Akash");
        students.add("Rahul");
        students.add("Priya");
        students.add("Sita");
        students.add("Arun");

        System.out.println("All students: " + students);
        students.remove("Rahul");
        System.out.println("After removing Rahul: " + students);

        String searchName = "Priya";
        if (students.contains(searchName)) {
            System.out.println(searchName + " is present.");
        } else {
            System.out.println(searchName + " is not present.");
        }
        System.out.println("Final collection: " + students);
    }
}
