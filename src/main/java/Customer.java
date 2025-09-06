import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String name;
    private String phoneNumber;
    private List<Item> purchasedItems;

    public Customer() {
        purchasedItems = new ArrayList<>();
    }

    public Customer(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        purchasedItems = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public List<Item> getPurchasedItems() {
        return purchasedItems;
    }

    public boolean buy(Item item, Store store, int quantity) {
        for (Item storeItem : store.getItems()) {
            if (storeItem.getCode().equals(item.getCode())) {
                if (storeItem.getQuantity() >= quantity) {
                    storeItem.setQuantity(storeItem.getQuantity() - quantity);
                    Item purchased;
                    if (storeItem instanceof Chair) {
                        Chair chairInStore = (Chair) storeItem;
                        purchased = new Chair(
                                chairInStore.getName(),
                                chairInStore.getCode(),
                                chairInStore.getPrice(),
                                quantity,
                                chairInStore.isElectronic(),
                                chairInStore.isWarranty(),
                                chairInStore.hasCushion()
                        );
                    } else if (storeItem instanceof Table) {
                        Table tableInStore = (Table) storeItem;
                        purchased = new Table(
                                tableInStore.getName(),
                                tableInStore.getCode(),
                                tableInStore.getPrice(),
                                quantity,
                                tableInStore.isElectronic(),
                                tableInStore.isWarranty(),
                                tableInStore.isExtendable()
                        );
                    } else {
                        purchased = new Item(
                                storeItem.getName(),
                                storeItem.getCode(),
                                storeItem.getPrice(),
                                quantity,
                                storeItem.isElectronic(),
                                storeItem.isWarranty()
                        );
                    }
                    purchasedItems.add(purchased);
                    return true;
                }
            }
        }
        return false;
    }

    public String getItemsAsString() {
        if (purchasedItems.isEmpty()) {
            return "No items purchased yet.";
        }
        String output = "";
        for (Item item : purchasedItems) {
            output += (item.toString()) + ("\n");
        }
        return output;
    }
}