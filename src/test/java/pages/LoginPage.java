package pages;

import base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseClass {
    
    public LoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    // Updated: Uses a highly flexible XPath that catches "Sign in", "Sign-In", or "Sign in or create account"
    @FindBy(xpath = "//h1[contains(text(), 'Sign in') or contains(text(), 'Sign-In')]")
    private WebElement signInHeader;

    // Rock-solid locators based on standard Amazon IDs
    @FindBy(id = "ap_email")
    private WebElement emailField;
    
    @FindBy(id = "continue")
    private WebElement continueBtn;

    public boolean isSignInPageDisplayed() {
        // Verifying the header, the email field, AND the continue button are all present
        return isElementDisplayed(signInHeader) && 
               isElementDisplayed(emailField) && 
               isElementDisplayed(continueBtn);
    }
}