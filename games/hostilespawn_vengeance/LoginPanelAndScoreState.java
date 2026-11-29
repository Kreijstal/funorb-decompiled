/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginPanelAndScoreState {
    static LoginPanel field_e;
    static String[] field_b;
    static long field_d;
    static int field_c;
    static IntrusiveDeque field_a;

    final static boolean hasActiveResultCountdown(byte param0) {
        RuntimeException var1 = null;
        boolean stackIn_10_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -72) {
            return true;
          }
          stackIn_10_0 = (!StandardContentDialog.isGuestSession(3)) && (ResizableModalDialog.field_S > 0);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1), "ib.D(" + param0 + ')');
        }
    }

    final static void submitMissionResult(int param0, int param1, int param2, int param3) {
        RuntimeException runtimeException = null;
        int var4_int = 0;
        int var5 = 0;
        int var6 = 0;
        int stackIn_14_0 = 0;
        int stackIn_18_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (EmailAvailabilityRequest.field_g) {
            AgeValidator.queueHighscoreLookupIfAbsent(false, param0);
            return;
          }
          if (param3 <= 92) {
            LoginPanelAndScoreState.clearLoginAndScoreStatics(-63);
          }
          if (StandardContentDialog.isGuestSession(3)) {
            return;
          }
          var4_int = 20 * (11 * param1 + param2) + IntrusiveDequeCursor.getPlayerRankIndex(-78);
          LogoMeshDecoder.field_a = var4_int;
          stackIn_14_0 = (param0 == 0) ? 3 : 1;
          var5 = stackIn_14_0;
          stackIn_18_0 = (param0 != 0) ? 65534 : 65532;
          var6 = stackIn_18_0;
          AudioPresetFader.field_h = HighscoreSubmissionAndContactSupport.queueAndSendScoreSubmission(new int[]{var4_int}, 3, var5, DelayedPacket.field_l, StartupResourceLoadTracker.field_d, false, var6, var4_int + LogoMeshMaterial.field_e, MidiPcmStream.field_r + TrackedSoundNode.field_k);
          AgeValidator.queueHighscoreLookupIfAbsent(false, param0);
          param1 = 0;
          LogoMeshMaterial.field_e = LogoMeshMaterial.field_e - (StartupResourceLoadTracker.field_d + MidiPcmStream.field_r);
          DelayedPacket.field_l = DelayedPacket.field_l + 1;
          MidiPcmStream.field_r = 0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "ib.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void loadGameInterfaceText(ResourceArchive param0, byte param1) {
        class GameTextLoader {
            RuntimeException stackIn_1324_0;
            StringBuilder stackIn_1324_1;
            String stackIn_1325_2;
            RuntimeException decompiledCaughtException;
            byte[] var2;
            RuntimeException var2_ref;
            int var3;
            ResourceArchive param0;
            byte param1;
            boolean finished;
            GameTextLoader(ResourceArchive initialParam0, byte initialParam1) {
                this.param0 = initialParam0;
                this.param1 = initialParam1;
                this.stackIn_1324_0 = null;
                this.stackIn_1324_1 = null;
                this.stackIn_1325_2 = null;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
            }
            void loadExpansionAchievementsAndItemNames() throws java.lang.RuntimeException {
                AccountValidationError.field_e = param0;
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("vengeance_expansion", (byte) -121);
                if (var2 != null) {
                  SpriteBase.field_g = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("vengeance_expansion_installed", (byte) -122);
                if (var2 != null) {
                  MissionBriefingScreen.field_j = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("vengeance_benefits,0", (byte) -121);
                if (var2 != null) {
                  MouseInput.field_i[0] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("vengeance_benefits,1", (byte) -124);
                if (var2 != null) {
                  MouseInput.field_i[1] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("vengeance_benefits,2", (byte) -127);
                if (var2 != null) {
                  MouseInput.field_i[2] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("level_set_kerrus", (byte) -123);
                if (null != var2) {
                  KerrusDebriefAndSceneryResources.field_b = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("level_set_vengeance", (byte) -122);
                if (null != var2) {
                  SubtilePosition.field_e = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("highscores_levelset,0", (byte) -126);
                if (null != var2) {
                  ActiveMissionAndAudioState.field_m[0] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("highscores_levelset,1", (byte) -128);
                if (null != var2) {
                  ActiveMissionAndAudioState.field_m[1] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("retry_mission", (byte) -125);
                if (var2 != null) {
                  CheckboxWidgetRenderer.field_c = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("health_percent", (byte) -121);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("expansion_installed", (byte) -125);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("menu_title__level_set", (byte) -128);
                if (var2 != null) {
                  AchievementNamesAndMissionText.field_e = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("menu_title_mission_select", (byte) -127);
                if (var2 != null) {
                  MissionSelectAndCp1252Support.field_f = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("menu_title_briefing", (byte) -127);
                if (var2 != null) {
                  FullscreenNoticeType.field_a = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("menu_title_console", (byte) -123);
                if (var2 != null) {
                  StartupCanvasAndEntityShadows.field_d = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("menu_title_level_complete", (byte) -125);
                if (null != var2) {
                  GamePacketOpcodeAndMissionText.field_d = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("menu_title_mission_failed", (byte) -124);
                if (var2 != null) {
                  ReflectionCheckPacketReader.field_e = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("menu_title_game_complete", (byte) -128);
                if (null != var2) {
                  MusicPatchPcmStream.field_p = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("hardmodeunlock", (byte) -127);
                if (null != var2) {
                  IntrusiveNode.field_a = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("selectfrombelow", (byte) -120);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("unreachedtext", (byte) -128);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("lockedtext", (byte) -127);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("completedstring", (byte) -119);
                if (null != var2) {
                  ArchiveRequest.field_r = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("parcolon", (byte) -120);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("timeoverhour", (byte) -124);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("timecolon", (byte) -124);
                if (null != var2) {
                  KerrusDebriefAndSceneryResources.field_e = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("levelspace", (byte) -127);
                if (null != var2) {
                  GzipDecompressor.field_d = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("misdat13", (byte) -123);
                if (null != var2) {
                  WeightedObjectCache.field_g = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("misdat12", (byte) -124);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_c = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("misdat11", (byte) -122);
                if (var2 != null) {
                  IntHashTable.field_c = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("misdat10", (byte) -126);
                if (var2 != null) {
                  AgeValidator.field_q = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("misdat9", (byte) -120);
                if (var2 != null) {
                  RadialSelectorWidget.field_O = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("misdat8", (byte) -119);
                if (null != var2) {
                  DropTargetWidgetContainer.field_E = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("misdat7", (byte) -122);
                if (null != var2) {
                  MissionMap.field_b = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("misdat6", (byte) -126);
                if (var2 != null) {
                  InteractiveWidget.field_B = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("misdat5", (byte) -124);
                if (var2 != null) {
                  KeyboardInput.field_k = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("misdat4", (byte) -119);
                if (var2 != null) {
                  DualLinkNodeHashTable.field_h = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("misdat3", (byte) -124);
                if (var2 != null) {
                  ViewportSizingState.field_a = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("misdat2", (byte) -121);
                if (null != var2) {
                  HighscorePlayerNameEntry.field_a = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("misdat1", (byte) -122);
                if (var2 != null) {
                  AccountTextAndPasswordRules.field_b = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("misdat0", (byte) -120);
                if (null != var2) {
                  PlanetsideMissionScript.field_j = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("scorenum", (byte) -120);
                if (var2 != null) {
                  QuickChatPhraseDefinition.field_s = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("levelscompleted", (byte) -127);
                if (var2 != null) {
                  GameCanvas.field_f = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("totalalienskilled", (byte) -120);
                if (var2 != null) {
                  InvalidFieldStatusAndEffectRendering.field_f = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("timeplayedcolon", (byte) -125);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("totalcompletedtimecolon", (byte) -125);
                if (null != var2) {
                  DirectByteStorage.field_m = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("partimecolon", (byte) -128);
                if (null != var2) {
                  StartupProgressAndStatusResources.field_d = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("leveltimecolon", (byte) -120);
                if (null != var2) {
                  KerrusDebriefAndSceneryResources.field_d = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("totaltimecolon", (byte) -123);
                if (var2 != null) {
                  HighscoreSubmissionAndContactSupport.field_j = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("newtag0", (byte) -125);
                if (var2 != null) {
                  DirectByteStorage.field_l = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("newtag1", (byte) -128);
                if (null != var2) {
                  PcmResampler.field_d = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("maxhealthinc", (byte) -127);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,0", (byte) -124);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[0] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,1", (byte) -119);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[1] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,2", (byte) -121);
                if (var2 != null) {
                  AchievementNamesAndMissionText.field_b[2] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,3", (byte) -121);
                if (var2 != null) {
                  AchievementNamesAndMissionText.field_b[3] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,4", (byte) -119);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[4] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,5", (byte) -122);
                if (var2 != null) {
                  AchievementNamesAndMissionText.field_b[5] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,6", (byte) -126);
                if (var2 != null) {
                  AchievementNamesAndMissionText.field_b[6] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,7", (byte) -123);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[7] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,8", (byte) -121);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[8] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,9", (byte) -122);
                if (param1 < 26) {
                  field_e = (LoginPanel) null;
                }
                if (var2 != null) {
                  AchievementNamesAndMissionText.field_b[9] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,10", (byte) -127);
                if (var2 != null) {
                  AchievementNamesAndMissionText.field_b[10] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,11", (byte) -121);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[11] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,12", (byte) -121);
                if (var2 != null) {
                  AchievementNamesAndMissionText.field_b[12] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,13", (byte) -128);
                if (var2 != null) {
                  AchievementNamesAndMissionText.field_b[13] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,14", (byte) -120);
                if (var2 != null) {
                  AchievementNamesAndMissionText.field_b[14] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,15", (byte) -123);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[15] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,16", (byte) -121);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[16] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,17", (byte) -119);
                if (var2 != null) {
                  AchievementNamesAndMissionText.field_b[17] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,18", (byte) -128);
                if (var2 != null) {
                  AchievementNamesAndMissionText.field_b[18] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,19", (byte) -119);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[19] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,20", (byte) -121);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[20] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,21", (byte) -121);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[21] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,22", (byte) -121);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[22] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,23", (byte) -119);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[23] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,24", (byte) -124);
                if (var2 != null) {
                  AchievementNamesAndMissionText.field_b[24] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,25", (byte) -128);
                if (var2 != null) {
                  AchievementNamesAndMissionText.field_b[25] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,26", (byte) -120);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[26] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,27", (byte) -128);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[27] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,28", (byte) -120);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[28] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,29", (byte) -122);
                if (var2 != null) {
                  AchievementNamesAndMissionText.field_b[29] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,30", (byte) -128);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[30] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,31", (byte) -125);
                if (var2 != null) {
                  AchievementNamesAndMissionText.field_b[31] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,32", (byte) -124);
                if (var2 != null) {
                  AchievementNamesAndMissionText.field_b[32] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,33", (byte) -126);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[33] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,34", (byte) -128);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[34] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,35", (byte) -128);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[35] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,36", (byte) -121);
                if (var2 != null) {
                  AchievementNamesAndMissionText.field_b[36] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,37", (byte) -121);
                if (var2 != null) {
                  AchievementNamesAndMissionText.field_b[37] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,38", (byte) -124);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[38] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,39", (byte) -127);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[39] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,40", (byte) -128);
                if (var2 != null) {
                  AchievementNamesAndMissionText.field_b[40] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_names,41", (byte) -120);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_b[41] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,0", (byte) -121);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[0] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,1", (byte) -128);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[1] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,2", (byte) -127);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[2] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,3", (byte) -126);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[3] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,4", (byte) -126);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[4] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,5", (byte) -121);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[5] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,6", (byte) -128);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[6] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,7", (byte) -121);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[7] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,8", (byte) -121);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[8] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,9", (byte) -123);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[9] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,10", (byte) -120);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[10] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,11", (byte) -120);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[11] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,12", (byte) -125);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[12] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,13", (byte) -122);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[13] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,14", (byte) -125);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[14] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,15", (byte) -120);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[15] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,16", (byte) -122);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[16] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,17", (byte) -122);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[17] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,18", (byte) -126);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[18] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,19", (byte) -124);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[19] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,20", (byte) -122);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[20] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,21", (byte) -123);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[21] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,22", (byte) -126);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[22] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,23", (byte) -121);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[23] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,24", (byte) -121);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[24] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,25", (byte) -125);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[25] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,26", (byte) -125);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[26] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,27", (byte) -121);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[27] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,28", (byte) -124);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[28] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,29", (byte) -120);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[29] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,30", (byte) -125);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[30] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,31", (byte) -121);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[31] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,32", (byte) -122);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[32] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,33", (byte) -126);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[33] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,34", (byte) -119);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[34] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,35", (byte) -128);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[35] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,36", (byte) -126);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[36] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,37", (byte) -123);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[37] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,38", (byte) -126);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[38] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,39", (byte) -128);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[39] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,40", (byte) -123);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[40] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("achievement_criteria,41", (byte) -128);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[41] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratings,0", (byte) -125);
                if (var2 != null) {
                  InvalidFieldStatusAndEffectRendering.field_c[0] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratings,1", (byte) -127);
                if (null != var2) {
                  InvalidFieldStatusAndEffectRendering.field_c[1] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratings,2", (byte) -120);
                if (var2 != null) {
                  InvalidFieldStatusAndEffectRendering.field_c[2] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratings,3", (byte) -123);
                if (var2 != null) {
                  InvalidFieldStatusAndEffectRendering.field_c[3] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratings,4", (byte) -119);
                if (var2 != null) {
                  InvalidFieldStatusAndEffectRendering.field_c[4] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratings,5", (byte) -120);
                if (var2 != null) {
                  InvalidFieldStatusAndEffectRendering.field_c[5] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratings,6", (byte) -123);
                if (var2 != null) {
                  InvalidFieldStatusAndEffectRendering.field_c[6] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratings,7", (byte) -128);
                if (var2 != null) {
                  InvalidFieldStatusAndEffectRendering.field_c[7] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratings,8", (byte) -127);
                if (null != var2) {
                  InvalidFieldStatusAndEffectRendering.field_c[8] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratings,9", (byte) -127);
                if (null != var2) {
                  InvalidFieldStatusAndEffectRendering.field_c[9] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratings,10", (byte) -123);
                if (null != var2) {
                  InvalidFieldStatusAndEffectRendering.field_c[10] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratings,11", (byte) -120);
                if (var2 != null) {
                  InvalidFieldStatusAndEffectRendering.field_c[11] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratings,12", (byte) -128);
                if (null != var2) {
                  InvalidFieldStatusAndEffectRendering.field_c[12] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratings,13", (byte) -125);
                if (null != var2) {
                  InvalidFieldStatusAndEffectRendering.field_c[13] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratings,14", (byte) -123);
                if (null != var2) {
                  InvalidFieldStatusAndEffectRendering.field_c[14] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratings,15", (byte) -121);
                if (var2 != null) {
                  InvalidFieldStatusAndEffectRendering.field_c[15] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratings,16", (byte) -128);
                if (null != var2) {
                  InvalidFieldStatusAndEffectRendering.field_c[16] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratings,17", (byte) -119);
                if (var2 != null) {
                  InvalidFieldStatusAndEffectRendering.field_c[17] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratings,18", (byte) -122);
                if (null != var2) {
                  InvalidFieldStatusAndEffectRendering.field_c[18] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratings,19", (byte) -128);
                if (var2 != null) {
                  InvalidFieldStatusAndEffectRendering.field_c[19] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratingsshort,0", (byte) -126);
                if (var2 != null) {
                  AchievementNotification.field_k[0] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratingsshort,1", (byte) -123);
                if (null != var2) {
                  AchievementNotification.field_k[1] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratingsshort,2", (byte) -125);
                if (null != var2) {
                  AchievementNotification.field_k[2] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratingsshort,3", (byte) -120);
                if (null != var2) {
                  AchievementNotification.field_k[3] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratingsshort,4", (byte) -126);
                if (var2 != null) {
                  AchievementNotification.field_k[4] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratingsshort,5", (byte) -126);
                if (null != var2) {
                  AchievementNotification.field_k[5] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratingsshort,6", (byte) -122);
                if (null != var2) {
                  AchievementNotification.field_k[6] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratingsshort,7", (byte) -128);
                if (null != var2) {
                  AchievementNotification.field_k[7] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratingsshort,8", (byte) -121);
                if (var2 != null) {
                  AchievementNotification.field_k[8] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratingsshort,9", (byte) -120);
                if (null != var2) {
                  AchievementNotification.field_k[9] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratingsshort,10", (byte) -119);
                if (var2 != null) {
                  AchievementNotification.field_k[10] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratingsshort,11", (byte) -125);
                if (var2 != null) {
                  AchievementNotification.field_k[11] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratingsshort,12", (byte) -124);
                if (var2 != null) {
                  AchievementNotification.field_k[12] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratingsshort,13", (byte) -125);
                if (null != var2) {
                  AchievementNotification.field_k[13] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratingsshort,14", (byte) -125);
                if (null != var2) {
                  AchievementNotification.field_k[14] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratingsshort,15", (byte) -128);
                if (var2 != null) {
                  AchievementNotification.field_k[15] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratingsshort,16", (byte) -126);
                if (var2 != null) {
                  AchievementNotification.field_k[16] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratingsshort,17", (byte) -128);
                if (var2 != null) {
                  AchievementNotification.field_k[17] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratingsshort,18", (byte) -127);
                if (var2 != null) {
                  AchievementNotification.field_k[18] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratingsshort,19", (byte) -128);
                if (null != var2) {
                  AchievementNotification.field_k[19] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("enterbriefing", (byte) -128);
                if (null != var2) {
                  LoginCredentialKind.field_e = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("contbriefing", (byte) -127);
                if (var2 != null) {
                  TickCounterAndSoundEffects.field_b = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("startmission", (byte) -127);
                if (var2 != null) {
                  ViewportSizingController.field_l = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("starthardmode", (byte) -128);
                if (null != var2) {
                  ByteStorage.field_e = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("switch_level_set", (byte) -127);
                if (var2 != null) {
                  MissionCheckpointState.field_k = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("healthtext", (byte) -120);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("pointcount", (byte) -126);
                if (var2 != null) {
                  ProxySocketFactory.field_i = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ESCformenu", (byte) -126);
                if (null != var2) {
                  SavedRasterState.field_k = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("etodrop", (byte) -119);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("qtodrop", (byte) -124);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("emptygun", (byte) -123);
                if (null != var2) {
                  MusicPatch.field_p = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("pistol_ammo_symbol", (byte) -121);
                if (var2 != null) {
                  RoutefindingAndMeshBuckets.field_b = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("tut6", (byte) -123);
                if (var2 != null) {
                  LabeledCheckboxRenderer.field_q = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("tut5", (byte) -120);
                if (null != var2) {
                  ValidationStatusIcon.field_G = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("tut4", (byte) -127);
                if (null != var2) {
                  AlphaWidgetContainer.field_E = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("tut3", (byte) -128);
                if (var2 != null) {
                  AccountHandshakeAndMissionMusic.field_d = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("tut2", (byte) -126);
                if (var2 != null) {
                  StartupProgressAndStatusResources.field_a = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("tut1", (byte) -119);
                if (null != var2) {
                  VolumeRampingMidiPcmStream.field_V = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("tut0", (byte) -120);
                if (null != var2) {
                  IntrusiveNode.field_b = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("weaponsbroke", (byte) -121);
                if (var2 != null) {
                  TextFieldValidator.field_m = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ammoname,0", (byte) -124);
                if (var2 != null) {
                  NanoFrameTimer.field_n[0] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ammoname,1", (byte) -120);
                if (null != var2) {
                  NanoFrameTimer.field_n[1] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ammoname,2", (byte) -119);
                if (null != var2) {
                  NanoFrameTimer.field_n[2] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ammoname,3", (byte) -123);
                if (null != var2) {
                  NanoFrameTimer.field_n[3] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("pistolname", (byte) -126);
                if (null != var2) {
                  IsaacGenerator.field_m = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("gunname,0", (byte) -127);
                if (null != var2) {
                  LabeledCheckboxRenderer.field_s[0] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("gunname,1", (byte) -123);
                if (var2 != null) {
                  LabeledCheckboxRenderer.field_s[1] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("gunname,2", (byte) -122);
                if (null != var2) {
                  LabeledCheckboxRenderer.field_s[2] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("gunname,3", (byte) -128);
                if (var2 != null) {
                  LabeledCheckboxRenderer.field_s[3] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("gunname,4", (byte) -126);
                if (null != var2) {
                  LabeledCheckboxRenderer.field_s[4] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("gunname,5", (byte) -123);
                if (var2 != null) {
                  LabeledCheckboxRenderer.field_s[5] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("gunname,6", (byte) -120);
                if (var2 != null) {
                  LabeledCheckboxRenderer.field_s[6] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("powerup_name,0", (byte) -126);
                if (null != var2) {
                  FieldValidationStatus.field_e[0] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("powerup_name,1", (byte) -125);
                if (null != var2) {
                  FieldValidationStatus.field_e[1] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("powerup_name,2", (byte) -120);
                if (var2 != null) {
                  FieldValidationStatus.field_e[2] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("powerup_name,3", (byte) -127);
                if (var2 != null) {
                  FieldValidationStatus.field_e[3] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("powerup_name,4", (byte) -123);
                if (var2 != null) {
                  FieldValidationStatus.field_e[4] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("powerup_name,5", (byte) -122);
                if (var2 != null) {
                  FieldValidationStatus.field_e[5] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("powerup_name,6", (byte) -128);
                if (null != var2) {
                  FieldValidationStatus.field_e[6] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("powerup_name,7", (byte) -127);
                if (var2 != null) {
                  FieldValidationStatus.field_e[7] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("powerup_name,8", (byte) -120);
                if (null != var2) {
                  FieldValidationStatus.field_e[8] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("powerup_name,9", (byte) -120);
            }
            void loadPowerupsSettingsAndMissionBriefings() throws java.lang.RuntimeException {
                if (var2 != null) {
                  FieldValidationStatus.field_e[9] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("powerup_name,10", (byte) -123);
                if (null != var2) {
                  FieldValidationStatus.field_e[10] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("powerup_name,11", (byte) -122);
                if (var2 != null) {
                  FieldValidationStatus.field_e[11] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("obscured_description", (byte) -127);
                if (var2 != null) {
                  SpriteGeometry.field_t = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("settings_option", (byte) -119);
                if (var2 != null) {
                  AccountSessionSnapshot.field_h = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("end_game", (byte) -120);
                if (null != var2) {
                  FullscreenStatusDialog.field_bb = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("score_headings,0", (byte) -122);
                if (null != var2) {
                  EmailAvailabilityRequest.field_f[0] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("score_headings,1", (byte) -119);
                if (null != var2) {
                  EmailAvailabilityRequest.field_f[1] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("score_headings,2", (byte) -127);
                if (null != var2) {
                  EmailAvailabilityRequest.field_f[2] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("score_headings,3", (byte) -121);
                if (null != var2) {
                  EmailAvailabilityRequest.field_f[3] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("LEVEL_NAMES,0,0", (byte) -123);
                if (null != var2) {
                  VolumeRampingMidiPcmStream.field_fb[0][0] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("LEVEL_NAMES,0,1", (byte) -120);
                if (null != var2) {
                  VolumeRampingMidiPcmStream.field_fb[0][1] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("LEVEL_NAMES,0,2", (byte) -123);
                if (var2 != null) {
                  VolumeRampingMidiPcmStream.field_fb[0][2] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("LEVEL_NAMES,0,3", (byte) -125);
                if (null != var2) {
                  VolumeRampingMidiPcmStream.field_fb[0][3] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("LEVEL_NAMES,0,4", (byte) -124);
                if (null != var2) {
                  VolumeRampingMidiPcmStream.field_fb[0][4] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("LEVEL_NAMES,0,5", (byte) -119);
                if (null != var2) {
                  VolumeRampingMidiPcmStream.field_fb[0][5] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("LEVEL_NAMES,0,6", (byte) -125);
                if (null != var2) {
                  VolumeRampingMidiPcmStream.field_fb[0][6] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("LEVEL_NAMES,0,7", (byte) -119);
                if (null != var2) {
                  VolumeRampingMidiPcmStream.field_fb[0][7] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("LEVEL_NAMES,0,8", (byte) -119);
                if (null != var2) {
                  VolumeRampingMidiPcmStream.field_fb[0][8] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("LEVEL_NAMES,0,9", (byte) -126);
                if (null != var2) {
                  VolumeRampingMidiPcmStream.field_fb[0][9] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("LEVEL_NAMES,0,10", (byte) -120);
                if (null != var2) {
                  VolumeRampingMidiPcmStream.field_fb[0][10] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("LEVEL_NAMES,1,0", (byte) -126);
                if (null != var2) {
                  VolumeRampingMidiPcmStream.field_fb[1][0] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("LEVEL_NAMES,1,1", (byte) -128);
                if (null != var2) {
                  VolumeRampingMidiPcmStream.field_fb[1][1] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("LEVEL_NAMES,1,2", (byte) -123);
                if (var2 != null) {
                  VolumeRampingMidiPcmStream.field_fb[1][2] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("LEVEL_NAMES,1,3", (byte) -120);
                if (var2 != null) {
                  VolumeRampingMidiPcmStream.field_fb[1][3] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("LEVEL_NAMES,1,4", (byte) -125);
                if (var2 != null) {
                  VolumeRampingMidiPcmStream.field_fb[1][4] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("LEVEL_NAMES,1,5", (byte) -124);
                if (var2 != null) {
                  VolumeRampingMidiPcmStream.field_fb[1][5] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("LEVEL_NAMES,1,6", (byte) -122);
                if (var2 != null) {
                  VolumeRampingMidiPcmStream.field_fb[1][6] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("LEVEL_NAMES,1,7", (byte) -128);
                if (var2 != null) {
                  VolumeRampingMidiPcmStream.field_fb[1][7] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("LEVEL_NAMES,1,8", (byte) -121);
                if (null != var2) {
                  VolumeRampingMidiPcmStream.field_fb[1][8] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("LEVEL_NAMES,1,9", (byte) -123);
                if (null != var2) {
                  VolumeRampingMidiPcmStream.field_fb[1][9] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("kerrus_intro", (byte) -127);
                if (null != var2) {
                  AchievementNamesAndMissionText.field_a = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("vengeance_intro", (byte) -125);
                if (var2 != null) {
                  LogoMeshDecoder.field_e = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("intro_clicktostart", (byte) -120);
                if (var2 != null) {
                  AccountServicePacketHandlers.field_c = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("intro_clicktoskip", (byte) -120);
                if (null != var2) {
                  PendingScoreSubmission.field_x = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V1_wake_up", (byte) -128);
                if (null != var2) {
                  MusicPatchNode.field_s = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V1_lift_bust", (byte) -127);
                if (null != var2) {
                  ProxySocketFactory.field_g = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V1_door_locked", (byte) -122);
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_z = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V1_lift_fixed", (byte) -119);
                if (var2 != null) {
                  ModalDialogUiState.field_d = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("oV1_findlift", (byte) -120);
                if (var2 != null) {
                  ContactListEntry.field_Fb = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("oV1_reachconsole", (byte) -121);
                if (null != var2) {
                  AwtRasterBuffer.field_a = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("oV1_reachlift", (byte) -125);
                if (var2 != null) {
                  BinarySubmissionAndPickupResources.field_f = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V2_found_grenade_launcher", (byte) -120);
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_d = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V2_lift_bust", (byte) -119);
                if (var2 != null) {
                  StandardContentDialog.field_lb = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V2_door_locked", (byte) -119);
                if (null != var2) {
                  AudioPresetFader.field_b = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V2_found_key", (byte) -122);
                if (var2 != null) {
                  GameMenuController.field_B = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V2_lift_fixed", (byte) -123);
                if (null != var2) {
                  AccountServiceResult.field_h = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("oV2_reachconsoles", (byte) -121);
                if (var2 != null) {
                  QuickChatPhraseArchive.field_f = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("oV2_reachlift", (byte) -127);
                if (null != var2) {
                  BitWidthAndAppletSessionSupport.field_c = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V3_after_earthquake", (byte) -128);
                if (null != var2) {
                  RadialSelectorRenderer.field_f = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V3_notice_vent", (byte) -126);
                if (null != var2) {
                  MissionBriefingScreen.field_l = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("oV3_reachconsole", (byte) -127);
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_u = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("oV3_reachlift", (byte) -128);
                if (var2 != null) {
                  ActiveMissionAndAudioState.field_a = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V4_lift_needs_power", (byte) -127);
                if (null != var2) {
                  CheckboxWidget.field_I = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V4_notice_turrets", (byte) -120);
                if (null != var2) {
                  MidiNoteMask.field_k = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V4_notice_guard", (byte) -123);
                if (null != var2) {
                  AccountServiceResult.field_f = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V4_notice_launcher", (byte) -120);
                if (null != var2) {
                  BufferedRandomAccessFile.field_n = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V4_notice_railgun", (byte) -127);
                if (var2 != null) {
                  PendingBinarySubmission.field_k = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("oV4_reachlift", (byte) -128);
                if (var2 != null) {
                  GamePacketOpcodeAndMissionText.field_c = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("oV4_activatereactor", (byte) -125);
                if (null != var2) {
                  ActiveMissionAndAudioState.field_l = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V5_notice_fence", (byte) -125);
                if (var2 != null) {
                  PacketBuffer.field_o = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V5_notice_turrets", (byte) -124);
                if (null != var2) {
                  StandardContentDialog.field_kb = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("oV5_reachconsole", (byte) -120);
                if (var2 != null) {
                  AccountNameAndMenuSupport.field_a = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("oV5_reachlift", (byte) -125);
                if (var2 != null) {
                  MusicPatchPcmStream.field_m = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V6_blastdoor", (byte) -123);
                if (var2 != null) {
                  BufferedSocket.field_p = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V6_launcher", (byte) -121);
                if (null != var2) {
                  TileLightingAndMenuResources.field_e = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V6_eggs", (byte) -123);
                if (var2 != null) {
                  TileLightingAndMenuResources.field_b = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V6_progress", (byte) -121);
                if (null != var2) {
                  DebouncedFieldValidator.field_h = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V6_moreeggs", (byte) -120);
                if (var2 != null) {
                  LogoMeshMaterial.field_b = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V6_quiet", (byte) -120);
                if (var2 != null) {
                  PendingBinarySubmission.field_j = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V6_crates", (byte) -122);
                if (var2 != null) {
                  MissionBriefingScreen.field_p = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V6_morecrates", (byte) -124);
                if (null != var2) {
                  TileLightingAndSpriteDecoding.field_a = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V6_rockets_good", (byte) -128);
                if (null != var2) {
                  DualLinkDeque.field_f = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V6_rockets_bad", (byte) -119);
                if (var2 != null) {
                  PendingBinarySubmission.field_p = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V6_w00t", (byte) -123);
                if (var2 != null) {
                  InvalidFieldStatusAndEffectRendering.field_e = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V6_carefulreactors", (byte) -119);
                if (null != var2) {
                  MembershipExpansionPanel.field_k = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("oV6_reachlift", (byte) -125);
                if (var2 != null) {
                  DebouncedFieldValidator.field_i = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V7_nowplantcharges", (byte) -123);
                if (null != var2) {
                  CrossfadingMidiPcmStream.field_E = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V7_nowleave", (byte) -120);
                if (null != var2) {
                  CanvasInputAndScoreSubmissionSupport.field_b = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("oV7_findcharges", (byte) -119);
                if (var2 != null) {
                  PlanetsideMissionScript.field_n = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("oV7_plantcharges", (byte) -120);
                if (null != var2) {
                  GameMenuInputDispatcher.field_c = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("oV7_reachlift", (byte) -123);
                if (var2 != null) {
                  NameSuggestionsPanel.field_L = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V8_wayblocked", (byte) -120);
                if (null != var2) {
                  ObjectiveWaypointIndicator.field_h = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V8_shiptrapped", (byte) -119);
                if (var2 != null) {
                  AudioPresetFader.field_f = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("oV8_reachshuttle", (byte) -128);
                if (var2 != null) {
                  MembershipExpansionPanel.field_m = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V9_dark", (byte) -121);
                if (var2 != null) {
                  ThemedButtonRenderer.field_w = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("oV9_reachlift", (byte) -127);
                if (null != var2) {
                  GamePacketOpcodeAndMissionText.field_e = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V10_escape", (byte) -121);
                if (var2 != null) {
                  DisplayModeEnumerator.field_b = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("V10_stellar", (byte) -122);
                if (var2 != null) {
                  MissionMapEditor.field_c = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("oV10_findqueen", (byte) -128);
                if (var2 != null) {
                  TormentMissionScript.field_l = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("oV10_killqueen", (byte) -123);
                if (null != var2) {
                  CipherPacketBuffer.field_v = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("oV10_escape", (byte) -123);
                if (null != var2) {
                  RichTextWidget.field_K = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("chargescolon", (byte) -125);
                if (null != var2) {
                  InteractiveWidget.field_z = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("chargesplantedcolon", (byte) -124);
                if (null != var2) {
                  KeyboardInput.field_a = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("findthe_txt", (byte) -122);
                if (null != var2) {
                  TextInputField.field_Y = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("wonderwhatthisisfor", (byte) -125);
                if (null != var2) {
                  AudioPresetFader.field_k = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ratingdashfaff", (byte) -125);
                if (var2 != null) {
                  UiWidget.field_j = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("desc_plasma_cannon", (byte) -125);
                if (null != var2) {
                  PendingBinarySubmission.field_r = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("desc_railgun", (byte) -122);
                if (var2 != null) {
                  ContactListEntry.field_Hb = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("desc_rocket_launcher", (byte) -123);
                if (var2 != null) {
                  ShadedMeshRenderer.field_c = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("desc_flamethrower", (byte) -124);
                if (null != var2) {
                  StartupAudioAndSamplePlayback.field_b = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("desc_cragcannon", (byte) -127);
                if (null != var2) {
                  TickedSliderRenderer.field_f = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("desc_autogun", (byte) -127);
                if (null != var2) {
                  PendingByteArrayRead.field_q = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("desc_pistol", (byte) -125);
                if (var2 != null) {
                  MidiPcmStream.field_A = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("desc_grenade_launcher", (byte) -126);
                if (null != var2) {
                  DropTargetWidgetContainer.field_C = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("weapontitle", (byte) -125);
                if (var2 != null) {
                  RichTextLayout.field_k = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("desc_powerup_health", (byte) -123);
                if (null != var2) {
                  DropTargetWidgetContainer.field_B = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("desc_explosive_charge", (byte) -123);
                if (var2 != null) {
                  AccountNameAndAchievementSupport.field_a = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("desc_powerup_security_pass", (byte) -119);
                if (null != var2) {
                  StatefulWidgetRenderer.field_x = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("poweruptitle", (byte) -119);
                if (var2 != null) {
                  ValidationStatusWidget.field_O = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("beatingheart", (byte) -127);
                if (var2 != null) {
                  PackedByteArrayReader.field_c = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("armourequalsawesome", (byte) -124);
                if (null != var2) {
                  RasterAndMixerState.field_h = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("bigdoorisbad", (byte) -123);
                if (var2 != null) {
                  MouseWheelInput.field_a = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("barrelgoboom", (byte) -128);
                if (null != var2) {
                  AccountSessionSnapshot.field_p = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("doorsopen", (byte) -121);
                if (var2 != null) {
                  RadialSelectorWidget.field_K = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("ammoisgoodforyou", (byte) -122);
                if (null != var2) {
                  ValidationStatusWidget.field_S = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("gameplaytitle", (byte) -121);
                if (null != var2) {
                  FullscreenNoticeType.field_f = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("dothingstowin", (byte) -123);
                if (null != var2) {
                  ClientLookupTables.field_b = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("leftandrightshoot", (byte) -125);
                if (var2 != null) {
                  StartupAudioAndSamplePlayback.field_f = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("usethemouseudunce", (byte) -119);
                if (var2 != null) {
                  GameMenuController.field_I = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("openpause", (byte) -124);
                if (null != var2) {
                  LogoMeshMaterial.field_c = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("selectprimary", (byte) -128);
                if (null != var2) {
                  MissionStatisticsAndMenuDefaults.field_a = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("selectsecondary", (byte) -119);
                if (null != var2) {
                  MissionSelectionAndResourceAccess.field_a = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("moverelationtomouse", (byte) -120);
                if (null != var2) {
                  GrowableIntArray.field_e = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("movesinrelationtomap", (byte) -124);
                if (var2 != null) {
                  GrowableIntArray.field_b = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("controltitle", (byte) -126);
                if (null != var2) {
                  DebouncedFieldValidator.field_g = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("weaponstor", (byte) -128);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("crashsit", (byte) -121);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("react", (byte) -126);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("actconso", (byte) -128);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("missionspace", (byte) -119);
                if (var2 != null) {
                  NameSuggestionsPanel.field_J = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("findwayback", (byte) -120);
                if (null != var2) {
                  ClientContextException.field_b = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("gobacktolift", (byte) -128);
                if (var2 != null) {
                  PendingServerRequest.field_k = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("tutorialfirst", (byte) -125);
                if (var2 != null) {
                  AsyncUrlDownload.field_h = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("gamename", (byte) -126);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("keycode_w", (byte) -119);
                if (var2 != null) {
                  MissionScript.field_c = 255 & var2[0];
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("keycode_a", (byte) -119);
                if (var2 != null) {
                  MenuSelectionInput.field_i = 255 & var2[0];
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("keycode_s", (byte) -121);
                if (null != var2) {
                  ResourceArchive.field_b = var2[0] & 255;
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("keycode_d", (byte) -120);
                if (var2 != null) {
                  PendingBinarySubmission.field_h = 255 & var2[0];
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,0,0", (byte) -128);
                if (null != var2) {
                  CheckboxWidgetRenderer.field_a[0][0] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,0,1", (byte) -122);
                if (var2 != null) {
                  CheckboxWidgetRenderer.field_a[0][1] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,0,2", (byte) -126);
                if (var2 != null) {
                  CheckboxWidgetRenderer.field_a[0][2] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,0,3", (byte) -123);
                if (var2 != null) {
                  CheckboxWidgetRenderer.field_a[0][3] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,0,4", (byte) -121);
                if (null != var2) {
                  CheckboxWidgetRenderer.field_a[0][4] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,0,5", (byte) -119);
                if (null != var2) {
                  CheckboxWidgetRenderer.field_a[0][5] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,0,6", (byte) -124);
                if (var2 != null) {
                  CheckboxWidgetRenderer.field_a[0][6] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,0,7", (byte) -126);
                if (null != var2) {
                  CheckboxWidgetRenderer.field_a[0][7] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,0,8", (byte) -127);
                if (null != var2) {
                  CheckboxWidgetRenderer.field_a[0][8] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,0,9", (byte) -123);
                if (var2 != null) {
                  CheckboxWidgetRenderer.field_a[0][9] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,0,10", (byte) -125);
                if (null != var2) {
                  CheckboxWidgetRenderer.field_a[0][10] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,1,0", (byte) -119);
                if (null != var2) {
                  CheckboxWidgetRenderer.field_a[1][0] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,1,1", (byte) -119);
                if (var2 != null) {
                  CheckboxWidgetRenderer.field_a[1][1] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,1,2", (byte) -119);
                if (null != var2) {
                  CheckboxWidgetRenderer.field_a[1][2] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,1,3", (byte) -121);
                if (var2 != null) {
                  CheckboxWidgetRenderer.field_a[1][3] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,1,4", (byte) -124);
                if (var2 != null) {
                  CheckboxWidgetRenderer.field_a[1][4] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,1,5", (byte) -122);
                if (null != var2) {
                  CheckboxWidgetRenderer.field_a[1][5] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,1,6", (byte) -125);
                if (null != var2) {
                  CheckboxWidgetRenderer.field_a[1][6] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,1,7", (byte) -125);
                if (var2 != null) {
                  CheckboxWidgetRenderer.field_a[1][7] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,1,8", (byte) -123);
                if (null != var2) {
                  CheckboxWidgetRenderer.field_a[1][8] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,1,9", (byte) -124);
                if (null != var2) {
                  CheckboxWidgetRenderer.field_a[1][9] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = AccountRegistrationPanel.getRootArchiveFileByName("mission_briefing,1,10", (byte) -120);
                if (null != var2) {
                  CheckboxWidgetRenderer.field_a[1][10] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                AccountValidationError.field_e = null;
            }
            void run() {
                var3 = HostileSpawn.field_I ? 1 : 0;
                try {
                  loadExpansionAchievementsAndItemNames();
                  if (finished) return;
                  loadPowerupsSettingsAndMissionBriefings();
                  if (finished) return;
                } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var2_ref = decompiledCaughtException;
                  stackIn_1324_0 = (RuntimeException) (var2_ref);
                  stackIn_1324_1 = new StringBuilder().append("ib.B(");
                  if (param0 == null) {
                    stackIn_1325_2 = "null";
                  } else {
                    stackIn_1325_2 = "{...}";
                  }
                  throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_1324_0), ((StringBuilder) (Object) stackIn_1324_1).append(stackIn_1325_2).append(',').append(param1).append(')').toString());
                }
                if (GameAppletShell.field_f) {
                  HostileSpawn.field_I = (var3 == 0);
                }
            }
        }
        GameTextLoader decompiledBody = new GameTextLoader(param0, param1);
        decompiledBody.run();
    }

    public static void clearLoginAndScoreStatics(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          if (param0 <= 50) {
            field_d = 83L;
          }
          field_e = null;
          field_a = null;
          field_b = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1), "ib.C(" + param0 + ')');
        }
    }

    static {
        field_b = new String[]{"By rating", "By win percentage"};
        field_c = 0;
        field_a = new IntrusiveDeque();
    }
}
