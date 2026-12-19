package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage extends BasePage{

    private By cartItems = By.cssSelector("[data-test='inventory-item']");
    private By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public int getCartItemsCount(){
       return driver.findElements(cartItems).size();
    }


    public boolean isProductExist(String productName){
        List<WebElement> productsList = driver.findElements(cartItems);
        for (WebElement item : productsList){
            if (item.getText().contains(productName)){
                return true;
            }
        }
        return false;

    }

    public String getProductPrice(String productName){
        By productPrice = By.xpath("//div[@data-test='inventory-item'][.//div[text()='"+productName+"']]//div[@class='inventory_item_price']");
        return getText(productPrice);
    }

    public void clickCheckoutButton(){
        click(checkoutButton);
    }





}
