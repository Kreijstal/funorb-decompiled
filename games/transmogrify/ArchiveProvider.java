/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveProvider {
    static String field_a;
    static double field_d;
    static String field_c;
    static int field_b;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_a = null;
        if (param0 != -46) {
          field_c = (String) null;
        }
    }

    abstract ArchiveIndex loadIndex(int param0);

    abstract byte[] takeGroupData(int param0, int param1);

    abstract int getGroupRequestProgressPercent(int param0, int param1);

    static {
        field_z = "ih.C(";
        field_a = "Invalid password.";
        field_d = Math.atan2(1.0, 0.0);
        field_c = "Adding Monsters";
    }
}
