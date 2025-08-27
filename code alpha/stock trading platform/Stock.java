public class Stock {
    private String symbol;
    private double price;

    public Stock(String symbol, double price) {
        this.symbol = symbol.toUpperCase();
        this.price = price;
    }

    public void updatePrice() {
        double changePercent = (Math.random() * 10 - 5) / 100;
        this.price = Math.round((this.price * (1 + changePercent)) * 100.0) / 100.0;
    }

    public String getSymbol() {
        return symbol;
    }

    public double getPrice() {
        return price;
    }
}
