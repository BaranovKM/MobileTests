package screens.cards;

import org.openqa.selenium.By;
import screens.BaseScreen;
import screens.cards.details.CardDetailScreen;
import screens.cards.settings.CardSettingsScreen;
import screens.cards.history.CardHistoryScreen;

/**
 * Screen Object для экрана списка карт.
 * 
 * Предоставляет методы для:
 * - Отображения списка карт
 * - Выбора карты
 * - Перехода к деталям карты
 * - Блокировки/разблокировки карт
 * - Просмотра лимитов
 *
 */
public class CardsScreen extends BaseScreen {

    // Locators
    private static final By CARDS_LIST = By.accessibilityId("cardsList");
    private static final By CARD_ITEM = By.accessibilityId("cardItem");
    private static final By CARD_NUMBER_MASKED = By.accessibilityId("cardNumberMasked");
    private static final By CARD_BALANCE = By.accessibilityId("cardBalance");
    private static final By CARD_STATUS = By.accessibilityId("cardStatus");
    private static final By ADD_CARD_BUTTON = By.accessibilityId("addCardButton");
    private static final By EMPTY_LIST_MESSAGE = By.accessibilityId("emptyListMessage");
    private static final By CARD_SETTINGS_BUTTON = By.accessibilityId("cardSettingsButton");
    private static final By CARD_BLOCK_BUTTON = By.accessibilityId("cardLockButton");
    private static final By CARD_TRANSACTIONS_BUTTON = By.accessibilityId("cardTransactionsButton");
    private static final By CARD_LIMITS_BUTTON = By.accessibilityId("cardLimitsButton");

    public int getCardsCount() {
        return driver.findElements(CARD_ITEM).size();
    }

    public boolean hasCards() {
        return getCardsCount() > 0;
    }

    public boolean isEmptyListDisplayed() {
        return isVisible(EMPTY_LIST_MESSAGE);
    }

    public CardDetailScreen selectCard(int index) {
        java.util.List<MobileElement> cards = driver.findElements(CARD_ITEM);
        if (index >= cards.size()) {
            throw new IllegalArgumentException("Card index out of range: " + index);
        }
        cards.get(index).click();
        return new CardDetailScreen();
    }

    public CardDetailScreen selectCardByMaskedNumber(String maskedNumber) {
        java.util.List<MobileElement> cards = driver.findElements(CARD_ITEM);
        for (MobileElement card : cards) {
            String cardMaskedNumber = card.findElement(CARD_NUMBER_MASKED).getText();
            if (cardMaskedNumber.endsWith(maskedNumber)) {
                card.click();
                return new CardDetailScreen();
            }
        }
        throw new IllegalArgumentException("Card with number ending in " + maskedNumber + " not found");
    }

    public CardSettingsScreen clickCardSettings() {
        click(CARD_SETTINGS_BUTTON);
        return new CardSettingsScreen();
    }

    public CardDetailScreen clickBlockCard() {
        click(CARD_BLOCK_BUTTON);
        return new CardDetailScreen();
    }

    public CardHistoryScreen clickTransactions() {
        click(CARD_TRANSACTIONS_BUTTON);
        return new CardHistoryScreen();
    }

    public boolean isDisplayed() {
        return isVisible(CARDS_LIST);
    }

    /**
     * Проверяет что карта имеет статус ACTIVE.
     * 
     * @param index индекс карты
     * @return true если статус активен
     */
    public boolean isCardActive(int index) {
        java.util.List<MobileElement> statuses = driver.findElements(CARD_STATUS);
        if (index >= statuses.size()) {
            return false;
        }
        return statuses.get(index).getText().contains("ACTIVE") ||
               statuses.get(index).getText().contains("Активна");
    }
}
