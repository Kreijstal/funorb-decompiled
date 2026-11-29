/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PreviousPageTextSupport {
    static int field_b;
    static String field_a;

    public static void clearStaticReferences(byte param0) {
        if (param0 >= -95) {
          field_a = (String) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static boolean isGameViewEnabled(int param0) {
        if (param0 != 12931) {
          field_b = 121;
          return true;
        }
        return true;
    }

    static {
        field_a = "Prev";
    }
}
