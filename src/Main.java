import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("macbook air m4");
        products[0].setCategory("laptop");
        products[0].setPrice(550000);

        products[1] = new Product("lenovo log", "laptop", 400000);

        products[2] = new Product();
        products[2].setName("iphone 18 pro");
        products[2].setCategory("phone");
        products[2].setPrice(800000);

        products[3] = new Product("attack shark", "gadget", 15000);

        products[4] = new Product("soundcore space one", "gadget", 50000);


        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}