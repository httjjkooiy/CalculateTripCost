package testRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;
//the annotation that indirectly runs the class files using cucumber engine
@RunWith(Cucumber.class)//connects the Junit with cucumber
@CucumberOptions(
        features = {"src/test/java/features"},
        glue = {"stepdefinitions"},
        plugin = {
                "pretty",//pretty prints the gherkin steps in console in readable format
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",//to generate extent report
                "json:target/jsonReports/cucumber.json","rerun:target/rerun.txt"//to rerun the failed scenarios
        },
        monochrome = true//remove the unreadable characters from console
)
public class TestRunner {}
