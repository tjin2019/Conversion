package JavaToPython;

import java.util.ArrayList;

public class Helper {

    public static String partitionVariable(String variableExpression) {return null;}
    public static String[] tokenizeVariableHeader(String header) {
        return header.split("\\s+");
    }
    public static String[] convertVariableValue(String value, String type) {
        switch (type) {
            case "B":
                return new String[]{value};
            case "N":
                return new String[]{value};
            case "A":
                return new String[]{value};
            default:
                return new String[]{value};
        }
    }
    public static String detectVarType(String expression) {
        String[] components = expression.trim().substring(0, expression.trim().length()-1).split("\\s+");
        for (String component : components) {
            if (component.equals("boolean")) {
                return "B";
            } else if (component.equals("byte") || component.equals("short") || component.equals("int") || component.equals("long") || component.equals("float") || component.equals("double")) {
                return "N";
            } else if (component.equals("String") || component.equals("char")) {
                return "A";
            }
        }
        return "C";
    }

    public static void main(String[] args) {
        String[] o = tokenizeVariableHeader("public static boolean sampleVariable");
        for (String a : o) {
            System.out.println(a);
        }
    }
}
