import java.util.Scanner;

class Product {
    private int id;
    private String name;
    private String category;
    private String supplier;
    private int quantity;
    private int threshold;
    private double price;

    public Product(int id, String name, String category,
                   String supplier, int quantity,
                   int threshold, double price) {

        this.id = id;
        this.name = name;
        this.category = category;
        this.supplier = supplier;
        this.quantity = quantity;
        this.threshold = threshold;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public boolean isLowStock() {
        return quantity <= threshold;
    }

    public boolean isOutOfStock() {
        return quantity == 0;
    }

    public void addStock(int amount) {
        quantity += amount;
    }

    public void sellStock(int amount) {
        if (amount <= quantity) {
            quantity -= amount;
            System.out.println("Sale completed successfully!");
        } else {
            System.out.println("Not enough stock available!");
        }
    }

    public double getInventoryValue() {
        return quantity * price;
    }

    public void display() {
        System.out.println("-------------------------------------");
        System.out.println("Product ID : " + id);
        System.out.println("Name       : " + name);
        System.out.println("Category   : " + category);
        System.out.println("Supplier   : " + supplier);
        System.out.println("Quantity   : " + quantity);
        System.out.println("Price      : ₹" + price);
        System.out.println("-------------------------------------");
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

        if (count == products.length) {
            System.out.println("Inventory Full!");
            return;
        }

        products[count++] = p;
        System.out.println("Product added successfully!");
    }

    public void displayInventory() {

        if (count == 0) {
            System.out.println("Inventory is empty.");
            return;
        }

        System.out.println("\n===== INVENTORY LIST =====");

        for (int i = 0; i < count; i++) {
            products[i].display();
        }
    }

    public void searchProduct(int id) {

        for (int i = 0; i < count; i++) {

            if (products[i].getId() == id) {
                System.out.println("\nProduct Found:");
                products[i].display();
                return;
            }
        }

        System.out.println("Product not found!");
    }

    public void updateStock(int id, int amount) {

        for (int i = 0; i < count; i++) {

            if (products[i].getId() == id) {
                products[i].addStock(amount);
                System.out.println("Stock updated successfully!");
                return;
            }
        }

        System.out.println("Product not found!");
    }

    public void sellProduct(int id, int qty) {

        for (int i = 0; i < count; i++) {

            if (products[i].getId() == id) {
                products[i].sellStock(qty);
                return;
            }
        }

        System.out.println("Product not found!");
    }

    public void lowStockReport() {

        boolean found = false;

        System.out.println("\n===== LOW STOCK REPORT =====");

        for (int i = 0; i < count; i++) {

            if (products[i].isLowStock()) {
                System.out.println(products[i].getName()
                        + " (Qty: " + products[i].getQuantity() + ")");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No low stock products.");
        }
    }

    public void outOfStockReport() {

        boolean found = false;

        System.out.println("\n===== OUT OF STOCK REPORT =====");

        for (int i = 0; i < count; i++) {

            if (products[i].isOutOfStock()) {
                System.out.println(products[i].getName());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No products are out of stock.");
        }
    }

    public void totalInventoryValue() {

        double total = 0;

        for (int i = 0; i < count; i++) {
            total += products[i].getInventoryValue();
        }

        System.out.printf("Total Inventory Value = ₹%.2f%n", total);
    }
}

public class  project9{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        InventoryManager manager = new InventoryManager(100);

        // Sample Products
        manager.addProduct(
                new Product(101, "Laptop",
                        "Electronics", "Dell",
                        50, 10, 55000));

        manager.addProduct(
                new Product(102, "Mouse",
                        "Accessories", "Logitech",
                        5, 10, 500));

        manager.addProduct(
                new Product(103, "Keyboard",
                        "Accessories", "HP",
                        25, 8, 1200));

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println(" WAREHOUSE INVENTORY MANAGEMENT ");
            System.out.println("=================================");
            System.out.println("1. Add Product");
            System.out.println("2. Display Inventory");
            System.out.println("3. Search Product");
            System.out.println("4. Update Stock");
            System.out.println("5. Sell Product");
            System.out.println("6. Low Stock Report");
            System.out.println("7. Out Of Stock Report");
            System.out.println("8. Total Inventory Value");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Supplier: ");
                    String supplier = sc.nextLine();

                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    System.out.print("Enter Threshold: ");
                    int threshold = sc.nextInt();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    manager.addProduct(
                            new Product(id, name, category,
                                    supplier, qty,
                                    threshold, price));
                    break;

                case 2:
                    manager.displayInventory();
                    break;

                case 3:

                    System.out.print("Enter Product ID: ");
                    int searchId = sc.nextInt();

                    manager.searchProduct(searchId);
                    break;

                case 4:

                    System.out.print("Enter Product ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter Stock Amount: ");
                    int stock = sc.nextInt();

                    manager.updateStock(updateId, stock);
                    break;

                case 5:

                    System.out.print("Enter Product ID: ");
                    int sellId = sc.nextInt();

                    System.out.print("Enter Quantity Sold: ");
                    int sellQty = sc.nextInt();

                    manager.sellProduct(sellId, sellQty);
                    break;

                case 6:
                    manager.lowStockReport();
                    break;

                case 7:
                    manager.outOfStockReport();
                    break;

                case 8:
                    manager.totalInventoryValue();
                    break;

                case 9:
                    System.out.println("Thank You For Using The System!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 9);
    }
}