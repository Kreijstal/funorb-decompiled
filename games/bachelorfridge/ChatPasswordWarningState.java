/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatPasswordWarningState {
    static String field_b;
    static boolean field_c;
    static String[] field_a;
    private static String field_z;

    public static void releaseStatics(int param0) {
        if (param0 != 3) {
          field_b = (String) null;
          field_a = null;
          field_b = null;
          return;
        }
        field_a = null;
        field_b = null;
    }

    static {
        field_z = "qo.A(";
        field_a = new String[3];
        field_c = true;
        field_b = "You appear to be telling someone your password - please don't!";
    }
}
