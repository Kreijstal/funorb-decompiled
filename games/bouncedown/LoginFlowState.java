/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginFlowState {
    static QuickChatCommandType field_c;
    static RgbSprite[] field_d;
    static QuickChatCommandType field_b;
    static int field_a;

    public static void clearStaticReferences(int param0) {
        if (param0 != 1) {
          return;
        }
        field_d = null;
        field_c = null;
        field_b = null;
    }

    final static void resetLoginFlow(int param0) {
        WidgetTheme.field_g = false;
        LoginCredentials.field_b = false;
        NineSliceSprite.setPendingClientAction(115, -1);
        int var1 = -119 % ((-17 - param0) / 32);
        RichTextWidget.field_F = PanelSpriteFactory.field_a;
        DialWidget.field_B = PanelSpriteFactory.field_a;
    }

    static {
        field_c = new QuickChatCommandType(0, 2, 2, 1);
        field_b = new QuickChatCommandType(11, 0, 1, 2);
        field_a = 4;
    }
}
