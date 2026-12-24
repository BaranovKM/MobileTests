package api.accounts.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Обёртка для ответа микросервиса выписок.
 *
 * Пример JSON-ответа:
 * <pre>
 * {
 *   "data": [...],
 *   "total": 50,
 *   "page": 1,
 *   "pageSize": 20
 * }
 * </pre>
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class StatementList {

    @JsonProperty("data")
    private List<AccountStatement> statements;

    private Integer total;

    private Integer page;

    private Integer pageSize;

    public List<AccountStatement> getStatements() {
        return statements;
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