package TripillarAssignment2;
public class StringDemo {
    public static void main(String[] args) {

        // String Example (Immutable)
        String s = "Hello";
        s = s + " World";
        System.out.println("String: " + s);

        // StringBuilder Example (Mutable)
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");
        System.out.println("StringBuilder: " + sb);

        // StringBuffer Example (Mutable and Thread Safe)
        StringBuffer sbf = new StringBuffer("Hello");
        sbf.append(" World");
        System.out.println("StringBuffer: " + sbf);
    }
}
