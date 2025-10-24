package tests;

import base.BaseClass;
import org.testng.annotations.*;
import pages.*;

public class AmazonTest extends BaseClass {
    HomePage home;
    FilterPage filter;
    ProductPage product;
    CartPage cart;

    @Test
    public void amazonShoppingTest() throws InterruptedException {
        launchBrowser();

        home = new HomePage(driver);
        filter = new FilterPage(driver);
        product = new ProductPage(driver);
        cart = new CartPage(driver);

        home.searchLaptop("laptop");
        filter.applyFilters();
        product.addProductToCart();
        cart.goToCart();
        cart.increaseQuantity();
        //cart.decreaseToOne();
        //cart.deleteProduct();

        closeBrowser();
    }
}

