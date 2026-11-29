/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextHotspotBounds extends IntrusiveNode {
    int field_k;
    int field_g;
    static String field_n;
    static volatile int field_f;
    int field_m;
    static String field_i;
    int field_l;
    int field_h;
    static String field_j;
    TextHotspotBounds field_o;

    final static void drawLoadingDialogToCanvas(java.awt.Canvas param0, byte param1) {
        try {
          if (11 == LoginScreenState.field_a) {
            RichTextWidget.clearStaticReferences((byte) -114);
          }
          int var2_int = -70 / ((-59 - param1) / 54);
          StatefulWidgetTheme.showLoadingProgressDialog(PowerupType.field_b, (byte) 86, CommonUiAndMeshRenderingSupport.field_a, LogoMeshAndSoftwareDrawing.field_a);
          ClientClockAndFramePresentation.drawRasterToCanvas(param0, 0, 0, -23466);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "oi.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void attachMouseListeners(java.awt.Component param0, int param1) {
        try {
          param0.addMouseListener(UsernameAndConfirmationResources.field_d);
          param0.addMouseMotionListener(UsernameAndConfirmationResources.field_d);
          if (param1 != 0) {
            java.awt.Component var3 = (java.awt.Component) null;
            TextHotspotBounds.attachMouseListeners((java.awt.Component) null, -115);
          }
          param0.addFocusListener(UsernameAndConfirmationResources.field_d);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "oi.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    TextHotspotBounds(int param0, int param1, int param2, int param3, int param4) {
        this.field_k = param3;
        this.field_g = param1;
        this.field_l = param4;
        this.field_h = param2;
        this.field_m = param0;
    }

    public static void clearTooltipAndInputReferences(boolean param0) {
        field_i = null;
        field_n = null;
        field_j = null;
        if (param0) {
          java.awt.Component var2 = (java.awt.Component) null;
          TextHotspotBounds.attachMouseListeners((java.awt.Component) null, 26);
        }
    }

    static {
        field_f = 0;
        field_n = "Log in / Create account";
        field_i = "BACK GUNS - Installs spread weapons onto the Nova Ray, covering its sides.";
        field_j = "Members";
    }
}
