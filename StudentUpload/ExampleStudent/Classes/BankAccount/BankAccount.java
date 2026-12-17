public class BankAccount {

    private String owner;
    private double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public static void main(String[] args) {
        BankAccount acct = new BankAccount("Ada", 100);
        acct.deposit(50);
        System.out.println("Withdraw 30: " + acct.withdraw(30));
        System.out.println("Withdraw 500: " + acct.withdraw(500));
        System.out.println(acct.getOwner() + " has " + acct.getBalance());
    }
}
