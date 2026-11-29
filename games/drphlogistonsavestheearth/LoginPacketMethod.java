/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginPacketMethod {
    static QuickChatParameterType field_d;
    static String field_g;
    static IndexedSprite[] field_b;
    int field_c;
    static RgbSprite field_e;
    static int field_a;
    static String field_f;

    public final String toString() {
        throw new IllegalStateException();
    }

    LoginPacketMethod(int param0) {
        this.field_c = param0;
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        if (param0 <= 55) {
          return;
        }
        field_e = null;
        field_f = null;
        field_g = null;
        field_b = null;
    }

    static {
        field_g = "Next";
        field_a = 0;
        field_f = "Unable to connect to the data server. Please check any firewall you are using.";
        field_d = new QuickChatParameterType(8, 0, 4, 1);
    }
}
