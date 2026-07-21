import java.io.*;
import java.util.*;

class Expense {
    String category, date;
    double amount;

    Expense(String c, double a, String d) {
        category = c;
        amount = a;
        date = d;
    }

    public String toString() {
        return amount + " | " + category + " | " + date;
    }
}

public class ExpenseTracker {

    static ArrayList<Expense> expenses = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n--- Expense Tracker ---");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Save to File");
            System.out.println("4. Load from File");
            System.out.println("5. Monthly Report");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1 -> addExpense();
                case 2 -> viewExpenses();
                case 3 -> saveData();
                case 4 -> loadData();
                case 5 -> showReport();
                case 6 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    static void addExpense() {
        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter category (Food/Travel/Shopping): ");
        String cat = sc.nextLine();

        System.out.print("Enter date (dd-mm-yyyy): ");
        String date = sc.nextLine();

        expenses.add(new Expense(cat, amt, date));
        System.out.println("Expense added!");
    }

    static void viewExpenses() {
        System.out.println("\n--- All Expenses ---");
        for (Expense e : expenses) {
            System.out.println(e);
        }
    }

    static void saveData() {
        try (FileWriter fw = new FileWriter("data.txt")) {
            for (Expense e : expenses) {
                fw.write(e.amount + "," + e.category + "," + e.date + "\n");
            }
            System.out.println("Data saved!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void loadData() {
        try (BufferedReader br = new BufferedReader(new FileReader("data.txt"))) {
            String line;
            expenses.clear();

            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                expenses.add(new Expense(d[1], Double.parseDouble(d[0]), d[2]));
            }
            System.out.println("Data loaded!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void showReport() {
        double total = 0;
        Map<String, Double> map = new HashMap<>();

        for (Expense e : expenses) {
            total += e.amount;
            map.put(e.category, map.getOrDefault(e.category, 0.0) + e.amount);
        }

        System.out.println("\n--- Monthly Report ---");
        System.out.println("Total Expense: " + total);

        for (String cat : map.keySet()) {
            System.out.println(cat + ": " + map.get(cat));
        }
    }
}