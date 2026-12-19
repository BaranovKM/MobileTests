package screens;

import utils.AppiumDriverManager;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

import org.junit.jupiter.api.Assertions;

/**
 * Базовый класс для всех Screen Objects.
 * Предоставляет общие методы для взаимодействия с UI:
 * - Ожидания (explicit waits)
 * - Клики и ввод текста
 * - Свайпы и скриншоты
 * - Клавиша Back/Enter
 * - Chain pattern для fluent interface
 * Все Screen Objects наследуются от BaseScreen.
 */
public abstract class BaseScreen {

    protected AndroidDriver getDriver() {
        return AppiumDriverManager.getDriver();
    }

    // Common locators
    protected static final By CONTINUE_BUTTON = By.xpath("//android.widget.TextView[@text='Продолжить' or @text='Continue']");
    protected static final By CONFIRM_BUTTON = By.xpath("//android.widget.TextView[@text='Подтвердить' or @text='Confirm']");
    protected static final By HOME_BUTTON = By.xpath("//android.widget.TextView[@text='На главный экран' or @text='Home']");

    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(30);
    private static final Duration SHORT_TIMEOUT = Duration.ofSeconds(10);
    private static final Duration LONG_TIMEOUT = Duration.ofSeconds(60);

    protected MobileElement waitForVisible(By locator) {
        return waitForVisible(locator, DEFAULT_TIMEOUT);
    }

    protected MobileElement waitForVisible(By locator, Duration timeout) {
        return getDriver().wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected MobileElement waitForClickable(By locator) {
        return waitForClickable(locator, DEFAULT_TIMEOUT);
    }

    protected MobileElement waitForClickable(By locator, Duration timeout) {
        return getDriver().wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void waitForAbsent(By locator) {
        getDriver().wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    protected BaseScreen click(By locator) {
        waitForClickable(locator).click();
        return this;
    }

    protected BaseScreen type(By locator, String text) {
        WebElement field = waitForVisible(locator);
        field.clear();
        field.sendKeys(text);
        return this;
    }


    protected boolean isVisible(By locator) {
        try {
            return waitForVisible(locator, SHORT_TIMEOUT).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    protected BaseScreen pressBack() {
        getDriver().perform(java.util.List.of(
            new KeyEvent(AndroidKey.BACK)
        ));
        return this;
    }

    protected BaseScreen pressEnter() {
        getDriver().perform(java.util.List.of(
            new KeyEvent(AndroidKey.ENTER)
        ));
        return this;
    }

    protected BaseScreen swipeUp() {
        int height = getDriver().manage().window().getSize().height;
        int width = getDriver().manage().window().getSize().width;

        getDriver().swipe(width / 2, height * 3 / 4, width / 2, height / 4, 500);
        return this;
    }

    protected BaseScreen swipeDown() {
        int height = getDriver().manage().window().getSize().height;
        int width = getDriver().manage().window().getSize().width;

        getDriver().swipe(width / 2, height / 4, width / 2, height * 3 / 4, 500);
        return this;
    }

    protected String getText(By locator) {
        return waitForVisible(locator).getText();
    }

    protected boolean containsText(By locator, String expectedText) {
        return getText(locator).contains(expectedText);
    }

    public void assertTextOnScreen(String text) {
        String pageSource = getDriver().getPageSource();
        Assertions.assertTrue(pageSource.contains(text),
            "Ожидался текст \"" + text + "\" на экране, но не найден.");
    }

    public void waitForSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Ожидание прервано", e);
        }
    }

    //TODO replace on waitForVisible
    public BaseScreen waitForDisplayed() {
        getDriver().wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("android.view.ViewGroup")));
        return this;
    }

    //TODO replace on waitForVisible
    public BaseScreen waitUntilLoaded() {
        return waitForDisplayed();
    }

    /**
     * Нажимает кнопку "Продолжить" на текущем экране.
     * Ищет кнопку по тексту "Продолжить" или "Continue".
     *
     * @return this (для chain pattern)
     */
    public BaseScreen clickContinue() {
        waitForClickable(CONTINUE_BUTTON);
        click(CONTINUE_BUTTON);
        return this;
    }

    /**
     * Нажимает кнопку "Подтвердить" на текущем экране.
     * Ищет кнопку по тексту "Подтвердить" или "Confirm".
     *
     * @return this (для chain pattern)
     */
    public BaseScreen clickConfirm() {
        waitForClickable(CONFIRM_BUTTON);
        click(CONFIRM_BUTTON);
        return this;
    }

    /**
     * Проверяет что кнопка "На главный экран" отображается.
     *
     * @return true если кнопка видна
     */
    public boolean isHomeButtonVisible() {
        return isVisible(HOME_BUTTON);
    }

    /**
     * Нажимает кнопку "На главный экран".
     *
     * @return HomeScreen (следующий экран)
     */
    public HomeScreen clickHomeButton() {
        click(HOME_BUTTON);
        return new HomeScreen();
    }
}
