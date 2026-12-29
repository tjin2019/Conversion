package JavaToPython;

import java.util.Arrays;

public class VarConversion {
    public static String[] partitionVariableExpression(String expression) {
        String[] partitions = expression.trim().substring(0, expression.trim().length()-1).split("=");
        String header = partitions[0].trim();
        String value = partitions[1].trim();
        return new String[]{header, value};
    }
    /**
     * Converts a Java variable header to a Python variable header by removing access modifiers, non-access modifiers, and primitive types.
     * @param header The Java variable header to be converted.
     * @return A String array containing 2 elements - the datatype (in java) and the variable name.
     */
    public static String[] convertHeader(String header) {
        String[] components = header.trim().split("\\s+");
        String output = "";
        for (int i = 0; i < components.length; i++) {
            String component = components[i];
            switch (component) {
                case "public", "private", "protected":
                    continue; // Skip access modifiers
                case "static", "volatile", "transient", "final":
                    continue; // Skip variable non-access modifiers
                default:
                    output += component + " ";
            }
        }
        String[] result = new String[2];
        String[] outputComponents = output.trim().split("\\s+");
        result[0] = outputComponents[0]; // Datatype
        result[1] = outputComponents[1]; // Variable name
        return result;
    }

    public static String convertValue(String type, String value) {
        String strippedType = type;
        boolean list = false;
        if (type.substring(type.length()-2).equals("[]")) {
            strippedType = type.substring(0, type.length()-2);
            value = "[" + value.substring(1, value.length()-1) + "]"; // Remove brackets and add list brackets
        }
        switch (strippedType) {
            case "boolean":
                while (value.contains("true") || value.contains("false") || value.contains("null")) {
                    value = value.replace("true", "True").replace("false", "False").replace("null", "None");
                }
                return value;
            case "byte", "short", "int", "long", "float", "double":
                
                return value;
            case "String", "char":
                return value;
            default:
                return value;
        }
    }

    public static String convertVariable(String expression) {
        String[] partition = partitionVariableExpression(expression);
        String[] headerComponents = convertHeader(partition[0]);
        String value = convertValue(headerComponents[0], partition[1]);
        return headerComponents[1] + " = " + value;
    }
    public static void main(String[] args) {
        final String[] DECLARATIONS = {
            "public static int age = 30;",
            "public static final double PRICE = 19.99;",
            "final float temperature = 72.5f;",
            "private volatile long population = 8_000_000_000L;",
            "transient short year = 2026;",
            "static byte level = 5;",
            "protected final char grade = 'A';",
            "public volatile boolean isActive = true;",
            "public static String name = \"Alice\";",
            "private transient int[] scores = {90, 85, 77};"
        };
        for (String declaration : DECLARATIONS) {
            String o = convertVariable(declaration);
            System.out.println(o);
        }
    }
}
