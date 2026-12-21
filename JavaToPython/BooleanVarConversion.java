package JavaToPython;

import java.util.Arrays;

public class BooleanVarConversion {
    public static String convertBooleanVar(String expression) {
        String[] components = expression.trim().substring(0, expression.trim().length()-1).split("\\s+");
        String output = "";
        for (int i = 0; i < components.length; i++) {
            String component = components[i];
            if (Arrays.asList(Constants.Primitives.booleanPrimitives).contains(component)) {
                continue; // Skip boolean primitive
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
                case "true", "false", "null":
                    output += component.substring(0,1).toUpperCase() + component.substring(1) + " ";
                    if (component.equals("null")) {
                        output += "None ";
                    }
                    break;
                default:
                    output += component + " ";
            }
        }
        return output.trim();
    }

    public static void main(String[] args) {
        String javaExpression = "public static boolean sampleVariable = true;";
        String pythonExpression = convertBooleanVar(javaExpression);
        System.out.println("Python Expression: " + pythonExpression);
    }
}
