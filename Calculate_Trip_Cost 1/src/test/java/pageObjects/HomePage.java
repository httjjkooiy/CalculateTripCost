package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage extends BasePage {
    Actions action;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        super(driver);
        action = new Actions(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @FindBy(xpath = "//a[normalize-space()='Hotels']")
    WebElement HotelIcon;

    @FindBy(xpath = "//span[normalize-space()='Search']")
    WebElement searchBar;

    @FindBy(xpath = "//input[@placeholder='Hotel name or destination']")
    WebElement searchNairobiInput;

    @FindBy(xpath = "//div[contains(text(),'Nairobi, Kenya')]")
    WebElement foundNairobi;

    @FindBy(xpath = "//a[@href='/Hotels-g294207-Nairobi-Hotels.html']")
    WebElement NairobiHotels;

    @FindBy(xpath = "//button[contains(@aria-label, '15 March 2026')]")
    WebElement checkInDt;

    @FindBy(xpath = "//button[contains(@aria-label, '20 March 2026')]")
    WebElement checkOutDt;

    @FindBy(xpath = "//button[contains(@aria-label, 'rooms') and contains(@aria-label, 'guests')]")
    WebElement bookingBtn;

    @FindBy(xpath = "//div[@data-automation='roomsNum']")
    WebElement displayEle;

    @FindBy(xpath = "//button[@data-automation='roomsMore']")
    WebElement increaseBtn;

    @FindBy(xpath = "//div[@data-automation='adultsNum']")
    WebElement displayPeople;

    @FindBy(xpath = "//button[@title='Set adult count to one more']")
    WebElement increasePeopleBtn;

    @FindBy(xpath = "//button[@data-automation='guestsUpdateBtn']")
    WebElement updateBtn;

    @FindBy(xpath = "//span[@data-automation='5stars&UpF']")
    WebElement rating;

    @FindBy(xpath = "(//div[@class='jsTLT K xARtZ'])[1]")
    WebElement hotelName;

    @FindBy(xpath="//div[@class='kHXLO e M']")
    WebElement hotelAmount;

    public void clickHotelsIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(HotelIcon)).click();
    }

    public void clickSearchBar() {
        wait.until(ExpectedConditions.elementToBeClickable(searchBar)).click();
    }

    public void searchNairobi(String city) {
        wait.until(ExpectedConditions.visibilityOf(searchNairobiInput)).sendKeys(city);
        wait.until(ExpectedConditions.elementToBeClickable(foundNairobi)).click();
    }

    public void clickNairobiHotels() throws InterruptedException {
        Thread.sleep(1000); // Wait for the search transition
        wait.until(ExpectedConditions.elementToBeClickable(NairobiHotels)).click();
    }

    public void selectDates() {
        wait.until(ExpectedConditions.elementToBeClickable(checkInDt)).click();
        wait.until(ExpectedConditions.elementToBeClickable(checkOutDt)).click();
    }

    public void clickBookingBtn(){
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        wait.until(ExpectedConditions.elementToBeClickable(bookingBtn)).click();
      //  wait.until(ExpectedConditions.elementToBeClickable(bookingBtn)).click();
    }

    public void selectRooms(int target) {
        wait.until(ExpectedConditions.visibilityOf(displayEle));
        while (Integer.parseInt(displayEle.getText().replaceAll("[^0-9]", "")) < target) {
            increaseBtn.click();
        }
    }

    public void selectPeople(int target) {
        wait.until(ExpectedConditions.visibilityOf(displayPeople));
        while (Integer.parseInt(displayPeople.getText().replaceAll("[^0-9]", "")) < target) {
            increasePeopleBtn.click();
        }
    }

    public void clickUpdate() {
        wait.until(ExpectedConditions.elementToBeClickable(updateBtn)).click();
    }

    public void clickRating() {
        wait.until(ExpectedConditions.elementToBeClickable(rating)).click();
    }

    public String selectAndReturnHotelName() {
        int attempts = 0;
        while (attempts < 3) {
            try {
                // Re-locate the element inside the loop to ensure it's fresh
               return  wait.until(ExpectedConditions.visibilityOf(hotelName)).getText();

            } catch (StaleElementReferenceException e) {
                attempts++;
                // Small pause to let the DOM stabilize
                try { Thread.sleep(500); } catch (InterruptedException ignored) {}
            }
        }
        return "Hotel name not found after retries";
    }

    public String displayTotalAmt(){
        int attempts = 0;
        while(attempts < 3) {
            try {
                return wait.until(ExpectedConditions.visibilityOf(hotelAmount)).getText();
            } catch (StaleElementReferenceException e) {
                attempts++;
            }
        }
        return "N/A";
    }
}