import java.util.Scanner;
interface Transaction {
    void deposit(double amount);
    void withdraw(double amount);
    void viewBalance();
    void viewAccountDetails();
}


abstract class Account {
    String acc_name;
    String acc_no;
    double balance;

  
    public Account(String acc_name, String acc_no, double balance) {
        this.acc_name = acc_name;
        this.acc_no = acc_no;
        this.balance = balance;
    }
}


class Bank extends Account implements Transaction {

    
    public Bank(String acc_name, String acc_no, double balance) {
        super(acc_name, acc_no, balance);
    }

  
    public void deposit(double amount) {
        if(amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited: " + amount);
        } else {
            System.out.println("Invalid amount. Deposit failed.");
        }
    }

    
    public void withdraw(double amount) {
        if(amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Successfully withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    
    public void viewBalance() {
        System.out.println("Current balance: " + balance);
    }

    
    public void viewAccountDetails() {
        System.out.println("Account Name: " + acc_name);
        System.out.println("Account Number: " + acc_no);
        System.out.println("Account Balance: " + balance);
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("penitta urk24cs1257 ");
        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Account Number: ");
        String number = sc.nextLine();
        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        Bank bankAccount = new Bank(name, number, balance);

        int choice;
        do {
            
            System.out.println("\n--- Banking Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. View Balance");
            System.out.println("4. View Account Details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();
                    bankAccount.deposit(depositAmount);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    bankAccount.withdraw(withdrawAmount);
                    break;
                case 3:
                    bankAccount.viewBalance();
                    break;
                case 4:
                    bankAccount.viewAccountDetails();
                    break;
                case 5:
                    System.out.println("Exiting. Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while(choice != 5);

        sc.close();
    }
}
