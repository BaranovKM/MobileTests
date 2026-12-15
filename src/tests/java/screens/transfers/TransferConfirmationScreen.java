package screens.transfers;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import screens.BaseScreen;
import screens.HomeScreen;

/**
 * Screen Object для подтверждения перевода.
 * 
 * Предоставляет методы для:
 * - Просмотра деталей перевода
 * - Подтверждения перевода
 * - Отмены перевода
 * - Ввода SMS-кода (для сумм > 50 000)
 * 
 * @author MobileTests Team
 * @version 1.0
 */
public class TransferConfirmationScreen extends BaseScreen {

    // Locators
    private static final By TRANSFER_CONFIRMATION_TITLE = By.accessibilityId("transferConfirmationTitle");
    private static final By SENDER_CARD = By.accessibilityId("senderCard");
    private static final By RECIPIENT_BANK = By.accessibilityId("recipientBank");
    private static final By CONFIRM_BUTTON = By.accessibilityId("confirmTransferButton");
    private static final By CANCEL_BUTTON = By.accessibilityId("cancelTransferButton");
    private static final By RECIPIENT_NAME = By.accessibilityId("recipientName");
    private static final By RECIPIENT_CARD = By.accessibilityId("recipientCard");
    private static final By TRANSFER_AMOUNT = By.accessibilityId("transferAmount");
    private static final By TRANSFER_FEE = By.accessibilityId("transferFee");
    private static final By COMMISSION = By.accessibilityId("transferCommission");
    private static final By DATE_TIME = By.accessibilityId("transferDateTime");
    private static final By COMMENT = By.accessibilityId("transferComment");
    private static final By SMS_CODE_FIELD = By.accessibilityId("smsCodeField");
    private static final By SMS_SEND_BUTTON = By.accessibilityId("sendSmsButton");
    private static final By SUCCESS_MESSAGE = By.accessibilityId("transferSuccessMessage");

    /**
     * Подтверждает перевод.
     * 
     * @return HomeScreen (если успешно) или PinCodeScreen (если требуется PIN)
     */
    //TODO replace homescreen and update javadoc
    public HomeScreen clickConfirm() {
        click(CONFIRM_BUTTON);
        // Проверка что требуется SMS или PIN
        if (isVisible(SMS_CODE_FIELD)) {
            //TODO add otp-code entering
        }
        return new HomeScreen();
    }

    /**
     * Отменяет перевод.
     * 
     * @return TransferScreen (предыдущий экран)
     */
    public TransferScreen clickCancel() {
        click(CANCEL_BUTTON);
        return new TransferScreen();
    }

    /**
     * Получает имя получателя.
     * 
     * @return имя получателя
     */
    public String getRecipientName() {
        return getText(RECIPIENT_NAME);
    }

    /**
     * Получает номер карты получателя.
     * 
     * @return masked номер карты
     */
    public String getRecipientCard() {
        return getText(RECIPIENT_CARD);
    }

    /**
     * Получает сумму перевода.
     * 
     * @return текст суммы
     */
    public String getTransferAmount() {
        return getText(TRANSFER_AMOUNT);
    }

    /**
     * Получает комиссию.
     * 
     * @return текст комиссии
     */
    public String getCommission() {
        return getText(COMMISSION);
    }

    /**
     * Получает дату и время выполнения.
     * 
     * @return текст даты и времени
     */
    public String getDateTime() {
        return getText(DATE_TIME);
    }

    /**
     * Получает комментарий.
     * 
     * @return текст комментария
     */
    public String getComment() {
        return getText(COMMENT);
    }

    /**
     * Проверяет что показана комиссия.
     * 
     * @return true если комиссия видна
     */
    public boolean isCommissionVisible() {
        return isVisible(COMMISSION);
    }

    /**
     * Проверяет что экран отображается.
     */
    public void waitForDisplayed() {
        waitForVisible(TRANSFER_CONFIRMATION_TITLE);
    }

    /**
     * Проверяет что экран успешного перевода отображается.
     */
    public void waitForSuccess() {
        waitForVisible(SUCCESS_MESSAGE);
    }

    /**
     * Проверяет номер карты получателя.
     */
    public void checkRecipientCard() {
        String card = getRecipientCard();
        Assertions.assertTrue(!card.isEmpty(), "Номер карты получателя не пуст");
        //TODO compare with value from previous screen (store it in variable)
    }

    /**
     * Проверяет имя получателя.
     */
    public void checkRecipientName() {
        String name = getRecipientName();
        Assertions.assertTrue(!name.isEmpty(), "Имя получателя не пусто");
        //TODO compare with value from previous screen (store it in variable)
    }

    /**
     * Проверяет что сумма совпадает с ожидаемой.
     *
     * @param expectedAmount ожидаемая сумма
     * @return true если сумма совпадает
     */
    public boolean isAmountMatched(String expectedAmount) {
        String actualAmount = getTransferAmount();
        return actualAmount.contains(expectedAmount);
    }

    /**
     * Проверяет карту отправителя.
     */
    public void checkSenderCard() {
        String cardNumber = getText(SENDER_CARD);
        Assertions.assertTrue(!cardNumber.isEmpty(), "Карта отправителя не пуста");
        //TODO compare with value from previous screen (store it in variable)
    }

    /**
     * Проверяет банк получателя.
     */
    public void checkRecipientBank() {
        String bankName = getText(RECIPIENT_BANK);
        Assertions.assertTrue(!bankName.isEmpty(), "Банк получателя не пуст");
        //TODO compare with value from previous screen (store it in variable)
    }

    /**
     * Проверяет комментарий к переводу.
     */
    public void checkComment() {
        String comment = getComment();
        Assertions.assertTrue(!comment.isEmpty(), "Комментарий не пуст");
        //TODO compare with value from previous screen (store it in variable)
    }

    /**
     * Проверяет обновление баланса карты.
     *
     * @return true если баланс обновлён
     */
    public boolean isCardBalanceUpdated() {
        // TODO: реализовать проверку баланса через API или DB
        return true;
    }
}
