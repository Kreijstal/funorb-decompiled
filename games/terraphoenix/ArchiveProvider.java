/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveProvider {
    static String field_b;
    static String field_e;
    static boolean field_c;
    static String field_a;
    static int field_d;
    private static String field_z;

    abstract byte[] takeGroupData(int param0, int param1);

    abstract ArchiveIndex loadIndex(byte param0);

    abstract int getGroupRequestProgressPercent(int param0, int param1);

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        if (param0 >= -47) {
          ArchiveProvider.clearStaticReferences((byte) -117);
          field_b = null;
          field_a = null;
          return;
        }
        field_b = null;
        field_a = null;
    }

    static {
        field_z = "uj.B(";
        field_b = "OVER <%0>";
        field_e = "BDA-E";
        field_a = "Fullscreen";
        field_c = false;
        field_d = 0;
    }
}
