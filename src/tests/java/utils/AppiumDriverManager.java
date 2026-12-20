package utils;

import config.DeviceOptionsFactory;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URL;

/**
 * Менеджер драйверов Appium.
 * <p>
 * Управляет жизненным циклом AndroidDriver:
 * - Создание и хранение драйвера в ThreadLocal
 * - Корректное завершение сессии
 *
 * <p>Конфигурация передаётся через {@link UiAutomator2Options} в {@link #createDriver(URL, UiAutomator2Options)}.
 * Класс не управляет настройками драйвера — только жизненным циклом.
 */
public class AppiumDriverManager {

    private static final Logger log = LoggerFactory.getLogger(AppiumDriverManager.class);
    private static final ThreadLocal<AndroidDriver> driverThreadLocal = new ThreadLocal<>();

    /**
     * Создаёт AndroidDriver и сохраняет его в ThreadLocal.
     * Автоматически забирает устройство из {@link DevicePool} и создаёт {@link UiAutomator2Options}.
     *
     * @param appiumUrl URL Appium Server
     * @return настроенный AndroidDriver
     */
    public static AndroidDriver createDriver(URL appiumUrl) {
        String deviceName = DevicePool.current();
        UiAutomator2Options options = DeviceOptionsFactory.create(deviceName);
        return createDriver(appiumUrl, options);
    }

    /**
     * Создаёт AndroidDriver и сохраняет его в ThreadLocal.
     *
     * @param appiumUrl URL Appium Server
     * @param options   настроенные UiAutomator2Options
     * @return настроенный AndroidDriver
     */
    public static AndroidDriver createDriver(URL appiumUrl, UiAutomator2Options options) {
        AndroidDriver driver = new AndroidDriver(appiumUrl, options);
        driverThreadLocal.set(driver);
        return driver;
    }

    /**
     * Получает текущий драйвер из ThreadLocal.
     *
     * @return AndroidDriver
     * @throws IllegalStateException если драйвер не инициализирован
     */
    public static AndroidDriver getDriver() {
        AndroidDriver driver = driverThreadLocal.get();
        if (driver == null) {
            throw new IllegalStateException("AndroidDriver not initialized. Call createDriver() first.");
        }
        return driver;
    }

    /**
     * Закрывает драйвер через {@code quit()}, очищает ThreadLocal.
     * <p>
     * Ошибки при завершении логируются и не прерывают тест.
     */
    public static void quitDriver() {
        AndroidDriver driver = driverThreadLocal.get();
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                log.warn("Error quitting driver", e);
            }
        }
        driverThreadLocal.remove();
    }
}
