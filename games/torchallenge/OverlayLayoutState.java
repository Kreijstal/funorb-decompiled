/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OverlayLayoutState {
    static int field_b;
    static int field_e;
    static SoundEffectPlayback field_a;
    static int[][] field_c;
    static int field_f;
    static int[][] field_d;

    final static void setOverlayCenter(int param0, int param1, byte param2) {
        DualLinkNodeDeque.field_c = param1;
        if (param2 >= -124) {
          field_c = (int[][]) null;
          AccountRegistrationPanel.field_ab = param0;
          return;
        }
        AccountRegistrationPanel.field_ab = param0;
    }

    public static void clearStaticReferences(int param0) {
        field_d = (int[][]) null;
        field_a = null;
        if (param0 == 32097) {
          field_c = (int[][]) null;
          return;
        }
        OverlayLayoutState.setOverlayCenter(-93, 54, (byte) -126);
        field_c = (int[][]) null;
    }

    final static void updatePageLinks(java.applet.Applet param0, int param1) {
        try {
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2 = null;
          RuntimeException var2_ref = null;
          String var3 = null;
          java.applet.Applet var4 = null;
          java.net.URL var5 = null;
          try {
            try {
              var5 = param0.getCodeBase();
              var3 = CheckboxRenderer.applySessionOverridesToUrl(var5, param1 ^ 0, param0).getFile();
              JavaScriptBridge.callWithArguments("updatelinks", new Object[]{"home", var3 + "home.ws"}, param0, -29585);
              JavaScriptBridge.callWithArguments("updatelinks", new Object[]{"gamelist", var3 + "togamelist.ws"}, param0, -29585);
              JavaScriptBridge.callWithArguments("updatelinks", new Object[]{"serverlist", var3 + "toserverlist.ws"}, param0, -29585);
              if (param1 != -1) {
                var4 = (java.applet.Applet) null;
                OverlayLayoutState.updatePageLinks((java.applet.Applet) null, -76);
              }
              JavaScriptBridge.callWithArguments("updatelinks", new Object[]{"options", var3 + "options.ws"}, param0, -29585);
              JavaScriptBridge.callWithArguments("updatelinks", new Object[]{"terms", var3 + "terms.ws"}, param0, -29585);
              JavaScriptBridge.callWithArguments("updatelinks", new Object[]{"privacy", var3 + "privacy.ws"}, param0, -29585);
              return;
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = decompiledCaughtException;
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref;
            stackIn_8_1 = new StringBuilder().append("ok.B(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_a = null;
        field_f = 0;
        field_b = 0;
        field_c = new int[][]{new int[]{-1, -1, -1}, new int[]{-1, -1, -1}, new int[]{-1, -1, -1}, new int[]{-1, -1, -1}, new int[]{-1, -1, -1}, new int[]{-1, -1, -1}, new int[]{-1, -1, -1}, new int[]{-1, -1, -1}, new int[]{0, 0, 0}, new int[]{-1, 1, -1}, new int[]{-1, 2, -1}, new int[]{1, -1, -1}, new int[]{-1, -1, 1}, new int[]{-1, -1, -1}, new int[]{-1, -1, -1}, new int[]{-1, -1, 2}};
    }
}
