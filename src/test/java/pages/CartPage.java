package pages;

import base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage extends BaseClass {

    public CartPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h1[contains(text(), 'Shopping Cart')]")
    private WebElement shoppingCartHeader;

    @FindBy(name = "proceedToRetailCheckout")
    private WebElement proceedToBuyBtn;

    @FindBy(xpath = "//span[@class='a-truncate-cut']")
    private WebElement cartItemTitle;

    public boolean isCartPageLoaded() {
        return isElementDisplayed(shoppingCartHeader);
    }

    public void clickProceedToBuy() {
        clickElement(proceedToBuyBtn, "Proceed to Buy Button");
    }

    public String getCartItemTitle() {
        return cartItemTitle.getText();
    }
}