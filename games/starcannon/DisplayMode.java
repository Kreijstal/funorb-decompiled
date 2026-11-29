/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayMode {
    int field_e;
    int field_h;
    static Sprite[] field_f;
    static Sprite field_g;
    int field_d;
    static PcmStreamMixer field_k;
    static int field_l;
    static int[] field_c;
    int field_i;
    static String field_b;
    static int field_j;
    static String field_a;

    final static void detachKeyboardListeners(boolean param0, java.awt.Component param1) {
        param1.removeKeyListener(LeaderboardFilterAndInputState.field_c);
        if (param0) {
          return;
        }
        try {
          param1.removeFocusListener(LeaderboardFilterAndInputState.field_c);
          QuickChatHelpAndProjection.field_c = -1;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "jk.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_g = null;
        field_c = null;
        field_k = null;
        field_f = null;
        field_b = null;
        int var1 = -40 % ((param0 + 67) / 47);
    }

    static {
        field_b = null;
        field_a = "Mouse over an icon for details";
    }
}
