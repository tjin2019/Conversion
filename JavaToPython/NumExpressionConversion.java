package JavaToPython;

public class NumExpressionConversion {
    public static String convertNum(String expression, CVFlag cvf) {
        // negative signs are unary operators, and so we're not considering them here (mostly)
        /*
         * 3 Part process:
         * 1. Determine the base, the value, and the datatype
         * 2. Convert each of them individually
         * 3. Piece them back together
         */
        String strippedExpression = expression;
        String output;
        String type = expression.substring(expression.length()-1);
        if (type.matches("[a-zA-Z]+")) {
            switch (type.toUpperCase()) {
                case "F", "D":
                    if (!strippedExpression.substring(0, 2).equals("0x")) {
                        strippedExpression = strippedExpression.substring(0, strippedExpression.length()-1);
                    }
                    break;
                case "L":
                    strippedExpression = strippedExpression.substring(0, strippedExpression.length()-1);
                default:
                    // do nothing
            }
        } 
        if (expression.matches(".*[^a-fl-pxA-FL-PX0-9_.].*")) {
            cvf.flag = CVFlag.FlagType.COMMENTED;
            cvf.addError("SyntaxError: cannot convert");
        }
        if (expression.contains("e") && (expression.length() < 2 || !expression.substring(0, 2).equals("0x"))) { // Scientific Notation (ignore leading zeroes)
            String magnitude;
            String precision;
            String mSign = "";
            String[] partition = strippedExpression.split("e");
            magnitude = partition[1];
            precision = partition[0];
            if (magnitude.substring(0,1).equals("-")) {
                mSign = "-";
                magnitude = magnitude.substring(1);
            }
            output = precision.replaceAll("^0+", "") + "e" + mSign + magnitude.replaceAll("^0+", "");
        } else if (expression.contains("p")) { // Java Hex float (ignore leading zeroes)
            String magnitude;
            String precision;
            String mSign = "";
            String[] partition = strippedExpression.substring(2).split("p");
            magnitude = partition[1];
            precision = partition[0];
            if (magnitude.substring(0,1).equals("-")) {
                mSign = "-";
                magnitude = magnitude.substring(1);
            }
            output = precision.replaceAll("^0+", "") + "p" + mSign + magnitude.replaceAll("^0+", "");
        } else {
            // part 1
            String base = "";
            int valueStartIndex = 0;
            String value;
            boolean isFloat = expression.contains(".");

            /* Types:
            - Java           Python
            -   (Decimal) -> 
            - 0b (Binary) -> 0b
            - 0 (Octal) -> 0o
            - 0x (Hexadecimal) -> 0x 
            */
            if (strippedExpression.substring(0, 1).equals("0")) {
                if (strippedExpression.length() > 1) {
                    switch (strippedExpression.substring(1, 2).toLowerCase()) {
                        case "b":
                            base = "0b";
                            valueStartIndex = 2;
                            break;
                        case "x":
                            base = "0x";
                            valueStartIndex = 2;
                            break;
                        default:
                            if (!isFloat) {
                                base = "0o";
                                valueStartIndex = 1;
                                break;
                            }
                            
                    }
                }
            }
            value = strippedExpression.substring(valueStartIndex);
            output = base + value;
        }

        if (output.contains("p")) {
            if (Constants.Settings.CVT == Constants.ConversionType.COMMENT) {
                cvf.setFlag(CVFlag.FlagType.COMMENTED);
                cvf.addComment("Python doesn't natively support hexadecimal floats");

            } else {
                cvf.addComment("Python doesn't natively support hexadecimal floats; converted via float.fromhex()");
                output = "float.fromhex(\"" + output + "\")";
            }
        }

        return output;
    }
}
