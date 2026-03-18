import java.util.Scanner;

class Cab {
    int cabId;
    String cabModel;
    String driverName;
    double ratePerKm;

    Cab(int cabId, String cabModel, String driverName, double ratePerKm) 
    {
        this.cabId = cabId;
        this.cabModel = cabModel;
        this.driverName = driverName;
        this.ratePerKm = ratePerKm;
    }

    void displayCabDetails() 
    {
        System.out.println("Cab ID: " + cabId);
        System.out.println("Cab Model: " + cabModel);
        System.out.println("Driver Name: " + driverName);
        System.out.println("Rate per Km: " + ratePerKm);
    }
}

class Booking {
    int bookingId;
    int cabId;
    String customerName;
    double distance;
    double fare;

    Booking(int bookingId, int cabId, String customerName, double distance, double fare) {
        this.bookingId = bookingId;
        this.cabId = cabId;
        this.customerName = customerName;
        this.distance = distance;
        this.fare = fare;
    }

    void displayBookingDetails() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Cab ID: " + cabId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Distance: " + distance);
        System.out.println("Fare: " + fare);
    }
}

class Payment {
    int paymentId;
    int bookingId;
    double amount;
    String paymentStatus;

    Payment(int paymentId, int bookingId, double amount) {
        this.paymentId = paymentId;
        this.bookingId = bookingId;
        this.amount = amount;
        this.paymentStatus = "Pending";
    }

    void processPayment() {
        // Simulate payment processing
        this.paymentStatus = "Completed";
        System.out.println("Payment of " + amount + " processed successfully for Booking ID " + bookingId);
    }

    void displayPaymentDetails() {
        System.out.println("Payment ID: " + paymentId);
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Amount: " + amount);
        System.out.println("Payment Status: " + paymentStatus);
    }
}

public class CabBookingSystem {
static Scanner scanner=new Scanner(System.in);
    static Cab[] cabs = new Cab[10]; // Array to store cab details
    static Booking[] bookings = new Booking[10]; // Array to store booking details
    static Payment[] payments = new Payment[10]; // Array to store payment details
    static int cabCount = 0;
    static int bookingCount = 0;
    static int paymentCount = 0;

    public static void main(String[] args) {
        
        boolean running = true;

        while (running) {
            System.out.println("\nCab Booking System:");
            System.out.println("1. Add Cab");
            System.out.println("2. Display Cabs");
            System.out.println("3. Book a Cab");
            System.out.println("4. Display Bookings");
            System.out.println("5. Make Payment");
            System.out.println("6. Display Payments");
            System.out.println("7. Find Cab by ID");
            System.out.println("8. Calculate Total Earnings");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1 -> addCab();
                case 2 -> displayCabs();
                case 3 -> bookCab();
                case 4 -> displayBookings();
                case 5 -> makePayment();
                case 6 -> displayPayments();
                case 7 -> findCabById();
                case 8 -> calculateTotalEarnings();
                case 9 -> {
                    running = false;
                    System.out.println("Exiting system. Goodbye!");
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    static void addCab() {
        if (cabCount < cabs.length) {
            System.out.print("Enter Cab ID: ");
            int cabId = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            System.out.print("Enter Cab Model: ");
            String cabModel = scanner.nextLine();
            System.out.print("Enter Driver Name: ");
            String driverName = scanner.nextLine();
            System.out.print("Enter Rate per Km: ");
            double ratePerKm = scanner.nextDouble();

            cabs[cabCount++] = new Cab(cabId, cabModel, driverName, ratePerKm);
            System.out.println("Cab added successfully.");
        } else {
            System.out.println("Cannot add more cabs. Storage full.");
        }
    }

    static void displayCabs() {
        System.out.println("\nCab Details:");
        for (int i = 0; i < cabCount; i++) {
            cabs[i].displayCabDetails();
            System.out.println("--------------------");
        }
    }

    static void bookCab() {
        if (bookingCount < bookings.length) {
            System.out.print("Enter Booking ID: ");
            int bookingId = scanner.nextInt();
            System.out.print("Enter Cab ID: ");
            int cabId = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            System.out.print("Enter Customer Name: ");
            String customerName = scanner.nextLine();
            System.out.print("Enter Distance (in Km): ");
            double distance = scanner.nextDouble();

            double fare = 0;
            boolean cabFound = false;

            for (int i = 0; i < cabCount; i++) {
                if (cabs[i].cabId == cabId) {
                    fare = cabs[i].ratePerKm * distance;
                    cabFound = true;
                    break;
                }
            }

            if (cabFound) {
                bookings[bookingCount++] = new Booking(bookingId, cabId, customerName, distance, fare);
                System.out.println("Booking completed successfully.");
            } else {
                System.out.println("Cab ID not found.");
            }
        } else {
            System.out.println("Cannot add more bookings. Storage full.");
        }
    }

    static void displayBookings() {
        System.out.println("\nBooking Details:");
        for (int i = 0; i < bookingCount; i++) {
            bookings[i].displayBookingDetails();
            System.out.println("--------------------");
        }
    }

    static void makePayment() {
        if (paymentCount < payments.length) {
            System.out.print("Enter Payment ID: ");
            int paymentId = scanner.nextInt();
            System.out.print("Enter Booking ID: ");
            int bookingId = scanner.nextInt();

            double amount = 0;
            boolean bookingFound = false;

            for (int i = 0; i < bookingCount; i++) {
                if (bookings[i].bookingId == bookingId) {
                    amount = bookings[i].fare;
                    bookingFound = true;
                    break;
                }
            }

            if (bookingFound) {
                Payment payment = new Payment(paymentId, bookingId, amount);
                payment.processPayment();
                payments[paymentCount++] = payment;
            } else {
                System.out.println("Booking ID not found.");
            }
        } else {
            System.out.println("Cannot process more payments. Storage full.");
        }
    }

    static void displayPayments() {
        System.out.println("\nPayment Details:");
        for (int i = 0; i < paymentCount; i++) {
            payments[i].displayPaymentDetails();
            System.out.println("--------------------");
        }
    }

    static void findCabById() {
        System.out.print("Enter Cab ID to search: ");
        int cabId = scanner.nextInt();
        boolean found = false;

        for (int i = 0; i < cabCount; i++) {
            if (cabs[i].cabId == cabId) {
                cabs[i].displayCabDetails();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Cab ID not found.");
        }
    }

    static void calculateTotalEarnings() {
        double totalEarnings = 0;

        for (int i = 0; i < bookingCount; i++) {
            totalEarnings += bookings[i].fare;
        }

        System.out.println("Total Earnings from all bookings: " + totalEarnings);
    }
}
