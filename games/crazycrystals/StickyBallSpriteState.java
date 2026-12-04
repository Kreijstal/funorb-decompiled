/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StickyBallSpriteState {
    static RgbSprite field_b;
    static QuickChatParameterType field_a;
    static boolean[] field_c;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_c = null;
        if (param0 != 13) {
          StickyBallSpriteState.clearStaticReferences(-91);
          field_b = null;
          return;
        }
        field_b = null;
    }

    static {
        field_z = "qj.A(";
        field_a = new QuickChatParameterType(13, 0, 1, 0);
    }
}
