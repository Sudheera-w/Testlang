package AST;

// Represents a single HTTP header (key-value pair) in the DSL
public class HeaderNode {

    private String key;    // The header name(e.g., "Content-Type")
    private String value;    // The header value(e.g., "application/json")

    // Create a new HeaderNode with the given key and value
    public HeaderNode(String key, String value) {
        this.key = key;
        this.value = value;
    }

    //shows the header key and value
    @Override
    public String toString() {
        return "HeaderNode{" + key + "=" + value + '}';
    }

    public String getKey() {
        return key;
    }

    public String getValue() {
        return value;
    }
}
