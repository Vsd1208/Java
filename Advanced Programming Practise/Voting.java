import java.util.Scanner;

class Voting {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int age = scanner.nextInt();
            if (age < 18) {
                System.out.println("Not Eligible to vote");
            } else {
                System.out.println("Eligible to vote");
            }
        }
    }

    @Override
    public String toString() {
        return "Voting []";
    }
}
