/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ProgressLoadRequest extends IntrusiveNode {
    int field_h;
    int[] field_j;
    boolean field_i;

    final static void drawOverlayMenuFrameAndRows(boolean param0) {
        int var1 = 0;
        int var2 = 0;
        int var1Lifetime1;
        int var2Lifetime1;
        if (param0) {
          var1 = jj.c(32059);
          var2 = kf.a(false);
          FullscreenNoticeType.field_a.drawFrame(var2 + (StatefulWidgetStyle.field_B << 1), hg.field_rb - lg.field_i, var1 + (lg.field_i << 1), -StatefulWidgetStyle.field_B + DirectByteStorage.field_i, 7453);
          CursorBackedSecondaryDeque.drawOverlayMenuRows(0);
          return;
        }
        ProgressLoadRequest.resetLoginPanel(-114);
        var1Lifetime1 = jj.c(32059);
        var2Lifetime1 = kf.a(false);
        FullscreenNoticeType.field_a.drawFrame(var2Lifetime1 + (StatefulWidgetStyle.field_B << 1), hg.field_rb - lg.field_i, var1Lifetime1 + (lg.field_i << 1), -StatefulWidgetStyle.field_B + DirectByteStorage.field_i, 7453);
        CursorBackedSecondaryDeque.drawOverlayMenuRows(0);
    }

    final static void resetLoginPanel(int param0) {
        int var1 = 70 % ((-93 - param0) / 33);
        String var2 = (String) null;
        cd.replaceLoginPanel("", -38, (String) null);
    }

    ProgressLoadRequest() {
    }

    static {
    }
}
