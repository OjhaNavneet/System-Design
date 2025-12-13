package LLD.ShoppingCart;

public class Product {
    public String id;
    public String name;
    public double price;
    public int inventoryLevel;

    public Product(String id, String name, double price, int inventoryLevel) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.inventoryLevel = inventoryLevel;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getInventoryLevel() {
        return inventoryLevel;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setInventoryLevel(int inventoryLevel) {
        this.inventoryLevel = inventoryLevel;
    }

    public void updateInventory(int quantityChange) {
        this.inventoryLevel += quantityChange;
    }
}
