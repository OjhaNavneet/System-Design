package LLD.ShoppingCart;

import java.util.List;

public class ShoppingCart {
    public List<Product> products;
    public int inventoryLevel;
    public int totalPrice;

    public List<Product> getProducts() {
        return products;
    }

    public int getInventoryLevel() {
        return inventoryLevel;
    }

    public int getTotalPrice() {
        int totalPrice = 0;
        for(Product p : products) {
            totalPrice += p.price;
        }
        return totalPrice;
    }
}
