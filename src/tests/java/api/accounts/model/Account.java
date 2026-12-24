package api.accounts.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

/**
 * API Model Object для счёта.
 *
 * Пример JSON-ответа:
 * <pre>
 * {
 *   "id": "account-123",
 *   "userId": "user-456",
 *   "accountNumber": "40817810000000001234",
 *   "accountType": "CHECKING",
 *   "balance": 15000.50,
 *   "currency": "RUB",
 *   "status": "ACTIVE",
 *   "createdAt": "2026-01-15T10:00:00",
 *   "updatedAt": "2026-12-21T14:30:00"
 * }
 * </pre>
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Account {

    private String id;

    private String userId;

    private String accountNumber;

    private AccountType accountType;

    private Double balance;

    private String currency;

    private AccountStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public String getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public Double getBalance() {
        return balance;
    }

    public String getCurrency() {
        return currency;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}