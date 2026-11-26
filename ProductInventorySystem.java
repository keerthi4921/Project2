import java.util.*;

public class ProductInventorySystem {

    static Scanner sc = new Scanner(System.in);

    static HashMap<Integer, Integer> inventory = new HashMap<>();
    static HashMap<Integer, String> names = new HashMap<>();
    static HashMap<Integer, String> productCategories = new HashMap<>();
    static HashMap<Integer, Double> prices = new HashMap<>();

    static HashSet<String> categories = new HashSet<>();
    static LinkedHashSet<String> recentProducts = new LinkedHashSet<>();

    static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.println("Enter a valid integer:");
            sc.next();
        }
        int n = sc.nextInt();
        sc.nextLine();
        return n;
    }

    static double readPrice() {
        while (!sc.hasNextDouble()) {
            System.out.println("Enter a valid price:");
            sc.next();
        }
        double n = sc.nextDouble();
        sc.nextLine();
        return n;
    }

    static void addProduct() {
        System.out.print("Product ID: ");
        int id = readInt();

        if (inventory.containsKey(id)) {
            System.out.println("Duplicate product ID!");
            return;
        }

        System.out.print("Product Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Category: ");
        String category = sc.nextLine().trim();
        System.out.print("Price: ");
        double price = readPrice();
        System.out.print("Quantity: ");
        int quantity = readInt();

        if (name.isEmpty() || category.isEmpty()
                || !Double.isFinite(price) || price < 0
                || quantity < 0) {
            System.out.println("Invalid product details!");
            return;
        }

        inventory.put(id, quantity);
        names.put(id, name);
        productCategories.put(id, category);
        prices.put(id, price);
        categories.add(category);
        recentProducts.add(name);

        System.out.println("Product Added Successfully!");
    }

    static boolean exists(int id) {
        if (!inventory.containsKey(id)) {
            System.out.println("Product not found!");
            return false;
        }
        return true;
    }

    static void displayProducts() {
        System.out.println("\nID\tProduct\tCategory\tPrice\tQuantity");

        for (int id : inventory.keySet()) {
            System.out.println(id + "\t" + names.get(id) + "\t"
                    + productCategories.get(id) + "\t"
                    + prices.get(id) + "\t" + inventory.get(id));
        }

        System.out.println("Total Products: " + inventory.size());
    }

    static void searchProduct() {
        System.out.print("Enter Product ID: ");
        int id = readInt();

        if (exists(id)) {
            System.out.println("Product: " + names.get(id));
            System.out.println("Category: " + productCategories.get(id));
            System.out.println("Price: " + prices.get(id));
            System.out.println("Quantity: " + inventory.get(id));
        }
    }

    static void updateQuantity(boolean sale) {
        System.out.print("Enter Product ID: ");
        int id = readInt();
        if (!exists(id)) return;

        System.out.print(sale ? "Quantity Sold: " : "New Stock Quantity: ");
        int quantity = readInt();

        if (quantity <= 0) {
            System.out.println("Quantity must be positive!");
            return;
        }

        int available = inventory.get(id);

        if (sale && quantity > available) {
            System.out.println("Insufficient stock!");
            return;
        }

        if (!sale && quantity > Integer.MAX_VALUE - available) {
            System.out.println("Quantity is too large!");
            return;
        }

        inventory.put(id, sale ? available - quantity : available + quantity);
        System.out.println("Stock Updated Successfully!");
        System.out.println("Remaining Quantity: " + inventory.get(id));
    }

    static void removeProduct() {
        System.out.print("Enter Product ID: ");
        int id = readInt();
        if (!exists(id)) return;

        String name = names.remove(id);
        inventory.remove(id);
        productCategories.remove(id);
        prices.remove(id);

        if (!names.containsValue(name)) {
            recentProducts.remove(name);
        }

        System.out.println("Product Removed!");
    }

    static void manageCategories() {
        System.out.println("1. Search Category");
        System.out.println("2. Remove Category");
        System.out.print("Enter Choice: ");
        int choice = readInt();

        System.out.print("Enter Category: ");
        String category = sc.nextLine().trim();

        if (choice == 1) {
            System.out.println(categories.contains(category)
                    ? "Category found!" : "Category not found!");
        } else if (choice == 2) {
            if (productCategories.containsValue(category)) {
                System.out.println("Category is used by a product!");
            } else {
                System.out.println(categories.remove(category)
                        ? "Category removed!" : "Category not found!");
            }
        }
    }

    static void sortedCategories() {
        TreeSet<String> sorted = new TreeSet<>(categories);

        System.out.println("Sorted Categories: " + sorted);

        if (!sorted.isEmpty()) {
            System.out.println("First: " + sorted.first());
            System.out.println("Last: " + sorted.last());
            System.out.println("Descending: " + sorted.descendingSet());
        }
    }

    static void recentMenu() {
        System.out.println("Recent Products: " + recentProducts);
        System.out.println("1. Search  2. Remove from Recent List");
        System.out.print("Enter Choice: ");
        int choice = readInt();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine().trim();

        if (choice == 1) {
            System.out.println(recentProducts.contains(name)
                    ? "Product found!" : "Product not found!");
        } else if (choice == 2) {
            System.out.println(recentProducts.remove(name)
                    ? "Removed from recent list!" : "Product not found!");
        }
    }

    static void report() {
        displayProducts();

        long total = 0;
        int highestId = -1;
        int highest = -1;

        System.out.println("\nProducts with quantity below 5:");

        for (Map.Entry<Integer, Integer> entry : inventory.entrySet()) {
            int id = entry.getKey();
            int quantity = entry.getValue();

            total += quantity;

            if (quantity < 5) {
                System.out.println(names.get(id) + ": " + quantity);
            }

            if (quantity > highest) {
                highest = quantity;
                highestId = id;
            }
        }

        System.out.println("Total Units Available: " + total);

        if (highestId != -1) {
            System.out.println("Highest Stock Product: "
                    + names.get(highestId) + " (" + highest + ")");
        }

        System.out.println("Unique Categories: " + categories);
        System.out.println("Total Unique Categories: " + categories.size());
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== PRODUCT INVENTORY SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. Display All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product Quantity");
            System.out.println("5. Sell Product");
            System.out.println("6. Remove Product");
            System.out.println("7. Add Product Category");
            System.out.println("8. Display Unique Categories");
            System.out.println("9. Display Sorted Categories");
            System.out.println("10. Display Recently Added Products");
            System.out.println("11. Generate Inventory Report");
            System.out.println("12. Exit");
            System.out.print("Enter Your Choice: ");

            int choice = readInt();

            switch (choice) {
                case 1 -> addProduct();
                case 2 -> displayProducts();
                case 3 -> searchProduct();
                case 4 -> updateQuantity(false);
                case 5 -> updateQuantity(true);
                case 6 -> removeProduct();
                case 7 -> {
                    System.out.print("Enter Category: ");
                    String category = sc.nextLine().trim();
                    System.out.println(!category.isEmpty()
                            && categories.add(category)
                            ? "Category Added!" : "Invalid or Duplicate Category!");
                }
                case 8 -> {
                    System.out.println("Categories: " + categories);
                    System.out.println("Total Unique Categories: "
                            + categories.size());
                    manageCategories();
                }
                case 9 -> sortedCategories();
                case 10 -> recentMenu();
                case 11 -> report();
                case 12 -> {
                    System.out.println("Thank You!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid Choice!");
            }
        }
    }
}