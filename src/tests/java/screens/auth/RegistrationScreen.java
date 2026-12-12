package screens.auth;

import org.openqa.selenium.By;
import screens.BaseScreen;

/**
 * Screen Object для экрана регистрации.
 * Предоставляет методы для:
 * - Установки пин-кода
 * - Принятия условий использования
 * - Подтверждения регистрации
 * - Проверок ошибок регистрации
 */
public class RegistrationScreen extends BaseScreen {

    private static final By TERMS_CHECKBOX = By.accessibilityId("termsCheckbox");
    private static final By REGISTER_BUTTON = By.accessibilityId("registerButton");
    private static final By SMS_CODE_FIELD = By.accessibilityId("smsCodeField");
    private static final By SUCCESS_MESSAGE = By.accessibilityId("regSuccessMessage");
    private static final By PIN_SETUP_TITLE = By.accessibilityId("pinSetupTitle");
    private static final By PIN_INPUT_FIELD = By.accessibilityId("pinInputField");
    private static final By PIN_CONFIRM_TITLE = By.accessibilityId("pinConfirmTitle");
    private static final By PIN_CONFIRM_INPUT_FIELD = By.accessibilityId("pinConfirmInputField");


    /**
     * Принимаются условия использования.
     * @return this (для chain pattern)
     */
    public RegistrationScreen acceptTerms() {
        if (!isVisible(TERMS_CHECKBOX)) {
            click(TERMS_CHECKBOX);
        }
        return this;
    }

    public RegistrationScreen clickRegister() {
        click(REGISTER_BUTTON);
        return this;
    }

    public boolean isSuccessDisplayed() {
        return isVisible(SUCCESS_MESSAGE);
    }

    public boolean isSmsVerificationScreenDisplayed() {
        return isVisible(SMS_CODE_FIELD);
    }

    public boolean isPinSetupScreenDisplayed() {
        return isVisible(PIN_SETUP_TITLE) && isVisible(PIN_INPUT_FIELD);
    }

    public boolean isPinConfirmScreenDisplayed() {
        return isVisible(PIN_CONFIRM_TITLE) && isVisible(PIN_CONFIRM_INPUT_FIELD);
    }
}
