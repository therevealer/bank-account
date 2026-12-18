public class BankAccount {
    private int accountNumber;
    private String ownerName;
    private double balance;

    public BankAccount(int accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    };

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than 0.");
        } else{
            balance += amount;
            System.out.println("Deposited " + amount);
        }
    }
    public void withdraw(double amount) {
        if(amount > balance) {
            System.out.println("Insufficient funds");
        } else if (amount <= 0) {
            System.out.println("Invalid amount");
        } else{
            System.out.println("Current balance is " + this.balance);
            balance -= amount;
            System.out.println("New balance is " + balance);
        }
    }

}

