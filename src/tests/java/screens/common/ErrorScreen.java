package screens.common;

import org.openqa.selenium.By;
import screens.BaseScreen;
import screens.HomeScreen;
import screens.transfers.TransferScreen;

/**
 * Screen Object для экранов ошибок.
 * 
 * Предоставляет методы для:
 * - Отображения сообщений об ошибках
 * - Повторной попытки (retry)
 * - Возврата на главный экран
 * 
 */
public class ErrorScreen extends BaseScreen {

    // Locators
    private static final By ERROR_ICON = By.accessibilityId("errorIcon");
    private static final By ERROR_TITLE = By.accessibilityId("errorTitle");
    private static final By ERROR_MESSAGE = By.accessibilityId("errorMessage");
    private static final By RETRY_BUTTON = By.accessibilityId("retryButton");
    private static final By SUPPORT_BUTTON = By.accessibilityId("supportButton");
    private static final By HOME_BUTTON = By.accessibilityId("homeButton");
    private static final By ERROR_CODE = By.accessibilityId("errorCode");

    /**
     * Получает заголовок ошибки.
     * 
     * @return текст заголовка
     */
    public String getErrorTitle() {
        return getText(ERROR_TITLE);
    }

    /**
     * Получает сообщение об ошибке.
     * 
     * @return текст сообщения
     */
    public String getErrorMessage() {
        return getText(ERROR_MESSAGE);
    }

    /**
     * Нажимает кнопку "Повторить".
     * 
     * @return this (для chain pattern)
     */
    public TransferScreen clickRetry() {
        click(RETRY_BUTTON);
        return new TransferScreen();
    }

    /**
     * Нажимает кнопку "В поддержку".
     * 
     * @return SupportScreen (следующий экран)
     */
    public SupportScreen clickSupport() {
        click(SUPPORT_BUTTON);
        return new SupportScreen();
    }

    /**
     * Нажимает кнопку "На главную".
     * 
     * @return HomeScreen (следующий экран)
     */
    public HomeScreen clickHome() {
        click(HOME_BUTTON);
        return new HomeScreen();
    }

    /**
     * Проверяет что кнопка Retry активна.
     *
     * @return true если кнопка кликабельна
     */
    public boolean isRetryEnabled() {
        return driver.findElement(RETRY_BUTTON).isEnabled();
    }

    /**
     * Проверяет что экран ошибки отображается.
     */
    public void waitForDisplayed() {
        waitForVisible(ERROR_TITLE);
    }

    //todo add javadoc
    public boolean hasErrorMessage(String expectedText) {
        return containsText(ERROR_MESSAGE, expectedText);
    }

    /**
     * Проверяет что кнопка Повторить отображается.
     *
     * @return true если кнопка видна
     */
    public boolean isRetryButtonVisible() {
        return isVisible(RETRY_BUTTON);
    }

    /**
     * Симулирует отсутствие интернет-соединения.
     * Использует ADB для блокировки сети.
     */
    public void simulateNoInternet() {
        try {
            Runtime.getRuntime().exec("adb shell svc data disable").waitFor();
        } catch (Exception e) {
            throw new RuntimeException("Не удалось симулировать отсутствие интернета", e);
        }
    }

    /**
     * Восстанавливает интернет-соединение.
     * Использует ADB для разблокировки сети.
     */
    public void restoreInternet() {
        try {
            Runtime.getRuntime().exec("adb shell svc data enable").waitFor();
            waitForSeconds(2);
        } catch (Exception e) {
            throw new RuntimeException("Не удалось восстановить интернет", e);
        }
    }
}
