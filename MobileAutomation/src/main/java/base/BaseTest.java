package base;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;

public class BaseTest {
    protected AppiumDriver driver;
    protected AppiumDriverLocalService service;
    private final String AVAST_PACKAGE = "com.avast.android.mobilesecurity";
    private final String FSECURE_PACKAGE = "com.fsecure.eicar.antivirus.test";
    private final String AVAST_APK_PATH = "apks/avast.apk";
    private final String FSECURE_APK_PATH = "apks/fsecure.apk";

    public void setUp() throws Exception {
        // Start Appium server programmatically
        service = new AppiumServiceBuilder()
                .withIPAddress("127.0.0.1")
                .usingPort(4723)
                .build();
        service.start();

        // Install required apps if not present
        installAppIfNotPresent(AVAST_PACKAGE, AVAST_APK_PATH);
        installAppIfNotPresent(FSECURE_PACKAGE, FSECURE_APK_PATH);

        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("platformVersion", "16");
        caps.setCapability("deviceName", "emulator-5554");
        caps.setCapability("udid", "emulator-5554");
        caps.setCapability("automationName", "UiAutomator2");
        caps.setCapability("appPackage", AVAST_PACKAGE);
        caps.setCapability("appActivity", "com.avast.android.mobilesecurity.activity.SplashActivity");
        caps.setCapability("noReset", true);
        caps.setCapability("newCommandTimeout", 300);

        // Try to create the driver, but don't fail if apps are not installed
        try {
            driver = new AndroidDriver(URI.create("http://127.0.0.1:4723/wd/hub").toURL(), caps);
        } catch (Exception e) {
            System.out.println("Failed to create Appium driver: " + e.getMessage());
            System.out.println("This might be because the required APKs are not installed.");
            throw e; // Re-throw to let the test know setup failed
        }
    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        if (service != null && service.isRunning()) {
            service.stop();
        }
    }

    private void installAppIfNotPresent(String packageName, String apkPath) throws IOException, InterruptedException {
        if (!isAppInstalled(packageName)) {
            File apkFile = new File(apkPath);
            if (apkFile.exists()) {
                installApk(apkPath);
                System.out.println("Installed " + packageName);
            } else {
                System.out.println("APK not found at " + apkPath + ". Please download and place the APK there.");
            }
        } else {
            System.out.println(packageName + " is already installed.");
        }
    }

    private boolean isAppInstalled(String packageName) throws IOException, InterruptedException {
        // Use full path to ADB
        String adbPath = System.getenv("ANDROID_HOME") != null
            ? System.getenv("ANDROID_HOME") + File.separator + "platform-tools" + File.separator + "adb"
            : "adb";
        Process process = new ProcessBuilder(adbPath, "shell", "pm", "list", "packages", packageName).start();
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        String line;
        while ((line = reader.readLine()) != null) {
            if (line.contains(packageName)) {
                return true;
            }
        }
        process.waitFor();
        return false;
    }

    private void installApk(String apkPath) throws IOException, InterruptedException {
        // Use full path to ADB
        String adbPath = "C:\\Users\\u734183\\AppData\\Local\\Android\\Sdk\\platform-tools\\adb.exe";
        Process process = new ProcessBuilder(adbPath, "install", "-r", "-d", apkPath).start();

        // Read output to check for success/failure
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println("ADB Install: " + line);
        }

        // Also read error stream
        BufferedReader errorReader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
        while ((line = errorReader.readLine()) != null) {
            System.out.println("ADB Install Error: " + line);
        }

        int exitCode = process.waitFor();
        if (exitCode != 0) {
            throw new RuntimeException("Failed to install APK: " + apkPath + " (exit code: " + exitCode + ")");
        }
    }
}
