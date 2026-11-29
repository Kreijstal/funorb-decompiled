/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CameraDepthAndAccountState {
    static QuickChatPhraseCache field_a;
    static SoundCache field_d;
    static String field_b;
    static int[] field_c;

    final static void pollAccountDialogInput(byte param0, int param1) {
        ClientRasterAndDialogState.pollAccountDialogResult(false);
        if (param0 > -56) {
          field_a = (QuickChatPhraseCache) null;
        }
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_b = null;
        field_c = null;
        field_a = null;
        if (param0 != 8192) {
          field_a = (QuickChatPhraseCache) null;
        }
    }

    static {
        field_b = "Connection lost. <%0>";
        field_c = new int[8192];
    }
}
