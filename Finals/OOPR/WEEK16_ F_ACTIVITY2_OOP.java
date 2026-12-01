
import java.util.ArrayList;
import java.util.Scanner;

public class WEEK_16_F_ACTIVITY_2_OOP {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
            System.out.println("PROGRAMS");
            System.out.println();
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
            System.out.print("Enter: ");

            try {
                choice = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                choice = -1;
            }

            System.out.println();

            switch (choice) {
                case 1:
                    AnimalDemo.main(args);
                    break;
                case 2:
                    ShapeDemo.main(args);
                    break;
                case 3:
                    EmployeeDemo.main(args);
                    break;
                case 4:
                    DeliveryDemo.main(args);
                    break;
                case 5:
                    StudentDemo.main(args);
                    break;
                case 6:
                    RentalDemo.main(args);
                    break;
                case 7:
                    BankDemo.main(args);
                    break;
                case 8:
                    LibraryDemo.main(args);
                    break;
                case 9:
                    CheckoutDemo.main(args);
                    break;
                case 10:
                    UtilityBillingDemo.main(args);
                    break;
                case 0:
                    System.out.println("BYE!");
                    break;
                default:
                    System.out.println("INVALID");
            }
        }

        input.close();
    }
}

// PROGRAM 1
abstract class Animal {

    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract String makeSound();
}

class Dog extends Animal {

    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Bark";
    }
}

class Cat extends Animal {

    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Meow";
    }
}

class AnimalDemo {

    public static void main(String[] args) {
        Animal a1 = new Dog("Bruno");
        Animal a2 = new Cat("Luna");

        System.out.println(a1.getName() + ": " + a1.makeSound());
        System.out.println(a2.getName() + ": " + a2.makeSound());
    }
}

// PROGRAM 2
abstract class Shape {

    private String name;

    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return name;
    }

    public abstract double calculateArea();
}

class Rectangle extends Shape {

    private double length;
    private double width;

    public Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }

    @Override
    public String getDescription() {
        return getName() + " (" + String.format("%.0f", length) + " × " + String.format("%.0f", width) + ")";
    }
}

class Circle extends Shape {

    private double radius;

    public Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public String getDescription() {
        return getName() + " (radius " + String.format("%.0f", radius) + ")";
    }
}

class ShapeDemo {

    public static void main(String[] args) {
        Shape s1 = new Rectangle(5, 4);
        Shape s2 = new Circle(3);

        System.out.println(s1.getDescription() + ": " + String.format("%.2f", s1.calculateArea()));
        System.out.println(s2.getDescription() + ": " + String.format("%.2f", s2.calculateArea()));
    }
}

// PROGRAM 3
abstract class Employee {

    private String employeeId;
    private String name;

    public Employee(String employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getDetails() {
        return "";
    }

    public abstract double calculatePay();
}

class SalariedEmployee extends Employee {

    private double fixedPay;

    public SalariedEmployee(String employeeId, String name, double fixedPay) {
        super(employeeId, name);
        this.fixedPay = fixedPay;
    }

    @Override
    public double calculatePay() {
        return fixedPay;
    }
}

class HourlyEmployee extends Employee {

    private double hoursWorked;
    private double hourlyRate;

    public HourlyEmployee(String employeeId, String name, double hoursWorked, double hourlyRate) {
        super(employeeId, name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculatePay() {
        return hoursWorked * hourlyRate;
    }

    @Override
    public String getDetails() {
        return " (" + String.format("%.0f", hoursWorked) + " hours at PHP "
                + String.format("%.0f", hourlyRate) + " per hour)";
    }
}

class EmployeeDemo {

    public static void main(String[] args) {
        Employee[] employees = {
            new SalariedEmployee("E101", "Ana", 15000),
            new HourlyEmployee("E102", "Ben", 20, 200)
        };

        for (Employee e : employees) {
            System.out.println(e.getEmployeeId() + " | " + e.getName() + " | PHP "
                    + String.format("%,.2f", e.calculatePay()) + e.getDetails());
        }
    }
}

// PROGRAM 4

abstract class Delivery {

    private String trackingNumber;
    private String type;

    public Delivery(String trackingNumber, String type) {
        this.trackingNumber = trackingNumber;
        this.type = type;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public String getType() {
        return type;
    }

    public String getDetails() {
        return "";
    }

    public abstract double calculateFee();
}

class StandardDelivery extends Delivery {

    private double baseFee;

    public StandardDelivery(String trackingNumber, double baseFee) {
        super(trackingNumber, "Standard");
        this.baseFee = baseFee;
    }

    @Override
    public double calculateFee() {
        return baseFee;
    }
}

class ExpressDelivery extends Delivery {

    private double baseFee;
    private double expressSurcharge;

    public ExpressDelivery(String trackingNumber, double baseFee, double expressSurcharge) {
        super(trackingNumber, "Express");
        this.baseFee = baseFee;
        this.expressSurcharge = expressSurcharge;
    }

    @Override
    public double calculateFee() {
        return baseFee + expressSurcharge;
    }

    @Override
    public String getDetails() {
        return " (PHP " + String.format("%.0f", baseFee) + " base fee plus PHP "
                + String.format("%.0f", expressSurcharge) + " surcharge)";
    }
}

class DeliveryDemo {

    public static void main(String[] args) {
        Delivery[] deliveries = {
            new StandardDelivery("D101", 80),
            new ExpressDelivery("D102", 80, 50)
        };

        for (Delivery d : deliveries) {
            System.out.println(d.getTrackingNumber() + " | " + d.getType() + " | PHP "
                    + String.format("%,.2f", d.calculateFee()) + d.getDetails());
        }
    }
}

// PROGRAM 5
abstract class Student {

    private String studentId;
    private String name;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getDetails() {
        return "";
    }

    public abstract double calculateGrade();
}

class LectureStudent extends Student {

    private double quizScore;
    private double examScore;

    public LectureStudent(String studentId, String name, double quizScore, double examScore) {
        super(studentId, name);
        setQuizScore(quizScore);
        setExamScore(examScore);
    }

    public void setQuizScore(double quizScore) {
        if (quizScore < 0 || quizScore > 100) {
            throw new IllegalArgumentException("Score must be 0 to 100.");
        }
        this.quizScore = quizScore;
    }

    public void setExamScore(double examScore) {
        if (examScore < 0 || examScore > 100) {
            throw new IllegalArgumentException("Score must be 0 to 100.");
        }
        this.examScore = examScore;
    }

    @Override
    public double calculateGrade() {
        return quizScore * 0.40 + examScore * 0.60;
    }

    @Override
    public String getDetails() {
        return " (quiz " + String.format("%.0f", quizScore) + ", exam " + String.format("%.0f", examScore) + ")";
    }
}

class LabStudent extends Student {

    private double activityScore;
    private double practicalScore;

    public LabStudent(String studentId, String name, double activityScore, double practicalScore) {
        super(studentId, name);
        setActivityScore(activityScore);
        setPracticalScore(practicalScore);
    }

    public void setActivityScore(double activityScore) {
        if (activityScore < 0 || activityScore > 100) {
            throw new IllegalArgumentException("Score must be 0 to 100.");
        }
        this.activityScore = activityScore;
    }

    public void setPracticalScore(double practicalScore) {
        if (practicalScore < 0 || practicalScore > 100) {
            throw new IllegalArgumentException("Score must be 0 to 100.");
        }
        this.practicalScore = practicalScore;
    }

    @Override
    public double calculateGrade() {
        return activityScore * 0.50 + practicalScore * 0.50;
    }

    @Override
    public String getDetails() {
        return " (activity " + String.format("%.0f", activityScore) + ", practical "
                + String.format("%.0f", practicalScore) + ")";
    }
}

class StudentDemo {

    public static void main(String[] args) {
        Student[] students = {
            new LectureStudent("S101", "Mia", 80, 90),
            new LabStudent("S102", "Leo", 85, 95)
        };

        for (Student s : students) {
            System.out.println(s.getStudentId() + " | " + s.getName() + " | "
                    + String.format("%.2f", s.calculateGrade()) + s.getDetails());
        }
    }
}

// PROGRAM 6

abstract class RentalVehicle {

    private String plateNumber;
    private int rentalDays;
    private String type;

    public RentalVehicle(String plateNumber, int rentalDays, String type) {
        this.plateNumber = plateNumber;
        this.type = type;
        setRentalDays(rentalDays);
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public String getType() {
        return type;
    }

    public void setRentalDays(int rentalDays) {
        if (rentalDays < 1) {
            throw new IllegalArgumentException("Rental must be at least 1 day.");
        }
        this.rentalDays = rentalDays;
    }

    public abstract double calculateRentalCost();
}

class Car extends RentalVehicle {

    private double dailyRate = 1500;

    public Car(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays, "Car");
    }

    @Override
    public double calculateRentalCost() {
        return dailyRate * getRentalDays();
    }
}

class Motorcycle extends RentalVehicle {

    private double dailyRate = 600;
    private double discountRate = 0.10;

    public Motorcycle(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays, "Motorcycle");
    }

    @Override
    public double calculateRentalCost() {
        double total = dailyRate * getRentalDays();
        if (getRentalDays() >= 3) {
            total = total - (total * discountRate); // 10% off the whole charge
        }
        return total;
    }
}

class Van extends RentalVehicle {

    private double dailyRate = 2000;
    private double cleaningFee = 500;

    public Van(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays, "Van");
    }

    @Override
    public double calculateRentalCost() {
        return dailyRate * getRentalDays() + cleaningFee;
    }
}

class RentalDemo {

    public static void main(String[] args) {
        RentalVehicle[] vehicles = {
            new Car("CAR-111", 3),
            new Motorcycle("MOTO-222", 3),
            new Van("VAN-333", 3)
        };

        double total = 0;
        String line = "Three days each: ";

        for (int i = 0; i < vehicles.length; i++) {
            double cost = vehicles[i].calculateRentalCost();
            total += cost;
            line += vehicles[i].getType() + " PHP " + String.format("%,.2f", cost);
            if (i < vehicles.length - 1) {
                line += " | ";
            }
        }

        System.out.println(line);
        System.out.println("Combined total: PHP " + String.format("%,.2f", total));
    }
}

// PROGRAM 7

abstract class BankAccount {

    private String accountNumber;
    private String accountType;
    private double balance;

    public BankAccount(String accountNumber, String accountType, double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive.");
        }
        balance += amount;
    }

    protected void debit(double amount) {
        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException("Invalid amount to deduct.");
        }
        balance -= amount;
    }

    public abstract boolean withdraw(double amount);
}

class SavingsAccount extends BankAccount {

    private double minimumBalance = 500;

    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, "Savings", balance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;
        }
        if (getBalance() - amount >= minimumBalance) {
            debit(amount);
            return true;
        }
        return false;
    }
}

class CheckingAccount extends BankAccount {

    private double fee = 20;

    public CheckingAccount(String accountNumber, double balance) {
        super(accountNumber, "Checking", balance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;
        }
        double totalDeduction = amount + fee;
        if (getBalance() >= totalDeduction) {
            debit(totalDeduction);
            return true;
        }
        return false;
    }
}

class BankDemo {

    public static void main(String[] args) {
        BankAccount[] accounts = {
            new SavingsAccount("SA-001", 1000),
            new CheckingAccount("CA-001", 1000)
        };

        for (BankAccount acc : accounts) {
            acc.withdraw(400);
            String first = "PHP " + String.format("%,.2f", acc.getBalance()) + " after the first attempt";

            boolean ok = acc.withdraw(200);
            String second = "PHP " + String.format("%,.2f", acc.getBalance()) + " after the second";
            if (!ok) {
                second += " (rejected)";
            }

            System.out.println(acc.getAccountType() + ": " + first + " | " + second);
        }
    }
}

// PROGRAM 8

abstract class LibraryItem {

    private String itemId;
    private String title;
    private String type;
    private int daysOverdue;

    public LibraryItem(String itemId, String title, String type, int daysOverdue) {
        this.itemId = itemId;
        this.title = title;
        this.type = type;
        setDaysOverdue(daysOverdue);
    }

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    public int getDaysOverdue() {
        return daysOverdue;
    }

    public void setDaysOverdue(int daysOverdue) {
        if (daysOverdue < 0) {
            throw new IllegalArgumentException("Days overdue cannot be negative.");
        }
        this.daysOverdue = daysOverdue;
    }

    public abstract double calculateLateFee();
}

class Book extends LibraryItem {

    private double feePerDay = 5;

    public Book(String itemId, String title, int daysOverdue) {
        super(itemId, title, "Book", daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        return feePerDay * getDaysOverdue();
    }
}

class Magazine extends LibraryItem {

    private double feePerDay = 3;
    private double maxFee = 30;

    public Magazine(String itemId, String title, int daysOverdue) {
        super(itemId, title, "Magazine", daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        double fee = feePerDay * getDaysOverdue();
        if (fee > maxFee) {
            fee = maxFee;
        }
        return fee;
    }
}

class DVD extends LibraryItem {

    private double feePerDay = 10;

    public DVD(String itemId, String title, int daysOverdue) {
        super(itemId, title, "DVD", daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        return feePerDay * getDaysOverdue();
    }
}

class LibraryDemo {

    public static void main(String[] args) {
        ArrayList<LibraryItem> items = new ArrayList<>();
        items.add(new Book("B1", "Java Basics", 4));
        items.add(new Magazine("M1", "Tech Weekly", 12));
        items.add(new DVD("D1", "Coding Tutorial", 0));

        double total = 0;
        int itemsWithFee = 0;
        String line = "";

        for (int i = 0; i < items.size(); i++) {
            LibraryItem item = items.get(i);
            double fee = item.calculateLateFee();
            total += fee;
            if (fee > 0) {
                itemsWithFee++;
            }
            line += item.getType() + " (" + item.getDaysOverdue() + " days): PHP " + String.format("%,.2f", fee);
            if (i < items.size() - 1) {
                line += " | ";
            }
        }

        System.out.println(line);
        System.out.println("Total: PHP " + String.format("%,.2f", total) + " across " + itemsWithFee + " items");
    }
}

// PROGRAM 9

abstract class Product {

    private String name;
    private double unitPrice;
    private int quantity;

    public Product(String name, double unitPrice, int quantity) {
        if (unitPrice < 0) {
            throw new IllegalArgumentException("Unit price cannot be negative.");
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1.");
        }
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getBaseSubtotal() {
        return unitPrice * quantity;
    }

    public String getDescription() {
        return quantity + " × PHP " + String.format("%.0f", unitPrice);
    }

    public abstract double calculateSubtotal();
}

class RegularProduct extends Product {

    public RegularProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    @Override
    public double calculateSubtotal() {
        return getBaseSubtotal();
    }
}

class DiscountedProduct extends Product {

    private double discountPercent;

    public DiscountedProduct(String name, double unitPrice, int quantity, double discountPercent) {
        super(name, unitPrice, quantity);
        setDiscountPercent(discountPercent);
    }

    public void setDiscountPercent(double discountPercent) {
        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Discount must be 0 to 100.");
        }
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculateSubtotal() {
        return getBaseSubtotal() - (getBaseSubtotal() * discountPercent / 100);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", " + String.format("%.0f", discountPercent) + "% off";
    }
}

class BundleProduct extends Product {

    public BundleProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    @Override
    public double calculateSubtotal() {
        int completeGroups = getQuantity() / 3;
        int remainingUnits = getQuantity() % 3;
        int unitsToPay = (completeGroups * 2) + remainingUnits;
        return unitsToPay * getUnitPrice();
    }
}

class CheckoutDemo {

    public static void main(String[] args) {
        ArrayList<Product> cart = new ArrayList<>();
        cart.add(new RegularProduct("Regular", 100, 2));
        cart.add(new DiscountedProduct("Discounted", 200, 3, 10));
        cart.add(new BundleProduct("Bundle", 50, 7));

        double grandTotal = 0;
        String line1 = "";
        String line2 = "";

        for (int i = 0; i < cart.size(); i++) {
            Product p = cart.get(i);
            double subtotal = p.calculateSubtotal();
            grandTotal += subtotal;

            String text = p.getName() + " (" + p.getDescription() + "): PHP " + String.format("%,.2f", subtotal);
            if (i < 2) {
                line1 += (i == 0 ? "" : " | ") + text;
            } else {
                line2 += text;
            }
        }

        System.out.println(line1);
        System.out.println(line2 + " | Grand total: PHP " + String.format("%,.2f", grandTotal));
    }
}

// PROGRAM 10

abstract class UtilityAccount {

    private String accountNumber;
    private String accountHolder;
    private String type;

    public UtilityAccount(String accountNumber, String accountHolder, String type) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.type = type;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getType() {
        return type;
    }

    public String getDescription() {
        return type;
    }

    public abstract double calculateBill();
}

class ElectricityAccount extends UtilityAccount {

    private double kwhUsed;

    public ElectricityAccount(String accountNumber, String accountHolder, double kwhUsed) {
        super(accountNumber, accountHolder, "Electricity");
        setKwhUsed(kwhUsed);
    }

    public void setKwhUsed(double kwhUsed) {
        if (kwhUsed < 0) {
            throw new IllegalArgumentException("Usage cannot be negative.");
        }
        this.kwhUsed = kwhUsed;
    }

    @Override
    public double calculateBill() {
        if (kwhUsed <= 100) {
            return kwhUsed * 10;
        }
        return (100 * 10) + ((kwhUsed - 100) * 15);
    }

    @Override
    public String getDescription() {
        return getType() + " (" + String.format("%.0f", kwhUsed) + " kWh)";
    }
}

class WaterAccount extends UtilityAccount {

    private double cubicMeters;

    public WaterAccount(String accountNumber, String accountHolder, double cubicMeters) {
        super(accountNumber, accountHolder, "Water");
        setCubicMeters(cubicMeters);
    }

    public void setCubicMeters(double cubicMeters) {
        if (cubicMeters < 0) {
            throw new IllegalArgumentException("Usage cannot be negative.");
        }
        this.cubicMeters = cubicMeters;
    }

    @Override
    public double calculateBill() {
        if (cubicMeters <= 10) {
            return cubicMeters * 20;
        }
        return (10 * 20) + ((cubicMeters - 10) * 35);
    }

    @Override
    public String getDescription() {
        return getType() + " (" + String.format("%.0f", cubicMeters) + " m³)";
    }
}

class InternetAccount extends UtilityAccount {

    private double gbUsed;

    public InternetAccount(String accountNumber, String accountHolder, double gbUsed) {
        super(accountNumber, accountHolder, "Internet");
        setGbUsed(gbUsed);
    }

    public void setGbUsed(double gbUsed) {
        if (gbUsed < 0) {
            throw new IllegalArgumentException("Usage cannot be negative.");
        }
        this.gbUsed = gbUsed;
    }

    @Override
    public double calculateBill() {
        if (gbUsed <= 100) {
            return 999;
        }
        return 999 + ((gbUsed - 100) * 10);
    }

    @Override
    public String getDescription() {
        return getType() + " (" + String.format("%.0f", gbUsed) + " GB)";
    }
}

class UtilityBillingDemo {

    public static void main(String[] args) {
        UtilityAccount[] accounts = {
            new ElectricityAccount("U-001", "Campus A", 120),
            new WaterAccount("U-002", "Campus A", 15),
            new InternetAccount("U-003", "Campus A", 120)
        };

        UtilityAccount highest = accounts[0];
        String line = "";

        for (int i = 0; i < accounts.length; i++) {
            double bill = accounts[i].calculateBill();
            if (bill > highest.calculateBill()) {
                highest = accounts[i];
            }
            line += accounts[i].getDescription() + ": PHP " + String.format("%,.2f", bill);
            if (i < accounts.length - 1) {
                line += " | ";
            }
        }

        System.out.println(line);
        System.out.println("Highest bill: " + highest.getType() + ", PHP "
                + String.format("%,.2f", highest.calculateBill()));
    }
}
