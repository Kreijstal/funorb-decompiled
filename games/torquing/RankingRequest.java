/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RankingRequest extends IntrusiveNode {
    static IntrusiveNodeHashTable field_k;
    static String field_m;
    int field_l;
    int field_j;

    final static void detachKeyboardListeners(java.awt.Component param0, int param1) {
        try {
          param0.removeKeyListener(FrameTimer.field_b);
          param0.removeFocusListener(FrameTimer.field_b);
          MandelbrotTextureOperation.field_y = param1;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "og.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void showEmptyLoginForm(int param0) {
        String var2 = (String) null;
        TextLayout.replaceLoginPanel((String) null, -32082, "");
        int var1 = 51 / ((param0 - 47) / 32);
    }

    public static void clearStaticReferences(byte param0) {
        field_m = null;
        field_k = null;
        if (param0 <= 124) {
          java.applet.Applet var2 = (java.applet.Applet) null;
          RankingRequest.applyAppletSessionSettingsToUrl((java.net.URL) null, (java.applet.Applet) null, (byte) 62);
        }
    }

    final static java.net.URL applyAppletSessionSettingsToUrl(java.net.URL param0, java.applet.Applet param1, byte param2) {
        Object var3 = null;
        Object var4 = null;
        java.net.URL stackIn_10_0 = null;
        Object stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = null;
          if (param2 > -65) {
            field_m = (String) null;
          }
          var4 = null;
          if (RandomLineTextureOperation.field_t != null &&
            !RandomLineTextureOperation.field_t.equals(param1.getParameter("settings"))) {
            var3 = RandomLineTextureOperation.field_t;
            var4 = var3;
            var4 = var3;
          }
          if (null != ContactImpulseSolver.field_e &&
            !ContactImpulseSolver.field_e.equals(param1.getParameter("session"))) {
            var4 = ContactImpulseSolver.field_e;
          }
          stackIn_10_0 = ArchiveConnectionSupport.rewriteAppletUrlContext(-1, (String) (var4), param0, 47, (String) (var3));
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("og.C(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) (stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(')').toString());
        }
    }

    private RankingRequest() throws Throwable {
        throw new Error();
    }

    static {
        field_k = new IntrusiveNodeHashTable(64);
    }
}
