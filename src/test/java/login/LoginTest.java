package login;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import locators.LoginLocators;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.net.URL;
import java.time.Duration;

public class LoginTest {

    private AndroidDriver driver;
    private LoginLocators loginLocators;
    private WebDriverWait wait;

    @BeforeTest
    public void setup() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options();

        options.setDeviceName("emulator-5554");
        options.setPlatformName("Android");
        options.setCapability("appium:androidHome", "/home/trang/Android/Sdk");

        // Flutter Optimization
        options.setCapability("automationName", "UiAutomator2");
        options.setCapability("appium:enableFlutter", true);
        options.setCapability("appium:skipServerInstallation", true);

        String appPath = System.getProperty("user.dir") + "/apps/app-honganhdev-profile.apk";
        options.setApp(appPath);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        loginLocators = new LoginLocators(driver);

        System.out.println("✅ App Flutter đã mở thành công!");
        Thread.sleep(5000); // Flutter load chậm hơn
    }

    @Test
    public void testLogin() throws Exception {
        System.out.println("Bắt đầu test Đăng nhập Flutter...");

        // Click Đăng nhập ngay
        try {
            wait.until(ExpectedConditions.elementToBeClickable(loginLocators.btnDangNhapNgay)).click();
            System.out.println("✅ Đã click 'Đăng nhập ngay'");
        } catch (Exception e) {
            System.out.println("❌ Click thất bại: " + e.getMessage());
        }

        Thread.sleep(6000);

        // Kiểm tra field Email
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(loginLocators.emailField))
                    .sendKeys("0987654321");
            System.out.println("✅ Field Email đã xuất hiện và nhập thành công!");
        } catch (Exception e) {
            System.out.println("❌ Field Email vẫn chưa xuất hiện");
        }
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            // driver.quit();
        }
    }
}