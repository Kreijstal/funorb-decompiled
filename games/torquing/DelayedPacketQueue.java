/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DelayedPacketQueue {
    static IntrusiveDeque field_c;
    static char[] field_b;
    static String field_a;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        if (param0 > 86) {
          field_a = null;
          field_b = null;
          field_c = null;
          return;
        }
        field_c = (IntrusiveDeque) null;
        field_a = null;
        field_b = null;
        field_c = null;
    }

    static {
        field_z = "qe.A(";
        field_b = new char[]{(char)91, (char)93, (char)35};
        field_a = "MINE";
    }
}
