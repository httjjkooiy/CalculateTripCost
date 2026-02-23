package stepdefinitions;

import factory.BaseClass;
import io.cucumber.java.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.IOException;

public class Hooks {
    @Before
    public void setup() throws IOException {
        BaseClass.initilizeBrowser();
        BaseClass.getDriver().get(BaseClass.getProperties().getProperty("appURL"));
        BaseClass.getDriver().manage().window().maximize();
    }

    @After
    public void tearDown() {
        BaseClass.quitDriver();
    }

    @After
    public void addScreenshot(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) BaseClass.getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", scenario.getName());
        }
    }
}