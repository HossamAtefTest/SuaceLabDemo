package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductsPage extends BasePage{


    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    private By pageTitle = By.cssSelector("[data-test='title']");
    private By cartLink = By.cssSelector("[class='shopping_cart_badge']");
    private By cartButton = By.cssSelector("[class='shopping_cart_link']");

    public boolean isProductPageAppeared(){
        waitUntilUrlContains("inventory.html");
        return getText(pageTitle).contains("Products");
    }

    public void addProductToCart(String productName){
        By addButton =
                By.xpath("//div[@class='inventory_item'][.//div[text()='"+productName+"']]//button");
        click(addButton);
    }



    public int getCartCount(){
       List<WebElement> count = driver.findElements(cartLink);
       if (count.isEmpty()){
           return 0;
       }
       return Integer.parseInt(count.getFirst().getText().trim());
    }


  public void clickCartButton(){
        click(cartButton);
  }
}
