# Stock Trading Platform

A menu-driven **Java console application** to practise buying and selling stocks with a virtual balance. It uses a fixed list of sample prices and keeps data in memory only.

## Features
- View market data for 5 sample stocks
- Buy and sell shares by symbol
- View balance and portfolio
- View transaction history
- Input validation: invalid menu choices, non-numeric input, zero or negative quantity, insufficient balance and insufficient shares

## Concepts Used
| Concept | Where |
|---|---|
| Classes, objects and constructors | `Stock`, `User`, `Transaction` |
| `ArrayList` | Stock list and transaction history |
| `HashMap` | Portfolio (symbol to quantity) |
| Exception handling | Balance and quantity input |
| Method overriding | `toString()` in `Transaction` |

## Project Structure
```
src/Task_two/
├── Stocktrading.java   # main method and menu
├── StockMarket.java    # available stocks and search
├── Stock.java          # stock name, symbol, price
├── User.java           # balance, portfolio, buy and sell
└── Transaction.java    # one buy or sell record
```

## How to Run
Requires JDK 8 or later.

```bash
git clone https://github.com/sabiyams/CodeAlpha_StockTradingPlatform.git
cd CodeAlpha_StockTradingPlatform
javac -encoding UTF-8 -d out src/Task_two/*.java
java -cp out Task_two.Stocktrading
```

## Sample Menu
```
======= STOCK TRADING PLATFORM =======
1. View Market Data
2. Buy Stock
3. Sell Stock
4. View My Portfolio
5. View Transaction History
6. Exit
```

## Future Roadmap
![Project roadmap: console app now; REST APIs, MySQL and web frontend planned](roadmap.png)

| Phase | Plan | What it adds |
|---|---|---|
| 1 | Spring Boot REST APIs | Buy, sell and portfolio over HTTP |
| 2 | MySQL database | Data stays after restart |
| 3 | Web frontend and deployment | Use it from a browser |

![Project roadmap](roadmap.png)

**Other ideas:** user login, changing stock prices, profit and loss report, unit tests with JUnit, `BigDecimal` for money.

## Author
**Pathan Sabiya** · [GitHub](https://github.com/sabiyams) · [LinkedIn](https://www.linkedin.com/in/pathan-sabiya)
