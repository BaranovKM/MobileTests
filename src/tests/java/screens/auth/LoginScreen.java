package screens.auth;

import org.openqa.selenium.By;
import screens.BaseScreen;
import screens.HomeScreen;

/**
 * Screen Object для экрана авторизации.
 * Предоставляет методы для:
 * - Ввода телефона и карты
 * - Ввода PIN-кода
 * - Входа через биометрию
 * - Регистрации
 * Pattern: Chain pattern (методы возвращают LoginScreen)
 */
public class LoginScreen extends BaseScreen {

    // Locators
    private static final By PHONE_FIELD = By.accessibilityId("phoneField");
    private static final By PASSWORD_FIELD = By.accessibilityId("passwordField");
    private static final By LOGIN_BUTTON = By.accessibilityId("loginButton");
    private static final By REGISTER_LINK = By.accessibilityId("registerLink");
    private static final By WELCOME_MESSAGE = By.accessibilityId("welcomeMessage");
    private static final By CARD_NUMBER_FIELD = By.accessibilityId("cardNumberField");
    private static final By OTP_CODE_FIELD = By.accessibilityId("otpCodeField");
    private static final By CONTINUE_BUTTON = By.accessibilityId("continueButton");
    private static final By LOADING_SCREEN = By.accessibilityId("loadingScreen");
    private static final By PIN_ENTRY_TITLE = By.accessibilityId("pinEntryTitle");
    private static final By PIN_ENTRY_KEYPAD = By.accessibilityId("pinEntryKeypad");
    private static final By LOADING_INDICATOR = By.accessibilityId("loadingIndicator");

    public LoginScreen enterCardNumber(String cardNumber) {
        type(CARD_NUMBER_FIELD, cardNumber);
        return this;
    }

    public LoginScreen enterOTPCode(String otpCode) {
        type(OTP_CODE_FIELD, otpCode);
        return this;
    }

    public HomeScreen clickContinue() {
        click(CONTINUE_BUTTON);
        return new HomeScreen();
    }

    public LoginScreen waitUntilLoaded() {
        waitForElement(LOADING_SCREEN, 10);
        return this;
    }

    public LoginScreen enterPhone(String phone) {
        type(PHONE_FIELD, phone);
        return this;
    }

    public HomeScreen clickLogin() {
        click(LOGIN_BUTTON);
        //TODO: add wait for loading
        return new HomeScreen();
    }

    /**
     * Ввод PIN-код по виртуальной клавиатуре
     * @param pin PIN-код (например "1234")
     * @return this (для chain pattern)
     */
    public LoginScreen enterPin(String pin) {
        for (char digit : pin.toCharArray()) {
            By keyLocator = By.accessibilityId("keypad_" + digit);
            click(keyLocator);
        }
        return this;
    }

    public RegistrationScreen clickRegister() {
        click(REGISTER_LINK);
        return new RegistrationScreen();
    }

    public boolean isContinueButtonVisible() {
        return isVisible(CONTINUE_BUTTON);
    }

    public boolean isCardNumberFieldVisible() {
        return isVisible(CARD_NUMBER_FIELD);
    }

    public boolean isOTPCodeFieldVisible() {
        return isVisible(OTP_CODE_FIELD);
    }

    public boolean isPhoneFieldVisible() {
        return isVisible(PHONE_FIELD);
    }

    public boolean isLoginButtonVisible() {
        return isVisible(LOGIN_BUTTON);
    }

    public boolean isWelcomeMessageDisplayed(String expectedText) {
        return containsText(WELCOME_MESSAGE, expectedText);
    }

    public LoginScreen clearPhoneInputField() {
        //TODO replace on direct clearing
        type(PHONE_FIELD, "");
        return this;
    }

    public LoginScreen clearCardInputField() {
        //TODO replace on direct clearing
        type(CARD_NUMBER_FIELD, "");
        return this;
    }

    public boolean isPinEntryScreenDisplayed() {
        return isVisible(PIN_ENTRY_TITLE) && isVisible(PIN_ENTRY_KEYPAD);
    }

    public boolean isLoadingScreenDisplayed() {
        return isVisible(LOADING_INDICATOR);
    }
}
