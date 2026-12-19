package tests;


import io.qameta.allure.testng.AllureTestNg;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import Listeners.TestNGListeners;

@Listeners({AllureTestNg.class,TestNGListeners.class})
public class TestBase {



    static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    @BeforeMethod
    public void setup(){
        WebDriver driver1 = new FirefoxDriver();
        driver.set(driver1);
        driver1.get(TestData.BASE_URL);
    }


    @AfterMethod
    public void tearDown(){
        getWebdriver().quit();
        driver.remove();

    }

    public static WebDriver getWebdriver(){
        return driver.get();
    }























}
