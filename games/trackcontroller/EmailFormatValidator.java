/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailFormatValidator extends TextFieldValidator {
    static GameServiceMode field_m;
    static String field_n;

    EmailFormatValidator(EditableTextField param0) {
        super(param0);
    }

    final static String getLoginIdentifierText(int param0) {
        if (IndexedSpriteState.field_h == IntHashTable.field_b) {
          return PendingAchievementQuery.field_n;
        }
        if (param0 != 0) {
          field_m = (GameServiceMode) null;
          if (IntHashTable.field_b == ProgressDialog.field_X) {
            return WeightedObjectCacheEntry.field_p;
          }
          if (LabeledWidgetContainer.field_Q.hasValidationResponse((byte) 121)) {
            return ChatHistoryUpdates.field_c;
          }
          return WeightedObjectCacheEntry.field_p;
        }
        if (IntHashTable.field_b == ProgressDialog.field_X) {
          return WeightedObjectCacheEntry.field_p;
        }
        if (LabeledWidgetContainer.field_Q.hasValidationResponse((byte) 121)) {
          return ChatHistoryUpdates.field_c;
        }
        return WeightedObjectCacheEntry.field_p;
    }

    final OverlayAndLoadingStatus getValidationStatus(int param0, String param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        OverlayAndLoadingStatus stackIn_2_0 = null;
        int stackIn_6_0 = 0;
        OverlayAndLoadingStatus stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 > -106) {
            stackIn_2_0 = (OverlayAndLoadingStatus) null;
            return stackIn_2_0;
          }
          stackIn_6_0 = (MidiVoice.validateEmailAddress(param1, -125) != null) ? 0 : 1;
          var3_int = stackIn_6_0;
          if (var3_int != 0) {
            return TrackController.field_G;
          }
          stackIn_9_0 = StartupLogoModels.field_b;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("l.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 != 0) {
          return;
        }
        field_n = null;
        field_m = null;
    }

    final String getValidationMessage(String param0, int param1) {
        RuntimeException var3 = null;
        String stackIn_4_0 = null;
        String stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 426) {
            field_m = (GameServiceMode) null;
          }
          if (this.getValidationStatus(-124, param0) != StartupLogoModels.field_b) {
            stackIn_6_0 = DiskArchiveStore.field_a;
            return stackIn_6_0;
          }
          stackIn_4_0 = QuickChatPhraseDefinition.field_v;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("l.B(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    final static boolean areStartupUiAssetsReady(Archive param0, Archive param1, byte param2, Archive param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0.ensureIndexLoaded(90) &&
            param0.tryLoadGroupByName("commonui", (byte) -3)) {
            if (!param1.ensureIndexLoaded(-83)) {
              return false;
            }
            if (!param1.tryLoadGroupByName("commonui", (byte) -3)) {
              return false;
            }
            if (param3.ensureIndexLoaded(88) &&
              param3.tryLoadGroupByName("button.gif", (byte) -3)) {
              var4_int = 71 / ((param2 + 69) / 32);
              return true;
            }
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_19_0 = var4;
          stackIn_19_1 = new StringBuilder().append("l.D(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          stackIn_25_1 = ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    final static void presentClientRaster(byte param0, java.awt.Canvas param1) {
        try {
          if (LoginPanel.field_N == 11) {
            ClientPlatformState.clearStaticReferences(false);
          }
          QuickChatPhraseDefinition.showLoadingProgressDialog(GrowableIntArray.field_i, 209, KeyCodeAndFontSupport.field_a, SpriteBackedWidgetStyle.field_k);
          if (param0 <= 52) {
            java.awt.Canvas var3 = (java.awt.Canvas) null;
            EmailFormatValidator.presentClientRaster((byte) 125, (java.awt.Canvas) null);
          }
          CanvasAndMusicOutput.drawRasterToCanvas(param1, 0, 0, 2901);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "l.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void resendPendingAchievementRequests(int param0, int param1) {
        IntrusiveNode var2 = null;
        int var3 = 0;
        PendingAchievementSubmission var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var3 = TrackController.field_F ? 1 : 0;
        try {
          var4 = (PendingAchievementSubmission) (LoginCredentials.field_b.first(param0 + 30424));
          if (param0 != -30422) {
            return;
          }
          while (var4 != null) {
            LoginAndAchievementPackets.writeAchievementSubmissionPacket(param1, var4, 99);
            var4 = (PendingAchievementSubmission) (LoginCredentials.field_b.next(10));
          }
          var2 = ByteStorage.field_b.first(2);
          while (var2 != null) {
            PendingProgressQuery.writeAchievementQueryPacket(param1, -120);
            var2 = ByteStorage.field_b.next(param0 ^ -30432);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var2_ref), "l.G(" + param0 + ',' + param1 + ')');
        }
    }

    static {
        field_n = "Prev page";
        field_m = new GameServiceMode();
    }
}
