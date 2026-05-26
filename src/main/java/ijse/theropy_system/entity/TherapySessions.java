package ijse.theropy_system.entity;

public class TherapySession {


    int itemId;
    int qty;
    double itemPrice;

    public TherapySession() {
    }


    public TherapySession(int itemId, int qty, double itemPrice) {
        this.itemId = itemId;
        this.qty = qty;
        this.itemPrice = itemPrice;
    }


    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public double getItemPrice() {
        return itemPrice;
    }

    public void setItemPrice(double itemPrice) {
        this.itemPrice = itemPrice;
    }

}
