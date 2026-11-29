/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatParameterType {
    static int[] field_d;
    static String field_b;
    int field_a;
    int field_c;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 != 15917) {
          return;
        }
        field_d = null;
    }

    QuickChatParameterType(int param0, int param1, int param2, int param3) {
        this.field_a = param3;
        this.field_c = param0;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_b = "Email: ";
    }
}
