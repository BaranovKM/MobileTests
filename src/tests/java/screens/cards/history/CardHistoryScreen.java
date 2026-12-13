package screens.cards.history;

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

    public boolean isDisplayed() {
        return isVisible(TRANSACTIONS_LIST);
    }

    public boolean hasTransactions() {
        return getTransactionsCount() > 0;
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
