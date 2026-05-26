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
//
//public class HomePage extends BaseTest {
//
//    private WebDriverWait wait;
//
//    // PageFactory locators
//    @FindBy(xpath = "//h2[contains(text(),'Featured Properties')]")
//    private WebElement featuredSection;
//
//    @FindBy(xpath = "//button[contains(text(),'New York')]")
//    private WebElement newYorkLocation;
//
//    // Constructor
//    public HomePage() {
//        PageFactory.initElements(driver, this);
//        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//    }
//
//    // Page action
//    public void scrollToFeatured() {
//
//        // Explicit wait for visibility
//        wait.until(ExpectedConditions.visibilityOf(featuredSection));
//
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//
//        // Smooth scroll directly to element (no sleep, no helper)
//        js.executeScript("arguments[0].scrollIntoView(true);", featuredSection);
//    }
//}
package pages;

import base.BaseTest;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BaseTest {

    // ===== Page Elements =====
    @FindBy(xpath = "//h2[contains(text(),'Featured Properties')]")
    private WebElement featuredSection;

    private WebDriverWait wait;

    // ===== Constructor =====
    public HomePage() {
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ===== Page Actions =====
    public void scrollToFeatured() {

        // Wait until Featured section is present
        wait.until(ExpectedConditions.visibilityOf(featuredSection));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Smooth slow scroll for visibility (demo-friendly)
        for (int i = 0; i < 12; i++) {
            js.executeScript("window.scrollBy(0, 80);");
            pause(200); // visual delay
        }

        // Ensure element is fully in view
        js.executeScript("arguments[0].scrollIntoView(true);", featuredSection);

        // Final pause so you can see it clearly
        pause(1500);
    }

    // ===== Visual delay only (NOT for synchronization) =====
    private void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
