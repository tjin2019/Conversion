package JavaToPython;

public class PVarConversion {
    public static String convertPVar(String expression) {
        String type = Helper.detectVarType(expression);
        String output = "";
        switch (type) {
            case "B":
                output = BooleanVarConversion.convertBooleanVar(expression);
                break;
            case "N":
                output = NumericVarConversion.convertIntVar(expression);
                break;
            case "A":
                output = AlphabetVarConversion.convertAlphabetVar(expression);
                break;
            default:
                output = expression; // If the type is not recognized, return the original expression
        }
        return output;
    }
    public static void main(String[] args) {
        String javaExpression = "String type = VarTypeDetect.detectVarType(expression);";
        String pythonExpression = convertPVar(javaExpression);
        System.out.println("Python Expression: " + pythonExpression);
    }
}
