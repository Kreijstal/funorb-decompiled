/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AppletAndFullscreenState {
    static boolean field_c;
    static java.awt.Frame field_b;
    static int field_e;
    static DiskCacheWorker field_a;
    static Sprite[] field_f;
    static FullscreenFocusCanvas field_d;

    final static java.applet.Applet getActiveApplet(int param0) {
        if (null != AccountAndRankingSupport.field_g) {
          return AccountAndRankingSupport.field_g;
        }
        if (param0 != 12476) {
          field_d = (FullscreenFocusCanvas) null;
          return (java.applet.Applet) ((Object) GameKeyHandler.field_c);
        }
        return (java.applet.Applet) ((Object) GameKeyHandler.field_c);
    }

    public static void clearStaticReferences(int param0) {
        field_f = null;
        field_b = null;
        field_a = null;
        if (param0 != 10) {
          return;
        }
        field_d = null;
    }

    final static boolean hasInvalidPasswordLength(byte param0, String param1) {
        RuntimeException var2 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != null &&
            param1.length() >= FullscreenStatusDialog.field_bb &&
            param1.length() <= ArchiveAndInterfaceSupport.field_b) {
            if (param0 > 40) {
              return false;
            }
            AppletAndFullscreenState.getActiveApplet(-79);
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_12_0 = var2;
          stackIn_12_1 = new StringBuilder().append("gi.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    static {
        field_c = false;
        field_e = 10;
    }
}
