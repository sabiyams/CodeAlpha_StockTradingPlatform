package Task_two;
import java.util.*;

public class User {
	String userName;
	double balance;
	HashMap<String, Integer> portfolio = new HashMap<>();
	ArrayList<String> transactionHistory = new ArrayList<>();

	public User(String userName, double balance) {
		this.userName = userName;
		this.balance = balance;
	}

	public void buyStock(Stock stock, int quantity) {
		if (quantity <= 0) {
			System.out.println("Enter a quantity above 0!");
			return;
		}

		double totalCost = stock.getPrice() * quantity;
		if (totalCost > balance) {
			System.out.println("Insufficient balance!");
			return;
		}

		balance -= totalCost;
		portfolio.put(stock.symbol, portfolio.getOrDefault(stock.symbol, 0) + quantity);
		transactionHistory.add("BUY | " + stock.symbol + " | Qty: " + quantity + " | Total: ₹" + totalCost);
		System.out.println("Bought " + quantity + " shares of " + stock.symbol);
	}

	public void sellStock(Stock stock, int quantity) {
		if (quantity <= 0) {
			System.out.println("Enter a quantity above 0!");
			return;
		}

		int owned = portfolio.getOrDefault(stock.symbol, 0);
		if (owned == 0) {
			System.out.println("You don't own this stock!");
			return;
		}
		if (quantity > owned) {
			System.out.println("Not enough shares to sell!");
			return;
		}

		double totalEarned = stock.getPrice() * quantity;
		balance += totalEarned;

		if (quantity == owned) {
			portfolio.remove(stock.symbol);
		} else {
			portfolio.put(stock.symbol, owned - quantity);
		}

		transactionHistory.add("SELL | " + stock.symbol + " | Qty: " + quantity + " | Total: ₹" + totalEarned);
		System.out.println("Sold " + quantity + " shares of " + stock.symbol);
	}

	public void displayPortfolio() {
		System.out.println("\n====== MY PORTFOLIO ======");
		System.out.println("User    : " + userName);
		System.out.printf("Balance : ₹%.2f%n", balance);
		System.out.println("--------------------------");
		if (portfolio.isEmpty()) {
			System.out.println("No stocks owned!");
		} else {
			for (String symbol : portfolio.keySet()) {
				System.out.println(symbol + "  →  Qty: " + portfolio.get(symbol));
			}
		}
		System.out.println("==========================");
	}

	public void displayHistory() {
		System.out.println("\n====== TRANSACTION HISTORY ======");
		for (String t : transactionHistory) {
			System.out.println(t);
		}
		System.out.println("=================================");
	}
}
