
package encapsulation10;
class Account {
    private String accountNumber;
    private String accountHolder;
    private double balance;
    public String getAccountNumber() {
        return accountNumber;
    }
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
    public String getAccountHolder() {
        return accountHolder;
    }
    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }
    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
        }
    }
    public void withdraw(double amount) {
        if (amount > 0 && this.balance >= amount) {
            this.balance -= amount;
        }
    }  
}

public class Encapsulation10 {

    
    public static void main(String[] args) {
       Account account = new Account();
        account.setAccountNumber("123456789");
        account.setAccountHolder("Rodolfo Desiree");
        account.setBalance(1000.0);
        account.deposit(500.0);
        account.withdraw(200.0);
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Account Holder: " + account.getAccountHolder());
        System.out.println("Balance: $" + account.getBalance());
    }
    
}
