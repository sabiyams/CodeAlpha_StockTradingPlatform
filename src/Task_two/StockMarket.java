package Task_two;
import java.util.*;
public class StockMarket {
	ArrayList<Stock> availableStock=new ArrayList<>();
	
	//  Constructor 
    public StockMarket() {
        availableStock.add(new Stock("Apple",    "AAPL", 182.50));
        availableStock.add(new Stock("TCS",      "TCS",  340.00));
        availableStock.add(new Stock("Infosys",  "INFY", 145.75));
        availableStock.add(new Stock("Google",   "GOOG", 125.30));
        availableStock.add(new Stock("Microsoft","MSFT", 310.00));
    }
    
	//displaymarket
	public void displayMarket() {
		 System.out.println("\n========= MARKET DATA =========");
	        System.out.printf("%-10s %-15s %-10s%n","Symbol","Name","Price");
	        System.out.println("--------------------------------");
	        for (Stock stock : availableStock) {
	            stock.display(); 
	        }
	        System.out.println("================================");
	}
	public Stock findStock(String symbol) {
		 for (Stock stock : availableStock) {
	            if (stock.symbol.equalsIgnoreCase(symbol)) {
	                return stock; // ✅ found!
	            }
	      }
	      return null; 
	}
}
