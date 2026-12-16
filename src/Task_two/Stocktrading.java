package Task_two;
import java.util.*;

public class Stocktrading {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StockMarket sm = new StockMarket();

		System.out.print("Enter your name: ");
		String name = sc.nextLine();

		System.out.print("Enter balance: ");
		double balance = -1;
		while (balance < 0) {
			try {
				balance = Double.parseDouble(sc.nextLine().trim());
			} catch (NumberFormatException e) {
				balance = -1;
			}
			if (!(balance >= 0) || Double.isInfinite(balance)) {
				balance = -1;
				System.out.print("Enter a valid balance (0 or more): ");
			}
		}

		User user = new User(name, balance);
		System.out.println("\n Welcome, " + name + " | Happy Trading!\n");

		while (true) {
			System.out.println("\n======= STOCK TRADING PLATFORM =======");
			System.out.println("1. View Market Data");
			System.out.println("2. Buy Stock");
			System.out.println("3. Sell Stock");
			System.out.println("4. View My Portfolio");
			System.out.println("5. View Transaction History");
			System.out.println("6. Exit");
			System.out.println("=======================================");
			System.out.print("Enter your choice : ");

			String input = sc.nextLine().trim();
			if (!input.matches("[1-6]")) {
				System.out.println("❌ Invalid! Enter 1 to 6.");
				continue;
			}

			switch (Integer.parseInt(input)) {
			case 1:
				sm.displayMarket();
				break;

			case 2:
				sm.displayMarket();
				System.out.print("Enter Stock Symbol to BUY  : ");
				Stock buyStock = sm.findStock(sc.nextLine().trim());
				if (buyStock == null) {
					System.out.println(" Stock not found!");
					break;
				}
				System.out.print("Enter Quantity             : ");
				user.buyStock(buyStock, readQuantity(sc));
				break;

			case 3:
				user.displayPortfolio();
				System.out.print("Enter Stock Symbol to SELL : ");
				Stock sellStock = sm.findStock(sc.nextLine().trim());
				if (sellStock == null) {
					System.out.println(" Stock not found!");
					break;
				}
				System.out.print("Enter Quantity             : ");
				user.sellStock(sellStock, readQuantity(sc));
				break;

			case 4:
				user.displayPortfolio();
				break;

			case 5:
				user.displayHistory();
				break;

			case 6:
				System.out.println("\n Thank you for trading, " + name + "! Goodbye!");
				sc.close();
				return;
			}
		}
	}

	// returns 0 if the input is not a number
	static int readQuantity(Scanner sc) {
		try {
			return Integer.parseInt(sc.nextLine().trim());
		} catch (NumberFormatException e) {
			return 0;
		}
	}
}
