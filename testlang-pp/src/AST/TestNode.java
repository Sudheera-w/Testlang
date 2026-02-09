package AST;
import java.util.List;

// Represents a single test case in the DSL (name + sequence of steps)
public class TestNode {
    private String name;        // The name of the test case
    private List<Step> steps;   // The ordered list of steps (requests, expectations, etc.)

    // Create a new TestNode with a name and list of steps
    public TestNode(String name, List<Step> steps) {
        this.name = name;
        this.steps = steps;
    }

    @Override
    public String toString() {
        return "TestNode{" + name + ", steps=" + steps + '}';
    }

    // Returns the test name
    public String getName() {
        return name;
    }

    // Returns the list of steps in this test
    public List<Step> getSteps() {
        return steps;
    }
}
