import java.util.*;

class BankAccount {
    int accNo;
    String name;
    String aadhar;
    double balance;
    String password;
    List<String> history = new ArrayList<>();

    // Constructor
    BankAccount(int accNo, String name, String aadhar, double balance, String password) {
        this.accNo = accNo;
        this.name = name;
        this.aadhar = aadhar;
        this.balance = balance;
        this.password = password;
    }

    // Login
    boolean login(int accNo, String password) {
        return this.accNo == accNo && this.password.equals(password);
    }

    // Deposit
    void deposit(double amount) {
        balance += amount;
        history.add("Deposited: " + amount);
        System.out.println("Deposited: " + amount);
    }

    // Withdraw (min balance 500)
    void withdraw(double amount) {
        if (balance - amount >= 500) {
            balance -= amount;
            history.add("Withdrawn: " + amount);
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Minimum balance 500 required!");
        }
    }

    // Check balance
    void checkBalance() {
        System.out.println("Balance: " + balance);
    }

    // Transaction history
    void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions yet");
        } else {
            System.out.println("Transaction History:");
            for (String h : history) {
                System.out.println(h);
            }
        }
    }

}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankAccount acc = null;

        int mainChoice;

        do {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            mainChoice = sc.nextInt();

            switch (mainChoice) {

                // CREATE ACCOUNT
                case 1:
                    System.out.print("Enter Account No: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Aadhar No: ");
                    String aadhar = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Set Password: ");
                    String password = sc.nextLine();

                    acc = new BankAccount(accNo, name, aadhar, balance, password);

                    System.out.println("Account created successfully!");
                    break;

                // LOGIN
                case 2:
                    if (acc == null) {
                        System.out.println("No account found! Create account first.");
                        break;
                    }

                    System.out.print("Enter Account No: ");
                    int loginAcc = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Password: ");
                    String loginPass = sc.nextLine();

                    if (!acc.login(loginAcc, loginPass)) {
                        System.out.println("Invalid login!");
                        break;
                    }

                    System.out.println("Login Successful!");

                    int choice;

                    // AFTER LOGIN MENU
                    do {
                        System.out.println("\n1. Deposit");
                        System.out.println("2. Withdraw");
                        System.out.println("3. Check Balance");
                        System.out.println("4. Transaction History");
                        System.out.println("5. Logout");
                        System.out.print("Enter choice: ");

                        choice = sc.nextInt();

                        switch (choice) {

                            case 1:
                                System.out.print("Enter amount: ");
                                acc.deposit(sc.nextDouble());
                                break;

                            case 2:
                                System.out.print("Enter amount: ");
                                acc.withdraw(sc.nextDouble());
                                break;

                            case 3:
                                acc.checkBalance();
                                break;

                            case 4:
                                acc.showHistory();
                                break;

                            case 5:
                                System.out.println("Logged out successfully!");
                                break;

                            default:
                                System.out.println("Invalid choice");
                        }

                    } while (choice != 5);

                    break;

                // EXIT
                case 3:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (mainChoice != 3);
    }

}