package LLD.ShoppingCart;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ShoppingCart {
    public final List<CartItem> items;
    public ShoppingCart() {
        this.items = new ArrayList<>();
    }

    public boolean addItem(Product p, int quantityToAdd) {
        if (quantityToAdd <= 0) {
            System.out.println("Error: Quantity must be positive.");
            return false;
        }

        if (p.getInventoryLevel() < quantityToAdd) {
            System.out.println("Error: Insufficient stock for " + p.getName() + ". Available: " + p.getInventoryLevel());
            return false;
        }

        Optional<CartItem> existingItem = items.stream()
            .filter(item -> item.getProduct().getId().equals(p.getId()))
            .findFirst();

        if (existingItem.isPresent()) {
            // Case 1: Item already in cart, update quantity
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + quantityToAdd);
        } else {
            // Case 2: New item
            items.add(new CartItem(p, quantityToAdd));
        }

        p.updateInventory(-quantityToAdd); 
        System.out.println("✅ Added " + quantityToAdd + "x " + p.getName() + " to cart.");
        return true;
    }


    public void removeItem(Product p) {
        items.removeIf(item -> {
            if (item.getProduct().getId().equals(p.getId())) {
                p.updateInventory(item.getQuantity()); 
                System.out.println("❌ Removed " + item.getQuantity() + "x " + p.getName() + " from cart and returned stock.");
                return true;
            }
            return false;
        });
    }

    public double calculateTotal() {
        double total = 0.0;
        for (CartItem item : items) {
            total += item.getLineTotal();
        }
        return total;
    }

    public List<CartItem> getItems() {
        return items;
    }
}
