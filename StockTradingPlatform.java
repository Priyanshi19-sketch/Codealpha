import java.util.Scanner;

class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class StockTradingPlatform {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Stock stock = new Stock("TCS", 3500);

        int sharesOwned = 0;
        double balance = 100000;

        int choice;

        do {
            System.out.println("\n--- Stock Trading Platform ---");
            System.out.println("1. View Stock");
            System.out.println("2. Buy Shares");
            System.out.println("3. Sell Shares");
            System.out.println("4. Portfolio");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Stock: " + stock.name);
                    System.out.println("Price: ₹" + stock.price);
                    break;

                case 2:
                    System.out.print("Enter shares to buy: ");
                    int buy = sc.nextInt();

                    double buyCost = buy * stock.price;

                    if (buyCost <= balance) {
                        sharesOwned += buy;
                        balance -= buyCost;
                        System.out.println("Shares bought successfully.");
                    } else {
                        System.out.println("Insufficient balance.");
                    }
                    break;

                case 3:
                    System.out.print("Enter shares to sell: ");
                    int sell = sc.nextInt();

                    if (sell <= sharesOwned) {
                        sharesOwned -= sell;
                        balance += sell * stock.price;
                        System.out.println("Shares sold successfully.");
                    } else {
                        System.out.println("Not enough shares.");
                    }
                    break;

                case 4:
                    System.out.println("Shares Owned: " + sharesOwned);
                    System.out.println("Balance: ₹" + balance);
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}
