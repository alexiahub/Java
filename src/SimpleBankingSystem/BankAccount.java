package SimpleBankingSystem;

class BankAccount {
    protected double balance;

    public double getBalance() { return balance;}

    public BankAccount(double balance)
    {
        this.balance=balance;
    }

    public void deposit(double amount) throws InvalidAmountException
    {
        if(amount<=0) throw new InvalidAmountException("Invalid deposit!");
        balance+=amount;
    }

    public void withdraw(double amount)
            throws InsufficientFundsException, InvalidAmountException
    {
        if(amount<=0) throw new InvalidAmountException("Invalid withdraw!");
        if(amount>balance) throw new InsufficientFundsException("Insufficient funds!");
        balance-=amount;
    }
}

class InvalidAmountException extends Exception {
    public InvalidAmountException(String msg)
    {
        super(msg);
    }
}

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String msg) {
        super(msg);
    }
}