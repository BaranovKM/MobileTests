package steps;

import config.AppiumDriverManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import screens.HomeScreen;
import screens.auth.LoginScreen;
import utils.AllureHelper;
import utils.ScenarioContext;

public class BaseSteps {

    protected final ScenarioContext scenarioContext = ScenarioContext.current();//for call from other steps
    protected HomeScreen homeScreen = new HomeScreen();
    protected LoginScreen loginScreen = new LoginScreen();

    @Then("Отображается главный экран")
    public void shouldSeeHomeScreen() {
        //TODO implement wait
        homeScreen.waitForDisplayed();
        AllureHelper.addScreenshot("Главный экран");
    }

    @Then("Отображается сообщение об ошибке : (.*)")
    public void shouldSeeErrorMessage(String errorMessage) {
        homeScreen.assertTextOnScreen(errorMessage);
    }

    @Then("Нажимается кнопка Назад")
    public void clickBackButton() {
        homeScreen.clickBack();
    }

    @Then("Нажимается системная кнопку Назад")
    public void pressSystemBack() {
        //TODO fix import
        AppiumDriverManager.getDriver().pressKey(AndroidKey.BACK);
    }

    @And("Нажимается кнопка Продолжить")
    public void clickContinue() {
        homeScreen.clickContinue();
    }

    @And("Ожидание (\\d+) секунд")
    public void waitForSeconds(int seconds) {
        homeScreen.waitForSeconds(seconds);
    }

    @And("Ожидание (\\d+) минут")
    public void waitForMinutes(int minutes) {
        homeScreen.waitForSeconds(minutes * 60);
    }

    @And("Отображается кнопка На главный экран")
    public void homeButtonVisible() {
        boolean visible = homeScreen.isHomeButtonVisible();
    }

    @And("Нажимается кнопка На главный экран")
    public void clickHomeButton() {
        homeScreen.clickHomeButton();
    }
}
