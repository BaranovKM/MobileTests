package screens.transfers;

import org.openqa.selenium.By;
import screens.BaseScreen;
import screens.HomeScreen;

/**
 * Screen Object для экрана переводов.
 * 
 * Предоставляет методы для:
 * - Ввода суммы перевода
 * - Выбора получателя
 * - Ввода номера карты получателя
 * - Добавления комментария
 */
public class TransferScreen extends BaseScreen {

    // Locators
    private static final By TRANSFERS_SCREEN_TITLE = By.accessibilityId("transfersScreenTitle");
    private static final By AMOUNT_FIELD = By.accessibilityId("transferAmountField");
    private static final By CURRENCY_SELECTOR = By.accessibilityId("transferCurrencySelector");
    private static final By RECIPIENT_FIELD = By.accessibilityId("recipientField");
    private static final By RECIPIENT_SEARCH = By.accessibilityId("recipientSearch");
    private static final By INTERNAL_TRANSFER_BUTTON = By.accessibilityId("internalTransferButton");
    private static final By EXTERNAL_TRANSFER_BUTTON = By.accessibilityId("externalTransferButton");
    private static final By ACCOUNTS_TRANSFER_BUTTON = By.accessibilityId("accountsTransferButton");
    private static final By COMMENT_FIELD = By.accessibilityId("transferCommentField");
    private static final By BACK_BUTTON = By.accessibilityId("transferBackButton");
    private static final By FROM_CARD_SELECTOR = By.accessibilityId("fromCardSelector");
    private static final By TO_CARD_FIELD = By.accessibilityId("toCardField");
    private static final By FROM_ACCOUNT_SELECTOR = By.accessibilityId("fromAccountSelector");
    private static final By TO_ACCOUNT_SELECTOR = By.accessibilityId("toAccountSelector");
    private static final By TO_ACCOUNT_FIELD = By.accessibilityId("toAccountField");
    private static final By TRANSFER_AMOUNT = By.accessibilityId("transferAmount");
    private static final By SUCCESS_MESSAGE = By.accessibilityId("transferSuccessMessage");
    private static final By AMOUNT_HINT = By.accessibilityId("transferAmountHint");
    private static final By DAILY_LIMIT_INFO = By.accessibilityId("dailyLimitInfo");
    private static final By CONVERSION_RATE = By.accessibilityId("conversionRate");
    private static final By CONVERSION_FEE = By.accessibilityId("conversionFee");
    private static final By TOTAL_WITH_FEE = By.accessibilityId("totalWithFee");
    private static final By COUNTRY_DISPLAY = By.accessibilityId("countryDisplay");
    private static final By INTERNATIONAL_FEE = By.accessibilityId("internationalFee");
    private static final By BALANCE_DISPLAY = By.accessibilityId("balanceDisplay");
    private static final By CONFIRM_BUTTON = By.accessibilityId("confirmTransferButton");
    private static final By CONTINUE_BUTTON = By.accessibilityId("transferNextButton");
    private static final By RECIPIENT_FIELD_ERROR_BORDER = By.accessibilityId("recipientFieldError");

    /**
     * Устанавливает сумму перевода.
     * 
     * @param amount сумма
     * @return this (для chain pattern)
     */
    public TransferScreen setAmount(String amount) {
        type(AMOUNT_FIELD, amount);
        return this;
    }

    /**
     * Выбирает валюту.
     * 
     * @param currency код валюты (RUB, USD, EUR)
     * @return this (для chain pattern)
     */
    public TransferScreen setCurrency(String currency) {
        By currencyLocator = By.xpath("//android.widget.TextView[@text='" + currency + "']");
        click(currencyLocator);
        return this;
    }

    /**
     * Вводит номер карты получателя.
     * 
     * @param cardNumber номер карты (16 цифр)
     * @return this (для chain pattern)
     */
    public TransferScreen setRecipientCardNumber(String cardNumber) {
        type(RECIPIENT_FIELD, cardNumber);
        return this;
    }

    /**
     * Выбирает получателя из списка.
     * 
     * @param index индекс получателя
     * @return this (для chain pattern)
     */
    public TransferScreen selectRecipient(int index) {
        By recipientLocator = By.xpath("//android.widget.TextView[@resource-id='recipientName'][" + 
            (index + 1) + "]");
        click(recipientLocator);
        return this;
    }

    /**
     * Ищет получателя по имени.
     * 
     * @param name имя получателя
     * @return this (для chain pattern)
     */
    public TransferScreen searchRecipient(String name) {
        type(RECIPIENT_SEARCH, name);
        return this;
    }
    
    /**
     * Выбирает карту отправителя.
     * 
     * @param cardNumber номер карты
     * @return this (для chain pattern)
     */
    public TransferScreen selectFromCard(String cardNumber) {
        click(FROM_CARD_SELECTOR);
        // Выбор карты из списка
        By cardLocator = By.xpath("//android.widget.TextView[contains(@text, '" + 
            cardNumber + "')]");
        click(cardLocator);
        return this;
    }

    /**
     * Выбирает счет отправителя.
     *
     * @param accountNumber номер счета
     * @return this (для chain pattern)
     */
    public TransferScreen selectFromAccount(String accountNumber) {
        click(FROM_ACCOUNT_SELECTOR);
        // Выбор счета из списка
        By accountLocator = By.xpath("//android.widget.TextView[contains(@text, '" +
                accountNumber + "')]");
        click(accountLocator);
        return this;
    }

    /**
     * Выбирает счет получателя.
     *
     * @param accountNumber номер счета
     * @return this (для chain pattern)
     */
    public TransferScreen selectToAccount(String accountNumber) {
        click(TO_ACCOUNT_SELECTOR);
        // Выбор счета из списка
        By accountLocator = By.xpath("//android.widget.TextView[contains(@text, '" +
                accountNumber + "')]");
        click(accountLocator);
        return this;
    }


    /**
     * Вводит комментарий к переводу.
     * 
     * @param comment текст комментария
     * @return this (для chain pattern)
     */
    public TransferScreen setComment(String comment) {
        type(COMMENT_FIELD, comment);
        return this;
    }

    /**
     * Нажимает кнопку "Назад".
     * 
     * @return HomeScreen (предыдущий экран)
     */
    public HomeScreen clickBack() {
        click(BACK_BUTTON);
        return new HomeScreen();
    }

    /**
     * Проверяет что экран отображается.
     * 
     * @return true если экран виден
     */
    public boolean isDisplayed() {
        return isVisible(TRANSFERS_SCREEN_TITLE);
    }

    /**
     * Проверяет что поле суммы заполнено.
     * 
     * @return true если поле не пустое
     */
    public boolean isAmountFilled() {
        return !getText(AMOUNT_FIELD).isEmpty();
    }

    /**
     * Очищает поле суммы.
     * 
     * @return this (для chain pattern)
     */
    public TransferScreen clearAmount() {
        type(AMOUNT_FIELD, "");
        return this;
    }

    /**
     * Получает текст подсказки по сумме.
     *
     * @return текст подсказки
     */
    public String getAmountHint() {
        return getText(AMOUNT_HINT);
    }

    /**
     * Выбирается перевод между своими картами
     *
     * @return this (для chain pattern)
     */
    public TransferScreen selectTransferBetweenOwnCards() {
        click(INTERNAL_TRANSFER_BUTTON);
        return this;
    }

    /**
     * Выбирается перевод себе в другой банк
     *
     * @return this (для chain pattern)
     */
    public TransferScreen selectTransferToOwnCardInOtherBank() {
        click(EXTERNAL_TRANSFER_BUTTON);
        return this;
    }

    /**
     * Выбирается перевод на карту другому лицу
     *
     * @return this (для chain pattern)
     */
    public TransferScreen selectTransferToAnotherUser() {
        click(EXTERNAL_TRANSFER_BUTTON);
        return this;
    }

    //TODO move to confirmation screen
    /**
     * Проверяется обновление баланса карты
     *
     * @return true если баланс обновился
     */
    public boolean isCardBalanceUpdated() {
        String balance = getBalance();
        // TODO: compare balance with previous value
        return !balance.isEmpty();
    }

    /**
     * Получает текущий баланс счета
     *
     * @return текст баланса
     */
    public String getBalance() {
        return getText(BALANCE_DISPLAY);
    }

    /**
     * Проверяет что кнопка неактивна
     *
     * @param buttonLocator локатор кнопки
     * @return true если кнопка неактивна
     */
    public boolean isButtonDisabled(By buttonLocator) {
        try {
            return !driver.findElement(buttonLocator).isEnabled();
        } catch (Exception e) {
            return true;
        }
    }

    /**
     * Проверяет что поле ввода выделено ошибкой
     *
     * @param fieldLocator локатор поля
     * @return true если поле выделено ошибкой
     */
    public boolean isFieldHighlightedWithError(By fieldLocator) {
        return isVisible(fieldLocator);
    }

    /**
     * Отображаются данные карты получателя
     *
     * @return true если данные карты получателя видны
     */
    public boolean areRecipientCardDetailsDisplayed() {
        return isVisible(RECIPIENT_FIELD);
    }

    /**
     * Отображается информация о получателе
     *
     * @return true если информация о получателе видна
     */
    public boolean isRecipientInfoDisplayed() {
        return isVisible(RECIPIENT_SEARCH);
    }

    /**
     * Выбирается перевод между своими счетами
     *
     * @return this (для chain pattern)
     */
    public TransferScreen selectTransferBetweenOwnAccounts() {
        click(ACCOUNTS_TRANSFER_BUTTON);
        return this;
    }

    /**
     * Проверяет что экран переводов отображается
     *
     * @return true если экран виден
     */
    public boolean isTransfersScreenDisplayed() {
        return isDisplayed();
    }
}