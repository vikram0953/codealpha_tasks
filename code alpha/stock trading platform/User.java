import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class User {
    private String name;
    private double balance;
    private Map<String, Integer> portfolio;
    private ArrayList<Transaction> history;

    public User(String name) {
        this.name = name;
        this.balance = 10000.0;
        this.portfolio = new HashMap<>();
        this.history = new ArrayList<>();
    }

    public void buyStock(Market market, String symbol, int quantity) {
        if (!market.hasStock(symbol)) {
            System.out.println("Stock not found.");
            return;
        }

        Stock stock = market.getStock(symbol);
        double totalCost = stock.getPrice() * quantity;

        if (balance >= totalCost) {
            balance -= totalCost;
            portfolio.put(symbol, portfolio.getOrDefault(symbol, 0) + quantity);
            history.add(new Transaction("buy", symbol, quantity, stock.getPrice()));
            System.out.println("Bought " + quantity + " of " + symbol + " at $" + stock.getPrice());
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public void sellStock(Market market, String symbol, int quantity) {
        int owned = portfolio.getOrDefault(symbol, 0);
        if (owned < quantity) {
            System.out.println("Not enough shares.");
            return;
        }

        Stock stock = market.getStock(symbol);
        double totalGain = stock.getPrice() * quantity;

        balance += totalGain;
        if (owned == quantity) {
            portfolio.remove(symbol);
        } else {
            portfolio.put(symbol, owned - quantity);
        }
        history.add(new Transaction("sell", symbol, quantity, stock.getPrice()));
        System.out.println("Sold " + quantity + " of " + symbol + " at $" + stock.getPrice());
    }

    public void showPortfolio() {
        System.out.println("\n--- Portfolio ---");
        System.out.println("Balance: $" + String.format("%.2f", balance));
        if (portfolio.isEmpty()) {
            System.out.println("No stocks owned.");
        } else {
            for (Map.Entry<String, Integer> entry : portfolio.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue() + " shares");
            }
        }
    }

    public void showTransactions() {
        System.out.println("\n--- Transaction History ---");
        for (Transaction t : history) {
            System.out.println(t);
        }
    }
}
