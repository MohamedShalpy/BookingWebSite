package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HotelDetailsPage extends TestBase {
    // Locators
    By roomDropdown = By.cssSelector("select[data-testid='select-room-trigger']");
    By reserveButton = By.xpath("//span[contains(text(),\"I'll reserve\")]");
    By checkInDisplay = By.cssSelector("span[data-testid='date-display-field-start']");
    By checkOutDisplay = By.cssSelector("span[data-testid='date-display-field-end']");

    private WebDriver driver;
    private WebDriverWait wait;


    public HotelDetailsPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Select number of rooms from the dropdown
     *
     * @param numberOfRooms number of rooms to select
     */
    public void selectNumberOfRooms(int numberOfRooms) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement dropdownElement = wait.until(ExpectedConditions.visibilityOfElementLocated(roomDropdown));
        Select select = new Select(dropdownElement);
        select.selectByValue(String.valueOf(numberOfRooms)); // select by value attribute
    }

    /**
     * Click on "I'll reserve" button
     */
    public void clickReserveButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement reserveBtn = wait.until(ExpectedConditions.elementToBeClickable(reserveButton));
        reserveBtn.click();
    }

    /**
     * Convenience method to select rooms and reserve in one step
     *
     * @param numberOfRooms number of rooms to select
     */
    public void reserveRoom(int numberOfRooms) {
        selectNumberOfRooms(numberOfRooms);
        clickReserveButton();
    }

    public String getCheckInDateText() {
        WebElement checkIn = wait.until(ExpectedConditions.visibilityOfElementLocated(checkInDisplay));
        return checkIn.getText().trim();
    }

    public String getCheckOutDateText() {
        WebElement checkOut = wait.until(ExpectedConditions.visibilityOfElementLocated(checkOutDisplay));
        return checkOut.getText().trim();
    }

}
