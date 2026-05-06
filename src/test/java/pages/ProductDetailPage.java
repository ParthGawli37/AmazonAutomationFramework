package pages;

import base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductDetailPage extends BaseClass {
    
    public ProductDetailPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "productTitle")
    private WebElement productTitle;

    @FindBy(id = "add-to-cart-button")
    private WebElement addToCartBtn;

    @FindBy(id = "buy-now-button")
    private WebElement buyNowBtn;

    @FindBy(xpath = "//div[@id='attachDisplayAddBaseAlert']//h4[contains(text(), 'Added to Cart')]")
    private WebElement addedToCartMsg;

    public boolean isProductPageLoaded() {
        return isElementDisplayed(productTitle);
    }

    public void clickAddToCart() {
        clickElement(addToCartBtn, "Add to Cart Button");
    }

    public void clickBuyNow() {
        clickElement(buyNowBtn, "Buy Now Button");
    }
    
    public boolean isSuccessMessageDisplayed() {
        return isElementDisplayed(addedToCartMsg);
    }
}