package pages;

import base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BaseClass {
    
    public HomePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "twotabsearchtextbox")
    private WebElement searchBox;

    @FindBy(id = "nav-search-submit-button")
    private WebElement searchButton;

    @FindBy(id = "nav-logo-sprites")
    private WebElement amazonLogo;

    @FindBy(id = "nav-cart-count")
    private WebElement cartCount;

    public void verifyHomePageLoads() {
        isElementDisplayed(amazonLogo);
    }

    public void searchForProduct(String productName) {
        enterText(searchBox, productName, "Search Box");
        clickElement(searchButton, "Search Button");
    }
    
    public String getCartCount() {
        return cartCount.getText();
    }
}