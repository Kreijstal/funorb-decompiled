/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatParameterType {
    static boolean field_d;
    static Sprite[] field_b;
    static int field_c;
    int field_a;
    int field_e;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 != 33) {
          field_b = (Sprite[]) null;
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    QuickChatParameterType(int param0, int param1, int param2, int param3) {
        this.field_a = param3;
        this.field_e = param0;
    }

    static {
        field_c = 33;
    }
}
