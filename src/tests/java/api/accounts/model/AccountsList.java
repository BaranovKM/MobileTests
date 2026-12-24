package api.accounts.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Обёртка для спискового ответа микросервиса счетов.
 *
 * Пример JSON-ответа:
 * <pre>
 * {
 *   "data": [...],
 *   "total": 3,
 *   "page": 1,
 *   "pageSize": 20
 * }
 * </pre>
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AccountsList {

    @JsonProperty("data")
    private List<Account> accounts;

    private Integer total;

    private Integer page;

    private Integer pageSize;

    public List<Account> getAccounts() {
        return accounts;
    }

    public Integer getTotal() {
        return total;
    }

    public Integer getPage() {
        return page;
    }

    public Integer getPageSize() {
        return pageSize;
    }
}