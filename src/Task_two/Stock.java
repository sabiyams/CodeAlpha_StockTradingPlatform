package Task_two;

public class Stock {
	String stockName;
	String symbol;
	double price;
	public Stock(String stockName,String symbol,double price) {
		this.stockName=stockName;
		this.symbol=symbol;
		this.price=price;
	}
	public double getPrice() {
		return this.price;
	}
	public  void display() {
        System.out.printf("%-10s %-15s ₹%.2f\n", symbol, stockName, price);
	}
}
