package steps;

import base.BaseClass;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import utils.ConfigReader;
import utils.ExtentManager;

import java.util.Base64;

public class Hooks extends BaseClass {

    private static final Logger logger = LogManager.getLogger(Hooks.class);

    @Before
    public void setup(Scenario scenario) {
        logger.info("Starting: {}", scenario.getName());
        initializeDriver(ConfigReader.getProperty("browser"));
    }

    @After
    public void tearDown(Scenario scenario) {
        logger.info("{}: {}", scenario.getStatus(), scenario.getName());
        if (getDriver() == null) {
            return;
        }
        byte[] screenshot = getScreenshotBytes();
        scenario.attach(screenshot, "image/png", "Last page");

        ExtentTest test = ExtentManager.getInstance().createTest(scenario.getName());
        var picture = MediaEntityBuilder
                .createScreenCaptureFromBase64String(Base64.getEncoder().encodeToString(screenshot)).build();
        if (scenario.isFailed()) {
            test.fail("Scenario failed. The Cucumber report has the details.", picture);
        } else {
            test.pass("Scenario passed", picture);
        }
        quitDriver();
    }

    @AfterAll
    public static void writeReport() {
        ExtentManager.getInstance().flush();
    }
}
