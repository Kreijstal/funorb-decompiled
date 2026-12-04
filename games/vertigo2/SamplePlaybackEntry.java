/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SamplePlaybackEntry extends IntrusiveNode {
    SamplePlaybackStream field_r;
    int field_p;
    static UiPanel field_o;
    static int[] field_n;
    IntrusiveNode field_q;
    static String field_s;

    final static void openAppletNavigationPage(String param0, boolean param1, java.applet.Applet param2) {
        try {
          java.net.URL var3 = null;
          Exception var3_ref = null;
          RuntimeException var3_ref2 = null;
          RuntimeException stackIn_6_0 = null;
          StringBuilder stackIn_6_1 = null;
          String stackIn_7_2 = null;
          StringBuilder stackIn_9_1 = null;
          String stackIn_10_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              var3 = new java.net.URL(param2.getCodeBase(), param0);
              var3 = ViewportSizingController.rewriteAppletNavigationUrl(param2, var3, 0);
              AppletNavigationSupport.openAppletBrowserUrl(var3.toString(), 16011, param1, param2);
              return;
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var3_ref = (Exception) (Object) decompiledCaughtException;
              var3_ref.printStackTrace();
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var3_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_6_0 = var3_ref2;
            stackIn_6_1 = new StringBuilder().append("gg.A(");
            if (param0 == null) {
              stackIn_7_2 = "null";
            } else {
              stackIn_7_2 = "{...}";
            }
            stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_10_2 = "null";
            } else {
              stackIn_10_2 = "{...}";
            }
            throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_s = null;
        field_o = null;
        field_n = null;
        if (param0 > -68) {
          field_n = (int[]) null;
        }
    }

    SamplePlaybackEntry(SamplePlaybackStream param0, IntrusiveNode param1) {
        try {
          this.field_r = param0;
          this.field_p = param0.getTargetVolume();
          this.field_q = param1;
          this.field_r.setVolume(DelegatingCanvas.field_e * this.field_p + 128 >> 8);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "gg.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_n = new int[5];
        field_s = "Pick up a paint pot by moving over it and then paint all the tiles purple! Be careful not to fall off the bottom of the level or you'll lose a life.";
    }
}
