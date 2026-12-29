package JavaToPython;

import java.util.ArrayList;

public class ListConversion {
    /**
     * Divides a list expression into its components. (two for this one: one is the header, one is the list)
     * @param expression
     * @return
     */
    public String[] partition(String expression) {return null;}

    public String convert(String expression) {
        String[] partitions = partition(expression);
        String header = partitions[0];
        String list = partitions[1];
        String[] headerComponents = Helper.tokenizeVariableHeader(header);
        /* convert the header components*/
        

    }
}
