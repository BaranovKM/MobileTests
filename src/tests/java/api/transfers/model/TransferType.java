package api.transfers.model;


/**
 * Тип перевода.
 */
public enum TransferType {

    INTERNAL("Перевод внутри банка"),

    EXTERNAL("Перевод в другой банк"),

    SELF("Перевод между своими счетами/картами");

    private final String description;

    TransferType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}