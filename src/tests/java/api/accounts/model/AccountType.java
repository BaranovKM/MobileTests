package api.accounts.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Тип счёта.
 *
 */
public enum AccountType {

    CURRENT("Теккущий"),

    SAVINGS("Сберегательный"),

    CREDIT("Кредитный"),

    DEPOSIT("Вклад");

    private final String description;

    AccountType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}