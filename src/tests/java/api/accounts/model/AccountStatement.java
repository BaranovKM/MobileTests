package api.accounts.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

/**
 * API Model Object для операции по счёту (выписка).
 *
 * Пример JSON-ответа:
 * <pre>
 * {
 *   "id": "stmt-123",
 *   "accountId": "account-456",
 *   "transactionDate": "2026-12-21T10:30:00",
 *   "amount": -1000.00,
 *   "currency": "RUB",
 *   "description": "Перевод клиенту",
 *   "balanceAfter": 14000.50,
 *   "type": "DEBIT"
 * }
 * </pre>
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AccountStatement {

    private String id;

    private String accountId;

    private LocalDateTime transactionDate;

    private Double amount;

    private String currency;

    private String description;

    private Double balanceAfter;

    private String type;

    public String getId() {
        return id;
    }

    public String getAccountId() {
        return accountId;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public Double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getDescription() {
        return description;
    }

    public Double getBalanceAfter() {
        return balanceAfter;
    }

    public String getType() {
        return type;
    }

}