package api.cards.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Обёртка для спискового ответа микросервиса карт.
 *
 * Пример JSON-ответа:
 * <pre>
 * {
 *   "data": [...],
 *   "total": 2,
 *   "page": 1,
 *   "pageSize": 20
 * }
 * </pre>
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class CardsList {

    @JsonProperty("data")
    private List<Card> cards;

    private Integer total;

    private Integer page;

    private Integer pageSize;

    public List<Card> getCards() {
        return cards;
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
