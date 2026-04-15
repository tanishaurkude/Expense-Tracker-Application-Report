import java.util.Scanner;

class Expense {
    int id;
    String name;
    String category;
    double amount;

    Expense(int id, String name, String category, double amount) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.amount = amount;
    }

    void display() {
        System.out.println(id + " | " + name + " | " + category + " | ₹" + amount);
    }
}

public class ExpenseApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Expense arr[] = new Expense[10];
        int count = 0;
        int choice;

        do {
            System.out.println("\n--- Expense Tracker ---");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Total Spending");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();

                    arr[count] = new Expense(id, name, category, amount);
                    count++;

                    System.out.println("Expense Added!");
                    break;

                case 2:
                    System.out.println("\n--- All Expenses ---");
                    for (int i = 0; i < count; i++) {
                        arr[i].display();
                    }
                    break;

                case 3:
                    double total = 0;
                    for (int i = 0; i < count; i++) {
                        total = total + arr[i].amount;
                    }
                    System.out.println("Total Spending = ₹" + total);
                    break;

                case 4:
                    System.out.println("Program Ended");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}