		import java.util.ArrayList;
		import java.util.List;
		import java.util.Scanner;

		public class ExpenseManager {
		    private List<Expense> expenses;

		    public ExpenseManager() {
		        expenses = new ArrayList<>();
		    }

		    public void addExpense(String category, double amount, String date) {
		        Expense expense = new Expense(category, amount, date);
		        expenses.add(expense);
		        System.out.println("Expense added successfully!");
		    }

		    public void viewExpenses() {
		        if (expenses.isEmpty()) {
		            System.out.println("No expenses to show.");
		            return;
		        }
		        double total = 0;
		        for (Expense e : expenses) {
		            System.out.println(e);
		            total += e.getAmount();
		        }
		        System.out.println("Total Expenses: " + total);
		    }

		    public void searchByCategory(String category) {
		        boolean found = false;
		        for (Expense e : expenses) {
		            if (e.getCategory().equalsIgnoreCase(category)) {
		                System.out.println(e);
		                found = true;
		            }
		        }
		        if (!found) {
		            System.out.println("No expenses found for category: " + category);
		        }
		    }
		}


