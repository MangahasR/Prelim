import java.util.Scanner;

public class Lab06 {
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

            if (choice == 1) {
                int p = readInt(in, "Product number: ", 1, 4) - 1;
                int qty = readInt(in, "Quantity: ", 1, 10000);
                if (cart[p] + qty > stock[p]) {
                    System.out.println("Not enough stock.");
                } else {
                    cart[p] += qty;
                }
            } else if (choice == 2) {
                int p = readInt(in, "Product number: ", 1, 4) - 1;
                int qty = readInt(in, "Quantity: ", 1, 10000);
                if (qty > cart[p]) {
                    System.out.println("Cannot remove more than the cart quantity.");
                } else {
                    cart[p] -= qty;
                }
            } else if (choice == 3) {
                System.out.println("CART");
                for (int i = 0; i < 4; i++) {
                    if (cart[i] > 0) {
                        System.out.println(names[i] + " x " + cart[i]);
                    }
                }
                System.out.println("Subtotal PHP " + subtotal(prices, cart));
            } else if (choice == 4) {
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
            } else {
                System.out.println("Sale cancelled.");
                saleOver = true;
            }
        }
    }
}
