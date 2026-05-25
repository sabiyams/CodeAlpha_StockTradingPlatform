package Task_two;
import java.util.*;
public class User{
	String userName;
	double balance;
	HashMap<String, Integer> portfolio=new HashMap<>();
	ArrayList<String> transactionHistory=new ArrayList<>();
	//constructor
	public User(String userName,double balance) {
		this.userName=userName;
		this.balance=balance;
	}
	//buyStock method
	public void buyStock(Stock stock,int quantity) {
		double totalCost=stock.getPrice()*quantity;
		if(balance>=totalCost) {
			balance-=totalCost;
			if(portfolio.containsKey(stock.symbol)) {
				portfolio.put(stock.symbol, portfolio.get(stock.symbol)+quantity);
			}else {
				portfolio.put(stock.symbol, quantity);
			}
			transactionHistory.add("Buy |" + stock.symbol + " |  Qty: " + quantity);
			System.out.println("Bought " + quantity + "shares of " + stock.symbol);
		}else {
			System.out.println("Insufficient balance!");
		}
	}
	//sellstock method
	public void sellStock(Stock stock,int quantity) {
		if (!portfolio.containsKey(stock.symbol)) {
            System.out.println(" You don't own this stock!");
            return;
        }
        if (portfolio.get(stock.symbol) < quantity) {
            System.out.println(" Not enough shares to sell!");
            return;
        }

        double totalEarned = stock.getPrice() * quantity;
        balance += totalEarned; // add money back

        // update portfolio
        int remaining = portfolio.get(stock.symbol) - quantity;
        if (remaining == 0) {
            portfolio.remove(stock.symbol);
        } else {
            portfolio.put(stock.symbol, remaining);
        }

        transactionHistory.add("SELL | " + stock.symbol + " | Qty: " + quantity + " | Total: ₹" + totalEarned);
        System.out.println(" Sold " + quantity + " shares of " + stock.symbol);
    }
	//display portfolio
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
	 // transaction history
    public void displayHistory() {
        System.out.println("\n====== TRANSACTION HISTORY ======");
        for (String t : transactionHistory) {
            System.out.println(t);
        }
        System.out.println("=================================");
    }
}
