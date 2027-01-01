import mathematics.MathOps;
import strings.StringOps;

public class Main {
    public static void main(String[] args) {
        MathOps m = new MathOps();
        StringOps s = new StringOps();

        System.out.println("Sum: " + m.add(10, 20));
        System.out.println("String: " +
            s.join("Hello", "Java"));
    }
}