import java.util.InputMismatchException;
import java.util.Scanner;

public class WEEK_14_F_ACTIVITY1_Java_Arraytest{
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int choice = -1;
            
            while (choice != 0){
                System.out.println("PROGRAMS");
                System.out.println("");
                System.out.println("1. Program 1");
                System.out.println("2. Program 2");
                System.out.println("3. Program 3");
                System.out.println("4. Program 4");
                System.out.println("5. Program 5");
                System.out.println("6. Program 6");
                System.out.println("7. Program 7");
                System.out.println("8. Program 8");
                System.out.println("9. Program 9");
                System.out.println("10. Program 10");
                System.out.println("0. Exit");
                System.out.println("Enter: ");
                
                try {
                    choice = Integer.parseInt(input.nextLine(). trim());
                } catch (NumberFormatException e) {
                    choice = -1;
                }
                
                System.out.println("");
                
                switch(choice){
                    case 1 -> Studentsec.main(args);
                    case 2 -> Booksec.main(args);
                    case 3 -> Branchsec.main(args);
                    case 4 -> Browcolsec.main(args);
                    case 5 -> Sensorsec.main(args);
                    case 6 -> Usbsec.main(args);
                    case 7 -> Transfersec.main(args);
                    case 8 -> Students2sec.main(args);
                    case 9 -> Bookgroupsec.main(args);
                    case 10 -> Daysec.main(args);
                    case 0 -> System.out.println("BYE!");
                    default -> System.out.println("INVALID");
                }
            }
        }
    }
}


//PROGRAM 1

abstract class Studentsec {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = 0;
            
            while (true) {
                try {
                    System.out.print("Students: ");
                    n = sc.nextInt();
                    if (n >= 1 && n <= 50) {
                        break;
                    } else {
                        System.out.println("INVALID! Number must be between 1 and 50.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("INVALID! Please enter a whole number.");
                    sc.next();
                }
            }
            
            int[] scores = new int[n];
            
            for (int i = 0; i < n; i++) {
                while (true) {
                    try {
                        System.out.print("Score " + (i + 1) + ": ");
                        int score = sc.nextInt();
                        if (score >= 0 && score <= 100) {
                            scores[i] = score;
                            break;
                        } else {
                            System.out.println("INVALID! Score must be between 0 and 100.");
                        }
                    } catch (final InputMismatchException e) {
                        System.out.println("INVALID! Please enter a valid integer score.");
                        sc.next();
                    }
                }
            }
            
            int sum = 0;
            int highest = scores[0];
            int lowest = scores[0];
            int pass = 0;
            int fail = 0;
            
            for (int i = 0; i < n; i++) {
                sum = sum + scores[i];
                if (scores[i] > highest) {
                    highest = scores[i];
                }
                if (scores[i] < lowest) {
                    lowest = scores[i];
                }
                if (scores[i] >= 75) {
                    pass++;
                } else {
                    fail++;
                }
            }
            
            double average = (double) sum / n;
            System.out.printf("Average: %.2f\n", average);
            System.out.print("Highest: " + highest); System.out.print(" "); System.out.println("Lowest: " + lowest);
            System.out.print("Passed: " + pass); System.out.print(" "); System.out.println("Failed: " + fail);
            
            printTopStudents(scores, highest);
        }
    }

    public static void printTopStudents(int[] scores, int highest) {
        System.out.print("Top student numbers: ");
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] == highest) {
                System.out.print("" + (i + 1) + ", ");
            }
        }
        System.out.println();
    }
}

//PROGRAM 2
abstract class Booksec {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String[] names = {"Notebook", "Pen", "Folder", "USB"};
            int[] reorder = {5, 10, 5, 2};
            int[] target = {20, 30, 20, 10};
            int[] stock = new int[4];
            
            inputStock(scanner, names, stock);
            
            printReport(names, stock, reorder, target);
        }
    }

    public static void inputStock(Scanner scanner, String[] names, int[] stock) {
        for (int i = 0; i < names.length; i++) {
            int amount = -1;

            while (amount < 0 || amount > 10000) {
                System.out.print(names[i] + " stock: ");

                try {
                    amount = scanner.nextInt();

                    if (amount < 0 || amount > 10000) {
                        System.out.println("INVALID! Stock must be between 0 and 10000.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("INVALID! Please enter a whole number.");
                    scanner.next();
                }
            }

            stock[i] = amount;
        }
    }

    public static void printReport(String[] names, int[] stock, int[] reorder, int[] target) {
        int totalStock = 0;
        int totalSuggestedOrder = 0;

        for (int i = 0; i < names.length; i++) {
            totalStock = totalStock + stock[i];

            int suggestedOrder;

            if (stock[i] <= reorder[i]) {
                suggestedOrder = target[i] - stock[i];
                totalSuggestedOrder = totalSuggestedOrder + suggestedOrder;
            } else {
                suggestedOrder = 0;
            }

            System.out.println(names[i] + " stock=" + stock[i] + " order=" + suggestedOrder);
        }

        System.out.println("Total stock: " + totalStock);
        System.out.println("Total suggested order: " + totalSuggestedOrder);
    }
}

//PROGRAM 3
abstract class Branchsec {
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

//PROGRAM 4
abstract  class Browcolsec {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = 0;
            
            while (true) {
                try {
                    System.out.print("Students: ");
                    n = sc.nextInt();
                    if (n >= 1 && n <= 50) {
                        break;
                    } else {
                        System.out.println("INVALID! Number must be between 1 and 50.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("INVALID! Please enter a whole number.");
                    sc.next();
                }
            }
            
            int[] scores = new int[n];
            
            for (int i = 0; i < n; i++) {
                while (true) {
                    try {
                        System.out.print("Score " + (i + 1) + ": ");
                        int score = sc.nextInt();
                        if (score >= 0 && score <= 100) {
                            scores[i] = score;
                            break;
                        } else {
                            System.out.println("INVALID! Score must be between 0 and 100.");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("INVALID! Please enter a valid integer score.");
                        sc.next();
                    }
                }
            }
            
            int sum = 0;
            int highest = scores[0];
            int lowest = scores[0];
            int pass = 0;
            int fail = 0;
            
            for (int i = 0; i < n; i++) {
                sum = sum + scores[i];
                if (scores[i] > highest) {
                    highest = scores[i];
                }
                if (scores[i] < lowest) {
                    lowest = scores[i];
                }
                if (scores[i] >= 75) {
                    pass++;
                } else {
                    fail++;
                }
            }
            
            double average = (double) sum / n;
            System.out.printf("Average: %.2f\n", average);
            System.out.print("Highest: " + highest); System.out.print(" "); System.out.println("Lowest: " + lowest);
            System.out.print("Passed: " + pass); System.out.print(" "); System.out.println("Failed: " + fail);
            
            printTopStudents(scores, highest);
        }
    }

    public static void printTopStudents(int[] scores, int highest) {
        System.out.print("Top student numbers: ");
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] == highest) {
                System.out.print("" + (i + 1) + ", ");
            }
        }
        System.out.println();
    }
}

//PROGRAM 5
abstract class Sensorsec {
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

//PROGRAM 6
abstract class Usbsec {
    static int readInt(Scanner in, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (in.hasNextInt()) {
                int value = in.nextInt();
                if (value >= min && value <= max) {
                    return value;
                }
            } else {
                in.next(); // throw away the bad text
            }
            System.out.println("Invalid input. Enter a number from " + min + " to " + max + ".");
        }
    }

    static String money(int centavos) {
        int cents = centavos % 100;
        return (centavos / 100) + "." + (cents < 10 ? "0" : "") + cents;
    }

    static void showProducts(String[] names, int[] prices, int[] stock, int[] cart) {
        for (int i = 0; i < 4; i++) {
            System.out.println((i + 1) + " " + names[i] + " PHP " + prices[i]
                    + " stock=" + stock[i] + " cart=" + cart[i]);
        }
    }

    static int subtotal(int[] prices, int[] cart) {
        int sum = 0;
        for (int i = 0; i < 4; i++) {
            sum += prices[i] * cart[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String[] names = {"USB", "Notebook", "Pen", "Folder"};
        int[] prices = {350, 200, 20, 15};
        int[] stock = {10, 10, 20, 20};
        int[] cart = new int[4];

        boolean saleOver = false;
        while (!saleOver) {
            showProducts(names, prices, stock, cart);
            System.out.println("1 Add 2 Remove 3 View 4 Pay 0 Cancel");
            int choice = readInt(in, "Choice: ", 0, 4);

            switch (choice) {
                case 1 ->                     {
                        int p = readInt(in, "Product number: ", 1, 4) - 1;
                        int qty = readInt(in, "Quantity: ", 1, 10000);
                        if (cart[p] + qty > stock[p]) {
                            System.out.println("Not enough stock.");
                        } else {
                            cart[p] += qty;
                        }                          }
                case 2 ->                     {
                        int p = readInt(in, "Product number: ", 1, 4) - 1;
                        int qty = readInt(in, "Quantity: ", 1, 10000);
                        if (qty > cart[p]) {
                            System.out.println("Cannot remove more than the cart quantity.");
                        } else {
                            cart[p] -= qty;
                        }                          }
                case 3 -> {
                    System.out.println("CART");
                    for (int i = 0; i < 4; i++) {
                        if (cart[i] > 0) {
                            System.out.println(names[i] + " x " + cart[i]);
                        }
                    }   System.out.println("Subtotal PHP " + subtotal(prices, cart));
                }
                case 4 -> {
                    int sub = subtotal(prices, cart);
                    if (sub == 0) {
                        System.out.println("Cart is empty.");
                    } else {
                        int subCentavos = sub * 100;
                        int discount = 0;
                        if (sub >= 1000) {
                            discount = (subCentavos + 5) / 10;
                        }
                        int total = subCentavos - discount;
                        System.out.println("Subtotal PHP " + money(subCentavos)
                                + " Discount PHP " + money(discount)
                                + " Total PHP " + money(total));
                        
                        int cash = readInt(in, "Cash payment in whole pesos: ", 0, 10000000);
                        if (cash * 100 < total) {
                            System.out.println("Insufficient payment.");
                        } else {
                            for (int i = 0; i < 4; i++) {
                                stock[i] -= cart[i];
                            }
                            System.out.println("RECEIPT");
                            for (int i = 0; i < 4; i++) {
                                if (cart[i] > 0) {
                                    System.out.println(names[i] + " x " + cart[i]
                                            + " remaining stock=" + stock[i]);
                                }
                            }
                            System.out.println("Paid PHP " + money(cash * 100)
                                    + " Change PHP " + money(cash * 100 - total));
                            saleOver = true;
                        }
                    }
                }
                default -> {
                    System.out.println("Sale cancelled.");
                    saleOver = true;
                }
            }
        }
    }
}

//PROGRAM 7
abstract class Transfersec {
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

            switch (choice) {
                case 1 -> {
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
                    }   showConserved(stock, originalTotal);
                }
                case 2 -> {
                    for (int w = 0; w < 3; w++) {
                        System.out.print("Warehouse " + (w + 1) + ": ");
                        for (int p = 0; p < 4; p++) {
                            System.out.print(stock[w][p] + " ");
                        }
                        System.out.println();
                    }   for (int p = 0; p < 4; p++) {
                        int sum = 0;
                        for (int w = 0; w < 3; w++) {
                            sum += stock[w][p];
                        }
                        System.out.println("Product " + (p + 1) + " total=" + sum);
                    }   showConserved(stock, originalTotal);
                }
                case 3 -> {
                    for (int i = 0; i < historyCount; i++) {
                        System.out.println((i + 1) + " from=" + history[i][0] + " to=" + history[i][1]
                                + " product=" + history[i][2] + " quantity=" + history[i][3]);
                    }   showConserved(stock, originalTotal);
                }
                default -> {
                }
            }
        }
    }
}

//PROGRAM 8
abstract class Students2sec {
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

//PROGRAM 9 
abstract class Bookgroupsec {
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

            switch (choice) {
                case 1 -> {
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
                    }   if (foundRow == -1) {
                        System.out.println("No block of " + size + " consecutive seats available.");
                    } else {
                        for (int k = 0; k < size; k++) {
                            seats[foundRow][foundCol + k] = nextId;
                        }
                        System.out.println("Booking " + nextId + " row " + (foundRow + 1)
                                + " seats " + (foundCol + 1) + " to " + (foundCol + size));
                        nextId++;
                    }   showSeats(seats);
                }
                case 2 -> {
                    int id = readInt(in, "Booking ID: ", 1, 1000000);
                    int count = 0;
                    for (int r = 0; r < 5; r++) {
                        for (int c = 0; c < 8; c++) {
                            if (seats[r][c] == id) {
                                seats[r][c] = 0;
                                count++;
                            }
                        }
                    }   if (count == 0) {
                        System.out.println("Unknown or already cancelled booking ID.");
                    } else {
                        System.out.println("Cancelled seats: " + count);
                    }   showSeats(seats);
                }
                case 3 -> showSeats(seats);
                default -> {
                }
            }
        }
    }
}

//PROGRAM 10 
abstract class Daysec {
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
