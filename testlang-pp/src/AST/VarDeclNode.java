package AST;

// Represents a variable declaration in the DSL (name = value)
public class VarDeclNode {
    private String name;
    private String value; // ✅ always a String

    // Create a variable with a string value
    public VarDeclNode(String name, String value) {
        this.name = name;
        this.value = value;
    }

    // Create a variable with an integer value (converted to String)
    public VarDeclNode(String name, int number) {
        this.name = name;
        this.value = Integer.toString(number);
    }

    public String getName() {
        return name;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "VarDeclNode{" + name + "=" + value + '}';
    }
}
