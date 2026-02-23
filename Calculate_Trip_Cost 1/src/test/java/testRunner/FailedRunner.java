package testRunner;

import io.cucumber.junit.CucumberOptions;
//to run only failed scenarios
@CucumberOptions(
        features = "@target/rerun.txt", // Note the '@' symbol
        glue = {"stepDefinitions"},
        plugin = {"pretty", "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
        "rerun:target/rerun.txt"}
)
public class FailedRunner { }
