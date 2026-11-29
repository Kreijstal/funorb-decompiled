/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PulsePowerAndExclusiveText {
    static String field_b;
    static String field_a;
    static int[] field_c;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        if (param0 == 20342) {
          field_b = null;
          field_c = null;
          field_a = null;
          return;
        }
        PulsePowerAndExclusiveText.clearStaticReferences(85);
        field_b = null;
        field_c = null;
        field_a = null;
    }

    static {
        field_z = "be.A(";
        field_a = "EXCLUSIVE";
        field_b = "PULSE POWER:";
        field_c = new int[4];
    }
}
