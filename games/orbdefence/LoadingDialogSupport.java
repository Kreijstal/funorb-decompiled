/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoadingDialogSupport {
    static String field_b;
    static int field_a;

    final static void showLoadingProgressDialog(String param0, int param1, float param2, boolean param3) {
        try {
          if (AccountDialogAndAgeSupport.field_c == null) {
            AccountDialogAndAgeSupport.field_c = new ProgressDialog(AccountModalState.field_d, AccountModalState.field_a);
            AccountModalState.field_d.showDialog((byte) 74, (UiWidget) (AccountDialogAndAgeSupport.field_c));
          }
          AccountDialogAndAgeSupport.field_c.setProgress(param3, param0, param2, 2113632);
          SoftwareRasterizer.clearRaster();
          FullscreenAndDialogSupport.drawAccountDialogLayers(true, param1);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "ih.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 > -121) {
          LoadingDialogSupport.clearStaticReferences(5);
          field_b = null;
          return;
        }
        field_b = null;
    }

    static {
        field_b = "You cannot afford this turret";
        field_a = 0;
    }
}
