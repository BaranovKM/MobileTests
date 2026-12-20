package config;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Конфигурация одного устройства для запуска тестов.
 * <p>
 * Маппинг JSON-объекта из devices.json на Java-класс.
 * Данные immutable после загрузки — безопасно для параллельного доступа.
 */
public class DeviceConfig {

    private String name;
    private String udid;
    private String platformVersion;
    private String appPackage;
    private String appActivity;
    private boolean autoGrantPermissions;
    private boolean disableWindowAnimation;
    private boolean hideKeyboard;
    private boolean skipUnlock;
    private int newCommandTimeout;
    private int adbExecTimeout;

    public DeviceConfig() {
    }

    public String getName() {
        return name;
    }

    public String getUdid() {
        return udid;
    }

    public String getPlatformVersion() {
        return platformVersion;
    }

    public String getAppPackage() {
        return appPackage;
    }

    public String getAppActivity() {
        return appActivity;
    }

    public boolean isAutoGrantPermissions() {
        return autoGrantPermissions;
    }

    public boolean isDisableWindowAnimation() {
        return disableWindowAnimation;
    }

    public boolean isHideKeyboard() {
        return hideKeyboard;
    }

    public boolean isSkipUnlock() {
        return skipUnlock;
    }

    public int getNewCommandTimeout() {
        return newCommandTimeout;
    }

    public int getAdbExecTimeout() {
        return adbExecTimeout;
    }
}
