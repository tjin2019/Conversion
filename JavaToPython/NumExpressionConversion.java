package JavaToPython;

public class NumExpressionConversion {
    public static String convertNum(String expression) {
        /*
         * 3 Part process:
         * 1. Determine the base, the value, and the datatype
         * 2. Convert each of them individually
         * 3. Piece them back together
         */
        // 
        if (expression.contains("e") && !expression.substring(0, 2).equals("0x")) {

        } else if (expression.contains("p")) {

        } else {
            // part 1
            String base = "";
            int valueStartIndex;
            String value;
            String type;
            boolean isFloat = expression.contains(".");

            /* Types:
            - Java           Python
            - 0b (Binary) -> 0b
            - 0 (Octal) -> 0o
            - 0x (Hexadecimal) -> 0x (note: can also include p, so check that)
            */
            if (expression.substring(0, 1).equals(0)) {
                switch (expression.substring(1, 2).toLowerCase()) {
                    case "b":
                        base = "0b";
                        valueStartIndex = 2;
                    case "x":
                        base = "0x";
                        valueStartIndex = 2;
                    default:
                        base = "0";
                        valueStartIndex = 1;
                        
                }
                .replaceAll("^-+", "");
            type = expression.substring(expression.length()-1);
            if (type.matches("[a-zA-Z]+")) {
                case 
            } else {type = "d";}
            }
            return "";
        }
    }
}
