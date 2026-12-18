package utils;

import config.AppiumDriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;


/**
 * Cucumber hooks для управления жизненным циклом тестов.
 *
 * <h3>Жизненный цикл</h3>
 * <ul>
 *   <li>{@link #beforeScenario(Scenario)} — создаёт {@link ScenarioContext} и логирует начало</li>
 *   <li>{@link #afterScenario(Scenario)} — аттачит данные при падении и очищает контекст</li>
 * </ul>
 *
 * <h3>Порядок выполнения</h3>
 * {@code @BeforeOrder(0)} и {@code @AfterOrder(0)} гарантируют, что эти hooks выполняются
 * первыми, до любых пользовательских hooks.
 *
 * @see ScenarioContext
 * @see AllureHelper
 *
 */
public class CucumberHooks {

    /**
     * Вызывается перед каждым сценарием Cucumber.
     * Создаёт новый {@link ScenarioContext} и логирует начало выполнения.
     */
    @Before(order = 0)
    public void beforeScenario(Scenario scenario) {
        AppiumDriverManager.createDriver();
        ScenarioContext.create();
        scenario.log("Starting scenario: " + scenario.getName());
    }

    /**
     * Вызывается после каждого сценария Cucumber.
     * <p>
     * Прикрепляет данные к Allure при падении и очищает контекст.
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
        AppiumDriverManager.clear();
    }
}
