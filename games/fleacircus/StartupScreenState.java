/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupScreenState {
    static int field_b;
    static BufferedRandomAccessFile[] field_c;
    static int field_a;

    public static void clearStaticReferences(byte param0) {
        if (param0 <= 82) {
          StartupScreenState.clearStaticReferences((byte) 110);
          field_c = null;
          return;
        }
        field_c = null;
    }

    final static void setMenuTitleArtwork(RgbSprite param0, String param1, int param2) {
        try {
          DualLinkNode.field_k = param1;
          if (param2 != 0) {
            field_c = (BufferedRandomAccessFile[]) null;
          }
          GameAppletShell.field_b = param0;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "mc.A(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static boolean shouldShowStartupOrConnectionScreen(byte param0) {
        int var1 = -121 % ((-69 - param0) / 40);
        if (MarkerSliderPainter.field_k < 20) {
          return true;
        }
        if (!LevelBackgroundSprites.isClientReadyForGameplay(99)) {
          return true;
        }
        if (0 >= AccountDialogState.field_h) {
          return false;
        }
        if (!StripedProgressWidget.isConnectionAllowed(95)) {
          return true;
        }
        return false;
    }

    final static boolean hasAtMostOneSetBit(int param0, byte param1) {
        if (param1 == -124) {
          return (-param0 & param0) == param0 ? true : false;
        }
        field_b = -97;
        return (-param0 & param0) == param0 ? true : false;
    }

    static {
    }
}
