/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class FrameTimer {
    static int field_d;
    static String field_a;
    static int field_c;
    static LobbyWidget field_b;
    static int field_e;
    static int field_f;

    final static boolean isAllowedAccountNameCharacter(char param0, byte param1) {
        char[] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        char stackIn_13_0 = 0;
        int stackIn_21_0 = 0;
        int stackIn_21_1 = 0;
        int stackIn_32_0 = 0;
        RuntimeException decompiledCaughtException = null;
        char stackOut_12_0;
        int var4Lifetime1;
        int stackIn_21_0Lifetime1;
        int stackIn_21_1Lifetime1;
        int var4Lifetime2;
        var5 = Chess.field_G;
        try {
          if (Character.isISOControl(param0)) {
            return false;
          }
          if (param1 > -65) {
            FrameTimer.loadSharedInterfaceText((ResourceArchive) null, 71);
          }
          if (AccountAndClientServiceSupport.isAsciiLetterOrDigit(0, param0)) {
            return true;
          }
          var2 = MidiNoteMask.field_l;
          var3 = 0;
          scanLoop1: while (true) {
            boolean decompiledFrameRemainder0 = true;
            boolean decompiledFrameCompleted0 = true;
            if (var3 < var2.length) {
              var4 = var2[var3];
              stackOut_12_0 = param0;
              stackIn_21_0 = stackOut_12_0;
              stackIn_13_0 = stackOut_12_0;
              stackIn_21_1 = var4;
              if (var5 != 0) {
                if (stackIn_21_0 < stackIn_21_1) {
                  var4Lifetime2 = var2[var3];
                  stackIn_32_0 = ~var4Lifetime2;
                  break scanLoop1;
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                if (stackIn_13_0 == stackIn_21_1) {
                  return true;
                }
                var3++;
                continue;
              }
            }
            if (decompiledFrameRemainder0) {
              var2 = MidiPcmStream.field_I;
              var3 = 0;
              while (true) {
                stackIn_21_0Lifetime1 = var3;
                stackIn_21_1Lifetime1 = var2.length;
                if (stackIn_21_0Lifetime1 >= stackIn_21_1Lifetime1) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                var4Lifetime1 = var2[var3];
                stackIn_32_0 = ~var4Lifetime1;
                if (var5 != 0) {
                  break scanLoop1;
                }
                if (stackIn_32_0 == ~param0) {
                  break;
                }
                var3++;
              }
              if (decompiledFrameCompleted0) {
                return true;
              }
            }
            stackIn_32_0 = 0;
            break;
          }
          return stackIn_32_0 != 0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var2_ref), "gm.I(" + param0 + ',' + param1 + ')');
        }
    }

    abstract int advanceTicks(long param0, int param1);

    abstract long getDelayMillis(byte param0);

    final static void loadSharedInterfaceText(ResourceArchive param0, int param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2592_0;
            StringBuilder stackIn_2592_1;
            String stackIn_2593_2;
            boolean stackIn_2601_0;
            RuntimeException decompiledCaughtException;
            byte[] var2;
            RuntimeException var2_ref;
            int var3;
            ResourceArchive param0;
            int param1;
            boolean finished;
            ClientTextLoader(ResourceArchive initialParam0, int initialParam1) {
                this.param0 = initialParam0;
                this.param1 = initialParam1;
                this.stackIn_2592_0 = null;
                this.stackIn_2592_1 = null;
                this.stackIn_2593_2 = null;
                this.stackIn_2601_0 = false;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                LobbyAssetsAndRequests.field_c = param0;
                var2 = ChessReplayButton.readNamedGameTextBytes("loginm3", -121);
                if (var2 != null) {
                  MultiMarkerSliderWidget.field_Q = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("loginm2", -89);
                if (null != var2) {
                  QuickChatParameterAndSpriteSupport.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("loginm1", -103);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("idlemessage20min", -108);
                if (null != var2) {
                  SoundCache.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("error_js5crc", -98);
                if (var2 != null) {
                  ArchiveErrorAndLobbyText.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("error_js5io", -102);
                if (var2 != null) {
                  InteractiveWidget.field_F = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("error_js5connect_full", -100);
                if (null != var2) {
                  SpriteDecodeAndDisplaySupport.field_h = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("error_js5connect", -94);
                if (null != var2) {
                  ChatColorAndFrameSupport.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("login_gameupdated", -90);
                if (var2 != null) {
                  AccountUiAndPackedDataSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_unable", -103);
                if (null != var2) {
                  AccountUiAndPackedDataSupport.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_ineligible", -109);
                if (null != var2) {
                  StatefulWidgetRenderer.field_z = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("usernameprompt", -84);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("passwordprompt", -92);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("andagainprompt", -101);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("ticketing_read", -75);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("ticketing_ignore", -87);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("ticketing_oneunread", -85);
                if (var2 != null) {
                  ResizableModalDialog.field_T = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("ticketing_xunread", -115);
                if (var2 != null) {
                  ChatAndFontSupport.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("ticketing_gotowebsite", -81);
                if (null != var2) {
                  IterableNodeHashTable.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("ticketing_waitingformessages", -128);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_chat_on", -98);
                if (var2 != null) {
                  ModalDialogHost.field_Q = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_chat_friends", -105);
                if (var2 != null) {
                  ViewportSizingController.field_g = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_chat_off", -91);
                if (null != var2) {
                  GuestPlayConfirmationForm.field_K = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_chat_lobby", -117);
                if (var2 != null) {
                  DirectByteStorage.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_chat_public", -111);
                if (var2 != null) {
                  FullscreenNoticeType.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_chat_ignore", -108);
                if (var2 != null) {
                  IsaacCipher.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_chat_tips", -118);
                if (null != var2) {
                  ChessMenuAndNotationSupport.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_chat_game", -110);
                if (var2 != null) {
                  ChatTextAndNavigationSupport.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_chat_private", -112);
                if (var2 != null) {
                  FullscreenFocusCanvas.field_k = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_x_entered_game", -112);
                if (null != var2) {
                  ProgressDialog.field_eb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_x_joined_your_game", -84);
                if (null != var2) {
                  GuestPlayConfirmationForm.field_S = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_x_entered_other_game", -85);
                if (null != var2) {
                  PlayerReportPacketSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_x_left_lobby", -111);
                if (var2 != null) {
                  IterableNodeHashTable.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_x_lost_con", -118);
                if (var2 != null) {
                  MusicPatchEnvelope.field_h = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_x_cannot_join_full", -80);
                if (null != var2) {
                  TextFieldFrameRenderer.field_y = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_x_cannot_join_inprogress", -119);
                if (var2 != null) {
                  NumericDateInputWidget.field_V = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_x_declined_invite", -124);
                if (null != var2) {
                  LoginBootstrapSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_x_withdrew_request", -124);
                if (var2 != null) {
                  TypeZeroEncodedNameCredentials.field_o = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_x_removed", -104);
                if (null != var2) {
                  LobbyCheckbox.field_Lb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_x_dropped_out", -113);
                if (null != var2) {
                  ModelResourceBase.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_entered_other_game", -86);
                if (var2 != null) {
                  ProgressReplyAndPointerSupport.field_o = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_game_is_full", -90);
                if (null != var2) {
                  PasswordFieldRenderer.field_L = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_game_has_started", -94);
                if (var2 != null) {
                  ChessMenuAndNotationSupport.field_g = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_you_declined_invite", -75);
                if (var2 != null) {
                  AlphaWidgetContainer.field_P = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_invite_withdrawn", -122);
                if (null != var2) {
                  DequeWidgetContainer.field_F = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_request_declined", -115);
                if (null != var2) {
                  QuickChatPhraseDefinition.field_q = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_request_withdrawn", -119);
                if (var2 != null) {
                  PasswordFieldRenderer.field_N = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_all_players_have_left", -86);
                if (var2 != null) {
                  BufferedSocket.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_lobby_name", -122);
                if (var2 != null) {
                  LobbyWidgetNode.field_s = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_lobby_rating", -82);
                if (var2 != null) {
                  IntrusiveDeque.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_lobby_friend_add", -120);
                if (var2 != null) {
                  ActiveMusicStream.field_l = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_lobby_friend_rm", -100);
                if (null != var2) {
                  AchievementNotification.field_m = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_lobby_name_add", -126);
                if (var2 != null) {
                  LobbyTabbedPanel.field_Lb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_lobby_name_rm", -107);
                if (null != var2) {
                  KeyboardInputHandler.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_lobby_location", -89);
                if (var2 != null) {
                  DefaultWidgetThemeSupport.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_gamelist_all_games", -122);
                if (null != var2) {
                  LogoMeshData.field_M = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_gamelist_status", -95);
                if (var2 != null) {
                  ByteArrayPoolSupport.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_gamelist_owner", -87);
                if (null != var2) {
                  ChessScreenTransitionSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_gamelist_players", -111);
                if (var2 != null) {
                  IntrusiveDequeIterator.field_h = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_gamelist_avg_rating", -101);
                if (null != var2) {
                  ProgressReplyAndPointerSupport.field_l = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_gamelist_options", -98);
                if (var2 != null) {
                  LobbyOutputAndQuickChatSupport.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_gamelist_elapsed_time", -86);
                if (var2 != null) {
                  RegistrationAgreementPane.field_R = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_play_rated", -93);
                if (var2 != null) {
                  ClientContextException.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_create_unrated", -117);
                if (var2 != null) {
                  AudioAndLogoMaterialSupport.field_f = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_options", -119);
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_r = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_options_whocanjoin", -119);
                if (var2 != null) {
                  Bzip2State.field_w = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_options_players", -88);
                if (var2 != null) {
                  DisplayMode.field_h = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_options_dontmind", -91);
                if (null != var2) {
                  WhirlpoolHasher.field_k = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_options_allow_spectate", -128);
                if (var2 != null) {
                  DebouncedFieldValidator.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_options_ratedgametype", -105);
                if (null != var2) {
                  AudioAndLogoMaterialSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("yes", -95);
                if (null != var2) {
                  LobbyAndAccountResources.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("no", -105);
                if (null != var2) {
                  HighscoreQuery.field_l = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_invite_players", -96);
                if (var2 != null) {
                  AccountNameAvailabilityValidator.field_v = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("close", -92);
                if (var2 != null) {
                  ChatAndSpriteState.field_f = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("add_x_to_friends", -122);
                if (null != var2) {
                  AccountReplyFraming.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("add_x_to_ignore", -102);
                if (var2 != null) {
                  LobbyInterfaceSupport.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rm_x_from_friends", -128);
                if (null != var2) {
                  ChessMatchSession.field_h = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rm_x_from_ignore", -99);
                if (var2 != null) {
                  ConnectionStageAndAccountUiSupport.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("send_pm_to_x", -122);
                if (var2 != null) {
                  AudioVolumeAndLobbyText.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("send_qc_to_x", -85);
                if (var2 != null) {
                  CheckboxWidgetRenderer.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("send_pm", -79);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("invite_accept_xs_game", -102);
                if (var2 != null) {
                  MarkerSliderRenderer.field_p = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("invite_decline_xs_game", -88);
                if (var2 != null) {
                  NanoFrameTimer.field_p = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("join_xs_game", -111);
                if (null != var2) {
                  ArchiveIndex.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("join_request_xs_game", -84);
                if (null != var2) {
                  ToggleCheckboxWidget.field_O = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("join_withdraw_request_xs_game", -76);
                if (var2 != null) {
                  LobbySessionSupport.field_g = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_gameopt_kick_x_from_this_game", -96);
                if (var2 != null) {
                  LobbyContactSupport.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_gameopt_withdraw_invite_to_x", -82);
                if (null != var2) {
                  AccountAndArchiveBootstrapSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_gameopt_accept_x_into_game", -96);
                if (null != var2) {
                  TextLayout.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_gameopt_reject_x_from_game", -91);
                if (null != var2) {
                  QuickChatHelpOverlay.field_Fb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_gameopt_invite_x_to_game", -114);
                if (var2 != null) {
                  LobbyMenuAndLeaderboardState.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("report_x_for_abuse", -108);
                if (var2 != null) {
                  LobbyActionAndArchiveSupport.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unable_to_send_message_password_a", -89);
                if (null != var2) {
                  ChessMatchState.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unable_to_send_message_password_b", -82);
                if (var2 != null) {
                  ContactNamePrompt.field_Eb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_chat_lobby_show_all", -74);
                if (var2 != null) {
                  ClientContextException.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_chat_lobby_friends_only", -113);
                if (null != var2) {
                  MusicPatchEnvelope.field_m = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_chat_lobby_friends", -75);
                if (var2 != null) {
                  AccountAndLobbyOverlaySupport.field_f = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_chat_lobby_hide", -84);
                if (var2 != null) {
                  ArchiveProvider.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_chat_game_show_all", -127);
                if (null != var2) {
                  QuickChatCacheSupport.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_chat_game_friends_only", -105);
                if (var2 != null) {
                  BitPacketBuffer.field_v = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_chat_game_friends", -95);
                if (null != var2) {
                  ProxySocketConnector.field_l = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_chat_game_hide", -122);
                if (var2 != null) {
                  ChessMatchSession.field_i = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_chat_pm_show_all", -121);
                if (null != var2) {
                  ClientErrorAndIgnoreListSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_chat_pm_friends_only", -109);
                if (null != var2) {
                  LoginPanel.field_X = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_chat_pm_friends", -86);
                if (null != var2) {
                  AccountAndContactSupport.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mu_chat_invisible_and_silent_mode", -119);
                if (var2 != null) {
                  FullscreenAndMenuSupport.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("you_have_been_removed_from_xs_game", -108);
                if (null != var2) {
                  LobbyOutputAndQuickChatSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("your_rating_is_x", -117);
                if (null != var2) {
                  PendingLobbyRequest.field_m = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("you_are_on_x_server", -78);
                if (null != var2) {
                  ModelResourceBase.field_g = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rated_game", -84);
                if (null != var2) {
                  LoginBootstrapSupport.field_h = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unrated_game", -127);
                if (null != var2) {
                  BrowserLoginMethod.field_h = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rated_game_tips", -122);
                if (var2 != null) {
                  MusicPatchNode.field_G = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("searching_for_opponent_singular", -108);
                if (var2 != null) {
                  RoundedTextButton.field_t = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("searching_for_opponents_plural", -125);
                if (null != var2) {
                  SpriteDecodeAndDisplaySupport.field_g = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("find_opponent_singular", -76);
                if (var2 != null) {
                  MusicPatch.field_m = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("find_opponents_plural", -109);
                if (null != var2) {
                  ResizableModalDialog.field_ab = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rated_game_tips_setup_singular", -106);
                if (var2 != null) {
                  LobbyCheckbox.field_Jb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rated_game_tips_setup_plural", -80);
                if (var2 != null) {
                  BitPacketBuffer.field_u = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("waiting_to_start_hint", -93);
                if (null != var2) {
                  AccountReplyFraming.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("your_game", -114);
                if (var2 != null) {
                  FullscreenStatusDialog.field_cb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("game_full", -103);
                if (null != var2) {
                  ChessMoveRecord.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("join_requests_one", -114);
                if (null != var2) {
                  SocketArchiveNetworkClient.field_A = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("join_requests_many", -123);
                if (null != var2) {
                  WidgetThemeAndTooltipStyle.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("xs_game", -94);
                if (var2 != null) {
                  InteractiveWidget.field_D = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("waiting_for_x_to_start_game", -99);
                if (var2 != null) {
                  DraggableWidgetContainer.field_R = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("game_options_changed", -112);
                if (null != var2) {
                  PendingProgressQuery.field_n = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("players_x_of_y", -104);
                if (var2 != null) {
                  SecondaryNodeHashTable.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("message_lobby", -84);
                if (var2 != null) {
                  HuffmanCodec.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("quickchat_lobby", -123);
                if (var2 != null) {
                  BufferedSocket.field_n = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("message_game", -118);
                if (null != var2) {
                  FrameAndChatAssets.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("message_team", -123);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("quickchat_game", -77);
                if (null != var2) {
                  ProgressReplyAndPointerSupport.field_m = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("kick", -84);
                if (null != var2) {
                  StartupProgressSupport.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("inviting_x", -118);
                if (var2 != null) {
                  RichTextWidget.field_U = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("x_wants_to_join", -115);
                if (null != var2) {
                  ChessMatchStatsSubmission.field_x = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("accept", -83);
                if (var2 != null) {
                  TypeZeroEncodedNameCredentials.field_s = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("reject", -119);
                if (null != var2) {
                  ChessScreenAndThemeSupport.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("invite", -77);
                if (null != var2) {
                  ScrollableLobbyPane.field_Eb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("status_concluded", -84);
                if (var2 != null) {
                  LeaderboardQuery.field_n = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("status_spectate", -125);
                if (null != var2) {
                  IsaacCipher.field_l = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("status_playing", -110);
                if (var2 != null) {
                  LogoMaterialRecord.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("status_join", -128);
                if (null != var2) {
                  LobbyActionAndBoardResources.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("status_private", -84);
                if (null != var2) {
                  FullscreenAndMenuSupport.field_h = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("status_full", -104);
                if (null != var2) {
                  AudioVolumeAndLobbyText.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("players_in_game", -126);
                if (null != var2) {
                  ClientContextException.field_i = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("you_are_invited_to_xs_game", -77);
                if (var2 != null) {
                  FullscreenFocusCanvas.field_j = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("asking_to_join_xs_game", -99);
                if (null != var2) {
                  QuickChatHelpOverlay.field_Hb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("who_can_join", -117);
                if (var2 != null) {
                  ChessBoardRenderer.field_R = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("you_can_join", -104);
                if (null != var2) {
                  SecondaryNodeHashTable.field_l = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("you_can_ask_to_join", -95);
                if (var2 != null) {
                  field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("you_cannot_join_in_progress", -124);
                if (var2 != null) {
                  QuickChatParameterAndSpriteSupport.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("you_can_spectate", -79);
                if (null != var2) {
                  TextFieldFrameRenderer.field_G = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("you_can_not_spectate", -75);
                if (var2 != null) {
                  LobbyAndAccountResources.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("spectate_xs_game", -124);
                if (null != var2) {
                  LobbyActionAndBoardResources.field_h = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("hide_players_in_xs_game", -96);
                if (null != var2) {
                  QuickChatPhraseCache.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("show_players_in_xs_game", -76);
                if (null != var2) {
                  DisplayMode.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("connecting_to_friend_server_twoline", -90);
                if (null != var2) {
                  ProgressDialog.field_db = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("loading", -92);
                if (var2 != null) {
                  LobbyRosterAndInterfaceSupport.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("offline", -123);
                if (var2 != null) {
                  RegistrationAgreementPane.field_M = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("multiconst_invite_only", -103);
                if (var2 != null) {
                  LobbyScrollbar.field_Jb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("multiconst_clan", -110);
                if (null != var2) {
                  LobbyOverlayState.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("multiconst_friends", -108);
                if (var2 != null) {
                  QuickChatMenuSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("multiconst_similar_rating", -117);
                if (var2 != null) {
                  AccountResultAndMouseInputState.field_f = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("multiconst_open", -83);
                if (var2 != null) {
                  FrameAndChatAssets.field_g = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("no_options_available", -93);
                if (var2 != null) {
                  QuickChatHelpOverlay.field_Gb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("reportabuse", -88);
                if (null != var2) {
                  FramedTextWidgetRenderer.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("presstabtochat", -119);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("pressf10toquickchat", -124);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("dob_chatdisabled", -82);
                if (var2 != null) {
                  FullscreenFocusCanvas.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("dob_enterforchat", -91);
                if (null != var2) {
                  NoticeStyleAndSpriteSupport.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("tab_hidechattemporarily", -97);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("esc_cancelprivatemessage", -79);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("esc_cancelthisline", -86);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("privatequickchat_from_x", -80);
                if (null != var2) {
                  EmailSyntaxResult.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("privatequickchat_to_x", -89);
                if (var2 != null) {
                  AccountCheckboxRenderer.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("privatechat_blankarea_explanation", -118);
                if (null != var2) {
                  ChatAndSpriteState.field_h = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("publicchat_unavailable_ratedgame", -100);
                if (var2 != null) {
                  BufferedRandomAccessFile.field_l = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("privatechat_friend_offline", -77);
                if (null != var2) {
                  StrongCacheEntry.field_x = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("privatechat_friend_notlisted", -93);
                if (null != var2) {
                  LobbyPlayerRow.field_Fb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("chatviewscrolledup", -119);
                if (var2 != null) {
                  SecondaryNodeHashTable.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("thisisrunescapeclan", -83);
                if (var2 != null) {
                  QuickChatCacheSupport.field_f = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("thisisrunescapeclan_notowner", -124);
                if (null != var2) {
                  BrowserLoginMethod.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("runescapeclan", -100);
                if (null != var2) {
                  BufferedRandomAccessFile.field_g = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rated_membersonly", -128);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_membersonly", -114);
                if (var2 != null) {
                  AlphaWidgetContainer.field_Q = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_1moreratedgame", -79);
                if (var2 != null) {
                  DefaultWidgetThemeSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_moreratedgames", -89);
                if (var2 != null) {
                  LobbyNoticeAndLoadingText.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_needrating", -101);
                if (null != var2) {
                  CachedArchiveSource.field_B = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_unratedonly", -84);
                if (var2 != null) {
                  LobbyAndAccountResources.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_notunlocked", -94);
                if (null != var2) {
                  ProgressMessageDialog.field_Eb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_cannotbecombined1", -80);
                if (null != var2) {
                  TextLineMetrics.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_cannotbecombined2", -102);
                if (null != var2) {
                  RoundedTextButton.field_G = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_playernotmember", -120);
                if (var2 != null) {
                  LobbySelectionState.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_younotmember", -115);
                if (var2 != null) {
                  DirectByteStorage.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_playerneedsrating", -77);
                if (var2 != null) {
                  NamedSpriteAndAccountUiSupport.field_h = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_youneedrating", -90);
                if (null != var2) {
                  MenuSelectionInput.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_playerneedsratedgames", -116);
                if (var2 != null) {
                  LobbyTextIconWidget.field_Eb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_youneedratedgames", -92);
                if (var2 != null) {
                  ArchiveSourceManager.field_j = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_playerneeds1ratedgame", -75);
                if (null != var2) {
                  LobbyTableRow.field_bc = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_youneed1ratedgame", -113);
                if (null != var2) {
                  MusicPatchNode.field_l = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_playerhasntunlocked", -115);
                if (null != var2) {
                  IntrusiveDeque.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_youhaventunlocked", -101);
                if (null != var2) {
                  SocketArchiveNetworkClient.field_x = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_trychanging1", -100);
                if (null != var2) {
                  AccountNameAvailabilityValidator.field_o = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_trychanging2", -83);
                if (var2 != null) {
                  LobbyRosterAndInterfaceSupport.field_f = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_needchanging1", -125);
                if (var2 != null) {
                  FullscreenNoticeType.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_needchanging2", -78);
                if (var2 != null) {
                  ViewportSizingController.field_l = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_mightchange", -107);
                if (null != var2) {
                  ChessSceneryCatalog.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_playersdontqualify", -104);
                if (null != var2) {
                  TextDecodingAndLobbyAssets.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_playersdontqualify_selectgametab", -91);
                if (null != var2) {
                  ArchiveNetworkClient.field_j = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_unselectedoptions", -102);
                if (null != var2) {
                  IsaacCipher.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_pleaseselectoption1", -74);
                if (null != var2) {
                  SettingsTextAndOverlayState.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_pleaseselectoption2", -100);
                if (var2 != null) {
                  LobbyFrameAndArchiveSupport.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_badnumplayers", -99);
                if (var2 != null) {
                  DebouncedFieldValidator.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_inviteplayers_or_trychanging1", -84);
                if (var2 != null) {
                  LobbyChatMessage.field_j = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_inviteplayers_or_trychanging2", -96);
                if (null != var2) {
                  ReportPlayerPanel.field_Qb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_novalidcombos", -94);
                if (var2 != null) {
                  TypeZeroEncodedNameCredentials.field_q = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameopt_pleasetrychanging", -110);
                if (null != var2) {
                  ChessBoardAndInterfaceAssets.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("ra_title", -105);
                if (null != var2) {
                  RichTextWidget.field_W = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("ra_mutethisplayer", -128);
                if (var2 != null) {
                  SavedRasterState.field_m = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("ra_suggestmute", -101);
                if (var2 != null) {
                  BrowserLoginMethod.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("ra_intro", -92);
                if (var2 != null) {
                  ChessMatchState.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("ra_intro_no_name", -75);
                if (var2 != null) {
                  ClientAudioAndRenderSupport.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("ra_explanation", -109);
                if (null != var2) {
                  MidiNoteMask.field_m = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rule_pillar_0", -101);
                if (null != var2) {
                  AudioAndLogoMaterialSupport.field_h = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rule_0_0", -97);
                if (null != var2) {
                  SingleChildWidgetContainer.field_E = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rule_0_1", -118);
                if (var2 != null) {
                  MarkerSliderRenderer.field_f = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rule_0_2", -124);
                if (var2 != null) {
                  EmailSyntaxResult.field_f = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rule_0_3", -125);
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                if (null != var2) {
                  SecondaryNodeDequeIterator.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rule_0_4", -113);
                if (var2 != null) {
                  AccountAndContactSupport.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rule_0_5", -75);
                if (var2 != null) {
                  BirthDateValidator.field_h = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rule_pillar_1", -102);
                if (null != var2) {
                  ScrollableLobbyPanel.field_Gb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rule_1_0", -83);
                if (var2 != null) {
                  InteractiveWidget.field_G = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rule_1_1", -98);
                if (null != var2) {
                  ReflectionCheckRequest.field_s = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rule_1_2", -113);
                if (var2 != null) {
                  SingleChildWidgetContainer.field_J = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rule_1_3", -98);
                if (var2 != null) {
                  SingleChildWidgetContainer.field_K = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rule_1_4", -124);
                if (null != var2) {
                  ProxySocketConnector.field_j = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rule_pillar_2", -86);
                if (var2 != null) {
                  IntHashTable.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rule_2_0", -85);
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rule_2_1", -121);
                if (null != var2) {
                  NineSlicePanelSprites.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rule_2_2", -87);
                if (null != var2) {
                  GuestPlayConfirmationForm.field_N = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("createafreeaccount", -110);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("cancel", -115);
                if (null != var2) {
                  LobbyActionPackets.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("pleaselogintoplay", -100);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("pleaselogin", -110);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("pleaselogin_member", -94);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("invaliduserorpass", -77);
                if (var2 != null) {
                  DisplayNameSelectionPanel.field_R = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("pleasetryagain", -78);
                if (null != var2) {
                  FixedPointAndSpriteSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("pleasereenterpass", -76);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("playfreeversion", -107);
                if (null != var2) {
                  SectorCacheStore.field_f = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("reloadgame", -102);
                if (null != var2) {
                  PcmOutputWorker.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("toserverlist", -103);
                if (null != var2) {
                  ToggleCheckboxWidget.field_Q = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("tocustomersupport", -102);
                if (var2 != null) {
                  ViewportSizingController.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("changedisplayname", -104);
                if (null != var2) {
                  AccountOverlayLayout.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("returntohomepage", -83);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("justplay", -96);
                if (null != var2) {
                  BrowserLoginMethod.field_g = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("justplay_excl", -123);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("login", -92);
                if (var2 != null) {
                  ArchiveProvider.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("goback", -93);
                if (null != var2) {
                  AccountCheckboxRenderer.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("otheroptions", -90);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("proceed", -107);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("connectingtoserver", -98);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("pleasewait", -112);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("logging_in", -78);
                if (var2 != null) {
                  GuestPlayConfirmationForm.field_T = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("reconnect", -82);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("backtoerror", -116);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("pleasecheckinternet", -81);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("attemptingtoreconnect", -102);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("connectionlost_reconnecting", -98);
                if (null != var2) {
                  AgeValidator.field_n = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("connectionlost_withreason", -108);
                if (var2 != null) {
                  AccountServiceResult.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("passwordverificationrequired", -125);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("invalidpass", -126);
                if (var2 != null) {
                  MidiNoteMask.field_r = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("retry", -103);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_f = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("back", -74);
                if (null != var2) {
                  GameAppletShell.field_k = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("exitfullscreenmode", -92);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("quittowebsite", -118);
                if (null != var2) {
                  HuffmanCodec.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("connectionrestored", -75);
                if (null != var2) {
                  ViewportSizingController.field_q = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("warning_ifyouquit", -122);
                if (null != var2) {
                  HighscorePlayerEntry.field_i = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("warning_ifyouquitorleavepage", -117);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("resubscribe_withoutlosing_fs", -111);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("resubscribe_withoutlosing", -121);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("customersupport_withoutlosing_fs", -89);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("customersupport_withoutlosing", -84);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("js5help_withoutlosing_fs", -103);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("js5help_withoutlosing", -108);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("checkinternet_withoutlosing_fs", -76);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("checkinternet_withoutlosing", -101);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_intro", -101);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_sameaccounttip_unnamed", -127);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("dateofbirthprompt", -120);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("fetchingcountrylist", -128);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("countryprompt", -87);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("countrylisterror", -97);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("theonlypersonalquestions", -97);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_submittingdata", -87);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("check", -108);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_pleasechooseausername", -89);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_usernameblurb", -124);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("checkingavailability", -108);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("checking", -105);
                if (null != var2) {
                  NetworkArchiveRequest.field_v = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_namealreadytaken", -112);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_sameaccounttip_named", -75);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_nosuggestions", -85);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_alternativelygoback", -75);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_available", -97);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_willnowshowtermsandconditions", -79);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("fetchingterms", -89);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("termserror", -106);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_iagree", -87);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_idisagree", -102);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_pleasescrolldowntoaccept", -96);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_linkaddress", -98);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("openinpopupwindow", -88);
                if (var2 != null) {
                  ScrollableLobbyPane.field_Gb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create", -100);
                if (var2 != null) {
                  LobbyWidgetNode.field_r = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_pleasechooseapassword", -86);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_passwordblurb", -125);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_nevergivepassword", -80);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("creatingyouraccount", -128);
                if (null != var2) {
                  FramedTextWidgetRenderer.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_youmustaccept", -99);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_passwordsdifferent", -78);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_success", -118);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("day", -80);
                if (null != var2) {
                  LogoMaterialRecord.field_f = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("month", -118);
                if (null != var2) {
                  ProxySocketConnector.field_i = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("year", -115);
                if (null != var2) {
                  AccountServiceResult.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("monthnames,0", -83);
                if (null != var2) {
                  ValidatedTextField.field_cb[0] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("monthnames,1", -83);
                if (null != var2) {
                  ValidatedTextField.field_cb[1] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("monthnames,2", -85);
                if (var2 != null) {
                  ValidatedTextField.field_cb[2] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("monthnames,3", -121);
                if (null != var2) {
                  ValidatedTextField.field_cb[3] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("monthnames,4", -90);
                if (null != var2) {
                  ValidatedTextField.field_cb[4] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("monthnames,5", -96);
                if (var2 != null) {
                  ValidatedTextField.field_cb[5] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("monthnames,6", -104);
                if (var2 != null) {
                  ValidatedTextField.field_cb[6] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("monthnames,7", -90);
                if (null != var2) {
                  ValidatedTextField.field_cb[7] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("monthnames,8", -108);
                if (var2 != null) {
                  ValidatedTextField.field_cb[8] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("monthnames,9", -78);
                if (null != var2) {
                  ValidatedTextField.field_cb[9] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("monthnames,10", -94);
                if (null != var2) {
                  ValidatedTextField.field_cb[10] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("monthnames,11", -121);
                if (null != var2) {
                  ValidatedTextField.field_cb[11] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_welcome", -113);
                if (null != var2) {
                  LobbyAndAccountResources.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_u13_welcome", -95);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_createanaccount", -84);
                if (null != var2) {
                  HighscoreQuery.field_o = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_username", -78);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_displayname", -120);
                if (var2 != null) {
                  GameConnectionStage.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_password", -100);
                if (null != var2) {
                  QuickChatMenu.field_Qb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_password_confirm", -118);
                if (null != var2) {
                  LogoMaterialRecord.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_email", -98);
                if (null != var2) {
                  ChatColorAndFrameSupport.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_email_confirm", -127);
                if (null != var2) {
                  IntrusiveDequeIterator.field_g = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_age", -102);
                if (null != var2) {
                  ChessSceneryCatalog.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_u13_email", -123);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_u13_email_confirm", -105);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_dob", -78);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_country", -99);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_alternatives_header", -103);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_alternatives_select", -118);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_suggestions", -86);
                if (null != var2) {
                  LobbyFrameAndArchiveSupport.field_f = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_more_suggestions", -108);
                if (null != var2) {
                  SecondaryNodeDeque.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_select_alternative", -108);
                if (null != var2) {
                  NumericDateInputWidget.field_Y = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_optin_news", -89);
                if (null != var2) {
                  QuickChatParameterAndSpriteSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_agreeterms", -125);
                if (null != var2) {
                  AccountAndClientServiceSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_u13terms", -122);
                if (null != var2) {
                  IntrusiveNodeHashTable.field_g = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("login_username_email", -99);
                if (var2 != null) {
                  ChatAndFontSupport.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("login_username", -127);
                if (var2 != null) {
                  ChessMoveRecord.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("login_email", -105);
                if (null != var2) {
                  LogoMeshData.field_k = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("login_username_tooltip", -96);
                if (var2 != null) {
                  AccountAndLobbyOverlaySupport.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("login_password_tooltip", -125);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("login_login_tooltip", -116);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("login_create_tooltip", -96);
                if (var2 != null) {
                  LobbyActionAndBoardResources.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("login_justplay_tooltip", -113);
                if (var2 != null) {
                  MusicPatchNode.field_I = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("login_back_tooltip", -121);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("login_no_displayname", -90);
                if (var2 != null) {
                  ChatContextAndLeaderboardSupport.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_username_tooltip", -91);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_username_hint", -122);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_displayname_tooltip", -78);
                if (null != var2) {
                  KeyboardInputHandler.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_displayname_hint", -74);
                if (null != var2) {
                  PlayerReportPacketSupport.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_password_tooltip", -107);
                if (null != var2) {
                  DiskArchiveRequest.field_A = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_password_hint", -79);
                if (null != var2) {
                  AccountNameAvailabilityValidator.field_q = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_password_confirm_tooltip", -124);
                if (null != var2) {
                  NamedSpriteAndAccountUiSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_email_tooltip", -101);
                if (null != var2) {
                  MusicPatchPcmStream.field_o = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_email_confirm_tooltip", -74);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_q = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_age_tooltip", -119);
                if (var2 != null) {
                  ModalDialogHost.field_P = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_optin_news_tooltip", -121);
                if (var2 != null) {
                  PendingProgressQuery.field_k = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_u13_email_tooltip", -111);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_u13_email_confirm_tooltip", -83);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_dob_tooltip", -110);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_country_tooltip", -96);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_optin_tooltip", -87);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_continue", -118);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_username_unavailable", -97);
                if (null != var2) {
                  BoundedRandomAccessFile.field_g = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_username_available", -97);
                if (var2 != null) {
                  MouseInputHandler.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_alert_namelength", -89);
                if (null != var2) {
                  AccountAndArchiveBootstrapSupport.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_alert_namechars", -126);
                if (null != var2) {
                  StartupArchiveAndPanelStyle.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_alert_nameleadingspace", -122);
                if (null != var2) {
                  LobbyContactSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_alert_doublespace", -82);
                if (var2 != null) {
                  DropTargetWidgetContainer.field_Q = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_alert_passchars", -96);
                if (var2 != null) {
                  ChessTextAndInterfaceSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_alert_passrepeated", -115);
                if (var2 != null) {
                  ChessScreenTransitionSupport.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_alert_passlength", -83);
                if (var2 != null) {
                  LabeledWidgetContainer.field_T = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_alert_passcontainsname", -106);
                if (null != var2) {
                  ArchiveRequest.field_t = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_alert_passcontainsemail", -123);
                if (null != var2) {
                  MouseWheelInput.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_alert_passcontainsname_partial", -88);
                if (var2 != null) {
                  StartupArchiveAndPanelStyle.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_alert_checkname", -90);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_alert_invalidemail", -107);
                if (var2 != null) {
                  LobbyMenuAndPiecePreviewResources.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_alert_email_unavailable", -128);
                if (var2 != null) {
                  WeightedLruCache.field_h = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_alert_invaliddate", -103);
                if (null != var2) {
                  ChessMoveRecord.field_g = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_alert_invalidage", -117);
                if (var2 != null) {
                  StripedProgressWidget.field_D = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_alert_yearrange", -90);
                if (var2 != null) {
                  WhirlpoolAndBrowserSupport.field_X = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_alert_mismatch", -106);
                if (null != var2) {
                  ViewportSizingController.field_z = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_passwordvalid", -100);
                if (null != var2) {
                  HighscorePlayerEntry.field_f = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_emailvalid", -120);
                if (var2 != null) {
                  LobbyAndLogoSupport.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("create_account_success", -116);
                if (var2 != null) {
                  FullscreenStatusDialog.field_db = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("invalid_name", -123);
                if (var2 != null) {
                  IntrusiveDequeIterator.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("cannot_add_yourself", -121);
                if (null != var2) {
                  AccountRequestState.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unable_to_add_friend", -87);
                if (var2 != null) {
                  DelayedGamePacket.field_k = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unable_to_add_ignore", -111);
                if (var2 != null) {
                  MidiNoteMask.field_j = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unable_to_delete_friend", -95);
                if (null != var2) {
                  NodeHashTableIterator.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unable_to_delete_ignore", -105);
                if (null != var2) {
                  AccountCheckboxRenderer.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("friendlistfull", -119);
                if (var2 != null) {
                  WhirlpoolHasher.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("friendlistdupe", -101);
                if (null != var2) {
                  LoginProgressAndTextSupport.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("friendnotfound", -116);
                if (null != var2) {
                  QuickChatCategoryCache.field_f = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("ignorelistfull", -118);
                if (var2 != null) {
                  ScrollableLobbyPanel.field_Hb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("ignorelistdupe", -90);
                if (null != var2) {
                  LobbyContextMenuController.field_g = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("ignorenotfound", -113);
                if (var2 != null) {
                  LobbyTextIconWidget.field_Ib = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("removeignorefirst", -104);
                if (null != var2) {
                  AccountNameAvailabilityValidator.field_n = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("removefriendfirst", -95);
                if (var2 != null) {
                  UiWidget.field_B = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("enterfriend_add", -93);
                if (null != var2) {
                  MatchingFieldValidator.field_r = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("enterfriend_del", -123);
                if (null != var2) {
                  FullscreenFocusCanvas.field_i = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("enterignore_add", -112);
                if (var2 != null) {
                  ToggleCheckboxWidget.field_N = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("enterignore_del", -103);
                if (var2 != null) {
                  LobbyAssetsAndRequests.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("text_removed_from_game", -99);
                if (var2 != null) {
                  LobbyTabLayout.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("text_lobby_pleaselogin_free", -77);
                if (var2 != null) {
                  MusicVolumeAndChatState.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("opengl", -74);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("sse", -95);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("purejava", -120);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("waitingfor_graphics", -80);
                if (var2 != null) {
                  NetworkGameClient.field_o = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("waitingfor_models", -76);
                if (var2 != null) {
                  ContactListRow.field_Qb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("waitingfor_fonts", -113);
                if (var2 != null) {
                  HuffmanCodec.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("waitingfor_soundeffects", -125);
                if (var2 != null) {
                  LobbyAssetsAndRequests.field_g = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("waitingfor_music", -84);
                if (null != var2) {
                  ChatAndSpriteState.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("waitingfor_instruments", -118);
                if (null != var2) {
                  TypeZeroEncodedNameCredentials.field_u = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                if (param1 >= -27) {
                  field_b = (LobbyWidget) null;
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("waitingfor_levels", -86);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("waitingfor_extradata", -83);
                if (var2 != null) {
                  LobbyChatMessage.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("waitingfor_languages", -81);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("waitingfor_textures", -84);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("waitingfor_animations", -112);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("loading_graphics", -101);
                if (null != var2) {
                  ResizableModalDialog.field_V = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("loading_models", -93);
                if (null != var2) {
                  PendingLobbyRequest.field_j = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("loading_fonts", -83);
                if (null != var2) {
                  MultiMarkerSliderWidget.field_P = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("loading_soundeffects", -84);
                if (null != var2) {
                  AccountRegistrationPanel.field_X = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("loading_music", -96);
                if (var2 != null) {
                  PendingLobbyRequest.field_k = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("loading_instruments", -77);
                if (null != var2) {
                  LobbyNoticeAndLoadingText.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("loading_levels", -128);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("loading_extradata", -81);
                if (var2 != null) {
                  SocketConnector.field_g = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("loading_languages", -90);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("loading_textures", -117);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("loading_animations", -101);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unpacking_graphics", -112);
                if (var2 != null) {
                  ChessBoardAndInterfaceAssets.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unpacking_models", -90);
                if (null != var2) {
                  ChessTextAndInterfaceSupport.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unpacking_soundeffects", -121);
                if (null != var2) {
                  ClientContextException.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unpacking_music", -108);
                if (null != var2) {
                  ChessBoardRenderer.field_O = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unpacking_levels", -126);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unpacking_languages", -89);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unpacking_animations", -99);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unpacking_toolkit", -85);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("instructions", -91);
                if (var2 != null) {
                  FullscreenNoticeType.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("tutorial", -76);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("playtutorial", -122);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("sound_colon", -119);
                if (null != var2) {
                  HighscorePlayerEntry.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("music_colon", -97);
                if (var2 != null) {
                  LobbySessionSupport.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("fullscreen", -112);
                if (null != var2) {
                  KeyboardInputHandler.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("screensize", -83);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("highscores", -75);
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rankings", -93);
                if (null != var2) {
                  TextFieldValidator.field_g = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("achievements", -120);
                if (null != var2) {
                  SecondaryNodeDeque.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("achievementsthisgame", -74);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("achievementsthissession", -127);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("watchintroduction", -101);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("quit", -78);
                if (null != var2) {
                  ChatAndFontSupport.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("login_createaccount", -74);
                if (null != var2) {
                  ChessScreenController.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("tohighscores", -115);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("returntomainmenu", -76);
                if (null != var2) {
                  LobbyChatMenuState.field_h = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("returntopausemenu", -76);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("returntooptionsmenu_notpaused", -101);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mainmenu", -99);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("pausemenu", -127);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("optionsmenu_notpaused", -95);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("menu", -92);
                if (null != var2) {
                  BirthDateChatEnableForm.field_L = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("selectlevel", -113);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("nextlevel", -99);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("startgame", -86);
                if (var2 != null) {
                  ReflectionCheckRequest.field_k = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("newgame", -111);
                if (null != var2) {
                  MusicPatchPcmStream.field_n = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("resumegame", -110);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("resumetutorial", -84);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("skip", -105);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("skiptutorial", -95);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("skipending", -88);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("restartlevel", -84);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("endtest", -118);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("endgame", -115);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("endtutorial", -127);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("ok", -120);
                if (null != var2) {
                  QuickChatParameterType.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("on", -97);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("off", -80);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("previous", -113);
                if (null != var2) {
                  ChessScreenAndThemeSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("prev", -94);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("next", -121);
                if (var2 != null) {
                  LobbyRosterAndInterfaceSupport.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("graphics_colon", -82);
                if (null != var2) {
                  ChessSceneryCatalog.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("hotseatmultiplayer", -118);
                if (null != var2) {
                  ChessMenuAndNotationSupport.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("entermultiplayerlobby", -103);
                if (var2 != null) {
                  LobbySessionSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("singleplayergame", -110);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("returntogame", -101);
                if (var2 != null) {
                  DiskArchiveRequest.field_y = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("endgameresign", -101);
                if (null != var2) {
                  DefaultWidgetThemeSupport.field_f = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("offerdraw", -92);
                if (null != var2) {
                  PasswordValidationSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("canceldraw", -113);
                if (var2 != null) {
                  TextFieldFrameRenderer.field_A = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("acceptdraw", -83);
                if (null != var2) {
                  UiWidget.field_x = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("resign", -105);
                if (null != var2) {
                  LobbyActionAndArchiveSupport.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("returntolobby", -114);
                if (var2 != null) {
                  IntrusiveNodeHashTable.field_f = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("cont", -113);
                if (var2 != null) {
                  ChatTextAndNavigationSupport.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("continue_spectating", -87);
                if (null != var2) {
                  LobbyPlayerRow.field_Zb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("messages", -93);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("graphics_fastest", -97);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("graphics_medium", -82);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("graphics_best", -87);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("graphics_directx", -101);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("graphics_opengl", -79);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("graphics_java", -82);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("graphics_quality_high", -80);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("graphics_quality_low", -118);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("graphics_mode", -101);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("graphics_quality", -128);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mode", -91);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("quality", -107);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("keys", -89);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("objective", -109);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("currentobjective", -80);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("pressescforpausemenu", -111);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("pressescforpausemenuortoskiptutorial", -101);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("pressescforoptionsmenu_doesntpause", -76);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("pressescforoptionsmenu_doesntpause_short", -123);
                if (var2 != null) {
                  ViewportSizingController.field_k = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("powerups", -84);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("latestlevel_suffix", -123);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unreachedlevel_name", -114);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unreachedlevel_cannotplayreason", -120);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unreachedlevel_cannotplayreason_shorter", -80);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unreachedworld_cannotplayreason", -102);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("memberslevel_name", -94);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("memberslevel_cannotplayreason", -85);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("membersworld_cannotplayreason", -126);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unreachedlevel_createtip", -97);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unreachedlevel_createtip_line1", -86);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unreachedlevel_createtip_line2", -85);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("unreachedlevel_logintip", -78);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("memberslevel_logintip", -88);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("displayname_none", -83);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("levelxofy1", -126);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("levelxofy2", -109);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("levelxofy", -121);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("ingame_level", -120);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mouseoveranicon", -83);
                if (null != var2) {
                  TextDecodingAndLobbyAssets.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("notyetachieved", -78);
                if (null != var2) {
                  DefaultWidgetThemeSupport.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("achieved", -115);
                if (null != var2) {
                  LobbyRosterAndInterfaceSupport.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("orbpoints", -77);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("orbcoins", -92);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("orbpoints_colon", -76);
                if (null != var2) {
                  LobbyScrollbar.field_Ob = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("orbcoins_colon", -77);
                if (var2 != null) {
                  SecondaryNodeDequeIterator.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("achieved_colon_description", -97);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("secretachievement", -91);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("no_highscores", -121);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("hs_name", -76);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("hs_level", -83);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("hs_fromlevel", -84);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("hs_tolevel", -79);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("hs_score", -100);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("hs_end", -85);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("ingame_score", -101);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("score_colon", -92);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_leavegame", -83);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_offerrematch", -83);
                if (null != var2) {
                  WhirlpoolAndBrowserSupport.field_U = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_offerrematch_unrated", -127);
                if (null != var2) {
                  PasswordFieldRenderer.field_J = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_acceptrematch", -84);
                if (var2 != null) {
                  LobbySessionSupport.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_acceptrematch_unrated", -90);
                if (var2 != null) {
                  ChessPieceAndFontSupport.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_cancelrematch", -113);
                if (var2 != null) {
                  LobbyOverlayState.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_cancelrematch_unrated", -91);
                if (null != var2) {
                  QuickChatPhraseDefinition.field_w = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_rematchnewgame", -107);
                if (var2 != null) {
                  LobbyOutputAndQuickChatSupport.field_h = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_rematchnewgame_unrated", -128);
                if (var2 != null) {
                  IntrusiveDeque.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_x_wantstodraw", -127);
                if (var2 != null) {
                  AccountSessionState.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_x_offersrematch", -77);
                if (null != var2) {
                  QuickChatMenuSupport.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_x_offersrematch_unrated", -80);
                if (null != var2) {
                  LobbyActionAndBoardResources.field_f = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_youofferrematch", -76);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_youofferrematch_unrated", -78);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_youofferdraw", -85);
                if (var2 != null) {
                  LobbyActionPackets.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_youresigned", -116);
                if (null != var2) {
                  WidgetThemeAndTooltipStyle.field_i = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_youresigned_rematch", -78);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_x_hasresignedandleft", -100);
                if (var2 != null) {
                  BoundedRandomAccessFile.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_x_hasresigned_rematch", -77);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_x_hasresigned", -112);
                if (null != var2) {
                  ChessPieceAndFontSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_x_hasleft", -118);
                if (var2 != null) {
                  LobbyNoticeAndLoadingText.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_x_haswon", -79);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_youhavewon", -123);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_gamedrawn", -91);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_timeremaining", -92);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_x_turn", -80);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_yourturn", -105);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("gameover", -117);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_hidechat", -74);
                if (var2 != null) {
                  AchievementNotification.field_l = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_showchat_nounread", -85);
                if (var2 != null) {
                  FrameAndChatAssets.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_showchat_unread1", -111);
                if (null != var2) {
                  ModalDialogHost.field_U = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mp_showchat_unread2", -107);
                if (null != var2) {
                  SectorCacheStore.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("click_to_quickchat", -81);
                if (var2 != null) {
                  SecondaryNodeDeque.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("autorespond", -108);
                if (null != var2) {
                  LobbyWidget.field_x = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("quickchat_help", -84);
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_y = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("quickchat_help_title", -115);
                if (var2 != null) {
                  ValidationStatusWidget.field_P = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("quickchat_shortcut_help,0", -114);
                if (var2 != null) {
                  FrameAndChatAssets.field_b[0] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("quickchat_shortcut_help,1", -84);
                if (null != var2) {
                  FrameAndChatAssets.field_b[1] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("quickchat_shortcut_help,2", -119);
                if (var2 != null) {
                  FrameAndChatAssets.field_b[2] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("quickchat_shortcut_help,3", -79);
                if (null != var2) {
                  FrameAndChatAssets.field_b[3] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("quickchat_shortcut_help,4", -125);
                if (var2 != null) {
                  FrameAndChatAssets.field_b[4] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("quickchat_shortcut_help,5", -106);
                if (var2 != null) {
                  FrameAndChatAssets.field_b[5] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("quickchat_shortcut_keys,0", -119);
                if (null != var2) {
                  LobbyOutputAndQuickChatSupport.field_b[0] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("quickchat_shortcut_keys,1", -118);
                if (null != var2) {
                  LobbyOutputAndQuickChatSupport.field_b[1] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("quickchat_shortcut_keys,2", -103);
                if (var2 != null) {
                  LobbyOutputAndQuickChatSupport.field_b[2] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("quickchat_shortcut_keys,3", -90);
                if (null != var2) {
                  LobbyOutputAndQuickChatSupport.field_b[3] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("quickchat_shortcut_keys,4", -76);
                if (var2 != null) {
                  LobbyOutputAndQuickChatSupport.field_b[4] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("quickchat_shortcut_keys,5", -104);
                if (var2 != null) {
                  LobbyOutputAndQuickChatSupport.field_b[5] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("keychar_the_character_under_questionmark", -124);
                if (var2 != null) {
                  ByteArrayPoolSupport.field_f = TextFieldValidator.decodeCp1252Byte(103, var2[0]);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rating_noratings", -94);
                if (null != var2) {
                  ResourceArchive.field_h = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rating_rating", -84);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rating_played", -88);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rating_won", -126);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rating_lost", -110);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rating_drawn", -74);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("benefits_fullscreen", -101);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("benefits_noadverts", -92);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("benefits_price", -128);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("members_expansion_benefits,0", -117);
                if (null != var2) {
                  PendingAccountFlagQuery.field_l[0] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("members_expansion_benefits,1", -81);
                if (null != var2) {
                  PendingAccountFlagQuery.field_l[1] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("members_expansion_benefits,2", -84);
                if (var2 != null) {
                  PendingAccountFlagQuery.field_l[2] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("members_expansion_price_top", -87);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("members_expansion_price_bottom", -117);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("reconnect_lost_seq,0", -113);
                if (null != var2) {
                  IsaacCipher.field_i[0] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("reconnect_lost_seq,1", -90);
                if (var2 != null) {
                  IsaacCipher.field_i[1] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("reconnect_lost_seq,2", -106);
                if (null != var2) {
                  IsaacCipher.field_i[2] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("reconnect_lost_seq,3", -123);
                if (var2 != null) {
                  IsaacCipher.field_i[3] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("reconnect_lost", -122);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("reconnect_restored", -93);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("reconnect_please_check", -114);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("reconnect_wait", -128);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("reconnect_retry", -89);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("reconnect_resume", -88);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("reconnect_or", -111);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("reconnect_exitfs", -108);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("reconnect_exitfs_quit", -117);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("reconnect_quit", -85);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("reconnect_check_fs", -105);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("reconnect_check_nonfs", -126);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("fs_accept_beforeaccept", -79);
                if (var2 != null) {
                  MarkerSliderRenderer.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("fs_button_accept", -114);
                if (var2 != null) {
                  ClientAudioAndRenderSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("fs_accept_afteraccept", -80);
                if (null != var2) {
                  FixedPointAndSpriteSupport.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("fs_button_cancel", -76);
                if (var2 != null) {
                  StartupProgressSupport.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("fs_accept_aftercancel", -82);
                if (var2 != null) {
                  LobbyInterfaceSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("fs_accept_countdown_sing", -98);
                if (var2 != null) {
                  LoginProgressAndTextSupport.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("fs_accept_countdown_pl", -83);
                if (null != var2) {
                  ConnectionStageAndAccountUiSupport.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("fs_nonmember", -114);
                if (var2 != null) {
                  AgeValidator.field_m = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("fs_button_close", -105);
                if (var2 != null) {
                  MarkerSliderRenderer.field_m = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("fs_button_members", -92);
                if (null != var2) {
                  EncodedNameLoginCredentials.field_m = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("fs_unavailable", -90);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("fs_unavailable_try_signed_applet", -113);
                if (var2 != null) {
                  Chess.field_D = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("fs_focus", -119);
                if (var2 != null) {
                  NineSlicePanelSprites.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("fs_focus_or_resolution", -86);
                if (null != var2) {
                  NineSlicePanelSprites.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("fs_timeout", -77);
                if (null != var2) {
                  AccountCreationResultPanel.field_Gb = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("fs_button_tryagain", -88);
                if (null != var2) {
                  AccountAndLobbyOverlaySupport.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("graphics_ui_fs_countdown", -99);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mb_caption_title", -90);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mb_including_gamename", -100);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mb_full_access_1", -97);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mb_full_access_2", -85);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mb_achievement_count_1", -76);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mb_achievement_count_2", -100);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mb_exclusive_1", -97);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mb_exclusive_2", -121);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("me_extra_benefits", -90);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("hs_friend_tip", -128);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("hs_friend_tip_multi", -117);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("hs_mode_name,0", -123);
                if (var2 != null) {
                  DelegatingCanvas.field_b[0] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("hs_mode_name,1", -96);
                if (null != var2) {
                  DelegatingCanvas.field_b[1] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("hs_mode_name,2", -108);
                if (var2 != null) {
                  DelegatingCanvas.field_b[2] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rating_mode_name,0", -116);
                if (var2 != null) {
                  CacheEntry.field_r[0] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rating_mode_name,1", -79);
                if (null != var2) {
                  CacheEntry.field_r[1] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rating_mode_long_name,0", -86);
                if (var2 != null) {
                  CachedArchiveSource.field_C[0] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("rating_mode_long_name,1", -127);
                if (var2 != null) {
                  CachedArchiveSource.field_C[1] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("graphics_config_fixed_size", -88);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("graphics_config_resizable", -85);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("graphics_config_fullscreen", -111);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("graphics_config_done", -118);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("graphics_config_apply", -77);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("graphics_config_title", -90);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("graphics_config_instruction", -120);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("graphics_config_need_memory", -96);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("pleasewait_dotdotdot", -117);
                if (var2 != null) {
                  ChessBoardAndScoreSupport.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("serviceunavailable", -80);
                if (null != var2) {
                  GuestPlayConfirmationForm.field_O = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("createtouse", -123);
                if (var2 != null) {
                  DateInputWidget.field_N = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("achievementsoffline", -111);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("warning", -124);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("DEFAULT_PLAYER_NAME", -81);
                if (var2 != null) {
                  ByteArrayPoolSupport.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin1", -126);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin2,1", -103);
                if (null != var2) {
                  AccountCheckboxRenderer.field_b[1] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin2,2", -100);
                if (null != var2) {
                  AccountCheckboxRenderer.field_b[2] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin2,3", -108);
                if (var2 != null) {
                  AccountCheckboxRenderer.field_b[3] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin2,4", -82);
                if (null != var2) {
                  AccountCheckboxRenderer.field_b[4] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin2,5", -112);
                if (var2 != null) {
                  AccountCheckboxRenderer.field_b[5] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin2,6", -109);
                if (null != var2) {
                  AccountCheckboxRenderer.field_b[6] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin2,7", -86);
                if (null != var2) {
                  AccountCheckboxRenderer.field_b[7] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin3,1", -122);
                if (null != var2) {
                  ChatColorAndFrameSupport.field_a[1] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin3,2", -96);
                if (var2 != null) {
                  ChatColorAndFrameSupport.field_a[2] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin3,3", -116);
                if (null != var2) {
                  ChatColorAndFrameSupport.field_a[3] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin3,4", -81);
                if (var2 != null) {
                  ChatColorAndFrameSupport.field_a[4] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin3,5", -109);
                if (null != var2) {
                  ChatColorAndFrameSupport.field_a[5] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin3,6", -87);
            }
            void loadLoginPromptsAndSubscriptionText() throws java.lang.RuntimeException {
                if (null != var2) {
                  ChatColorAndFrameSupport.field_a[6] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin3,7", -81);
                if (var2 != null) {
                  ChatColorAndFrameSupport.field_a[7] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("discard", -102);
                if (null != var2) {
                  LobbyContextMenuController.field_h = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin4,1", -110);
                if (null != var2) {
                  AccountPayloadAndStartupSupport.field_b[1] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin4,2", -97);
                if (var2 != null) {
                  AccountPayloadAndStartupSupport.field_b[2] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin4,3", -125);
                if (var2 != null) {
                  AccountPayloadAndStartupSupport.field_b[3] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin4,4", -97);
                if (var2 != null) {
                  AccountPayloadAndStartupSupport.field_b[4] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin4,5", -116);
                if (null != var2) {
                  AccountPayloadAndStartupSupport.field_b[5] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin4,6", -77);
                if (var2 != null) {
                  AccountPayloadAndStartupSupport.field_b[6] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin4,7", -124);
                if (null != var2) {
                  AccountPayloadAndStartupSupport.field_b[7] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin_notloggedin", -120);
                if (null != var2) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin_alternate,1", -82);
                if (var2 != null) {
                  PendingProgressQuery.field_l[1] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin_alternate,2", -124);
                if (null != var2) {
                  PendingProgressQuery.field_l[2] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin_alternate,3", -112);
                if (var2 != null) {
                  PendingProgressQuery.field_l[3] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin_alternate,4", -94);
                if (var2 != null) {
                  PendingProgressQuery.field_l[4] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin_alternate,5", -125);
                if (null != var2) {
                  PendingProgressQuery.field_l[5] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin_alternate,6", -84);
                if (null != var2) {
                  PendingProgressQuery.field_l[6] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("mustlogin_alternate,7", -110);
                if (null != var2) {
                  PendingProgressQuery.field_l[7] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("subscription_cost_monthly,0", -79);
                if (null != var2) {
                  AccountPayloadAndStartupSupport.field_a[0] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("subscription_cost_monthly,1", -116);
                if (var2 != null) {
                  AccountPayloadAndStartupSupport.field_a[1] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("subscription_cost_monthly,2", -79);
                if (var2 != null) {
                  AccountPayloadAndStartupSupport.field_a[2] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("subscription_cost_monthly,3", -106);
                if (var2 != null) {
                  AccountPayloadAndStartupSupport.field_a[3] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("subscription_cost_monthly,4", -128);
                if (null != var2) {
                  AccountPayloadAndStartupSupport.field_a[4] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("subscription_cost_monthly,5", -79);
                if (var2 != null) {
                  AccountPayloadAndStartupSupport.field_a[5] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("subscription_cost_monthly,6", -94);
                if (var2 != null) {
                  AccountPayloadAndStartupSupport.field_a[6] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("subscription_cost_monthly,7", -128);
                if (var2 != null) {
                  AccountPayloadAndStartupSupport.field_a[7] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("subscription_cost_monthly,8", -77);
                if (var2 != null) {
                  AccountPayloadAndStartupSupport.field_a[8] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("subscription_cost_monthly,9", -88);
                if (null != var2) {
                  AccountPayloadAndStartupSupport.field_a[9] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("subscription_cost_monthly,10", -120);
                if (var2 != null) {
                  AccountPayloadAndStartupSupport.field_a[10] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("subscription_cost_monthly,11", -101);
                if (var2 != null) {
                  AccountPayloadAndStartupSupport.field_a[11] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("subscription_cost_monthly,12", -84);
                if (var2 != null) {
                  AccountPayloadAndStartupSupport.field_a[12] = DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                var2 = ChessReplayButton.readNamedGameTextBytes("sentence_separator", -99);
                if (var2 != null) {
                  DualLinkDeque.decodeCp1252Bytes(-29410, var2);
                }
                LobbyAssetsAndRequests.field_c = null;
            }
            void run() {
                var3 = Chess.field_G;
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
                  stackIn_2592_0 = (RuntimeException) (var2_ref);
                  stackIn_2592_1 = new StringBuilder().append("gm.L(");
                  if (param0 == null) {
                    stackIn_2593_2 = "null";
                  } else {
                    stackIn_2593_2 = "{...}";
                  }
                  throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_2592_0), ((StringBuilder) (Object) stackIn_2592_1).append(stackIn_2593_2).append(',').append(param1).append(')').toString());
                }
                if (var3 != 0) {
                  stackIn_2601_0 = (!GameAppletShell.field_b);
                  GameAppletShell.field_b = stackIn_2601_0;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    public static void clearFrameTimerSupportReferences(int param0) {
        try {
          field_a = null;
          field_b = null;
          if (param0 != 6) {
            FrameTimer.isAllowedAccountNameCharacter(']', (byte) -50);
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "gm.K(" + param0 + ')');
        }
    }

    final int waitAndCountTicks(long param0, int param1) {
        long var4_long = 0L;
        RuntimeException var4 = null;
        int var6 = 0;
        int stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_long = this.getDelayMillis((byte) -84);
          var6 = -1 / ((param1 + 35) / 48);
          if (var4_long > 0L) {
            AudioVolumeAndLobbyText.sleepMillis(var4_long, (byte) 28);
          }
          stackIn_4_0 = this.advanceTicks(param0, 123);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var4), "gm.J(" + param0 + ',' + param1 + ')');
        }
    }

    abstract void resetTiming(byte param0);

    static {
        field_a = "You can ask to join this game";
    }
}
