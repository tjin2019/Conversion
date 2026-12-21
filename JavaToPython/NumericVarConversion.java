package JavaToPython;

import java.util.Arrays;

public class NumericVarConversion {
    public static String convertIntVar(String expression) {
        String[] components = expression.trim().substring(0, expression.trim().length()-1).split("\\s+");
        String output = "";
        for (int i = 0; i < components.length; i++) {
            String component = components[i];
            if (Arrays.asList(Constants.Primitives.numericPrimitives).contains(component)) {
                continue; // Skip numeric primitives
            }
            switch (component) {
                case "public", "private", "protected":
                    continue; // Skip access modifiers
                case "static":
                    continue; // Skip static keyword
                case "final":
                    continue; // Skip final keyword
                case ";":
                    continue; // Skip semicolon
                default:
                    output += component + " ";
            }
        }
        return output.trim();
    }

    public static void main(String[] args) {
        String javaExpression = "public static String sampleVariable = \"Hello, World! public public \";";
        String pythonExpression = convertIntVar(javaExpression);
        System.out.println("Python Expression: " + pythonExpression);
    }
}
