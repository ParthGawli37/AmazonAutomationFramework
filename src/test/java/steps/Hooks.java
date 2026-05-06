package steps;

import base.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks extends BaseClass {
    @Before
    public void setup() {
        initializeDriver("chrome"); // Could be read from config
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            scenario.attach(getScreenshotBytes(), "image/png", "Failed_Screenshot");
        }
        quitDriver();
    }
}