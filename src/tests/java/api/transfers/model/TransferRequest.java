package api.transfers.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Запрос на создание перевода.
 *
 * Пример JSON-запроса:
 * <pre>
 * {
 *   "senderAccountNumber": "card-123",
 *   "recipientAccountNumber": "2200700131151234",
 *   "amount": 1000.00,
 *   "currency": "RUB",
 *   "comment": "Оплата",
 *   "transferType": "EXTERNAL"
 * }
 * </pre>
 *
 */
public class TransferRequest {

    private String senderAccountNumber;

    private String recipientAccountNumber;

    private Double amount;

    private String currency;

    private String comment;

    private TransferType transferType;

    public TransferRequest() {
    }

    public TransferRequest(String senderAccountNumber, String recipientAccountNumber,
                           Double amount, String comment, TransferType transferType, String currency) {
        this.senderAccountNumber = senderAccountNumber;
        this.recipientAccountNumber = recipientAccountNumber;
        this.amount = amount;
        this.comment = comment;
        this.transferType = transferType;
        this.currency = currency;
    }

    public String getSenderAccountNumber() {
        return senderAccountNumber;
    }

    public void setSenderAccountNumber(String senderAccountNumber) {
        this.senderAccountNumber = senderAccountNumber;
    }

    public String getRecipientAccountNumber() {
        return recipientAccountNumber;
    }

    public void setRecipientAccountNumber(String recipientAccountNumber) {
        this.recipientAccountNumber = recipientAccountNumber;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public TransferType getTransferType() {
        return transferType;
    }

    public void setTransferType(TransferType transferType) {
        this.transferType = transferType;
    }
}