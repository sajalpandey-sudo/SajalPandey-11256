import java.util.Scanner;

class Product {
    private String productName;
    private int quantity;
    private int threshold;

    public Product(String productName, int quantity, int threshold) {
        this.productName = productName;
        this.quantity = quantity;
        this.threshold = threshold;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getThreshold() {
        return threshold;
    }

    public void addStock(int amount) {
        quantity += amount;
        System.out.println("Stock updated successfully!");
    }

    public boolean isLowStock() {
        return quantity < threshold;
    }

    public void displayProduct() {
        System.out.println(productName + " | Qty: " + quantity + " | Threshold: " + threshold);
    }
}


class InventoryManager {
    private Product[] products;
    private int count;

    public InventoryManager(int size) {
        products = new Product[size];
        count = 0;
    }

    public void addProduct(Product p) {
        products[count] = p;
        count++;
    }

    public void displayInventory() {
        System.out.println("\n--- INVENTORY LIST ---");
        for (int i = 0; i < count; i++) {
            products[i].displayProduct();
        }
    }

    public void checkLowStock() {
        System.out.println("\n--- LOW STOCK ALERT ---");
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (products[i].isLowStock()) {
                System.out.println(products[i].getProductName() + " is LOW on stock!");
                found = true;
            }
        }

        if (!found) {
            System.out.println("All products have sufficient stock.");
        }
    }

    public void updateStock(String name, int amount) {
        for (int i = 0; i < count; i++) {
            if (products[i].getProductName().equalsIgnoreCase(name)) {
                products[i].addStock(amount);
                return;
            }
        }
        System.out.println("Product not found!");
    }
}


public class project9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        InventoryManager manager = new InventoryManager(50);

        manager.addProduct(new Product("Laptop", 50, 10));
        manager.addProduct(new Product("Mouse", 5, 10));
        manager.addProduct(new Product("Keyboard", 25, 8));

        int choice;

        do {
            System.out.println("\n===== WAREHOUSE INVENTORY SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. Display Inventory");
            System.out.println("3. Check Low Stock");
            System.out.println("4. Update Stock");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter product name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();
                    System.out.print("Enter threshold: ");
                    int th = sc.nextInt();

                    manager.addProduct(new Product(name, qty, th));
                    System.out.println("Product added successfully!");
                    break;

                case 2:
                    manager.displayInventory();
                    break;

                case 3:
                    manager.checkLowStock();
                    break;

                case 4:
                    System.out.print("Enter product name: ");
                    String pname = sc.nextLine();
                    System.out.print("Enter stock to add: ");
                    int add = sc.nextInt();
                    manager.updateStock(pname, add);
                    break;

                case 5:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}