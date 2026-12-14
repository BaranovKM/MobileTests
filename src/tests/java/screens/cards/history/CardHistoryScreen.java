package screens.cards.history;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import screens.BaseScreen;
import screens.cards.CardsScreen;

/**
 * Screen Object для истории операций карты.
 * 
 * Предоставляет методы для:
 * - Отображения списка транзакций
 * - Фильтрации по дате, типу, сумме
 * - Просмотра деталей транзакции
 * 
 */
public class CardHistoryScreen extends BaseScreen {

    // Locators
    private static final By TRANSACTIONS_LIST = By.accessibilityId("transactionsList");
    private static final By TRANSACTION_ITEM = By.accessibilityId("transactionItem");
    private static final By FILTER_BUTTON = By.accessibilityId("filterButton");
    private static final By SEARCH_BUTTON = By.accessibilityId("searchButton");
    private static final By BACK_BUTTON = By.accessibilityId("historyBackButton");
    private static final By EXPORT_BUTTON = By.accessibilityId("exportButton");
    private static final By TRANSACTION_AMOUNT = By.accessibilityId("transactionAmount");
    private static final By TRANSACTION_MERCHANT = By.accessibilityId("transactionMerchant");
    private static final By TRANSACTION_DATE = By.accessibilityId("transactionDate");
    private static final By TRANSACTION_CATEGORY = By.accessibilityId("transactionCategory");
    private static final By TRANSACTION_TIME = By.accessibilityId("transactionTime");

    public int getTransactionsCount() {
        return driver.findElements(TRANSACTION_ITEM).size();
    }

    public TransactionFilterScreen clickFilter() {
        click(FILTER_BUTTON);
        return new TransactionFilterScreen();
    }

    public TransactionSearchScreen clickSearch() {
        click(SEARCH_BUTTON);
        return new TransactionSearchScreen();
    }


    public String getTransactionAmount() {
        return getText(TRANSACTION_AMOUNT);
    }

    public String getTransactionDate() {
        return getText(TRANSACTION_DATE);
    }

    public String getTransactionCategory() {
        return getText(TRANSACTION_CATEGORY);
    }

    public String getTransactionTime() {
        return getText(TRANSACTION_TIME);
    }

    public boolean isDisplayed() {
        return isVisible(TRANSACTIONS_LIST);
    }

    public boolean hasTransactions() {
        return getTransactionsCount() > 0;
    }

    public void tapFirstTransaction() {
        click(TRANSACTION_ITEM);
    }

    public void waitTransactionDetailsLoaded() {
        waitForVisible(TRANSACTION_AMOUNT);
    }

    public void checkTransactionCategory() {
        String category = getTransactionCategory();
        Assertions.assertNotNull(category, "Категория операции не должна быть пустой");
        //TODO get category from config and check it
    }

    public void checkTransactionDateTime() {
        String date = getTransactionDate();
        String time = getTransactionTime();
        Assertions.assertNotNull(date, "Дата операции не должна быть пустой");
        Assertions.assertNotNull(time, "Время операции не должно быть пустым");
        //TODO get date and time from config and check it
    }

    public void checkTransactionAmount() {
        String amount = getTransactionAmount();
        Assertions.assertNotNull(amount, "Сумма операции не должна быть пустой");
        //TODO get amount from config and check it
    }

    /**
     * Свайпает вниз для обновления (pull-to-refresh).
     *
     * @return this (для chain pattern)
     */
    public CardHistoryScreen pullToRefresh() {
        swipeDown();
        return this;
    }
}
