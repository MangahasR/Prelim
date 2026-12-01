import java.util.Scanner;

public class Lab05 {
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
        int[][] temps = new int[3][4];

        for (int s = 0; s < 3; s++) {
            int sum = 0;
            for (int p = 0; p < 4; p++) {
                temps[s][p] = readInt(in, "Sensor " + (s + 1) + " period " + (p + 1) + ": ", -20, 60);
                sum += temps[s][p];
            }
            System.out.printf("Sensor %d average: %.2f%n", s + 1, sum / 4.0);
        }

        int max = temps[0][0];
        for (int s = 0; s < 3; s++) {
            for (int p = 0; p < 4; p++) {
                if (temps[s][p] > max) max = temps[s][p];
            }
        }
        System.out.println("Maximum temperature: " + max);

        for (int s = 0; s < 3; s++) {
            for (int p = 0; p < 4; p++) {
                if (temps[s][p] > 35) {
                    System.out.println("ALERT sensor " + (s + 1) + " period " + (p + 1)
                            + " temperature " + temps[s][p]);
                }
            }
        }

        for (int s = 0; s < 3; s++) {
            for (int p = 0; p < 4; p++) {
                if (temps[s][p] == max) {
                    System.out.println("Maximum at sensor " + (s + 1) + " period " + (p + 1));
                }
            }
        }
    }
}
