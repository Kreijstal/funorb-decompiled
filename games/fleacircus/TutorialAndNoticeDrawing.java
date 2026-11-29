/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TutorialAndNoticeDrawing {
    static IntrusiveDeque field_d;
    static boolean field_e;
    static String field_c;
    static MenuSelectionInput field_a;
    static int field_b;

    final static PalettedBitmapFont buildDecodedBitmapFont(int param0, byte[] param1) {
        PalettedBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        Object stackIn_2_0 = null;
        PalettedBitmapFont stackIn_5_0 = null;
        PalettedBitmapFont stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == null) {
            stackIn_2_0 = null;
            return (PalettedBitmapFont) (stackIn_2_0);
          }
          if (param0 != -26395) {
            stackIn_5_0 = (PalettedBitmapFont) null;
            return stackIn_5_0;
          }
          var2 = new PalettedBitmapFont(param1, BeveledMenuButton.field_I, PlayerDisplayNameState.field_b, NameSuggestionsPanel.field_H, EmailValidationError.field_a, MouseInputHandler.field_d, ArchiveLoadProgress.field_d);
          EditableTextField.clearDecodedSpriteSheetBuffers(-28210);
          stackIn_7_0 = var2;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_10_0 = var2_ref;
          stackIn_10_1 = new StringBuilder().append("bk.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static void drawTutorialGuidance(int param0) {
        int var1;
        int var2;
        int var3;
        int var4;
        int var2Lifetime1;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        int var3Lifetime4;
        int var3Lifetime5;
        int var3Lifetime6;
        int var3Lifetime7;
        int var3Lifetime8;
        int var3Lifetime9;
        int var3Lifetime10;
        int var3Lifetime11;
        int var3Lifetime12;
        int var3Lifetime13;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var4Lifetime4;
        int var4Lifetime5;
        int var4Lifetime6;
        int var4Lifetime7;
        int var4Lifetime8;
        int var4Lifetime9;
        int var4Lifetime10;
        int var4Lifetime11;
        int var4Lifetime12;
        int var4Lifetime13;
        int var3Lifetime14;
        int var3Lifetime15;
        int var3Lifetime16;
        int var3Lifetime17;
        int var3Lifetime18;
        int var3Lifetime19;
        int var3Lifetime20;
        int var4Lifetime14;
        int var4Lifetime15;
        int var4Lifetime16;
        int var4Lifetime17;
        int var4Lifetime18;
        int var4Lifetime19;
        int var4Lifetime20;
        int var3Lifetime6Lifetime1;
        int var3Lifetime10Lifetime1;
        int var3Lifetime10Lifetime2;
        int var4Lifetime6Lifetime1;
        int var4Lifetime10Lifetime1;
        int var4Lifetime10Lifetime2;
        int var3Lifetime15Lifetime1;
        int var3Lifetime19Lifetime1;
        int var3Lifetime19Lifetime2;
        int var3Lifetime20Lifetime1;
        int var3Lifetime20Lifetime2;
        int var4Lifetime15Lifetime1;
        int var4Lifetime19Lifetime1;
        int var4Lifetime19Lifetime2;
        int var4Lifetime20Lifetime1;
        int var4Lifetime20Lifetime2;
        if (fleas.field_E == 0 &&
          IntHashTable.field_f) {
          var1 = (int)(LocalPlayerNameState.lookupSineRadians((double)PacketBuffer.field_j / 50.0, param0 + 58) * 32.0);
          var2 = 1;
          if (CurrentLevelState.field_a != 0) {
            if (CurrentLevelState.field_a == 2) {
              var4 = 20;
              var3 = 4;
              if (0 != IntHashTable.field_c[var4][var3]) {
                var2 = 3;
                QuickChatPhraseRepository.drawHighlightedTileArea(var2, var3, var1, (byte) -54, var4, var2);
              }
            }
            if (3 == CurrentLevelState.field_a) {
              var4Lifetime14 = 18;
              var3Lifetime14 = 4;
              QuickChatPhraseRepository.drawHighlightedTileArea(18, var3Lifetime14, var1, (byte) 102, var4Lifetime14, 1);
              QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime14, var1, (byte) 65, var4Lifetime14, 10);
            }
            if (CurrentLevelState.field_a == 4) {
              var4Lifetime15 = 18;
              var3Lifetime15 = 13;
              QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime15, var1, (byte) -48, var4Lifetime15, 1);
              var3Lifetime15Lifetime1 = 4;
              var4Lifetime15Lifetime1 = 19;
              QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime15Lifetime1, var1, (byte) -30, var4Lifetime15Lifetime1, 1);
            }
            if (5 == CurrentLevelState.field_a) {
              var3Lifetime16 = 19;
              var4Lifetime16 = 12;
              QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime16, var1, (byte) 58, var4Lifetime16, 1);
            }
            if (CurrentLevelState.field_a == 6) {
              var4Lifetime17 = 11;
              var3Lifetime17 = 13;
              QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime17, var1, (byte) 67, var4Lifetime17, 3);
            }
            if (CurrentLevelState.field_a == 7) {
              var3Lifetime18 = 2;
              var4Lifetime18 = 7;
              QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime18, var1, (byte) 91, var4Lifetime18, 18);
            }
            if (CurrentLevelState.field_a != 8) {
              if (CurrentLevelState.field_a == 9) {
                var3Lifetime19 = 4;
                var4Lifetime19 = 17;
                QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime19, var1, (byte) -71, var4Lifetime19, 2);
                var4Lifetime19Lifetime1 = 24;
                var3Lifetime19Lifetime1 = 4;
                QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime19Lifetime1, var1, (byte) 107, var4Lifetime19Lifetime1, 2);
                var3Lifetime19Lifetime2 = 9;
                var4Lifetime19Lifetime2 = 30;
                QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime19Lifetime2, var1, (byte) 56, var4Lifetime19Lifetime2, 2);
              }
              if (param0 == 7) {
                return;
              }
              TutorialAndNoticeDrawing.drawTutorialGuidance(-74);
              return;
            }
            QuickChatPhraseRepository.field_a[8].field_a = 115;
            QuickChatPhraseRepository.field_a[8].field_l = 250;
            QuickChatPhraseRepository.field_a[8].drawTooltip(18);
            if (CurrentLevelState.field_a == 9) {
              var3Lifetime20 = 4;
              var4Lifetime20 = 17;
              QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime20, var1, (byte) -71, var4Lifetime20, 2);
              var4Lifetime20Lifetime1 = 24;
              var3Lifetime20Lifetime1 = 4;
              QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime20Lifetime1, var1, (byte) 107, var4Lifetime20Lifetime1, 2);
              var3Lifetime20Lifetime2 = 9;
              var4Lifetime20Lifetime2 = 30;
              QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime20Lifetime2, var1, (byte) 56, var4Lifetime20Lifetime2, 2);
            }
            if (param0 != 7) {
              TutorialAndNoticeDrawing.drawTutorialGuidance(-74);
            }
            return;
          }
          var3Lifetime1 = 17;
          var4Lifetime1 = 24;
          if (IntHashTable.field_c[var4Lifetime1][var3Lifetime1] == 0) {
            QuickChatPhraseRepository.drawHighlightedTileArea(var2, var3Lifetime1, var1, (byte) 64, var4Lifetime1, var2);
          }
          var3Lifetime2 = 18;
          var4Lifetime2 = 25;
          if (IntHashTable.field_c[var4Lifetime2][var3Lifetime2] == 0) {
            QuickChatPhraseRepository.drawHighlightedTileArea(var2, var3Lifetime2, var1, (byte) 76, var4Lifetime2, var2);
          }
          var3Lifetime3 = 19;
          var4Lifetime3 = 26;
          if (IntHashTable.field_c[var4Lifetime3][var3Lifetime3] == 0) {
            QuickChatPhraseRepository.drawHighlightedTileArea(var2, var3Lifetime3, var1, (byte) 58, var4Lifetime3, var2);
            if (CurrentLevelState.field_a == 2) {
              var4Lifetime3 = 20;
              var3Lifetime3 = 4;
              if (0 != IntHashTable.field_c[var4Lifetime3][var3Lifetime3]) {
                var2 = 3;
                QuickChatPhraseRepository.drawHighlightedTileArea(var2, var3Lifetime3, var1, (byte) -54, var4Lifetime3, var2);
              }
            }
            if (3 == CurrentLevelState.field_a) {
              var4Lifetime3 = 18;
              var3Lifetime3 = 4;
              QuickChatPhraseRepository.drawHighlightedTileArea(18, var3Lifetime3, var1, (byte) 102, var4Lifetime3, 1);
              QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime3, var1, (byte) 65, var4Lifetime3, 10);
            }
            if (CurrentLevelState.field_a == 4) {
              var4Lifetime3 = 18;
              var3Lifetime3 = 13;
              QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime3, var1, (byte) -48, var4Lifetime3, 1);
              var3Lifetime3 = 4;
              var4Lifetime3 = 19;
              QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime3, var1, (byte) -30, var4Lifetime3, 1);
            }
            if (5 == CurrentLevelState.field_a) {
              var3Lifetime3 = 19;
              var4Lifetime3 = 12;
              QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime3, var1, (byte) 58, var4Lifetime3, 1);
            }
            if (CurrentLevelState.field_a == 6) {
              var4Lifetime3 = 11;
              var3Lifetime3 = 13;
              QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime3, var1, (byte) 67, var4Lifetime3, 3);
            }
            if (CurrentLevelState.field_a == 7) {
              var3Lifetime3 = 2;
              var4Lifetime3 = 7;
              QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime3, var1, (byte) 91, var4Lifetime3, 18);
            }
            if (CurrentLevelState.field_a != 8) {
              if (CurrentLevelState.field_a == 9) {
                var3Lifetime3 = 4;
                var4Lifetime3 = 17;
                QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime3, var1, (byte) -71, var4Lifetime3, 2);
                var4Lifetime3 = 24;
                var3Lifetime3 = 4;
                QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime3, var1, (byte) 107, var4Lifetime3, 2);
                var3Lifetime3 = 9;
                var4Lifetime3 = 30;
                QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime3, var1, (byte) 56, var4Lifetime3, 2);
              }
              if (param0 == 7) {
                return;
              }
              TutorialAndNoticeDrawing.drawTutorialGuidance(-74);
              return;
            }
            QuickChatPhraseRepository.field_a[8].field_a = 115;
            QuickChatPhraseRepository.field_a[8].field_l = 250;
            QuickChatPhraseRepository.field_a[8].drawTooltip(18);
            if (CurrentLevelState.field_a == 9) {
              var3Lifetime3 = 4;
              var4Lifetime3 = 17;
              QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime3, var1, (byte) -71, var4Lifetime3, 2);
              var4Lifetime3 = 24;
              var3Lifetime3 = 4;
              QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime3, var1, (byte) 107, var4Lifetime3, 2);
              var3Lifetime3 = 9;
              var4Lifetime3 = 30;
              QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime3, var1, (byte) 56, var4Lifetime3, 2);
            }
            if (param0 != 7) {
              TutorialAndNoticeDrawing.drawTutorialGuidance(-74);
            }
            return;
          }
          if (CurrentLevelState.field_a == 2) {
            var4Lifetime4 = 20;
            var3Lifetime4 = 4;
            if (0 != IntHashTable.field_c[var4Lifetime4][var3Lifetime4]) {
              var2Lifetime1 = 3;
              QuickChatPhraseRepository.drawHighlightedTileArea(var2Lifetime1, var3Lifetime4, var1, (byte) -54, var4Lifetime4, var2Lifetime1);
            }
          }
          if (3 == CurrentLevelState.field_a) {
            var4Lifetime5 = 18;
            var3Lifetime5 = 4;
            QuickChatPhraseRepository.drawHighlightedTileArea(18, var3Lifetime5, var1, (byte) 102, var4Lifetime5, 1);
            QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime5, var1, (byte) 65, var4Lifetime5, 10);
          }
          if (CurrentLevelState.field_a == 4) {
            var4Lifetime6 = 18;
            var3Lifetime6 = 13;
            QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime6, var1, (byte) -48, var4Lifetime6, 1);
            var3Lifetime6Lifetime1 = 4;
            var4Lifetime6Lifetime1 = 19;
            QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime6Lifetime1, var1, (byte) -30, var4Lifetime6Lifetime1, 1);
          }
          if (5 == CurrentLevelState.field_a) {
            var3Lifetime7 = 19;
            var4Lifetime7 = 12;
            QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime7, var1, (byte) 58, var4Lifetime7, 1);
          }
          if (CurrentLevelState.field_a == 6) {
            var4Lifetime8 = 11;
            var3Lifetime8 = 13;
            QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime8, var1, (byte) 67, var4Lifetime8, 3);
          }
          if (CurrentLevelState.field_a == 7) {
            var3Lifetime9 = 2;
            var4Lifetime9 = 7;
            QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime9, var1, (byte) 91, var4Lifetime9, 18);
          }
          if (CurrentLevelState.field_a == 8) {
            QuickChatPhraseRepository.field_a[8].field_a = 115;
            QuickChatPhraseRepository.field_a[8].field_l = 250;
            QuickChatPhraseRepository.field_a[8].drawTooltip(18);
            if (CurrentLevelState.field_a == 9) {
              var3Lifetime10 = 4;
              var4Lifetime10 = 17;
              QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime10, var1, (byte) -71, var4Lifetime10, 2);
              var4Lifetime10Lifetime1 = 24;
              var3Lifetime10Lifetime1 = 4;
              QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime10Lifetime1, var1, (byte) 107, var4Lifetime10Lifetime1, 2);
              var3Lifetime10Lifetime2 = 9;
              var4Lifetime10Lifetime2 = 30;
              QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime10Lifetime2, var1, (byte) 56, var4Lifetime10Lifetime2, 2);
            }
            if (param0 == 7) {
              return;
            }
            TutorialAndNoticeDrawing.drawTutorialGuidance(-74);
            return;
          }
          if (CurrentLevelState.field_a != 9) {
            if (param0 == 7) {
              return;
            }
            TutorialAndNoticeDrawing.drawTutorialGuidance(-74);
            return;
          }
          var3Lifetime11 = 4;
          var4Lifetime11 = 17;
          QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime11, var1, (byte) -71, var4Lifetime11, 2);
          var4Lifetime12 = 24;
          var3Lifetime12 = 4;
          QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime12, var1, (byte) 107, var4Lifetime12, 2);
          var3Lifetime13 = 9;
          var4Lifetime13 = 30;
          QuickChatPhraseRepository.drawHighlightedTileArea(1, var3Lifetime13, var1, (byte) 56, var4Lifetime13, 2);
        }
        if (param0 == 7) {
          return;
        }
        TutorialAndNoticeDrawing.drawTutorialGuidance(-74);
    }

    final static void configureOverlayFontsAndLayout(int param0, int param1, BitmapFont param2, BitmapFont param3) {
        try {
          GameAudioResources.field_e = param3;
          if (param0 != -5237) {
            field_b = -126;
          }
          CorrectedClock.field_a = param2;
          PendingControlRequest.field_l = param1;
          GuestPlayConfirmationForm.setNoticeCenter(SoftwareRasterizer.field_d / 2, SoftwareRasterizer.field_k / 2, (byte) 70);
          RankingRequest.setTextLayoutMetrics(0, param2.field_K + param2.field_y, param2.field_y, param3.field_y + param3.field_K, param3.field_y);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "bk.C(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 == 6564) {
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
        field_c = "Quit";
        field_d = new IntrusiveDeque();
        field_a = new MenuSelectionInput(1);
    }
}
