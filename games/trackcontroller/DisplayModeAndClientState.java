/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayModeAndClientState {
    static int field_c;
    static int[] field_a;
    static int field_b;
    static String field_d;
    static DraggableWidgetContainer field_e;

    public static void clearDisplayModeReferences(int param0) {
        field_a = null;
        field_d = null;
        field_e = null;
        if (param0 != 0) {
          PlatformTaskDispatcher var2 = (PlatformTaskDispatcher) null;
          DisplayModeAndClientState.enumerateDisplayModes((PlatformTaskDispatcher) null, false);
        }
    }

    final static void resendPendingLeaderboardRequests(int param0, int param1) {
        int var3 = 0;
        PendingHighscoreSubmission var4 = null;
        PendingRankingTableRequest var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = TrackController.field_F ? 1 : 0;
        try {
          var4 = (PendingHighscoreSubmission) (ImageProducerRasterBuffer.field_e.first(param1 + 2));
          while (var4 != null) {
            LeaderboardRequestAndAccountSupport.writeScoreSubmissionPacket(param0, var4, (byte) -47);
            var4 = (PendingHighscoreSubmission) (ImageProducerRasterBuffer.field_e.next(10));
          }
          if (param1 != 0) {
            field_d = (String) null;
          }
          var5 = (PendingRankingTableRequest) (LevelData.field_s.first(2));
          while (var5 != null) {
            DropTargetWidgetContainer.writeRankingTableQueryPacket(false, param0, var5);
            var5 = (PendingRankingTableRequest) (LevelData.field_s.next(10));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var2), "rf.E(" + param0 + ',' + param1 + ')');
        }
    }

    final static boolean isAdaptiveResizeAvailable(int param0) {
        int var1 = 70 / ((param0 - 57) / 63);
        if (null == AsyncRequest.field_u) {
          return false;
        }
        if (AsyncRequest.field_u.canUseAdaptiveSize(32130)) {
          return true;
        }
        return false;
    }

    final static void resetTooltipState(boolean param0) {
        CanvasInputAndProgressSupport.field_j = -1;
        if (!param0) {
          return;
        }
        ClientException.field_f = null;
        MenuSelectionState.field_j = false;
        PendingHighscoreSubmission.field_m = -1;
        ModalDialogHost.field_H = 0;
    }

    final static DisplayMode[] enumerateDisplayModes(PlatformTaskDispatcher param0, boolean param1) {
        int var5 = 0;
        DisplayMode[] stackIn_4_0 = null;
        DisplayMode[] stackIn_10_0 = null;
        DisplayMode[] stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int[] var3 = null;
        DisplayMode[] var4 = null;
        DisplayMode var6 = null;
        int var7 = 0;
        PlatformTaskDispatcher var8 = null;
        PlatformTask var9 = null;
        int[] var10 = null;
        int[] var11 = null;
        var7 = TrackController.field_F ? 1 : 0;
        try {
          if (!param0.isFullscreenAvailable(-4)) {
            stackIn_4_0 = new DisplayMode[]{};
            return stackIn_4_0;
          }
          var9 = param0.requestDisplayModes(75);
          while (var9.status == 0) {
            MidiInstrumentNoteUsage.sleepMillis(10L, false);
          }
          if (var9.status == 2) {
            stackIn_10_0 = new DisplayMode[]{};
            return stackIn_10_0;
          }
          var11 = (int[]) (var9.result);
          var10 = var11;
          var3 = var10;
          var4 = new DisplayMode[var11.length >> 2];
          if (param1) {
            var8 = (PlatformTaskDispatcher) null;
            DisplayModeAndClientState.enumerateDisplayModes((PlatformTaskDispatcher) null, false);
          }
          for (var5 = 0; var4.length > var5; var5++) {
            var6 = new DisplayMode();
            var4[var5] = var6;
            var6.field_f = var3[var5 << 2];
            var6.field_c = var3[(var5 << 2) + 1];
            var6.field_b = var3[2 + (var5 << 2)];
            var6.field_g = var3[(var5 << 2) + 3];
          }
          stackIn_17_0 = var4;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_20_0 = var2;
          stackIn_20_1 = new StringBuilder().append("rf.A(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_d = "Password: ";
        field_a = new int[1024];
    }
}
