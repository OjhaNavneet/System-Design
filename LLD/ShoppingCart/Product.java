package LLD.ShoppingCart;

public class Product {
    public int id;
    public String name;
    public int price;
    public int inventoryLevel;

    public Product(int id, String name, int price, int inventoryLevel) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.inventoryLevel = inventoryLevel;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getInventoryLevel() {
        return inventoryLevel;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setInventoryLevel(int inventoryLevel) {
        this.inventoryLevel = inventoryLevel;
    }
}
