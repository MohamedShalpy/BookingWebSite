package TestCases;


import Utilities.ExcelUtils;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.*;

import static pages.HomePage.BASE_URL;


public class BookingTC {
    private WebDriver driver;
    private HomePage homePage;
    private SearchResultsPage resultsPage;
    private HotelDetailsPage detailsPage;
    private ReservationPage reservationPage;


    @BeforeClass
    public void setUp() {
        driver = TestBase.initDriver();
        homePage = new HomePage(driver);
        resultsPage = new SearchResultsPage(driver);
        detailsPage = new HotelDetailsPage(driver);
        reservationPage = new ReservationPage(driver);
    }


    @AfterClass
    public void tearDown() {
        TestBase.quitDriver();
    }


    @DataProvider(name = "bookingData")
    public Object[][] bookingData() {
// Ensure the path matches your project layout (resource path)
        String path = "src/test/resources/testdata.xlsx";
        return ExcelUtils.readExcel(path, "Sheet1");
    }

    @Test(dataProvider = "bookingData")
    public void testHotelBooking(String Location, String checkInDate, String checkOutDate, String HotelName) {
        homePage.OpenHomePage(BASE_URL);
        homePage.setSearchInput(Location);
        homePage.SelectDates(checkInDate, checkOutDate);
        homePage.clickSearchButton();
        resultsPage.clickSeeAvailabilityForHotel(HotelName);
        detailsPage.reserveRoom(1);
        detailsPage.clickReserveButton();
        String hotelNameInReservation = reservationPage.getHotelNameFromBox();
        assert hotelNameInReservation.contains(HotelName) : "Hotel name in reservation does not match expected.";
        Assert.assertEquals(detailsPage.getCheckInDateText(), checkInDate, "Check-in date mismatch");
        Assert.assertEquals(detailsPage.getCheckOutDateText(), checkOutDate, "Check-out date mismatch");
    }


}