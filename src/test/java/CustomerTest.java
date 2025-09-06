import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class CustomerTest {
    @Test
    void testCustomerName() {
        Customer customer = new Customer("Alice");
        assertEquals("Alice", customer.getName());
    }

    @Test
    void testAddCustomer(){
        Store store = new Store("Tech Store", "Main Branch");
        Item laptop = new Item("Laptop", 1200.00,20);
        store.getItems().add(laptop);
        Customer customer = new Customer("Alice");

        customer.buy(laptop, store, 1);
        assertEquals(19, store.getItems().get(0).getQuantity());
    }
}