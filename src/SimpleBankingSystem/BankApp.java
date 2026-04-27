package SimpleBankingSystem;

public class BankApp {
    public static void main(String[] args) {
        try{
            BankAccount account = new SavingsAccount(1000);
            System.out.println("Balance before deposit and withdraw: " + account.getBalance());
            account.deposit(500);
            System.out.println("Balance after deposit: " + account.getBalance());
            account.withdraw(300);
            System.out.println("Balance after withdraw: " + account.getBalance());
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}
