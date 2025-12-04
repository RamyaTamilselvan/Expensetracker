package expenseTrack;
import java.util.Scanner;

class Expense {
    String date;
    String category;
    double amount;
    String note;
}

class User {
    String username;
    String password;

    Expense[] expenses = new Expense[100];
    int count = 0;

    User(String u, String p) {
        username = u;
        password = p;
    }
}

public class ExpenseTrackerFinal {

    static Scanner sc = new Scanner(System.in);

    static User[] users = new User[100];
    static int userCount = 0;

    static User currentUser = null;

    static String[] categories = {"Food", "Travel", "Shopping", "Bills", "Others"};

    public static void main(String[] args) {
        mainLoginMenu();
        mainMenuLoop();
    }

    static void mainLoginMenu() {
        while (true) {
            System.out.println("\n----- EXPENSE TRACKER -----");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    registerUser();
                    break;
                case 2:
                    loginSystem();
                    return;
                case 3:
                    System.out.println("Thank you!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!\n");
            }
        }
    }

    static void registerUser() {
        if (userCount == users.length) {
            System.out.println("❌ Maximum users reached! Cannot register.");
            return;
        }

        System.out.print("Enter Username: ");
        String u = sc.next();

        for (int i = 0; i < userCount; i++) {
            if (users[i].username.equals(u)) {
                System.out.println("❌ Username already exists! Try another.\n");
                return;
            }
        }

        System.out.print("Enter Password: ");
        String p = sc.next();

        users[userCount++] = new User(u, p);

        System.out.println("✔ Registration Successful!\n");
    }

    static void loginSystem() {
        System.out.println("\n------ LOGIN ------");

        while (true) {
            System.out.print("Enter Username: ");
            String u = sc.next();

            System.out.print("Enter Password: ");
            String p = sc.next();

            boolean match = false;

            for (int i = 0; i < userCount; i++) {
                if (users[i].username.equals(u) && users[i].password.equals(p)) {
                    currentUser = users[i];
                    match = true;
                    break;
                }
            }

            if (match) {
                System.out.println("\n✔ Login Successful!\n");
                break;
            } else {
                System.out.println("❌ Invalid credentials! Try again.\n");
            }
        }
    }

    static void mainMenuLoop() {
        while (true) {
            System.out.println("\n---- EXPENSE TRACKER ----");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Delete Expense");
            System.out.println("4. View Total Expense");
            System.out.println("5. Edit Expense");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1: addExpense(); break;
                case 2: viewAll(); break;
                case 3: deleteExpense(); break;
                case 4: viewTotal(); break;
                case 5: editExpense(); break;
                case 6:
                    System.out.println("Thank you! Exiting...");
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // ---------------- ADD EXPENSE ----------------
    static void addExpense() {
        Expense e = new Expense();

        System.out.print("Enter Date : ");
        e.date = sc.next();

        int catChoice;
        while (true) {
            System.out.println("Choose Category:");
            for (int i = 0; i < categories.length; i++) {
                System.out.println((i + 1) + ". " + categories[i]);
            }

            System.out.print("Enter choice (1-5): ");
            catChoice = sc.nextInt();

            if (catChoice >= 1 && catChoice <= categories.length) break;
            System.out.println("❌ Invalid Choice! Try again.");
        }

        e.category = getCategory(catChoice);

        System.out.print("Enter Amount: ");
        e.amount = sc.nextDouble();

        System.out.print("Enter Note: ");
        e.note = sc.nextLine();
        e.note = sc.nextLine();

        currentUser.expenses[currentUser.count++] = e;

        System.out.println("✔ Expense Added Successfully!");
    }

    static String getCategory(int choice) {
        if (categories[choice - 1].equals("Others")) {
            System.out.print("Enter Custom Category: ");
            return sc.next();
        }
        return categories[choice - 1];
    }

    static void viewAll() {
        if (currentUser.count == 0) {
            System.out.println("No expenses found.");
            return;
        }

        System.out.println("\n---- ALL EXPENSES ----");
        for (int i = 0; i < currentUser.count; i++) {
            Expense e = currentUser.expenses[i];
            System.out.println((i + 1) + "| " + e.date + " | " + e.category + " | " + e.amount + " | " + e.note);
        }
    }


    static void deleteExpense() {
        System.out.print("Enter Expense Number to Delete: ");
        int num = sc.nextInt();

        if (num < 1 || num > currentUser.count) {
            System.out.println("Invalid Entry!");
            return;
        }

        for (int i = num - 1; i < currentUser.count - 1; i++) {
            currentUser.expenses[i] = currentUser.expenses[i + 1];
        }

        currentUser.count--;
        System.out.println("✔ Expense Deleted!");
    }

    static void viewTotal() {
        double total = 0;

        for (int i = 0; i < currentUser.count; i++) {
            total += currentUser.expenses[i].amount;
        }

        System.out.println("Total Expense = " + total);
    }

    static void editExpense() {
        viewAll();

        System.out.print("Enter Expense Number to Edit: ");
        int n = sc.nextInt();

        if (n < 1 || n > currentUser.count) {
            System.out.println("Invalid Entry!");
            return;
        }

        Expense e = currentUser.expenses[n - 1];

        System.out.println("1. Edit Date");
        System.out.println("2. Edit Category");
        System.out.println("3. Edit Amount");
        System.out.println("4. Edit Note");

        System.out.print("Enter Choice: ");
        int ch = sc.nextInt();

        switch (ch) {
            case 1:
                System.out.print("New Date: ");
                e.date = sc.next();
                break;
            case 2:
                int choice;
                while (true) {
                    System.out.println("Choose Category:");
                    for (int i = 0; i < categories.length; i++)
                        System.out.println((i + 1) + ". " + categories[i]);

                    choice = sc.nextInt();
                    if (choice >= 1 && choice <= categories.length) break;
                }
                e.category = getCategory(choice);
                break;
            case 3:
                System.out.print("New Amount: ");
                e.amount = sc.nextDouble();
                break;
            case 4:
                System.out.print("New Note: ");
                e.note = sc.next();
                break;
            default:
                System.out.println("Invalid!");
        }

        System.out.println("✔ Expense Updated!");
    }
}
