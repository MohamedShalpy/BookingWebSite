package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;


public class SearchResultsPage extends TestBase {
    private WebDriver driver;
    // hotel title link cards
    private By hotelCards = By.cssSelector("div[data-testid='property-card']");
    private By SeeavailabilityBtn = By.xpath("//span[contains(text(),'See availability')]");
    private By hotelnamelink = By.xpath("//div[@data-testid='title' and text()='Tolip Hotel Alexandria']");


    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickOnHotelByName(String HotelName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By specificHotel = By.xpath("//div[@data-testid='title' and text()='" + HotelName + "']");
        WebElement hotel = wait.until(ExpectedConditions.elementToBeClickable(specificHotel));
        hotel.click();
    }

    // Click on "See availability" for a specific hotel card
    public void clickSeeAvailabilityForHotel(String HotelName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Find all hotel cards
        List<WebElement> hotels = driver.findElements(hotelCards);
        for (WebElement hotel : hotels) {
            // Get the hotel title inside this card
            WebElement title = hotel.findElement(By.xpath(".//div[@data-testid='title']"));
            if (title.getText().equals(HotelName)) {
                // Click the See Availability button inside this card
                WebElement seeBtn = hotel.findElement(SeeavailabilityBtn);
                wait.until(ExpectedConditions.elementToBeClickable(seeBtn)).click();
                break;
            }
        }
    }

    // Get hotel name text
    public String getHotelNameText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement hotel = wait.until(ExpectedConditions.visibilityOfElementLocated(hotelnamelink));
        return hotel.getText();
    }

}