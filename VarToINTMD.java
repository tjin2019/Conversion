public class VarToINTMD {
    /**
     * Take a String that represents one variable expression and return a String in INTMD
     * @return
     */

    public VarToINTMD(String protocol) {
        
    }


    public static void main(String[] args) { 
        VarProtocol intmd = new VarProtocol();
        VarProtocol python = new VarProtocol("Python", "name assign value", true, new String[]{"int", "float"});
        System.out.println(python.convertInitVar("String x = \"Hello, World!\";", intmd));
    }
}