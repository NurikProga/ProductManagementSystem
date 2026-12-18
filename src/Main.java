public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Keyboard");
        products[0].setCategory("Accessories");
        products[0].setPrice(12500);

        products[1] = new Product("Webcam", "Electronics", 18900);

        products[2] = new Product();
        products[2].setName("Desk");
        products[2].setCategory("Furniture");
        products[2].setPrice(42000);

        products[3] = new Product("Headphones", "Audio", 21500);
        products[4] = new Product("Mouse pad", "Accessories", 3500);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i].toString());
        }
    }
}
