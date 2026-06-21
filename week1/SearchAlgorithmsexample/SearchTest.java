public class SearchTest {
    public static void main(String[] args) {
        System.out.println("--- Testing E-commerce Insertion-On-Entry --- \n");

        // 1. Create our inventory with a capacity of 5 products
        SortedInventory inventory = new SortedInventory(5);

        // 2. Insert data in completely mixed up, UNSORTED order
        System.out.println("Entering products into inventory...");
        inventory.addProduct(new Product("P150", "Desk Chair", "Furniture"));
        inventory.addProduct(new Product("P101", "Laptop", "Electronics"));
        inventory.addProduct(new Product("P135", "Running Shoes", "Footwear"));
        inventory.addProduct(new Product("P105", "Smartphone", "Electronics"));
        inventory.addProduct(new Product("P120", "Coffee Maker", "Appliances"));
        System.out.println("\nAll products added. Inventory is guaranteed sorted!");

        // 3. Fetch our ready-to-use sorted array
        Product[] sortedProducts = inventory.getProducts();
        String searchId = "P135";

        // 4. Test Binary Search (No extra sorting step required!)
        System.out.println("\nExecuting Binary Search instantly on the pre-sorted array...");
        Product resultBinary = SearchAlgos.binarySearch(sortedProducts, searchId);
        
        // Fixed here to cleanly output the exact attributes if found
        if (resultBinary != null) {
            System.out.println("Result found -> Product ID: " + resultBinary.getProductId() + 
                               ", Product Name: " + resultBinary.getProductName() + 
                               ", Category: " + resultBinary.getCategory());
        } else {
            System.out.println("Result: Not Found");
        }
    }
}