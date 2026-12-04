/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ContactSortAndLevelState {
    static int field_c;
    static String field_a;
    static IntrusiveDeque field_b;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != -20012) {
          ContactSortAndLevelState.clearStaticReferences(-77);
          field_b = null;
          return;
        }
        field_b = null;
    }

    static {
        field_z = "df.A(";
    }
}
