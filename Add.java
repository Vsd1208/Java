import java.util.*;

public class Add {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int a, b;
        System.out.println("Enter the first Number::");
        a = obj.nextInt();
        System.out.println("Enter the second Number::");
        b = obj.nextInt();
        int c = a + b;
        System.out.println("The Sum of two numbers is::" + c);
        obj.close();
    }
}