package base;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utils.ConfigReader;
import java.time.Duration;

public class BaseClass {
    private static final Duration EXPLICIT_WAIT =
            Duration.ofSeconds(Integer.parseInt(ConfigReader.getProperty("explicitWait")));

    public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public void initializeDriver(String browser) {
        boolean headless = Boolean.parseBoolean(ConfigReader.getProperty("headless"));

        switch (browser.toLowerCase()) {
            case "chrome": driver.set(new ChromeDriver(chromeOptions(headless))); break;
            case "firefox": driver.set(new FirefoxDriver(firefoxOptions(headless))); break;
            case "edge": driver.set(new EdgeDriver(edgeOptions(headless))); break;
            default: throw new IllegalArgumentException("Invalid browser: " + browser);
        }
        if (!headless) {
            getDriver().manage().window().maximize();
        }
        getDriver().manage().timeouts().implicitlyWait(
                Duration.ofSeconds(Integer.parseInt(ConfigReader.getProperty("implicitWait"))));
    }

    private static ChromeOptions chromeOptions(boolean headless) {
        ChromeOptions options = new ChromeOptions();
        if (headless) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        }
        return options;
    }

    private static EdgeOptions edgeOptions(boolean headless) {
        EdgeOptions options = new EdgeOptions();
        if (headless) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        }
        return options;
    }

    private static FirefoxOptions firefoxOptions(boolean headless) {
        FirefoxOptions options = new FirefoxOptions();
        if (headless) {
            options.addArguments("-headless");
        }
        return options;
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public void quitDriver() {
        if (getDriver() != null) {
            getDriver().quit();
            driver.remove();
        }
    }

    // Generic Reusable Methods
    protected void clickElement(WebElement element, String elementName) {
        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), EXPLICIT_WAIT);
            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        } catch (Exception e) {
            Assert.fail("Failed to click on " + elementName + ": " + e.getMessage());
        }
    }

    protected void enterText(WebElement element, String text, String elementName) {
        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), EXPLICIT_WAIT);
            wait.until(ExpectedConditions.visibilityOf(element));
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            Assert.fail("Failed to enter text in " + elementName + ": " + e.getMessage());
        }
    }

    protected boolean waitUntil(ExpectedCondition<Boolean> condition) {
        try {
            return new WebDriverWait(getDriver(), EXPLICIT_WAIT).until(condition);
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected boolean isElementDisplayed(WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), EXPLICIT_WAIT);
            return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected void verifyTextMatches(WebElement element, String expectedText) {
        WebDriverWait wait = new WebDriverWait(getDriver(), EXPLICIT_WAIT);
        wait.until(ExpectedConditions.visibilityOf(element));
        Assert.assertEquals(element.getText().trim(), expectedText, "Text mismatch found!");
    }
    
    public byte[] getScreenshotBytes() {
        return ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.BYTES);
    }

    // --- NEW HOVER METHOD ---
    protected void hoverOverElement(WebElement element, String elementName) {
        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), EXPLICIT_WAIT);
            wait.until(ExpectedConditions.visibilityOf(element));
            
            Actions actions = new Actions(getDriver());
            actions.moveToElement(element).perform();
            
            // Brief pause to allow Amazon's UI animations to trigger
            Thread.sleep(500);
        } catch (Exception e) {
            Assert.fail("Failed to hover over " + elementName + ": " + e.getMessage());
        }
    }
}