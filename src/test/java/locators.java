import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class locators {
    private AppiumDriver driver;

    private By txtEmail = AppiumBy.accessibilityId("Email");
    private By login_by_google = AppiumBy.accessibilityId("Đăng ký bằng Google");
    private By btn_dang_nhap_ngay= AppiumBy.xpath ("//android.view.View[@content-desc= 'Đã có tài khoản? Đăng nhập ngay']");
    private By txtPassword = AppiumBy.accessibilityId("Mật khẩu");
    private By btnLogin = AppiumBy.accessibilityId("Đăng nhập");


}
