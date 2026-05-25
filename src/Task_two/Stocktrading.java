package Task_two;
import java.util.*;
public class Stocktrading {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		StockMarket sm=new StockMarket();
		System.out.print("Enter your name: ");
		String name=sc.nextLine();
		System.out.print("Enter balance: ");
		double balance=Double.parseDouble(sc.nextLine().trim());
		sc.nextLine();
		User user=new User(name,balance);
		System.out.println("\n Welcome, " + name + " |Happy Trading!\n");
		while(true) {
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
	            int choice = Integer.parseInt(input);
	            
	            switch(choice) {
	            case 1:
	            	sm.displayMarket();
	            	 System.out.print("Enter Stock Symbol to BUY  : ");
	                    String buySymbol = sc.nextLine().toUpperCase();
	 
	                    Stock buyStock = sm.findStock(buySymbol);
	                    if (buyStock == null) {
	                        System.out.println(" Stock not found!");
	                        break;
	                    }
	 
	                    System.out.print("Enter Quantity             : ");
	                    int buyQty = Integer.parseInt(sc.nextLine().trim());
	 
	                    user.buyStock(buyStock, buyQty);
	                    break;
	            case 3:
	          
                    // Sell Stock
                    user.displayPortfolio();
                    System.out.print("Enter Stock Symbol to SELL : ");
                    String sellSymbol = sc.nextLine().toUpperCase();
 
                    Stock sellStock = sm.findStock(sellSymbol);
                    if (sellStock == null) {
                        System.out.println(" Stock not found!");
                        break;
                    }
 
                    System.out.print("Enter Quantity             : ");
                    int sellQty = Integer.parseInt(sc.nextLine().trim());
 
                    user.sellStock(sellStock, sellQty);
                    break;
 
                case 4:
                    // View Portfolio
                    user.displayPortfolio();
                    break;
 
                case 5:
                    // View Transaction History
                    user.displayHistory();
                    break;
 
                case 6:
                    // Exit
                    System.out.println("\n Thank you for trading, " + name + "! Goodbye! ");
                    sc.close();
                    return;
 
                default:
                    System.out.println(" Invalid choice! Enter 1-6.");
	            }
		}
		

	}

}
