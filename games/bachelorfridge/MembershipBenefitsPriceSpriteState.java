/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MembershipBenefitsPriceSpriteState {
    static int[] field_d;
    static InterfaceFrameSprites field_b;
    static String field_e;
    static int[] field_a;
    static Sprite field_c;
    private static String field_z;

    public static void releaseStatics(byte param0) {
        field_c = null;
        if (param0 < 77) {
          return;
        }
        field_b = null;
        field_a = null;
        field_e = null;
        field_d = null;
    }

    static {
        field_z = "st.A(";
        field_d = new int[]{20, 30, 50, 100};
        field_e = "Right click a creature to view stats";
    }
}
