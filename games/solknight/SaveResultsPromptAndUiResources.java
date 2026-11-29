/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class SaveResultsPromptAndUiResources {
    static String field_d;
    static ThreePieceFrameSprites field_a;
    static Archive field_b;
    static String field_c;

    final static void configureMenuArtworkAndSpacing(int param0, BitmapFont param1, int param2, int param3, int param4, int param5, int param6, int param7, Sprite param8, int param9, int param10) {
        try {
          InheritableWidgetStyle.field_db = param4;
          ContentTransitionDialog.field_T = param2;
          MainMenuSpriteAndAccountReset.field_a = param8;
          WidgetThemeDefinition.field_p = param10;
          AgeValidator.field_o = param7;
          IterableNodeHashTable.field_h = param3;
          if (param6 >= -115) {
            field_d = (String) null;
          }
          LabeledWidgetContainer.field_N = param9;
          SharedWidgetThemeAndValidationText.field_a = param0;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ai.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + (param8 != null ? "{...}" : "null") + ',' + param9 + ',' + param10 + ')');
        }
    }

    final static boolean pollAccountSocketConnection(boolean param0, byte param1) {
        try {
          long dupTemp$1 = 0L;
          IOException var2 = null;
          BitPacketBuffer var4 = null;
          BitPacketBuffer var5 = null;
          int stackIn_11_0 = 0;
          Throwable decompiledCaughtException = null;
          if (param1 != -37) {
            SaveResultsPromptAndUiResources.pollAccountSocketConnection(false, (byte) 48);
          }
          if (null == DialogTextMetricsAndLoginReply.field_a) {
            DialogTextMetricsAndLoginReply.field_a = ConfirmedEmailAvailabilityValidator.field_n.requestDirectSocket(ClientRequestAndFrameState.field_l, ContactListEntry.field_kb, param1 ^ 28119);
          }
          if (0 == DialogTextMetricsAndLoginReply.field_a.status) {
            return false;
          }
          dupTemp$1 = ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1);
          ContentTransitionDialog.field_Y = dupTemp$1;
          DiskArchiveRequest.field_y = dupTemp$1;
          if (DialogTextMetricsAndLoginReply.field_a.status != 1) {
            AccountRequestState.field_e = DialogLayoutAndTextState.field_f;
          } else {
            try {
              MouseWheelInput.field_d = new BufferedSocket((java.net.Socket) (DialogTextMetricsAndLoginReply.field_a.result), ConfirmedEmailAvailabilityValidator.field_n);
              OutgoingPacketAndAccountPromptState.field_c.position = 0;
              var4 = AlphaWidgetContainer.field_N;
              var5 = var4;
              stackIn_11_0 = (param0) ? -2 : -1;
              FullscreenStatusDialog.field_U = stackIn_11_0;
              MouseInputHandler.field_b = stackIn_11_0;
              FullscreenFocusCanvas.field_e = stackIn_11_0;
              var5.position = 0;
              AccountRequestState.field_e = PendingScoreSubmission.field_i;
              SingleChildWidgetContainer.writeConnectionGreeting(InheritableWidgetStyle.field_s, (byte) 22, SecondaryNodeHashTable.field_f, ProgressMessageDialog.field_jb, OutgoingPacketAndAccountPromptState.field_c);
              AccountFeedbackAndFrameHistory.flushOutgoingPackets(param1 + 37, -1);
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = (IOException) (Object) decompiledCaughtException;
              AccountRequestState.field_e = DialogLayoutAndTextState.field_f;
              DialogTextMetricsAndLoginReply.field_a = null;
              return true;
            }
          }
          DialogTextMetricsAndLoginReply.field_a = null;
          return true;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static String getSaveResultsLoginPrompt(byte param0, boolean param1, boolean param2, boolean param3) {
        int var4;
        var4 = 0;
        if (param3) {
          var4 += 4;
        }
        if (param1) {
          var4 += 2;
        }
        if (param0 != 71) {
          SaveResultsPromptAndUiResources.getSaveResultsLoginPromptWithIntGuard(-23, true, false, true);
        }
        if (param2) {
          var4++;
        }
        return BufferedSocket.field_c[var4];
    }

    final static void setPopupFrameSpritesAndDimensions(Sprite[] param0, byte param1, int param2, int param3) {
        try {
          int var4_int = 86 % ((param1 + 27) / 54);
          LevelResultsAndNameSuggestionResources.field_c = new ThreePieceFrameSprites(param0);
          GameAssetsAndFrameTimerState.field_b = param2;
          FrameHistoryAndPlayfieldResources.field_b = param3;
          PendingAchievementNotice.drawOverlayFrameAndLabels(33);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ai.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 <= -43) {
          field_a = null;
          field_c = null;
          field_d = null;
          return;
        }
        field_c = (String) null;
        field_a = null;
        field_c = null;
        field_d = null;
    }

    static {
        field_d = "FREE GAME COMPLETE";
        field_c = "Sol Knight";
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static String getSaveResultsLoginPromptWithIntGuard(int param0, boolean param1, boolean param2, boolean param3) {
        int var4;
        var4 = 0;
        if (param3) {
          var4 += 4;
        }
        if (param1) {
          var4 += 2;
        }
        if (param0 != 71) {
          SaveResultsPromptAndUiResources.getSaveResultsLoginPromptWithIntGuard(-23, true, false, true);
        }
        if (param2) {
          var4++;
        }
        return BufferedSocket.field_c[var4];
    }
}
