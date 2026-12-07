package com.wipro.automation.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.Test;

import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

/**
 * Optional mobile smoke test. Disabled until a real emulator/device, Appium server,
 * and authorised APK are configured.
 */
public class AndroidSmokeTest {
    @Test(enabled = false, description = "Enable only after configuring Appium and an Android APK")
    public void launchAndroidApplication() throws Exception {
        String server = System.getenv().getOrDefault(
                "APPIUM_SERVER_URL", "http://127.0.0.1:4723");
        String deviceName = System.getenv().getOrDefault(
                "ANDROID_DEVICE_NAME", "Android Emulator");
        String appPath = System.getenv("ANDROID_APP_PATH");

        if (appPath == null || !Files.exists(Path.of(appPath))) {
            throw new IllegalStateException("Set ANDROID_APP_PATH to an existing APK file.");
        }

        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(deviceName)
                .setApp(appPath)
                .setNewCommandTimeout(Duration.ofSeconds(120));

        AndroidDriver driver = new AndroidDriver(new URL(server), options);
        try {
            if (driver.getSessionId() == null) {
                throw new AssertionError("Appium session was not created.");
            }
            System.out.println("Android application session started: " + driver.getSessionId());
        } finally {
            driver.quit();
        }
    }
}
