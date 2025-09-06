import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class LoyaltyCardTest {
    @Test
    void testLoyaltyCardID() {
        LoyaltyCard loyaltyCard = new LoyaltyCard("LOYAL123");
        assertEquals("LOYAL123", loyaltyCard.getCardID());
    }
    
    @Test
    void testLoyaltyCardCustomer() {
        Customer customer = new Customer("Alice");
        LoyaltyCard loyaltyCard = new LoyaltyCard("LOYAL123");
        customer.addLoyaltyCard(loyaltyCard);
        assertEquals(customer.getLoyaltyCard().getCardID(), loyaltyCard.getCardID());
    }
    @Test
    void testLoyaltyCardCustomerAddPoints() {
        Customer customer = new Customer("Alice");
        LoyaltyCard loyaltyCard = new LoyaltyCard("LOYAL123");
        customer.addLoyaltyCard(loyaltyCard);
        int points = 10;
        customer.addPoints(loyaltyCard , points);
        assertEquals(10,customer.getLoyaltyCard().getPoints());
    }
    @Test
    void testLoyaltyCardCustomerRedeemPoints() {
        Customer customer = new Customer("Alice");
        LoyaltyCard loyaltyCard = new LoyaltyCard("LOYAL123");
        loyaltyCard.addPoints(150);
        int redeeming = 150;
        customer.addLoyaltyCard(loyaltyCard);
        int amount = customer.redeemPoints(loyaltyCard,  redeeming);
        int remaningPoints = 50;
        assertEquals(remaningPoints,customer.getLoyaltyCard().getPoints());
    }

}