package locators;

import io.qualityplus.flutter.common.FlutterBy;

public class LoginLocators {

    // ==================== WELCOME ====================

    public static final FlutterBy LOGIN_NOW_BUTTON_BY = FlutterBy.TEXT;
    public static final String LOGIN_NOW_BUTTON_VALUE = "Đăng nhập ngay";

    public static final FlutterBy SKIP_TEXT_BY = FlutterBy.TEXT;
    public static final String SKIP_TEXT_VALUE = "Bỏ qua";


    // ==================== LOGIN ====================

    public static final FlutterBy EMAIL_FIELD_BY = FlutterBy.SEMANTICS_LABEL;
    public static final String EMAIL_FIELD_VALUE = "Email";

    public static final FlutterBy PASSWORD_FIELD_BY = FlutterBy.SEMANTICS_LABEL;
    public static final String PASSWORD_FIELD_VALUE = "Nhập mật khẩu";

    public static final FlutterBy LOGIN_BUTTON_BY = FlutterBy.TYPE;
    public static final String LOGIN_BUTTON_VALUE = "ElevatedButton";


    // ==================== ERROR ====================

    public static final FlutterBy WRONG_PASSWORD_BY = FlutterBy.TEXT;

    public static final String WRONG_PASSWORD_VALUE =
            "rpc error: code = InvalidArgument desc = Sai mật khẩu";
}