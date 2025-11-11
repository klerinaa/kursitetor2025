public class BankAccount {
    private String ownerName;
    private String accountNumber;
    private double balance;

    public BankAccount() {
    }

    public BankAccount(String ownerName, String accountNumber, double balance) {
        this.ownerName = ownerName.substring(0,1).toUpperCase()+ownerName.substring(1).toLowerCase();
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit (double ammount){
        if(ammount > 0){
            balance+=ammount;
            System.out.println(ammount+" deposited succesfully");
        }else{
            System.out.println("Deposit must be positive");
        }
    }
}
