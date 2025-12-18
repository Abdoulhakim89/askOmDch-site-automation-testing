package storepage;

import base.BaseTests;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class StoreAddProductToCartTest extends BaseTests {
    @Test
    public void testAddingProductToCartPage(){
        var store = home.storePageLink();
        var itemsBeforeAdd = store.getItemsInCart();
        /*var added_toCart= */store.addProductWithName("Basic Blue");
        var itemsAfterAdd = store.getItemsInCart();
        assertTrue(itemsAfterAdd == itemsBeforeAdd+1, "The items is not in the cart");

    }
}
