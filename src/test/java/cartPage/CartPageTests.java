package cartPage;

import base.BaseTests;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class CartPageTests extends BaseTests {
    @Test
    public void testIncrementQuantity(){
        var store = home.storePageLink();
        store.addProductWithName("Basic Blue");
        store.addProductWithName("Blue Denim");
        store.addProductWithName("Boho Bangle");
        store.addProductWithName("Black Over");
        var cart = store.goToCart();
        cart.incrementQuantity("Basic Blue",6);
        cart.incrementQuantity("Black Over",2);
        cart.clickUpdateButton();
        assertEquals(cart.updatedMessage(),"Cart updated.", "Updated cart message wrong or absent");
    }
    @Test
    public void checkOutProcess() throws InterruptedException{
        var store = home.storePageLink();
        store.addProductWithName("Basic Blue");
        store.addProductWithName("Blue Denim");

        var cart = store.goToCart();
        var checkoutBillingPage = cart.clickProceed();
        checkoutBillingPage.fillForm(
                "John",
                "Doe",
                "Rwanda",
                "KK 509",
                "Kigali",
                "Rwanda",
                "00000",
                "john.doe@gmail.com"
                );
        checkoutBillingPage.clickPlaceOrderButton();
        assertEquals(checkoutBillingPage.orderPlacedMessage(),"Thank you. Your order has been received.", "Order was not placed!");
    }
}
