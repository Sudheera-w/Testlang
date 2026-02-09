package AST;

// Represents an expectation that the HTTP response body contains a given substring
public class ExpectBodyContainsNode extends Step {
    // The substring that must appear in the response body
    private String substring;

    // Create a new ExpectBodyContainsNode with the given substring
    public ExpectBodyContainsNode(String substring) {
        this.substring = substring;
    }

    //shows the node and the expected substring
    @Override
    public String toString() {
        return "ExpectBodyContainsNode{" + substring + '}';
    }

}

