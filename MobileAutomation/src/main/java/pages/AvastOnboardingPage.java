package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class AvastOnboardingPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    // Common onboarding element locators (these may vary by app version)
    private By onboardingContainer = By.id("com.avast.android.mobilesecurity:id/onboarding_container");
    private By nextButton = By.id("com.avast.android.mobilesecurity:id/next_button");
    private By getStartedButton = By.id("com.avast.android.mobilesecurity:id/get_started_button");
    private By skipButton = By.id("com.avast.android.mobilesecurity:id/skip_button");

    // Permission dialogs
    private By allowButton = By.id("com.android.permissioncontroller:id/permission_allow_button");
    private By allowAllTimeButton = By.id("com.android.permissioncontroller:id/permission_allow_all_button");

    public AvastOnboardingPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isOnboardingPresent() {
        try {
            return driver.findElements(onboardingContainer).size() > 0 ||
                   driver.findElements(nextButton).size() > 0 ||
                   driver.findElements(getStartedButton).size() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public void completeOnboardingIfPresent() {
        System.out.println("Checking for onboarding screens...");

        if (!isOnboardingPresent()) {
            System.out.println("No onboarding screens detected. App may already be set up.");
            return;
        }

        try {
            // Handle initial welcome screens
            handleWelcomeScreens();

            // Handle permission requests
            handlePermissions();

            // Handle final setup screens
            handleFinalSetup();

            System.out.println("Onboarding completed successfully.");
        } catch (Exception e) {
            System.out.println("Error during onboarding: " + e.getMessage());
            // Continue anyway - onboarding might already be completed
        }
    }

    private void handleWelcomeScreens() {
        int maxScreens = 10; // Prevent infinite loop
        int screenCount = 0;

        while (screenCount < maxScreens) {
            try {
                // Try different next/get started buttons
                WebElement nextBtn = null;
                WebElement getStartedBtn = null;
                WebElement skipBtn = null;

                try {
                    nextBtn = wait.until(ExpectedConditions.elementToBeClickable(nextButton));
                } catch (Exception e) {
                    // Next button not found
                }

                try {
                    getStartedBtn = wait.until(ExpectedConditions.elementToBeClickable(getStartedButton));
                } catch (Exception e) {
                    // Get started button not found
                }

                try {
                    skipBtn = wait.until(ExpectedConditions.elementToBeClickable(skipButton));
                } catch (Exception e) {
                    // Skip button not found
                }

                if (nextBtn != null) {
                    nextBtn.click();
                    System.out.println("Clicked Next button");
                    Thread.sleep(1000);
                } else if (getStartedBtn != null) {
                    getStartedBtn.click();
                    System.out.println("Clicked Get Started button");
                    break; // Usually the final button
                } else if (skipBtn != null) {
                    skipBtn.click();
                    System.out.println("Clicked Skip button");
                    break;
                } else {
                    // No navigation buttons found, might be at the end
                    break;
                }

                screenCount++;
                Thread.sleep(500); // Small delay between screens

            } catch (Exception e) {
                System.out.println("No more onboarding screens or error: " + e.getMessage());
                break;
            }
        }
    }

    private void handlePermissions() {
        System.out.println("Handling permission requests...");

        // Handle multiple permission dialogs
        for (int i = 0; i < 5; i++) { // Check up to 5 times for different permissions
            try {
                WebElement allowBtn = wait.until(ExpectedConditions.elementToBeClickable(allowButton));
                allowBtn.click();
                System.out.println("Granted permission");
                Thread.sleep(1000);
            } catch (Exception e) {
                // No more permission dialogs
                break;
            }
        }

        // Handle "Allow all the time" for location permissions
        try {
            WebElement allowAllBtn = wait.until(ExpectedConditions.elementToBeClickable(allowAllTimeButton));
            allowAllBtn.click();
            System.out.println("Granted 'Allow all the time' permission");
            Thread.sleep(1000);
        } catch (Exception e) {
            // No "allow all the time" dialog
        }
    }

    private void handleFinalSetup() {
        // Handle any final setup screens
        try {
            WebElement finalButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@text='Continue' or @text='Done' or @text='Finish']")));
            finalButton.click();
            System.out.println("Completed final setup");
        } catch (Exception e) {
            // No final setup screen
        }
    }
}
