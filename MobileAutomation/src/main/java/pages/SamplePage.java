package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class SamplePage {
    private AppiumDriver driver;

    public SamplePage(AppiumDriver driver) {
        this.driver = driver;
    }

    public void clickSampleButton() {
        driver.findElement(By.id("sampleButton")).click();
    }
}
