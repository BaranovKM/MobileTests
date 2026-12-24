package api.cards.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * API Model Object для карты.
 * Поля маппятся на JSON-ответ микросервиса карт.
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Card {

    private String id;

    private String cardNumber;

    private String cardType;

    private Double balance;

    private String currency;

    private String status;

    private Boolean blocked;

    private String holderName;

    private String expiryDate;

    public String getId() {
        return id;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getCardType() {
        return cardType;
    }

    public Double getBalance() {
        return balance;
    }

    public String getCurrency() {
        return currency;
    }

    public String getStatus() {
        return status;
    }

    public Boolean isBlocked() {
        return blocked;
    }

    public String getHolderName() {
        return holderName;
    }

    public String getExpiryDate() {
        return expiryDate;
    }
}
