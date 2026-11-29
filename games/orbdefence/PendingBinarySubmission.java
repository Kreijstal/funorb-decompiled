/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingBinarySubmission extends IntrusiveNode {
    static IntrusiveDeque field_h;
    static int[] field_g;
    static PcmStreamMixer field_f;
    static int field_i;

    public static void clearDeclaredStaticReferences(int param0) {
        field_f = null;
        field_g = null;
        field_h = null;
        if (param0 != -26818) {
          PendingBinarySubmission.clearDeclaredStaticReferences(-3);
        }
    }

    private PendingBinarySubmission() throws Throwable {
        throw new Error();
    }

    static {
        field_g = new int[9];
        field_h = new IntrusiveDeque();
        field_i = -1;
    }
}
