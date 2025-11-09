import java.util.*;
class RockPaperScissors {
    public static String getComputerChoice() {
        String[] choices = {"Rock", "Paper", "Scissors"};
        int index = (int) (Math.random() * 3);
        return choices[index];
    }
    public static String getWinner(String user, String computer) {
        if (user.equalsIgnoreCase(computer)) return "Draw";
        if (user.equalsIgnoreCase("Rock") && computer.equals("Scissors") ||
            user.equalsIgnoreCase("Scissors") && computer.equals("Paper") ||
            user.equalsIgnoreCase("Paper") && computer.equals("Rock")) {
            return "User";
        } else {
            return "Computer";
        }
    }
    public static String[][] getStats(int userWins, int computerWins, int totalGames) {
        String[][] stats = new String[2][3];
        double userPercentage = (userWins * 100.0) / totalGames;
        double compPercentage = (computerWins * 100.0) / totalGames;
        stats[0][0] = "User";
        stats[0][1] = String.valueOf(userWins);
        stats[0][2] = String.format("%.2f", userPercentage) + "%";
        stats[1][0] = "Computer";
        stats[1][1] = String.valueOf(computerWins);
        stats[1][2] = String.format("%.2f", compPercentage) + "%";
        return stats;
    }
    public static void displayResults(List<String[]> results, int userWins, int computerWins, int totalGames) {
        System.out.printf("%-10s%-15s%-15s%-10s\n", "Game", "User Choice", "Computer Choice", "Winner");
        System.out.println("---------------------------------------------------------");
        int i = 1;
        for (String[] row : results) {
            System.out.printf("%-10d%-15s%-15s%-10s\n", i++, row[0], row[1], row[2]);
        }
        System.out.println("\n=== Final Stats ===");
        String[][] stats = getStats(userWins, computerWins, totalGames);
        System.out.printf("%-10s%-15s%-15s\n", "Player", "Wins", "Win %");
        for (String[] row : stats) {
            System.out.printf("%-10s%-15s%-15s\n", row[0], row[1], row[2]);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of games to play: ");
        int games = sc.nextInt();
        sc.nextLine();
        int userWins = 0, computerWins = 0;
        List<String[]> results = new ArrayList<>();
        for (int i = 0; i < games; i++) {
            System.out.print("Enter your choice (Rock/Paper/Scissors): ");
            String userChoice = sc.nextLine().trim();
            while (!userChoice.equalsIgnoreCase("Rock") &&
                   !userChoice.equalsIgnoreCase("Paper") &&
                   !userChoice.equalsIgnoreCase("Scissors")) {
                System.out.print("Invalid input. Try again (Rock/Paper/Scissors): ");
                userChoice = sc.nextLine().trim();
            }
            String computerChoice = getComputerChoice();
            String winner = getWinner(userChoice, computerChoice);
            if (winner.equals("User")) userWins++;
            else if (winner.equals("Computer")) computerWins++;
            results.add(new String[]{userChoice, computerChoice, winner});
        }
        displayResults(results, userWins, computerWins, games);
    }
}
