package pages;

import base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;
import utils.ScreenshotUtil;

import java.time.Duration;
import java.util.Set;

public class SignInPage extends BaseTest {

    // ===== Page Elements =====
    @FindBy(xpath = "//a[contains(@href,'login')]//span[text()='Login']/parent::a")
    private WebElement loginBtn;

    @FindBy(id = "email")
    private WebElement emailField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(xpath = "//button[contains(., 'Signing In')]")
    private WebElement signInBtn;

    @FindBy(xpath = "//div[@class='alert-error']//p")
    private WebElement errorMsg;

    @FindBy(id = "page-loader")
    private WebElement loadingSpinner;

    private WebDriverWait wait;

    // ===== Constructor =====
    public SignInPage() {
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    // ===== Page Action =====
    public String signInWithGoogle() {

        // WAIT UNTIL LOADER IS GONE
        wait.until(ExpectedConditions.invisibilityOf(loadingSpinner));

        //  NOW safe to click login
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();

        // Switch to Google window
        String parentWindow = driver.getWindowHandle();
        for (String window : driver.getWindowHandles()) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        // Enter credentials from config
        wait.until(ExpectedConditions.visibilityOf(emailField))
                .sendKeys(ConfigReader.get("email"));

        wait.until(ExpectedConditions.visibilityOf(passwordField))
                .sendKeys(ConfigReader.get("password"));

        signInBtn.click();

        // Wait for spinner and error
        wait.until(ExpectedConditions.invisibilityOf(loadingSpinner));
        WebElement errorElement =
                wait.until(ExpectedConditions.visibilityOf(errorMsg));

        String errorText = errorElement.getText();

        ScreenshotUtil.takeScreenshot("Google_SignIn_Error");

        return errorText;
    }
}