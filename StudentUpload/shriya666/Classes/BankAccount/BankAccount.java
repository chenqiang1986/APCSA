public class BankAccount{
    private String customerName;
    private double accountBalance;
    public BankAccount(String name, double balance){
        customerName=name;
        accountBalance=balance;
    }
    
    public String getOwner(){
        return customerName;
    }
    public double getBalance(){
        return accountBalance;
    }
    public void deposit(double amount){
        if (amount>=0){
            accountBalance=accountBalance+amount;
        }
    }
    public boolean withdraw(double amount){
        if (amount<=0||amount>accountBalance ) {
            return false;
        }
        else{
            accountBalance=accountBalance-amount;
            return true;
        }
    }
    
}
