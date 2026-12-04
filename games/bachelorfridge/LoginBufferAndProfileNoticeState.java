/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginBufferAndProfileNoticeState {
    static int field_d;
    static PacketBuffer field_a;
    String field_e;
    boolean field_c;
    String field_b;

    public static void clearLoginPacketScratchBuffer(boolean param0) {
        if (param0) {
          field_a = null;
          return;
        }
        Sprite[] var2 = (Sprite[]) null;
        LoginBufferAndProfileNoticeState.configureProfileSignInNotice(40, true, -118, (BitmapFont) null, -87, (String) null, -19, false, (Sprite[]) null, -15, -124, -124, (Sprite[]) null, -26, 29);
        field_a = null;
    }

    final static void configureProfileSignInNotice(int param0, boolean param1, int param2, BitmapFont param3, int param4, String param5, int param6, boolean param7, Sprite[] param8, int param9, int param10, int param11, Sprite[] param12, int param13, int param14) {
        if (param2 != 6106) {
          return;
        }
        try {
          LobbyGameLogoState.configureLobbyDialogTheme(param0, new InterfaceFrameSprites(param12), LabeledWidgetContainer.field_I, param6, QuickChatPhraseArchive.field_f, param3, param3, new InterfaceFrameSprites(param8), param14, false, DraggableWidgetContainer.field_I, NanoGameClock.field_c, param10, param6, TransformedCreatureSpriteBank.field_j, param4, param11, param4, ScavengerSpecial.field_v, param9);
          SpriteSampleOperator.showLoginPromptMenu(param13, param7, param5, param2 ^ -6107, param1);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gu.B(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ',' + param6 + ',' + param7 + ',' + (param8 != null ? "{...}" : "null") + ',' + param9 + ',' + param10 + ',' + param11 + ',' + (param12 != null ? "{...}" : "null") + ',' + param13 + ',' + param14 + ')');
        }
    }

    static {
    }
}
