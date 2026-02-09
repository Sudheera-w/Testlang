package AST;

// Represents the base URL configuration for all requests in the DSL
public class BaseUrlNode {
    // The base URL string (e.g., "http://localhost:8080")
    private String url;

    // Create a new BaseUrlNode with the given URL
    public BaseUrlNode(String url) {
        this.url = url;
    }

    // For debugging: shows the node and its URL
    @Override
    public String toString() {
        return "BaseUrlNode{" + url + '}';
    }

    // Returns the base URL value
    public String getUrl() {
        return url;
    }
}
