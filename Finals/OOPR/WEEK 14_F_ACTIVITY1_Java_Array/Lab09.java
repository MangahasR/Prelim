import java.util.Scanner;

public class Lab09 {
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
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 8; c++) {
                System.out.print(" " + seats[r][c]);
                if (seats[r][c] == 0) available++;
            }
            System.out.println();
        }
        System.out.println("Available seats: " + available);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[][] seats = new int[5][8];
        int nextId = 1;

        int choice = -1;
        while (choice != 0) {
            System.out.println("1 Book group 2 Cancel ID 3 Display 0 Exit");
            choice = readInt(in, "Choice: ", 0, 3);

            if (choice == 1) {
                int size = readInt(in, "Group size: ", 1, 8);

                int foundRow = -1;
                int foundCol = -1;
                for (int r = 0; r < 5 && foundRow == -1; r++) {
                    for (int start = 0; start + size <= 8 && foundRow == -1; start++) {
                        boolean allFree = true;
                        for (int k = 0; k < size; k++) {
                            if (seats[r][start + k] != 0) allFree = false;
                        }
                        if (allFree) {
                            foundRow = r;
                            foundCol = start;
                        }
                    }
                }

                if (foundRow == -1) {
                    System.out.println("No block of " + size + " consecutive seats available.");
                } else {
                    for (int k = 0; k < size; k++) {
                        seats[foundRow][foundCol + k] = nextId;
                    }
                    System.out.println("Booking " + nextId + " row " + (foundRow + 1)
                            + " seats " + (foundCol + 1) + " to " + (foundCol + size));
                    nextId++;
                }
                showSeats(seats);

            } else if (choice == 2) {
                int id = readInt(in, "Booking ID: ", 1, 1000000);
                int count = 0;
                for (int r = 0; r < 5; r++) {
                    for (int c = 0; c < 8; c++) {
                        if (seats[r][c] == id) {
                            seats[r][c] = 0;
                            count++;
                        }
                    }
                }
                if (count == 0) {
                    System.out.println("Unknown or already cancelled booking ID.");
                } else {
                    System.out.println("Cancelled seats: " + count);
                }
                showSeats(seats);

            } else if (choice == 3) {
                showSeats(seats);
            }
        }
    }
}
