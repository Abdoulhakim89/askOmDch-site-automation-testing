package storepage;

import base.BaseTests;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class StorePagePriceFilterTest extends BaseTests {

    @Test
    public void testPriceFilter(){
        var store = home.storePageLink();
        store.priceRangeDrag(100,10);
        assertEquals(store.allMatchLimit(),"All match", "Some products in this price range aren't supposed to be here");
    }

}
