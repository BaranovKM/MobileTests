package api.transfers.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

/**
 * API Model Object для перевода.
 *
 * Пример JSON-ответа:
 * <pre>
 * {
 *   "id": "transfer-123",
 *   "senderAccountNumber": "card-123",
 *   "recipientAccountNumber": "2200700131151234",
 *   "amount": 1000.00,
 *   "currency": "RUB",
 *   "comment": "Оплата",
 *   "transferType": "EXTERNAL",
 *   "transactionDate": "2026-12-21T10:30:00",
 *   "status": "COMPLETED",
 *   "smsConfirmationRequired": false
 * }
 * </pre>
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Transfer {

    @JsonProperty("id")
    private String id;

    @JsonProperty("senderAccountNumber")
    private String senderAccountNumber;

    @JsonProperty("recipientAccountNumber")
    private String recipientAccountNumber;

    @JsonProperty("amount")
    private Double amount;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("comment")
    private String comment;

    @JsonProperty("transferType")
    private TransferType transferType;

    @JsonProperty("transactionDate")
    private LocalDateTime transactionDate;

    @JsonProperty("status")
    private String status;

    @JsonProperty("smsConfirmationRequired")
    private Boolean smsConfirmationRequired;

    public String getId() {
        return id;
    }

    public String getSenderAccountNumber() {
        return senderAccountNumber;
    }

    public String getRecipientAccountNumber() {
        return recipientAccountNumber;
    }

    public Double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getComment() {
        return comment;
    }

    public TransferType getTransferType() {
        return transferType;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public String getStatus() {
        return status;
    }

    public Boolean isSmsConfirmationRequired() {
        return smsConfirmationRequired;
    }
    
}