package JavaToPython;

import java.util.ArrayList;
import java.util.Arrays;

public class AlphabetVarConversion {
    public static String convertAlphabetVar(String expression) {
        String[] partitions = expression.trim().substring(0, expression.trim().length()-1).split("");
        ArrayList<String> componentsList = new ArrayList<>();
        String currentComponent = "";
        boolean inString = false;
        for (String g : partitions) {
            if (g.equals("\"") || g.equals("'")) {
                inString = !inString;
            }
            if (g.equals(" ") && !inString) {
                if (!currentComponent.isEmpty()) {
                    componentsList.add(currentComponent);
                    currentComponent = "";
                }
            } else {
                currentComponent += g;
            }
        }
        componentsList.add(currentComponent); // Add the last component
        String[] components = componentsList.toArray(new String[0]);
        String output = "";
        for (int i = 0; i < components.length; i++) {
            String component = components[i];
            if (Arrays.asList(Constants.Primitives.stringPrimitives).contains(component)) {
                continue; // Skip string primitives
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
                    if (component.startsWith("\"") && component.endsWith("\"")) {
                        output += component + " ";
                    } else if (component.startsWith("'") && component.endsWith("'")) {
                        output += component + " ";
                    } else {
                        output += component + " ";
                    }
            }
        }
        return output.trim();
    }

    public static void main(String[] args) {
        String javaExpression = "public static String sampleVariable = \"Hello, World! public public \";";
        String pythonExpression = convertAlphabetVar(javaExpression);
        System.out.println("Python Expression: " + pythonExpression);
    }
}
