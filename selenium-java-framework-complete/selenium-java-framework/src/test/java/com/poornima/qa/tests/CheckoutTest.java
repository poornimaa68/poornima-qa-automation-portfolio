package com.poornima.qa.tests;
import com.poornima.qa.TestComponents.BaseTest;
import com.poornima.qa.TestComponents.Retry;
import com.poornima.qa.data.DataReader;
import com.poornima.qa.pageobjects.CartPage;
import com.poornima.qa.pageobjects.CheckoutPage;
import com.poornima.qa.pageobjects.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
public class CheckoutTest extends BaseTest {
    @Test(dataProvider = "checkoutData", groups = {"regression"}, retryAnalyzer = Retry.class)
    public void checkoutCompletes(HashMap<String, String> data) {
        InventoryPage inventory = loginPage.loginAs(data.get("username"), data.get("password"));
        inventory.addProductToCart(data.get("productId"));
        CartPage cart = inventory.goToCart();
        Assert.assertTrue(cart.getCartItemNames().contains(data.get("productName")));
        CheckoutPage checkout = cart.checkout();
        checkout.fillYourInfo(data.get("firstName"), data.get("lastName"), data.get("postalCode"));
        String confirmation = checkout.finishCheckout();
        Assert.assertTrue(confirmation.contains("Thank you"));
    }
    @DataProvider
    public Object[][] checkoutData() throws IOException {
        String path = System.getProperty("user.dir")
                + "/src/test/java/com/poornima/qa/data/TestData.json";
        List<HashMap<String, String>> data = new DataReader().getJsonDataToMap(path);
        // One test run per JSON row, so adding a row adds a run.
        Object[][] rows = new Object[data.size()][1];
        for (int i = 0; i < data.size(); i++) rows[i][0] = data.get(i);
        return rows;
    }
}
