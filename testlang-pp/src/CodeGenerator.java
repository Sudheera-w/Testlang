package AST;

import java.io.*;
import java.util.*;

// Generates JUnit test code from the DSL AST
public class CodeGenerator {

    private ProgramNode program;    // The root AST node (program with config, vars, tests
    private PrintWriter out;        // Writer for output file

    // Create a CodeGenerator for the given program
    public CodeGenerator(ProgramNode program) {
        this.program = program;
    }

    // Generate test code into the given output file
    public void generate(String outputFile) throws IOException {
        out = new PrintWriter(new FileWriter(outputFile));
        writeHeader();
        writeSetup();
        for (TestNode test : program.tests) {
            writeTest(test);
        }
        writeFooter();
        out.close();
    }

    // Header
    // Writes imports and class declaration
    private void writeHeader() {
        out.println("import org.junit.jupiter.api.*;");
        out.println("import static org.junit.jupiter.api.Assertions.*;");
        out.println("import java.net.http.*;");
        out.println("import java.net.*;");
        out.println("import java.time.Duration;");
        out.println("import java.nio.charset.StandardCharsets;");
        out.println("import java.util.*;");
        out.println();
        out.println("public class GeneratedTests {");
        out.println("  static String BASE = \"" +
                (program.config != null && program.config.getBaseUrl() != null ? program.config.getBaseUrl() : "") + "\";");
        out.println("  static Map<String,String> DEFAULT_HEADERS = new HashMap<>();");
        out.println("  static HttpClient client;");
        out.println();
    }

    // setup
    // Writes @BeforeAll setup method (HttpClient + default headers)
    private void writeSetup() {
        out.println("  @BeforeAll");
        out.println("  static void setup() {");
        out.println("    client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build();");
        if (program.config != null) {
            for (Map.Entry<String, String> e : program.config.getHeaders().entrySet()) {
                out.println("    DEFAULT_HEADERS.put(\"" + e.getKey() + "\", \"" + e.getValue() + "\");");
            }
        }
        out.println("  }");
        out.println();
    }

    // test methods
    // Writes a single test method with its steps
    private void writeTest(TestNode test) {
        out.println("  @Test");
        out.println("  void test_" + test.getName() + "() throws Exception {");

        RequestNode currentRequest = null;
        int reqCount = 0;

        for (Object step : test.getSteps()) {
            if (step instanceof RequestNode) {
                currentRequest = (RequestNode) step;
                reqCount++;
                writeRequest(currentRequest, reqCount);
            } else if (step instanceof ExpectNode) {
                writeExpect((ExpectNode) step, reqCount);
            }
        }

        out.println("  }");
        out.println();
    }

    // request
    // Writes code for building and sending an HTTP request
    private void writeRequest(RequestNode req, int reqCount) {
        String urlExpr = "BASE + \"" + escapeForJava(substituteVars(req.getPath())) + "\"";
        out.println("    HttpRequest.Builder b" + reqCount + " = HttpRequest.newBuilder(URI.create(" + urlExpr + "))");
        out.println("      .timeout(Duration.ofSeconds(10))");

        switch (req.getMethod()) {
            case "GET":
                out.println("      .GET();");
                break;

            case "DELETE":
                out.println("      .DELETE();");
                break;

            case "POST": {
                String body = req.getBody();
                if (body != null && !body.isEmpty()) {
                    String processed = escapeForJava(substituteVars(body));
                    out.println("      .POST(HttpRequest.BodyPublishers.ofString(\"" + processed + "\"));");
                } else {
                    out.println("      .POST(HttpRequest.BodyPublishers.noBody());");
                }
                break;
            }

            case "PUT": {
                String body = req.getBody();
                if (body != null && !body.isEmpty()) {
                    String processed = escapeForJava(substituteVars(body));
                    out.println("      .PUT(HttpRequest.BodyPublishers.ofString(\"" + processed + "\"));");
                } else {
                    out.println("      .PUT(HttpRequest.BodyPublishers.noBody());");
                }
                break;
            }
        }

        // Add request-specific headers
        for (Map.Entry<String, String> e : req.getHeaders().entrySet()) {
            out.println("    b" + reqCount + ".header(\"" + e.getKey() + "\", \"" + e.getValue() + "\");");
        }

        // Add default headers from config
        out.println("    for (var e : DEFAULT_HEADERS.entrySet()) b" + reqCount + ".header(e.getKey(), e.getValue());");
        // Send the request and capture response
        out.println("    HttpResponse<String> resp" + reqCount + " = client.send(b" + reqCount + ".build(), HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));");
    }

    // expect
    // Writes assertions for expectations (status, headers, body)
    private void writeExpect(ExpectNode exp, int reqCount) {
        String respVar = "resp" + reqCount;
        switch (exp.kind) {
            case STATUS:
                out.println("    assertEquals(" + exp.number + ", " + respVar + ".statusCode());");
                break;

            case HEADER_EQ:
                out.println("    assertEquals(\"" + exp.value + "\", " + respVar + ".headers().firstValue(\"" + exp.key + "\").orElse(\"\"));");
                break;

            case HEADER_CONTAINS:
                out.println("    assertTrue(" + respVar + ".headers().firstValue(\"" + exp.key + "\").orElse(\"\").contains(\"" + exp.value + "\"));");
                break;

            case BODY_CONTAINS:
                out.println("    assertTrue(" + respVar + ".body().contains(\"" + exp.value + "\"));");
                break;
        }
    }

    // footer
    // Closes the generated class
    private void writeFooter() {
        out.println("}");
    }

    // utilities
    // Replaces $var with its value from program variables
    private String substituteVars(String input) {
        if (input == null) return "";
        String result = input;
        for (VarDeclNode var : program.getVars()) {
            result = result.replace("$" + var.getName(), var.getValue());
        }
        return result;
    }

    // Escapes quotes for safe use in Java string literals
    private String escapeForJava(String raw) {
        if (raw == null) return "";

        // Step 1: Replace any over-escaped quotes (\\" or \\\" etc.) with normal quotes
        String fixed = raw.replaceAll("\\\\\\\"", "\"");

        // Step 2: Escape quotes once for Java string literal
        return fixed.replace("\"", "\\\"");
    }

}
