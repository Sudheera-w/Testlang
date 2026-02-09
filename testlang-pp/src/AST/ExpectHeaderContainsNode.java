package AST;

// Represents an expectation that a response header contains a given substring
public class ExpectHeaderContainsNode extends Step {
    private String key;         // The header key to check (e.g., "Content-Type")
    private String substring;   // The substring that should appear in the header value

    // Create a new ExpectHeaderContainsNode with the given key and substring
    public ExpectHeaderContainsNode(String key, String substring) {
        this.key = key;
        this.substring = substring;
    }

    // For debugging: shows the header key and expected substring
    @Override
    public String toString() {
        return "ExpectHeaderContainsNode{" + key + " contains " + substring + '}';
    }

}
