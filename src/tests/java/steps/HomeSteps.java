package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;
import screens.cards.CardsScreen;
import screens.cards.details.CardDetailScreen;
import utils.AllureHelper;

/**
 * Step definitions для навигации с главного экрана
 */
public class HomeSteps extends BaseSteps {

    private CardsScreen cardsScreen = new CardsScreen();

    @When("Переход на экран карт")
    public void navigateToCardsScreen() {
        homeScreen.clickCards();
        cardsScreen.waitUntilLoaded();
        AllureHelper.addScreenshot("Экран карт");
    }
}
