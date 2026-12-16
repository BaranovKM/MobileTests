package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import screens.HomeScreen;
import screens.common.ErrorScreen;
import screens.transfers.TransferConfirmationScreen;
import screens.transfers.TransferScreen;
import utils.AllureHelper;

import static screens.BaseScreen.CONTINUE_BUTTON;

/**
 * Step definitions для переводов.
 */
public class TransfersSteps {

    private TransferScreen transferScreen = new TransferScreen();
    private TransferConfirmationScreen confirmationScreen = new TransferConfirmationScreen();
    private ErrorScreen errorScreen = new ErrorScreen();
    private HomeScreen homeScreen = new HomeScreen();


    // ===== INTERNAL TRANSFER STEPS =====

    @When("Выбирается перевод между своими картами")
    public void selectTransferBetweenOwnCards() {
        transferScreen.selectTransferBetweenOwnCards();
    }

    @When("Выбирается карта отправителя")
    public void selectSenderCard() {
        //TODO get card from config and save to variable for checks on other steps
        transferScreen.selectFromCard("220070013115****");
    }

    //TODO rename : select card for refill
    @When("Выбирается карта получателя")
    public void selectRecipientCard() {
        //TODO fix on TO card
        transferScreen.selectFromCard("427671072130****");
    }

    @And("Вводится сумма перевода")
    public void enterTransferAmount() {
        //TODO move amount to params
        transferScreen.setAmount("1000");
    }

    @Then("Отображается экран подтверждения перевода")
    public void confirmationScreenDisplayed() {
        confirmationScreen.waitForDisplayed();
        AllureHelper.addScreenshot("Экран подтверждения перевода");
    }

    @And("Сумма перевода совпадает с введённой")
    public void transferAmountMatched() {
        //TODO save amount to variable for checks on other steps
        String expectedAmount = "1000";
        boolean matched = confirmationScreen.isAmountMatched(expectedAmount);
        AllureHelper.addAttachment("Проверка суммы", "Ожидается: " + expectedAmount + ", Совпадает: " + matched, "text/plain");
    }

    @And("Отображается карта отправителя")
    public void senderCardDisplayed() {
        confirmationScreen.checkSenderCard();
    }

    @And("Отображается карта получателя")
    public void recipientCardDisplayed() {
        confirmationScreen.checkRecipientCard();
    }

    @And("Нажимается кнопка Подтвердить")
    public void clickConfirm() {
        confirmationScreen.clickConfirm();
    }

    @Then("Отображается экран успешного перевода")
    public void successScreenDisplayed() {
        transferScreen.waitForSuccess();
        AllureHelper.addScreenshot("Экран успешного перевода");
    }

    @And("Проверяется обновление баланса карты")
    public void cardBalanceUpdated() {
        //TODO check balance in DB
        boolean updated = confirmationScreen.isCardBalanceUpdated();
        AllureHelper.addAttachment("Проверка баланса", "Баланс обновлён: " + updated, "text/plain");
    }

    // ===== EXTERNAL TRANSFER STEPS =====

    @When("Выбирается перевод себе в другой банк")
    public void selectTransferToOwnCardInOtherBank() {
        transferScreen.selectTransferToOwnCardInOtherBank();
    }

    @And("Вводится номер карты получателя")
    public void enterRecipientCardNumber() {
        //TODO get card from config and save to variable for checks on other steps
        transferScreen.setRecipientCardNumber("2200700131151234");
    }

    @And("Отображается данные карты получателя")
    public void recipientCardDetailsDisplayed() {
        boolean displayed = transferScreen.areRecipientCardDetailsDisplayed();
        //TODO compare with data from config
    }

    @And("Отображается номер карты получателя")
    public void recipientCardNumberDisplayed() {
        confirmationScreen.checkRecipientCard();
    }

    @And("Отображается банк получателя")
    public void recipientBankDisplayed() {
        confirmationScreen.checkRecipientBank();
    }

    //TODO rename step
    @And("Комиссия за перевод отображается")
    public void transferFeeDisplayed() {
        boolean feeVisible = confirmationScreen.isCommissionVisible();
        AllureHelper.addAttachment("Комиссия", "Видна: " + feeVisible, "text/plain");
    }

    // ===== THIRD PARTY TRANSFER STEPS =====

    @When("Выбирается перевод на карту другому лицу")
    public void selectTransferToAnotherUser() {
        transferScreen.selectTransferToAnotherUser();
    }

    @And("Отображается информация о получателе")
    public void recipientInfoDisplayed() {
        boolean infoVisible = transferScreen.isRecipientInfoDisplayed();
        //TODO add details : FIO, phone
        AllureHelper.addAttachment("Информация о получателе", "Видна: " + infoVisible, "text/plain");
    }

    @And("Вводится комментарий к переводу")
    public void enterTransferComment() {
        transferScreen.setComment("Praise the Omnissiah");
    }

    @And("Отображается имя получателя")
    public void recipientNameDisplayed() {
        confirmationScreen.checkRecipientName();
    }

    @And("Отображается комментарий к переводу")
    public void transferCommentDisplayed() {
        confirmationScreen.checkComment();
    }

    // ===== ACCOUNTS TRANSFER STEPS =====

    @When("Выбирается перевод между своими счетами")
    public void selectTransferBetweenOwnAccounts() {
        transferScreen.selectTransferBetweenOwnAccounts();
    }

    @When("Выбирается рублевый счет списания")
    public void selectRublesAccount() {
        //TODO get account from config and save to variable for checks on other steps
        transferScreen.selectFromAccount("220070013115****");
    }

    @When("Выбирается долларовый счет пополнения")
    public void selectDollarsAccount() {
        //TODO get account from config and save to variable for checks on other steps
        transferScreen.selectToAccount("220070013116****");
    }

    @And("Вводится максимальная дневная сумма перевода")
    public void enterMaxDailyAmount() {
        //TODO get max daily amount from DB
        transferScreen.setAmount("50000");
    }

    @And("Вводится номер международной карты получателя")
    public void enterInternationalCardNumber() {
        //TODO use commone step gor card entering
        transferScreen.setRecipientCardNumber("4276710721309876");
    }

    @And("Отображается конвертация суммы в USD")
    public void conversionDisplayed() {
        confirmationScreen.checkConversionDisplayed();
    }

    @And("Отображается курс конвертации")
    public void conversionRateDisplayed() {
        confirmationScreen.checkConversionRate();
    }

    @And("Отображается комиссия за конвертацию")
    public void conversionFeeDisplayed() {
        confirmationScreen.checkConversionFee();
    }

    @And("Отображается страна получателя")
    public void recipientCountryDisplayed() {
        confirmationScreen.checkRecipientCountry();
    }

    @And("Сумма с комиссией отображается")
    public void totalWithFeeDisplayed() {
        confirmationScreen.checkTotalWithFee();
    }

    @And("Отображается информация об оставшемся дневном лимите")
    public void dailyLimitInfoDisplayed() {
        //TODO get limit from API/DB
        confirmationScreen.checkDailyLimitInfo();
    }

    // ===== BALANCE UPDATE STEPS =====

    @And("Проверяется обновление баланса рублевого счета")
    public void rublesAccountBalanceUpdated() {
        //TODO return String for report
        boolean updated = confirmationScreen.isCardBalanceUpdated();
        AllureHelper.addAttachment("Обновление RUB баланса", "Баланс обновлён: " + updated, "text/plain");
    }

    @And("Проверяется обновление баланса долларового счета")
    public void dollarsAccountBalanceUpdated() {
        //TODO return String for report
        boolean updated = confirmationScreen.isCardBalanceUpdated();
        AllureHelper.addAttachment("Обновление USD баланса", "Баланс обновлён: " + updated, "text/plain");
    }

    @And("Проверяется обновление оставшегося дневного лимита")
    public void dailyLimitUpdated() {
        //TODO return String for report
        boolean updated = confirmationScreen.isCardBalanceUpdated();
        AllureHelper.addAttachment("Обновление дневного лимита", "Лимит обновлён: " + updated, "text/plain");
    }

    // ===== ERROR HANDLING STEPS =====

    @And("Вводится сумма превышающая доступный баланс")
    public void enterAmountExceedingBalance() {
        //TODO get balance from DB and set +1000
        transferScreen.setAmount("999999");
    }

    @Then("Отображается сообщение об ошибке недостаточного баланса")
    public void insufficientBalanceErrorDisplayed() {
        errorScreen.hasErrorMessage("Недостаточно средств");
    }

    @And("Кнопка Подтвердить неактивна")
    public void confirmButtonDisabled() {
        //TODO use locator from confirmation screen
        transferScreen.isButtonDisabled(By.accessibilityId("confirmTransferButton"));
    }

    @And("Баланс счета не изменился")
    public void accountBalanceUnchanged() {
        String balance = transferScreen.getBalance();
        //TODO save balance on previous step and compare with current balance
    }

    @And("Вводится номер несуществующей карты получателя")
    public void enterNonExistentCardNumber() {
        transferScreen.setRecipientCardNumber("0000000000000000");
    }

    @Then("Отображается сообщение о недействительной карте получателя")
    public void invalidCardErrorDisplayed() {
        errorScreen.hasErrorMessage("Недействительная карта");
    }

    @And("Поле ввода номера карты выделено ошибкой")
    public void cardFieldHighlightedWithError() {
        //TODO move locator to error screen
        transferScreen.isFieldHighlightedWithError(By.accessibilityId("recipientFieldError"));
        errorScreen.hasErrorMessage("Проверьте номер карты");
    }

    @And("Кнопка Продолжить неактивна")
    public void continueButtonDisabled() {
        transferScreen.isButtonDisabled(CONTINUE_BUTTON);
    }

    @Then("Отображается экран переводов")
    public void transfersScreenDisplayed() {
        transferScreen.isTransfersScreenDisplayed();
    }

    @And("Симулируется отсутствие интернет-соединения")
    public void simulateNoInternetConnection() {
        // TODO: реализовать симуляцию через ADB или API мобильной фермы
    }

    @Then("Отображается сообщение об ошибке соединения")
    public void connectionErrorDisplayed() {
        errorScreen.hasErrorMessage("Нет интернет-соединения");
    }

    @And("Отображается кнопка Повторить попытку")
    public void retryButtonDisplayed() {
        errorScreen.isRetryButtonVisible();
    }

    @And("Нажимается кнопка Повторить попытку")
    public void clickRetryButton() {
        errorScreen.clickRetry();
    }
}