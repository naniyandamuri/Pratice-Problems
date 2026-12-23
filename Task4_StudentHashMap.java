import java.util.HashMap;
import java.util.Map;

public class Task4_StudentHashMap {
    public static void main(String[] args) {
        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Akash");
        students.put(102, "Rahul");
        students.put(103, "Priya");
        students.put(104, "Sita");
        students.put(105, "Arun");

        System.out.println("Student records:");
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        int searchId = 103;
        System.out.println("Search ID " + searchId + ": " + students.get(searchId));

        students.remove(102);
        System.out.println("After removing ID 102: " + students);
    }
}
