package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;

public class LoginTest extends TestBase{


    @Severity(SeverityLevel.CRITICAL)
    @Description("Login with Valid Username And Valid Password")
    @Test(priority = 1)
    public void loginWithValidData(){
        LoginPage loginPage = new LoginPage(getWebdriver());
        loginPage.login(TestData.STANDARD_USER,TestData.PASSWORD);
        ProductsPage productsPage = new ProductsPage(getWebdriver());
        Assert.assertTrue(productsPage.isProductPageAppeared(),"Product page should be opened after login.");

    }

    @Severity(SeverityLevel.CRITICAL)
    @Description("Login with invalid password should shows error message")
    @Test(priority = 2)
    public void loginWithInvalidPassword(){
        LoginPage loginPage = new LoginPage(getWebdriver());
        loginPage.login(TestData.STANDARD_USER,"WrongPassword");
        Assert.assertTrue(loginPage.getErrorMessage().contains("do not match"),"Error message should appear.");

    }

    @Severity(SeverityLevel.CRITICAL)
    @Description("Login with locked out user")
    @Test(priority = 3)
    public void loginWithLockedOutUser(){
        LoginPage loginPage = new LoginPage(getWebdriver());
        loginPage.login(TestData.LOCKED_USER,"secret_sauce");
        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"),"Error message should appear.");

    }








}
