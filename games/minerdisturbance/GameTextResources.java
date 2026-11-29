/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameTextResources {
    static String field_a;
    static String field_b;

    public static void clearAccountValidationText(byte param0) {
        field_b = null;
        if (param0 <= 73) {
          return;
        }
        try {
          field_a = null;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "lg.B(" + param0 + ')');
        }
    }

    final static void loadGameInterfaceText(ResourceArchive param0, int param1) {
        class GameTextLoader {
            RuntimeException stackIn_1680_0;
            StringBuilder stackIn_1680_1;
            String stackIn_1681_2;
            RuntimeException decompiledCaughtException;
            byte[] var2;
            RuntimeException var2_ref;
            int var3;
            ResourceArchive param0;
            int param1;
            boolean finished;
            GameTextLoader(ResourceArchive initialParam0, int initialParam1) {
                this.param0 = initialParam0;
                this.param1 = initialParam1;
                this.stackIn_1680_0 = null;
                this.stackIn_1680_1 = null;
                this.stackIn_1681_2 = null;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
            }
            void loadCaptionsAchievementsInstructionsAndRankNames() throws java.lang.RuntimeException {
                SessionTransitionSupport.field_d = param0;
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "caption1");
                if (var2 != null) {
                  HighscoreSubmissionQueue.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, 43);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "caption2");
                if (null != var2) {
                  MineAchievementDescriptions.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "caption3");
                if (var2 != null) {
                  IndexedSpriteState.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, 71);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "caption4");
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_g = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "caption5");
                if (var2 != null) {
                  SoundEffectPlayback.field_r = FullscreenStatusDialog.decodeCp1252Bytes(var2, -5);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "caption6");
                if (var2 != null) {
                  MusicPatch.field_u = FullscreenStatusDialog.decodeCp1252Bytes(var2, 67);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "caption7");
                if (var2 != null) {
                  SpriteAndAccountValidationState.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, 89);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,0");
                if (null != var2) {
                  CipherPacketBuffer.field_A[0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 23);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,1");
                if (var2 != null) {
                  CipherPacketBuffer.field_A[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 66);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,2");
                if (var2 != null) {
                  CipherPacketBuffer.field_A[2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 100);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,3");
                if (var2 != null) {
                  CipherPacketBuffer.field_A[3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 104);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,4");
                if (var2 != null) {
                  CipherPacketBuffer.field_A[4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,5");
                if (var2 != null) {
                  CipherPacketBuffer.field_A[5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 15);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,6");
                if (null != var2) {
                  CipherPacketBuffer.field_A[6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,7");
                if (var2 != null) {
                  CipherPacketBuffer.field_A[7] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 31);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,8");
                if (null != var2) {
                  CipherPacketBuffer.field_A[8] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 77);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,9");
                if (var2 != null) {
                  CipherPacketBuffer.field_A[9] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,10");
                if (null != var2) {
                  CipherPacketBuffer.field_A[10] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,11");
                if (null != var2) {
                  CipherPacketBuffer.field_A[11] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,12");
                if (null != var2) {
                  CipherPacketBuffer.field_A[12] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,13");
                if (var2 != null) {
                  CipherPacketBuffer.field_A[13] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,14");
                if (null != var2) {
                  CipherPacketBuffer.field_A[14] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,15");
                if (null != var2) {
                  CipherPacketBuffer.field_A[15] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,16");
                if (var2 != null) {
                  CipherPacketBuffer.field_A[16] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 123);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,17");
                if (var2 != null) {
                  CipherPacketBuffer.field_A[17] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,18");
                if (var2 != null) {
                  CipherPacketBuffer.field_A[18] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 13);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,19");
                if (null != var2) {
                  CipherPacketBuffer.field_A[19] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,20");
                if (null != var2) {
                  CipherPacketBuffer.field_A[20] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,21");
                if (var2 != null) {
                  CipherPacketBuffer.field_A[21] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 66);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,22");
                if (var2 != null) {
                  CipherPacketBuffer.field_A[22] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,23");
                if (var2 != null) {
                  CipherPacketBuffer.field_A[23] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 59);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,24");
                if (null != var2) {
                  CipherPacketBuffer.field_A[24] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,25");
                if (var2 != null) {
                  CipherPacketBuffer.field_A[25] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,26");
                if (null != var2) {
                  CipherPacketBuffer.field_A[26] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,27");
                if (var2 != null) {
                  CipherPacketBuffer.field_A[27] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,28");
                if (var2 != null) {
                  CipherPacketBuffer.field_A[28] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 32);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,29");
                if (var2 != null) {
                  CipherPacketBuffer.field_A[29] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 98);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,30");
                if (null != var2) {
                  CipherPacketBuffer.field_A[30] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 71);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,31");
                if (null != var2) {
                  CipherPacketBuffer.field_A[31] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,32");
                if (null != var2) {
                  CipherPacketBuffer.field_A[32] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 92);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_names,33");
                if (null != var2) {
                  CipherPacketBuffer.field_A[33] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 3);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,0");
                if (null != var2) {
                  MineAchievementDescriptions.field_g[0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,1");
                if (null != var2) {
                  MineAchievementDescriptions.field_g[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,2");
                if (var2 != null) {
                  MineAchievementDescriptions.field_g[2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 0);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,3");
                if (null != var2) {
                  MineAchievementDescriptions.field_g[3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 105);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,4");
                if (null != var2) {
                  MineAchievementDescriptions.field_g[4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 31);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,5");
                if (var2 != null) {
                  MineAchievementDescriptions.field_g[5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 93);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,6");
                if (var2 != null) {
                  MineAchievementDescriptions.field_g[6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 123);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,7");
                if (null != var2) {
                  MineAchievementDescriptions.field_g[7] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 82);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,8");
                if (null != var2) {
                  MineAchievementDescriptions.field_g[8] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,9");
                if (null != var2) {
                  MineAchievementDescriptions.field_g[9] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,10");
                if (var2 != null) {
                  MineAchievementDescriptions.field_g[10] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,11");
                if (var2 != null) {
                  MineAchievementDescriptions.field_g[11] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 101);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,12");
                if (null != var2) {
                  MineAchievementDescriptions.field_g[12] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,13");
                if (var2 != null) {
                  MineAchievementDescriptions.field_g[13] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,14");
                if (null != var2) {
                  MineAchievementDescriptions.field_g[14] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 7);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,15");
                if (var2 != null) {
                  MineAchievementDescriptions.field_g[15] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,16");
                if (var2 != null) {
                  MineAchievementDescriptions.field_g[16] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -8);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,17");
                if (var2 != null) {
                  MineAchievementDescriptions.field_g[17] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,18");
                if (var2 != null) {
                  MineAchievementDescriptions.field_g[18] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,19");
                if (null != var2) {
                  MineAchievementDescriptions.field_g[19] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 104);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,20");
                if (null != var2) {
                  MineAchievementDescriptions.field_g[20] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 71);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,21");
                if (var2 != null) {
                  MineAchievementDescriptions.field_g[21] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,22");
                if (var2 != null) {
                  MineAchievementDescriptions.field_g[22] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,23");
                if (var2 != null) {
                  MineAchievementDescriptions.field_g[23] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 99);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,24");
                if (null != var2) {
                  MineAchievementDescriptions.field_g[24] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,25");
                if (null != var2) {
                  MineAchievementDescriptions.field_g[25] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,26");
                if (var2 != null) {
                  MineAchievementDescriptions.field_g[26] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 107);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,27");
                if (null != var2) {
                  MineAchievementDescriptions.field_g[27] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 88);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,28");
                if (var2 != null) {
                  MineAchievementDescriptions.field_g[28] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,29");
                if (null != var2) {
                  MineAchievementDescriptions.field_g[29] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,30");
                if (var2 != null) {
                  MineAchievementDescriptions.field_g[30] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 85);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,31");
                if (null != var2) {
                  MineAchievementDescriptions.field_g[31] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,32");
                if (var2 != null) {
                  MineAchievementDescriptions.field_g[32] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_criteria,33");
                if (null != var2) {
                  MineAchievementDescriptions.field_g[33] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,0");
                if (null != var2) {
                  AccountNameSuggestionSupport.field_a[0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,1");
                if (null != var2) {
                  AccountNameSuggestionSupport.field_a[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -1);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,2");
                if (var2 != null) {
                  AccountNameSuggestionSupport.field_a[2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 123);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,3");
                if (var2 != null) {
                  AccountNameSuggestionSupport.field_a[3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 45);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,4");
                if (var2 != null) {
                  AccountNameSuggestionSupport.field_a[4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 114);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,5");
                if (null != var2) {
                  AccountNameSuggestionSupport.field_a[5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 72);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,6");
                if (var2 != null) {
                  AccountNameSuggestionSupport.field_a[6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,7");
                if (var2 != null) {
                  AccountNameSuggestionSupport.field_a[7] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,8");
                if (null != var2) {
                  AccountNameSuggestionSupport.field_a[8] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 29);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,9");
                if (var2 != null) {
                  AccountNameSuggestionSupport.field_a[9] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,11");
                if (null != var2) {
                  AccountNameSuggestionSupport.field_a[11] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 11);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,12");
                if (null != var2) {
                  AccountNameSuggestionSupport.field_a[12] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,13");
                if (null != var2) {
                  AccountNameSuggestionSupport.field_a[13] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,14");
                if (var2 != null) {
                  AccountNameSuggestionSupport.field_a[14] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 109);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,15");
                if (var2 != null) {
                  AccountNameSuggestionSupport.field_a[15] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,16");
                if (null != var2) {
                  AccountNameSuggestionSupport.field_a[16] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,17");
                if (null != var2) {
                  AccountNameSuggestionSupport.field_a[17] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 95);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,18");
                if (null != var2) {
                  AccountNameSuggestionSupport.field_a[18] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,19");
                if (var2 != null) {
                  AccountNameSuggestionSupport.field_a[19] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,21");
                if (null != var2) {
                  AccountNameSuggestionSupport.field_a[21] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 57);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,24");
                if (var2 != null) {
                  AccountNameSuggestionSupport.field_a[24] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,25");
                if (null != var2) {
                  AccountNameSuggestionSupport.field_a[25] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 67);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,26");
                if (var2 != null) {
                  AccountNameSuggestionSupport.field_a[26] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,27");
                if (var2 != null) {
                  AccountNameSuggestionSupport.field_a[27] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 97);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,28");
                if (null != var2) {
                  AccountNameSuggestionSupport.field_a[28] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 68);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,31");
                if (null != var2) {
                  AccountNameSuggestionSupport.field_a[31] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 95);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievement_completion,33");
                if (var2 != null) {
                  AccountNameSuggestionSupport.field_a[33] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "noAchievements");
                if (var2 != null) {
                  Bzip2State.field_K = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "obscured");
                if (null != var2) {
                  MineAudioAndAssetSupport.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "resetTips");
                if (null != var2) {
                  NetworkArchiveRequest.field_H = FullscreenStatusDialog.decodeCp1252Bytes(var2, 105);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tips");
                if (null != var2) {
                  MusicPatchPcmStream.field_t = FullscreenStatusDialog.decodeCp1252Bytes(var2, 8);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "login");
                if (var2 != null) {
                  MineDebrisParticle.field_n = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,0,0");
                if (null != var2) {
                  MineStoryText.field_b[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,0,1");
                if (var2 != null) {
                  MineStoryText.field_b[0][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 56);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,0,2");
                if (var2 != null) {
                  MineStoryText.field_b[0][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 63);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,0,3");
                if (var2 != null) {
                  MineStoryText.field_b[0][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -6);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,0,4");
                if (null != var2) {
                  MineStoryText.field_b[0][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 109);
                }
                if (param1 >= -35) {
                  GameTextResources.loadGameInterfaceText((ResourceArchive) null, -75);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,1,0");
                if (var2 != null) {
                  MineStoryText.field_b[1][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 12);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,1,1");
                if (var2 != null) {
                  MineStoryText.field_b[1][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,1,2");
                if (var2 != null) {
                  MineStoryText.field_b[1][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,1,3");
                if (var2 != null) {
                  MineStoryText.field_b[1][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 41);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,2,0");
                if (null != var2) {
                  MineStoryText.field_b[2][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,2,1");
                if (var2 != null) {
                  MineStoryText.field_b[2][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,2,2");
                if (var2 != null) {
                  MineStoryText.field_b[2][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 8);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,2,3");
                if (null != var2) {
                  MineStoryText.field_b[2][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 45);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,2,4");
                if (var2 != null) {
                  MineStoryText.field_b[2][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,2,5");
                if (null != var2) {
                  MineStoryText.field_b[2][5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,2,6");
                if (null != var2) {
                  MineStoryText.field_b[2][6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,3,0");
                if (var2 != null) {
                  MineStoryText.field_b[3][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 88);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,4,0");
                if (null != var2) {
                  MineStoryText.field_b[4][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,4,1");
                if (null != var2) {
                  MineStoryText.field_b[4][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,4,2");
                if (null != var2) {
                  MineStoryText.field_b[4][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,5,0");
                if (null != var2) {
                  MineStoryText.field_b[5][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 81);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,5,1");
                if (var2 != null) {
                  MineStoryText.field_b[5][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,5,2");
                if (null != var2) {
                  MineStoryText.field_b[5][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,5,3");
                if (var2 != null) {
                  MineStoryText.field_b[5][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 46);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,5,4");
                if (null != var2) {
                  MineStoryText.field_b[5][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION,6,0");
                if (null != var2) {
                  MineStoryText.field_b[6][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION_TITLES,0");
                if (var2 != null) {
                  AccountTextInput.field_f[0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION_TITLES,1");
                if (var2 != null) {
                  AccountTextInput.field_f[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 98);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION_TITLES,2");
                if (null != var2) {
                  AccountTextInput.field_f[2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 78);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION_TITLES,3");
                if (var2 != null) {
                  AccountTextInput.field_f[3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 58);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION_TITLES,4");
                if (null != var2) {
                  AccountTextInput.field_f[4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION_TITLES,5");
                if (null != var2) {
                  AccountTextInput.field_f[5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "INSTRUCTION_TITLES,6");
                if (null != var2) {
                  AccountTextInput.field_f[6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 83);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "notLoggedIn");
                if (var2 != null) {
                  AwtRasterBuffer.field_j = FullscreenStatusDialog.decodeCp1252Bytes(var2, -1);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "loseProgress");
                if (var2 != null) {
                  MineEditorTools.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, 6);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingsStrings,0,0");
                if (null != var2) {
                  MineRankDescriptions.field_c[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingsStrings,0,1");
                if (var2 != null) {
                  MineRankDescriptions.field_c[0][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 94);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingsStrings,0,2");
                if (var2 != null) {
                  MineRankDescriptions.field_c[0][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 53);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingsStrings,0,3");
                if (null != var2) {
                  MineRankDescriptions.field_c[0][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingsStrings,0,4");
                if (var2 != null) {
                  MineRankDescriptions.field_c[0][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingsStrings,0,5");
                if (var2 != null) {
                  MineRankDescriptions.field_c[0][5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingsStrings,0,6");
                if (null != var2) {
                  MineRankDescriptions.field_c[0][6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingsStrings,0,7");
                if (var2 != null) {
                  MineRankDescriptions.field_c[0][7] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingsStrings,0,8");
                if (var2 != null) {
                  MineRankDescriptions.field_c[0][8] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingsStrings,0,9");
                if (var2 != null) {
                  MineRankDescriptions.field_c[0][9] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 82);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingsStrings,1,0");
                if (null != var2) {
                  MineRankDescriptions.field_c[1][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 40);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingsStrings,1,1");
                if (var2 != null) {
                  MineRankDescriptions.field_c[1][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 26);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingsStrings,1,2");
                if (var2 != null) {
                  MineRankDescriptions.field_c[1][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingsStrings,1,3");
                if (var2 != null) {
                  MineRankDescriptions.field_c[1][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 68);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingsStrings,1,4");
                if (null != var2) {
                  MineRankDescriptions.field_c[1][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 83);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingsStrings,1,5");
                if (null != var2) {
                  MineRankDescriptions.field_c[1][5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingsStrings,1,6");
                if (var2 != null) {
                  MineRankDescriptions.field_c[1][6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingsStrings,1,7");
                if (var2 != null) {
                  MineRankDescriptions.field_c[1][7] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 96);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingsStrings,1,8");
                if (var2 != null) {
                  MineRankDescriptions.field_c[1][8] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingsStrings,1,9");
                if (var2 != null) {
                  MineRankDescriptions.field_c[1][9] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingWorm");
                if (null != var2) {
                  StartupMediaSupport.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, 71);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingMiner");
                if (null != var2) {
                  PlaceBonesEditorTool.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, 23);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingSplasher");
                if (null != var2) {
                  DropTargetWidgetContainer.field_J = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingMeddling");
                if (var2 != null) {
                  ExpansionPanelState.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingMacho");
                if (var2 != null) {
                  ClientNoticeAndMouseSupport.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, 58);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingMaestro");
                if (var2 != null) {
                  SpriteFrameLoader.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingMega");
                if (var2 != null) {
                  FinishEditingAction.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingMagma");
                if (null != var2) {
                  WhirlpoolHasher.field_n = FullscreenStatusDialog.decodeCp1252Bytes(var2, 52);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingPitLord");
                if (var2 != null) {
                  DelimitedTextRecord.field_r = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingMhor");
                if (null != var2) {
                  CheckboxWidgetRenderer.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, 58);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingFrozen");
                if (null != var2) {
                  TintedButtonRenderer.field_z = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingInsipid");
                if (null != var2) {
                  DialogMessagePane.field_O = FullscreenStatusDialog.decodeCp1252Bytes(var2, 15);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingCaver");
                if (null != var2) {
                  PlaceWalrusEditorTool.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, 81);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingDiver");
                if (null != var2) {
                  NanoFrameTimer.field_j = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingBreaker");
                if (var2 != null) {
                  FullscreenStatusDialog.field_ab = FullscreenStatusDialog.decodeCp1252Bytes(var2, 127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingBoreal");
                if (null != var2) {
                  ModalDialogHost.field_N = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingArcticExplorer");
                if (null != var2) {
                  CheckboxWidget.field_L = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingIceman");
                if (null != var2) {
                  ClearRockEditorTool.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, 88);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingPolarPrince");
                if (null != var2) {
                  AccountRequestState.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "rankingKingOfTheSnowMen");
                if (null != var2) {
                  PlaceFreeziumOreEditorTool.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,0,0");
                if (null != var2) {
                  AchievementSubmission.field_u[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 85);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,0,1");
                if (var2 != null) {
                  AchievementSubmission.field_u[0][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,0,2");
                if (null != var2) {
                  AchievementSubmission.field_u[0][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,0,3");
                if (null != var2) {
                  AchievementSubmission.field_u[0][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 102);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,0,4");
                if (null != var2) {
                  AchievementSubmission.field_u[0][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 66);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,0,5");
                if (null != var2) {
                  AchievementSubmission.field_u[0][5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,0,6");
                if (null != var2) {
                  AchievementSubmission.field_u[0][6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,0,7");
                if (null != var2) {
                  AchievementSubmission.field_u[0][7] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,0,8");
                if (null != var2) {
                  AchievementSubmission.field_u[0][8] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,0,9");
                if (var2 != null) {
                  AchievementSubmission.field_u[0][9] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 26);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,1,0");
                if (var2 != null) {
                  AchievementSubmission.field_u[1][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -1);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,1,1");
                if (null != var2) {
                  AchievementSubmission.field_u[1][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,1,2");
                if (var2 != null) {
                  AchievementSubmission.field_u[1][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,1,3");
                if (var2 != null) {
                  AchievementSubmission.field_u[1][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 49);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,1,4");
                if (null != var2) {
                  AchievementSubmission.field_u[1][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 4);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,1,5");
                if (null != var2) {
                  AchievementSubmission.field_u[1][5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,1,6");
                if (var2 != null) {
                  AchievementSubmission.field_u[1][6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,1,7");
                if (var2 != null) {
                  AchievementSubmission.field_u[1][7] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,1,8");
                if (null != var2) {
                  AchievementSubmission.field_u[1][8] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,2,0");
                if (null != var2) {
                  AchievementSubmission.field_u[2][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 8);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,2,1");
                if (null != var2) {
                  AchievementSubmission.field_u[2][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,2,2");
                if (null != var2) {
                  AchievementSubmission.field_u[2][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 82);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,2,3");
                if (var2 != null) {
                  AchievementSubmission.field_u[2][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,2,4");
                if (null != var2) {
                  AchievementSubmission.field_u[2][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 2);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,2,5");
                if (var2 != null) {
                  AchievementSubmission.field_u[2][5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,2,6");
                if (null != var2) {
                  AchievementSubmission.field_u[2][6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,3,0");
                if (var2 != null) {
                  AchievementSubmission.field_u[3][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,3,1");
                if (var2 != null) {
                  AchievementSubmission.field_u[3][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,3,2");
                if (null != var2) {
                  AchievementSubmission.field_u[3][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,3,3");
                if (null != var2) {
                  AchievementSubmission.field_u[3][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 65);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,3,4");
                if (var2 != null) {
                  AchievementSubmission.field_u[3][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 30);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,3,5");
                if (var2 != null) {
                  AchievementSubmission.field_u[3][5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,3,6");
                if (null != var2) {
                  AchievementSubmission.field_u[3][6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,3,7");
                if (null != var2) {
                  AchievementSubmission.field_u[3][7] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 114);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,3,8");
                if (var2 != null) {
                  AchievementSubmission.field_u[3][8] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,3,9");
                if (null != var2) {
                  AchievementSubmission.field_u[3][9] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 83);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,4,0");
                if (null != var2) {
                  AchievementSubmission.field_u[4][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,4,1");
                if (var2 != null) {
                  AchievementSubmission.field_u[4][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,4,2");
                if (var2 != null) {
                  AchievementSubmission.field_u[4][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,4,3");
                if (null != var2) {
                  AchievementSubmission.field_u[4][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,4,4");
                if (var2 != null) {
                  AchievementSubmission.field_u[4][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 95);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,4,5");
                if (null != var2) {
                  AchievementSubmission.field_u[4][5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,4,6");
                if (null != var2) {
                  AchievementSubmission.field_u[4][6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,5,0");
                if (null != var2) {
                  AchievementSubmission.field_u[5][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -5);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,5,1");
                if (null != var2) {
                  AchievementSubmission.field_u[5][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
            }
            void loadDeathMessagesTutorialAndVolcanoText() throws java.lang.RuntimeException {
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,5,2");
                if (var2 != null) {
                  AchievementSubmission.field_u[5][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 54);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,5,3");
                if (null != var2) {
                  AchievementSubmission.field_u[5][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,5,4");
                if (var2 != null) {
                  AchievementSubmission.field_u[5][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 7);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,5,5");
                if (null != var2) {
                  AchievementSubmission.field_u[5][5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,5,6");
                if (null != var2) {
                  AchievementSubmission.field_u[5][6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 80);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,5,7");
                if (var2 != null) {
                  AchievementSubmission.field_u[5][7] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,5,8");
                if (var2 != null) {
                  AchievementSubmission.field_u[5][8] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 7);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,6,0");
                if (var2 != null) {
                  AchievementSubmission.field_u[6][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,6,1");
                if (var2 != null) {
                  AchievementSubmission.field_u[6][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,6,2");
                if (null != var2) {
                  AchievementSubmission.field_u[6][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,6,3");
                if (var2 != null) {
                  AchievementSubmission.field_u[6][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 38);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,6,4");
                if (null != var2) {
                  AchievementSubmission.field_u[6][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 94);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,6,5");
                if (var2 != null) {
                  AchievementSubmission.field_u[6][5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 120);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,6,6");
                if (null != var2) {
                  AchievementSubmission.field_u[6][6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 82);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,6,7");
                if (var2 != null) {
                  AchievementSubmission.field_u[6][7] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,6,8");
                if (null != var2) {
                  AchievementSubmission.field_u[6][8] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,6,9");
                if (null != var2) {
                  AchievementSubmission.field_u[6][9] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,6,10");
                if (var2 != null) {
                  AchievementSubmission.field_u[6][10] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,6,11");
                if (var2 != null) {
                  AchievementSubmission.field_u[6][11] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,7,0");
                if (null != var2) {
                  AchievementSubmission.field_u[7][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,7,1");
                if (var2 != null) {
                  AchievementSubmission.field_u[7][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 29);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,7,2");
                if (null != var2) {
                  AchievementSubmission.field_u[7][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 107);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,7,3");
                if (var2 != null) {
                  AchievementSubmission.field_u[7][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,7,4");
                if (var2 != null) {
                  AchievementSubmission.field_u[7][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 6);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,7,5");
                if (null != var2) {
                  AchievementSubmission.field_u[7][5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 87);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,7,6");
                if (null != var2) {
                  AchievementSubmission.field_u[7][6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 50);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,7,7");
                if (var2 != null) {
                  AchievementSubmission.field_u[7][7] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 84);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,7,8");
                if (null != var2) {
                  AchievementSubmission.field_u[7][8] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 42);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,8,0");
                if (null != var2) {
                  AchievementSubmission.field_u[8][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,8,1");
                if (var2 != null) {
                  AchievementSubmission.field_u[8][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,8,2");
                if (null != var2) {
                  AchievementSubmission.field_u[8][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 110);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,8,3");
                if (null != var2) {
                  AchievementSubmission.field_u[8][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 19);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,8,4");
                if (null != var2) {
                  AchievementSubmission.field_u[8][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 27);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,8,5");
                if (var2 != null) {
                  AchievementSubmission.field_u[8][5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,8,6");
                if (null != var2) {
                  AchievementSubmission.field_u[8][6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,8,7");
                if (var2 != null) {
                  AchievementSubmission.field_u[8][7] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,8,8");
                if (null != var2) {
                  AchievementSubmission.field_u[8][8] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 82);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,8,9");
                if (null != var2) {
                  AchievementSubmission.field_u[8][9] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 10);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,8,10");
                if (null != var2) {
                  AchievementSubmission.field_u[8][10] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 99);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,9,0");
                if (var2 != null) {
                  AchievementSubmission.field_u[9][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,9,1");
                if (var2 != null) {
                  AchievementSubmission.field_u[9][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,9,2");
                if (var2 != null) {
                  AchievementSubmission.field_u[9][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 18);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,9,3");
                if (null != var2) {
                  AchievementSubmission.field_u[9][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 12);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,9,4");
                if (var2 != null) {
                  AchievementSubmission.field_u[9][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,9,5");
                if (var2 != null) {
                  AchievementSubmission.field_u[9][5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,9,6");
                if (null != var2) {
                  AchievementSubmission.field_u[9][6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 49);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,10,0");
                if (null != var2) {
                  AchievementSubmission.field_u[10][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 86);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,10,1");
                if (null != var2) {
                  AchievementSubmission.field_u[10][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 106);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,10,2");
                if (var2 != null) {
                  AchievementSubmission.field_u[10][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,10,3");
                if (var2 != null) {
                  AchievementSubmission.field_u[10][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -10);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,10,4");
                if (null != var2) {
                  AchievementSubmission.field_u[10][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 46);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,10,5");
                if (var2 != null) {
                  AchievementSubmission.field_u[10][5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,10,6");
                if (null != var2) {
                  AchievementSubmission.field_u[10][6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,10,7");
                if (null != var2) {
                  AchievementSubmission.field_u[10][7] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 105);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,10,8");
                if (var2 != null) {
                  AchievementSubmission.field_u[10][8] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,11,0");
                if (null != var2) {
                  AchievementSubmission.field_u[11][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,11,1");
                if (var2 != null) {
                  AchievementSubmission.field_u[11][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,11,2");
                if (null != var2) {
                  AchievementSubmission.field_u[11][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 102);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,11,3");
                if (null != var2) {
                  AchievementSubmission.field_u[11][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,11,4");
                if (var2 != null) {
                  AchievementSubmission.field_u[11][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,11,5");
                if (null != var2) {
                  AchievementSubmission.field_u[11][5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 65);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,11,6");
                if (var2 != null) {
                  AchievementSubmission.field_u[11][6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,11,7");
                if (var2 != null) {
                  AchievementSubmission.field_u[11][7] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 74);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,11,8");
                if (var2 != null) {
                  AchievementSubmission.field_u[11][8] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,12,0");
                if (null != var2) {
                  AchievementSubmission.field_u[12][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,12,1");
                if (var2 != null) {
                  AchievementSubmission.field_u[12][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 106);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,12,2");
                if (null != var2) {
                  AchievementSubmission.field_u[12][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,12,3");
                if (null != var2) {
                  AchievementSubmission.field_u[12][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 108);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,12,4");
                if (null != var2) {
                  AchievementSubmission.field_u[12][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,12,5");
                if (null != var2) {
                  AchievementSubmission.field_u[12][5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 18);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,12,6");
                if (var2 != null) {
                  AchievementSubmission.field_u[12][6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 50);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,13,0");
                if (null != var2) {
                  AchievementSubmission.field_u[13][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,13,1");
                if (var2 != null) {
                  AchievementSubmission.field_u[13][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 77);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,13,2");
                if (null != var2) {
                  AchievementSubmission.field_u[13][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 102);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,13,3");
                if (null != var2) {
                  AchievementSubmission.field_u[13][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,13,4");
                if (null != var2) {
                  AchievementSubmission.field_u[13][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 73);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,13,5");
                if (var2 != null) {
                  AchievementSubmission.field_u[13][5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,13,6");
                if (var2 != null) {
                  AchievementSubmission.field_u[13][6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 49);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,14,0");
                if (null != var2) {
                  AchievementSubmission.field_u[14][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 1);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,14,1");
                if (null != var2) {
                  AchievementSubmission.field_u[14][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 18);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,14,2");
                if (var2 != null) {
                  AchievementSubmission.field_u[14][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,14,3");
                if (var2 != null) {
                  AchievementSubmission.field_u[14][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,14,4");
                if (var2 != null) {
                  AchievementSubmission.field_u[14][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathstrings,14,5");
                if (null != var2) {
                  AchievementSubmission.field_u[14][5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathCauseCrushed");
                if (var2 != null) {
                  UnderlinedLinkRenderer.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathCauseDrowned");
                if (var2 != null) {
                  MatchingFieldValidator.field_k = FullscreenStatusDialog.decodeCp1252Bytes(var2, 15);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathCauseDrownedInOil");
                if (null != var2) {
                  ProgressDialog.field_bb = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathCauseEaten");
                if (var2 != null) {
                  FullscreenNoticeType.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathCauseExplosion");
                if (var2 != null) {
                  SavedDataWriteRequest.field_s = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathCauseLava");
                if (null != var2) {
                  SoftwareMesh.field_z = FullscreenStatusDialog.decodeCp1252Bytes(var2, 24);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathCausePoison");
                if (var2 != null) {
                  MineMenuPageSwitch.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, 34);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathCauseQuit");
                if (null != var2) {
                  IntrusiveDequeCursor.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathCauseSurvived");
                if (null != var2) {
                  DebouncedFieldValidator.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathCauseFrozen");
                if (var2 != null) {
                  MineRankDescriptions.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathCauseFrozenInBlock");
                if (null != var2) {
                  DisplayMode.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathCauseEatenByPinniped");
                if (null != var2) {
                  AppletStartupSupport.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathCauseFried");
                if (null != var2) {
                  PlaceBouldersEditorTool.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathCauseExplodedJetpack");
                if (null != var2) {
                  TextLineMetrics.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathEatenByWorm");
                if (var2 != null) {
                  HighscoreAndContactSupport.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, 113);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "deathCauseDefault");
                if (var2 != null) {
                  MinerMarket.field_z = FullscreenStatusDialog.decodeCp1252Bytes(var2, 51);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "achievementsSavedIfLogin");
                if (var2 != null) {
                  AccountConnectionResources.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "someMiner");
                if (var2 != null) {
                  DelimitedTextField.field_s = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "anon");
                if (var2 != null) {
                  MidiNoteMask.field_q = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "multi");
                if (var2 != null) {
                  SectorCacheStore.field_f = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "escaped");
                if (var2 != null) {
                  BoundedRandomAccessFile.field_g = FullscreenStatusDialog.decodeCp1252Bytes(var2, 95);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "finalScore");
                if (null != var2) {
                  MineMusicAndScoreState.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "danger");
                if (null != var2) {
                  MouseWheelInput.field_f = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "enterToContinue");
                if (var2 != null) {
                  ByteStorage.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, 76);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "enterToClose");
                if (var2 != null) {
                  CenterCameraOnMinerAction.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, 23);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "disapearIn");
                if (var2 != null) {
                  MineEquipmentState.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialGas,0,0");
                if (var2 != null) {
                  RasterTargetSnapshot.field_v[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialMonster,0,0");
                if (null != var2) {
                  AccountServiceResult.field_b[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialPinniped,1,0");
                if (null != var2) {
                  NetworkGameClient.field_n[1][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 39);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialBoulders,0,0");
                if (null != var2) {
                  TintedButtonRenderer.field_u[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialOre,0,0");
                if (var2 != null) {
                  WidgetTheme.field_c[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 29);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialOre,0,1");
                if (null != var2) {
                  WidgetTheme.field_c[0][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialOre,0,2");
                if (var2 != null) {
                  WidgetTheme.field_c[0][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialOre,0,3");
                if (var2 != null) {
                  WidgetTheme.field_c[0][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialOre,0,4");
                if (var2 != null) {
                  WidgetTheme.field_c[0][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 116);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialOre,0,5");
                if (var2 != null) {
                  WidgetTheme.field_c[0][5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 37);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialOre,0,6");
                if (null != var2) {
                  WidgetTheme.field_c[0][6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 73);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialCavein,0,0");
                if (null != var2) {
                  AccountTextInput.field_d[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialOreInBoulder,0,0");
                if (var2 != null) {
                  AsyncUrlDownload.field_i[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialLava,0,0");
                if (var2 != null) {
                  MembershipExpansionPanel.field_b[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialMoving,0,0");
                if (null != var2) {
                  ProgressRecordSubmission.field_t[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -4);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialMining,0,0");
                if (var2 != null) {
                  DequeWidgetContainer.field_D[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialOxygenMeter,0,0");
                if (var2 != null) {
                  TintedButtonRenderer.field_x[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialDynamite,0,0");
                if (null != var2) {
                  SoftwareMesh.field_R[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 33);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialDynamiteInWater,0,0");
                if (null != var2) {
                  AwtRasterBuffer.field_h[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialQuitWhileYoureAhead,0,0");
                if (null != var2) {
                  WhirlpoolHasher.field_g[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 67);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialQuitWhileYoureAhead,0,1");
                if (null != var2) {
                  WhirlpoolHasher.field_g[0][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -7);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialQuitWhileYoureAhead,0,2");
                if (var2 != null) {
                  WhirlpoolHasher.field_g[0][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 102);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialLootTheDead,0,0");
                if (var2 != null) {
                  AlphaWidgetContainer.field_M[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialSeimographSpike,0,0");
                if (var2 != null) {
                  LoginCredentialKind.field_g[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 48);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialInRubble,0,0");
                if (var2 != null) {
                  MineRankDescriptions.field_b[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 11);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialInRubble,0,1");
                if (null != var2) {
                  MineRankDescriptions.field_b[0][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 53);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialInRubble,0,2");
                if (var2 != null) {
                  MineRankDescriptions.field_b[0][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -8);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialPoisoned,0,0");
                if (null != var2) {
                  FrameTimer.field_a[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialInWater,0,0");
                if (var2 != null) {
                  AlternateEncodedNameLoginCredentials.field_n[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialOre4,0,0");
                if (var2 != null) {
                  DelimitedTextField.field_u[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialOre5,0,0");
                if (null != var2) {
                  SocketConnector.field_c[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialOre6,1,0");
                if (null != var2) {
                  SavedDataReadRequest.field_n[1][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 49);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialEyes,0,0");
                if (null != var2) {
                  MusicPatchNode.field_K[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 9);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialEyes,0,1");
                if (null != var2) {
                  MusicPatchNode.field_K[0][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 80);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialEyes,0,2");
                if (null != var2) {
                  MusicPatchNode.field_K[0][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -5);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialInterface,0,0");
                if (null != var2) {
                  ResizableModalDialog.field_Q[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 106);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialInterface,0,1");
                if (null != var2) {
                  ResizableModalDialog.field_Q[0][1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialInterface,0,2");
                if (var2 != null) {
                  ResizableModalDialog.field_Q[0][2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 40);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialInterface,0,3");
                if (null != var2) {
                  ResizableModalDialog.field_Q[0][3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialInterface,0,4");
                if (var2 != null) {
                  ResizableModalDialog.field_Q[0][4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialDoubleTapMining,0,0");
                if (null != var2) {
                  HighscoreAndContactSupport.field_c[0][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 120);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialFreezingWater,1,0");
                if (null != var2) {
                  DelayedGamePacket.field_t[1][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialSnowMelting,1,0");
                if (var2 != null) {
                  EncodedNameLoginCredentials.field_e[1][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialIceBomb,1,0");
                if (null != var2) {
                  SocketConnector.field_d[1][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialHardIce,1,0");
                if (var2 != null) {
                  ResizableModalDialog.field_Y[1][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialIceCrack,1,0");
                if (null != var2) {
                  AccountTextInput.field_g[1][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 11);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialFreezing,1,0");
                if (var2 != null) {
                  DebouncedFieldValidator.field_d[1][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 2);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialOil,1,0");
                if (null != var2) {
                  FillOilEditorTool.field_b[1][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 99);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialCoatedInOil,1,0");
                if (null != var2) {
                  PacketBuffer.field_s[1][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 27);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialSnow,1,0");
                if (var2 != null) {
                  PlaceDiamondOreEditorTool.field_b[1][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -3);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tutorialOilFire,1,0");
                if (null != var2) {
                  MineMenuBackdrop.field_b[1][0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "clickToContinue");
                if (null != var2) {
                  TextLineMetrics.field_g = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "getRich");
                if (null != var2) {
                  DiskCacheWorker.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "getFlag");
                if (var2 != null) {
                  ResizableModalDialog.field_V = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltipTorch");
                if (null != var2) {
                  TextHotspotBounds.field_t = FullscreenStatusDialog.decodeCp1252Bytes(var2, 89);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltipDynamite");
                if (var2 != null) {
                  DelimitedTextField.field_v = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltipCharge");
                if (var2 != null) {
                  MineMusicSelection.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, 24);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltipAqualung");
                if (null != var2) {
                  SavedDataWriteRequest.field_p = FullscreenStatusDialog.decodeCp1252Bytes(var2, 119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltipGasMask");
                if (null != var2) {
                  TextLineMetrics.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltipHardHat");
                if (var2 != null) {
                  AccountRequestState.field_i = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltipScanner");
                if (var2 != null) {
                  EmailLoginCredentials.field_h = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltipFist");
                if (null != var2) {
                  CsvAndClientPacketSupport.field_e = FullscreenStatusDialog.decodeCp1252Bytes(var2, 33);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltipGun");
                if (null != var2) {
                  LoginCredentials.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltipHooks");
                if (var2 != null) {
                  NameSuggestionsPanel.field_K = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltipShaft");
                if (null != var2) {
                  PlaceGoldOreEditorTool.field_g = FullscreenStatusDialog.decodeCp1252Bytes(var2, 123);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltipDrill");
                if (null != var2) {
                  MineMusicSelection.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, 45);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltipMap");
                if (var2 != null) {
                  PcmOutputWorker.field_e = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltip2X");
                if (null != var2) {
                  KeyboardInputHandler.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltip3X");
                if (var2 != null) {
                  MusicPatchPcmStream.field_z = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltipCollapse");
                if (var2 != null) {
                  AccountFormState.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltipClickTop");
                if (null != var2) {
                  WidgetStyleProperties.field_W = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltipExtAqualung");
                if (var2 != null) {
                  HighscoreSubmissionQueue.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltipGreaseProofSuit");
                if (var2 != null) {
                  MineHintHistory.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltipIceBomb");
                if (var2 != null) {
                  HighscoreSubmissionQueue.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltipWoolyJumper");
                if (null != var2) {
                  ArchiveIndex.field_e = FullscreenStatusDialog.decodeCp1252Bytes(var2, 18);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltipCrampons");
                if (null != var2) {
                  SecondaryNodeHashTable.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, 33);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "tooltipJetpack");
                if (var2 != null) {
                  CheckboxWidget.field_P = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "basicKit");
                if (null != var2) {
                  IntrusiveDeque.field_f = FullscreenStatusDialog.decodeCp1252Bytes(var2, 121);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "sellBasicKit");
                if (var2 != null) {
                  DropTargetWidgetContainer.field_L = FullscreenStatusDialog.decodeCp1252Bytes(var2, 68);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopTorch,0");
                if (var2 != null) {
                  FillOilEditorTool.field_h[0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 40);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopTorch,1");
                if (null != var2) {
                  FillOilEditorTool.field_h[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopDynamite,0");
                if (null != var2) {
                  ModalDialogHost.field_J[0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 68);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopDynamite,1");
                if (var2 != null) {
                  ModalDialogHost.field_J[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopAqualung,0");
                if (null != var2) {
                  ReflectionCheckRequest.field_x[0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopAqualung,1");
                if (var2 != null) {
                  ReflectionCheckRequest.field_x[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 16);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopGasMask");
                if (var2 != null) {
                  NetworkGameClient.field_v = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopHardHat");
                if (var2 != null) {
                  ClientSoundAndShortcutSupport.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopScanner,0");
                if (null != var2) {
                  LoadingProgressSupport.field_w[0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopScanner,1");
                if (var2 != null) {
                  LoadingProgressSupport.field_w[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 101);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopCharge");
                if (var2 != null) {
                  MineProgressSupport.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopFist");
                if (null != var2) {
                  MineEditorShortcut.field_p = FullscreenStatusDialog.decodeCp1252Bytes(var2, -6);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopGun");
                if (null != var2) {
                  GameCanvasState.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, 27);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopHooks");
                if (null != var2) {
                  LoginPanel.field_M = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopShaft");
                if (null != var2) {
                  ClearFluidEditorTool.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, 93);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopDrill");
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_u = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shop2X");
                if (var2 != null) {
                  IntrusiveDequeCursor.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shop3X");
                if (null != var2) {
                  CheckboxWidgetRenderer.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopMap,0");
                if (var2 != null) {
                  WidgetStyleProperties.field_kb[0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopMap,1");
                if (null != var2) {
                  WidgetStyleProperties.field_kb[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 86);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopGreaseProofSuit");
                if (var2 != null) {
                  DelayedGamePacket.field_p = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopWoolyJumper");
                if (var2 != null) {
                  MineStoryText.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, 23);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopCrampons");
                if (var2 != null) {
                  DisplayNameSelectionPanel.field_I = FullscreenStatusDialog.decodeCp1252Bytes(var2, -2);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopExtendedAqualung");
                if (null != var2) {
                  SpriteFrameLoader.field_e = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopJetpack");
                if (null != var2) {
                  DialogMessagePane.field_K = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopIceBomb");
                if (var2 != null) {
                  TextLayout.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopWelcome,0");
                if (var2 != null) {
                  MarkerSlider.field_R[0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "shopWelcome,1");
                if (var2 != null) {
                  MarkerSlider.field_R[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "cost");
                if (var2 != null) {
                  SavedDataReadRequest.field_r = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "gold");
                if (null != var2) {
                  MarkerSlider.field_M = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "pressSpace");
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_v = FullscreenStatusDialog.decodeCp1252Bytes(var2, 56);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "pleaselogin");
                if (null != var2) {
                  ClientConnectionSupport.field_e = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "times100");
                if (var2 != null) {
                  SectorCacheStore.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, 77);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "times250");
                if (null != var2) {
                  MusicPatchPcmStream.field_A = FullscreenStatusDialog.decodeCp1252Bytes(var2, 104);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "times500");
                if (var2 != null) {
                  MineAudioAndAssetSupport.field_h = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "times750");
                if (var2 != null) {
                  MarkerSliderRenderer.field_h = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "times1000");
                if (var2 != null) {
                  MenuSelectionInput.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "times2500");
                if (null != var2) {
                  CacheValueEntry.field_u = FullscreenStatusDialog.decodeCp1252Bytes(var2, 55);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "optionsPlayVolcano");
                if (null != var2) {
                  SoundCache.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, 124);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "optionsPlaySuperVolcano");
                if (null != var2) {
                  NamedSpriteLoader.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "optionsOptions");
                if (null != var2) {
                  SingleChildWidgetContainer.field_D = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "optionsMembersExpansion");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "highscoreVolcano");
                if (var2 != null) {
                  StartupMediaSupport.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, 33);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "highscoreSuperVolcano");
                if (var2 != null) {
                  PlaceRockEditorTool.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "stillLoadingVolcano");
            }
            void loadSuperVolcanoAndMiningControlLabels() throws java.lang.RuntimeException {
                if (var2 != null) {
                  GameCanvas.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, 11);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "stillLoadingSuperVolcano");
                if (var2 != null) {
                  ContentTransitionDialog.field_lb = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "membersExpanionTitle");
                if (null != var2) {
                  HighscoreRequest.field_o = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "keycode_mine_up_left");
                if (null != var2) {
                  HintAndKeyboardSupport.field_e = 255 & var2[0];
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "keycode_mine_up");
                if (null != var2) {
                  TextHotspotBounds.field_w = var2[0] & 255;
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "keycode_mine_up_right");
                if (null != var2) {
                  IndexedSpriteState.field_l = 255 & var2[0];
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "keycode_mine_left");
                if (null != var2) {
                  MineAudioAndAssetSupport.field_f = var2[0] & 255;
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "keycode_mine_right");
                if (null != var2) {
                  SpriteState.field_v = var2[0] & 255;
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "keycode_mine_down_left");
                if (var2 != null) {
                  PlaceEffluviumOreEditorTool.field_g = 255 & var2[0];
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "keycode_mine_down");
                if (var2 != null) {
                  SecondaryNodeDeque.field_c = var2[0] & 255;
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "keycode_mine_down_right");
                if (null != var2) {
                  WhirlpoolHasher.field_a = var2[0] & 255;
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "keycode_cheat_up");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_a = var2[0] & 255;
                }
                var2 = ByteArrayPoolSupport.readLocalizedGameTextResource(-1, "keycode_cheat_down");
                if (null != var2) {
                  ByteStorage.field_a = var2[0] & 255;
                }
                SessionTransitionSupport.field_d = null;
            }
            void run() {
                var3 = MinerDisturbance.field_ab;
                try {
                  loadCaptionsAchievementsInstructionsAndRankNames();
                  if (finished) return;
                  loadDeathMessagesTutorialAndVolcanoText();
                  if (finished) return;
                  loadSuperVolcanoAndMiningControlLabels();
                  if (finished) return;
                } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var2_ref = decompiledCaughtException;
                  stackIn_1680_0 = (RuntimeException) (var2_ref);
                  stackIn_1680_1 = new StringBuilder().append("lg.C(");
                  if (param0 == null) {
                    stackIn_1681_2 = "null";
                  } else {
                    stackIn_1681_2 = "{...}";
                  }
                  throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_1680_0), ((StringBuilder) (Object) stackIn_1680_1).append(stackIn_1681_2).append(',').append(param1).append(')').toString());
                }
                if (GameAppletShell.field_h) {
                  var3++;
                  MinerDisturbance.field_ab = var3;
                }
            }
        }
        GameTextLoader decompiledBody = new GameTextLoader(param0, param1);
        decompiledBody.run();
    }

    final static PalettedBitmapFont buildDecodedSpriteBitmapFont(byte[] param0, int param1) {
        PalettedBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        Object stackIn_5_0 = null;
        PalettedBitmapFont stackIn_7_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -6633) {
            field_b = (String) null;
          }
          if (param0 == null) {
            stackIn_5_0 = null;
            return (PalettedBitmapFont) (stackIn_5_0);
          }
          var2 = new PalettedBitmapFont(param0, QuickChatParameterType.field_d, EmailLoginCredentials.field_e, SpriteDecodeWidths.field_b, MusicPatchEnvelope.field_e, SavedDataReadRequest.field_p, ClientException.field_b);
          LoginCredentialKind.clearSpriteDecodeBuffers((byte) 70);
          stackIn_7_0 = var2;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_11_0 = var2_ref;
          stackIn_11_1 = new StringBuilder().append("lg.A(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_a = "Name is available";
        field_b = "Type your email address again to make sure it's correct";
    }
}
