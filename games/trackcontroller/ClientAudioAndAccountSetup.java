/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientAudioAndAccountSetup {
    static boolean field_a;
    static String field_c;
    static int field_d;
    static int[] field_b;

    final static void openAccountForm(String param0, boolean param1, boolean param2, int param3) {
        try {
          if (param3 != 0) {
            PlatformTaskDispatcher var5 = (PlatformTaskDispatcher) null;
            ClientAudioAndAccountSetup.initializeGameAudioOutputs((byte) -108, true, (MidiPlayer) null, -51, (java.awt.Component) null, 84, (PlatformTaskDispatcher) null, 73);
          }
          PendingBytePairRequest.resetAccountLoginState(640);
          AlphaWidgetContainer.field_E.closeAllDialogs(24910);
          LevelView.field_y = new LoginPanel(ChatHistoryUpdates.field_c, (String) null, SavedRasterState.field_o, param2, param1);
          GameApplet.field_g = new StandardContentDialog(AlphaWidgetContainer.field_E, LevelView.field_y);
          AlphaWidgetContainer.field_E.showDialog((byte) -70, GameApplet.field_g);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "jb.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void initializeGameAudioOutputs(byte param0, boolean param1, MidiPlayer param2, int param3, java.awt.Component param4, int param5, PlatformTaskDispatcher param6, int param7) {
        try {
          AudioOutput.configureAudio(param7, param1, 10);
          PrimaryAudioOutputState.field_b = AudioOutput.createOutput(param6, param4, 0, param3);
          SpriteState.field_x = AudioOutput.createOutput(param6, param4, 1, param5);
          ProxySocketConnector.field_e = new PcmStreamMixer();
          Archive.field_h = param5 * 1000 / param7;
          SpriteState.field_x.setRootStream(ProxySocketConnector.field_e);
          DraggableWidgetContainer.field_P = param2;
          if (param0 >= -99) {
            field_d = -37;
          }
          DraggableWidgetContainer.field_P.setMasterVolume(16384, AchievementResponsesAndAudioSettings.field_b);
          PrimaryAudioOutputState.field_b.setRootStream(DraggableWidgetContainer.field_P);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "jb.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ',' + param7 + ')');
        }
    }

    final static void resetArchiveConnectionErrors(boolean param0) {
        SecondaryNodeDeque.field_d.field_e = 0;
        if (param0) {
          SecondaryNodeDeque.field_d.field_b = 0;
          return;
        }
        PlatformTaskDispatcher var2 = (PlatformTaskDispatcher) null;
        ClientAudioAndAccountSetup.initializeGameAudioOutputs((byte) -13, true, (MidiPlayer) null, 60, (java.awt.Component) null, 58, (PlatformTaskDispatcher) null, -3);
        SecondaryNodeDeque.field_d.field_b = 0;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 > -104) {
          field_b = (int[]) null;
          field_c = null;
          field_b = null;
          return;
        }
        field_c = null;
        field_b = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_b = new int[8192];
    }
}
