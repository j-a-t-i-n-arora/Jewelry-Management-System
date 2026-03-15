import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InventoryManager manager = new InventoryManager();
        boolean running = true;

        System.out.println("*****************************************");
        System.out.println(" SHREE SHYAM JEWELLERS MANAGEMENT SYSTEM ");
        System.out.println("*****************************************");

        while (running) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. View Inventory");
            System.out.println("2. Add New Jewelry Item");
            System.out.println("3. Process a Sale");
            System.out.println("4. Check Low Stock ");
            System.out.println("5. Live Market Valuation");
            System.out.println("6. Exit System");
            System.out.print("Select an option (1-6): ");

            int choice = scanner.nextInt();
            scanner.nextLine(); //yeh nhi hoga toh next input glitch hojayega toh leftover consune krne ke liye dalte hai.

            switch (choice) {
                case 1:
                    manager.viewInventory();
                    break;
                
                case 2:
                    System.out.print("Enter Item Name (e.g., 22K Gold Bangle): ");
                    String name = scanner.nextLine();
                    
                    System.out.print("Enter Category (Ring, Necklace, etc.): ");
                    String category = scanner.nextLine();
                    
                    System.out.print("Enter Source/Origin (e.g., Jaipur, Dubai): ");
                    String origin = scanner.nextLine();
                    
                    System.out.print("Enter Weight in Grams: ");
                    double weight = scanner.nextDouble();
                    
                    System.out.print("Enter Price (₹): ");
                    double price = scanner.nextDouble();
                    
                    System.out.print("Enter Initial Stock Quantity: ");
                    int stock = scanner.nextInt();
                    
                    // Package it into the constructor
                    JewelleryItem newItem = new JewelleryItem(name, category, weight, price, stock, origin);
                    manager.addNewItem(newItem);
                    break;

                case 3:
                    System.out.println("\n--- PROCESS SALE ---");
                    manager.viewInventory(); // Show items so they know the IDs
                    System.out.print("Enter the Item ID being sold: ");
                    int sellId = scanner.nextInt();
                    
                    System.out.print("Enter Quantity Sold: ");
                    int qty = scanner.nextInt();

                    System.out.print("Enter final selling price per unit: ");
                    double customPrice = scanner.nextDouble();
                    
                    manager.processSale(sellId, qty , customPrice);
                    break;

                case 4:
                    manager.checkLowStock();
                    break;

                case 5:
                    System.out.println("\n--- LIVE MARKET VALUATION ---");
                    System.out.print("Enter today's Gold Rate (per gram) in ₹: ");
                    double goldRate = scanner.nextDouble();
                    
                    System.out.print("Enter today's Silver Rate (per gram) in ₹: ");
                    double silverRate = scanner.nextDouble();
                    
                    manager.calculateLiveValue(goldRate, silverRate);
                    break;

                case 6:
                    System.out.println("\nSaving data... Disconnecting from database...");
                    System.out.println("Goodbye! Closing management System.");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }
}