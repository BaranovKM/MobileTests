package screens.cards.details;

import org.junit.jupiter.api.Assertions;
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
    private static final By CONFIRM_BUTTON = By.accessibilityId("confirmButton");
    private static final By CANCEL_BUTTON = By.accessibilityId("cancelButton");
    private static final By TOP_UP_BUTTON = By.accessibilityId("cardTopUpButton");
    private static final By TRANSFER_BUTTON = By.accessibilityId("cardTransferButton");
    private static final By CARD_PAYMENT_SYSTEM = By.accessibilityId("cardPaymentSystem");
    private static final By CARD_MESSAGE = By.accessibilityId("cardMessage");

    public String getCardNumber() {
        return getText(CARD_NUMBER_MASKED);
    }

    public String getLast4Digits() {
        String fullMasked = getText(CARD_NUMBER_MASKED);
        return fullMasked.substring(fullMasked.length() - 4);
    }

    public String getPaymentSystem() {
        return getText(CARD_PAYMENT_SYSTEM);
    }

    public boolean isTopUpButtonVisible() {
        return isVisible(TOP_UP_BUTTON);
    }

    public boolean isTransferButtonVisible() {
        return isVisible(TRANSFER_BUTTON);
    }

    public boolean isBlockButtonVisible() {
        return isVisible(BLOCK_BUTTON);
    }

    public boolean isUnblockButtonVisible() {
        return isVisible(UNBLOCK_BUTTON);
    }

    public boolean isTransactionsButtonVisible() {
        return isVisible(TRANSACTIONS_BUTTON);
    }

    public boolean hasBalance(String expectedBalance) {
        return getText(CARD_BALANCE).contains(expectedBalance);
    }

    public boolean hasLast4Digits(String expectedLast4) {
        return getLast4Digits().endsWith(expectedLast4);
    }

    public boolean hasPaymentSystem(String expectedPaymentSystem) {
        return getPaymentSystem().equalsIgnoreCase(expectedPaymentSystem);
    }

    public void assertBalance(String expectedBalance) {
        String actualBalance = getBalance();
        Assertions.assertTrue(actualBalance.contains(expectedBalance),
            "Ожидался баланс " + expectedBalance + ", но получено: " + actualBalance);
    }

    public void assertLast4Digits(String expectedLast4) {
        String actualLast4 = getLast4Digits();
        Assertions.assertEquals(expectedLast4, actualLast4,
            "Ожидались последние 4 цифры: " + expectedLast4 + ", но получено: " + actualLast4);
    }

    public void assertPaymentSystem(String expectedPaymentSystem) {
        String actualPaymentSystem = getPaymentSystem();
        Assertions.assertTrue(actualPaymentSystem.equalsIgnoreCase(expectedPaymentSystem),
            "Ожидалась платёжная система: " + expectedPaymentSystem + ", но получено: " + actualPaymentSystem);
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

    public CardDetailScreen clickConfirm() {
        click(CONFIRM_BUTTON);
        return this;
    }

    public CardDetailScreen clickCancel() {
        click(CANCEL_BUTTON);
        return this;
    }

    public boolean isDisplayed() {
        return isVisible(CARD_NUMBER_MASKED);
    }

    public String getCardMessage() {
        return getText(CARD_MESSAGE);
    }

    // ===== CHECKS =====

    public void checkBalance() {
        String balance = getBalance();
        //TODO: get balance from DB and compare with balance on screen
        Assertions.assertNotNull(balance, "Баланс карты не должен быть пустым");
    }

    public void checkLast4Digits() {
        String last4 = getLast4Digits();
        Assertions.assertNotNull(last4, "Последние 4 цифры номера карты не должны быть пустыми");
        Assertions.assertEquals(4, last4.length(), "Последние 4 цифры должны содержать ровно 4 символа");
        //TODO: add check by pattern '**3456'
    }

    public void checkPaymentSystem() {
        String paymentSystem = getPaymentSystem();
        Assertions.assertNotNull(paymentSystem, "Платёжная система карты не должна быть пустой");
        //TODO: add check by pattern 'MIR/VISA/MasterCard/Maestro/UNIONPAY'
    }

    public void checkCardHolder() {
        String holder = getCardHolder();
        Assertions.assertNotNull(holder, "Имя держателя карты не должно быть пустым");
        //TODO: get name from config and compare with UI
    }

    public void checkTopUpButton() {
        Assertions.assertTrue(isTopUpButtonVisible(), "Кнопка \"Пополнить\" должна быть видима");
    }

    public void checkTransferButton() {
        Assertions.assertTrue(isTransferButtonVisible(), "Кнопка \"Перевести\" должна быть видима");
    }

    public void checkBlockButton() {
        Assertions.assertTrue(isBlockButtonVisible(), "Кнопка \"Заблокировать\" должна быть видима");
    }

    public void checkTransactionsButton() {
        Assertions.assertTrue(isTransactionsButtonVisible(), "Кнопка \"История\" должна быть видима");
    }

    public void checkCardMessage(String expectedMessage) {
        String actualMessage = getCardMessage();
        Assertions.assertTrue(actualMessage.contains(expectedMessage),
            "Ожидалось сообщение \"" + expectedMessage + "\", но получено: \"" + actualMessage + "\"");
    }

    public void checkCardStatus(String expectedStatus) {
        String actualStatus = getStatus();
        Assertions.assertTrue(actualStatus.equalsIgnoreCase(expectedStatus),
            "Ожидался статус \"" + expectedStatus + "\", но получено: \"" + actualStatus + "\"");
    }
}
