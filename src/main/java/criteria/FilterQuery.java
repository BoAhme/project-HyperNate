package criteria;
import lombok.*;
@Data @AllArgsConstructor @NoArgsConstructor
public class FilterQuery {
    private String attributeName;
    private Object attributeValue;
    private Operator op;
    private String dataType;
    public FilterQuery(String attributeName, Object attributeValue, Operator op) {
        this(attributeName, attributeValue, op, "string");
    }
}