package runners;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/**
 * JUnit 5 Suite Runner для Cucumber-тестов.
 * 
 * Запускает все Cucumber feature-файлы из src/test/resources/features.
 * 
 * Использование:
 * 1. Все тесты: mvn test
 * 2. Smoke тесты: mvn test -Dcucumber.filter.tags=@smoke
 * 3. Regression тесты: mvn test -Dcucumber.filter.tags=@regression
 * 4. Конкретный tag: mvn test -Dcucumber.filter.tags="@smoke and not @wip"
 * 
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = glue, value = "com.bank.tests,utils,config,steps,screens,api,db")
@ConfigurationParameter(key = plugin, value = {
    "pretty",
    "html:target/cucumber-reports/cucumber.html",
    "json:target/cucumber-reports/cucumber.json",
    "junit:target/cucumber-reports/cucumber-junit.xml",
    "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
})
@ConfigurationParameter(key = monochrome, value = "true")
@ConfigurationParameter(key = targetParallelism, value = "1")
@ConfigurationParameter(key = eventHandlersPkg, value = "listeners")
public class RunCucumberTest { }
