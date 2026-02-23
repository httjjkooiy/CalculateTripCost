package pageObjects;

import factory.BaseClass;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import java.util.Arrays;


public class CruisePage extends BaseClass {
    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public CruisePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // Increased wait for stability
        this.js = (JavascriptExecutor) driver;
    }

    // --- Locators ---

    @FindBy(xpath = "//button[@class='EVXMG _G f k Q2 u _u w Gn Z B2 BF Cq Ra _S wSSLS mrjkJ']")
    WebElement cruiseLineDropdown;

    @FindBy(xpath = "//span[contains(text(),'Royal Caribbean International')]")
    WebElement selectLine;

    @FindBy(xpath = "//button[@aria-label='Cruise ship: Adventure of the Seas']")
    WebElement cruiseShipDropdown;

    @FindBy(xpath = "//span[contains(text(),'Allure of the Seas')]")
    WebElement selectShip;

    @FindBy(xpath = "//button[contains(text(),'Search')]")
    WebElement searchBtn;

    // --- STABLE LOCATORS FOR SHIP DETAILS ---
    // These use the label text (e.g., "Passengers") to find the value next to it.
    @FindBy(xpath = "//div[contains(text(),'Passengers')]")
    WebElement passengersView;

    @FindBy(xpath = "//div[contains(text(),'Crew')]")
    WebElement crewDetail;

    @FindBy(xpath = "//div[@class ='szsLm']/div[4]")
    WebElement yearLaunch;

    // Locator for the 'More' languages button
    @FindBy(xpath = "//span[contains(text(), 'More')]")
    WebElement clickMore;

    // Locator for the list of languages inside the popup
    @FindBy(css = "li.ui_radio label")
    List<WebElement> languageLabels;

    // --- Actions ---

    public void clickCruiseLine() {
        wait.until(ExpectedConditions.elementToBeClickable(cruiseLineDropdown)).click();
    }

    public void CruiseLine() {
        wait.until(ExpectedConditions.elementToBeClickable(selectLine)).click();
    }

    public void clickCruiseShip() {
        wait.until(ExpectedConditions.elementToBeClickable(cruiseShipDropdown)).click();
    }

    public void cruiseShip() {
        wait.until(ExpectedConditions.elementToBeClickable(selectShip)).click();
    }

    public void SearchClick() {
        wait.until(ExpectedConditions.elementToBeClickable(searchBtn)).click();
    }

    // Fix: Switch to the latest window handle
    public void switchToNewWindow() {
        wait.until(d -> d.getWindowHandles().size() > 1); // Wait for the new tab to open

        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            driver.switchTo().window(handle);
        }
        System.out.println("Switched to window: " + driver.getTitle());
    }

    // Helper method to scroll elements into view
    public void scrollToElement(WebElement element) {
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    public String displayPassenger() {
        try {
            wait.until(ExpectedConditions.visibilityOf(passengersView));
            scrollToElement(passengersView);
           String s= passengersView.getText();
            List<String> l = Arrays.asList(s.split("|"));
            return l.get(0).toString();

        } catch (Exception e) {
            return "Passengers info not found";
        }
    }

    public String displayCrew() {
        try {
            scrollToElement(crewDetail);
            String s= crewDetail.getText();
            List<String> l = Arrays.asList(s.split("|"));
            return l.get(1).toString();

        } catch (Exception e) {
            return "Crew info not found";
        }
    }

    public String displayYear() {
        try {
            scrollToElement(yearLaunch);
            String s = yearLaunch.getText();
            System.out.println("The Year is  - > " + s);
            List<String> l = Arrays.asList(s.split("\\s+"));
            return l.get(1).toString();
        } catch (Exception e) {
            return "Year info not found";
        }
    }

    public void clickMoreLang() {
        try {
            scrollToElement(clickMore);
            wait.until(ExpectedConditions.elementToBeClickable(clickMore)).click();
        } catch (Exception e) {
            // Fallback: If standard click is intercepted, use JS click
            js.executeScript("arguments[0].click();", clickMore);
        }
    }

    public List<String> displayLang() {
        List<String> allLanguages = new ArrayList<>();

        // Wait specifically for the language list to populate
        wait.until(ExpectedConditions.visibilityOfAllElements(languageLabels));

        for (WebElement label : languageLabels) {
            // Remove special characters (non-breaking spaces) and whitespace
            String text = label.getText().replace("u00A0", " ").trim();

            if (!text.isEmpty()) {
                allLanguages.add(text);
                System.out.println("Language found: " + text);
            }
        }
        return allLanguages;
    }
}