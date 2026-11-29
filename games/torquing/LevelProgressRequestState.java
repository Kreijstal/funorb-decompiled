/*
 * Decompiled by CFR-JS 0.4.0.
 */
class LevelProgressRequestState extends DualLinkNode {
    static IntrusiveDeque field_s;
    static String field_r;
    static IntrusiveDeque field_q;

    final static void openQuitPage(java.applet.Applet param0, int param1) {
        try {
          java.net.URL var2 = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              if (param1 > -17) {
                LevelProgressRequestState.clearLevelProgressReferences(82);
              }
              var2 = new java.net.URL(param0.getCodeBase(), "quit.ws");
              param0.getAppletContext().showDocument(RankingRequest.applyAppletSessionSettingsToUrl(var2, param0, (byte) -95), "_top");
              return;
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref2;
            stackIn_8_1 = new StringBuilder().append("to.B(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearLevelProgressReferences(int param0) {
        field_r = null;
        field_q = null;
        field_s = null;
        if (param0 != 29830) {
          java.applet.Applet var2 = (java.applet.Applet) null;
          LevelProgressRequestState.openQuitPage((java.applet.Applet) null, -15);
        }
    }

    LevelProgressRequestState() {
    }

    static {
        field_s = new IntrusiveDeque();
        field_r = "Squared Away";
        field_q = new IntrusiveDeque();
    }
}
