package AST;

// Represents a generic expectation in the DSL (status, header, or body checks)
public class ExpectNode extends Step{

    // The type of expectation
    public enum Kind { STATUS, HEADER_EQ, HEADER_CONTAINS, BODY_CONTAINS }

    public Kind kind;       // The kind of expectation
    public String key;     // for header key
    public String value;   // expected value or substring
    public Integer number; // expected for status

    // Private constructor to force use of factory methods
    private ExpectNode() {}

    // Factory method for creating a status expectation
    public static ExpectNode status(int code) {
        ExpectNode e = new ExpectNode();
        e.kind = Kind.STATUS;
        e.number = code;
        return e;
    }

    public String getValue() {
        return value;
    }

}
