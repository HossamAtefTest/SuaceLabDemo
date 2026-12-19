package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Checkout extends BasePage{


    public Checkout(WebDriver driver) {
        super(driver);
    }

    private By firstName = By.id("first-name");
    private By lastName = By.id("last-name");
    private By postalCode = By.id("postal-code");
    private By errorMessage = By.cssSelector("[data-test='error']");
    private By continueButton = By.id("continue");


    public void enterFirstName(String firstName){
        sendText(firstName,this.firstName);
    }
    public void enterLastName(String lastName){
        sendText(lastName,this.lastName);
    }
    public void enterPostalCode(String postalCode){
        sendText(postalCode,this.postalCode);
    }

    public void fillForm(String firstName, String lastName, String postalCode){
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
    }


    public String getErrorMessage(){
    return getText(errorMessage);
    }


    public void clickContinueButton(){
        click(continueButton);
    }



    public String getCartOverViewURL(){
        return driver.getCurrentUrl();
    }



}
