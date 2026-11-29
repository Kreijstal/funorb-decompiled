/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatParameterType {
    int field_c;
    static Sprite[] field_a;
    int field_b;

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 != -14) {
          field_a = (Sprite[]) null;
        }
    }

    QuickChatParameterType(int param0, int param1, int param2, int param3) {
        this.field_c = param0;
        this.field_b = param3;
    }

    static {
    }
}
