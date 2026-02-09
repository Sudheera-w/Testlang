package AST;
import java.util.HashMap;
import java.util.List;

// Represents an HTTP request in the DSL (method, URL, headers, body)
public class RequestNode extends Step {
    private HashMap<String, String> headers;    // Request headers (e.g., Content-Type, Authorization)
    private String body;    // Request body content (e.g., JSON payload)
    private String path;    // The request path (kept aligned with url)
    private String method;  // HTTP method (GET, POST, PUT, DELETE)
    private String url;     // Full request URL

    // Create a RequestNode with method, URL, and optional items (headers/body)
    public RequestNode(String method, String url, List<Object> items) {
        this.method = method;
        this.url = url;
        this.path = url; // keep path aligned with url
        this.headers = new HashMap<>();
        this.body = null;

        // Process items: add headers or body if present
        if (items != null) {
            for (Object item : items) {
                if (item instanceof HeaderNode) {
                    HeaderNode h = (HeaderNode) item;
                    this.headers.put(h.getKey(), h.getValue());
                } else if (item instanceof BodyNode) {
                    this.body = ((BodyNode) item).getValue();
                }
            }
        }
    }

    @Override
    public String toString() {
        return "RequestNode{" + method + " " + url +
                ", headers=" + headers +
                ", body=" + body + '}';
    }

    // Returns all request headers
    public HashMap<String, String> getHeaders() {
        return headers;
    }

    public String getMethod() {
        return method;
    }

    public String getBody() {
        return body;
    }

    public String getPath() {
        return path;
    }
}
