package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import screens.cards.CardsScreen;
import screens.cards.details.CardDetailScreen;
import screens.cards.history.CardHistoryScreen;
import utils.AllureHelper;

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
        cardsScreen.selectCard(0);
        cardDetailScreen.waitUntilLoaded();
    }

    @Then("Отображаются детали карты")
    public void cardDetailsDisplayed() {
        cardDetailScreen.waitForDisplayed();
        cardDetailScreen.checkBalance();
        cardDetailScreen.checkLast4Digits();
        cardDetailScreen.checkPaymentSystem();
        cardDetailScreen.checkCardHolder();
        cardDetailScreen.checkTopUpButton();
        cardDetailScreen.checkTransferButton();
        cardDetailScreen.checkBlockButton();
        cardDetailScreen.checkTransactionsButton();
        AllureHelper.addScreenshot("Детали карты");
    }

    @When("Выбирается карта {cardKey}")
    public void selectCard(String cardKey) {
        cardsScreen.selectCardByMaskedNumber(cardKey);
        cardDetailScreen.waitUntilLoaded();
    }

    // ===== BLOCK/UNBLOCK STEPS =====

    @When("Нажимается кнопка Заблокировать карту")
    public void tapBlockCardButton() {
        cardDetailScreen.clickBlock();
    }

    @And("Подтверждается блокировка карты")
    public void confirmCardLock() {
        cardDetailScreen.clickConfirm();
        //TODO add confirmation with OTP code
    }

    @Then("Отображается сообщение Карта заблокирована")
    public void checkCardBlockedMessage() {
        cardDetailScreen.checkCardMessage("Карта заблокирована");
    }

    @And("Статус карты обновлён на BLOCKED")
    public void cardStatusUpdatedToBlocked() {
        cardDetailScreen.checkCardStatus("BLOCKED");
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
        cardDetailScreen.clickConfirm();
        //TODO add confirmation with OTP code
    }

    @Then("Отображается сообщение Карта разблокирована")
    public void checkCardUnblockedMessage() {
        cardDetailScreen.checkCardMessage("Карта разблокирована");
    }

    @And("Статус карты обновлён на ACTIVE")
    public void cardStatusUpdatedToActive() {
        cardDetailScreen.checkCardStatus("ACTIVE");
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
        cardHistoryScreen.tapFirstTransaction();
        cardHistoryScreen.checkTransactionCategory();
        cardHistoryScreen.checkTransactionDateTime();
        cardHistoryScreen.checkTransactionAmount();
        AllureHelper.addScreenshot("Детали транзакции");
    }

    @And("Отображается категория операции")
    public void transactionCategoryDisplayed() {
        cardHistoryScreen.checkTransactionCategory();
    }

    @And("Отображается дата и время операции")
    public void transactionDateTimeDisplayed() {
        cardHistoryScreen.checkTransactionDateTime();
    }

    @And("Отображается сумма операции")
    public void transactionAmountDisplayed() {
        cardHistoryScreen.checkTransactionAmount();
    }
}
