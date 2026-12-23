public class Task5_StringBuilderDemo {
    public static void main(String[] args) {
        StringBuilder text = new StringBuilder("Java Programming");

        System.out.println("Original: " + text);
        text.append(" is fun");
        System.out.println("After append: " + text);

        text.insert(5, "Core ");
        System.out.println("After insert: " + text);

        text.replace(0, 4, "Learn");
        System.out.println("After replace: " + text);

        text.reverse();
        System.out.println("After reverse: " + text);
    }
}
