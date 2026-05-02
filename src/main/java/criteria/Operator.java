package criteria;

public enum Operator {
    EQ,      // Equal (=)
    NEQ,     // Not Equal (!=)
    GT,      // Greater Than (>)
    GE,      // Greater Than or Equal (>=)
    LT,      // Less Than (<)
    LE,      // Less Than or Equal (<=)
    LIKE,    // Contains (%value%)
    BETWEEN, // Between two values
    IS_NULL,     // Is NULL
    IS_NOT_NULL  // Is NOT NULL
}
