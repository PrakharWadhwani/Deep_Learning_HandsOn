public class SortedInventory {
    private Product[] products;
    private int size;

    public SortedInventory(int capacity) {
        this.products = new Product[capacity];
        this.size = 0;
    }
    public void addProduct(Product product) {
        if (size >= products.length) {
            throw new IllegalStateException("Inventory is full");
        }
        products[size++] = product;
        sortProducts();
    }

    private void sortProducts() {
        for (int i = 1; i < size; i++) {
            Product key = products[i];
            int j = i - 1;
            while (j >= 0 && products[j].getProductId().compareToIgnoreCase(key.getProductId()) > 0) {
                products[j + 1] = products[j];
                j--;
            }
            products[j + 1] = key;
        }
    }
    
    public Product[] getProducts() {
        Product[] sortedArray = new Product[size];
        System.arraycopy(products, 0, sortedArray, 0, size);
        return sortedArray;
    }
}
