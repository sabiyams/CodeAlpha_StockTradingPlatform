package Task_two;

public class Transaction {
	private final String type;      // BUY leda SELL
	private final String symbol;
	private final int quantity;
	private final double total;

	public Transaction(String type, String symbol, int quantity, double total) {
		this.type = type;
		this.symbol = symbol;
		this.quantity = quantity;
		this.total = total;
	}

	@Override
	public String toString() {
		return type + " | " + symbol + " | Qty: " + quantity + " | Total: ₹" + total;
	}
}
