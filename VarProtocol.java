// asssumptions: spaces actually mean something if your language has keywords that are right next to eachother 
// (as in keyword instance and keyword create and instancecreate is two keywords) then why
import java.util.Map;
import java.util.HashMap;
import java.util.Arrays; 
public class VarProtocol {
    public String initProtocol;
    public String[] varNames;
    public boolean requireInit;
    public String name;

    public VarProtocol() {
        this.name = "INTMD";
        this.initProtocol = "type name assign value";
        this.requireInit = false;
        this.varNames = new String[]{"int", "float"};
    }

    public VarProtocol(String name, String initProtocol, boolean requireInit, String[] varNames ) {
        this.name = name;
        this.initProtocol = initProtocol;
        this.requireInit = requireInit;
        this.varNames = varNames;
    }
    /**
     * Goal of this function: take an initialization expression and convert it into the protocol of this class.
     * @param initExpression
     * @param otherProtocol
     * @return
     */
    public String convertInitVar(String initExpression, VarProtocol otherProtocol) {
        /**
         * The assumption is that the expression is an initialization expression that is valid in the other protocol.
         * Step by step process:
         * 1. Split the expression into its components (by whitespace).
         * 2. Map the components to the otherProtocol's initProtocol.
         * 3. Loop through this.initProtocol and for each term, find the corresponding term in the otherProtocol's initProtocol and replace it with the corresponding component from the expression.
         * 3.5. If there are terms in the otherProtocol not present in this.initProtocol, then we will have to figure out what to do with them. For now, we will just ignore them.
         * 4. Return the new expression in the current protocol's format via conversion.
         */

        // Step 1: Split
        String[] components = initExpression.trim().split("\\s+");
        System.out.println("Components: " + Arrays.toString(components));
        // Step 2: Map the components to the otherProtocol's initProtocol.
        Map<String, String> compToOPMap = new HashMap<>();
        String[] oP = otherProtocol.initProtocol.trim().split("\\s+");
        System.out.println("Other Protocol: " + Arrays.toString(oP));
        for (int i = 0; i < components.length; i++) {
            compToOPMap.put(components[i], oP[i]);
        }

        // Step 3: Map the otherProtocol's initProtocol to the current protocol's initProtocol.
        String[] tP = this.initProtocol.trim().split("\\s+");
        String output = "";
        for (String term : tP) {
            if (compToOPMap.containsValue(term)) {
                for (Map.Entry<String, String> entry : compToOPMap.entrySet()) {
                    if (entry.getValue().equals(term)) {
                        output += entry.getKey() + " ";
                        break;
                    }
                }
            } else {
                output += term + " ";
            }
        }
        return output.trim();
    }

    public static String[] tokenize(String expression) {
        String[] charList = expression.trim().split("");
        for (String chr : charList) {
            
        }
        return null;
    }
}
