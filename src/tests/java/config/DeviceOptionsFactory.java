package config;

import io.appium.java_client.android.options.UiAutomator2Options;

import java.time.Duration;

/**
 * Фабрика для создания UiAutomator2Options из конфигурации устройства.
 * <p>
 * Каждый вызов создаёт НОВЫЙ экземпляр UiAutomator2Options —
 * метод потокобезопасен и безопасен для параллельного вызова.
 *
 * <h3>Пример использования</h3>
 * <pre>{@code
 * UiAutomator2Options options = DeviceOptionsFactory.create("Samsung Galaxy S23");
 * AndroidDriver driver = AppiumDriverManager.createDriver(appiumUrl, options);
 * }</pre>
 */
public class DeviceOptionsFactory {

    private DeviceOptionsFactory() {
    }

    /**
     * Создаёт новые UiAutomator2Options для указанного устройства.
     *
     * @param deviceName имя устройства из devices.json
     * @return настроенный UiAutomator2Options
     * @throws IllegalArgumentException если устройство не найдено
     */
    public static UiAutomator2Options create(String deviceName) {
        DeviceConfig device = DeviceConfigProvider.getByName(deviceName);

        return new UiAutomator2Options()
                .setDeviceName(device.getName())
                .setUdid(device.getUdid())
                .setPlatformVersion(device.getPlatformVersion())
                .setAppPackage(device.getAppPackage())
                .setAppActivity(device.getAppActivity())
                .setAutoGrantPermissions(device.isAutoGrantPermissions())
                .setDisableWindowAnimations(device.isDisableWindowAnimation())
                .setHideKeyboard(device.isHideKeyboard())
                .setSkipUnlock(device.isSkipUnlock())
                .setNewCommandTimeout(Duration.ofSeconds(device.getNewCommandTimeout()))
                .setAdbExecTimeout(Duration.ofSeconds(device.getAdbExecTimeout()));
    }
}
