/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class FrameTimer {
    static ArchiveLoadingProgress field_b;
    static Sprite[] field_a;

    abstract void resetTiming(int param0);

    abstract int advanceTicks(int param0, long param1);

    final static void initializeArchiveServices(int param0, PlatformTaskDispatcher param1, int param2, int param3, String param4, int param5, int param6, int param7, int param8) {
        try {
          GamePacketAndLoginState.field_d = param1;
          StatefulWidgetTheme.field_r = param3;
          DraggableWidgetContainer.field_T = param8;
          LabeledWidgetContainer.field_T = param6;
          MouseXAndInputSupport.field_a = param5;
          int var9_int = 41 % ((-36 - param7) / 32);
          IntrusiveNode.field_g = param4;
          GameStringTable.field_j = param2;
          IterableNodeHashTable.field_e = param0;
          SecondaryNodeDeque.field_d = (ArchiveRequestConnection) ((Object) new SocketArchiveRequestConnection());
          TextLayout.field_a = new DiskCacheWorker(param1);
          CrossMarkCheckboxRenderer.field_d = new ArchiveSourceManager(SecondaryNodeDeque.field_d, TextLayout.field_a);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "wj.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ')');
        }
    }

    final int waitAndCountTicks(byte param0, long param1) {
        long var4 = 0L;
        long var4Lifetime1;
        if (param0 >= 105) {
          var4 = this.getDelayMillis(-27042);
          if (var4 > 0L) {
            MidiInstrumentNoteUsage.sleepMillis(var4, false);
          }
          return this.advanceTicks(119, param1);
        }
        field_a = (Sprite[]) null;
        var4Lifetime1 = this.getDelayMillis(-27042);
        if (var4Lifetime1 > 0L) {
          MidiInstrumentNoteUsage.sleepMillis(var4Lifetime1, false);
        }
        return this.advanceTicks(119, param1);
    }

    final static void configureFullscreenAndInput(byte param0, boolean param1) {
        int var2;
        int var3;
        int var4;
        int var3Lifetime1;
        var4 = TrackController.field_F ? 1 : 0;
        var2 = -64 / ((44 - param0) / 37);
        if (0 >= SocketConnector.field_d) {
          if (ProgressMessageDialog.isGuestSession(109)) {
            var3 = 0;
          } else {
            var3 = 1;
          }
          if (null != AsyncRequest.field_u) {
            return;
          }
          if (LeaderboardPlayerName.field_b) {
            CrossMarkCheckboxRenderer.showSessionMenu((byte) 111, var3, param1);
          }
          return;
        }
        if (null == AsyncRequest.field_u) {
          AccountCreationResultPanel.field_rb = ProxyAuthenticationRequiredException.createFullscreenCanvas(0, 480, 640, (byte) 96, ClientPlatformState.field_c, 0);
          if (AccountCreationResultPanel.field_rb == null) {
            var3Lifetime1 = 3;
          } else {
            DelegatingCanvas.attachCanvasInputListeners(true, AccountCreationResultPanel.field_rb);
            var3Lifetime1 = 2;
          }
        } else {
          AccountCreationResultPanel.field_rb = AsyncRequest.field_u.enterFullscreen(0);
          MatchingFieldValidator.notifyBrowserResizeState(-127, 2);
          if (AccountCreationResultPanel.field_rb == null) {
            var3Lifetime1 = 3;
          } else {
            DelegatingCanvas.attachCanvasInputListeners(true, AccountCreationResultPanel.field_rb);
            var3Lifetime1 = 2;
          }
        }
        if (null != AsyncRequest.field_u) {
          return;
        }
        if (!LeaderboardPlayerName.field_b) {
          return;
        }
        CrossMarkCheckboxRenderer.showSessionMenu((byte) 111, var3Lifetime1, param1);
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 != -6424) {
          return;
        }
        field_a = null;
    }

    abstract long getDelayMillis(int param0);

    static {
    }
}
