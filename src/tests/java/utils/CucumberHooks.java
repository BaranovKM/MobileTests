package utils;

import config.DeviceOptionsFactory;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URL;


/**
 * Cucumber hooks для управления жизненным циклом тестов.
 *
 * <h3>Жизненный цикл</h3>
 * <ul>
 *   <li>{@link #beforeScenario(Scenario)} — забирает устройство из {@link DevicePool},
 *       создаёт {@link AndroidDriver} и {@link ScenarioContext}</li>
 *   <li>{@link #afterScenario(Scenario)} — возвращает устройство в {@link DevicePool},
 *       аттачит данные при падении и очищает контекст</li>
 * </ul>
 *
 * <h3>Порядок выполнения</h3>
 * {@code @BeforeOrder(0)} и {@code @AfterOrder(0)} гарантируют, что эти hooks выполняются
 * первыми, до любых пользовательских hooks.
 *
 * @see DevicePool
 * @see ScenarioContext
 * @see AllureHelper
 *
 */
public class CucumberHooks {

    private static final Logger log = LoggerFactory.getLogger(CucumberHooks.class);

    /**
     * Вызывается перед каждым сценарием Cucumber.
     * Забирает устройство из пула, создаёт драйвер и контекст.
     */
    @Before(order = 0)
    public void beforeScenario(Scenario scenario) {
        String deviceName = DevicePool.acquire();
        log.info("Scenario '{}' running on device: {}", scenario.getName(), deviceName);

        try {
            URL appiumUrl = new URL(System.getProperty("appium.host", "http://localhost:4723"));
            UiAutomator2Options options = DeviceOptionsFactory.create(deviceName);
            AppiumDriverManager.createDriver(appiumUrl, options);
            ScenarioContext.create();
        } catch (Exception e) {
            DevicePool.release();
            throw new RuntimeException("Failed to initialize driver for device: " + deviceName, e);
        }

        scenario.log("Starting scenario: " + scenario.getName() + " on device: " + deviceName);
    }

    /**
     * Вызывается после каждого сценария Cucumber.
     * <p>
     * Прикрепляет данные к Allure при падении, возвращает устройство в пул
     * и очищает контекст.
     * Вызывается ПОСЛЕ всех пользовательских hooks ({@code order = 0} — последний).
     */
    @After(order = 0)
    public void afterScenario(Scenario scenario) {
        ScenarioContext ctx = ScenarioContext.current();
        if (ctx == null) {
            log.warn("ScenarioContext is null for scenario '{}'. Before hook may have failed.", scenario.getName());
        }
        if (scenario.isFailed() && ctx != null) {
            ctx.attachToAllure(scenario.getName());
            //TODO refactoring and use AllureHelper
            Allure.addAttachment(
                    "Scenario failed — " + scenario.getName(),
                    "text/plain", "Scenario failed: " + scenario.getName()
            );
        }
        ScenarioContext.cleanup();
        AppiumDriverManager.quitDriver();
        DevicePool.release();
    }
}
