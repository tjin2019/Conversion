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
    public static String[] convertHeader(String header, CVFlag cvf) {
        String[] components = header.trim().split("\\s+");
        String output = "";
        for (int i = 0; i < components.length; i++) {
            String component = components[i];
            switch (component) {
                case "public" -> cvf.addComment("public");
                case "private" -> cvf.addComment("private");
                case "protected" -> cvf.addComment("protected");
                case "static" -> cvf.addComment("static");
                case "volatile" -> cvf.addComment("volatile");
                case "transient" -> cvf.addComment("transient");
                case "final" -> cvf.addComment("final");
                default -> output += component + " ";
            }
        }
        String[] result = new String[2];
        String[] outputComponents = output.trim().split("\\s+");
        result[0] = outputComponents[0]; // Datatype
        result[1] = outputComponents[1]; // Variable name
        return result;
    }

    public static String convertValue(String type, String value, CVFlag cvf) {
        if (value.equals("null")) {return "None";}
        String strippedType = type;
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
                return NumExpressionConversion.convertNum(value, cvf);
            case "String", "char":
                return value;
            default:
                return value;
        }
    }

    public static String convertVariable(String expression, CVFlag cvf) {
        String[] partition = partitionVariableExpression(expression);
        String[] headerComponents = convertHeader(partition[0], cvf);
        String value = convertValue(headerComponents[0], partition[1], cvf);
        return headerComponents[1] + " = " + value;
    }
    public static void main(String[] args) {
        final String[] DECLARATIONS = {
       // byte
        "public static byte minByte = 0;",
        "static final byte MAX_BYTE = 127;",
        "private byte level = 5;",
        "protected byte mask = 0x0F;",
        "byte bits = 0b0101_0101;",
        "public volatile byte status = 1;",
        "transient byte retries = 3;",
        "final byte octalByte = 017;",
        "private static byte offset = 10;",
        "public byte channel = 8;",
 
        // short
        "public static short year = 2026;",
        "static final short MAX_SHORT = 32767;",
        "private short port = 8080;",
        "protected short minShort = 0;",
        "short hexShort = 0x7FF;",
        "public volatile short counter = 0;",
        "transient short width = 1920;",
        "final short height = 1080;",
        "private static short areaCode = 617;",
        "public short floors = 12;",
 
        // int
        "public static int age = 30;",
        "public static final int ANSWER = 42;",
        "private int population = 1_000_000;",
        "protected int color = 0xFF8800;",
        "int flags = 0b1010;",
        "public volatile int visitors = 250;",
        "transient int cacheSize = 512;",
        "final int permissions = 0755;",
        "private static int nextId = 1;",
        "public int maxInt = 2_147_483_647;",
 
        // long
        "public static long worldPopulation = 8_000_000_000L;",
        "static final long MAX_LONG = 9_223_372_036_854_775_807L;",
        "private long timestamp = 1_700_000_000L;",
        "protected long fileSize = 4_294_967_296L;",
        "long hexLong = 0xCAFEBABEL;",
        "public volatile long bytesRead = 0L;",
        "transient long startTime = 100L;",
        "final long lightSpeed = 299_792_458L;",
        "private static long serial = 123456789L;",
        "public long debt = 5000L;",
 
        // float
        "public static float temperature = 72.5f;",
        "static final float PI_F = 3.14159f;",
        "private float rate = 0.05f;",
        "protected float weight = 68.2f;",
        "float hexFloat = 0xA.0p2f;",
        "public volatile float speed = 55.0f;",
        "transient float ratio = 1.618f;",
        "final float gravity = 9.81f;",
        "private static float tax = 6.25f;",
        "public float tiny = 1.4e3f;",
 
        // double
        "public static double price = 19.99;",
        "public static final double E = 2.71828;",
        "private double avogadro = 6.022e23;",
        "protected double balance = 1500.75;",
        "double hexDouble = 0x1.8p1;",
        "public volatile double reading = 0.0;",
        "transient double average = 87.4;",
        "final double latitude = 42.36;",
        "private static double longitude = 71.06;",
        "public double huge = 1.0e308;",
 
        // char
        "public static char grade = 'A';",
        "static final char NEWLINE = '\\n';",
        "private char initial = 'J';",
        "protected char symbol = '$';",
        "char digit = '7';",
        "public volatile char state = 'R';",
        "transient char separator = ',';",
        "final char unicode = '\\u0041';",
        "private static char tab = '\\t';",
        "public char code = 90;",
 
        // boolean
        "public static boolean isActive = true;",
        "static final boolean DEBUG = false;",
        "private boolean isValid = true;",
        "protected boolean isLocked = false;",
        "boolean hasNext = true;",
        "public volatile boolean running = true;",
        "transient boolean isDirty = false;",
        "final boolean enabled = true;",
        "private static boolean initialized = false;",
        "public boolean isAdult = 30 >= 18;",
 
        // String
        "public static String name = \"Alice\";",
        "public static final String APP_NAME = \"Demo\";",
        "private String city = \"Boston\";",
        "protected String country = \"USA\";",
        "String greeting = \"Hello, World!\";",
        "public volatile String message = \"Ready\";",
        "transient String password = \"changeme\";",
        "final String path = \"/tmp/data\";",
        "private static String empty = \"\";",
        "public String nothing = null;",
 
        // arrays
        "public static int[] scores = {90, 85, 77};",
        "static final String[] COLORS = {\"red\", \"green\"};",
        "private double[] prices = new double[5];",
        "protected char[] vowels = {'a', 'e', 'i', 'o', 'u'};",
        "int[][] grid = new int[3][3];",
        "public long[] ids = {101L, 102L, 103L};",
        "transient boolean[] switches = {true, false};",
        "final float[] rates = {1.5f, 2.5f};",
        "private static byte[] data = new byte[8];",
        "public short[] sizes = {8, 10, 12};"
        };
        CVFlag cvf = new CVFlag();
        for (String declaration : DECLARATIONS) {
            String o = convertVariable(declaration, cvf);
            o = cvf.flagExpression(o);
            System.out.println(o);
            cvf.reset();
        }
    }
}
