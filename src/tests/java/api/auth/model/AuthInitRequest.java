package api.auth.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Запрос на инициализацию входа по номеру телефона, номеру карты и deviceId.
 *
 * Пример JSON-запроса:
 * <pre>
 * {
 *   "phone": "+79991234567",
 *   "cardNumber": "4276123456781234",
 *   "deviceId": "device-uuid-12345"
 * }
 * </pre>
 */
public class AuthInitRequest {

    private String phone;

    private String cardNumber;

    private String deviceId;

    public AuthInitRequest() {
    }

    public AuthInitRequest(String phone, String cardNumber, String deviceId) {
        this.phone = phone;
        this.cardNumber = cardNumber;
        this.deviceId = deviceId;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }
}
