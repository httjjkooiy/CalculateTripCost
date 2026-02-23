package stepdefinitions;

import factory.BaseClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pageObjects.CruisePage;

import java.util.List;

public class CruiseSteps {
    WebDriver driver;
    CruisePage cp;

    public CruiseSteps() {
        this.driver = BaseClass.getDriver();
        cp = new CruisePage(driver);
    }

    @Given("the user is on the cruise page")
    public void cruisePage() {
        driver.get("https://www.tripadvisor.in/Cruises");
        BaseClass.getLogger().info("Navigated to Cruise Page");
    }

    @When("the user clicks on the cruise link")
    public void crusiePageLink() {
        // Step intended for navigation verification if needed
        BaseClass.getLogger().info("User is on Cruise Page");
    }

    @And("the user selects one cruise line")
    public void cruiseLineLink() {
        cp.clickCruiseLine();
        cp.CruiseLine();
    }

    @And("the user selects the cruise ship")
    public void cruiseshipLink() {
        cp.clickCruiseShip();
        cp.cruiseShip();
    }

    @And("the user clicks on search button")
    public void searchButton() {
        cp.SearchClick();
    }

    @Then("the user will redirect to ship page")
    public void shipPage() {
        cp.switchToNewWindow();
        BaseClass.getLogger().info("Switched to Ship Details Window");
    }

    @And("display no of passengers")
    public void displayPassenger() {
        String s = cp.displayPassenger();
        System.out.println("The number of passengers in the selected ship is: " + s);
    }

    @And("display the crew in the ship")
    public void displayCrew() {
        String s = cp.displayCrew();
        System.out.println("The crew members in ship: " + s);
    }

    @And("display launched year")
    public void launchYear() {
        String o = cp.displayYear();
        System.out.println("The cruise launch year: " + o);
    }

    @And("the selection of languages")
    public void selectLanguages() {
        // Clicks 'More' to open the language popup
        cp.clickMoreLang();
    }

    @And("the display of languages")
    public void display() {
        List<String> languages = cp.displayLang();
        System.out.println("Total Languages Found: " + languages.size());

        if (languages.isEmpty()) {
            System.out.println("Warning: No languages were captured from the list.");
        }
    }
}