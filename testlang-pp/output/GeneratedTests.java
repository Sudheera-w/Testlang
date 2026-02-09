import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.net.http.*;
import java.net.*;
import java.time.Duration;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class GeneratedTests {
  static String BASE = "http://localhost:8080";
  static Map<String,String> DEFAULT_HEADERS = new HashMap<>();
  static HttpClient client;

  @BeforeAll
  static void setup() {
    client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build();
    DEFAULT_HEADERS.put("X-App", "TestLangDemo");
    DEFAULT_HEADERS.put("Content-Type", "application/json");
  }

  @Test
  void test_Login() throws Exception {
    HttpRequest.Builder b1 = HttpRequest.newBuilder(URI.create(BASE + "/api/login"))
      .timeout(Duration.ofSeconds(10))
      .POST(HttpRequest.BodyPublishers.ofString("{ \"username\": \"admin\", \"password\": \"1234\" }"));
    for (var e : DEFAULT_HEADERS.entrySet()) b1.header(e.getKey(), e.getValue());
    HttpResponse<String> resp1 = client.send(b1.build(), HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
  }

  @Test
  void test_GetUser() throws Exception {
    HttpRequest.Builder b1 = HttpRequest.newBuilder(URI.create(BASE + "/api/users/42"))
      .timeout(Duration.ofSeconds(10))
      .GET();
    for (var e : DEFAULT_HEADERS.entrySet()) b1.header(e.getKey(), e.getValue());
    HttpResponse<String> resp1 = client.send(b1.build(), HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
  }

  @Test
  void test_UpdateUser() throws Exception {
    HttpRequest.Builder b1 = HttpRequest.newBuilder(URI.create(BASE + "/api/users/42"))
      .timeout(Duration.ofSeconds(10))
      .PUT(HttpRequest.BodyPublishers.ofString("{ \"role\": \"ADMIN\" }"));
    for (var e : DEFAULT_HEADERS.entrySet()) b1.header(e.getKey(), e.getValue());
    HttpResponse<String> resp1 = client.send(b1.build(), HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
  }

}
