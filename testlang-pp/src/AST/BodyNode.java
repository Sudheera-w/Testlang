package AST;

// Represents the body of an HTTP request in the DSL
public class BodyNode {
    // Raw body content (e.g., JSON or text) from the DSL
    private String content;

    // Create a new BodyNode with the given content
    public BodyNode(String content) {
        this.content = content;
    }

    // For debugging: shows the node and its content
    @Override
    public String toString() {
        return "BodyNode{" + content + '}';
    }

    // Returns the raw body content
    public String getValue() {
        return content;
    }
}
