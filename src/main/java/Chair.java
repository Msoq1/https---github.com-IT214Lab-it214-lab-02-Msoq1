public class Chair extends Item {
    private final double costToAssemble = 2.0; 
    private boolean hasCushion;

    public Chair() {
        super();
    }

    public Chair(String name, String code, double price, int quantity,
                 boolean isElectronic, boolean warranty, boolean hasCushion) {
        super(name, code, price, quantity, isElectronic, warranty);
        this.hasCushion = hasCushion;
    }

    public double getCostToAssemble() {
        return costToAssemble;
    }

    public boolean hasCushion() {
        return hasCushion;
    }

    public void setHasCushion(boolean hasCushion) {
        this.hasCushion = hasCushion;
    }

    @Override
    public String toString() {
        return "Chair{" +
                "name='" + getName() + '\'' +
                ", code='" + getCode() + '\'' +
                ", price=" + getPrice() +
                ", quantity=" + getQuantity() +
                ", isElectronic=" + isElectronic() +
                ", warranty=" + isWarranty() +
                ", costToAssemble=" + costToAssemble +
                ", hasCushion=" + hasCushion +
                '}';
    }
}