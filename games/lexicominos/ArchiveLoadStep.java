/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveLoadStep {
    static String field_a;
    static PlatformTaskDispatcher field_g;
    int field_i;
    String field_f;
    String field_b;
    String field_e;
    ResourceArchive field_d;
    static String field_h;
    static int field_c;

    final static TileDropComponent[] initializeTileDropHeap(int param0, IntrusiveDeque param1) {
        int incrementValue$0 = 0;
        TileDropComponent[] stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        TileDropComponent[] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        TileDropComponent var4 = null;
        TileFallConstraint var5 = null;
        int var6 = 0;
        var6 = Lexicominos.field_L ? 1 : 0;
        try {
          var2 = new TileDropComponent[param1.size(2)];
          var3 = param0;
          var4 = (TileDropComponent) (param1.beginForward(true));
          while (null != var4) {
            var4.field_i = var3;
            incrementValue$0 = var3;
            var3++;
            var2[incrementValue$0] = var4;
            var5 = (TileFallConstraint) (var4.field_k.beginForward(true));
            while (var5 != null) {
              while (null != var5.field_k.field_m) {
                var5.field_k = var5.field_k.field_m;
              }
              if (var5.field_k == var4) {
                var5.unlink((byte) -121);
              } else {
                if (var5.field_k.field_r != var4) {
                  var5.field_k.field_r = var4;
                  var5.field_k.field_t = var5;
                } else {
                  if (var5.field_k.field_t.field_i < var5.field_i) {
                    var5.unlink((byte) -126);
                  } else {
                    var5.field_k.field_t.unlink((byte) -124);
                    var5.field_k.field_t = var5;
                  }
                }
              }
              var5 = (TileFallConstraint) (var4.field_k.nextForward(param0 ^ 2));
            }
            var4 = (TileDropComponent) (param1.nextForward(2));
          }
          stackIn_17_0 = var2;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_20_0 = var2_ref;
          stackIn_20_1 = new StringBuilder().append("sa.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_h = null;
        field_g = null;
        if (param0 != 0) {
          String var2 = (String) null;
          ArchiveLoadStep.setLoginIdentifier((byte) 48, (String) null);
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static void setAppletStartupMarker(byte param0, java.applet.Applet param1) {
        AlternateBase37LoginCredentials.field_m = true;
        String var2 = "tuhstatbut";
        String var3 = "rvnadlm";
        long var4 = -1L;
        if (param0 <= 83) {
          return;
        }
        try {
          CheckboxWidget.writeBrowserCookie(var2, var4, param1, var3, 1000);
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "sa.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private ArchiveLoadStep() throws Throwable {
        throw new Error();
    }

    final static void setLoginIdentifier(byte param0, String param1) {
        try {
          if (param0 != 68) {
            java.applet.Applet var3 = (java.applet.Applet) null;
            ArchiveLoadStep.setAppletStartupMarker((byte) 6, (java.applet.Applet) null);
          }
          SliderWidgetPainter.field_b = param1;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "sa.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = "Email (Login):";
        field_c = 65;
        field_h = "Error connecting to server. Please try using a different server.";
    }
}
