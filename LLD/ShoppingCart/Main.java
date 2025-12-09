package LLD.ShoppingCart;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Product product = new Product(1, "Car", 1100000, 4);
        ShoppingCart shopping = new ShoppingCart();
        shopping.products = Arrays.asList(product);

        System.out.println(shopping.getTotalPrice());
    }
}
