import java.util.*;

// Encapsulated Product class
class Product {
    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalPrice() {
        return price * quantity;
    }
}

// Payment interface
interface Payment {
    double pay(double amount);
}

// Festive discount class
class FestiveDiscount implements Payment {
    public double pay(double amount) {
        return amount * 0.90; // 10% off
    }
}

// Bulk discount class
class BulkDiscount implements Payment {
    public double pay(double amount) {
        return amount * 0.80; // 20% off
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());

        ArrayList<Product> cart = new ArrayList<>();
        double total = 0;

        for (int i = 0; i < n; i++) {
            String[] input = sc.nextLine().trim().split(" ");
            String name = input[0];
            double price = Double.parseDouble(input[1]);
            int quantity = Integer.parseInt(input[2]);

            Product p = new Product(name, price, quantity);
            cart.add(p);
            total += p.getTotalPrice();
        }

        String discountType = sc.nextLine().trim().toLowerCase();
        Payment discount;

        if (discountType.equals("festive")) {
            discount = new FestiveDiscount();
        } else if (discountType.equals("bulk")) {
            boolean applyBulk = false;
            for (Product p : cart) {
                if (p.getQuantity() > 5) {
                    applyBulk = true;
                    break;
                }
            }
            discount = applyBulk ? new BulkDiscount() : amount -> amount; // No discount if condition not met
        } else {
            discount = amount -> amount; // No discount
        }

        for (Product p : cart) {
            System.out.println("Product: " + p.getName() + ", Price: " + p.getPrice() + ", Quantity: " + p.getQuantity());
        }

        double finalAmount = discount.pay(total);
        System.out.println("Total Amount Payable: " + finalAmount);
    }
}
