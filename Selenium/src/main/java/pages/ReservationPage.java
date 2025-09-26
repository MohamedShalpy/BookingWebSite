package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class ReservationPage extends TestBase {
    private WebDriver driver;
    private By hotelNameBox = By.cssSelector("div.hp__hotel-name"); // adjust if needed
    private By confirmationHeader = By.cssSelector("h1");
    public ReservationPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getHotelNameFromBox() {
        try {
            return driver.findElement(hotelNameBox).getText().trim();
        } catch (Exception e) {
            try {
                return driver.findElement(By.cssSelector("div[data-testid='title']")).getText().trim();
            } catch (Exception ex) {
                return "";
            }
        }
    }
}