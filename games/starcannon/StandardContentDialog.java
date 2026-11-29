/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StandardContentDialog extends ContentTransitionDialog {
    static int field_gb;
    static String field_hb;
    static String field_fb;
    static String field_ib;

    final void replaceContent(int param0, UiWidget param1) {
        try {
          super.replaceContent(param0, param1);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "lc.GA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    StandardContentDialog(ModalDialogHost param0, UiWidget param1) {
        super(param0, param1, 33, 20, 30);
    }

    public static void clearContentDialogReferences(int param0) {
        field_fb = null;
        if (param0 == -11147) {
          field_ib = null;
          field_hb = null;
          return;
        }
        ResourceArchive var2 = (ResourceArchive) null;
        StandardContentDialog.loadStartupLogoFinalFrame(true, (ResourceArchive) null);
        field_ib = null;
        field_hb = null;
    }

    final static void loadStartupLogoFinalFrame(boolean param0, ResourceArchive param1) {
        Sprite var2 = null;
        int var3 = 0;
        int var4 = 0;
        try {
          if (param0) {
            field_ib = (String) null;
          }
          var2 = new Sprite(param1.getFileByName("final_frame.jpg", (byte) -76, ""), (java.awt.Component) ((Object) DialogMessagePane.field_E));
          var3 = var2.field_u;
          var4 = var2.field_v;
          LoginAccountCreationResources.pushRasterState(true);
          StartupAndTriangleRenderingSupport.field_a = new Sprite(var3, var4 * 3 / 4);
          StartupAndTriangleRenderingSupport.field_a.bindAsRenderTarget();
          var2.drawOpaque(0, 0);
          NodeHashTableWithCursor.field_g = new Sprite(var3, -StartupAndTriangleRenderingSupport.field_a.field_v + var4);
          NodeHashTableWithCursor.field_g.bindAsRenderTarget();
          var2.drawOpaque(0, -StartupAndTriangleRenderingSupport.field_a.field_v);
          NodeHashTableWithCursor.field_g.field_y = StartupAndTriangleRenderingSupport.field_a.field_v;
          AchievementUnlockNotice.popRasterTarget(-61);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "lc.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_fb = "Unfortunately your configuration doesn't support fullscreen mode.";
        field_ib = "Waiting for sound effects";
    }
}
