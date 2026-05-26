//package pages;
//
//import base.BaseTest;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//import java.util.ArrayList;
//import java.util.List;
//
//public class HotelListingPage extends BaseTest {
//
//    // ===== Page Elements =====
//
//    // Location button (New York)
//    @FindBy(xpath = "//button[contains(text(),'New York')]")
//    private WebElement newYorkLocation;
//
//    // First hotel after location selection
//    @FindBy(xpath = "//h3[contains(text(),'The Plaza Hotel')]/ancestor::div[contains(@class,'group')]//a")
//    private WebElement firstHotel;
//
//    // Nationality popup
//    @FindBy(xpath = "//select[@x-model='selectedNationality']")
//    private WebElement nationalityDropdown;
//
//    @FindBy(xpath = "//select[@x-model='selectedNationality']/option[@value='IN']")
//    private WebElement nationalityIndia;
//
//    // Price filter
//    @FindBy(xpath = "//select[@x-model='roomFilters.sortBy']")
//    private WebElement priceFilterDropdown;
//
//    @FindBy(xpath = "//option[@value='price_low']")
//    private WebElement lowToHighOption;
//
//    // Room details
//    @FindBy(xpath = "//h3[@x-text='roomData.room_name']")
//    private List<WebElement> roomNames;
//
//    @FindBy(xpath = "//div[contains(@x-text, 'price_per_night')]")
//    private List<WebElement> roomPrices;
//
//    private WebDriverWait wait;
//
//    // ===== Constructor =====
//    public HotelListingPage() {
//        PageFactory.initElements(driver, this);
//        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//    }
//
//    // ===== Page Actions =====
//
//    public void selectNewYorkLocation() {
//        wait.until(ExpectedConditions.elementToBeClickable(newYorkLocation));
//        newYorkLocation.click();
//        System.out.println("New York location selected");
//    }
//
//    public void clickHotelAndHandleNationalityPopup() {
//
//        wait.until(ExpectedConditions.elementToBeClickable(firstHotel));
//        firstHotel.click();
//        System.out.println("Clicked on The Plaza Hotel");
//
//        wait.until(ExpectedConditions.visibilityOf(nationalityDropdown));
//        nationalityDropdown.click();
//
//        wait.until(ExpectedConditions.elementToBeClickable(nationalityIndia));
//        nationalityIndia.click();
//        System.out.println("Selected nationality: IN");
//    }
//
//    // Apply price filter Low → High and fetch room data
//    public List<String[]> applyLowToHighFilterAndGetRooms() {
//
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript("arguments[0].scrollIntoView(true);", priceFilterDropdown);
//
//        wait.until(ExpectedConditions.elementToBeClickable(priceFilterDropdown));
//        priceFilterDropdown.click();
//
//        wait.until(ExpectedConditions.elementToBeClickable(lowToHighOption));
//        lowToHighOption.click();
//
//        System.out.println("Applied Price filter: Low to High");
//
//        wait.until(ExpectedConditions.visibilityOfAllElements(roomNames));
//        wait.until(ExpectedConditions.visibilityOfAllElements(roomPrices));
//
//        List<String[]> roomData = new ArrayList<>();
//
//        for (int i = 0; i < roomNames.size(); i++) {
//            roomData.add(new String[]{
//                    roomNames.get(i).getText(),
//                    roomPrices.get(i).getText()
//            });
//        }
//
//        return roomData;
//    }
//}
package pages;

import base.BaseTest;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class HotelListingPage extends BaseTest {

    // ========= Page Elements =========

    // Location button (New York)
    @FindBy(xpath = "//button[contains(text(),'New York')]")
    private WebElement newYorkLocation;

    // First hotel
    @FindBy(xpath = "//h3[contains(text(),'The Plaza Hotel')]/ancestor::div[contains(@class,'group')]//a")
    private WebElement firstHotel;

    // Nationality popup
    @FindBy(xpath = "//select[@x-model='selectedNationality']")
    private WebElement nationalityDropdown;

    @FindBy(xpath = "//select[@x-model='selectedNationality']/option[@value='IN']")
    private WebElement nationalityIndia;

    // Price sort dropdown
    @FindBy(xpath = "//select[@x-model='roomFilters.sortBy']")
    private WebElement priceFilterDropdown;

    // Room names and prices
    @FindBy(xpath = "//h3[@x-text='roomData.room_name']")
    private List<WebElement> roomNames;

    @FindBy(xpath = "//div[contains(@x-text, 'price_per_night')]")
    private List<WebElement> roomPrices;

    private WebDriverWait wait;

    // ========= Constructor =========
    public HotelListingPage() {
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ========= Page Actions =========

    public void selectNewYorkLocation() {
        wait.until(ExpectedConditions.elementToBeClickable(newYorkLocation));
        newYorkLocation.click();
        System.out.println("New York location selected");
    }

    public void clickHotelAndHandleNationalityPopup() {

        wait.until(ExpectedConditions.elementToBeClickable(firstHotel));
        firstHotel.click();
        System.out.println("Clicked on The Plaza Hotel");

        wait.until(ExpectedConditions.visibilityOf(nationalityDropdown));
        nationalityDropdown.click();

        wait.until(ExpectedConditions.elementToBeClickable(nationalityIndia));
        nationalityIndia.click();
        System.out.println("Selected nationality: IN");
    }

    //  Low → High filter (no click interception)
    public List<String[]> applyLowToHighFilterAndGetRooms() {

        // Ensure dropdown is visible
        wait.until(ExpectedConditions.visibilityOf(priceFilterDropdown));

        // Scroll dropdown to center to avoid sticky elements
        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].scrollIntoView({block:'center'});",
                        priceFilterDropdown
                );

        //  Use Select instead of clicking
        Select sortDropdown = new Select(priceFilterDropdown);
        sortDropdown.selectByValue("price_low");

        System.out.println("Applied Price filter: Low to High");

        // Wait for rooms to refresh
        wait.until(ExpectedConditions.visibilityOfAllElements(roomNames));
        wait.until(ExpectedConditions.visibilityOfAllElements(roomPrices));

        List<String[]> roomData = new ArrayList<>();

        for (int i = 0; i < roomNames.size(); i++) {
            roomData.add(new String[]{
                    roomNames.get(i).getText(),
                    roomPrices.get(i).getText()
            });
        }

        return roomData;
    }
}