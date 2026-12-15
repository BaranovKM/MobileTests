package screens;

import org.openqa.selenium.By;
import screens.BaseScreen;
import screens.cards.CardsScreen;
import screens.payments.PaymentsScreen;
import screens.transfers.TransferScreen;

/**
 * Screen Object для главного экрана
 * 
 * Предоставляет методы для:
 * - Навигации по основным разделам
 * - Быстрых действий
 *
 */
public class HomeScreen extends BaseScreen {

    // Locators
    private static final By WELCOME_MESSAGE = By.accessibilityId("welcomeMessage");
    private static final By BALANCE_WIDGET = By.accessibilityId("balanceWidget");
    private static final By NOTIFICATION_BANNER = By.accessibilityId("notificationBanner");
    private static final By QUICK_ACTIONS_CONTAINER = By.accessibilityId("quickActionsContainer");
    private static final By TRANSFER_BUTTON = By.accessibilityId("quickTransfer");
    private static final By PAYMENTS_BUTTON = By.accessibilityId("quickPayments");
    private static final By CARDS_BUTTON = By.accessibilityId("quickCards");
    private static final By ACCOUNTS_BUTTON = By.accessibilityId("quickAccounts");
    private static final By PROFILE_BUTTON = By.accessibilityId("profileButton");
    private static final By MENU_BUTTON = By.accessibilityId("menuButton");
    private static final By BACK_BUTTON = By.accessibilityId("back");

    /**
     * Получает приветственное сообщение.
     *
     * @return текст приветственного сообщения
     */
    public String getWelcomeMessage() {
        return getText(WELCOME_MESSAGE);
    }

    /**
     * Проверяет что приветственное сообщение отображается.
     *
     * @param expectedText ожидаемый текст
     * @return true если текст совпадает
     */
    public boolean isWelcomeMessageDisplayed(String expectedText) {
        return containsText(WELCOME_MESSAGE, expectedText);
    }

    /**
     * Проверяет что виджет баланса отображается.
     * 
     * @return true если виджет виден
     */
    public boolean isBalanceVisible() {
        return isVisible(BALANCE_WIDGET);
    }

    /**
     * Нажимает кнопку "Переводы".
     * 
     * @return TransferScreen (следующий экран)
     */
    public TransferScreen clickTransfer() {
        click(TRANSFER_BUTTON);
        return new TransferScreen();
    }

    /**
     * Нажимает кнопку "Платежи".
     * 
     * @return PaymentsScreen (следующий экран)
     */
    public PaymentsScreen clickPayments() {
        click(PAYMENTS_BUTTON);
        return new PaymentsScreen();
    }

    /**
     * Нажимает кнопку "Карты".
     * 
     * @return CardsScreen (следующий экран)
     */
    public CardsScreen clickCards() {
        click(CARDS_BUTTON);
        return new CardsScreen();
    }

    /**
     * Нажимает кнопку "Счета".
     * 
     * @return AccountsScreen (следующий экран)
     */
    public AccountsScreen clickAccounts() {
        click(ACCOUNTS_BUTTON);
        return new AccountsScreen();
    }

    /**
     * Нажимает кнопку "Профиль".
     * 
     * @return ProfileScreen (следующий экран)
     */
    public ProfileScreen clickProfile() {
        click(PROFILE_BUTTON);
        return new ProfileScreen();
    }

    /**
     * Проверяет что главный экран отображается.
     *
     * @return true если экран виден
     */
    public boolean isDisplayed() {
        //TODO change locator on main screen title
        return isVisible(WELCOME_MESSAGE);
    }

    /**
     * Переход на экран переводов
     *
     * @return TransferScreen (следующий экран)
     */
    public TransferScreen navigateToTransfersScreen() {
        return clickTransfer();
    }
}
