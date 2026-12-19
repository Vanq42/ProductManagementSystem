import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Product[] products = new Product[5];
        products[0] = new Product();
        products[1] = new Product("Sandwich", "Food", 3.0);
        products[2] = new Product();
        products[3] = new Product("Pants", "Clothing", 50.0);
        products[4] = new Product("Smart watches", "Electronic device", 100.0);

        products[0].setName("Candybar");
        products[0].setCategory("Food");
        products[0].setPrice(1.0);

        products[2].setName("Home");
        products[2].setCategory("Real estate");
        products[2].setPrice(500000.0);

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}
