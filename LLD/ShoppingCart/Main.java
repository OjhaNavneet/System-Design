package LLD.ShoppingCart;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        Product laptop = new Product("L001", "Laptop Pro", 1200.00, 5);
        Product mouse = new Product("M002", "Wireless Mouse", 25.00, 50);
        Product monitor = new Product("N003", "4K Monitor", 350.00, 2);

        ShoppingCart myCart = new ShoppingCart();
        System.out.println("--- Initial Inventory ---");
        System.out.println(laptop.getName() + " Inventory: " + laptop.getInventoryLevel());
        System.out.println(monitor.getName() + " Inventory: " + monitor.getInventoryLevel());
        System.out.println("-------------------------");
        myCart.addItem(laptop, 1); 
        myCart.addItem(mouse, 5); 
        myCart.addItem(monitor, 2); 
        
        System.out.println("\n--- Inventory After Successful Additions ---");
        System.out.println(laptop.getName() + " Inventory: " + laptop.getInventoryLevel());
        System.out.println(monitor.getName() + " Inventory: " + monitor.getInventoryLevel()); 
        myCart.addItem(monitor, 1); 

        double cartTotal = myCart.calculateTotal();
        System.out.println("\n🛒 Cart Total: $" + String.format("%.2f", cartTotal));

        myCart.removeItem(mouse);
        System.out.println("\n--- Inventory After Removal ---");
        System.out.println(mouse.getName() + " Inventory: " + mouse.getInventoryLevel());
        
        double newTotal = myCart.calculateTotal();
        System.out.println("🛒 New Cart Total: $" + String.format("%.2f", newTotal));
    }
}
