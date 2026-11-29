/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientRasterAndDialogState {
    static RasterBuffer field_b;
    static QuickChatParameterType field_a;

    public static void clearStaticReferences(boolean param0) {
        field_b = null;
        field_a = null;
        if (!param0) {
          field_b = (RasterBuffer) null;
        }
    }

    final static int pollAccountDialogResult(boolean param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int stackIn_3_0 = 0;
        int stackIn_9_0 = 0;
        int stackIn_12_0 = 0;
        int stackIn_15_0 = 0;
        int stackIn_18_0 = 0;
        int stackIn_21_0 = 0;
        int stackIn_23_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var2 = TrackController.field_F ? 1 : 0;
        try {
          if (param0) {
            stackIn_3_0 = 79;
            return stackIn_3_0;
          }
          AlphaWidgetContainer.field_E.processPointerInput(DiskArchiveStore.field_d, true, param0, LevelView.field_z);
          AlphaWidgetContainer.field_E.advanceDialogs(true);
          while (MidiInstrumentPatch.pollKeyboardEvent(127)) {
            AlphaWidgetContainer.field_E.processKeyInput(LoginAndAchievementPackets.field_d, 3931, GameKeyboardAndMusicState.field_d);
          }
          if (LevelView.field_v != -1) {
            var1_int = LevelView.field_v;
            ProxySocketConnector.setPendingAccountAction(-1, (byte) -42);
            stackIn_9_0 = var1_int;
            return stackIn_9_0;
          }
          if (RotarySelectorRenderer.field_k) {
            stackIn_12_0 = 3;
            return stackIn_12_0;
          }
          if (ProgressDialog.field_X == IntHashTable.field_b) {
            stackIn_15_0 = 1;
            return stackIn_15_0;
          }
          if (!LabeledWidgetContainer.field_Q.hasValidationResponse((byte) 121)) {
            stackIn_18_0 = 1;
            return stackIn_18_0;
          }
          if (IntHashTable.field_b != IndexedSpriteState.field_h) {
            stackIn_23_0 = -1;
            return stackIn_23_0;
          }
          stackIn_21_0 = 2;
          return stackIn_21_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var1), "ia.B(" + param0 + ')');
        }
    }

    final static void switchMidiScore(boolean param0, int param1, int param2, int param3, MidiFile param4) {
        try {
          SocketArchiveRequestConnection.field_n.switchTrack(!param0 ? true : false, param2, true, param3, param4, param1);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ia.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = new QuickChatParameterType(2, 4, 4, 0);
    }
}
