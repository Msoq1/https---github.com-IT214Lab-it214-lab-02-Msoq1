import java.util.ArrayList;
import java.util.List;

public class Store {
    private String name;
    private String country;
    private String address;
    private boolean isMainBranch;
    private List<Item> items; 
    private List<Store> branches;  
    
    public Store() {
        this.items = new ArrayList<>();
        this.branches = new ArrayList<>();
    }

    public Store(String name, String country, String address, boolean isMainBranch) {
        this.name = name;
        this.country = country;
        this.address = address;
        this.isMainBranch = isMainBranch;
        this.items = new ArrayList<>();
        this.branches = new ArrayList<>();
    }

    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public boolean isMainBranch() {
        return isMainBranch;
    }

    public void setMainBranch(boolean mainBranch) {
        isMainBranch = mainBranch;
    }

    public List<Item> getItems() {
        return items;
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public String getItemsAsString() {
        if (items.isEmpty()) {
            return "No items in this store.";
        }
        String output = "";
        for (Item item : items) {
            output += (item.toString()) + ("\n");
        }
        return output;
    }

    public void addNewBranch(Store branch) {
        branches.add(branch);
    }

    public int getNumberOfBranches() {
        return 1 + branches.size();
    }
}