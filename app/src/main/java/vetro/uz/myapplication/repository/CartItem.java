package vetro.uz.myapplication.repository;

public class CartItem {
    private InfoData food;
    private int quantity;

    public CartItem(InfoData food, int quantity) {
        this.food = food;
        this.quantity = quantity;
    }

    public InfoData getFood() {
        return food;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return food.getFoodPrice() * quantity;
    }
}