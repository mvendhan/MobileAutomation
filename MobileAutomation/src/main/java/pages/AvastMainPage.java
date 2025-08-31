package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class AvastMainPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    // Main screen elements
    private By smartScanButton = By.id("com.avast.android.mobilesecurity:id/smart_scan_button");
    private By scanNowButton = By.id("com.avast.android.mobilesecurity:id/scan_now_button");
    private By mainScanButton = By.xpath("//*[@text='SCAN' or @text='Smart Scan' or @text='Scan Device']");
    private By menuButton = By.id("com.avast.android.mobilesecurity:id/menu_button");
    private By scanTab = By.xpath("//*[@text='Scan' or @text='SCANNER']");

    // Alternative locators for different app versions
    private By alternativeScanButton = By.xpath("//android.widget.Button[contains(@text, 'SCAN')]");
    private By floatingScanButton = By.id("com.avast.android.mobilesecurity:id/fab_scan");

    public AvastMainPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void startSmartScan() {
        System.out.println("Attempting to start Smart Scan...");

        try {
            // Wait for the main screen to load
            waitForMainScreen();

            // Try different scan button locators
            WebElement scanBtn = findScanButton();

            if (scanBtn != null) {
                scanBtn.click();
                System.out.println("Smart Scan initiated successfully");

                // Wait a moment for scan to start
                Thread.sleep(2000);
            } else {
                throw new RuntimeException("Could not find scan button on main screen");
            }

        } catch (Exception e) {
            System.out.println("Error starting Smart Scan: " + e.getMessage());
            throw new RuntimeException("Failed to start Smart Scan", e);
        }
    }

    private void waitForMainScreen() {
        // Wait for main screen elements to be visible
        try {
            wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(smartScanButton),
                ExpectedConditions.visibilityOfElementLocated(scanNowButton),
                ExpectedConditions.visibilityOfElementLocated(mainScanButton)
            ));
            System.out.println("Main screen loaded successfully");
        } catch (Exception e) {
            System.out.println("Main screen did not load within expected time");
        }
    }

    private WebElement findScanButton() {
        // Try different scan button locators in order of preference
        WebElement[] possibleButtons = {
            findElement(smartScanButton),
            findElement(scanNowButton),
            findElement(mainScanButton),
            findElement(alternativeScanButton),
            findElement(floatingScanButton)
        };

        for (WebElement button : possibleButtons) {
            if (button != null && button.isDisplayed()) {
                System.out.println("Found scan button: " + button.getText());
                return button;
            }
        }

        return null;
    }

    private WebElement findElement(By locator) {
        try {
            return driver.findElement(locator);
        } catch (Exception e) {
            return null;
        }
    }

    public boolean isOnMainScreen() {
        try {
            return driver.findElements(smartScanButton).size() > 0 ||
                   driver.findElements(scanNowButton).size() > 0 ||
                   driver.findElements(mainScanButton).size() > 0;
        } catch (Exception e) {
            return false;
        }
    }
}
