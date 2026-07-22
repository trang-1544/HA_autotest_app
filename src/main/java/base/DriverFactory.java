package base;

import io.appium.java_client.android.options.UiAutomator2Options;
import io.qualityplus.flutter.driver.AppiumFlutterDriver;
import utils.ConfigReader;

import java.net.URL;

public class DriverFactory {

    public static AppiumFlutterDriver getDriver() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName(ConfigReader.DEVICE_NAME);
        options.setPlatformName(ConfigReader.PLATFORM_NAME);
        options.setCapability("appium:androidHome", ConfigReader.ANDROID_HOME);

        // Đổi lại thành "Flutter" (viết hoa chữ F) theo chuẩn của thư viện Java
        options.setCapability("automationName", "Flutter");
        options.setCapability("appium:skipServerInstallation", true);
        options.setApp(ConfigReader.APP_PATH);

        AppiumFlutterDriver driver = new AppiumFlutterDriver(new URL(ConfigReader.APPIUM_URL), options);
        Thread.sleep(5000);
        System.out.println("✅ App Flutter đã mở thành công!");
        return driver;
    }
}