/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveProvider {
    static ValidationResultCode field_b;
    static int[] field_a;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 >= -37) {
          field_a = (int[]) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    abstract byte[] takeGroupData(int param0, boolean param1);

    abstract ArchiveIndex loadIndex(byte param0);

    abstract int getGroupRequestProgressPercent(int param0, int param1);

    static {
        field_z = "pe.A(";
        field_a = new int[8192];
        field_b = new ValidationResultCode();
    }
}
