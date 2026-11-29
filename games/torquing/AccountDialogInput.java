/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountDialogInput {
    static SecondaryNodeHashTable field_a;

    final static int pollAccountDialogResult(int param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int stackIn_7_0 = 0;
        int stackIn_11_0 = 0;
        int stackIn_15_0 = 0;
        int stackIn_18_0 = 0;
        int stackIn_22_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var2 = Torquing.field_u;
        try {
          DialogHostState.field_a.processPointerInput(true, DialWidgetRenderer.field_l, RasterStateStack.field_d, false);
          DialogHostState.field_a.advanceDialogs((byte) -125);
          while (NanoFrameTimer.pollKeyEvent((byte) -13)) {
            DialogHostState.field_a.processKeyInput(UsernameLoginCredentials.field_f, 24454, ViewportSizingController.field_t);
          }
          if (param0 != ~ColorRowCache.field_h) {
            var1_int = ColorRowCache.field_h;
            TextureSampleOperation.setPendingAccountAction(128, -1);
            stackIn_7_0 = var1_int;
            return stackIn_7_0;
          }
          if (AccountFlowState.field_c) {
            stackIn_11_0 = 3;
            return stackIn_11_0;
          }
          if (Model.field_o == ByteArrayPoolSupport.field_b) {
            stackIn_15_0 = 1;
            return stackIn_15_0;
          }
          if (!LevelCompletionUpdate.field_q.isComplete(484)) {
            stackIn_18_0 = 1;
            return stackIn_18_0;
          }
          if (RankingRequestQueue.field_a != ByteArrayPoolSupport.field_b) {
            return -1;
          }
          stackIn_22_0 = 2;
          return stackIn_22_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var1), "sh.B(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        int var1 = 42 % ((param0 + 71) / 43);
    }

    static {
    }
}
