import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int accountNumber;
        // Make list
        ArrayList<BankAccount> accounts = new ArrayList<>();

        accounts.add(new SavingsAccount(101, "John", 5000));
        accounts.add(new CurrentAccount(102, "David", 10000));
        accounts.add(new SavingsAccount(103, "Sarah", 8000));

        // Make Scanner
        Scanner input = new Scanner(System.in);
        System.out.print("Enter account number: ");
        boolean accountTaskRunning = true;


        while (accountTaskRunning) {

            //Print Menu
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            // Read Input & check for valid integer
            if(input.hasNextInt()) {
              int choice  = input.nextInt();

                // Determine user's selection
                switch (choice) {
                    case 1:
                            if(input.hasNextInt()) {
                                accountNumber = input.nextInt();
                                    BankAccount account = findAccount(accounts, accountNumber);
                                    if (account == null) {
                                        System.out.println("Account not found.");
                                    } else {
                                        System.out.println("Account found!");
                                        System.out.println("Current balance: " + account.getBalance());
                                    }

                            } else {
                                System.out.println("Please enter a valid account number.");
                                input.next();
                            }
                        break;

                    case 2:
                        deposit();
                        break;

                    case 3:
                        withdraw();
                        break;

                    case 4:
                        accountTaskRunning = false;
                        break;

                    default:
                        System.out.println("Invalid option.");
                }

            } else {
                System.out.println("Please enter a valid number.");
                input.next();
            }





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