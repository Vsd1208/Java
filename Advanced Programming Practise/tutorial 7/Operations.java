import mathutils.*;

public class Operations {
    public static void main(String[] args) {
        Addition add = new Addition();
        Subtraction sub = new Subtraction();

        System.out.println("Sum = " + add.add(10, 5));
        System.out.println("Difference = " + sub.sub(10, 5));
    }
}
