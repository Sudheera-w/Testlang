package AST;

// Represents an expectation that the HTTP response has a specific status code
public class ExpectStatusNode extends Step {
    // The expected HTTP status code (e.g., 200, 404)
    private int status;

    // Create a new ExpectStatusNode with the given status code
    public ExpectStatusNode(int status) {
        this.status = status;
    }

    // For debugging: shows the node and the expected status code
    @Override
    public String toString() {
        return "ExpectStatusNode{" + status + '}';
    }

    // Returns the expected status code
    public int getStatus() {
        return status;
    }
}
