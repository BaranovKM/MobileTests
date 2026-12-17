package utils;

import io.qameta.allure.Allure;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * Контекст сценария для передачи данных между шагами Cucumber.
 *
 * Хранит данные в виде Map&lt;String, Object&gt; без объектных обёрток.
 *
 * Потокобезопасность обеспечивается через ThreadLocal:
 * каждый поток получает изолированный экземпляр ScenarioContext.
 *
 * <h3>Жизненный цикл</h3>
 * <ul>
 *   <li>Создание — {@link CucumberHooks} (метод {@code createContext()} в {@code @Before})</li>
 *   <li>Доступ — {@link #current()} из step-классов</li>
 *   <li>Очистка — {@link CucumberHooks} (метод {@code cleanupContext()} в {@code @After})</li>
 * </ul>
 *
 * <h3>Маскировка данных</h3>
 * Чувствительные поля (phone, email, cardNumber, cvv) автоматически маскируются
 * при прикреплении к Allure-отчёту через {@link #attachToAllure(String)}.
 *
 * <h3>Пример использования</h3>
 * <pre>
 * {@code
 * // Step-класс
 * protected final ScenarioContext ctx = ScenarioContext.current();
 *
 * // Сохранение данных
 * ctx.put("authToken", "abc123");
 * ctx.put("responseBody", jsonMap);
 *
 * // Получение данных
 * String token = ctx.get("authToken", String.class);
 * Map<String, Object> body = ctx.get("responseBody", Map.class);
 * }
 * </pre>
 *
 * @see CucumberHooks
 * @see MaskUtil
 * @see AllureHelper
 *
 */
public class ScenarioContext {

    private static final ThreadLocal<ScenarioContext> CURRENT = new ThreadLocal<>();

    private static final Set<String> SENSITIVE_KEYS = Set.of(
            "phone", "email", "cardNumber", "cvv"
    );

    private final Map<String, Object> data = new ConcurrentHashMap<>();

    // ======================== ThreadLocal-доступ ========================

    /**
     * Создаёт новый контекст для текущего потока.
     * Вызывается в @Before hook перед запуском сценария.
     */
    public static void create() {
        CURRENT.set(new ScenarioContext());
    }

    /**
     * Возвращает контекст текущего потока.
     */
    public static ScenarioContext current() {
        return CURRENT.get();
    }

    /**
     * Очищает контекст текущего потока и удаляет из ThreadLocal.
     * Вызывается в @After hook после завершения сценария.
     */
    public static void cleanup() {
        ScenarioContext ctx = CURRENT.get();
        if (ctx != null) {
            ctx.clear();
        }
        CURRENT.remove();
    }

    /**
     * Сохраняет значение по ключу.
     *
     * @param key   ключ
     * @param value значение
     */
    public void put(String key, Object value) {
        if (key == null || key.isEmpty()) {
            throw new IllegalArgumentException("Key must not be null or empty");
        }
        data.put(key, value);
    }

    /**
     * Получает значение по ключу с приведением к указанному типу.
     *
     * @param key   ключ
     * @param type  ожидаемый тип
     * @param <T>   тип данных
     * @return значение, приведённое к типу T
     * @throws IllegalStateException если ключ не найден
     * @throws ClassCastException если тип не совпадает
     */
    @SuppressWarnings("unchecked")
    public <T> T get(String key, Class<T> type) {
        Object value = get(key);
        if (value != null && !type.isInstance(value)) {
            throw new ClassCastException(
                    "Expected type " + type.getSimpleName() +
                            " but got " + value.getClass().getSimpleName() +
                            " for key '" + key + "'"
            );
        }
        return (T) value;
    }

    /**
     * Получает значение по ключу без приведения типа.
     *
     * @param key ключ
     * @return значение или null если ключ не найден
     */
    public Object get(String key) {
        if (!data.containsKey(key)) {
            throw new IllegalStateException(
                    "Key not found in ScenarioContext: '" + key +
                            "'. Available keys: " + data.keySet()
            );
        }
        return data.get(key);
    }

    /**
     * Проверяет наличие ключа в контексте.
     *
     * @param key ключ
     * @return true если ключ существует
     */
    public boolean containsKey(String key) {
        return data.containsKey(key);
    }

    /**
     * Получает все данные контекста.
     *
     * @return карта со всеми данными
     */
    public Map<String, Object> getAll() {
        return new HashMap<>(data);
    }

    /**
     * Удаляет ключ из контекста.
     *
     * @param key ключ
     * @return удалённое значение или null
     */
    public Object remove(String key) {
        return data.remove(key);
    }

    /**
     * Очищает все данные (для явной очистки между шагами).
     */
    public void clear() {
        data.clear();
    }

    /**
     * Прикрепляет данные контекста к Allure с маскировкой чувствительных данных.
     */
    public void attachToAllure(String scenarioName) {
        //TODO refactor and use AllureHelper
        Map<String, Object> safeContext = maskSensitiveData(getAll());

        String json = safeContext.toString();
        Allure.addAttachment(
                "Scenario Context — " + scenarioName,
                "application/json",
                new ByteArrayInputStream(json.getBytes(StandardCharsets.UTF_8))
        );
    }

    /**
     * Маскирует значения ключей, содержащих чувствительные подстроки.
     */
    private Map<String, Object> maskSensitiveData(Map<String, Object> source) {
        //TODO refactor and use MaskUtil
        return source.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> {
                            String key = entry.getKey().toLowerCase();
                            boolean isSensitive = SENSITIVE_KEYS.stream()
                                    .anyMatch(key::contains);
                            if (isSensitive) {
                                return "***MASKED***";
                            }
                            return entry.getValue() != null ? entry.getValue() : "null";
                        }
                ));
    }
}
