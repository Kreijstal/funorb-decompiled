/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class id extends IntrusiveNode {
    static LoginHandshakeStage field_i;
    static boolean field_g;
    int[] field_h;

    public static void clearStaticReferences(byte param0) {
        field_i = null;
        if (param0 != -72) {
          field_i = (LoginHandshakeStage) null;
        }
    }

    private id() throws Throwable {
        throw new Error();
    }

    static {
        field_i = new LoginHandshakeStage();
    }
}
