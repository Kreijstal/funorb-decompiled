/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StandardContentDialog extends ContentTransitionDialog {
    static IndexedSprite[] field_vb;
    static IndexedSprite field_ub;
    static AudioOutput field_sb;
    static long field_rb;
    static int field_tb;

    final void replaceContent(int param0, UiWidget param1) {
        try {
          if (param0 != 33) {
            field_tb = -12;
          }
          super.replaceContent(param0 ^ 0, param1);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "el.Q(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    StandardContentDialog(ModalDialogHost param0, UiWidget param1) {
        super(param0, param1, 33, 20, 30);
    }

    final static void resendPendingProgressQueries(boolean param0, int param1) {
        int var3 = 0;
        ProgressQuery var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var4 = (ProgressQuery) (StrongCacheEntry.field_C.beginForward(-11151));
          if (param0) {
            return;
          }
          while (var4 != null) {
            DequeCursor.writeProgressQueryPacket(125, var4, param1);
            var4 = (ProgressQuery) (StrongCacheEntry.field_C.nextForward(0));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var2), "el.R(" + param0 + ',' + param1 + ')');
        }
    }

    final static SocketConnector createProxySocketConnector(String param0, int param1, byte param2) {
        ProxySocketConnector var3 = null;
        RuntimeException var3_ref = null;
        ProxySocketConnector stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new ProxySocketConnector();
          ((SocketConnector) ((Object) var3)).field_b = param0;
          if (param2 <= 20) {
            StandardContentDialog.resendPendingProgressQueries(true, 81);
          }
          ((SocketConnector) ((Object) var3)).field_d = param1;
          stackIn_3_0 = var3;
          return (SocketConnector) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("el.P(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_sb = null;
        field_vb = null;
        if (param0 != 20) {
          return;
        }
        field_ub = null;
    }

    static {
        field_tb = 0;
    }
}
