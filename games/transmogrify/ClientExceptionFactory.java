/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientExceptionFactory {
    static int field_b;
    static String field_a;
    static IntrusiveDeque field_e;
    static Sprite field_c;
    static Boolean field_f;
    static int field_d;

    final static ContextualRuntimeException wrapClientException(Throwable param0, String param1) {
        ContextualRuntimeException var2 = null;
        if (!(param0 instanceof ContextualRuntimeException)) {
          var2 = new ContextualRuntimeException(param0, param1);
        } else {
          var2 = (ContextualRuntimeException) ((Object) param0);
          var2.field_a = var2.field_a + ' ' + param1;
        }
        return var2;
    }

    public static void resetStaticState(int param0) {
        field_e = null;
        field_c = null;
        field_f = null;
        field_a = null;
        if (param0 != 807) {
          field_d = 119;
        }
    }

    final static void drawLoadingDialog(int param0, String param1, boolean param2, float param3) {
        if (param0 < 57) {
          return;
        }
        try {
          if (QueuedPayloadRequest.field_m == null) {
            QueuedPayloadRequest.field_m = new ProgressDialog(ResourceArchive.field_f, DisplayNameAndMenuLayout.field_c);
            ResourceArchive.field_f.showDialog((UiWidget) (QueuedPayloadRequest.field_m), (byte) -71);
          }
          QueuedPayloadRequest.field_m.setProgress(param2, param1, (byte) -27, param3);
          SoftwareRasterizer.clearRaster();
          LoginMethod.drawRootWidgetTree(-111, true);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "ch.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_a = "Play free version";
        field_e = new IntrusiveDeque();
    }
}
