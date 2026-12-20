package utils;

import config.DeviceConfig;
import config.DeviceConfigProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.stream.Collectors;

/**
 * Пул устройств для параллельного запуска тестов.
 * <p>
 * Обеспечивает автоматическое распределение устройств между потоками:
 * - Каждый поток забирает устройство из очереди перед запуском сценария
 * - Возвращает устройство обратно после завершения сценария
 * - ThreadLocal гарантирует, что каждый поток знает своё устройство
 *
 * <h3>Пример использования</h3>
 * <pre>{@code
 * // В @Before hook
 * String deviceName = DevicePool.acquire();
 *
 * // В @After hook
 * DevicePool.release();
 * }</pre>
 */
public class DevicePool {

    private static final Logger log = LoggerFactory.getLogger(DevicePool.class);

    private static final BlockingQueue<String> DEVICE_QUEUE;
    private static final ThreadLocal<String> currentDevice = new ThreadLocal<>();

    static {
        Set<String> uniqueDevices = DeviceConfigProvider.getAll().stream()
                .map(DeviceConfig::getName)
                .distinct()
                .collect(Collectors.toCollection(java.util.LinkedHashSet::new));

        if (uniqueDevices.isEmpty()) {
            throw new IllegalStateException("No devices configured in devices.json");
        }

        DEVICE_QUEUE = new LinkedBlockingQueue<>(uniqueDevices.size());
        DEVICE_QUEUE.addAll(uniqueDevices);
        log.info("DevicePool initialized with {} device(s): {}",
                DEVICE_QUEUE.size(), String.join(", ", DEVICE_QUEUE));
    }

    private DevicePool() {
    }

    /**
     * Забирает устройство из очереди для текущего потока.
     * <p>
     * Вызывается в @Before hook перед инициализацией драйвера.
     * Если все устройства заняты — поток блокируется до освобождения.
     *
     * @return имя устройства
     */
    public static String acquire() throws InterruptedException {
        String deviceName = DEVICE_QUEUE.take();
        currentDevice.set(deviceName);
        log.info("Thread '{}' acquired device: {}", Thread.currentThread().getName(), deviceName);
        return deviceName;
    }

    /**
     * Возвращает устройство в очередь после завершения сценария.
     * <p>
     * Вызывается в @After hook после завершения сценария.
     */
    public static void release() {
        String deviceName = currentDevice.get();
        if (deviceName != null) {
            DEVICE_QUEUE.offer(deviceName);
            log.info("Thread '{}' released device: {}", Thread.currentThread().getName(), deviceName);
        }
        currentDevice.remove();
    }

    /**
     * Возвращает имя устройства текущего потока.
     * <p>
     * Используется для логов, Allure-отчётов и отладки.
     *
     * @return имя устройства или null если устройство ещё не назначено
     */
    public static String current() {
        return currentDevice.get();
    }
}
