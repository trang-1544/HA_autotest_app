import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.Test;
import java.net.URL;

public class FirstAppiumTest {

    @Test
    public void testOpenApp() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options();

        options.setDeviceName("emulator-5554");
        options.setPlatformName("Android");

        // 🟢 THÊM DÒNG NÀY: Chỉ thẳng cho Appium biết vị trí Android SDK của bạn
        options.setCapability("appium:androidHome", "/home/trang/Android/Sdk");

        // Đường dẫn chuẩn tới file app thực tế của bạn
        String appPath = System.getProperty("user.dir") + "/apps/app-honganhdev-release.apk";
        options.setApp(appPath);

        // Khởi tạo driver để kết nối tới Appium Server
        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);

        // Giữ app mở trong 5 giây để quan sát
        Thread.sleep(5000);

        // Đóng app
        //driver.quit();
    }
}