/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginCredentialKind {
    static int[] field_d;
    int field_b;
    static PlatformTaskDispatcher field_c;
    static boolean field_a;

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        int var1 = 74 % ((param0 + 51) / 55);
        field_d = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    LoginCredentialKind(int param0) {
        this.field_b = param0;
    }

    static {
    }
}
