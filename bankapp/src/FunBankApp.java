import java.util.Scanner;
import java.util.Random;
public class FunBankApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(" Welcome to Fun Bank! ");

        // Create accounts
        System.out.print("Enter your name: ");
        String name1 = scanner.nextLine();
        System.out.print("Enter your account number: ");
        String accNum1 = scanner.nextLine();
        BankAccount account1 = new BankAccount(name1, accNum1, 0);

        System.out.print("Enter your friend’s name: ");
        String name2 = scanner.nextLine();
        System.out.print("Enter their account number: ");
        String accNum2 = scanner.nextLine();
        BankAccount account2 = new BankAccount(name2, accNum2, 0);

        boolean exit = false;
        while (!exit) {
            System.out.println("\n=== Fun Bank Menu ===");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer to friend");
            System.out.println("4. Show my account");
            System.out.println("5. Try bank challenge (Math game!)");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: $");
                    double depositAmount = scanner.nextDouble();
                    account1.deposit(depositAmount);
                    break;
                case 2:
                    System.out.print("Enter withdrawal amount: $");
                    double withdrawAmount = scanner.nextDouble();
                    account1.withdraw(withdrawAmount);
                    break;
                case 3:
                    System.out.print("Enter transfer amount: $");
                    double transferAmount = scanner.nextDouble();
                    account1.transfer(account2, transferAmount);
                    break;
                case 4:
                    account1.showDetails();
                    break;
                case 5:
                    playMathChallenge(account1, scanner);
                    break;
                case 6:
                    System.out.println(" Thanks for banking with Fun Bank!");
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid option! Try again.");
            }
        }

        scanner.close();
    }

    // Mini math game for fun
    public static void playMathChallenge(BankAccount account, Scanner scanner) {
        Random random = new Random();
        int a = random.nextInt(10) + 1; // 1-10
        int b = random.nextInt(10) + 1; // 1-10
        int correctAnswer = a + b;

        System.out.println("💡 Bank Math Challenge! 💡");
        System.out.println("Solve this: " + a + " + " + b + " = ?");
        System.out.print("Your answer: ");
        int answer = scanner.nextInt();

        if (answer == correctAnswer) {
            double reward = Math.round((random.nextDouble()*20)*100.0)/100.0; // up to $20 reward
            account.deposit(reward);
            System.out.println(" Correct! You earned $" + reward + "!");
        } else {
            System.out.println(" Wrong! No reward this time. Try again next time!");
        }
    }
}