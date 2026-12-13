package screens.cards.details;

import org.openqa.selenium.By;
import screens.BaseScreen;
import screens.cards.settings.CardSettingsScreen;
import screens.cards.history.CardHistoryScreen;

/**
 * Screen Object для деталей карты.
 * 
 * Предоставляет методы для:
 * - Отображения полной информации о карте
 * - Просмотра номера и баланса
 * - Перехода к настройкам и истории
 *
 */
public class CardDetailScreen extends BaseScreen {

    // Locators
    private static final By CARD_NUMBER_FULL = By.accessibilityId("cardNumberFull");
    private static final By CARD_NUMBER_MASKED = By.accessibilityId("cardNumberMasked");
    private static final By CARD_HOLDER = By.accessibilityId("cardHolder");
    private static final By CARD_EXPIRY = By.accessibilityId("cardExpiry");
    private static final By CARD_BALANCE = By.accessibilityId("cardBalance");
    private static final By CARD_STATUS = By.accessibilityId("cardStatus");
    private static final By CARD_TYPE_ICON = By.accessibilityId("cardTypeIcon");
    private static final By BACK_BUTTON = By.accessibilityId("cardBackButton");
    private static final By SETTINGS_BUTTON = By.accessibilityId("cardSettingsButton");
    private static final By TRANSACTIONS_BUTTON = By.accessibilityId("cardTransactionsButton");
    private static final By BLOCK_BUTTON = By.accessibilityId("cardLockButton");
    private static final By UNBLOCK_BUTTON = By.accessibilityId("cardUnlockButton");

    public String getCardNumber() {
        return getText(CARD_NUMBER_MASKED);
    }

    public String getCardHolder() {
        return getText(CARD_HOLDER);
    }

    public String getExpiryDate() {
        return getText(CARD_EXPIRY);
    }

    public String getBalance() {
        return getText(CARD_BALANCE);
    }

    public String getStatus() {
        return getText(CARD_STATUS);
    }

    public CardSettingsScreen clickSettings() {
        click(SETTINGS_BUTTON);
        return new CardSettingsScreen();
    }

    public CardHistoryScreen clickTransactions() {
        click(TRANSACTIONS_BUTTON);
        return new CardHistoryScreen();
    }

    public CardDetailScreen clickBlock() {
        click(BLOCK_BUTTON);
        return this;
    }

    public CardDetailScreen clickUnlock() {
        click(UNBLOCK_BUTTON);
        return this;
    }

    public boolean isDisplayed() {
        return isVisible(CARD_NUMBER_MASKED);
    }

    /**
     * Проверяет что баланс соответствует ожидаемому.
     * 
     * @param expectedBalance ожидаемый баланс
     * @return true если баланс совпадает
     */
    public boolean hasBalance(String expectedBalance) {
        return getText(CARD_BALANCE).contains(expectedBalance);
    }
}
