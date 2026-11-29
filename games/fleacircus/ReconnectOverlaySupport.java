/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ReconnectOverlaySupport {
    static long field_a;
    static String field_c;
    static int field_d;
    static int[] field_b;

    final static void drawDimmedDialogOverlay(boolean param0, byte param1) {
        if (param1 < 65) {
          ReconnectOverlaySupport.drawDimmedDialogOverlay(true, (byte) 62);
          SoundEffectPlayback.drawDialogOverlay(param0, true, 0);
          return;
        }
        SoundEffectPlayback.drawDialogOverlay(param0, true, 0);
    }

    public static void resetStaticState(int param0) {
        if (param0 < 116) {
          field_a = -109L;
          field_c = null;
          field_b = null;
          return;
        }
        field_c = null;
        field_b = null;
    }

    static {
        field_b = new int[40];
        field_a = 0L;
        field_d = 4852768;
        field_c = "Connection lost - attempting to reconnect";
    }
}
