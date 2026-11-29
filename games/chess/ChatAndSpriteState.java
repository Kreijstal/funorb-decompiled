/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatAndSpriteState {
    static int field_b;
    static int field_g;
    static String field_c;
    static byte[][] field_d;
    static String field_h;
    static LobbyWidget field_i;
    static RgbSprite field_a;
    static boolean field_e;
    static String field_f;

    final static void drawQuickChatHelpOverlay(boolean param0, boolean param1) {
        if (!param0) {
          if (null != ChessReplayButton.field_x) {
            SoftwareRasterizer.darkenRectangleHalf(SoftwareRasterizer.field_i, SoftwareRasterizer.field_a, SoftwareRasterizer.field_j - SoftwareRasterizer.field_i, -SoftwareRasterizer.field_a + SoftwareRasterizer.field_b);
            ChessReplayButton.field_x.drawWidgetFromRoot(param0, param1);
          }
          return;
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -14) {
          return;
        }
        field_f = null;
        field_h = null;
        field_c = null;
        field_d = (byte[][]) null;
        field_i = null;
        field_a = null;
    }

    static {
        field_c = "Waiting for music";
        field_g = 0;
        field_h = "This private message is prefixed with \"<col=9090FF>To <%1>:</col>\" on your screen.<br>On <%1>'s screen, it will be prefixed with \"<col=FF6060>From <%0>:</col>\", which is<br>a different length and may leave less room for the message itself.<br><br>This shading covers the area which is not available on <%1>'s screen.<br>Provided your message fits to the left of the shaded area,<br><%1> should be able to see it in full.<br><br>(Note: this may be inaccurate if <%1> is playing in a different<br>language from you.)";
        field_e = true;
        field_f = "Close";
    }
}
