package storepage;

import base.BaseTests;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class StorePageSearchTests extends BaseTests {

    @Test
    public void testValidSearch(){
        var store = home.storePageLink();
        String query = "jeans";
        store.queryAndSearch(query);
        assertEquals(store.matchedSearchResults(query),"Matching", "No matching products or another issue occurred");
    }
    @Test
    public void testInvalid(){
        var store = home.storePageLink();
        String query = "lssafasdf";
        store.queryAndSearch(query);
        assertEquals(store.matchedSearchResults(query),"No Match","Elements found when not supposed to");
    }
    @Test
    public void testExactSearch(){
        var store = home.storePageLink();
        String query = "Dark Brown";
        store.queryAndSearch(query);
        assertEquals(store.matchedSearchResults(query),"1 product found matching "+query,"Exact Product not found");

    }

}
