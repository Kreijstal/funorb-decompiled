/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatHistoryUpdates {
    static String field_b;
    static String field_c;
    static String field_a;

    final static String getHoveredTooltipText(int param0) {
        if (!MenuSelectionState.field_j && ModalDialogHost.field_H >= GameScreenState.field_d &&
          !(PendingReflectionCheck.field_r + GameScreenState.field_d <= ModalDialogHost.field_H)) {
          return ClientException.field_f;
        }
        if (param0 == 32) {
          return null;
        }
        ChatMessageRecord var2 = (ChatMessageRecord) null;
        ChatHistoryUpdates.appendUniqueChatMessage((ChatMessageRecord) null, true);
        return null;
    }

    public static void clearFullscreenAndQuitText(boolean param0) {
        if (param0) {
          ChatMessageRecord var2 = (ChatMessageRecord) null;
          ChatHistoryUpdates.appendUniqueChatMessage((ChatMessageRecord) null, false);
        }
        field_b = null;
        field_c = null;
        field_a = null;
    }

    final synchronized static long correctedCurrentTimeMillis(boolean param0) {
        long var1 = System.currentTimeMillis();
        if (LeaderboardRequestAndAccountSupport.field_c > var1) {
          ProgressRequestQueue.field_b = ProgressRequestQueue.field_b + (LeaderboardRequestAndAccountSupport.field_c - var1);
        }
        LeaderboardRequestAndAccountSupport.field_c = var1;
        if (param0) {
          field_c = (String) null;
        }
        return ProgressRequestQueue.field_b + var1;
    }

    final static AccountServiceResult createAccountSuggestionsResult(String[] args, int param1) {
        AccountServiceResult var2 = null;
        RuntimeException var2_ref = null;
        AccountServiceResult stackIn_2_0 = null;
        AccountServiceResult stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = new AccountServiceResult(false);
          var2.suggestions = args;
          if (param1 >= 61) {
            stackIn_4_0 = var2;
            return stackIn_4_0;
          }
          stackIn_2_0 = (AccountServiceResult) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_7_0 = var2_ref;
          stackIn_7_1 = new StringBuilder().append("qg.F(");
          if (args == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void lowerVolumeToPreviousStep(int param0) {
        int var1 = 0;
        if (param0 <= 10) {
          ChatHistoryUpdates.lowerVolumeToPreviousStep(-17);
        }
        if (AchievementResponsesAndAudioSettings.field_b <= 32) {
          CanvasAndMusicOutput.setMusicVolume(false, 0);
        } else {
          var1 = AchievementResponsesAndAudioSettings.field_b % 32;
          if (var1 == 0) {
            var1 = 32;
          }
          CanvasAndMusicOutput.setMusicVolume(false, AchievementResponsesAndAudioSettings.field_b - var1);
        }
    }

    final static void appendUniqueChatMessage(ChatMessageRecord param0, boolean param1) {
        int var2_int = 0;
        ChatMessageRecord var3 = null;
        int var4 = 0;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var4 = TrackController.field_F ? 1 : 0;
        try {
          if (param0.field_n == null) {
            return;
          }
          if (!param1) {
            return;
          }
          if (param0.field_b != 0 ||
            param0.field_f != 0) {
            for (var2_int = 0; var2_int < ProgressDialog.field_ab; var2_int++) {
              var3 = LoginPanel.field_C[var2_int];
              if (var3.field_e == 2 &&
                var3.field_b == param0.field_b &&
                param0.field_f == var3.field_f) {
                return;
              }
            }
          }
          if (null == param0.field_i) {
          }
          AccountServiceResult.appendBoundedChatHistory(param0, (byte) 94);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_21_0 = var2;
          stackIn_21_1 = new StringBuilder().append("qg.C(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_b = "You are not currently logged in to the<nbsp>game.";
        field_a = "?";
    }
}
