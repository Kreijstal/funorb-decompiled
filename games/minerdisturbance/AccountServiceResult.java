/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class AccountServiceResult {
    boolean field_i;
    static String[][] field_b;
    static int[][] field_a;
    String[] suggestions;
    static Sprite[] field_g;
    static String field_f;
    boolean success;
    int statusCode;
    String message;

    final static void advanceStartupIntroFrame(int param0) {
        int var1 = 0;
        int var1Lifetime1;
        int var1Lifetime2;
        if (LoadingProgressSupport.field_x == -AccountConnectionResources.field_d + 0) {
          var1 = 122 % ((43 - param0) / 55);
          LoadingProgressSupport.field_x = LoadingProgressSupport.field_x + 1;
          return;
        }
        if (250 - AccountConnectionResources.field_d != LoadingProgressSupport.field_x) {
          var1Lifetime1 = 122 % ((43 - param0) / 55);
          LoadingProgressSupport.field_x = LoadingProgressSupport.field_x + 1;
          return;
        }
        var1Lifetime2 = 122 % ((43 - param0) / 55);
        LoadingProgressSupport.field_x = LoadingProgressSupport.field_x + 1;
    }

    final static void openLoginPanelForGuestUpgrade(byte param0, boolean param1) {
        MineDebrisParticles.openLoginPanelWithMode(param1, false, 81);
        if (param0 > -100) {
          AccountServiceResult.beginGuestUpgradeLogin(false);
        }
    }

    final static void flushDeferredAchievementSubmissions(int param0) {
        RuntimeException var1 = null;
        int var2 = 0;
        AchievementSubmission var3 = null;
        RuntimeException decompiledCaughtException = null;
        var2 = MinerDisturbance.field_ab;
        try {
          var3 = (AchievementSubmission) (ArchiveProvider.field_c.beginForward(88));
          while (var3 != null) {
            GuestPlayConfirmationForm.queueAchievementSubmission(4, (byte) -90, var3);
            var3 = (AchievementSubmission) (ArchiveProvider.field_c.nextForward((byte) 56));
          }
          if (param0 == 4) {
            return;
          }
          field_b = (String[][]) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1), "ed.E(" + param0 + ')');
        }
    }

    public static void clearAccountAndNoticeResources(int param0) {
        field_f = null;
        if (param0 == -20613) {
          field_b = (String[][]) null;
          field_a = (int[][]) null;
          field_g = null;
          return;
        }
        AccountServiceResult.pollLoginSocketConnection(false, (byte) -8);
        field_b = (String[][]) null;
        field_a = (int[][]) null;
        field_g = null;
    }

    final static void replaceLoginPanel(String param0, String param1, int param2) {
        RuntimeException var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (LoginMethodPreference.field_h != null) {
            LoginMethodPreference.field_h.closeDialog(2121792);
          }
          MidiPcmStream.field_D = new LoginPanel(param1, param0, false, true, true);
          ActiveDialogState.field_a.replaceContent((byte) -126, (UiWidget) (MidiPcmStream.field_D));
          if (param2 == -1) {
            return;
          }
          field_g = (Sprite[]) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("ed.G(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param2).append(')').toString());
        }
    }

    final static boolean pollLoginSocketConnection(boolean param0, byte param1) {
        try {
          long dupTemp$1 = 0L;
          int var2 = 0;
          IOException var3 = null;
          CipherPacketBuffer var4 = null;
          int stackIn_9_0 = 0;
          Throwable decompiledCaughtException = null;
          if (ClientSocketRequestState.field_b == null) {
            ClientSocketRequestState.field_b = PrintMineValueAction.field_b.requestDirectSocket(ResizableModalDialog.field_U, SingleChildWidgetContainer.field_E, (byte) 73);
          }
          var2 = -97 % ((-24 - param1) / 56);
          if (ClientSocketRequestState.field_b.status == 0) {
            return false;
          }
          dupTemp$1 = MonotonicClientClock.correctedCurrentTimeMillis((byte) -121);
          SpriteFrameLoader.field_d = dupTemp$1;
          PlaceSnowEditorTool.field_c = dupTemp$1;
          if (ClientSocketRequestState.field_b.status != 1) {
            GuestPlayConfirmationForm.field_Q = ClientSocketRequestState.field_c;
          } else {
            try {
              AwtRasterBuffer.field_i = new BufferedSocket((java.net.Socket) (ClientSocketRequestState.field_b.result), PrintMineValueAction.field_b);
              var4 = IncomingGamePacketState.field_a;
              OutgoingGamePacketState.field_c.position = 0;
              var4.position = 0;
              stackIn_9_0 = (!param0) ? -1 : -2;
              HighscoreRequest.field_s = stackIn_9_0;
              AppletStartupSupport.field_a = stackIn_9_0;
              MeshMaterial.field_a = stackIn_9_0;
              GuestPlayConfirmationForm.field_Q = AchievementPopupEntry.field_p;
              ClearRockEditorTool.writeConnectionPreamble(AchievementPopupEntry.field_q, OutgoingGamePacketState.field_c, LoginMethodPreference.field_c, ClientSoundAndShortcutSupport.field_a, -80);
              ArchiveSourceManager.flushOutgoingPackets((byte) 124, -1);
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var3 = (IOException) (Object) decompiledCaughtException;
              GuestPlayConfirmationForm.field_Q = ClientSocketRequestState.field_c;
              ClientSocketRequestState.field_b = null;
              return true;
            }
          }
          ClientSocketRequestState.field_b = null;
          return true;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    AccountServiceResult(boolean param0) {
        this.success = param0 ? true : false;
    }

    final static void beginGuestUpgradeLogin(boolean param0) {
        if (!SecondaryNodeDeque.field_b) {
          throw new IllegalStateException();
        }
        IntegerArrayQuery.field_q = param0;
        AccountServiceResult.openLoginPanelForGuestUpgrade((byte) -122, true);
        ClientStartupState.field_b = 0;
    }

    static {
        field_b = new String[][]{new String[]{"That monster there is your lesser, or common, Myth. Of course they don't exist, but that doesn't stop them eating you. You can avoid Myths, but they can dig through rock to get at you. Dynamite can kill them and cave-ins can crush them."}};
        field_f = "Close";
    }
}
