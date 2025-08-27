import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Market market = new Market();
        User user = new User("Alice");

        while (true) {
            market.updateMarket();
            market.displayMarket();
            user.showPortfolio();

            System.out.println("\nOptions: [1] Buy [2] Sell [3] History [4] Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter stock symbol to buy: ");
                    String buySymbol = scanner.nextLine();
                    System.out.print("Enter quantity: ");
                    int buyQty = Integer.parseInt(scanner.nextLine());
                    user.buyStock(market, buySymbol, buyQty);
                    break;
                case "2":
                    System.out.print("Enter stock symbol to sell: ");
                    String sellSymbol = scanner.nextLine();
                    System.out.print("Enter quantity: ");
                    int sellQty = Integer.parseInt(scanner.nextLine());
                    user.sellStock(market, sellSymbol, sellQty);
                    break;
                case "3":
                    user.showTransactions();
                    break;
                case "4":
                    System.out.println("Exiting. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
