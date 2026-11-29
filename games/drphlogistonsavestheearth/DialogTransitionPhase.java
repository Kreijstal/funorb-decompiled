/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialogTransitionPhase {
    static int field_b;
    static QuickChatParameterType field_c;
    static String field_a;
    static int field_d;

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_a = null;
        if (param0 != -47) {
          DialogTransitionPhase.storeLoginRandomSeed(115);
        }
    }

    final static void replaceLoginPanel(String param0, int param1, String param2) {
        RuntimeException var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != WeightedReferenceCache.field_a) {
            WeightedReferenceCache.field_a.closeDialog(true);
          }
          DraggableWidgetContainer.field_O = new LoginPanel(param0, param2, false, true, true);
          PcmOutputWorker.field_e.replaceContent(33, DraggableWidgetContainer.field_O);
          if (param1 <= -2) {
            return;
          }
          DialogTransitionPhase.clearStaticReferences((byte) 3);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("cd.D(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final static double getDifficultyScale(byte param0) {
        if (param0 > 70) {
          return Math.pow(3.0, (double)(-1 + WidgetStyle.field_G));
        }
        field_c = (QuickChatParameterType) null;
        return Math.pow(3.0, (double)(-1 + WidgetStyle.field_G));
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void storeLoginRandomSeed(int param0) {
        try {
          Exception var1 = null;
          Throwable decompiledCaughtException = null;
          if (TextLineMetrics.field_f != null) {
            try {
              TextLineMetrics.field_f.seek(0L, (byte) -63);
              TextLineMetrics.field_f.write(24, LabeledWidgetContainer.field_N.position, 18017, LabeledWidgetContainer.field_N.payload);
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var1 = (Exception) (Object) decompiledCaughtException;
              LabeledWidgetContainer.field_N.position = LabeledWidgetContainer.field_N.position + 24;
              if (param0 == 4) {
                return;
              }
              DialogTransitionPhase.storeLoginRandomSeed(4);
              return;
            }
          }
          LabeledWidgetContainer.field_N.position = LabeledWidgetContainer.field_N.position + 24;
          if (param0 != 4) {
            DialogTransitionPhase.storeLoginRandomSeed(4);
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_a = "Continue";
        field_c = new QuickChatParameterType(2, 4, 4, 0);
        field_d = 10;
    }
}
