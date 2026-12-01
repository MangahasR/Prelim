import java.util.Scanner;

public class Lab04 {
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

    static void showSeats(int[][] seats) {
        int available = 0;
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 5; c++) {
                System.out.print(seats[r][c] + " ");
                if (seats[r][c] == 0) available++;
            }
            System.out.println();
        }
        System.out.println("Available: " + available);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[][] seats = new int[4][5]; // 0 = available, 1 = booked

        int choice = -1;
        while (choice != 0) {
            System.out.println("1 Book 2 Cancel 3 Display 0 Exit");
            choice = readInt(in, "Choice: ", 0, 3);

            if (choice == 1 || choice == 2) {
                int row = readInt(in, "Row: ", 1, 4) - 1;
                int col = readInt(in, "Column: ", 1, 5) - 1;

                if (choice == 1) {
                    if (seats[row][col] == 1) {
                        System.out.println("Seat is already booked.");
                    } else {
                        seats[row][col] = 1;
                    }
                } else {
                    if (seats[row][col] == 0) {
                        System.out.println("Seat is already empty.");
                    } else {
                        seats[row][col] = 0;
                    }
                }
                showSeats(seats);
            } else if (choice == 3) {
                showSeats(seats);
            }
        }
    }
}
