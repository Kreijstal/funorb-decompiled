/*
 * Decompiled by CFR-JS 0.4.0.
 */
class StatusMessageDialogSupport extends DualLinkNode {
    static String field_v;
    static java.awt.Font field_t;
    static int field_w;
    static int[] field_u;
    static String field_x;
    static GameMenuScreen[] field_y;

    StatusMessageDialogSupport() {
    }

    final static void showStatusMessageDialog(String param0, int param1) {
        int var2_int = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        try {
          DialogMessagePane.field_I.field_S = param0;
          DisplayNameAndLobbySupport.field_c = true;
          var2_int = TextLayout.field_g.field_i;
          var3 = TextLayout.field_g.field_d;
          var4 = DialogMessagePane.field_I.field_z.textHeight(param0, 272, DialogMessagePane.field_I.field_qb);
          if (param1 != -19615) {
            StatusMessageDialogSupport.discardDeclaredStaticReferences(-30);
          }
          var5 = -(var4 / 2) + 7 + (-110 + var3 / 2);
          ReflectionCheckRequest.field_v.setBoundsAndResetScroll(77, 320, -120 + var3 - var5 * 2, var5, (-320 + var2_int) / 2);
          ReflectionCheckRequest.field_v.field_Bb = HighscoreSummaryRow.createGradientNineSliceFrame(ReflectionCheckRequest.field_v.field_db, 3, 0, 2105376, 11579568, 8421504);
          DialogMessagePane.field_I.setBoundsAndResetScroll(125, -48 + ReflectionCheckRequest.field_v.field_Fb, -20 + (ReflectionCheckRequest.field_v.field_db - 24), 16, 24);
          MenuProjectionAndPointerState.field_c.setBoundsAndResetScroll(79, 80, 24, -44 + ReflectionCheckRequest.field_v.field_db, 120);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "fh.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void discardDeclaredStaticReferences(int param0) {
        field_u = null;
        int var1 = -58 / ((-23 - param0) / 51);
        field_t = null;
        field_x = null;
        field_y = null;
        field_v = null;
    }

    static {
        field_w = 0;
        field_v = "<col=ee9d32>Items - Blocks 2/2</col>";
        field_x = "Invite only";
        field_y = new GameMenuScreen[23];
        field_u = new int[8192];
    }
}
