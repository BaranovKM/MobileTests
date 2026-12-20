package config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Поставщик конфигурации устройств.
 * <p>
 * Загружает devices.json из classpath при первом обращении к классу.
 * Данные immutable после загрузки — безопасно для параллельного доступа.
 *
 * <h3>Пример использования</h3>
 * <pre>{@code
 * DeviceConfig device = DeviceConfigProvider.getByName("Samsung Galaxy S23");
 * List<DeviceConfig> all = DeviceConfigProvider.getAll();
 * }</pre>
 */
public class DeviceConfigProvider {

    private static final Logger log = LoggerFactory.getLogger(DeviceConfigProvider.class);
    private static final String DEVICES_FILE_PATH = "devices.json";

    private static final List<DeviceConfig> devices;

    static {
        try (InputStream is = DeviceConfigProvider.class
                .getClassLoader()
                .getResourceAsStream(DEVICES_FILE_PATH)) {
            if (is == null) {
                throw new IllegalStateException("Device config file not found on classpath: " + DEVICES_FILE_PATH);
            }
            ObjectMapper mapper = new ObjectMapper();
            DevicesConfig wrapper = mapper.readValue(is, DevicesConfig.class);
            devices = Collections.unmodifiableList(wrapper.getDevices());
            log.info("Loaded {} device(s) from {}", devices.size(), DEVICES_FILE_PATH);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load device config from " + DEVICES_FILE_PATH, e);
        }
    }

    private DeviceConfigProvider() {
    }

    /**
     * Возвращает список всех загруженных устройств.
     */
    public static List<DeviceConfig> getAll() {
        return devices;
    }

    /**
     * Возвращает устройство по имени.
     *
     * @param name имя устройства
     * @DeviceConfig найденное устройство
     * @throws IllegalArgumentException если устройство не найдено
     */
    public static DeviceConfig getByName(String name) {
        return devices.stream()
                .filter(d -> d.getName().equals(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Device not found: " + name + ". Available: " + availableNames()));
    }

    public static DeviceConfig getByUdid(String udid) {
        return devices.stream()
                .filter(d -> d.getUdid().equals(udid))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Device not found by udid: " + udid));
    }

    private static String availableNames() {
        return devices.stream()
                .map(DeviceConfig::getName)
                .collect(Collectors.joining(", "));
    }
}
