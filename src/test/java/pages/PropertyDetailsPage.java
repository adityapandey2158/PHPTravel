package pages;

import base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class PropertyDetailsPage extends BaseTest {

    // ===== Page Elements =====

    // Locations under Featured Properties
    @FindBy(xpath = "//h2[text()='Featured Properties']/following-sibling::div//button")
    private List<WebElement> featuredLocations;

    private WebDriverWait wait;

    // ===== Constructor =====
    public PropertyDetailsPage() {
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ===== Page Actions =====
    public void printFeaturedLocations() {

        wait.until(ExpectedConditions.visibilityOfAllElements(featuredLocations));

        List<String> locationList = new ArrayList<>();

        System.out.println("===== Featured Property Locations =====");

        for (WebElement loc : featuredLocations) {
            locationList.add(loc.getText());
        }

        for (String location : locationList) {
            System.out.println(location);
        }
    }
}