/*
 * Decompiled by CFR-JS 0.4.0.
 */
class LocalizedGameText extends LobbyAndChatMessages {
    static String field_j;
    static int field_l;
    static String field_k;

    final static void sendRatedGameSearchRequest(byte param0, int param1) {
        BitPacketBuffer var2 = LobbyRoom.field_Wb;
        var2.writeCipheredByte(param1, 124);
        if (param0 != -50) {
          return;
        }
        try {
          var2.writeByte(1, param0 - 46);
          var2.writeByte(0, -100);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "ah.D(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearSharedClientText(byte param0) {
        try {
          field_j = null;
          field_k = null;
          if (param0 >= -124) {
            LocalizedGameText.clearSharedClientText((byte) 82);
          }
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "ah.F(" + param0 + ')');
        }
    }

    final static void loadGameInterfaceText(int param0, Archive param1) {
        class GameTextLoader {
            RuntimeException stackIn_1292_0;
            StringBuilder stackIn_1292_1;
            String stackIn_1293_2;
            RuntimeException decompiledCaughtException;
            byte[] var2;
            RuntimeException var2_ref;
            int var3;
            int var4;
            int param0;
            Archive param1;
            boolean finished;
            GameTextLoader(int initialParam0, Archive initialParam1) {
                this.param0 = initialParam0;
                this.param1 = initialParam1;
                this.stackIn_1292_0 = null;
                this.stackIn_1292_1 = null;
                this.stackIn_1293_2 = null;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
                this.var4 = 0;
            }
            void loadAchievementsGameOptionsAndTutorialTips() throws java.lang.RuntimeException {
                PauseMenuResources.field_e = param1;
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -21, "text_game_name");
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -54, "achievement_names,0");
                if (var2 != null) {
                  BlastDebrisModel.field_i[0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -52, "achievement_names,1");
                if (null != var2) {
                  BlastDebrisModel.field_i[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -73, "achievement_names,2");
                if (var2 != null) {
                  BlastDebrisModel.field_i[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -10, "achievement_names,3");
                if (var2 != null) {
                  BlastDebrisModel.field_i[3] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -36, "achievement_names,4");
                if (var2 != null) {
                  BlastDebrisModel.field_i[4] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -80, "achievement_names,5");
                if (var2 != null) {
                  BlastDebrisModel.field_i[5] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -59, "achievement_names,6");
                if (null != var2) {
                  BlastDebrisModel.field_i[6] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -38, "achievement_names,7");
                if (var2 != null) {
                  BlastDebrisModel.field_i[7] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -77, "achievement_names,8");
                if (null != var2) {
                  BlastDebrisModel.field_i[8] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -96, "achievement_names,9");
                if (var2 != null) {
                  BlastDebrisModel.field_i[9] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -84, "achievement_names,10");
                if (var2 != null) {
                  BlastDebrisModel.field_i[10] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -55, "achievement_names,11");
                if (null != var2) {
                  BlastDebrisModel.field_i[11] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -63, "achievement_names,12");
                if (var2 != null) {
                  BlastDebrisModel.field_i[12] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -123, "achievement_criteria,0");
                if (var2 != null) {
                  IntrusiveDeque.field_i[0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -50, "achievement_criteria,1");
                if (var2 != null) {
                  IntrusiveDeque.field_i[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -30, "achievement_criteria,2");
                if (null != var2) {
                  IntrusiveDeque.field_i[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -40, "achievement_criteria,3");
                if (null != var2) {
                  IntrusiveDeque.field_i[3] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -12, "achievement_criteria,4");
                if (var2 != null) {
                  IntrusiveDeque.field_i[4] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -107, "achievement_criteria,5");
                if (null != var2) {
                  IntrusiveDeque.field_i[5] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -25, "achievement_criteria,6");
                if (var2 != null) {
                  IntrusiveDeque.field_i[6] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -23, "achievement_criteria,7");
                if (var2 != null) {
                  IntrusiveDeque.field_i[7] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -45, "achievement_criteria,8");
                if (null != var2) {
                  IntrusiveDeque.field_i[8] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -34, "achievement_criteria,9");
                if (null != var2) {
                  IntrusiveDeque.field_i[9] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -16, "achievement_criteria,10");
                if (var2 != null) {
                  IntrusiveDeque.field_i[10] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -80, "achievement_criteria,11");
                if (var2 != null) {
                  IntrusiveDeque.field_i[11] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -114, "achievement_criteria,12");
                if (var2 != null) {
                  IntrusiveDeque.field_i[12] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -30, "TIMES");
                if (null != var2) {
                  MenuSelectionCursor.field_k = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -59, "ANY_KEY_TO_CLOSE");
                if (var2 != null) {
                  LevelRenderable.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -95, "ANY_KEY_TO_CONTINUE");
                if (null != var2) {
                  RandomLineTextureFilter.field_y = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -106, "INS_CONT_ARROW_KEYS");
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -51, "INS_CONT_BASE");
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -110, "INS_CONT_BASE_2P");
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -50, "INSTRUCTIONS_P1");
                if (var2 != null) {
                  ModalDialogHost.field_K = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -121, "INSTRUCTIONS_CONTROLS");
                if (null != var2) {
                  IncomingPlayerInputBatch.field_w = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -37, "INSTRUCTIONS_INGAMECONTROLS");
                if (null != var2) {
                  LoginMethodPreference.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -110, "INSTRUCTIONS_CONTROLS_KEYS");
                if (null != var2) {
                  ControlGuideIconResources.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -63, "INSTRUCTIONS_INGAMECONTROLS_KEYS");
                if (var2 != null) {
                  HighscoreSummaryRow.field_g = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -71, "instructions_block_names,0");
                if (null != var2) {
                  QuickChatMenu.field_Sb[0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -16, "instructions_block_names,1");
                if (null != var2) {
                  QuickChatMenu.field_Sb[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -75, "instructions_block_names,2");
                if (null != var2) {
                  QuickChatMenu.field_Sb[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -40, "instructions_block_names,3");
                if (null != var2) {
                  QuickChatMenu.field_Sb[3] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -9, "instructions_block_names,4");
                if (null != var2) {
                  QuickChatMenu.field_Sb[4] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -68, "instructions_block_names,5");
                if (var2 != null) {
                  QuickChatMenu.field_Sb[5] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -13, "instructions_block_names,6");
                if (null != var2) {
                  QuickChatMenu.field_Sb[6] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -79, "instructions_block_names,7");
                if (var2 != null) {
                  QuickChatMenu.field_Sb[7] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -66, "instructions_block_names,8");
                if (var2 != null) {
                  QuickChatMenu.field_Sb[8] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -37, "instructions_block_names,9");
                if (null != var2) {
                  QuickChatMenu.field_Sb[9] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -113, "instructions_block_names,10");
                if (var2 != null) {
                  QuickChatMenu.field_Sb[10] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -115, "instructions_block_names,11");
                if (var2 != null) {
                  QuickChatMenu.field_Sb[11] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -126, "instructions_block_descriptions,0");
                if (var2 != null) {
                  MenuSelectionCursor.field_j[0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -22, "instructions_block_descriptions,1");
                if (var2 != null) {
                  MenuSelectionCursor.field_j[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -63, "instructions_block_descriptions,2");
                if (null != var2) {
                  MenuSelectionCursor.field_j[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -100, "instructions_block_descriptions,3");
                if (null != var2) {
                  MenuSelectionCursor.field_j[3] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -20, "instructions_block_descriptions,4");
                if (var2 != null) {
                  MenuSelectionCursor.field_j[4] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -70, "instructions_block_descriptions,5");
                if (null != var2) {
                  MenuSelectionCursor.field_j[5] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -81, "instructions_block_descriptions,6");
                if (null != var2) {
                  MenuSelectionCursor.field_j[6] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -27, "instructions_block_descriptions,7");
                if (var2 != null) {
                  MenuSelectionCursor.field_j[7] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -36, "instructions_block_descriptions,8");
                if (var2 != null) {
                  MenuSelectionCursor.field_j[8] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -82, "instructions_block_descriptions,9");
                if (var2 != null) {
                  MenuSelectionCursor.field_j[9] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -63, "instructions_block_descriptions,10");
                if (null != var2) {
                  MenuSelectionCursor.field_j[10] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -63, "instructions_block_descriptions,11");
                if (var2 != null) {
                  MenuSelectionCursor.field_j[11] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -82, "instructions_item_names,0");
                if (null != var2) {
                  LevelRenderable.field_e[0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -104, "instructions_item_names,1");
                if (var2 != null) {
                  LevelRenderable.field_e[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -41, "instructions_item_names,2");
                if (null != var2) {
                  LevelRenderable.field_e[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -109, "instructions_item_names,3");
                if (var2 != null) {
                  LevelRenderable.field_e[3] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -115, "instructions_item_names,4");
                if (var2 != null) {
                  LevelRenderable.field_e[4] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -63, "instructions_item_names,5");
                if (var2 != null) {
                  LevelRenderable.field_e[5] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -77, "instructions_item_names,6");
                if (null != var2) {
                  LevelRenderable.field_e[6] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -19, "instructions_item_descriptions,0");
                if (var2 != null) {
                  QuickChatMenuBuilder.field_a[0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -40, "instructions_item_descriptions,1");
                if (null != var2) {
                  QuickChatMenuBuilder.field_a[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -13, "instructions_item_descriptions,2");
                if (var2 != null) {
                  QuickChatMenuBuilder.field_a[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -39, "instructions_item_descriptions,3");
                if (var2 != null) {
                  QuickChatMenuBuilder.field_a[3] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -85, "instructions_item_descriptions,4");
                if (var2 != null) {
                  QuickChatMenuBuilder.field_a[4] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -17, "instructions_item_descriptions,5");
                if (null != var2) {
                  QuickChatMenuBuilder.field_a[5] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -119, "instructions_item_descriptions,6");
                if (var2 != null) {
                  QuickChatMenuBuilder.field_a[6] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -64, "INSTRUCTIONS_MULTIPLAYER_1");
                if (null != var2) {
                  RegistrationAgreementPane.field_K = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -71, "INSTRUCTIONS_MULTIPLAYER_2");
                if (null != var2) {
                  StartupProgressTracker.field_k = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -7, "INSTRUCTIONS_MULTIPLAYER_3");
                if (var2 != null) {
                  LineTexturePrimitive.field_i = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -109, "TEXT_DETAIL");
                if (null != var2) {
                  CampaignScoreSubmission.field_B = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -35, "DETAIL_NAMES,0");
                if (var2 != null) {
                  ConstantColorTextureFilter.field_H[0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -115, "DETAIL_NAMES,1");
                if (var2 != null) {
                  ConstantColorTextureFilter.field_H[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -103, "DETAIL_NAMES,2");
                if (null != var2) {
                  ConstantColorTextureFilter.field_H[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -117, "X_OF_Y");
                if (null != var2) {
                  ConstantMonochromeTextureFilter.field_z = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -73, "GAMEOPTLABELS,0");
                if (null != var2) {
                  PlayerState.field_V[0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -21, "GAMEOPTLABELS,1");
                if (null != var2) {
                  PlayerState.field_V[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -119, "GAMEOPTLABELS,2");
                if (var2 != null) {
                  PlayerState.field_V[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -42, "GAMEOPTNAMES,0,0");
                if (null != var2) {
                  IsaacCipher.field_e[0][0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -55, "GAMEOPTNAMES,0,1");
                if (null != var2) {
                  IsaacCipher.field_e[0][1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -124, "GAMEOPTNAMES,1,0");
                if (null != var2) {
                  IsaacCipher.field_e[1][0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -102, "GAMEOPTNAMES,1,1");
                if (var2 != null) {
                  IsaacCipher.field_e[1][1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -124, "GAMEOPTNAMES,1,2");
                if (null != var2) {
                  IsaacCipher.field_e[1][2] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -48, "GAMEOPTNAMES,1,3");
                if (null != var2) {
                  IsaacCipher.field_e[1][3] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -112, "GAMEOPTNAMES,1,4");
                if (null != var2) {
                  IsaacCipher.field_e[1][4] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -54, "GAMEOPTNAMES,1,5");
                if (null != var2) {
                  IsaacCipher.field_e[1][5] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -35, "GAMEOPTNAMES,1,6");
                if (var2 != null) {
                  IsaacCipher.field_e[1][6] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -102, "GAMEOPTNAMES,1,7");
                if (null != var2) {
                  IsaacCipher.field_e[1][7] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -27, "GAMEOPTNAMES,2,0");
                if (null != var2) {
                  IsaacCipher.field_e[2][0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -28, "GAMEOPTNAMES,2,1");
                if (var2 != null) {
                  IsaacCipher.field_e[2][1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -83, "GAMEOPTNAMES,2,2");
                if (null != var2) {
                  IsaacCipher.field_e[2][2] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -21, "GAMEOPTNAMES,2,3");
                if (var2 != null) {
                  IsaacCipher.field_e[2][3] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -56, "EOL_SCORES");
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -26, "HIGHSCORES_NAME");
                if (null != var2) {
                  QuickChatAndAccountResources.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -24, "HIGHSCORES_SCORE");
                if (var2 != null) {
                  AccountResponseAndPendingRequests.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -76, "BLOCKS_PURPLE");
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -70, "BLOCKS_BLUE");
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -118, "WINS_P1");
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -91, "WINS_P2");
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -92, "DRAWS");
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -101, "MAPVIEW_NOTE");
                if (var2 != null) {
                  ProxySocketConnector.field_i = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -88, "TIME");
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -82, "SECONDS_PENALTY");
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -88, "LEVEL_SELECT_TIMEATTACK");
                if (null != var2) {
                  ClientException.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -102, "INTRO_SINGLEPLAYER_LEVEL");
                if (var2 != null) {
                  LevelSelectionList.field_o = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -112, "INTRO_MULTIPLAYER_LEVEL");
                if (null != var2) {
                  SectorCacheStore.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -92, "INTRO_MULTIPLAYER_MODE_COOP");
                if (var2 != null) {
                  NormalMapTextureFilter.field_H = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -60, "INTRO_MULTIPLAYER_MODE_DEATHMATCH");
                if (null != var2) {
                  AccountNameAvailabilityValidator.field_r = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -67, "INTRO_MULTIPLAYER_PLAYER_RED");
                if (null != var2) {
                  EmailFormatValidator.field_m = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -11, "INTRO_MULTIPLAYER_PLAYER_BLUE");
                if (null != var2) {
                  RasterBuffer.field_h = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -96, "INTRO_MULTIPLAYER_PLAYERIS_RED");
                if (null != var2) {
                  LobbyConnectionState.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -111, "INTRO_MULTIPLAYER_PLAYERIS_BLUE");
                if (var2 != null) {
                  DebouncedFieldValidator.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -51, "T_0");
                if (var2 != null) {
                  SamplePlaybackEntry.field_s = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -7, "T_1");
                if (var2 != null) {
                  AnimatedMenuBackdrop.field_e = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -117, "T_2");
                if (var2 != null) {
                  HslAdjustmentTextureFilter.field_L = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -120, "T_3");
                if (var2 != null) {
                  GameHelpAndAccountText.field_e = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -122, "T_4");
                if (null != var2) {
                  GameApplet.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -104, "T_5");
                if (null != var2) {
                  MouseClickAndLobbyFrameState.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -57, "T_6");
                if (var2 != null) {
                  PlayerContextMenu.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -37, "T_7");
                if (null != var2) {
                  PlayerContextMenu.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -41, "T_8");
                if (null != var2) {
                  MeshRasterAndLobbyResources.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -80, "T_9");
                if (null != var2) {
                  ServerReplyDispatcher.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -32, "TUTORIALTIP,0,0");
                if (var2 != null) {
                  PendingConnectionRequest.field_u[0][0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -75, "TUTORIALTIP,1,0");
                if (var2 != null) {
                  PendingConnectionRequest.field_u[1][0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -98, "TUTORIALTIP,2,0");
                if (null != var2) {
                  PendingConnectionRequest.field_u[2][0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -16, "TUTORIALTIP,3,0");
                if (var2 != null) {
                  PendingConnectionRequest.field_u[3][0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -59, "TUTORIALTIP,3,1");
                if (null != var2) {
                  PendingConnectionRequest.field_u[3][1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -108, "TUTORIALTIP,4,0");
                if (var2 != null) {
                  PendingConnectionRequest.field_u[4][0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -77, "TUTORIALTIP,4,1");
                if (var2 != null) {
                  PendingConnectionRequest.field_u[4][1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -47, "TUTORIALTIP,5,0");
                if (null != var2) {
                  PendingConnectionRequest.field_u[5][0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -60, "TUTORIALTIP,5,1");
                if (null != var2) {
                  PendingConnectionRequest.field_u[5][1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -79, "TUTORIALTIP,6,0");
                if (null != var2) {
                  PendingConnectionRequest.field_u[6][0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -95, "TUTORIALTIP,6,1");
                if (var2 != null) {
                  PendingConnectionRequest.field_u[6][1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -36, "TUTORIALTIP,7,0");
                if (var2 != null) {
                  PendingConnectionRequest.field_u[7][0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -48, "TUTORIALTIP,7,1");
                if (var2 != null) {
                  PendingConnectionRequest.field_u[7][1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -56, "TUTORIALTIP,8,0");
                if (var2 != null) {
                  PendingConnectionRequest.field_u[8][0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -126, "TUTORIALTIP,8,1");
                if (null != var2) {
                  PendingConnectionRequest.field_u[8][1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -119, "TUTORIALTIP,9,0");
                if (null != var2) {
                  PendingConnectionRequest.field_u[9][0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -76, "TUTORIALTIP,9,1");
                if (null != var2) {
                  PendingConnectionRequest.field_u[9][1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -94, "pass1,0");
                if (var2 != null) {
                  CachedNoisePermutation.field_w[0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -126, "pass1,1");
                if (var2 != null) {
                  CachedNoisePermutation.field_w[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -78, "pass1,2");
                if (null != var2) {
                  CachedNoisePermutation.field_w[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -68, "pass1,3");
                if (null != var2) {
                  CachedNoisePermutation.field_w[3] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -28, "pass1,4");
                if (var2 != null) {
                  CachedNoisePermutation.field_w[4] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -82, "pass1,5");
                if (null != var2) {
                  CachedNoisePermutation.field_w[5] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -76, "pass1,6");
                if (var2 != null) {
                  CachedNoisePermutation.field_w[6] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -116, "pass1,7");
                if (null != var2) {
                  CachedNoisePermutation.field_w[7] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -39, "pass1,8");
                if (null != var2) {
                  CachedNoisePermutation.field_w[8] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -17, "pass1,9");
                if (null != var2) {
                  CachedNoisePermutation.field_w[9] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -9, "pass1,10");
                if (null != var2) {
                  CachedNoisePermutation.field_w[10] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -84, "pass1,11");
                if (var2 != null) {
                  CachedNoisePermutation.field_w[11] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -12, "pass1,12");
                if (null != var2) {
                  CachedNoisePermutation.field_w[12] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -46, "pass1,13");
                if (null != var2) {
                  CachedNoisePermutation.field_w[13] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -17, "pass1,14");
                if (null != var2) {
                  CachedNoisePermutation.field_w[14] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -49, "pass1,15");
                if (null != var2) {
                  CachedNoisePermutation.field_w[15] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -95, "pass1,16");
                if (null != var2) {
                  CachedNoisePermutation.field_w[16] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -76, "pass1,17");
                if (null != var2) {
                  CachedNoisePermutation.field_w[17] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -50, "pass1,18");
                if (var2 != null) {
                  CachedNoisePermutation.field_w[18] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -10, "pass1,19");
                if (null != var2) {
                  CachedNoisePermutation.field_w[19] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -13, "pass1,20");
                if (var2 != null) {
                  CachedNoisePermutation.field_w[20] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -125, "pass1,21");
                if (var2 != null) {
                  CachedNoisePermutation.field_w[21] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -51, "pass1,22");
                if (var2 != null) {
                  CachedNoisePermutation.field_w[22] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -42, "pass1,23");
                var3 = -38 % ((46 - param0) / 52);
                if (null != var2) {
                  CachedNoisePermutation.field_w[23] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -51, "pass1,24");
                if (null != var2) {
                  CachedNoisePermutation.field_w[24] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -88, "pass1,25");
                if (null != var2) {
                  CachedNoisePermutation.field_w[25] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -72, "pass1,26");
                if (null != var2) {
                  CachedNoisePermutation.field_w[26] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -28, "pass1,27");
                if (null != var2) {
                  CachedNoisePermutation.field_w[27] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -95, "pass1,28");
                if (var2 != null) {
                  CachedNoisePermutation.field_w[28] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -48, "pass1,29");
                if (var2 != null) {
                  CachedNoisePermutation.field_w[29] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -77, "pass1,30");
                if (null != var2) {
                  CachedNoisePermutation.field_w[30] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -16, "pass1,31");
                if (null != var2) {
                  CachedNoisePermutation.field_w[31] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -74, "pass1,32");
                if (var2 != null) {
                  CachedNoisePermutation.field_w[32] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -70, "pass1,33");
                if (null != var2) {
                  CachedNoisePermutation.field_w[33] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -93, "pass1,34");
                if (null != var2) {
                  CachedNoisePermutation.field_w[34] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -48, "pass1,35");
                if (null != var2) {
                  CachedNoisePermutation.field_w[35] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -127, "pass1,36");
                if (var2 != null) {
                  CachedNoisePermutation.field_w[36] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -88, "pass1,37");
                if (null != var2) {
                  CachedNoisePermutation.field_w[37] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -86, "pass1,38");
                if (null != var2) {
                  CachedNoisePermutation.field_w[38] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -66, "pass1,39");
                if (var2 != null) {
                  CachedNoisePermutation.field_w[39] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -53, "pass1,40");
                if (var2 != null) {
                  CachedNoisePermutation.field_w[40] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -44, "pass1,41");
                if (var2 != null) {
                  CachedNoisePermutation.field_w[41] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -11, "pass1,42");
                if (null != var2) {
                  CachedNoisePermutation.field_w[42] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -9, "pass1,43");
                if (null != var2) {
                  CachedNoisePermutation.field_w[43] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -121, "pass1,44");
                if (null != var2) {
                  CachedNoisePermutation.field_w[44] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -35, "pass1,45");
                if (null != var2) {
                  CachedNoisePermutation.field_w[45] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -122, "pass1,46");
                if (var2 != null) {
                  CachedNoisePermutation.field_w[46] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -56, "pass1,47");
                if (null != var2) {
                  CachedNoisePermutation.field_w[47] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -50, "pass1,48");
                if (var2 != null) {
                  CachedNoisePermutation.field_w[48] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -74, "pass1,49");
                if (var2 != null) {
                  CachedNoisePermutation.field_w[49] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -66, "pass1,50");
                if (null != var2) {
                  CachedNoisePermutation.field_w[50] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -109, "pass2,0");
                if (var2 != null) {
                  Vertigo2.field_G[0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -127, "pass2,1");
                if (var2 != null) {
                  Vertigo2.field_G[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -69, "pass2,2");
                if (var2 != null) {
                  Vertigo2.field_G[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -102, "pass2,3");
                if (null != var2) {
                  Vertigo2.field_G[3] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -123, "pass2,4");
                if (var2 != null) {
                  Vertigo2.field_G[4] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -128, "pass2,5");
                if (var2 != null) {
                  Vertigo2.field_G[5] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -78, "pass2,6");
                if (var2 != null) {
                  Vertigo2.field_G[6] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -103, "pass2,7");
                if (null != var2) {
                  Vertigo2.field_G[7] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -34, "pass2,8");
                if (null != var2) {
                  Vertigo2.field_G[8] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -113, "pass2,9");
                if (null != var2) {
                  Vertigo2.field_G[9] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -34, "pass2,10");
                if (null != var2) {
                  Vertigo2.field_G[10] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -81, "pass2,11");
                if (var2 != null) {
                  Vertigo2.field_G[11] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -108, "pass2,12");
                if (var2 != null) {
                  Vertigo2.field_G[12] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -40, "pass2,13");
                if (null != var2) {
                  Vertigo2.field_G[13] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -73, "pass2,14");
                if (null != var2) {
                  Vertigo2.field_G[14] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -7, "pass2,15");
                if (var2 != null) {
                  Vertigo2.field_G[15] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -47, "pass2,16");
                if (null != var2) {
                  Vertigo2.field_G[16] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -128, "pass2,17");
                if (null != var2) {
                  Vertigo2.field_G[17] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -122, "pass2,18");
                if (null != var2) {
                  Vertigo2.field_G[18] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -14, "pass2,19");
                if (var2 != null) {
                  Vertigo2.field_G[19] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -55, "pass2,20");
                if (null != var2) {
                  Vertigo2.field_G[20] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -76, "pass2,21");
                if (null != var2) {
                  Vertigo2.field_G[21] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -98, "pass2,22");
            }
            void loadLevelNamesGameModesAndControlLabels() throws java.lang.RuntimeException {
                if (null != var2) {
                  Vertigo2.field_G[22] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -47, "pass2,23");
                if (null != var2) {
                  Vertigo2.field_G[23] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -84, "pass2,24");
                if (var2 != null) {
                  Vertigo2.field_G[24] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -127, "pass2,25");
                if (var2 != null) {
                  Vertigo2.field_G[25] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -92, "pass2,26");
                if (var2 != null) {
                  Vertigo2.field_G[26] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -47, "pass2,27");
                if (var2 != null) {
                  Vertigo2.field_G[27] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -98, "pass2,28");
                if (var2 != null) {
                  Vertigo2.field_G[28] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -12, "pass2,29");
                if (var2 != null) {
                  Vertigo2.field_G[29] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -36, "pass2,30");
                if (null != var2) {
                  Vertigo2.field_G[30] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -69, "levelnames_deathmatch,0");
                if (var2 != null) {
                  QuickChatAndAccountResources.field_g[0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -86, "levelnames_deathmatch,1");
                if (var2 != null) {
                  QuickChatAndAccountResources.field_g[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -46, "levelnames_deathmatch,2");
                if (var2 != null) {
                  QuickChatAndAccountResources.field_g[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -43, "levelnames_deathmatch,3");
                if (null != var2) {
                  QuickChatAndAccountResources.field_g[3] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -17, "levelnames_deathmatch,4");
                if (var2 != null) {
                  QuickChatAndAccountResources.field_g[4] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -23, "levelnames_deathmatch,5");
                if (var2 != null) {
                  QuickChatAndAccountResources.field_g[5] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -70, "levelnames_deathmatch,6");
                if (null != var2) {
                  QuickChatAndAccountResources.field_g[6] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -70, "levelnames_deathmatch,7");
                if (null != var2) {
                  QuickChatAndAccountResources.field_g[7] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -12, "levelnames_deathmatch,8");
                if (var2 != null) {
                  QuickChatAndAccountResources.field_g[8] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -68, "levelnames_deathmatch,9");
                if (var2 != null) {
                  QuickChatAndAccountResources.field_g[9] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -40, "levelnames_deathmatch,10");
                if (null != var2) {
                  QuickChatAndAccountResources.field_g[10] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -74, "levelnames_deathmatch,11");
                if (null != var2) {
                  QuickChatAndAccountResources.field_g[11] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -108, "levelnames_deathmatch,12");
                if (null != var2) {
                  QuickChatAndAccountResources.field_g[12] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -85, "levelnames_deathmatch,13");
                if (null != var2) {
                  QuickChatAndAccountResources.field_g[13] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -120, "levelnames_deathmatch,14");
                if (null != var2) {
                  QuickChatAndAccountResources.field_g[14] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -103, "levelnames_deathmatch,15");
                if (var2 != null) {
                  QuickChatAndAccountResources.field_g[15] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -29, "levelnames_deathmatch,16");
                if (var2 != null) {
                  QuickChatAndAccountResources.field_g[16] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -126, "levelnames_deathmatch,17");
                if (var2 != null) {
                  QuickChatAndAccountResources.field_g[17] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -14, "levelnames_deathmatch,18");
                if (null != var2) {
                  QuickChatAndAccountResources.field_g[18] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -26, "levelnames_deathmatch,19");
                if (var2 != null) {
                  QuickChatAndAccountResources.field_g[19] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -39, "levelnames_deathmatch,20");
                if (null != var2) {
                  QuickChatAndAccountResources.field_g[20] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -63, "levelnames_deathmatch,21");
                if (var2 != null) {
                  QuickChatAndAccountResources.field_g[21] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -127, "levelnames_deathmatch,22");
                if (null != var2) {
                  QuickChatAndAccountResources.field_g[22] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -27, "levelnames_deathmatch,23");
                if (null != var2) {
                  QuickChatAndAccountResources.field_g[23] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -32, "levelnames_deathmatch,24");
                if (null != var2) {
                  QuickChatAndAccountResources.field_g[24] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -74, "levelnames_deathmatch,25");
                if (null != var2) {
                  QuickChatAndAccountResources.field_g[25] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -77, "levelnames_deathmatch,26");
                if (null != var2) {
                  QuickChatAndAccountResources.field_g[26] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -46, "levelnames_deathmatch,27");
                if (null != var2) {
                  QuickChatAndAccountResources.field_g[27] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -89, "levelnames_deathmatch,28");
                if (var2 != null) {
                  QuickChatAndAccountResources.field_g[28] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -68, "levelnames_deathmatch,29");
                if (null != var2) {
                  QuickChatAndAccountResources.field_g[29] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -100, "levelnames_deathmatch,30");
                if (var2 != null) {
                  QuickChatAndAccountResources.field_g[30] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -7, "levelnames_deathmatch,31");
                if (null != var2) {
                  QuickChatAndAccountResources.field_g[31] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -27, "levelnames_deathmatch,32");
                if (var2 != null) {
                  QuickChatAndAccountResources.field_g[32] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -50, "levelnames_deathmatch,33");
                if (var2 != null) {
                  QuickChatAndAccountResources.field_g[33] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -31, "levelnames_deathmatch,34");
                if (null != var2) {
                  QuickChatAndAccountResources.field_g[34] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -117, "levelnames_deathmatch,35");
                if (var2 != null) {
                  QuickChatAndAccountResources.field_g[35] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -115, "levelnames_deathmatch,36");
                if (var2 != null) {
                  QuickChatAndAccountResources.field_g[36] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -27, "levelnames_deathmatch,37");
                if (var2 != null) {
                  QuickChatAndAccountResources.field_g[37] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -42, "levelnames_deathmatch,38");
                if (var2 != null) {
                  QuickChatAndAccountResources.field_g[38] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -64, "levelnames_deathmatch,39");
                if (var2 != null) {
                  QuickChatAndAccountResources.field_g[39] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -59, "levelnames_deathmatch,40");
                if (null != var2) {
                  QuickChatAndAccountResources.field_g[40] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -54, "ONE_PLAYER_GAME");
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -83, "TIMEATTACK_GAME");
                if (var2 != null) {
                  GrayscaleTintTextureFilter.field_C = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -56, "STANDARD_GAME");
                if (var2 != null) {
                  DialogMessagePane.field_E = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -61, "SELECT_SINGLEPLAYER_MODE");
                if (null != var2) {
                  CrossPatternTextureFilter.field_E = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -24, "TWO_PLAYER_COOP_GAME");
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -124, "TWO_PLAYER_DEATHMATCH_GAME");
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -97, "BACK");
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -112, "GENERAL");
                if (var2 != null) {
                  TextureOperator.field_w = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -116, "CONTROLS_1P");
                if (null != var2) {
                  RadialSelectorWidget.field_R = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -54, "BLOCKS_1");
                if (var2 != null) {
                  MeshMaterial.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -8, "BLOCKS_2");
                if (null != var2) {
                  StatusMessageDialogSupport.field_v = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -42, "ITEMS_1");
                if (null != var2) {
                  CrossfadingMidiPcmStream.field_A = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -42, "MULTIPLAYER");
                if (var2 != null) {
                  GameTextAndContactActions.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -97, "PENALTY");
                if (var2 != null) {
                  RegistrationAndRespawnUi.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -85, "GAMECOMPLETE");
                if (var2 != null) {
                  ValidationStatusIcon.field_I = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -57, "PERCENTBLUE");
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -118, "PERCENTPURPLE");
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -67, "NEXTLEVELIN");
                if (null != var2) {
                  ValidationStatusIcon.field_T = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -29, "DEATHMATCH");
                if (null != var2) {
                  GameplayScreen.field_e = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -58, "COOP");
                if (null != var2) {
                  ConstantMonochromeTextureFilter.field_A = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -54, "WINNINGPERCENTAGE");
                if (null != var2) {
                  DualLinkNode.field_q = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -8, "YOUWON");
                if (null != var2) {
                  MusicPatchNode.field_L = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -59, "YOULOST");
                if (null != var2) {
                  MultiplayerStatusMessages.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -91, "YOUDREW");
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -50, "YOUWONDEATHMATCH");
                if (var2 != null) {
                  RotationQuaternion.field_l = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -20, "YOULOSTDEATHMATCH");
                if (null != var2) {
                  LobbyStyleAndMessageResources.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -13, "REDWONDEATHMATCH");
                if (null != var2) {
                  FullscreenStatusDialog.field_ab = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -63, "BLUEWONDEATHMATCH");
                if (null != var2) {
                  SpriteTextureMeshRenderer.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -22, "YOUDREWDEATHMATCH");
                if (var2 != null) {
                  MatchResultsRequest.field_z = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -21, "SCORESXTOY_DEATHMATCH");
                if (null != var2) {
                  OutgoingPlayerInputQueue.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -22, "YOUFINISHEDCOOP");
                if (var2 != null) {
                  NetworkArchiveRequest.field_I = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -70, "YOUCOMPLETEDCOOP");
                if (null != var2) {
                  LobbyRoom.field_lc = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -73, "YOUFAILEDCOOP");
                if (var2 != null) {
                  CharacterAnimationSequence.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -18, "STATS_STARTLEVEL");
                if (var2 != null) {
                  CrossfadingMidiPcmStream.field_G = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -75, "STATS_TARGETLEVEL");
                if (null != var2) {
                  GameHelpAndAccountText.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -23, "STATS_ENDLEVEL");
                if (var2 != null) {
                  StripedProgressWidget.field_H = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -16, "STATS_TILESPAINTED");
                if (var2 != null) {
                  VertexNormalAccumulator.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -36, "STATS_LIVESLOST");
                if (null != var2) {
                  VerticalGradientTextureFilter.field_B = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -24, "STATS_TIMETAKEN");
                if (null != var2) {
                  CachedNoisePermutation.field_u = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -96, "STATS_SPECTATORTIMETAKEN");
                if (null != var2) {
                  LobbyPlayerRow.field_Vb = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -31, "SECONDS");
                if (var2 != null) {
                  ChatMessage.field_g = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -44, "YOUDDIED");
                if (var2 != null) {
                  MenuSelectionCursor.field_e = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -22, "BLUEDIED");
                if (null != var2) {
                  DialogMessagePane.field_G = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -57, "REDDIED");
                if (null != var2) {
                  MusicPatchNode.field_t = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -120, "SPECTATOREND");
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -62, "SPECTATORESULTWIN");
                if (var2 != null) {
                  Vertigo2.field_D = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -50, "SPECTATORESULTDRAW");
                if (null != var2) {
                  SoftwareMesh.field_u = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -55, "PURPLE");
                if (null != var2) {
                  MusicPatchPcmStream.field_A = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -124, "BLUE");
                if (var2 != null) {
                  MusicPatchPcmStream.field_x = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -124, "PLAYER_1");
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -57, "PLAYER_2");
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -80, "LOGIN_REGISTER");
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -84, "OPTIONS_TEXT");
                if (var2 != null) {
                  ThreeSliceButtonStyle.field_v = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -102, "TITLE_LEVEL_SELECT");
                if (var2 != null) {
                  DiskCacheWorker.field_i = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -19, "INGAME_SCORE");
                if (var2 != null) {
                  LobbyInitializationAndMath.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -60, "INGAME_DEATHMATCHSCORE");
                if (var2 != null) {
                  CheckboxSpriteStyle.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -33, "INGAME_TIME");
                if (null != var2) {
                  ClientWidgetTheme.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -124, "GAMEOVER");
                if (var2 != null) {
                  SecondaryNodeDeque.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -103, "LEVELCOMPLETE");
                if (null != var2) {
                  DomainValidationStatus.field_e = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -112, "COOPCOMPLETE");
                if (var2 != null) {
                  ByteStorage.field_e = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -19, "ANONPLAYER");
                if (var2 != null) {
                  PacketBuffer.field_o = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -57, "OBSCURED");
                if (null != var2) {
                  UiWidget.field_z = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -15, "TIMEATTACK_UNLUCKY");
                if (var2 != null) {
                  Bzip2State.field_k = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -89, "TIMEATTACK_YOURTIME");
                if (var2 != null) {
                  AlphaWidgetContainer.field_L = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -31, "TIMEATTACK_YOURBESTTIME");
                if (var2 != null) {
                  ProceduralTextureGraph.field_t = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -66, "TIMEATTACK_PLUS");
                if (null != var2) {
                  ValidationStatusIcon.field_K = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -88, "TIMEATTACK_CURRENTMEDAL");
                if (var2 != null) {
                  HuffmanCodec.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -95, "TIMEATTACK_NEWBESTTIME");
                if (var2 != null) {
                  QueuedPlayerSlot.field_r = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -29, "TIMEATTACK_PREVIOUSBESTTIME");
                if (var2 != null) {
                  RotationQuaternion.field_g = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -14, "TIMEATTACK_MINUS");
                if (null != var2) {
                  ServerReplyDispatcher.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -42, "TIMEATTACK_NEWMEDAL");
                if (null != var2) {
                  OutgoingPlayerInputQueue.field_h = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -104, "TIMEATTACK_TOTALTIME");
                if (var2 != null) {
                  LobbyAndChatMessages.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -78, "TIMEATTACK_UNLOCKLEVEL_MESSAGE");
                if (var2 != null) {
                  ViewportSizingController.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -123, "STARTINGGAME");
                if (null != var2) {
                  IncomingGamePacketReader.field_o = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -103, "keycode_backwards");
                if (null != var2) {
                  DiskCacheWorker.field_g = var2[0] & 255;
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -93, "keycode_forwards");
                if (var2 != null) {
                  QuickChatPhraseDefinition.field_u = 255 & var2[0];
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -31, "keycode_right");
                if (var2 != null) {
                  StandardContentDialog.field_gb = 255 & var2[0];
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -15, "keycode_left");
                if (var2 != null) {
                  LeaderboardRequest.field_y = var2[0] & 255;
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -79, "keycode_birdseye");
                if (null != var2) {
                  MouseWheelInput.field_d = 255 & var2[0];
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -109, "keycode_jump");
                if (var2 != null) {
                  TextLayout.field_i = var2[0] & 255;
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -107, "keycode_turnleft");
                if (var2 != null) {
                  ChatMessage.field_c = var2[0] & 255;
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -98, "keycode_turnright");
                if (var2 != null) {
                  QuickChatParameterType.field_a = 255 & var2[0];
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -43, "keycode_dynamite");
                if (null != var2) {
                  AccountServiceResult.field_k = var2[0] & 255;
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -102, "keycode_backwards_classic");
                if (null != var2) {
                  MandelbrotTextureFilter.field_E = var2[0] & 255;
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -11, "keycode_forwards_classic");
                if (var2 != null) {
                  RichTextWidget.field_O = var2[0] & 255;
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -9, "keycode_right_classic");
                if (var2 != null) {
                  ScrollableWidgetPane.field_Mb = 255 & var2[0];
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -91, "keycode_left_classic");
                if (var2 != null) {
                  LevelRenderer.field_t = 255 & var2[0];
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -27, "keycode_jump_classic");
                if (var2 != null) {
                  PasswordFieldStyle.field_B = var2[0] & 255;
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -65, "keycode_turnleft_classic");
                if (var2 != null) {
                  NineSliceRenderer.field_b = 255 & var2[0];
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -72, "keycode_turnright_classic");
                if (null != var2) {
                  HslAdjustmentTextureFilter.field_y = 255 & var2[0];
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -28, "keycode_dynamite_classic");
                if (var2 != null) {
                  AgeValidator.field_n = var2[0] & 255;
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -42, "keycode_timetrial_restart");
                if (var2 != null) {
                  StandardContentDialog.field_fb = var2[0] & 255;
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -116, "anglebrackets,0");
                if (var2 != null) {
                  RegistrationAgreementPane.field_F[0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -15, "anglebrackets,1");
                if (var2 != null) {
                  RegistrationAgreementPane.field_F[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = GameTextAndContactActions.readNamedGameTextResource((byte) -83, "keycode_debughelp");
                PauseMenuResources.field_e = null;
                if (null != var2) {
                  NetworkArchiveRequest.field_C = 255 & var2[0];
                }
            }
            void run() {
                var4 = Vertigo2.field_L ? 1 : 0;
                try {
                  loadAchievementsGameOptionsAndTutorialTips();
                  if (finished) return;
                  loadLevelNamesGameModesAndControlLabels();
                  if (finished) return;
                } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var2_ref = decompiledCaughtException;
                  stackIn_1292_0 = (RuntimeException) (var2_ref);
                  stackIn_1292_1 = new StringBuilder().append("ah.E(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_1293_2 = "null";
                  } else {
                    stackIn_1293_2 = "{...}";
                  }
                  throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_1292_0), ((StringBuilder) (Object) stackIn_1292_1).append(stackIn_1293_2).append(')').toString());
                }
                if (GameApplet.field_a != 0) {
                  Vertigo2.field_L = (var4 == 0);
                }
            }
        }
        GameTextLoader decompiledBody = new GameTextLoader(param0, param1);
        decompiledBody.run();
    }

    static {
        field_j = "Please try changing the following settings:  ";
        field_l = 0;
        field_k = "Chat is currently disabled.";
    }
}
