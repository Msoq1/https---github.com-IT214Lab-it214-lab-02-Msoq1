import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
public class ItemTest {
    @Test
    void testItemPrice() {
        Item item = new Item("Laptop", 1200.00,1);
        assertEquals(1200.00, item.getPrice());
    }
    
}
