package TripillarAssignment2;
public class StringImmutableDemo {
    public static void main(String[] args) {

        String s1 = "Hello";
        System.out.println("Original String: " + s1);

        // Trying to modify the string
        s1.concat(" World");

        // String remains unchanged
        System.out.println("After concat(): " + s1);

        // Assigning the result to a new string
        String s2 = s1.concat(" World");
        System.out.println("New String: " + s2);
    }
}
