/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayNameValidationCallback {
    static int field_a;
    private static String field_z;

    final static void applyNameValidationResult(boolean param0, int param1) {
        CacheEntry.field_l.setValidationResult(param0, false);
        if (param1 != -24522) {
          field_a = 118;
        }
    }

    static {
        field_z = "sc.A(";
        field_a = 0;
    }
}
