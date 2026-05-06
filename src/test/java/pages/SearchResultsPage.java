package pages;

import base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchResultsPage extends BaseClass {

    public SearchResultsPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    // Locators inside the FIRST product card
    @FindBy(xpath = "(//div[@data-component-type='s-search-result'])[1]//span[contains(text(), 'Sponsored') or contains(@class, 'sponsored')]")
    private WebElement sponsoredTag;

    @FindBy(xpath = "(//div[@data-component-type='s-search-result'])[1]//i[contains(@class, 'a-icon-star')]")
    private WebElement starRating;

    @FindBy(xpath = "(//div[@data-component-type='s-search-result'])[1]//button[contains(text(), 'Add to cart') or contains(text(), 'Add to Cart')]")
    private WebElement addToCartBtn;

    // Locator for Negative Tests
    @FindBy(xpath = "//*[contains(text(), 'No results for your search query')]")
    private WebElement noResultsMessage;

    // --- BEHAVIOR METHODS ---
    
    public void hoverOverSponsored() {
        // We use a safe check because the first product isn't ALWAYS sponsored
        if(isElementDisplayed(sponsoredTag)) {
            hoverOverElement(sponsoredTag, "Sponsored Tag");
        }
    }

    public void hoverOverStarRating() {
        hoverOverElement(starRating, "Star Rating");
    }

    public void clickAddToCart() {
        clickElement(addToCartBtn, "Add to Cart Button inside Product Card");
    }

    public boolean isNoResultsMessageDisplayed() {
        return isElementDisplayed(noResultsMessage);
    }
}