package pages;

import io.qualityplus.flutter.common.FlutterBy;
import io.qualityplus.flutter.driver.AppiumFlutterDriver;
import io.qualityplus.flutter.driver.FlutterElement;
import locators.LoginLocators;

public class LoginPage {

    private static final int TIMEOUT_SECONDS  = 15;
    private static final int POLL_INTERVAL_MS = 500;

    private final AppiumFlutterDriver driver;

    public LoginPage(AppiumFlutterDriver driver) {
        this.driver = driver;
    }

    // =====================================================
    // WAIT HELPER
    // =====================================================

    private FlutterElement waitForElement(FlutterBy by, String value) {
        long end = System.currentTimeMillis() + TIMEOUT_SECONDS * 1000L;
        while (System.currentTimeMillis() < end) {
            try {
                return driver.findElement(by, value);
            } catch (Exception ignored) {}
            try { Thread.sleep(POLL_INTERVAL_MS); } catch (InterruptedException ignored) {}
        }
        throw new AssertionError("❌ Element không xuất hiện sau " + TIMEOUT_SECONDS + "s: [" + by + "] = '" + value + "'");
    }

    // =====================================================
    // ACTIONS
    // =====================================================

    public void skipWelcomeScreenIfDisplayed() {
        long end = System.currentTimeMillis() + 5000L;
        while (System.currentTimeMillis() < end) {
            try {
                driver.findElement(LoginLocators.LOGIN_NOW_BUTTON_BY, LoginLocators.LOGIN_NOW_BUTTON_VALUE).click();
                System.out.println("✅ Đã click: " + LoginLocators.LOGIN_NOW_BUTTON_VALUE);
                return;
            } catch (Exception ignored) {}
            try { Thread.sleep(POLL_INTERVAL_MS); } catch (InterruptedException ignored) {}
        }
        System.out.println("ℹ️ Không hiển thị màn hình Welcome.");
    }

    public void enterEmailAddress(String email) {
        FlutterElement field = waitForElement(LoginLocators.EMAIL_FIELD_BY, LoginLocators.EMAIL_FIELD_VALUE);
        field.click();
        field.clear();
        field.sendKeys(email);
        System.out.println("⌨️ Nhập Email: " + email);
    }

    public void enterPasswordValue(String password) {
        FlutterElement field = waitForElement(LoginLocators.PASSWORD_FIELD_BY, LoginLocators.PASSWORD_FIELD_VALUE);
        field.click();
        field.clear();
        field.sendKeys(password);
        System.out.println("⌨️ Đã nhập Password.");
    }

    public void tapLoginButton() {
        waitForElement(LoginLocators.LOGIN_BUTTON_BY, LoginLocators.LOGIN_BUTTON_VALUE).click();
        System.out.println("🔘 Đã click nút Đăng nhập.");
    }

    // =====================================================
    // VERIFICATIONS
    // =====================================================

    public boolean isSkipTextDisplayed() {
        try {
            FlutterElement element = waitForElement(LoginLocators.SKIP_TEXT_BY, LoginLocators.SKIP_TEXT_VALUE);
            System.out.println("🔍 isSkipTextDisplayed: true | text: '" + element.getText() + "'");
            return true;
        } catch (AssertionError e) {
            System.out.println("❌ Không tìm thấy '" + LoginLocators.SKIP_TEXT_VALUE + "'");
            return false;
        }
    }

    public boolean isWrongPasswordMessageDisplayed() {
        try {
            FlutterElement element = waitForElement(LoginLocators.WRONG_PASSWORD_BY, LoginLocators.WRONG_PASSWORD_VALUE);
            System.out.println("🔍 isWrongPasswordMessageDisplayed: true | text: '" + element.getText() + "'");
            return true;
        } catch (AssertionError e) {
            System.out.println("❌ Không tìm thấy thông báo lỗi mật khẩu sai.");
            return false;
        }
    }
}
