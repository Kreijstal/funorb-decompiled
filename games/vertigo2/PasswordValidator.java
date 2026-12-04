/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PasswordValidator extends TextFieldValidator {
    static MeshMaterial[] field_o;
    static int[] field_q;
    private EditableTextField field_l;
    private EditableTextField field_p;
    static int field_n;
    static UiPanel field_m;

    final String getValidationMessage(int param0, String param1) {
        String var3 = null;
        RuntimeException var3_ref = null;
        String var4 = null;
        String var5 = null;
        String stackIn_2_0 = null;
        Object stackIn_5_0 = null;
        String stackIn_8_0 = null;
        String stackIn_11_0 = null;
        String stackIn_14_0 = null;
        String stackIn_19_0 = null;
        String stackIn_22_0 = null;
        String stackIn_25_0 = null;
        String stackIn_30_0 = null;
        String stackIn_33_0 = null;
        String stackIn_35_0 = null;
        RuntimeException stackIn_39_0 = null;
        StringBuilder stackIn_39_1 = null;
        String stackIn_40_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 3614) {
            stackIn_2_0 = (String) null;
            return stackIn_2_0;
          }
          var3 = this.field_p.text.toLowerCase();
          var4 = param1.toLowerCase();
          if (var4.length() == 0) {
            stackIn_5_0 = null;
            return (String) (stackIn_5_0);
          }
          var5 = var4;
          if (LineTexturePrimitive.hasInvalidPasswordLength(var5, (byte) -113)) {
            stackIn_8_0 = IntrusiveDeque.field_f;
            return stackIn_8_0;
          }
          if (ByteArrayPoolSupport.containsNonAsciiAlphanumeric(-111, var5)) {
            stackIn_11_0 = LeaderboardRequest.field_r;
            return stackIn_11_0;
          }
          if (DialogMessagePane.hasUniformCharacters(288, var5)) {
            stackIn_14_0 = NormalMapTextureFilter.field_C;
            return stackIn_14_0;
          }
          if (this.containsEmailComponent(param1, (byte) -67)) {
            stackIn_19_0 = ColorImageRowEntry.field_u;
            return stackIn_19_0;
          }
          if (var3.length() <= 0) {
            stackIn_22_0 = HighscoreSummaryRow.field_h;
            return stackIn_22_0;
          }
          if (ConnectionPhase.containsTextOrReverse(param0 - 26311, var5, var3)) {
            stackIn_25_0 = CheckboxLabelStyle.field_m;
            return stackIn_25_0;
          }
          if (DelayedIncomingPacket.containsTextOrReverseIgnoringUnderscores((byte) -88, var3, var5)) {
            stackIn_30_0 = AlternateAccountNameLoginRequest.field_l;
            return stackIn_30_0;
          }
          if (!AccountNameAndModeSupport.containsNameOrReverseIgnoringUnderscores(param0 ^ 3700, var3, var5)) {
            stackIn_35_0 = IntrusiveDeque.field_f;
            return stackIn_35_0;
          }
          stackIn_33_0 = CheckboxLabelStyle.field_m;
          return stackIn_33_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_39_0 = var3_ref;
          stackIn_39_1 = new StringBuilder().append("wc.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_40_2 = "null";
          } else {
            stackIn_40_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_39_0), ((StringBuilder) (Object) stackIn_39_1).append(stackIn_40_2).append(')').toString());
        }
    }

    final BirthDateValidationStatus getValidationStatus(int param0, String param1) {
        String var3 = null;
        RuntimeException var3_ref = null;
        String var4 = null;
        BirthDateValidationStatus stackIn_2_0 = null;
        BirthDateValidationStatus stackIn_7_0 = null;
        BirthDateValidationStatus stackIn_12_0 = null;
        BirthDateValidationStatus stackIn_14_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = this.field_p.text.toLowerCase();
          var4 = param1.toLowerCase();
          if (param0 == ~var4.length()) {
            stackIn_2_0 = PacketDelayAndLobbyResources.field_a;
            return stackIn_2_0;
          }
          if (!VerticalGradientTextureFilter.isAcceptableAccountPassword(var4, var3, 0)) {
            stackIn_7_0 = PacketDelayAndLobbyResources.field_a;
            return stackIn_7_0;
          }
          if (this.containsEmailComponent(param1, (byte) -67)) {
            stackIn_12_0 = PacketDelayAndLobbyResources.field_a;
            return stackIn_12_0;
          }
          stackIn_14_0 = GuestPlayConfirmationForm.field_G;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_18_0 = var3_ref;
          stackIn_18_1 = new StringBuilder().append("wc.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    final static void sendCreateLobbyRoomRequest(byte[] param0, int param1, int param2, int param3, boolean param4, int param5) {
        RuntimeException runtimeException = null;
        BitPacketBuffer var6 = null;
        int var7 = 0;
        int var8 = 0;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6 = LobbyRoom.field_Wb;
          var6.writeCipheredByte(param2, 119);
          var6.position = var6.position + 1;
          var7 = var6.position;
          var6.writeByte(4, -93);
          var6.writeByte(param1, 94);
          if (param3 > -24) {
            field_m = (UiPanel) null;
          }
          var8 = param5;
          if (param4) {
            var8 += 128;
          }
          var6.writeByte(var8, 105);
          var6.writeBytes(0, -10140, param0, param0.length);
          var6.patchByteLength((byte) 77, var6.position - var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_11_0 = runtimeException;
          stackIn_11_1 = new StringBuilder().append("wc.H(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static boolean isCurrentPlayerName(String param0, boolean param1) {
        RuntimeException var2 = null;
        boolean stackIn_4_0 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param1) {
            field_m = (UiPanel) null;
          }
          stackIn_4_0 = Vertigo2.field_F.equals(PlayerNameAndMenuSupport.normalizePlayerName((CharSequence) ((Object) param0), 320));
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("wc.F(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearPasswordValidatorResources(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          field_m = null;
          field_q = null;
          if (param0 != 3) {
            PasswordValidator.clearPasswordValidatorResources(-122);
          }
          field_o = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var1), "wc.E(" + param0 + ')');
        }
    }

    final static void loadSharedInterfaceText(int param0, Archive param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2643_0;
            StringBuilder stackIn_2643_1;
            String stackIn_2644_2;
            RuntimeException decompiledCaughtException;
            byte[] var2;
            RuntimeException var2_ref;
            int var3;
            int var4;
            int param0;
            Archive param1;
            boolean finished;
            ClientTextLoader(int initialParam0, Archive initialParam1) {
                this.param0 = initialParam0;
                this.param1 = initialParam1;
                this.stackIn_2643_0 = null;
                this.stackIn_2643_1 = null;
                this.stackIn_2644_2 = null;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
                this.var4 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                GrowableIntArray.field_a = param1;
                var2 = ArchiveNetworkClient.readLocalizedGameText("loginm3", false);
                if (null != var2) {
                  ChatPacketAndOverlaySupport.field_m = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("loginm2", false);
                if (null != var2) {
                  BirthDateValidationStatus.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("loginm1", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("idlemessage20min", false);
                if (null != var2) {
                  TextFieldStyle.field_A = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("error_js5crc", false);
                if (null != var2) {
                  ArchiveProvider.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("error_js5io", false);
                if (var2 != null) {
                  WavePatternTextureFilter.field_E = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("error_js5connect_full", false);
                if (var2 != null) {
                  LoginMethodPreference.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("error_js5connect", false);
                if (var2 != null) {
                  PasswordFieldStyle.field_C = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("login_gameupdated", false);
                if (var2 != null) {
                  AbuseReportDialog.field_Pb = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_unable", false);
                if (null != var2) {
                  BirthDateChatEnableForm.field_K = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_ineligible", false);
                if (null != var2) {
                  DateInputWidget.field_J = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("usernameprompt", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("passwordprompt", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("andagainprompt", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("ticketing_read", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("ticketing_ignore", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("ticketing_oneunread", false);
                if (null != var2) {
                  FullscreenNoticeType.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("ticketing_xunread", false);
                if (var2 != null) {
                  CheckboxLabelStyle.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("ticketing_gotowebsite", false);
                if (null != var2) {
                  WidgetAppearance.field_j = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("ticketing_waitingformessages", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_chat_on", false);
                if (var2 != null) {
                  WeightedObjectCache.field_g = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_chat_friends", false);
                if (null != var2) {
                  QuickChatCategoryArchive.field_j = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_chat_off", false);
                if (var2 != null) {
                  BitmapFontAndDateSupport.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_chat_lobby", false);
                if (var2 != null) {
                  SpriteState.field_A = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_chat_public", false);
                if (var2 != null) {
                  LobbyStyleAndMessageResources.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_chat_ignore", false);
                if (var2 != null) {
                  SocialListPane.field_Ib = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_chat_tips", false);
                if (var2 != null) {
                  GameKeyHandler.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_chat_game", false);
                if (null != var2) {
                  RotationQuaternion.field_k = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_chat_private", false);
                if (var2 != null) {
                  TextureOperator.field_q = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_x_entered_game", false);
                if (null != var2) {
                  SpriteOffsetsAndLobbyNotice.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_x_joined_your_game", false);
                if (var2 != null) {
                  AlternateAccountNameLoginRequest.field_j = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_x_entered_other_game", false);
                if (var2 != null) {
                  SpriteSheetLoader.field_q = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_x_left_lobby", false);
                if (null != var2) {
                  GameApplet.field_i = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_x_lost_con", false);
                if (null != var2) {
                  GameOverlayResources.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_x_cannot_join_full", false);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_r = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_x_cannot_join_inprogress", false);
                if (var2 != null) {
                  DebouncedFieldValidator.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_x_declined_invite", false);
                if (var2 != null) {
                  IconLabelWidget.field_Ib = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_x_withdrew_request", false);
                if (null != var2) {
                  GzipDecompressor.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_x_removed", false);
                if (var2 != null) {
                  HashNoiseTextureFilter.field_A = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_x_dropped_out", false);
                if (var2 != null) {
                  AccountRequestState.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_entered_other_game", false);
                if (var2 != null) {
                  IncomingGamePacketReader.field_s = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_game_is_full", false);
                if (null != var2) {
                  AccountCreationSupport.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_game_has_started", false);
                if (null != var2) {
                  ResizableModalDialog.field_K = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_you_declined_invite", false);
                if (var2 != null) {
                  GrowableIntArray.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_invite_withdrawn", false);
                if (null != var2) {
                  MultiplayerStatusMessages.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_request_declined", false);
                if (var2 != null) {
                  SecondaryNodeDequeIterator.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_request_withdrawn", false);
                if (var2 != null) {
                  ProgressDialog.field_cb = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_all_players_have_left", false);
                if (null != var2) {
                  AccountTextValidationRequest.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_lobby_name", false);
                if (null != var2) {
                  LevelCompletionAndScoreResources.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_lobby_rating", false);
                if (var2 != null) {
                  RangeMaskTextureFilter.field_D = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_lobby_friend_add", false);
                if (null != var2) {
                  StripedProgressWidget.field_J = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_lobby_friend_rm", false);
                if (var2 != null) {
                  CampaignProgressUpdate.field_o = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_lobby_name_add", false);
                if (var2 != null) {
                  RichTextLayout.field_s = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_lobby_name_rm", false);
                if (null != var2) {
                  ClampTextureFilter.field_B = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_lobby_location", false);
                if (var2 != null) {
                  BlastDebrisBatch.field_i = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_gamelist_all_games", false);
                if (null != var2) {
                  MouseWheelInput.field_j = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_gamelist_status", false);
                if (var2 != null) {
                  MusicPatchNode.field_u = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_gamelist_owner", false);
                if (null != var2) {
                  ProceduralTextureGraph.field_B = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_gamelist_players", false);
                if (null != var2) {
                  MenuSelectionCursor.field_h = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_gamelist_avg_rating", false);
                if (var2 != null) {
                  SecondaryNodeHashTable.field_j = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_gamelist_options", false);
                if (var2 != null) {
                  ClampTextureFilter.field_C = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_gamelist_elapsed_time", false);
                if (null != var2) {
                  ChatPanelSetup.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_play_rated", false);
                if (var2 != null) {
                  LobbyTabAndPlayerListState.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_create_unrated", false);
                if (var2 != null) {
                  HighscoreSummaryRow.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_options", false);
                if (null != var2) {
                  GameOptionsAndLoadingMessages.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_options_whocanjoin", false);
                if (null != var2) {
                  PlayerState.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_options_players", false);
                if (null != var2) {
                  MusicPatchPcmStream.field_v = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_options_dontmind", false);
                if (var2 != null) {
                  IncomingPlayerInputBatch.field_r = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_options_allow_spectate", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_options_ratedgametype", false);
                if (var2 != null) {
                  ArrayWidgetContainer.field_H = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("yes", false);
                if (null != var2) {
                  ProxyAuthenticationRequiredException.field_h = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("no", false);
                if (null != var2) {
                  CampaignProgressUpdate.field_w = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_invite_players", false);
                if (null != var2) {
                  FixedPointTrigAndRasterSupport.field_g = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("close", false);
                if (null != var2) {
                  DateInputWidget.field_I = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("add_x_to_friends", false);
                if (null != var2) {
                  LobbyAndRasterUtilities.field_e = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("add_x_to_ignore", false);
                if (var2 != null) {
                  BitPacketBuffer.field_x = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rm_x_from_friends", false);
                if (var2 != null) {
                  ProgressDialog.field_X = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rm_x_from_ignore", false);
                if (null != var2) {
                  RangeMaskTextureFilter.field_J = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("send_pm_to_x", false);
                if (null != var2) {
                  YawTransformConfiguration.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("send_qc_to_x", false);
                if (null != var2) {
                  QuickChatAndRotationSupport.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("send_pm", false);
                if (null != var2) {
                  DisplayNameSuggestionSupport.field_e = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("invite_accept_xs_game", false);
                if (null != var2) {
                  DateInputWidget.field_G = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("invite_decline_xs_game", false);
                if (null != var2) {
                  MonochromeImageRowCache.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("join_xs_game", false);
                if (var2 != null) {
                  ContextMenuWidget.field_Ub = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("join_request_xs_game", false);
                if (null != var2) {
                  AccountFormValue.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("join_withdraw_request_xs_game", false);
                if (null != var2) {
                  StripedProgressWidget.field_L = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_gameopt_kick_x_from_this_game", false);
                if (null != var2) {
                  CampaignScoreSubmission.field_s = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_gameopt_withdraw_invite_to_x", false);
                if (var2 != null) {
                  LobbyPreviewResources.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_gameopt_accept_x_into_game", false);
                if (var2 != null) {
                  ConstantColorTextureFilter.field_y = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_gameopt_reject_x_from_game", false);
                if (null != var2) {
                  MultiplayerRejectionOverlayState.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_gameopt_invite_x_to_game", false);
                if (var2 != null) {
                  IncomingPlayerInputBatch.field_v = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("report_x_for_abuse", false);
                if (null != var2) {
                  PlayerContextMenuResources.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unable_to_send_message_password_a", false);
                if (null != var2) {
                  MusicTransitionSupport.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unable_to_send_message_password_b", false);
                if (var2 != null) {
                  AccountServiceResult.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_chat_lobby_show_all", false);
                if (null != var2) {
                  AccountNameLoginRequest.field_i = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_chat_lobby_friends_only", false);
                if (var2 != null) {
                  ChatRankAndRasterSupport.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_chat_lobby_friends", false);
                if (var2 != null) {
                  LobbyAndChatMessages.field_i = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_chat_lobby_hide", false);
                if (null != var2) {
                  LobbyThemeAndLeaderboardSupport.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_chat_game_show_all", false);
                if (null != var2) {
                  TiledSpriteTextureFilter.field_G = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_chat_game_friends_only", false);
                if (null != var2) {
                  MeshMaterialDecoder.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_chat_game_friends", false);
                if (var2 != null) {
                  ArrayWidgetContainer.field_D = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_chat_game_hide", false);
                if (null != var2) {
                  ResizableModalDialog.field_P = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_chat_pm_show_all", false);
                if (var2 != null) {
                  QuickChatCategoryDefinition.field_E = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_chat_pm_friends_only", false);
                if (var2 != null) {
                  AccountNameAndModeSupport.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_chat_pm_friends", false);
                if (var2 != null) {
                  TextureFilterFactory.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mu_chat_invisible_and_silent_mode", false);
                if (null != var2) {
                  LobbyAndChatMessages.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("you_have_been_removed_from_xs_game", false);
                if (var2 != null) {
                  LobbyStyleAndMessageResources.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("your_rating_is_x", false);
                if (null != var2) {
                  IntrusiveNode.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("you_are_on_x_server", false);
                if (var2 != null) {
                  IntHashTable.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rated_game", false);
                if (null != var2) {
                  SavedLoginMethod.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unrated_game", false);
                if (var2 != null) {
                  WeaveTextureFilter.field_y = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rated_game_tips", false);
                if (null != var2) {
                  IncomingPlayerInputBatch.field_y = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("searching_for_opponent_singular", false);
                if (null != var2) {
                  ValidationStatusIcon.field_J = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("searching_for_opponents_plural", false);
                if (null != var2) {
                  LobbyAndChatMessages.field_g = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("find_opponent_singular", false);
                if (var2 != null) {
                  MatchSession.field_o = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("find_opponents_plural", false);
                if (null != var2) {
                  VerticalGradientTextureFilter.field_y = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rated_game_tips_setup_singular", false);
                if (var2 != null) {
                  ExternalTextureFilter.field_A = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rated_game_tips_setup_plural", false);
                if (null != var2) {
                  ChatMenuActions.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("waiting_to_start_hint", false);
                if (null != var2) {
                  MatchSession.field_A = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("your_game", false);
                if (null != var2) {
                  IndexedSpriteState.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("game_full", false);
                if (var2 != null) {
                  ProgressDialog.field_db = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("join_requests_one", false);
                if (var2 != null) {
                  WidgetAppearance.field_l = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("join_requests_many", false);
                if (var2 != null) {
                  QuickChatCategoryArchive.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("xs_game", false);
                if (null != var2) {
                  VerticalScrollbar.field_Rb = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("waiting_for_x_to_start_game", false);
                if (var2 != null) {
                  ScrollableWidgetPane.field_Ob = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("game_options_changed", false);
                if (null != var2) {
                  GameOptionsAndLoadingMessages.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("players_x_of_y", false);
                if (null != var2) {
                  DiskArchiveRequest.field_I = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("message_lobby", false);
                if (var2 != null) {
                  ToggleButton.field_K = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("quickchat_lobby", false);
                if (null != var2) {
                  MatchResultsRequest.field_x = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("message_game", false);
                if (var2 != null) {
                  WeaveTextureFilter.field_D = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("message_team", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("quickchat_game", false);
                if (null != var2) {
                  LobbyTabAndPlayerListState.field_g = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("kick", false);
                if (null != var2) {
                  LevelSimulation.field_F = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("inviting_x", false);
                if (null != var2) {
                  SpriteArchiveAndClientClock.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("x_wants_to_join", false);
                if (var2 != null) {
                  StripedProgressWidget.field_N = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("accept", false);
                if (var2 != null) {
                  ImageProducerRasterBuffer.field_k = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("reject", false);
                if (var2 != null) {
                  LobbyPlayerRow.field_ac = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("invite", false);
                if (var2 != null) {
                  MeshProjectionAndLobbyResources.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("status_concluded", false);
                if (null != var2) {
                  QuickChatHelpPanel.field_Mb = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("status_spectate", false);
                if (var2 != null) {
                  ThreeSliceButtonStyle.field_C = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("status_playing", false);
                if (var2 != null) {
                  RotationQuaternion.field_h = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("status_join", false);
                if (var2 != null) {
                  LobbyAndChatMessages.field_e = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("status_private", false);
                if (null != var2) {
                  LinearRemapTextureFilter.field_B = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("status_full", false);
                if (var2 != null) {
                  MouseWheelInput.field_i = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("players_in_game", false);
                if (null != var2) {
                  ScrollableWidgetPane.field_Ib = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("you_are_invited_to_xs_game", false);
                if (null != var2) {
                  FaceNormal.field_e = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("asking_to_join_xs_game", false);
                if (var2 != null) {
                  FractalNoiseTextureFilter.field_I = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("who_can_join", false);
                if (var2 != null) {
                  LobbyAndLoginResources.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("you_can_join", false);
                if (var2 != null) {
                  TileTextureFilter.field_E = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("you_can_ask_to_join", false);
                if (null != var2) {
                  ServerReplyDispatcher.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("you_cannot_join_in_progress", false);
                if (var2 != null) {
                  NetworkArchiveRequest.field_E = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("you_can_spectate", false);
                if (var2 != null) {
                  SpectatorOverlayResources.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("you_can_not_spectate", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.field_e = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("spectate_xs_game", false);
                if (var2 != null) {
                  AccountServiceResult.field_g = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("hide_players_in_xs_game", false);
                if (var2 != null) {
                  PendingIntegerArrayRequest.field_s = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("show_players_in_xs_game", false);
                if (null != var2) {
                  PlayerContextMenuResources.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("connecting_to_friend_server_twoline", false);
                if (var2 != null) {
                  ChatMessage.field_r = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("loading", false);
                if (null != var2) {
                  StatefulWidgetRenderer.field_t = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("offline", false);
                if (null != var2) {
                  MonochromeImageRowCache.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("multiconst_invite_only", false);
                if (var2 != null) {
                  StatusMessageDialogSupport.field_x = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("multiconst_clan", false);
                if (var2 != null) {
                  DiskCacheWorker.field_k = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("multiconst_friends", false);
                if (var2 != null) {
                  QueuedPlayerSlot.field_q = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("multiconst_similar_rating", false);
                if (var2 != null) {
                  QuickChatParameterType.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("multiconst_open", false);
                if (null != var2) {
                  IntHashTable.field_g = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("no_options_available", false);
                if (null != var2) {
                  CachedArchiveSource.field_y = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("reportabuse", false);
                if (var2 != null) {
                  MultiplayerStatusMessages.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("presstabtochat", false);
                if (null != var2) {
                  TabbedWidgetPane.field_Nb = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("pressf10toquickchat", false);
                if (null != var2) {
                  EmailLocalPartValidation.field_v = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("dob_chatdisabled", false);
                if (null != var2) {
                  LocalizedGameText.field_k = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("dob_enterforchat", false);
                if (null != var2) {
                  TextureDrawingPrimitive.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("tab_hidechattemporarily", false);
                if (var2 != null) {
                  AccountCreationResultPanel.field_rb = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("esc_cancelprivatemessage", false);
                if (null != var2) {
                  IntrusiveDeque.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("esc_cancelthisline", false);
                if (null != var2) {
                  TextFieldStyle.field_x = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("privatequickchat_from_x", false);
                if (var2 != null) {
                  DateInputWidget.field_L = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("privatequickchat_to_x", false);
                if (null != var2) {
                  BoxBlurTextureFilter.field_B = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("privatechat_blankarea_explanation", false);
                if (null != var2) {
                  WhirlpoolHasher.field_g = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("publicchat_unavailable_ratedgame", false);
                if (null != var2) {
                  VerticalGradientTextureFilter.field_E = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("privatechat_friend_offline", false);
                if (null != var2) {
                  ShapeDrawingTextureFilter.field_E = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("privatechat_friend_notlisted", false);
                if (null != var2) {
                  RandomAccessCacheFile.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("chatviewscrolledup", false);
                if (null != var2) {
                  AgeValidator.field_l = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("thisisrunescapeclan", false);
                if (var2 != null) {
                  EmailLocalPartValidation.field_z = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("thisisrunescapeclan_notowner", false);
                if (var2 != null) {
                  WidgetAppearance.field_e = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("runescapeclan", false);
                if (null != var2) {
                  WavePatternTextureFilter.field_z = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rated_membersonly", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_membersonly", false);
                if (var2 != null) {
                  GameplayScreen.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_1moreratedgame", false);
                if (var2 != null) {
                  ColorGradientTextureFilter.field_D = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_moreratedgames", false);
                if (var2 != null) {
                  ColorImageRowCache.field_h = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_needrating", false);
                if (var2 != null) {
                  SpriteLookupAndChatRateLimit.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_unratedonly", false);
                if (null != var2) {
                  GameHelpAndAccountText.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_notunlocked", false);
                if (var2 != null) {
                  GameOptionUnlockResources.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_cannotbecombined1", false);
                if (null != var2) {
                  PacketDelayAndLobbyResources.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_cannotbecombined2", false);
                if (null != var2) {
                  WeightedCacheEntry.field_u = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_playernotmember", false);
                if (null != var2) {
                  SpriteTextureMeshRenderer.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_younotmember", false);
                if (var2 != null) {
                  PacketBuffer.field_r = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_playerneedsrating", false);
                if (null != var2) {
                  QuickChatCategoryDefinition.field_t = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_youneedrating", false);
                if (var2 != null) {
                  MeshMaterial.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_playerneedsratedgames", false);
                if (null != var2) {
                  QueuedPlayerSlot.field_p = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_youneedratedgames", false);
                if (null != var2) {
                  DelegatingCanvas.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_playerneeds1ratedgame", false);
                if (null != var2) {
                  UnderlinedLinkStyle.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_youneed1ratedgame", false);
                if (var2 != null) {
                  DualLinkNodeDeque.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_playerhasntunlocked", false);
                if (var2 != null) {
                  EmailLocalPartValidation.field_o = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_youhaventunlocked", false);
                if (var2 != null) {
                  ChatPanelSetup.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_trychanging1", false);
                if (null != var2) {
                  StatefulWidgetRenderer.field_u = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_trychanging2", false);
                if (null != var2) {
                  LobbyTabLayout.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_needchanging1", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_needchanging2", false);
                if (null != var2) {
                  LabeledWidgetContainer.field_G = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_mightchange", false);
                if (null != var2) {
                  DropTargetWidgetContainer.field_J = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_playersdontqualify", false);
                if (var2 != null) {
                  BoxBlurTextureFilter.field_y = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_playersdontqualify_selectgametab", false);
                if (null != var2) {
                  MeshRasterAndLobbyResources.field_e = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_unselectedoptions", false);
                if (var2 != null) {
                  MovingLevelTile.field_y = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_pleaseselectoption1", false);
                if (var2 != null) {
                  QueuedPlayerSlot.field_t = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_pleaseselectoption2", false);
                if (null != var2) {
                  NetworkArchiveRequest.field_H = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_badnumplayers", false);
                if (var2 != null) {
                  WeightedObjectCache.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_inviteplayers_or_trychanging1", false);
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_q = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_inviteplayers_or_trychanging2", false);
                if (null != var2) {
                  QuickChatAndAccountResources.field_e = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_novalidcombos", false);
                if (var2 != null) {
                  ValidationStatusWidget.field_X = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameopt_pleasetrychanging", false);
                if (var2 != null) {
                  LocalizedGameText.field_j = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("ra_title", false);
                if (var2 != null) {
                  BrickPatternTextureFilter.field_z = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("ra_mutethisplayer", false);
                if (var2 != null) {
                  ArchiveTextureSource.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("ra_suggestmute", false);
                if (var2 != null) {
                  BumpLightingTextureFilter.field_z = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("ra_intro", false);
                if (null != var2) {
                  WidgetWrapper.field_E = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("ra_intro_no_name", false);
                if (var2 != null) {
                  ModalDialogHost.field_H = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("ra_explanation", false);
                if (null != var2) {
                  RulesHelpResources.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rule_pillar_0", false);
                if (null != var2) {
                  AccountCreationSupport.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rule_0_0", false);
                if (var2 != null) {
                  BumpLightingTextureFilter.field_B = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rule_0_1", false);
                if (var2 != null) {
                  SocketConnector.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rule_0_2", false);
                if (var2 != null) {
                  TextLayout.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rule_0_3", false);
                if (null != var2) {
                  EmailFormatValidator.field_l = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rule_0_4", false);
                if (null != var2) {
                  IncomingPlayerInputBatch.field_x = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rule_0_5", false);
                if (null != var2) {
                  GamePanelPresentation.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                var2 = ArchiveNetworkClient.readLocalizedGameText("rule_pillar_1", false);
                if (null != var2) {
                  LobbyConnectionState.field_e = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rule_1_0", false);
                if (null != var2) {
                  FaceNormal.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rule_1_1", false);
                if (var2 != null) {
                  HighscoreAndChatSupport.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rule_1_2", false);
                if (var2 != null) {
                  PlayerInputBatch.field_p = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rule_1_3", false);
                if (var2 != null) {
                  DropTargetWidgetContainer.field_M = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rule_1_4", false);
                if (var2 != null) {
                  CurveTextureFilter.field_z = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rule_pillar_2", false);
                if (null != var2) {
                  DelayedIncomingPacket.field_o = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rule_2_0", false);
                if (null != var2) {
                  SoftwareMesh.field_j = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rule_2_1", false);
                if (null != var2) {
                  LabeledWidgetContainer.field_L = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rule_2_2", false);
                if (null != var2) {
                  VerticalScrollbar.field_Sb = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("createafreeaccount", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("cancel", false);
                if (null != var2) {
                  NineSliceFrame.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("pleaselogintoplay", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("pleaselogin", false);
                if (var2 != null) {
                  ReflectionCheckRequest.field_x = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("pleaselogin_member", false);
                if (null != var2) {
                  LoginPanel.field_I = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("invaliduserorpass", false);
                if (var2 != null) {
                  KaleidoscopeTextureFilter.field_y = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("pleasetryagain", false);
                if (var2 != null) {
                  LevelRenderer.field_m = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("pleasereenterpass", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("playfreeversion", false);
                if (var2 != null) {
                  InvertTextureFilter.field_z = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("reloadgame", false);
                if (var2 != null) {
                  HslAdjustmentTextureFilter.field_A = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("toserverlist", false);
                if (var2 != null) {
                  PlayerAvatarRenderer.field_o = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("tocustomersupport", false);
                if (null != var2) {
                  BumpLightingTextureFilter.field_H = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("changedisplayname", false);
                if (var2 != null) {
                  LeaderboardRequest.field_v = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("returntohomepage", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("justplay", false);
                if (var2 != null) {
                  PixelCacheSlot.field_o = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("justplay_excl", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("login", false);
                if (null != var2) {
                  DomainValidationStatus.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("goback", false);
                if (null != var2) {
                  ChatPanelAndBackButtonResources.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("otheroptions", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("proceed", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("connectingtoserver", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("pleasewait", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("logging_in", false);
                if (null != var2) {
                  LobbyAndLoginResources.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("reconnect", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("backtoerror", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("pleasecheckinternet", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("attemptingtoreconnect", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("connectionlost_reconnecting", false);
                if (null != var2) {
                  DomainValidationStatus.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("connectionlost_withreason", false);
                if (var2 != null) {
                  MatchResultsRequest.field_o = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("passwordverificationrequired", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("invalidpass", false);
                if (null != var2) {
                  ValidationStatusIcon.field_M = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("retry", false);
                if (null != var2) {
                  AccountTextValidationRequest.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("back", false);
                if (null != var2) {
                  CanvasInputAndMusicPatchSupport.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("exitfullscreenmode", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("quittowebsite", false);
                if (var2 != null) {
                  RegistrationAndRespawnUi.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("connectionrestored", false);
                if (var2 != null) {
                  TiledSpriteTextureFilter.field_H = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("warning_ifyouquit", false);
                if (null != var2) {
                  ChatPanelSetup.field_h = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("warning_ifyouquitorleavepage", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("resubscribe_withoutlosing_fs", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("resubscribe_withoutlosing", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("customersupport_withoutlosing_fs", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("customersupport_withoutlosing", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("js5help_withoutlosing_fs", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("js5help_withoutlosing", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("checkinternet_withoutlosing_fs", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("checkinternet_withoutlosing", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_intro", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_sameaccounttip_unnamed", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("dateofbirthprompt", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("fetchingcountrylist", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("countryprompt", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("countrylisterror", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("theonlypersonalquestions", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_submittingdata", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("check", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_pleasechooseausername", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_usernameblurb", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("checkingavailability", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("checking", false);
                if (null != var2) {
                  ValidationStatusIcon.field_L = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_namealreadytaken", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_sameaccounttip_named", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_nosuggestions", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_alternativelygoback", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_available", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_willnowshowtermsandconditions", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("fetchingterms", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("termserror", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_iagree", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_idisagree", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_pleasescrolldowntoaccept", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_linkaddress", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("openinpopupwindow", false);
                if (null != var2) {
                  ChatPanelSetup.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create", false);
                if (null != var2) {
                  DiskArchiveRequest.field_K = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_pleasechooseapassword", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_passwordblurb", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_nevergivepassword", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("creatingyouraccount", false);
                if (null != var2) {
                  DropTargetWidgetContainer.field_L = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_youmustaccept", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_passwordsdifferent", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_success", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("day", false);
                if (null != var2) {
                  MusicPatchEnvelope.field_m = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("month", false);
                if (var2 != null) {
                  ArchiveIndex.field_v = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("year", false);
                if (var2 != null) {
                  ArrayWidgetContainer.field_C = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("monthnames,0", false);
                if (var2 != null) {
                  StripePatternTextureFilter.field_F[0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("monthnames,1", false);
                if (var2 != null) {
                  StripePatternTextureFilter.field_F[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("monthnames,2", false);
                if (null != var2) {
                  StripePatternTextureFilter.field_F[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("monthnames,3", false);
                if (var2 != null) {
                  StripePatternTextureFilter.field_F[3] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("monthnames,4", false);
                if (var2 != null) {
                  StripePatternTextureFilter.field_F[4] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("monthnames,5", false);
                if (var2 != null) {
                  StripePatternTextureFilter.field_F[5] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("monthnames,6", false);
                if (var2 != null) {
                  StripePatternTextureFilter.field_F[6] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("monthnames,7", false);
                if (null != var2) {
                  StripePatternTextureFilter.field_F[7] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("monthnames,8", false);
                if (var2 != null) {
                  StripePatternTextureFilter.field_F[8] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("monthnames,9", false);
                if (var2 != null) {
                  StripePatternTextureFilter.field_F[9] = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("monthnames,10", false);
                if (var2 != null) {
                  StripePatternTextureFilter.field_F[10] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("monthnames,11", false);
                if (var2 != null) {
                  StripePatternTextureFilter.field_F[11] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_welcome", false);
                if (null != var2) {
                  TabbedWidgetPane.field_Jb = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_u13_welcome", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_createanaccount", false);
                if (null != var2) {
                  TextHotspotBounds.field_r = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_username", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_displayname", false);
                if (null != var2) {
                  GameShell.field_q = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_password", false);
                if (var2 != null) {
                  StartupLogoLightingResources.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_password_confirm", false);
                if (var2 != null) {
                  LobbyAndRasterUtilities.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_email", false);
                if (var2 != null) {
                  GameHelpAndAccountText.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_email_confirm", false);
                if (null != var2) {
                  GrowableIntArray.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_age", false);
                if (var2 != null) {
                  PauseMenuResources.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_u13_email", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_u13_email_confirm", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_dob", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_country", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_alternatives_header", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_alternatives_select", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_suggestions", false);
                if (var2 != null) {
                  RegistrationAndRespawnUi.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_more_suggestions", false);
                if (var2 != null) {
                  EllipseTexturePrimitive.field_p = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_select_alternative", false);
                if (null != var2) {
                  GameApplet.field_k = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_optin_news", false);
                if (var2 != null) {
                  FullscreenNoticeType.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_agreeterms", false);
                if (null != var2) {
                  GzipDecompressor.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_u13terms", false);
                if (null != var2) {
                  BlastDebrisModel.field_n = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("login_username_email", false);
                if (null != var2) {
                  FullscreenNoticeType.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("login_username", false);
                if (var2 != null) {
                  VerticalGradientTextureFilter.field_A = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("login_email", false);
                if (null != var2) {
                  FixedCapacityNodeCache.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("login_username_tooltip", false);
                if (null != var2) {
                  SpriteImageTextureFilter.field_A = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("login_password_tooltip", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("login_login_tooltip", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("login_create_tooltip", false);
                if (var2 != null) {
                  QuickChatAndAccountResources.field_h = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("login_justplay_tooltip", false);
                if (null != var2) {
                  ProceduralTextureGraph.field_z = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("login_back_tooltip", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("login_no_displayname", false);
                if (null != var2) {
                  CachedNoisePermutation.field_v = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_username_tooltip", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_username_hint", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_displayname_tooltip", false);
                if (null != var2) {
                  BlastDebrisBatch.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_displayname_hint", false);
                if (null != var2) {
                  LevelTile.field_m = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_password_tooltip", false);
                if (null != var2) {
                  AccountResponseAndPendingRequests.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_password_hint", false);
                if (var2 != null) {
                  QuickChatMenuBuilder.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_password_confirm_tooltip", false);
                if (var2 != null) {
                  ChatRankAndRasterSupport.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_email_tooltip", false);
                if (var2 != null) {
                  DualLinkNodeDeque.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_email_confirm_tooltip", false);
                if (null != var2) {
                  BirthDateValidator.field_i = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_age_tooltip", false);
                if (var2 != null) {
                  PacketBuffer.field_s = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_optin_news_tooltip", false);
                if (var2 != null) {
                  IntHashTable.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_u13_email_tooltip", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_u13_email_confirm_tooltip", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_dob_tooltip", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_country_tooltip", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_optin_tooltip", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_continue", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_username_unavailable", false);
                if (null != var2) {
                  IsaacCipher.field_g = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_username_available", false);
                if (var2 != null) {
                  MedalTimeAndNameStatus.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_alert_namelength", false);
                if (var2 != null) {
                  QuickChatPhraseArchive.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_alert_namechars", false);
                if (var2 != null) {
                  QuickChatCategoryDefinition.field_w = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_alert_nameleadingspace", false);
                if (null != var2) {
                  Bzip2State.field_p = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_alert_doublespace", false);
                if (var2 != null) {
                  LobbyAndChatMessages.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_alert_passchars", false);
                if (var2 != null) {
                  LeaderboardRequest.field_r = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_alert_passrepeated", false);
                if (var2 != null) {
                  NormalMapTextureFilter.field_C = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_alert_passlength", false);
                if (null != var2) {
                  IntrusiveDeque.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_alert_passcontainsname", false);
                if (var2 != null) {
                  CheckboxLabelStyle.field_m = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_alert_passcontainsemail", false);
                if (null != var2) {
                  ColorImageRowEntry.field_u = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_alert_passcontainsname_partial", false);
                if (null != var2) {
                  AlternateAccountNameLoginRequest.field_l = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_alert_checkname", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_alert_invalidemail", false);
                if (var2 != null) {
                  SecondaryNodeDeque.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_alert_email_unavailable", false);
                if (var2 != null) {
                  HighscoreSummaryRow.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_alert_invaliddate", false);
                if (null != var2) {
                  LobbyTabLayout.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_alert_invalidage", false);
                if (null != var2) {
                  ValidatedTextField.field_S = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_alert_yearrange", false);
                if (null != var2) {
                  GameOverlayResources.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_alert_mismatch", false);
                if (null != var2) {
                  MusicPatchEnvelope.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_passwordvalid", false);
                if (var2 != null) {
                  HighscoreSummaryRow.field_h = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_emailvalid", false);
                if (var2 != null) {
                  SpriteWidthsAndLobbySetup.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("create_account_success", false);
                if (null != var2) {
                  ByteStorage.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("invalid_name", false);
                if (null != var2) {
                  RotationQuaternion.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("cannot_add_yourself", false);
                if (var2 != null) {
                  Vertigo2.field_K = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unable_to_add_friend", false);
                if (null != var2) {
                  DisplayNameAndLobbySupport.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unable_to_add_ignore", false);
                if (null != var2) {
                  TickMarkSlider.field_J = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unable_to_delete_friend", false);
                if (null != var2) {
                  ConfirmedEmailAvailabilityValidator.field_o = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unable_to_delete_ignore", false);
                if (var2 != null) {
                  DiskCacheWorker.field_n = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("friendlistfull", false);
                if (var2 != null) {
                  SpriteImageTextureFilter.field_B = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("friendlistdupe", false);
                if (null != var2) {
                  LineTexturePrimitive.field_n = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("friendnotfound", false);
                if (var2 != null) {
                  LoginMethodPreference.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("ignorelistfull", false);
                if (null != var2) {
                  LoginDialogState.field_i = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("ignorelistdupe", false);
                if (null != var2) {
                  RasterBuffer.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("ignorenotfound", false);
                if (var2 != null) {
                  SoftwareMesh.field_R = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("removeignorefirst", false);
                if (var2 != null) {
                  ChatInputAndLoginNotice.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("removefriendfirst", false);
                if (null != var2) {
                  DiagonalWaveTextureFilter.field_C = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("enterfriend_add", false);
                if (null != var2) {
                  FlipTextureFilter.field_A = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("enterfriend_del", false);
                if (var2 != null) {
                  DisplayNameAndLobbySupport.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("enterignore_add", false);
                if (var2 != null) {
                  DualLinkNode.field_r = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("enterignore_del", false);
                if (null != var2) {
                  WeightedCacheEntry.field_y = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("text_removed_from_game", false);
                if (null != var2) {
                  AccountPacketAndNumericSupport.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("text_lobby_pleaselogin_free", false);
                if (var2 != null) {
                  HuffmanCodec.field_g = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("opengl", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("sse", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("purejava", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("waitingfor_graphics", false);
                if (var2 != null) {
                  BitAndTextureDimensions.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("waitingfor_models", false);
                if (null != var2) {
                  StandardContentDialog.field_ib = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("waitingfor_fonts", false);
                if (var2 != null) {
                  ByteArrayPoolSupport.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("waitingfor_soundeffects", false);
                if (null != var2) {
                  SpriteSheetDecoder.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("waitingfor_music", false);
                if (var2 != null) {
                  PlayerListAndMusicLoadingResources.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("waitingfor_instruments", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("waitingfor_levels", false);
                if (null != var2) {
                  ClampTextureFilter.field_E = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("waitingfor_extradata", false);
                if (var2 != null) {
                  DisplayNameSuggestionSupport.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("waitingfor_languages", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("waitingfor_textures", false);
                if (null != var2) {
                  AccountRequestState.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("waitingfor_animations", false);
                if (null != var2) {
                  SelectiveColorScaleTextureFilter.field_G = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("loading_graphics", false);
                if (null != var2) {
                  GameOptionsAndLoadingMessages.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("loading_models", false);
                if (null != var2) {
                  WavePatternTextureFilter.field_D = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("loading_fonts", false);
                if (var2 != null) {
                  RoomPlayerListAndSpriteSupport.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("loading_soundeffects", false);
                if (null != var2) {
                  DebouncedFieldValidator.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("loading_music", false);
                if (var2 != null) {
                  WeightedObjectCache.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("loading_instruments", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("loading_levels", false);
                if (var2 != null) {
                  LinearRemapTextureFilter.field_D = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("loading_extradata", false);
                if (null != var2) {
                  EmailFormatValidator.field_n = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("loading_languages", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("loading_textures", false);
                if (null != var2) {
                  LobbyStyleAndMessageResources.field_g = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("loading_animations", false);
                if (var2 != null) {
                  ContextMenuWidget.field_Vb = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unpacking_graphics", false);
                if (var2 != null) {
                  LineTexturePrimitive.field_p = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unpacking_models", false);
                if (var2 != null) {
                  FullscreenAndNameEntrySupport.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unpacking_soundeffects", false);
                if (var2 != null) {
                  AccountCreationResultPanel.field_sb = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unpacking_music", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unpacking_levels", false);
                if (var2 != null) {
                  RasterBuffer.field_g = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unpacking_languages", false);
                if (var2 != null) {
                  QueuedPlayerSlot.field_v = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unpacking_animations", false);
                if (null != var2) {
                  ByteStorage.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unpacking_toolkit", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("instructions", false);
                if (var2 != null) {
                  AccountCreationResultPanel.field_vb = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("tutorial", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("playtutorial", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("sound_colon", false);
                if (var2 != null) {
                  RichTextWidget.field_H = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("music_colon", false);
                if (var2 != null) {
                  FullscreenFocusCanvas.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("fullscreen", false);
                if (var2 != null) {
                  LobbyAndChatMessages.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("screensize", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("highscores", false);
                if (var2 != null) {
                  ClientException.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rankings", false);
                if (var2 != null) {
                  KaleidoscopeTextureFilter.field_A = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("achievements", false);
                if (null != var2) {
                  EllipsePrimitiveDecoder.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("achievementsthisgame", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("achievementsthissession", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("watchintroduction", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                var2 = ArchiveNetworkClient.readLocalizedGameText("quit", false);
                if (null != var2) {
                  GameOptionUnlockResources.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("login_createaccount", false);
                if (null != var2) {
                  ResizableModalDialog.field_Q = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("tohighscores", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("returntomainmenu", false);
                if (var2 != null) {
                  RichTextLayout.field_x = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("returntopausemenu", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("returntooptionsmenu_notpaused", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mainmenu", false);
                if (null != var2) {
                  ArchiveRequest.field_x = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("pausemenu", false);
                if (var2 != null) {
                  PauseMenuResources.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("optionsmenu_notpaused", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("menu", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("selectlevel", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("nextlevel", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("startgame", false);
                if (null != var2) {
                  AccountNameAndModeSupport.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("newgame", false);
                if (var2 != null) {
                  ColorGradientTextureFilter.field_C = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("resumegame", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("resumetutorial", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("skip", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("skiptutorial", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("skipending", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("restartlevel", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("endtest", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("endgame", false);
                if (var2 != null) {
                  QuickChatHelpPanel.field_Jb = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("endtutorial", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("ok", false);
                if (var2 != null) {
                  LinearRemapTextureFilter.field_y = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("on", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("off", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("previous", false);
                if (var2 != null) {
                  SelectiveColorScaleTextureFilter.field_y = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("prev", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("next", false);
                if (var2 != null) {
                  RasterStateSnapshot.field_p = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("graphics_colon", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("hotseatmultiplayer", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("entermultiplayerlobby", false);
                if (null != var2) {
                  MultiplayerLobbyState.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("singleplayergame", false);
                if (var2 != null) {
                  ByteStorage.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("returntogame", false);
                if (null != var2) {
                  MenuProjectionAndPointerState.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("endgameresign", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("offerdraw", false);
                if (null != var2) {
                  SocialListPane.field_Jb = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("canceldraw", false);
                if (null != var2) {
                  LabeledWidgetContainer.field_T = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("acceptdraw", false);
                if (null != var2) {
                  ConstantColorTextureFilter.field_I = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("resign", false);
                if (var2 != null) {
                  HashNoiseTextureFilter.field_B = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("returntolobby", false);
                if (null != var2) {
                  MeshRasterAndLobbyResources.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("cont", false);
                if (var2 != null) {
                  CampaignScoreSubmission.field_x = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("continue_spectating", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("messages", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("graphics_fastest", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("graphics_medium", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("graphics_best", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("graphics_directx", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("graphics_opengl", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("graphics_java", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("graphics_quality_high", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("graphics_quality_low", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("graphics_mode", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("graphics_quality", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mode", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("quality", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("keys", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("objective", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("currentobjective", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("pressescforpausemenu", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("pressescforpausemenuortoskiptutorial", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("pressescforoptionsmenu_doesntpause", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("pressescforoptionsmenu_doesntpause_short", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("powerups", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("latestlevel_suffix", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unreachedlevel_name", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unreachedlevel_cannotplayreason", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unreachedlevel_cannotplayreason_shorter", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unreachedworld_cannotplayreason", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("memberslevel_name", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("memberslevel_cannotplayreason", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("membersworld_cannotplayreason", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unreachedlevel_createtip", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unreachedlevel_createtip_line1", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unreachedlevel_createtip_line2", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("unreachedlevel_logintip", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("memberslevel_logintip", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("displayname_none", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("levelxofy1", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("levelxofy2", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("levelxofy", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("ingame_level", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mouseoveranicon", false);
                if (var2 != null) {
                  ProgressMessageDialog.field_hb = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("notyetachieved", false);
                if (null != var2) {
                  UiPanel.field_Z = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("achieved", false);
                if (null != var2) {
                  AchievementLabelsAndKeyboardState.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("orbpoints", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("orbcoins", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("orbpoints_colon", false);
                if (var2 != null) {
                  EllipseTexturePrimitive.field_j = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("orbcoins_colon", false);
                if (null != var2) {
                  HighscoreSummaryRow.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("achieved_colon_description", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("secretachievement", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("no_highscores", false);
                if (var2 != null) {
                  SavedLoginMethod.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("hs_name", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("hs_level", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("hs_fromlevel", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("hs_tolevel", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("hs_score", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("hs_end", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("ingame_score", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("score_colon", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_leavegame", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_offerrematch", false);
                if (var2 != null) {
                  IndexedSpriteState.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_offerrematch_unrated", false);
                if (var2 != null) {
                  StrongCacheEntry.field_H = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_acceptrematch", false);
                if (var2 != null) {
                  GameTextAndContactActions.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_acceptrematch_unrated", false);
                if (null != var2) {
                  LevelSimulation.field_H = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_cancelrematch", false);
                if (var2 != null) {
                  BlastDebrisBatch.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_cancelrematch_unrated", false);
                if (null != var2) {
                  BlastDebrisModel.field_p = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_rematchnewgame", false);
                if (null != var2) {
                  MandelbrotTextureFilter.field_A = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_rematchnewgame_unrated", false);
                if (null != var2) {
                  GameShell.field_B = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_x_wantstodraw", false);
                if (null != var2) {
                  LobbyAndChatMessages.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_x_offersrematch", false);
                if (var2 != null) {
                  LobbyAndLoginResources.field_e = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_x_offersrematch_unrated", false);
                if (null != var2) {
                  GameOptionsAndLoadingMessages.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_youofferrematch", false);
                if (var2 != null) {
                  LinearRemapTextureFilter.field_A = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_youofferrematch_unrated", false);
                if (var2 != null) {
                  RegistrationAgreementPane.field_H = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                if (param0 != 0) {
                  PasswordValidator.loadSharedInterfaceText(6, (Archive) null);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_youofferdraw", false);
                if (null != var2) {
                  EllipsePrimitiveDecoder.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_youresigned", false);
                if (null != var2) {
                  ResignationAndConnectionState.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_youresigned_rematch", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_x_hasresignedandleft", false);
                if (var2 != null) {
                  GameShell.field_m = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_x_hasresigned_rematch", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_x_hasresigned", false);
                if (null != var2) {
                  LobbyLayoutAndPacketState.field_e = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_x_hasleft", false);
                if (null != var2) {
                  ColorImageRowEntry.field_p = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_x_haswon", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_youhavewon", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_gamedrawn", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_timeremaining", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_x_turn", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_yourturn", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("gameover", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_hidechat", false);
                if (var2 != null) {
                  BrickPatternTextureFilter.field_D = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_showchat_nounread", false);
                if (null != var2) {
                  LevelSelectionList.field_q = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_showchat_unread1", false);
                if (var2 != null) {
                  ChatPanelTransitionState.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mp_showchat_unread2", false);
                if (null != var2) {
                  RadialSelectorWidget.field_P = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("click_to_quickchat", false);
                if (null != var2) {
                  MeshRasterAndLobbyResources.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("autorespond", false);
                if (var2 != null) {
                  DomainValidationStatus.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("quickchat_help", false);
                if (var2 != null) {
                  ValidatedTextField.field_W = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("quickchat_help_title", false);
                if (null != var2) {
                  DropTargetWidgetContainer.field_N = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("quickchat_shortcut_help,0", false);
                if (var2 != null) {
                  ModalDialogHost.field_M[0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("quickchat_shortcut_help,1", false);
                if (var2 != null) {
                  ModalDialogHost.field_M[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("quickchat_shortcut_help,2", false);
                if (var2 != null) {
                  ModalDialogHost.field_M[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("quickchat_shortcut_help,3", false);
                if (null != var2) {
                  ModalDialogHost.field_M[3] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("quickchat_shortcut_help,4", false);
                if (var2 != null) {
                  ModalDialogHost.field_M[4] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("quickchat_shortcut_help,5", false);
                if (null != var2) {
                  ModalDialogHost.field_M[5] = ChatHistoryAndClientUi.decodeCp1252Bytes(ArchiveNetworkClient.bitwiseXor(param0, 0), var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("quickchat_shortcut_keys,0", false);
                if (var2 != null) {
                  RectangleTexturePrimitive.field_k[0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("quickchat_shortcut_keys,1", false);
                if (null != var2) {
                  RectangleTexturePrimitive.field_k[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(ArchiveNetworkClient.bitwiseXor(param0, 0), var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("quickchat_shortcut_keys,2", false);
                if (null != var2) {
                  RectangleTexturePrimitive.field_k[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("quickchat_shortcut_keys,3", false);
                if (null != var2) {
                  RectangleTexturePrimitive.field_k[3] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("quickchat_shortcut_keys,4", false);
                if (var2 != null) {
                  RectangleTexturePrimitive.field_k[4] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("quickchat_shortcut_keys,5", false);
                if (var2 != null) {
                  RectangleTexturePrimitive.field_k[5] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("keychar_the_character_under_questionmark", false);
                if (var2 != null) {
                  LoginCredentialRequest.field_c = ColorImageRowEntry.decodeCp1252Byte(var2[0], -115);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rating_noratings", false);
                if (null != var2) {
                  LobbyRosterAndAchievementLabels.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rating_rating", false);
                if (null != var2) {
                  SavedLoginMethod.field_e = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rating_played", false);
                if (var2 != null) {
                  IntrusiveNodeHashTable.field_h = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rating_won", false);
                if (null != var2) {
                  StrongCacheEntry.field_D = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rating_lost", false);
                if (var2 != null) {
                  ServerReplyDispatcher.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rating_drawn", false);
                if (null != var2) {
                  YawTransformConfiguration.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("benefits_fullscreen", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("benefits_noadverts", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("benefits_price", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("members_expansion_benefits,0", false);
                if (var2 != null) {
                  DiskArchiveRequest.field_J[0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("members_expansion_benefits,1", false);
                if (null != var2) {
                  DiskArchiveRequest.field_J[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(ArchiveNetworkClient.bitwiseXor(param0, 0), var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("members_expansion_benefits,2", false);
                if (var2 != null) {
                  DiskArchiveRequest.field_J[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("members_expansion_price_top", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("members_expansion_price_bottom", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("reconnect_lost_seq,0", false);
                if (null != var2) {
                  ArchiveIndex.field_n[0] = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("reconnect_lost_seq,1", false);
                if (var2 != null) {
                  ArchiveIndex.field_n[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("reconnect_lost_seq,2", false);
                if (var2 != null) {
                  ArchiveIndex.field_n[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(ArchiveNetworkClient.bitwiseXor(param0, 0), var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("reconnect_lost_seq,3", false);
                if (var2 != null) {
                  ArchiveIndex.field_n[3] = ChatHistoryAndClientUi.decodeCp1252Bytes(ArchiveNetworkClient.bitwiseXor(param0, 0), var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("reconnect_lost", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("reconnect_restored", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("reconnect_please_check", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("reconnect_wait", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("reconnect_retry", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("reconnect_resume", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("reconnect_or", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("reconnect_exitfs", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("reconnect_exitfs_quit", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("reconnect_quit", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("reconnect_check_fs", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("reconnect_check_nonfs", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("fs_accept_beforeaccept", false);
                if (var2 != null) {
                  LevelRenderer.field_e = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("fs_button_accept", false);
                if (var2 != null) {
                  LobbyLayoutAndPacketState.field_d = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("fs_accept_afteraccept", false);
                if (var2 != null) {
                  HorizontalGradientTextureFilter.field_E = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("fs_button_cancel", false);
                if (var2 != null) {
                  RasterTextOverlay.field_i = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("fs_accept_aftercancel", false);
                if (var2 != null) {
                  CellularNoiseTextureFilter.field_K = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("fs_accept_countdown_sing", false);
                if (var2 != null) {
                  NineSliceRenderer.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("fs_accept_countdown_pl", false);
                if (null != var2) {
                  TextLayout.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("fs_nonmember", false);
                if (null != var2) {
                  RectangleTexturePrimitive.field_o = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("fs_button_close", false);
                if (var2 != null) {
                  ValidationStatusIcon.field_N = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("fs_button_members", false);
                if (var2 != null) {
                  CellularNoiseTextureFilter.field_M = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("fs_unavailable", false);
                if (null != var2) {
                  ArchiveNetworkClient.field_p = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("fs_unavailable_try_signed_applet", false);
                if (null != var2) {
                  NumericDateInputWidget.field_U = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("fs_focus", false);
                if (var2 != null) {
                  LobbyConnectionState.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("fs_focus_or_resolution", false);
                if (var2 != null) {
                  RasterBuffer.field_c = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("fs_timeout", false);
                if (null != var2) {
                  VerticalGradientTextureFilter.field_D = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("fs_button_tryagain", false);
                if (null != var2) {
                  RetryAndFullscreenState.field_n = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("graphics_ui_fs_countdown", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mb_caption_title", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mb_including_gamename", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mb_full_access_1", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mb_full_access_2", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mb_achievement_count_1", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mb_achievement_count_2", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mb_exclusive_1", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mb_exclusive_2", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("me_extra_benefits", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("hs_friend_tip", false);
                if (var2 != null) {
                  GameplayScreen.field_O = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("hs_friend_tip_multi", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("hs_mode_name,0", false);
                if (var2 != null) {
                  NormalMapTextureFilter.field_G[0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("hs_mode_name,1", false);
                if (null != var2) {
                  NormalMapTextureFilter.field_G[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("hs_mode_name,2", false);
                if (null != var2) {
                  NormalMapTextureFilter.field_G[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rating_mode_name,0", false);
                if (null != var2) {
                  BirthDateValidator.field_n[0] = ChatHistoryAndClientUi.decodeCp1252Bytes(ArchiveNetworkClient.bitwiseXor(param0, 0), var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rating_mode_name,1", false);
                if (var2 != null) {
                  BirthDateValidator.field_n[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rating_mode_long_name,0", false);
                if (null != var2) {
                  TextLineMetrics.field_e[0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("rating_mode_long_name,1", false);
                if (var2 != null) {
                  TextLineMetrics.field_e[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("graphics_config_fixed_size", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("graphics_config_resizable", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("graphics_config_fullscreen", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 ^ 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("graphics_config_done", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("graphics_config_apply", false);
                if (null != var2) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("graphics_config_title", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("graphics_config_instruction", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("graphics_config_need_memory", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("pleasewait_dotdotdot", false);
                if (var2 != null) {
                  PlayerContextMenu.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("serviceunavailable", false);
                if (null != var2) {
                  ModalDialogHost.field_G = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("createtouse", false);
                if (null != var2) {
                  BitmapFontAndDateSupport.field_b = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("achievementsoffline", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("warning", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("DEFAULT_PLAYER_NAME", false);
                if (null != var2) {
                  ByteStorage.field_a = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin1", false);
                if (null != var2) {
                  IntrusiveNodeHashTable.field_f = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin2,1", false);
                if (null != var2) {
                  GrayscaleAverageTextureFilter.field_y[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin2,2", false);
                if (null != var2) {
                  GrayscaleAverageTextureFilter.field_y[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(ArchiveNetworkClient.bitwiseXor(param0, 0), var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin2,3", false);
                if (var2 != null) {
                  GrayscaleAverageTextureFilter.field_y[3] = ChatHistoryAndClientUi.decodeCp1252Bytes(ArchiveNetworkClient.bitwiseXor(param0, 0), var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin2,4", false);
                if (var2 != null) {
                  GrayscaleAverageTextureFilter.field_y[4] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin2,5", false);
                if (null != var2) {
                  GrayscaleAverageTextureFilter.field_y[5] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin2,6", false);
                if (var2 != null) {
                  GrayscaleAverageTextureFilter.field_y[6] = ChatHistoryAndClientUi.decodeCp1252Bytes(ArchiveNetworkClient.bitwiseXor(param0, 0), var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin2,7", false);
                if (null != var2) {
                  GrayscaleAverageTextureFilter.field_y[7] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin3,1", false);
                if (null != var2) {
                  FixedPointTrigAndRasterSupport.field_d[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin3,2", false);
                if (null != var2) {
                  FixedPointTrigAndRasterSupport.field_d[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin3,3", false);
                if (var2 != null) {
                  FixedPointTrigAndRasterSupport.field_d[3] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin3,4", false);
                if (null != var2) {
                  FixedPointTrigAndRasterSupport.field_d[4] = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin3,5", false);
                if (null != var2) {
                  FixedPointTrigAndRasterSupport.field_d[5] = ChatHistoryAndClientUi.decodeCp1252Bytes(ArchiveNetworkClient.bitwiseXor(param0, 0), var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin3,6", false);
                if (var2 != null) {
                  FixedPointTrigAndRasterSupport.field_d[6] = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin3,7", false);
                if (null != var2) {
                  FixedPointTrigAndRasterSupport.field_d[7] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("discard", false);
                if (var2 != null) {
                  AccountRegistrationPanel.field_K = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin4,1", false);
                if (var2 != null) {
                  EmailLocalPartValidation.field_t[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin4,2", false);
                if (var2 != null) {
                  EmailLocalPartValidation.field_t[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin4,3", false);
                if (null != var2) {
                  EmailLocalPartValidation.field_t[3] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
            }
            void loadLoginPromptsAndSubscriptionText() throws java.lang.RuntimeException {
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin4,4", false);
                if (null != var2) {
                  EmailLocalPartValidation.field_t[4] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin4,5", false);
                if (var2 != null) {
                  EmailLocalPartValidation.field_t[5] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin4,6", false);
                if (null != var2) {
                  EmailLocalPartValidation.field_t[6] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin4,7", false);
                if (null != var2) {
                  EmailLocalPartValidation.field_t[7] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin_notloggedin", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin_alternate,1", false);
                if (null != var2) {
                  AccountCreationSupport.field_f[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin_alternate,2", false);
                if (null != var2) {
                  AccountCreationSupport.field_f[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin_alternate,3", false);
                if (var2 != null) {
                  AccountCreationSupport.field_f[3] = ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin_alternate,4", false);
                if (var2 != null) {
                  AccountCreationSupport.field_f[4] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin_alternate,5", false);
                if (var2 != null) {
                  AccountCreationSupport.field_f[5] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin_alternate,6", false);
                if (var2 != null) {
                  AccountCreationSupport.field_f[6] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("mustlogin_alternate,7", false);
                if (null != var2) {
                  AccountCreationSupport.field_f[7] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("subscription_cost_monthly,0", false);
                if (var2 != null) {
                  RasterStateSnapshot.field_t[0] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("subscription_cost_monthly,1", false);
                if (null != var2) {
                  RasterStateSnapshot.field_t[1] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("subscription_cost_monthly,2", false);
                if (var2 != null) {
                  RasterStateSnapshot.field_t[2] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("subscription_cost_monthly,3", false);
                if (var2 != null) {
                  RasterStateSnapshot.field_t[3] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("subscription_cost_monthly,4", false);
                if (null != var2) {
                  RasterStateSnapshot.field_t[4] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("subscription_cost_monthly,5", false);
                if (var2 != null) {
                  RasterStateSnapshot.field_t[5] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("subscription_cost_monthly,6", false);
                if (var2 != null) {
                  RasterStateSnapshot.field_t[6] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("subscription_cost_monthly,7", false);
                if (null != var2) {
                  RasterStateSnapshot.field_t[7] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("subscription_cost_monthly,8", false);
                if (null != var2) {
                  RasterStateSnapshot.field_t[8] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("subscription_cost_monthly,9", false);
                if (var2 != null) {
                  RasterStateSnapshot.field_t[9] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("subscription_cost_monthly,10", false);
                if (null != var2) {
                  RasterStateSnapshot.field_t[10] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("subscription_cost_monthly,11", false);
                if (null != var2) {
                  RasterStateSnapshot.field_t[11] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("subscription_cost_monthly,12", false);
                if (var2 != null) {
                  RasterStateSnapshot.field_t[12] = ChatHistoryAndClientUi.decodeCp1252Bytes(0, var2);
                }
                var2 = ArchiveNetworkClient.readLocalizedGameText("sentence_separator", false);
                if (var2 != null) {
                  ChatHistoryAndClientUi.decodeCp1252Bytes(param0 + 0, var2);
                }
                GrowableIntArray.field_a = null;
            }
            void run() {
                var3 = Vertigo2.field_L ? 1 : 0;
                try {
                  loadLoginLobbyAndChatText();
                  if (finished) return;
                  loadAccountFormsAndLoadingText();
                  if (finished) return;
                  loadMatchDisplayAndMembershipText();
                  if (finished) return;
                  loadLoginPromptsAndSubscriptionText();
                  if (finished) return;
                } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var2_ref = decompiledCaughtException;
                  stackIn_2643_0 = (RuntimeException) (var2_ref);
                  stackIn_2643_1 = new StringBuilder().append("wc.D(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_2644_2 = "null";
                  } else {
                    stackIn_2644_2 = "{...}";
                  }
                  throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_2643_0), ((StringBuilder) (Object) stackIn_2643_1).append(stackIn_2644_2).append(')').toString());
                }
                if (var3 != 0) {
                  var4 = GameApplet.field_a;
                  var4++;
                  GameApplet.field_a = var4;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    PasswordValidator(EditableTextField param0, EditableTextField param1, EditableTextField param2) {
        super(param0);
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_p = param1;
          this.field_l = param2;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("wc.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param2 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    private final boolean containsEmailComponent(String param0, byte param1) {
        String var3 = null;
        RuntimeException var3_ref = null;
        String var4 = null;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5 = 0;
        String var6 = null;
        String var7 = null;
        try {
          if (param1 != -67) {
            field_m = (UiPanel) null;
          }
          var3 = this.field_l.text.toLowerCase();
          var4 = param0.toLowerCase();
          if (var3.length() > 0 &&
            var4.length() > 0) {
            var5 = var3.lastIndexOf("@");
            if (var5 >= 0 &&
              var5 < (var3.length() - 1)) {
              var6 = var3.substring(0, var5);
              var7 = var3.substring(var5 + 1);
              if (var4.indexOf(var6) >= 0) {
                return true;
              }
              if (var4.indexOf(var7) >= 0) {
                return true;
              }
            }
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_26_0 = var3_ref;
          stackIn_26_1 = new StringBuilder().append("wc.G(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_q = new int[5];
    }
}
