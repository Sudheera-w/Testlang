package AST;
import java.util.*;

// Represents the root of a DSL program (config, variables, and tests)
public class ProgramNode {
    public ConfigNode config;       // Global configuration (base URL, headers, etc.)
    public List<VarDeclNode> vars;  // Variable declarations available to tests
    public List<TestNode> tests;    // All test cases defined in the program

// Create a ProgramNode with config, variables, and tests
    public ProgramNode(ConfigNode config, List<VarDeclNode> vars, List<TestNode> tests) {
        this.config = config;
        this.vars = vars;
        this.tests = tests;
    }

    public ConfigNode getConfig() {
        return config;
    }

    public List<VarDeclNode> getVars() {
        return vars;
    }

}
