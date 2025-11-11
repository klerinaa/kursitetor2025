import java.util.Scanner;
import java.util.Random;

// BankAccount class
class BankAccount {
    private String ownerName;
    private String accountNumber;
    private double balance;

    // Constructor
    public BankAccount(String ownerName, String accountNumber, double balance) {
        // Capitalize first letter of name
        this.ownerName = ownerName.substring(0,1).toUpperCase() + ownerName.substring(1).toLowerCase();
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Getters
    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    // Methods
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("✅ $" + amount + " deposited successfully!");
            giveLuckyBonus();
        } else {
            System.out.println("❌ Deposit must be positive!");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Withdraw amount must be positive.");
        } else if (amount > balance) {
            System.out.println("❌ Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("✅ Successfully withdrew $" + amount);
        }
    }

    public void transfer(BankAccount otherAccount, double amount) {
        if (amount <= 0) {
            System.out.println("❌ Transfer must be positive.");
        } else if (amount > balance) {
            System.out.println("❌ Not enough balance to transfer!");
        } else {
            balance -= amount;
            otherAccount.deposit(amount);
            System.out.println("✅ Transferred $" + amount + " to " + otherAccount.getOwnerName());
        }
    }

    public void showDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Owner: " + ownerName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: $" + Math.round(balance*100.0)/100.0); // Rounded 2 decimals
    }

    // Fun random bonus method
    private void giveLuckyBonus() {
        Random random = new Random();
        int chance = random.nextInt(10); // 0 to 9
        if (chance == 0) { // 10% chance
            double bonus = Math.round((random.nextDouble()*50)*100.0)/100.0; // up to $50
            balance += bonus;
            System.out.println("🎉 Lucky bonus! You got $" + bonus + " added to your balance!");
        }
    }
}