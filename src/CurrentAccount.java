public class CurrentAccount extends BankAccount{
    private double overdraft;
    public CurrentAccount(int accountNumber, String ownerName, double balance) {
        super(accountNumber, ownerName, balance);
        this.overdraft = 100;
    }


    @Override
    public void withdraw(double amount) {
        if(amount > getBalance() + overdraft) {
            System.out.println("Insufficient funds");
        } else if (amount <= 0) {
            System.out.println("Invalid amount");
        } else{
            System.out.println("Current balance is " + getBalance());
            setBalance(getBalance() - amount);
            System.out.println("New balance is " + getBalance());
        }
    }
}
