package stepdefinitions;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObjects.HomePage;
import factory.BaseClass;
import utilities.ExcelUtils;
import java.io.IOException;
import java.time.Duration;

public class HomePageSteps {
    WebDriver driver;
    HomePage hp;
    WebDriverWait wait;

    // Use forward slashes for cross-platform compatibility
    String excelPath = System.getProperty("user.dir") + "\\resources\\TripDataResult.xlsx";
    String inputExcelpath = System.getProperty("user.dir") + "\\resources\\TripData.xlsx";

    public HomePageSteps() throws IOException {
        this.driver = BaseClass.getDriver();
        hp = new HomePage(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Given("the user is on the tripadvisor Home page")
    public void UseronHomePage() {
        hp.clickHotelsIcon();
    }

    @When("the user clicks on the Hotels button")
    public void SearchHotelsPage() {
        WebElement searchbar = driver.findElement(By.xpath("//div[normalize-space()='Stay somewhere great']"));
        Assert.assertTrue("Hotels Section was not displayed!", searchbar.isDisplayed());
    }

    @And("the user clicks on the search button")
    public void UserOnSearchBar() {
        hp.clickSearchBar();
    }

    @And("the user searches Nairobi")
    public void SearchNairobi() throws IOException {
        String city = ExcelUtils.getCellValue(inputExcelpath, "TripData", 1, 0);
        hp.searchNairobi(city);
    }

    @And("the user clicks on Nairobi Hotels icon")
    public void clickHotelsNairobi() throws InterruptedException {
        hp.clickNairobiHotels();
    }

    @And("the user selects the check-in and check-out dates")
    public void selectDate() {
        hp.selectDates();
    }

    @And("the user click on booking button")
    public void clickBooking() {
        hp.clickBookingBtn();
    }

    @And("the user selects the number of rooms")
    public void selectingRooms() throws IOException {
        String rooms = ExcelUtils.getCellValue(inputExcelpath, "TripData", 1, 1);
        hp.selectRooms(Integer.parseInt(rooms));
    }

    @And("the user selects people")
    public void selectPeopleCount() throws IOException {
        String guests = ExcelUtils.getCellValue(inputExcelpath, "TripData", 1, 2);
        hp.selectPeople(Integer.parseInt(guests));
    }

    @And("the user clicks Update")
    public void clickUpdateBtn(){
        hp.clickUpdate();
    }

    @Then("the user clicks on rating")
    public void clickRatings(){
        hp.clickRating();
    }

    @And("the user selects the top rated hotel name")
    public void selectAndReturnFirstHotelName(){
        String n = hp.selectAndReturnHotelName();
        BaseClass.getLogger().info("The highest rated hotel is: " + n);
        try {
            ExcelUtils.setCellData(excelPath, "Hotels", 1, 0, n);
        } catch (IOException e) {
            throw new RuntimeException("Failed to write Hotel Name to Excel");
        }
    }

    @And("the user displays the top rated hotel amount for 3 people")
    public void DisplayTotalAmount(){
        String amt = hp.displayTotalAmt();
        BaseClass.getLogger().info("Total Amount: " + amt);
        try {
            ExcelUtils.setCellData(excelPath, "Hotels", 1, 1, amt);
        } catch (IOException e) {
            throw new RuntimeException("Failed to write Amount to Excel");
        }
    }
}