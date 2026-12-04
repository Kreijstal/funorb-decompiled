/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginRequestType {
    int field_b;
    static String[] field_a;

    LoginRequestType(int param0) {
        this.field_b = param0;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != 19) {
          return;
        }
        field_a = null;
    }

    static {
        field_a = new String[]{null, "Or click", "Or click", "Or click", "Or click", "Or click", "Or click", "Or click"};
    }
}
