/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ActiveDefenceRunState {
    static DefenceRun field_c;
    static int field_a;
    static AudioOutput field_b;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_b = null;
        if (param0 < 35) {
          ActiveDefenceRunState.clearStaticReferences(50);
        }
    }

    static {
        field_z = "wf.A(";
        field_a = 2;
    }
}
