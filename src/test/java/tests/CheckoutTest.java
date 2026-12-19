package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.Checkout;
import pages.LoginPage;
import pages.ProductsPage;

public class CheckoutTest extends TestBase{


    @BeforeMethod
    public void loginAndOpenCheckout(){
        LoginPage loginPage = new LoginPage(getWebdriver());
        loginPage.login(TestData.STANDARD_USER, TestData.PASSWORD);
        ProductsPage productsPage = new ProductsPage(getWebdriver());
        productsPage.addProductToCart(TestData.BACKPACK);
        productsPage.addProductToCart(TestData.Bike);
        productsPage.clickCartButton();
        CartPage cartPage = new CartPage(getWebdriver());
        cartPage.clickCheckoutButton();


    }


    @Test
    public void checkoutFillFormInformation() throws InterruptedException {
        Checkout checkout = new Checkout(getWebdriver());
        checkout.fillForm("","User","12345");
        checkout.clickContinueButton();
        Thread.sleep(6000);
        Assert.assertEquals(checkout.getErrorMessage(),"Error: First Name is required");
        checkout.fillForm("Test","","12345");
        checkout.clickContinueButton();
        Thread.sleep(6000);

        Assert.assertEquals(checkout.getErrorMessage(),"Error: Last Name is required");
        checkout.fillForm("Test","User","");
        checkout.clickContinueButton();
        Thread.sleep(6000);

        Assert.assertEquals(checkout.getErrorMessage(),"Error: Postal Code is required");
        checkout.fillForm("Test","User","12345");
        checkout.clickContinueButton();
        Thread.sleep(6000);
        Assert.assertTrue(checkout.getCartOverViewURL().contains("checkout-step-two"));


    }













}
