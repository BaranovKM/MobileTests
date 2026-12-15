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

    // ===== NAVIGATION STEPS =====
    @When("Переход на экран карт")
    public void navigateToCardsScreen() {
        homeScreen.clickCards()
                .waitUntilLoaded();
    }


    @When("Переход на экран переводов")
    public void navigateToTransfersScreen() {
        homeScreen.navigateToTransfersScreen()
                .waitUntilLoaded();
    }

}
