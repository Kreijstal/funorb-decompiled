/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountDialogState {
    static OverlayUiTheme field_a;
    static int field_b;
    static int[] field_d;
    static String field_e;
    static StandardContentDialog field_f;
    static MouseHandler field_c;

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          field_c = null;
          field_f = null;
          field_d = null;
          field_e = null;
          field_a = null;
          return;
        }
        field_f = (StandardContentDialog) null;
        field_c = null;
        field_f = null;
        field_d = null;
        field_e = null;
        field_a = null;
    }

    final static void queueAccountPageAction(String param0, int param1) {
        try {
          PendingProgressSubmission.field_o = param0;
          MeshDepthBuckets.setPendingAccountDialogAction(param1, (byte) -72);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "sf.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static boolean hasOpenDialog(boolean param0) {
        if (param0) {
          return true;
        }
        if (SingleChildWidgetContainer.field_z == null) {
          return false;
        }
        if (null == SingleChildWidgetContainer.field_z.getTopOpenDialog((byte) -92)) {
          return false;
        }
        return true;
    }

    static {
        field_a = new OverlayUiTheme();
        field_e = "OK";
        field_d = new int[128];
        field_c = new MouseHandler();
    }
}
