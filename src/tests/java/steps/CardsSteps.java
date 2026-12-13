package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;
import screens.cards.CardsScreen;
import screens.cards.details.CardDetailScreen;
import screens.cards.history.CardHistoryScreen;
import utils.AllureHelper;

import static org.junit.jupiter.api.Assertions.fail;

/**
 * Step definitions для работы с картами.
 *
 */
public class CardsSteps {

    private CardsScreen cardsScreen = new CardsScreen();
    private CardDetailScreen cardDetailScreen = new CardDetailScreen();
    private CardHistoryScreen cardHistoryScreen = new CardHistoryScreen();

    // ===== LIST STEPS =====

    @Then("Отображается список всех имеющихся карт")
    public void seeAllCardsList() {
        // TODO: get cardslist from API and compare with UI
        boolean hasCards = cardsScreen.hasCards();
        int count = cardsScreen.getCardsCount();
        AllureHelper.addAttachment("Список карт", "Карт: " + count + ", Есть карты: " + hasCards, "text/plain");
        AllureHelper.addScreenshot("Список карт");
    }

    @Then("Отображается экран карт")
    public void cardsScreenDisplayed() {
        cardsScreen.waitForDisplayed();
        AllureHelper.addScreenshot("Экран карт");
    }

    @When("Переход в рублевую карту")
    public void navigateToRublesCard() {
        // TODO: get card from user config
        cardsScreen.selectCard(0);
        cardDetailScreen.waitUntilLoaded();
    }

    @Then("Отображаются детали карты")
    public void cardDetailsDisplayed() {
        cardDetailScreen.waitForDisplayed();
        // TODO: implement card details assertions
        AllureHelper.addScreenshot("Детали карты");
    }

    @When("Выбирается карта {cardKey}")
    public void selectCard(String cardKey) {
        // TODO: implement select card by cardKey
    }

    @And("Отображается баланс карты")
    public void checkCardBalance() {
        String balance = cardDetailScreen.getBalance();
        // TODO: assert balance
    }

    @And("Отображается текущий баланс для каждой карты")
    public void checkCurrentBalanceForEachCard() {
        // TODO: assert balance
    }

    @Step("Баланс обновлён в реальном времени")
    public void balanceUpdatedInRealtime() {
        AllureHelper.addScreenshot("Обновление баланса");
    }

    // ===== BLOCK/UNBLOCK STEPS =====

    @When("Нажимается кнопка Заблокировать карту")
    public void tapBlockCardButton() {
        cardDetailScreen.clickBlock();
    }

    @And("Подтверждается блокировка карты")
    public void confirmCardLock() {
        //TODO click confirm
    }

    @Then("Отображается сообщение Карта заблокирована")
    public void seeCardBlockedMessage() {
        //TODO assert message
        AllureHelper.addScreenshot("Карта заблокирована");
    }

    @And("Статус карты обновлён на BLOCKED")
    public void cardStatusUpdatedToBlocked() {
        //TODO assert status in UI
    }

    @And("Статус карты в БД обновлён на BLOCKED")
    public void cardDbStatusUpdatedToBlocked() {
        // TODO: реализовать проверку статуса карты в БД
    }

    @When("Нажимается кнопка Разблокировать карту")
    public void tapUnblockCardButton() {
        cardDetailScreen.clickUnlock();
    }

    @And("Подтверждается разблокировка карты")
    public void confirmCardUnlock() {
        //TODO click confirm
    }

    @Then("Отображается сообщение Карта разблокирована")
    public void checkCardUnblockedMessage() {
        //TODO assert message
    }

    @And("Статус карты обновлён на ACTIVE")
    public void cardStatusUpdatedToActive() {
        //TODO assert status in UI
    }

    @And("Статус карты в БД обновлён на ACTIVE")
    public void cardDbStatusUpdatedToActive() {
        // TODO: реализовать проверку статуса карты в БД
        AllureHelper.addScreenshot("Проверка статуса в БД");
    }

    @And("Отображаются кнопки OK и Cancel")
    public void checkOkAndCancelButtons() {
        //TODO assert buttons
    }

    // ===== HISTORY STEPS =====

    @When("Переход в историю операций по карте")
    public void navigateToHistory() {
        cardDetailScreen.clickTransactions();
    }

    @Then("Отображается экран истории операций по карте")
    public void historyScreenDisplayed() {
        cardHistoryScreen.waitUntilLoaded();
        AllureHelper.addScreenshot("Экран истории");
    }

    @And("Отображается список операций")
    public void checkTransactionsList() {
        //TODO assert transactions list by data from DB
        boolean hasTransactions = cardHistoryScreen.hasTransactions();
        int count = cardHistoryScreen.getTransactionsCount();
        AllureHelper.addAttachment("Транзакции", "Кол-во: " + count + ", Есть: " + hasTransactions, "text/plain");
        AllureHelper.addScreenshot("Список транзакций");
    }

    @And("Для каждой операции отображается сумма, описание и дата")
    public void transactionShowsAmountDescriptionAndDate() {
     //TODO assert transactions list by data from DB
        String transactionDetails = cardHistoryScreen.getFirstTransactionDetails();
    }

    @Then("Выбирается первая операция по карте")
    public void selectFirstTransactionInList() {
        cardHistoryScreen.tapFirstTransaction();
    }

    @Then("Отображаются детали операции по карте")
    public void transactionDetailsDisplayed() {
        cardHistoryScreen.waitTransactionDetailsLoaded();
        AllureHelper.addScreenshot("Детали транзакции");

        //TODO add check for :
//        И Отображается категория операции
//        И Отображается дата и время операции
//        И Отображается сумма операции
    }

    @And("Отображается категория операции")
    public void transactionCategoryDisplayed() {
        String category = cardHistoryScreen.getTransactionCategory();
        //TODO add check for category
    }

    @And("Отображается дата и время операции")
    public void transactionDateTimeDisplayed() {
        String dateTime = cardHistoryScreen.getTransactionDateTime();
        //TODO add check for timestamp
    }

    @And("Отображается сумма операции")
    public void transactionAmountDisplayed() {
        String amount = cardHistoryScreen.getTransactionAmount();
        //TODO add check for amount

    }
}
