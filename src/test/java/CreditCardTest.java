import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class CreditCardTest {
    @Test
    void testCreditCardNumber() {
        CreditCard creditCard = new CreditCard("1234-5678-9012");
        assertEquals("1234-5678-9012", creditCard.getCardNumber());
    }
}