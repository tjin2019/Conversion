package JavaToPython;

public class VarTypeDetect {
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
        String javaExpression = "public static boolean sampleVariable = \"Hello, World! public public \";";
        String varType = detectVarType(javaExpression);
        System.out.println("Variable Type: " + varType);
    }
}
