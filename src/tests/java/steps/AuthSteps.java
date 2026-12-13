package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import screens.auth.BiometricAuthScreen;
import screens.auth.RegistrationScreen;
import utils.AllureHelper;
import utils.MaskUtil;
import utils.TestDataProvider;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class AuthSteps extends BaseSteps {

    private BiometricAuthScreen biometricScreen = new BiometricAuthScreen();
    private RegistrationScreen registrationScreen = new RegistrationScreen();

    private final String currentUser = "userForAuthorization";//TODO move to some config and setup before test
    public static final String DEFAULT_PIN = "1234";
    public static final String WRONG_PIN = "4321";
    public static final String WRONG_OTP = "123456";

    @When("Вводится номер телефона пользователя")
    public void enterPhone() {
        String phone = TestDataProvider.getUserPhone(currentUser);
        loginScreen.enterPhone(phone);
        String maskedPhone = MaskUtil.maskPhone(phone);
        AllureHelper.addAttachment("Ввод телефона", maskedPhone, "text/plain");
    }

    @When("Вводится номер карты пользователя")
    public void enterCardNumber() {
        String cardNumber = TestDataProvider.getUserCardNumber(currentUser);
        loginScreen.enterCardNumber(cardNumber);
        String maskedCard = MaskUtil.maskCardNumber(cardNumber);
        AllureHelper.addAttachment("Ввод карты", maskedCard, "text/plain");
    }

    @Then("Вводится PIN-код")
    public void enterPinCode() {
        loginScreen.enterPin(DEFAULT_PIN);
    }

    @When("Активируется аутентификация по отпечатку пальца")
    public void activateFingerprintAuth() {
        biometricScreen.activateFingerprintAuthorization();
    }

    @When("Активируется распознавание лица")
    public void activateFaceLogin() {
        biometricScreen.activateFaceIdAuthorization();
    }

    @When("Подтверждается FaceID")
    public void confirmFaceID() {
        biometricScreen.confirmBiometricAuthorization();
    }

    @When("Подтверждается отпечаток пальца")
    public void confirmFingerprintAuth() {
        //TODO refactoring : make common step for biometric confirmation
        biometricScreen.confirmBiometricAuthorization();
    }

    @And("Нажимается кнопка Войти")
    public void clickLoginButton() {
        loginScreen.clickLogin();
    }

    @And("Вводится неверный OTP-код")
    public void enterWrongOTPCode() {
        loginScreen.enterOTPCode(WRONG_OTP);
    }

    @And("Вводится неверный PIN-код")
    public void enterWrongPinCode() {
        loginScreen.enterPin(WRONG_PIN);
    }

    @And("Вводится 3 раза неверный PIN-код")
    public void enterWrongPinCodeThreeTimes() {
        for (int i = 0; i < 3; i++) {
            loginScreen.enterPin(WRONG_PIN);
            //TODO add wait before next attempt
        }
    }

    @And("Вводится OTP-код")
    public void enterOTPCode() {
        //TODO get code from db
        String otpCode = "123456";
        loginScreen.enterOTPCode(otpCode);
        AllureHelper.addAttachment("Ввод OTP", "OTP-код введён : " + otpCode, "text/plain");
    }
    
    @When("Переход на экран регистрации")
    public void navigateToRegistrationScreen() {
        loginScreen.clickRegister();
        AllureHelper.addScreenshot("Экран регистрации");
    }

    @When("Принимаются условия использования")
    public void acceptTerms() {
        registrationScreen.acceptTerms();
    }

    @When("Нажимается кнопка регистрации")
    public void clickRegisterButton() {
        registrationScreen.clickRegister();
    }

    @Then("Отображается экран SMS верификации")
    public void checkSmsVerificationScreen() {
        assertTrue(registrationScreen.isSmsVerificationScreenDisplayed(), "Экран SMS верификации не отображается");
    }

    @Then("Отображается экран установки PIN-кода")
    public void checkPinSetupScreen() {
        assertTrue(registrationScreen.isPinSetupScreenDisplayed(), "Экран установки PIN-кода не отображается");
    }

    @Then("Отображается экран подтверждения PIN-кода")
    public void checkPinConfirmScreen() {
        assertTrue(registrationScreen.isPinConfirmScreenDisplayed(), "Экран подтверждения PIN-кода не отображается");
    }

    @Then("Отображается экран логина")
    public void checkLoginScreen() {
        loginScreen.waitUntilLoaded();
        assertTrue(loginScreen.isPhoneFieldVisible(), "Поле ввода телефона не отображается");
        assertTrue(loginScreen.isCardNumberFieldVisible(), "Поле ввода номера карты не отображается");
        assertTrue(loginScreen.isLoginButtonVisible(), "Кнопка \"Войти\" не отображается");
        AllureHelper.addScreenshot("Экран логина");
    }

    @Then("Отображается экран ввода OTP-кода")
    public void checkOTPCodeScreen() {
        //TODO add check for screen title (add assertTextOnScreen to BaseSteps)
        assertTrue(loginScreen.isOTPCodeFieldVisible(), "Поле ввода OTP-кода не отображается");
    }

    @Then("Отображается экран ввода PIN-кода")
    public void seePinEntryScreen() {
        assertTrue(loginScreen.isPinEntryScreenDisplayed(), "Экран ввода PIN-кода не отображается");
    }

    @Then("Отображается загрузочный экран")
    public void loadingScreenDisplayed() {
        assertTrue(loginScreen.isLoadingScreenDisplayed(), "Загрузочный экран не отображается");
    }

    @When("Пользователь авторизован в приложении")
    public void userAuthorized() {
        enterPhone();
        enterCardNumber();
        clickLoginButton();
        enterOTPCode();
        //TODO implement waiting
        homeScreen.waitUntilLoaded();
    }
}
