public class SavingsAccount extends BankAccount {

    public SavingsAccount(int accountNumber, String ownerName, double balance) {
        super(accountNumber, ownerName, balance);
        }

        public void addInterest(double interestRate) {
            double balance = getBalance();
            double monthlyInterest = (balance * interestRate)/ 100;
            deposit(monthlyInterest);
     }
}

