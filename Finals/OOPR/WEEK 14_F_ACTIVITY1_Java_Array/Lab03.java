import java.util.Scanner;

public class Lab03 {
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

        int[][] sales = new int[3][5];

        for (int b = 0; b < 3; b++) {
            for (int d = 0; d < 5; d++) {
                sales[b][d] = readInt(in, "Branch " + (b + 1) + " day " + (d + 1) + ": ", 0, 1000000);
            }
        }

        int[] branchTotal = new int[3];
        int[] dayTotal = new int[5];
        int grand = 0;

        for (int b = 0; b < 3; b++) {
            for (int d = 0; d < 5; d++) {
                branchTotal[b] += sales[b][d];
                dayTotal[d] += sales[b][d];
                grand += sales[b][d];
            }
        }

        for (int b = 0; b < 3; b++) {
            System.out.println("Branch " + (b + 1) + " PHP " + branchTotal[b]);
        }
        for (int d = 0; d < 5; d++) {
            System.out.println("Day " + (d + 1) + " PHP " + dayTotal[d]);
        }
        System.out.println("Grand total PHP " + grand);

        int top = branchTotal[0];
        for (int b = 1; b < 3; b++) {
            if (branchTotal[b] > top) top = branchTotal[b];
        }
        System.out.print("Top branch:");
        for (int b = 0; b < 3; b++) {
            if (branchTotal[b] == top) System.out.print(" " + (b + 1));
        }
        System.out.println();
    }
}
