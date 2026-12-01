import java.util.Scanner;

public class Lab07 {
    static int readInt(Scanner in, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (in.hasNextInt()) {
                int value = in.nextInt();
                if (value >= min && value <= max) {
                    return value;
                }
            } else {
                in.next();
            }
            System.out.println("Invalid input. Enter a number from " + min + " to " + max + ".");
        }
    }

    static int totalStock(int[][] stock) {
        int total = 0;
        for (int w = 0; w < 3; w++) {
            for (int p = 0; p < 4; p++) {
                total += stock[w][p];
            }
        }
        return total;
    }

    static void showConserved(int[][] stock, int originalTotal) {
        int now = totalStock(stock);
        System.out.println("Stock conserved: " + (now == originalTotal) + " total=" + now);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int[][] stock = {
            {20, 30, 40, 50},
            {15, 25, 35, 45},
            {10, 20, 30, 40}
        };
        int[][] history = new int[50][4];
        int historyCount = 0;
        int originalTotal = totalStock(stock);

        int choice = -1;
        while (choice != 0) {
            System.out.println("1 Transfer 2 Stock 3 History 0 Exit");
            choice = readInt(in, "Choice: ", 0, 3);

            if (choice == 1) {
                int from = readInt(in, "Source warehouse: ", 1, 3) - 1;
                int to = readInt(in, "Destination warehouse: ", 1, 3) - 1;
                int product = readInt(in, "Product: ", 1, 4) - 1;
                int qty = readInt(in, "Quantity: ", 1, 1000);

                if (from == to) {
                    System.out.println("Warehouses must be different.");
                } else if (stock[from][product] < qty) {
                    System.out.println("Not enough stock in the source warehouse.");
                } else if (stock[to][product] + qty > 1000) {
                    System.out.println("Destination capacity of 1000 exceeded.");
                } else if (historyCount == 50) {
                    System.out.println("History is full.");
                } else {
                    stock[from][product] -= qty;
                    stock[to][product] += qty;
                    history[historyCount][0] = from + 1;
                    history[historyCount][1] = to + 1;
                    history[historyCount][2] = product + 1;
                    history[historyCount][3] = qty;
                    historyCount++;
                    System.out.println("Transfer recorded.");
                }
                showConserved(stock, originalTotal);

            } else if (choice == 2) {
                for (int w = 0; w < 3; w++) {
                    System.out.print("Warehouse " + (w + 1) + ": ");
                    for (int p = 0; p < 4; p++) {
                        System.out.print(stock[w][p] + " ");
                    }
                    System.out.println();
                }
                for (int p = 0; p < 4; p++) {
                    int sum = 0;
                    for (int w = 0; w < 3; w++) {
                        sum += stock[w][p];
                    }
                    System.out.println("Product " + (p + 1) + " total=" + sum);
                }
                showConserved(stock, originalTotal);

            } else if (choice == 3) {
                for (int i = 0; i < historyCount; i++) {
                    System.out.println((i + 1) + " from=" + history[i][0] + " to=" + history[i][1]
                            + " product=" + history[i][2] + " quantity=" + history[i][3]);
                }
                showConserved(stock, originalTotal);
            }
        }
    }
}
