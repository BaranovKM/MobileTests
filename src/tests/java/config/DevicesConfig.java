package config;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Обёртка для корневого JSON-объекта { "devices": [...] }.
 * <p>
 * Используется Jackson для десериализации devices.json.
 */
public class DevicesConfig {

    private List<DeviceConfig> devices;

    public DevicesConfig() {
    }

    public List<DeviceConfig> getDevices() {
        return devices;
    }

    public void setDevices(List<DeviceConfig> devices) {
        this.devices = devices;
    }
}
