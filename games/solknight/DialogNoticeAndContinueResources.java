/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialogNoticeAndContinueResources {
    static String[] field_d;
    static int field_b;
    static Sprite[] field_c;
    static String field_a;

    public static void clearStaticReferences(boolean param0) {
        field_d = null;
        field_a = null;
        if (!param0) {
          DialogNoticeAndContinueResources.clearStaticReferences(true);
          field_c = null;
          return;
        }
        field_c = null;
    }

    final static void handleGameDataReply(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        AsteroidSpritesAndRegistrationHints var3_ref_wi = null;
        ComboAndFullscreenStatusState var4 = null;
        int var4_int = 0;
        Object var5 = null;
        int var6 = 0;
        String var7 = null;
        BitPacketBuffer var9 = null;
        byte[] var13 = null;
        var6 = SolKnight.field_L ? 1 : 0;
        try {
          var9 = AlphaWidgetContainer.field_N;
          if (!param0) {
            var7 = (String) null;
            DialogNoticeAndContinueResources.showLoginOutcome((byte) -90, (String) null, -21);
          }
          var2 = var9.readUnsignedByte(255);
          if (0 == var2) {
            var3_ref_wi = (AsteroidSpritesAndRegistrationHints) (DraggableWidgetContainer.field_J.beginBackward((byte) 51));
            if (var3_ref_wi == null) {
              ClientClockAndMusicLoadingText.closeActiveGameConnection(!param0);
              return;
            }
            var4_int = var9.readUnsignedByte(255);
            if (var4_int != 0) {
              var13 = new byte[var4_int];
              var9.readBytes(var4_int, 0, -122, var13);
            } else {
              var5 = null;
            }
            var9.position = var9.position + 4;
            if (!var9.verifyCrc32(4)) {
              ClientClockAndMusicLoadingText.closeActiveGameConnection(false);
              return;
            }
            var3_ref_wi.unlink(10);
            return;
          }
          if (var2 != 1) {
            ThreePieceFrameSprites.reportClientError((Throwable) null, "A1: " + QuickChatPhraseLoader.formatNetworkPacketDiagnostics(false), 1);
            ClientClockAndMusicLoadingText.closeActiveGameConnection(false);
            return;
          }
          var3 = var9.readInt(true);
          var4 = (ComboAndFullscreenStatusState) (LevelResultsAndNameSuggestionResources.field_d.beginBackward((byte) 51));
          while (var4 != null) {
            if (var3 != var4.field_i) {
              var4 = (ComboAndFullscreenStatusState) (LevelResultsAndNameSuggestionResources.field_d.nextBackward(-70));
              continue;
            }
            break;
          }
          if (var4 == null) {
            ClientClockAndMusicLoadingText.closeActiveGameConnection(false);
            return;
          }
          var4.unlink(10);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var1), "dd.A(" + param0 + ')');
        }
    }

    final static void showLoginOutcome(byte param0, String param1, int param2) {
        int var4 = 0;
        try {
          AccountValidationResult.field_b = false;
          KeyQueueAndTickInterval.field_b = false;
          int var3_int = 59 / ((param0 + 69) / 36);
          if (AccountAndGameInputState.field_e != null) {
            if (!AccountAndGameInputState.field_e.field_J) {
              return;
            }
            if (param2 == 8) {
              if (RegistrationAndAchievementState.field_b) {
                param1 = CrossfadingMidiPcmStream.field_x;
              } else {
                param1 = AccountAndGameInputState.field_h;
              }
              param2 = 2;
              ClientException.field_a.setAccountAndClearPassword(25, SoundCache.field_h);
            }
            var4 = 1;
            if (10 == param2) {
              EmailFormatValidator.openDisplayNameSelectionPanel((byte) 127);
              var4 = 0;
            }
            if (var4 != 0) {
              if (KeyQueueAndTickInterval.field_b) {
                param1 = LoginPanel.substituteIndexedPlaceholders(ConnectionLostAndAchievementResources.field_a, new String[]{param1}, -63);
              }
              if (DisplayNameSelectionPanel.field_G) {
                param1 = ValidationStatusIcon.field_L;
              }
              AccountAndGameInputState.field_e.showResult(param1, param2, (byte) -77);
            }
            if (256 != param2 &&
              param2 != 10) {
              if (RegistrationAndAchievementState.field_b) {
                return;
              }
              ClientException.field_a.clearCredentials(68);
            }
          }
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "dd.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_d = new String[]{null, "to discard it and<nbsp>continue.", "to discard it and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue."};
        field_b = 110;
        field_a = "Continue";
    }
}
