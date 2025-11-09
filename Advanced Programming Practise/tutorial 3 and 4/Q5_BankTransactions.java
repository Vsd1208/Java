import java.util.*;
class Account {
    int accountNumber;
    double[] transactions;

    Account(int accountNumber, double[] transactions) {
        this.accountNumber = accountNumber;
        this.transactions = transactions;
    }

    double largestDeposit() {
        double max = transactions[0];
        for (double t : transactions) {
            if (t > max) max = t;
        }
        return max;
    }
}

public class Q5_BankTransactions {
    public static void main(String[] args) {
        Account[] accounts = {
            new Account(101, new double[]{5000, 10000, 2000, 7000, 12000}),
            new Account(102, new double[]{15000, 5000, 4000, 8000, 3000}),
            new Account(103, new double[]{9000, 11000, 13000, 14000, 12500})
        };

        Account top = accounts[0];
        for (Account a : accounts) {
            if (a.largestDeposit() > top.largestDeposit()) top = a;
        }

        System.out.println("Account with largest single deposit: " + top.accountNumber +
                           " deposit = " + top.largestDeposit());
    }
}
