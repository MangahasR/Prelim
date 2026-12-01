import java.util.Scanner;

public class Lab08 {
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

        int n = readInt(in, "Students: ", 2, 10);
        int[][] marks = new int[n][4];
        double[] average = new double[n];
        boolean[] qualified = new boolean[n];

        for (int s = 0; s < n; s++) {
            for (int j = 0; j < 4; j++) {
                marks[s][j] = readInt(in, "Student " + (s + 1) + " subject " + (j + 1) + ": ", 0, 100);
            }
        }

        for (int s = 0; s < n; s++) {
            int sum = 0;
            boolean allAbove60 = true;
            for (int j = 0; j < 4; j++) {
                sum += marks[s][j];
                if (marks[s][j] < 60) allAbove60 = false;
            }
            average[s] = sum / 4.0;
            qualified[s] = (average[s] >= 75 && allAbove60);
        }

        int[] order = new int[n];
        for (int i = 0; i < n; i++) order[i] = i;

        for (int i = 1; i < n; i++) {
            int key = order[i];
            int j = i - 1;
            while (j >= 0 && average[order[j]] < average[key]) {
                order[j + 1] = order[j];
                j--;
            }
            order[j + 1] = key;
        }

        int rank = 1;
        for (int i = 0; i < n; i++) {
            if (i > 0 && average[order[i]] != average[order[i - 1]]) {
                rank = i + 1;
            }
            int s = order[i];
            System.out.printf("Rank %d Student %d Average %.2f %s%n",
                    rank, s + 1, average[s], qualified[s] ? "Qualified" : "Not Qualified");
        }

        int[] subjectSum = new int[4];
        for (int j = 0; j < 4; j++) {
            for (int s = 0; s < n; s++) {
                subjectSum[j] += marks[s][j];
            }
            System.out.printf("Subject %d average %.2f%n", j + 1, (double) subjectSum[j] / n);
        }

        int lowest = subjectSum[0];
        for (int j = 1; j < 4; j++) {
            if (subjectSum[j] < lowest) lowest = subjectSum[j];
        }
        System.out.print("Lowest average subject:");
        for (int j = 0; j < 4; j++) {
            if (subjectSum[j] == lowest) System.out.print(" " + (j + 1));
        }
        System.out.println();
    }
}
