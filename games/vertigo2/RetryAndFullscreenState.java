/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RetryAndFullscreenState extends LobbyAndChatMessages {
    static int field_j;
    static ChatMessage[] field_l;
    static int field_m;
    static boolean field_o;
    static java.awt.Frame field_k;
    static String field_n;

    final static void setSoftwareRasterTarget(int param0, int[][] param1) {
        if (param0 != 0) {
          return;
        }
        try {
          HighscoreSummaryRow.field_e = param1;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "eo.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_k = null;
        field_l = null;
        field_n = null;
        if (param0 != 0) {
          field_k = (java.awt.Frame) null;
        }
    }

    static {
        field_j = 0;
        field_o = true;
        field_n = "Try again";
    }
}
