/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveProvider {
    static int[] field_b;
    static ProgressMessageDialog field_d;
    static QuickChatParameterType field_a;
    static String field_c;
    static String field_e;

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_b = null;
        field_e = null;
        field_c = null;
        if (param0 == 1007) {
          field_a = null;
          return;
        }
        field_b = (int[]) null;
        field_a = null;
    }

    abstract int getGroupRequestProgressPercent(int param0, int param1);

    abstract ArchiveIndex loadIndex(int param0);

    abstract byte[] takeGroupData(int param0, int param1);

    final static boolean hasAtMostOneBitSet(int param0, int param1) {
        if (param1 == 14) {
          return (param0 & -param0) == param0 ? true : false;
        }
        ArchiveProvider.clearStaticReferences(-87);
        return (param0 & -param0) == param0 ? true : false;
    }

    static {
        field_a = new QuickChatParameterType(14, 0, 4, 1);
        field_c = "Log in";
        field_e = "Hide lobby chat";
    }
}
