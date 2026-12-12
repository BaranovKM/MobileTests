package screens.auth;

import org.openqa.selenium.By;
import screens.BaseScreen;

/**
 * Screen Object для экрана биометрической аутентификации.
 * Предоставляет методы для:
 * - Активации биометрии (отпечаток/ Face ID)
 * - Проверки статуса аутентификации
 * - Обработки ошибок биометрии
 */
public class BiometricAuthScreen extends BaseScreen {

    //TODO replace import on appium locators
    private static final By BIOMETRIC_TITLE = By.accessibilityId("biometricTitle");
    private static final By FINGERPRINT_ICON = By.accessibilityId("fingerprintIcon");
    private static final By FINGERPRINT_AUTH_DESCRIPTION = By.accessibilityId("fingerprintAuthDesc");
    private static final By FACE_ID_ICON = By.accessibilityId("faceIdIcon");
    private static final By FACE_ID_AUTH_DESCRIPTION = By.accessibilityId("faceIdAuthDesc");
    private static final By CANCEL_BUTTON = By.accessibilityId("biometricCancel");

    public static final String CONFIRM_BIOMETRIC_BS = "browserstack_executor: {\"action\": \"biometric\", \"arguments\": {\"biometricMatch\": \"pass\"}}";

    public BiometricAuthScreen activateFingerprintAuthorization() {
        click(FINGERPRINT_ICON);
        waitForVisible(FINGERPRINT_AUTH_DESCRIPTION);
        return this;
    }

    public BiometricAuthScreen activateFaceIdAuthorization() {
        click(FACE_ID_ICON);
        waitForVisible(FACE_ID_AUTH_DESCRIPTION);
        return this;
    }

    /**
     * Подтверждение биометрической аутентификации
     * Отправляется команда для симуляции успешного сканирования
     * @return this (для chain pattern)
     */
    public BiometricAuthScreen confirmBiometricAuthorization() {
        //TODO fix driver casting error
        driver.executeScript(CONFIRM_BIOMETRIC_BS);
        return this;
    }

    public boolean isFingerprintIconVisible() {
        return isVisible(FINGERPRINT_ICON);
    }

    public boolean isFaceIdIconVisible() {
        return isVisible(FACE_ID_ICON);
    }

    public LoginScreen clickCancel() {
        click(CANCEL_BUTTON);
        return new LoginScreen();
    }

    public boolean isDisplayed() {
        return isVisible(BIOMETRIC_TITLE);
    }
}
