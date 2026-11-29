/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlaceBouldersEditorTool implements MineEditorAction {
    static String field_c;
    static int field_b;
    static MusicTrack field_a;

    public final void activateEditorAction(boolean param0) {
        if (param0) {
          field_a = (MusicTrack) null;
          SecondaryNodeDequeIterator.field_a = 4;
          PlaceGoldOreEditorTool.field_a = 2;
          return;
        }
        SecondaryNodeDequeIterator.field_a = 4;
        PlaceGoldOreEditorTool.field_a = 2;
    }

    final static int measureMenuRowText(String param0, boolean param1, int param2) {
        RuntimeException var3 = null;
        int stackIn_4_0 = 0;
        int stackIn_6_0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != -15388) {
            PlaceBouldersEditorTool.shouldDrawStartupFrame((byte) 12);
          }
          if (param1) {
            stackIn_6_0 = IntrusiveDeque.field_b.stringWidth(param0);
            return stackIn_6_0;
          }
          stackIn_4_0 = DialogTransitionStage.field_b.stringWidth(param0);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("hl.D(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static boolean shouldDrawStartupFrame(byte param0) {
        int var1 = -4 / ((58 - param0) / 61);
        if (20 > SavedDataReadRequest.field_u) {
          return true;
        }
        if (!ClientMetricsRequest.isMainUiReady(-11)) {
          return true;
        }
        if (MineScoreAndPlayerAssets.field_d <= 0) {
          return false;
        }
        if (!ClearFluidEditorTool.isStartupReadinessCheckEnabled(false)) {
          return true;
        }
        return false;
    }

    public final String getEditorActionLabel(byte param0) {
        int var2 = 29 / ((param0 + 33) / 62);
        return "Make Boulders";
    }

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          field_c = (String) null;
          field_a = null;
          field_c = null;
          return;
        }
        field_a = null;
        field_c = null;
    }

    final static int getRegistrationStatusByteCount(int param0) {
        if (param0 >= -63) {
          return -104;
        }
        return 1;
    }

    static {
        field_c = "Burnt the Brightest";
    }
}
