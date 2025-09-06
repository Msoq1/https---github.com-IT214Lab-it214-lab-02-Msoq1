public class Table extends Item {
    private final double costToAssemble = 2.0;
    private boolean isExtendable;

    public Table() {
        super();
    }

    public Table(String name, String code, double price, int quantity,
                 boolean isElectronic, boolean warranty, boolean isExtendable) {
        super(name, code, price, quantity, isElectronic, warranty);
        this.isExtendable = isExtendable;
    }

    public double getCostToAssemble() {
        return costToAssemble;
    }

    public boolean isExtendable() {
        return isExtendable;
    }

    public void setExtendable(boolean extendable) {
        isExtendable = extendable;
    }

    @Override
    public String toString() {
        return "Table{" +
                "name='" + getName() + '\'' +
                ", code='" + getCode() + '\'' +
                ", price=" + getPrice() +
                ", quantity=" + getQuantity() +
                ", isElectronic=" + isElectronic() +
                ", warranty=" + isWarranty() +
                ", costToAssemble=" + costToAssemble +
                ", isExtendable=" + isExtendable +
                '}';
    }
}