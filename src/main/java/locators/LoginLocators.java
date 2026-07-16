package locators;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class LoginLocators {

    private AppiumDriver driver;

    // Constructor
    public LoginLocators(AppiumDriver driver) {
        this.driver = driver;
    }

    // ==================== LOCATORS ====================
    public By emailField = AppiumBy.xpath("//android.widget.EditText[contains(@text, 'Email')]");

    public By passwordField = AppiumBy.xpath("//android.widget.EditText[@text='Nhập mật khẩu']");

    public By loginByGoogle = AppiumBy.xpath("//android.widget.Button[@text='Đăng nhập bằng Google']");

    public By btnDangNhapNgay = AppiumBy.xpath("//android.view.View[contains(@content-desc, 'Đăng nhập ngay')]");

    public By btnLogin = AppiumBy.xpath("//android.widget.Button[@content-desc='Đăng nhập']");

}