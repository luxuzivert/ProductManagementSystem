public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Keyboard");
        products[0].setCategory("Electronics");
        products[0].setPrice(25000.0);

        products[1] = new Product("Desk Lamp", "Furniture", 12000.0);

        products[2] = new Product();
        products[2].setName("Water Bottle");
        products[2].setCategory("Accessories");
        products[2].setPrice(4500.0);

        products[3] = new Product("Headphones", "Electronics", 42000.0);
        products[4] = new Product("Apple", "Food", 500.0);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====\n");

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}