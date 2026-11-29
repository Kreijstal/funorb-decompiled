/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ScrollingCircleRenderer {
    static int field_a;
    static String field_c;
    static String field_b;
    static Sprite[] field_d;

    final static void drawScrollingCircleClusters(int param0, boolean param1) {
        ScrollingCircleCluster var2 = null;
        int var3 = 0;
        int var4 = Torquing.field_u;
        try {
          if (FramedPanelLayer.isGameFeatureEnabled(-22426, 0)) {
            param0 = 6;
          }
          var2 = (ScrollingCircleCluster) (StandardContentDialog.field_Y.beginBackward(0));
          while (var2 != null) {
            if (~var2.field_p != ~param0) {
              var2.rasterizeCircleCluster(param0, !param1 ? true : false);
            }
            var3 = var2.field_r;
            if (4 == param0) {
              var3 = var2.field_r >> 2;
            }
            if (param0 == 7) {
              var3 = (var2.field_n + 480) * var2.field_r / 1920;
            }
            var2.field_j.drawWithOpacity(var2.field_l >> 2, 0, var3);
            var2 = (ScrollingCircleCluster) (StandardContentDialog.field_Y.nextBackward(-24059));
          }
          if (!param1) {
            ScrollingCircleRenderer.clearStaticReferences(-39);
            return;
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "nc.B(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 < 53) {
          return;
        }
        field_d = null;
        field_c = null;
        field_b = null;
    }

    static {
        field_b = "Circuitous Route";
        field_c = "Skin";
    }
}
