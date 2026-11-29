/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PowerupAndPendingRequests {
    static PowerupType field_a;
    static int field_b;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 30518) {
          field_a = (PowerupType) null;
        }
    }

    final static void updateSecondaryDialogInput(byte param0) {
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = StarCannon.field_A;
        try {
          if (!ProxySocketConnector.isSecondaryDialogBlockingInput(897584976)) {
            if (MenuSelectionInput.field_a != null &&
              MenuSelectionInput.field_a.focusLost) {
              PendingHighscoreSubmission.exitFullscreenAndRestoreCanvas(0);
              DelayedPcmStream.field_q.showDialog((byte) 85, (UiWidget) (new FullscreenStatusDialog(DelayedPcmStream.field_q, BoundedRandomAccessFile.field_d)));
            }
            return;
          }
          if (param0 >= -92) {
            field_a = (PowerupType) null;
          }
          DelayedPcmStream.field_q.processPointerInput((byte) -127, true, KeyboardInput.field_e, AlphaWidgetContainer.field_z);
          DelayedPcmStream.field_q.advanceDialogs(-10597);
          while (LabeledWidgetContainer.pollKeyEvent((byte) -123)) {
            DelayedPcmStream.field_q.processKeyInput(MeshVertexData.field_B, -125, StarCannon.field_E);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "ce.C(" + param0 + ')');
        }
    }

    final static void resendQueuedGameDataRequests(int param0, int param1) {
        int var3 = 0;
        PendingHighscoreSubmission var4 = null;
        PendingRankingTableRequest var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = StarCannon.field_A;
        try {
          if (param1 >= -46) {
            PowerupAndPendingRequests.clearStaticReferences(55);
          }
          var4 = (PendingHighscoreSubmission) (LoginCredentialType.field_e.beginForward(-3905));
          while (var4 != null) {
            SocketArchiveNetworkClient.writeHighscoreSubmissionPacket(param0, var4, 0);
            var4 = (PendingHighscoreSubmission) (LoginCredentialType.field_e.nextForward(-16913));
          }
          var5 = (PendingRankingTableRequest) (IndexedSpriteState.field_c.beginForward(-3905));
          while (var5 != null) {
            EventQueueAndGameDataSupport.writeRankingTableRequest((byte) 66, var5, param0);
            var5 = (PendingRankingTableRequest) (IndexedSpriteState.field_c.nextForward(-16913));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "ce.B(" + param0 + ',' + param1 + ')');
        }
    }

    static {
        field_a = new PowerupType(8, 0, 4, 1);
    }
}
