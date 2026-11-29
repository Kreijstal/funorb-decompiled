/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuPageState {
    static AccountRequestState field_d;
    static int field_e;
    static RgbSprite field_a;
    static int field_c;
    static String field_b;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        if (param0 != -17218) {
          field_b = (String) null;
          field_d = null;
          return;
        }
        field_d = null;
    }

    static {
        field_z = "kf.A(";
        field_e = -1;
        field_d = new AccountRequestState();
        field_a = new RgbSprite(540, 140);
        field_b = "Name is available";
    }
}
