package login;

import base.DriverFactory;
import io.qualityplus.flutter.driver.AppiumFlutterDriver;
import locators.LoginLocators;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest {

    private AppiumFlutterDriver driver;
    private LoginPage loginPage;

    @BeforeClass
    public void setUp() throws Exception {
        driver = DriverFactory.getDriver();
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1, description = "Kiểm tra đăng nhập thành công")
    public void TC_LOGIN_01_loginWithValidCredentials() {
        loginPage.skipWelcomeScreenIfDisplayed();
        loginPage.enterEmailAddress(ConfigReader.TEST_EMAIL);
        loginPage.enterPasswordValue(ConfigReader.TEST_PASSWORD);
        loginPage.tapLoginButton();

        Assert.assertTrue(
                loginPage.isSkipTextDisplayed(),
                "❌ FAIL: Text '" + LoginLocators.SKIP_TEXT_VALUE + "' không hiển thị."
        );
        System.out.println("✅ TC_LOGIN_01 PASS");
    }

    @Test(priority = 2, description = "Kiểm tra đăng nhập với mật khẩu sai")
    public void TC_LOGIN_02_loginWithWrongPassword() {
        loginPage.skipWelcomeScreenIfDisplayed();
        loginPage.enterEmailAddress(ConfigReader.TEST_EMAIL);
        loginPage.enterPasswordValue("wrong_password_123");
        loginPage.tapLoginButton();

        Assert.assertTrue(
                loginPage.isWrongPasswordMessageDisplayed(),
                "❌ FAIL: Thông báo lỗi mật khẩu sai không hiển thị."
        );
        System.out.println("✅ TC_LOGIN_02 PASS");
    }
}
