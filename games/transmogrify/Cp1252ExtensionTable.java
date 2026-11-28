/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Cp1252ExtensionTable {
    static char[] field_a;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 <= 6) {
          Cp1252ExtensionTable.clearStaticReferences((byte) -19);
        }
    }

    static {
        field_z = "af.A(";
        field_a = new char[]{(char)8364, (char)0, (char)8218, (char)402, (char)8222, (char)8230, (char)8224, (char)8225, (char)710, (char)8240, (char)352, (char)8249, (char)338, (char)0, (char)381, (char)0, (char)0, (char)8216, (char)8217, (char)8220, (char)8221, (char)8226, (char)8211, (char)8212, (char)732, (char)8482, (char)353, (char)8250, (char)339, (char)0, (char)382, (char)376};
    }
}
