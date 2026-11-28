/*
 * Decompiled by CFR-JS 0.4.0.
 */
class TextFieldStyle extends DefaultTextWidgetRenderer {
    static IndexedSprite[] field_s;
    static boolean field_t;
    static String field_q;
    static int[] field_r;

    final static void openQuitPage(java.applet.Applet param0, int param1) {
        try {
          java.net.URL var2 = null;
          RuntimeException var2_ref = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var2_ref2 = null;
          try {
            try {
              var2 = new java.net.URL(param0.getCodeBase(), "quit.ws");
              param0.getAppletContext().showDocument(AppletNavigation.rewriteAppletNavigationUrl(param0, var2, false), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref2 = (Exception) (Object) decompiledCaughtException;
              var2_ref2.printStackTrace();
            }
            if (param1 == 6091) {
              return;
            }
            TextFieldStyle.clearStaticReferences(true);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref;
            stackIn_8_1 = new StringBuilder().append("tc.C(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    TextFieldStyle(int param0) {
        this(FrameTimer.field_a, param0);
    }

    public static void clearStaticReferences(boolean param0) {
        field_q = null;
        field_s = null;
        if (param0) {
          field_q = (String) null;
          field_r = null;
          return;
        }
        field_r = null;
    }

    TextFieldStyle(BitmapFont param0, int param1) {
        super(param0, 4, 2, 2, 2, param1, -1, 0, 1, param0.field_s, -1, 2147483647, false);
    }

    public final void paintWidget(int param0, UiWidget param1, byte param2, boolean param3, int param4) {
        try {
          int var6_int = 105 % ((-60 - param2) / 56);
          if (param3) {
            NodeHashTableIterator.drawShadedPanelBorder(param1.field_i + param0, 1232050056, param1.field_k, param4 + param1.field_r, param1.field_m);
          }
          super.paintWidget(param0, param1, (byte) -125, param3, param4);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "tc.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    static {
        field_q = "You are not currently logged in to the<nbsp>game.";
        field_r = new int[4];
    }
}
