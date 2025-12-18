package storepage;

import base.BaseTests;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class StorePageCategoriesTests extends BaseTests {
    @Test
    public void testMenCategories(){
        var store = home.storePageLink();
        store.selectOption("Men  (7)");
        store.selectOption("Women’s Jeans  (2)");
        String matchingCategory = store.selectedCategory("women");
        assertEquals(matchingCategory,"All products match categories","Category mismatch found");
    }
}
