import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int accountNumber = 0;

        // Make list
        ArrayList<BankAccount> accounts = new ArrayList<>();

        accounts.add(new SavingsAccount(101, "John", 5000));
        accounts.add(new CurrentAccount(102, "David", 10000));
        accounts.add(new SavingsAccount(103, "Sarah", 8000));

        // Make Scanner
        Scanner input = new Scanner(System.in);
        System.out.print("Enter account number: ");

        // Read Input
        if(input.hasNextInt()) {
            accountNumber = input.nextInt();
        } else {
            System.out.println("Please enter a valid number.");
            input.next();
        }

        // Find Account
        BankAccount account = findAccount(accounts, accountNumber);
        if (account == null) {
            System.out.println("Account not found.");
        } else {
            System.out.println("Account found!");
        }

    }

    public static BankAccount findAccount(ArrayList<BankAccount> accounts, int accountNumber){
        for (BankAccount account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        return null;

    }



}