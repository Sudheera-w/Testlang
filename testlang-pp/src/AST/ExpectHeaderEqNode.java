package AST;

// Represents an expectation that a response header equals a specific value
public class ExpectHeaderEqNode extends Step {
    private String key;     // The header key to check (e.g., "Content-Type")
    private String value;   // The exact value the header should match

    // Create a new ExpectHeaderEqNode with the given key and value
    public ExpectHeaderEqNode(String key, String value) {
        this.key = key;
        this.value = value;
    }

    //shows the header key and expected value
    @Override
    public String toString() {
        return "ExpectHeaderEqNode{" + key + "=" + value + '}';
    }

    // Returns the expected header value
    public String getValue() {
        return value;
    }
}
