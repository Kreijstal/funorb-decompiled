/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountValidationError {
    static int field_a;
    static int field_c;
    static ResourceArchive field_b;
    static ResourceArchive field_e;
    static int field_d;

    public final String toString() {
        throw new IllegalStateException();
    }

    static int bitwiseOr(int param0, int param1) {
        return param0 | param1;
    }

    public static void clearStaticReferences(int param0) {
        field_e = null;
        field_b = null;
        int var1 = 122 / ((-61 - param0) / 56);
    }

    static {
        field_a = 0;
    }
}
