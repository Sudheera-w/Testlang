package AST;
import java.util.*;

// Represents configuration settings in the DSL (base URL and headers)
public class ConfigNode {

    // The base URL for all requests (e.g., "http://localhost:8080")
    private String baseUrl;
    private Map<String,String> headers = new HashMap<>();

    // Create a ConfigNode directly from a base URL and headers map
    public ConfigNode(String baseUrl, Map<String,String> headers) {
        this.baseUrl = baseUrl;
        if (headers != null) this.headers.putAll(headers);
    }

    // Create a ConfigNode from a list of AST items (BaseUrlNode, HeaderNode, etc.)
    public ConfigNode(List items) {
        this.headers = new HashMap<>();
        for (Object it : items) {
            if (it instanceof BaseUrlNode) {
                this.baseUrl = ((BaseUrlNode) it).getUrl();
            } else if (it instanceof HeaderNode) {
                HeaderNode h = (HeaderNode) it;
                this.headers.put(h.getKey(), h.getValue());
            }
        }
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }
}
