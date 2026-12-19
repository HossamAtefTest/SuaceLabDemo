package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

public class ProductTest extends TestBase{

    @BeforeMethod
    public void login(){
        LoginPage loginPage = new LoginPage(getWebdriver());
        loginPage.login(TestData.STANDARD_USER, TestData.PASSWORD);
    }

    @Test
    public void addTwoProductsToCart() throws InterruptedException {
        ProductsPage productsPage = new ProductsPage(getWebdriver());
        Assert.assertEquals(productsPage.getCartCount(),0,"Cart should be empty at the start.");
        Thread.sleep(5000);
        productsPage.addProductToCart(TestData.BACKPACK);
        productsPage.addProductToCart(TestData.Bike);
        Assert.assertEquals(productsPage.getCartCount(),2,"Cart count should be 2.");
        Thread.sleep(5000);
    }



    @Test
    public void cartShowsAddedProducts() {
        ProductsPage productsPage = new ProductsPage(getWebdriver());
        Assert.assertEquals(productsPage.getCartCount(),0,"Cart should be empty at the start.");
        productsPage.addProductToCart(TestData.BACKPACK);
        productsPage.addProductToCart(TestData.Bike);
        productsPage.addProductToCart(TestData.JACKET);
        productsPage.clickCartButton();
        CartPage cartPage = new CartPage(getWebdriver());
        Assert.assertEquals(cartPage.getCartItemsCount(),3,"Cart should contains 3 items");
        Assert.assertTrue(cartPage.isProductExist(TestData.BACKPACK));
        Assert.assertTrue(cartPage.isProductExist(TestData.Bike));
        Assert.assertTrue(cartPage.isProductExist(TestData.JACKET));

    }


    @Test
    public void cartShowsSameItemPrice()  {
        ProductsPage productsPage = new ProductsPage(getWebdriver());
        Assert.assertEquals(productsPage.getCartCount(),0,"Cart should be empty at the start.");
        productsPage.addProductToCart(TestData.BACKPACK);
        productsPage.addProductToCart(TestData.Bike);
        productsPage.clickCartButton();
        CartPage cartPage = new CartPage(getWebdriver());
        Assert.assertEquals(cartPage.getCartItemsCount(),2,"Cart should contains 2 items");
        Assert.assertEquals(cartPage.getProductPrice(TestData.BACKPACK),"$29.99");
        Assert.assertEquals(cartPage.getProductPrice(TestData.Bike),"$9.99");

    }









}
