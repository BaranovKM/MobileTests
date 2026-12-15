package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import screens.HomeScreen;
import screens.transfers.TransferConfirmationScreen;
import screens.transfers.TransferScreen;
import utils.AllureHelper;

/**
 * Step definitions для переводов по картам.
 */
public class TransfersSteps {

    private TransferScreen transferScreen = new TransferScreen();
    private TransferConfirmationScreen confirmationScreen = new TransferConfirmationScreen();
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
        AllureHelper.addAttachment("Данные карты получателя", "Отображаются: " + displayed, "text/plain");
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
}
