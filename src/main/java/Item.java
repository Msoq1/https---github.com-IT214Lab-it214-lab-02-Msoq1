public class Item {
    private String name;
    private String code;
    private double price;
    private int quantity;
    private boolean isElectronic;
    private boolean warranty;

    public Item() {
    }

    public Item(String name, String code, double price, int quantity, boolean isElectronic, boolean warranty) {
        this.name = name;
        this.code = code;
        this.price = price;
        this.quantity = quantity;
        this.isElectronic = isElectronic;
        this.warranty = warranty;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isElectronic() {
        return isElectronic;
    }

    public void setElectronic(boolean electronic) {
        isElectronic = electronic;
    }

    public boolean isWarranty() {
        return warranty;
    }

    public void setWarranty(boolean warranty) {
        this.warranty = warranty;
    }

    @Override
    public String toString() {
        return "Item{" +
                "name='" + name + '\'' +
                ", code='" + code + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                ", isElectronic=" + isElectronic +
                ", warranty=" + warranty +
                '}';
    }
}