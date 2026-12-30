package JavaToPython;

public class Constants {
    public static enum ConversionType {
        COMMENT,
        CONVERT
    }
    public class Settings {
        public static final boolean debug = false;
        public static ConversionType CVT = ConversionType.COMMENT; // COMMENT: comment anything that might require extra implementation
        //                                                            CONVERT: convert as much as it can, even if it requires workarounds
        public static boolean EXTRA_INFO = true; // if true, gives extra info that might've been lost during conversion via comments.
    }
    public class Primitives {
        public static final String[] numericPrimitives = {"byte", "short", "int", "long", "float", "double"};
        public static final String[] booleanPrimitives = {"boolean"};
        public static final String[] stringPrimitives = {"String", "char"}; // String is considered a primitive for this because it's convenient.
    }

}
