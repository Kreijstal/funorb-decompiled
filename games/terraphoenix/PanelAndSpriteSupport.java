/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PanelAndSpriteSupport {
    static String field_a;
    static PlatformTaskDispatcher field_b;

    public static void clearPanelAndSpriteStatics(byte param0) {
        field_a = null;
        if (param0 != 53) {
          PanelAndSpriteSupport.buildFirstDecodedRgbSprite((byte) 52);
          field_b = null;
          return;
        }
        field_b = null;
    }

    final static int getSharedPanelHeight(int param0) {
        int var1 = -107 / ((param0 + 53) / 59);
        return BufferedRandomAccessFile.field_e;
    }

    final static Sprite buildFirstDecodedRgbSprite(byte param0) {
        int var4_int = 0;
        Sprite var4 = null;
        int var5 = Terraphoenix.field_V;
        int var1 = ArchiveRequest.field_p[0] * MidiNoteMask.field_m[0];
        byte[] var2 = ClientStartupAndLoginServices.field_b[0];
        int[] var3 = new int[var1];
        Sprite var4Lifetime1;
        for (var4_int = 0; var1 > var4_int; var4_int++) {
          var3[var4_int] = ProxyAuthenticationRequiredException.field_a[AppletAndClientServices.bitwiseAnd(255, (int) var2[var4_int])];
        }
        if (param0 > 92) {
          var4 = new Sprite(PasswordFieldStyle.field_A, MidiNoteMask.field_j, ConfirmedEmailAvailabilityValidator.field_s[0], DropTargetWidgetContainer.field_K[0], MidiNoteMask.field_m[0], ArchiveRequest.field_p[0], var3);
          SocketConnector.clearDecodedSpriteSheet((byte) 69);
          return var4;
        }
        PanelAndSpriteSupport.clearPanelAndSpriteStatics((byte) -126);
        var4Lifetime1 = new Sprite(PasswordFieldStyle.field_A, MidiNoteMask.field_j, ConfirmedEmailAvailabilityValidator.field_s[0], DropTargetWidgetContainer.field_K[0], MidiNoteMask.field_m[0], ArchiveRequest.field_p[0], var3);
        SocketConnector.clearDecodedSpriteSheet((byte) 69);
        return var4Lifetime1;
    }

    static {
        field_a = "Starting Turn ";
    }
}
