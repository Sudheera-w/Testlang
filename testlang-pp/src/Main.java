import AST.*;
import AST.CodeGenerator;

import java.io.*;

// Entry point for the DSL compiler → generates JUnit tests
@SuppressWarnings("deprecation") // To ignore warning - warning: [deprecation] parser(Scanner) in parser has been deprecated
public class Main {
    public static void main(String[] args) {
        // Require exactly one input file argument
        if (args.length != 1) {
            System.err.println("Usage: java Main <input.test>");
            System.exit(1);
        }

        String inputFile = args[0];
        try {
            // for run lexer & parser
            FileReader reader = new FileReader(inputFile);
            Lexer lexer = new Lexer(reader);
            parser p = new parser(lexer);
            ProgramNode program = (ProgramNode) p.parse().value;

            // Generate the JUnit test file from the AST
            CodeGenerator gen = new CodeGenerator(program);
            gen.generate("output/GeneratedTests.java");

            System.out.println("✅ GeneratedTests.java created successfully in /output");
        } catch (Exception e) {
            // Print stack trace for debugging and show error message
            e.printStackTrace();
            System.err.println("❌ Error: " + e.getMessage());
        }
    }
}
