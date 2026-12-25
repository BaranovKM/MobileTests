package api.transfers.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Обёртка для спискового ответа микросервиса переводов.
 *
 * Пример JSON-ответа:
 * <pre>
 * {
 *   "data": [...],
 *   "total": 10,
 *   "page": 1,
 *   "pageSize": 20
 * }
 * </pre>
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TransfersList {

    @JsonProperty("data")
    private List<Transfer> transfers;

    private Integer total;

    private Integer page;

    private Integer pageSize;

    public List<Transfer> getTransfers() {
        return transfers;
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