import java.util.Scanner;

class Bankaccount {

    private double balance;

    public Bankaccount(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("$" + amount + " deposited successfully");
        } else {
            System.out.println("Invalid amount");
        }
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance");
        } else if (amount > 0) {
            balance -= amount;
            System.out.println("$" + amount + " withdrawn successfully");
        } else {
            System.out.println("Invalid amount");
        }
    }

    public double checkBalance() {
        return balance;
    }
}

class ATM {

    private Bankaccount userAccount;
    private Scanner sc;

    public ATM(Bankaccount account) {
        this.userAccount = account;
        this.sc = new Scanner(System.in);
    }

    public void interfaceStart() {

        while (true) {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Choose an option from above: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Your current balance is $" + userAccount.checkBalance());
                    break;

                case 2:
                    System.out.print("Enter deposit amount: $");
                    double depositAmt = sc.nextDouble();
                    userAccount.deposit(depositAmt);
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: $");
                    double withdrawAmt = sc.nextDouble();
                    userAccount.withdraw(withdrawAmt);
                    break;

                case 4:
                    System.out.println("Thank you for using ATM!");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}

public class ATMinterface {
    public static void main(String[] args) {

        Bankaccount bnc = new Bankaccount(1000);
        ATM useratm = new ATM(bnc);

        useratm.interfaceStart();
    }
}