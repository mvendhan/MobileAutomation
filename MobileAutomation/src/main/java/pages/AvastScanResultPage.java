package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

public class AvastScanResultPage {
    private AppiumDriver driver;

    public AvastScanResultPage(AppiumDriver driver) {
        this.driver = driver;
    }

    public boolean isMalwareDetected(String appName) {
        return driver.findElements(By.xpath("//android.widget.TextView[@text='" + appName + "']")).size() > 0;
    }

    public void removeThreat(String appName) {
        driver.findElement(By.xpath("//android.widget.TextView[@text='" + appName + "']/following-sibling::android.widget.Button"))
              .click();
    }

    public boolean isThreatRemoved(String appName) {
        // Re-scan or check for toast message or absence of app
        return driver.findElements(By.xpath("//android.widget.TextView[@text='" + appName + "']")).size() == 0;
    }
}
