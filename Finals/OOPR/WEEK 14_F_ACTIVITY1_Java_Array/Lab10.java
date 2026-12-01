import java.util.Scanner;

public class Lab10 {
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

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int[] opening = {10, 15, 20};
        int[] stock = {10, 15, 20};
        int[] reorder = {5, 5, 5};
        int[] price = {100, 50, 25};

        int[][] received = new int[3][7];
        int[][] demand = new int[3][7];
        int[][] sold = new int[3][7];
        int[][] closing = new int[3][7];

        for (int d = 0; d < 7; d++) {
            for (int p = 0; p < 3; p++) {
                System.out.println("Day " + (d + 1) + " product " + (p + 1));
                received[p][d] = readInt(in, "Delivery: ", 0, 1000);
                demand[p][d] = readInt(in, "Demand: ", 0, 1000);

                int available = stock[p] + received[p][d];
                if (demand[p][d] < available) {
                    sold[p][d] = demand[p][d];
                } else {
                    sold[p][d] = available;
                }
                int lost = demand[p][d] - sold[p][d];
                closing[p][d] = available - sold[p][d];
                stock[p] = closing[p][d];

                System.out.println("Sold=" + sold[p][d] + " Lost=" + lost + " Closing=" + closing[p][d]);
            }
        }

        int[] dayRevenue = new int[7];
        for (int p = 0; p < 3; p++) {
            int totalSold = 0, totalLost = 0, totalReceived = 0;
            for (int d = 0; d < 7; d++) {
                totalSold += sold[p][d];
                totalLost += demand[p][d] - sold[p][d];
                totalReceived += received[p][d];
                dayRevenue[d] += sold[p][d] * price[p];
            }
            boolean balanced = (opening[p] + totalReceived - totalSold == stock[p]);
            System.out.println("Product " + (p + 1) + " sold=" + totalSold + " lost=" + totalLost
                    + " revenue PHP " + (totalSold * price[p]) + " final=" + stock[p]
                    + " balanced=" + balanced);
            if (stock[p] <= reorder[p]) {
                System.out.println("LOW STOCK product " + (p + 1));
            }
        }

        int best = dayRevenue[0];
        for (int d = 0; d < 7; d++) {
            System.out.println("Day " + (d + 1) + " revenue PHP " + dayRevenue[d]);
            if (dayRevenue[d] > best) best = dayRevenue[d];
        }
        System.out.print("Highest revenue day:");
        for (int d = 0; d < 7; d++) {
            if (dayRevenue[d] == best) System.out.print(" " + (d + 1));
        }
        System.out.println();
    }
}
