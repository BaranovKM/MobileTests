package api.accounts.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Статус счёта.
 */
public enum AccountStatus {

    ACTIVE("Активный"),

    BLOCKED("Заблокированный"),

    CLOSED("Закрытый"),

    PENDING("Обрабатывается");

    private final String description;

    AccountStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}