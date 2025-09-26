package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends TestBase {
    public static final String BASE_URL = "https://www.booking.com";
    private WebDriver driver;
    private WebDriverWait wait;
    // Locators
    private By searchInput = By.cssSelector("input[name='ss']");
    private By searchButton = By.cssSelector("button[type='submit']");
    private By checkInButton = By.cssSelector("span[data-testid='date-display-field-start']");
    private By checkOutButton = By.cssSelector("span[data-testid='date-display-field-end']");


    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

    public void OpenHomePage(String url) {
        driver.get(url);
    }

    public void setSearchInput(String Location) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        input.clear();
        input.sendKeys(Location);
    }

    public void SelectDates(String checkInDate, String checkOutDate) {
        WebElement checkIn = wait.until(ExpectedConditions.elementToBeClickable(checkInButton));
        checkIn.click();

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Select check-in date
        String checkInXpath = String.format("//td[@data-date='%s']", checkInDate); // e.g., 2025-10-01
        WebElement checkInDateElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(checkInXpath)));
        js.executeScript("arguments[0].scrollIntoView(true);", checkInDateElement);
        checkInDateElement.click();

        // Select check-out date
        String checkOutXpath = String.format("//td[@data-date='%s']", checkOutDate); // e.g., 2025-10-05
        WebElement checkOutDateElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(checkOutXpath)));
        js.executeScript("arguments[0].scrollIntoView(true);", checkOutDateElement);
        checkOutDateElement.click();
    }


    public void clickSearchButton() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(searchButton));
        button.click();
    }


}
