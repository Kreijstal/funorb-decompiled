/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ToggleEndGameScreenAction implements MineEditorAction {
    static LoginMethodPreference field_d;
    static int field_c;
    static String field_b;
    static int[] field_a;

    public final void activateEditorAction(boolean param0) {
        boolean stackIn_4_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          stackIn_4_0 = !(SectorCacheStore.field_e);
          SectorCacheStore.field_e = stackIn_4_0;
          if (param0) {
            field_a = (int[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "li.B(" + param0 + ')');
        }
    }

    public final String getEditorActionLabel(byte param0) {
        String stackIn_1_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        try {
          var2_int = 82 / ((param0 + 33) / 62);
          stackIn_1_0 = "Toggle Drawing End Game Screen";
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "li.A(" + param0 + ')');
        }
    }

    final static void loadSharedInterfaceText(int param0, ResourceArchive param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2629_0;
            StringBuilder stackIn_2629_1;
            String stackIn_2630_2;
            boolean stackIn_2638_0;
            RuntimeException decompiledCaughtException;
            byte[] var2;
            RuntimeException var2_ref;
            int var3;
            int param0;
            ResourceArchive param1;
            boolean finished;
            ClientTextLoader(int initialParam0, ResourceArchive initialParam1) {
                this.param0 = initialParam0;
                this.param1 = initialParam1;
                this.stackIn_2629_0 = null;
                this.stackIn_2629_1 = null;
                this.stackIn_2630_2 = null;
                this.stackIn_2638_0 = false;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                QuickChatPhraseRepository.field_e = param1;
                var2 = PasswordValidator.loadNamedTextResourceBytes(-127, "loginm3");
                if (var2 != null) {
                  StripedProgressWidget.field_K = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(98, "loginm2");
                if (null != var2) {
                  FullscreenFocusCanvas.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9304);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9285, "loginm1");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9149, "idlemessage20min");
                if (null != var2) {
                  ClearRockEditorTool.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9366, "error_js5crc");
                if (var2 != null) {
                  ResizableModalDialog.field_N = FullscreenStatusDialog.decodeCp1252Bytes(var2, 52);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(82, "error_js5io");
                if (var2 != null) {
                  AccountConnectionResources.field_e = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(55, "error_js5connect_full");
                if (null != var2) {
                  MusicPatchEnvelope.field_k = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-111, "error_js5connect");
                if (var2 != null) {
                  IncomingGamePacketState.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9363, "login_gameupdated");
                if (var2 != null) {
                  AppletStartupSupport.field_e = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(90, "create_unable");
                if (var2 != null) {
                  HintAndKeyboardSupport.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(82, "create_ineligible");
                if (var2 != null) {
                  StartupMediaSupport.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, 19);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9307, "usernameprompt");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-124, "passwordprompt");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9250);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-118, "andagainprompt");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9261);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9303, "ticketing_read");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9384);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-122, "ticketing_ignore");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9329);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-124, "ticketing_oneunread");
                if (var2 != null) {
                  DialWidgetRenderer.field_g = FullscreenStatusDialog.decodeCp1252Bytes(var2, 62);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-107, "ticketing_xunread");
                if (var2 != null) {
                  SoftwareMesh.field_A = FullscreenStatusDialog.decodeCp1252Bytes(var2, 90);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-125, "ticketing_gotowebsite");
                if (var2 != null) {
                  ClientStartupSupport.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, 22);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9312, "ticketing_waitingformessages");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 113);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(87, "mu_chat_on");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-115, "mu_chat_friends");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-128, "mu_chat_off");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9269);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(56, "mu_chat_lobby");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 10);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9287, "mu_chat_public");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9206);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9294, "mu_chat_ignore");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 104);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-120, "mu_chat_tips");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-122, "mu_chat_game");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9310, "mu_chat_private");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 99);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-112, "mu_x_entered_game");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9201, "mu_x_joined_your_game");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9309);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-107, "mu_x_entered_other_game");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 20);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(27, "mu_x_left_lobby");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9373, "mu_x_lost_con");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9386);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(99, "mu_x_cannot_join_full");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9285);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-112, "mu_x_cannot_join_inprogress");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 68);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-128, "mu_x_declined_invite");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-125, "mu_x_withdrew_request");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -6);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(82, "mu_x_removed");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9174);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-106, "mu_x_dropped_out");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 64);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(42, "mu_entered_other_game");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(109, "mu_game_is_full");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9281, "mu_game_has_started");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9298);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(105, "mu_you_declined_invite");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9337);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(38, "mu_invite_withdrawn");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 58);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-113, "mu_request_declined");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -7);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-105, "mu_request_withdrawn");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(36, "mu_all_players_have_left");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-124, "mu_lobby_name");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9369, "mu_lobby_rating");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -6);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-106, "mu_lobby_friend_add");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9299);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9309, "mu_lobby_friend_rm");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-108, "mu_lobby_name_add");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9381);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(94, "mu_lobby_name_rm");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 83);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(108, "mu_lobby_location");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 74);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-124, "mu_gamelist_all_games");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9385, "mu_gamelist_status");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9221, "mu_gamelist_owner");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(54, "mu_gamelist_players");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9299);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-106, "mu_gamelist_avg_rating");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9372, "mu_gamelist_options");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9199, "mu_gamelist_elapsed_time");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 70);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9368, "mu_play_rated");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 43);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(27, "mu_create_unrated");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(17, "mu_options");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9303);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9304, "mu_options_whocanjoin");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 21);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-107, "mu_options_players");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9287);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9183, "mu_options_dontmind");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-111, "mu_options_allow_spectate");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9303, "mu_options_ratedgametype");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9387, "yes");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9387);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-104, "no");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 88);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-114, "mu_invite_players");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9244);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-126, "close");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9383);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(99, "add_x_to_friends");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9309);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9341, "add_x_to_ignore");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9342);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(57, "rm_x_from_friends");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9185);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(22, "rm_x_from_ignore");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 72);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-110, "send_pm_to_x");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 6);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9287, "send_qc_to_x");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 13);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-128, "send_pm");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(45, "invite_accept_xs_game");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -6);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-103, "invite_decline_xs_game");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 23);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9310, "join_xs_game");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-119, "join_request_xs_game");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9297);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(97, "join_withdraw_request_xs_game");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9382);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(80, "mu_gameopt_kick_x_from_this_game");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(19, "mu_gameopt_withdraw_invite_to_x");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 60);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9198, "mu_gameopt_accept_x_into_game");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9300);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-114, "mu_gameopt_reject_x_from_game");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 44);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-120, "mu_gameopt_invite_x_to_game");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9383);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(106, "report_x_for_abuse");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9309, "unable_to_send_message_password_a");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 59);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(52, "unable_to_send_message_password_b");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9160);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(20, "mu_chat_lobby_show_all");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 66);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(30, "mu_chat_lobby_friends_only");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 86);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-106, "mu_chat_lobby_friends");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 51);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9281, "mu_chat_lobby_hide");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 76);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-103, "mu_chat_game_show_all");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 40);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9271, "mu_chat_game_friends_only");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9375, "mu_chat_game_friends");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9301);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-111, "mu_chat_game_hide");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-128, "mu_chat_pm_show_all");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 79);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(32, "mu_chat_pm_friends_only");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9286);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-128, "mu_chat_pm_friends");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-110, "mu_chat_invisible_and_silent_mode");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 116);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(71, "you_have_been_removed_from_xs_game");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-112, "your_rating_is_x");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-105, "you_are_on_x_server");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(124, "rated_game");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9310);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9207, "unrated_game");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9372, "rated_game_tips");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(29, "searching_for_opponent_singular");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9386);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-122, "searching_for_opponents_plural");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 79);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-107, "find_opponent_singular");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-116, "find_opponents_plural");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 26);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9242, "rated_game_tips_setup_singular");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(71, "rated_game_tips_setup_plural");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9309);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(65, "waiting_to_start_hint");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-112, "your_game");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 114);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-114, "game_full");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9378, "join_requests_one");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 28);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-119, "join_requests_many");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 43);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-120, "xs_game");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 103);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-127, "waiting_for_x_to_start_game");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9203, "game_options_changed");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9235);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(71, "players_x_of_y");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 116);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-104, "message_lobby");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9232);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(47, "quickchat_lobby");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-125, "message_game");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 88);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(126, "message_team");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 32);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-123, "quickchat_game");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 78);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-121, "kick");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-111, "inviting_x");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9251);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-112, "x_wants_to_join");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9236);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(123, "accept");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9343);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(55, "reject");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9386);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(72, "invite");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(21, "status_concluded");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 41);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-107, "status_spectate");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-107, "status_playing");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 116);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(92, "status_join");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9299, "status_private");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(73, "status_full");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9301);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-110, "players_in_game");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9328);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(124, "you_are_invited_to_xs_game");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 98);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(118, "asking_to_join_xs_game");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 9);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(121, "who_can_join");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9154, "you_can_join");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9373, "you_can_ask_to_join");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(42, "you_cannot_join_in_progress");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-117, "you_can_spectate");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(95, "you_can_not_spectate");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9381);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(85, "spectate_xs_game");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-118, "hide_players_in_xs_game");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 59);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-125, "show_players_in_xs_game");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9276);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-118, "connecting_to_friend_server_twoline");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 66);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(17, "loading");
                if (var2 != null) {
                  BufferedSocket.field_e = FullscreenStatusDialog.decodeCp1252Bytes(var2, 33);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-127, "offline");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 21);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-113, "multiconst_invite_only");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 95);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-119, "multiconst_clan");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 43);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-103, "multiconst_friends");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(21, "multiconst_similar_rating");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-107, "multiconst_open");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 11);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(70, "no_options_available");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 10);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(38, "reportabuse");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 90);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9301, "presstabtochat");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(70, "pressf10toquickchat");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9168);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9300, "dob_chatdisabled");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 115);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9221, "dob_enterforchat");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-124, "tab_hidechattemporarily");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(43, "esc_cancelprivatemessage");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9178);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-108, "esc_cancelthisline");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-113, "privatequickchat_from_x");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9385);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9318, "privatequickchat_to_x");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9262);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(55, "privatechat_blankarea_explanation");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-111, "publicchat_unavailable_ratedgame");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 31);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(61, "privatechat_friend_offline");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-109, "privatechat_friend_notlisted");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 13);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(112, "chatviewscrolledup");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(96, "thisisrunescapeclan");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 9);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9163, "thisisrunescapeclan_notowner");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9146);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9143, "runescapeclan");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-110, "rated_membersonly");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9207, "gameopt_membersonly");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 3);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-106, "gameopt_1moreratedgame");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-128, "gameopt_moreratedgames");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9335);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-112, "gameopt_needrating");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9384);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(91, "gameopt_unratedonly");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9386);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(57, "gameopt_notunlocked");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 39);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(18, "gameopt_cannotbecombined1");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(27, "gameopt_cannotbecombined2");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9304);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9241, "gameopt_playernotmember");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(54, "gameopt_younotmember");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(122, "gameopt_playerneedsrating");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9216);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9315, "gameopt_youneedrating");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(111, "gameopt_playerneedsratedgames");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9262);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(123, "gameopt_youneedratedgames");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(122, "gameopt_playerneeds1ratedgame");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9386);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(30, "gameopt_youneed1ratedgame");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 60);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-113, "gameopt_playerhasntunlocked");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9382);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9227, "gameopt_youhaventunlocked");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-122, "gameopt_trychanging1");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(105, "gameopt_trychanging2");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 88);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(31, "gameopt_needchanging1");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9381, "gameopt_needchanging2");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9383);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-123, "gameopt_mightchange");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9158);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(78, "gameopt_playersdontqualify");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 105);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9162, "gameopt_playersdontqualify_selectgametab");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9377);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-106, "gameopt_unselectedoptions");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9364, "gameopt_pleaseselectoption1");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-117, "gameopt_pleaseselectoption2");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9373, "gameopt_badnumplayers");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(99, "gameopt_inviteplayers_or_trychanging1");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9387);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(105, "gameopt_inviteplayers_or_trychanging2");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9381);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(58, "gameopt_novalidcombos");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -3);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9365, "gameopt_pleasetrychanging");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 75);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-126, "ra_title");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9177);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9168, "ra_mutethisplayer");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 96);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-111, "ra_suggestmute");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-117, "ra_intro");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 82);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-111, "ra_intro_no_name");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9307, "ra_explanation");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 15);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(112, "rule_pillar_0");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9379, "rule_0_0");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(52, "rule_0_1");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(112, "rule_0_2");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(70, "rule_0_3");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9387);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-124, "rule_0_4");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9338);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-110, "rule_0_5");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9298);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9226, "rule_pillar_1");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(19, "rule_1_0");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -3);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(25, "rule_1_1");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(21, "rule_1_2");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9185, "rule_1_3");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9273, "rule_1_4");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9193);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-121, "rule_pillar_2");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(59, "rule_2_0");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-116, "rule_2_1");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-117, "rule_2_2");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(61, "createafreeaccount");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9139);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(57, "cancel");
                if (null != var2) {
                  LoadingTextAndAccountLabels.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9294);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(30, "pleaselogintoplay");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -8);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-105, "pleaselogin");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 106);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-115, "pleaselogin_member");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9383);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-114, "invaliduserorpass");
                if (var2 != null) {
                  PcmOutputWorker.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(98, "pleasetryagain");
                if (null != var2) {
                  MatchingFieldValidator.field_j = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(48, "pleasereenterpass");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-109, "playfreeversion");
                if (var2 != null) {
                  MembershipExpansionPanel.field_e = FullscreenStatusDialog.decodeCp1252Bytes(var2, -2);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(103, "reloadgame");
                if (null != var2) {
                  EncodedNameLoginCredentials.field_i = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(67, "toserverlist");
                if (var2 != null) {
                  HighscoreSubmission.field_q = FullscreenStatusDialog.decodeCp1252Bytes(var2, 84);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(62, "tocustomersupport");
                if (var2 != null) {
                  EmailValidationError.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9288, "changedisplayname");
                if (null != var2) {
                  RichTextLayout.field_k = FullscreenStatusDialog.decodeCp1252Bytes(var2, 41);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-111, "returntohomepage");
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9216, "justplay");
                if (null != var2) {
                  ArchiveLoadRequirement.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9362, "justplay_excl");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9302);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-122, "login");
                if (var2 != null) {
                  DelimitedTextField.field_o = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9383);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(69, "goback");
                if (null != var2) {
                  WeightedLruCache.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, 125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(108, "otheroptions");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9304);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(126, "proceed");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 19);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9272, "connectingtoserver");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 37);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-116, "pleasewait");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9275);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-104, "logging_in");
                if (var2 != null) {
                  LoginAndMineState.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, 14);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(39, "reconnect");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 115);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-127, "backtoerror");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9221);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(105, "pleasecheckinternet");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9381);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(87, "attemptingtoreconnect");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 80);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-108, "connectionlost_reconnecting");
                if (var2 != null) {
                  ArchiveProvider.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9299);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(114, "connectionlost_withreason");
                if (null != var2) {
                  UiWidget.field_r = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-118, "passwordverificationrequired");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 28);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-115, "invalidpass");
                if (var2 != null) {
                  PlaceMythEditorTool.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9386, "retry");
                if (var2 != null) {
                  SavedDataReadRequest.field_s = FullscreenStatusDialog.decodeCp1252Bytes(var2, 121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-119, "back");
                if (null != var2) {
                  WeightedLruCache.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, 73);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(116, "exitfullscreenmode");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 105);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-115, "quittowebsite");
                if (null != var2) {
                  DialogResizeStage.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, 73);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-114, "connectionrestored");
                if (null != var2) {
                  PlaceIceEditorTool.field_f = FullscreenStatusDialog.decodeCp1252Bytes(var2, 50);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(78, "warning_ifyouquit");
                if (null != var2) {
                  ClientStartupSupport.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9200);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(43, "warning_ifyouquitorleavepage");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 107);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(70, "resubscribe_withoutlosing_fs");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 78);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-107, "resubscribe_withoutlosing");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(86, "customersupport_withoutlosing_fs");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-112, "customersupport_withoutlosing");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9316);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(99, "js5help_withoutlosing_fs");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9301);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(123, "js5help_withoutlosing");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9225, "checkinternet_withoutlosing_fs");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 64);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(118, "checkinternet_withoutlosing");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 14);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9322, "create_intro");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9365, "create_sameaccounttip_unnamed");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9238);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-105, "dateofbirthprompt");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9218);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-121, "fetchingcountrylist");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-126, "countryprompt");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 27);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9188, "countrylisterror");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9383);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-109, "theonlypersonalquestions");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-117, "create_submittingdata");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9339);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-121, "check");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9381);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(71, "create_pleasechooseausername");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 75);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(20, "create_usernameblurb");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-123, "checkingavailability");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(91, "checking");
                if (var2 != null) {
                  ClientTextSupport.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, 51);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(92, "create_namealreadytaken");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9310);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9242, "create_sameaccounttip_named");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9284, "create_nosuggestions");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(21, "create_alternativelygoback");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9251);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-107, "create_available");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9384);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(115, "create_willnowshowtermsandconditions");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9380, "fetchingterms");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 104);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9310, "termserror");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 101);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-123, "create_iagree");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -8);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(19, "create_idisagree");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9286, "create_pleasescrolldowntoaccept");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 45);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-109, "create_linkaddress");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(89, "openinpopupwindow");
                if (null != var2) {
                  ExpansionPanelState.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, 0);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(17, "create");
                if (null != var2) {
                  MusicPatchNode.field_r = FullscreenStatusDialog.decodeCp1252Bytes(var2, 71);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-116, "create_pleasechooseapassword");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9247);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-123, "create_passwordblurb");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 19);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-120, "create_nevergivepassword");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 54);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(54, "creatingyouraccount");
                if (null != var2) {
                  FillOilEditorTool.field_e = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9253);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-127, "create_youmustaccept");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9304);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9362, "create_passwordsdifferent");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(57, "create_success");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 1);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-110, "day");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(67, "month");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 79);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-103, "year");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(49, "monthnames,0");
                if (var2 != null) {
                  IntrusiveDequeCursor.field_a[0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 73);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9286, "monthnames,1");
                if (null != var2) {
                  IntrusiveDequeCursor.field_a[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-121, "monthnames,2");
                if (var2 != null) {
                  IntrusiveDequeCursor.field_a[2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9374, "monthnames,3");
                if (null != var2) {
                  IntrusiveDequeCursor.field_a[3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(75, "monthnames,4");
                if (var2 != null) {
                  IntrusiveDequeCursor.field_a[4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 18);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-112, "monthnames,5");
                if (null != var2) {
                  IntrusiveDequeCursor.field_a[5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(57, "monthnames,6");
                if (var2 != null) {
                  IntrusiveDequeCursor.field_a[6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(52, "monthnames,7");
                if (var2 != null) {
                  IntrusiveDequeCursor.field_a[7] = FullscreenStatusDialog.decodeCp1252Bytes(var2, DefaultTextWidgetRenderer.bitwiseXor(param0, 9293));
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-107, "monthnames,8");
                if (var2 != null) {
                  IntrusiveDequeCursor.field_a[8] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-109, "monthnames,9");
                if (var2 != null) {
                  IntrusiveDequeCursor.field_a[9] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 4);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(107, "monthnames,10");
                if (var2 != null) {
                  IntrusiveDequeCursor.field_a[10] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-103, "monthnames,11");
                if (null != var2) {
                  IntrusiveDequeCursor.field_a[11] = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9380);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-115, "create_welcome");
                if (null != var2) {
                  MineMenuInitialization.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, 125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(30, "create_u13_welcome");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-106, "create_createanaccount");
                if (var2 != null) {
                  LoadingTextAndAccountLabels.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9229);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(86, "create_username");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-124, "create_displayname");
                if (null != var2) {
                  PcmResampler.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, 122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(106, "create_password");
                if (null != var2) {
                  PlaceEffluviumOreEditorTool.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9377);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9236, "create_password_confirm");
                if (var2 != null) {
                  DirectByteStorage.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, 111);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9239, "create_email");
                if (var2 != null) {
                  ChatHistoryEntry.field_i = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9331);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(86, "create_email_confirm");
                if (var2 != null) {
                  MidiPcmStream.field_cb = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9178);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(39, "create_age");
                if (var2 != null) {
                  EmailLoginCredentials.field_j = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-112, "create_u13_email");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(36, "create_u13_email_confirm");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 7);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9381, "create_dob");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9308, "create_country");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-103, "create_alternatives_header");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9261);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(46, "create_alternatives_select");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 80);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-117, "create_suggestions");
                if (null != var2) {
                  AgeValidator.field_i = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(60, "create_more_suggestions");
                if (null != var2) {
                  ReflectionCheckRequest.field_t = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9299);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-126, "create_select_alternative");
                if (null != var2) {
                  DiskArchiveRequest.field_I = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(90, "create_optin_news");
                if (null != var2) {
                  MinerMarket.field_x = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9373, "create_agreeterms");
                if (var2 != null) {
                  ClientStartupSupport.field_g = FullscreenStatusDialog.decodeCp1252Bytes(var2, 78);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9302, "create_u13terms");
                if (null != var2) {
                  PlaceEffluviumOreEditorTool.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, 86);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9221, "login_username_email");
                if (null != var2) {
                  MouseWheelInput.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, 124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(40, "login_username");
                if (var2 != null) {
                  FillWaterEditorTool.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, 119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-127, "login_email");
                if (var2 != null) {
                  QuickChatParameterType.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, 81);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-116, "login_username_tooltip");
                if (var2 != null) {
                  ClientTextSupport.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, 55);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(83, "login_password_tooltip");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9339);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(94, "login_login_tooltip");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 72);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-123, "login_create_tooltip");
                if (null != var2) {
                  AccountTextSupport.field_f = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-114, "login_justplay_tooltip");
                if (var2 != null) {
                  ClientConnectionSupport.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, 49);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9158, "login_back_tooltip");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 32);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9183, "login_no_displayname");
                if (null != var2) {
                  BufferedRandomAccessFile.field_l = FullscreenStatusDialog.decodeCp1252Bytes(var2, 59);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9308, "create_username_tooltip");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 64);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9313, "create_username_hint");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-115, "create_displayname_tooltip");
                if (var2 != null) {
                  ImageProducerRasterBuffer.field_l = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(127, "create_displayname_hint");
                if (var2 != null) {
                  SpriteState.field_w = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9187);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9327, "create_password_tooltip");
                if (var2 != null) {
                  UiWidget.field_C = FullscreenStatusDialog.decodeCp1252Bytes(var2, 81);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-106, "create_password_hint");
                if (var2 != null) {
                  MidiPcmStream.field_E = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(22, "create_password_confirm_tooltip");
                if (var2 != null) {
                  AchievementSubmission.field_v = FullscreenStatusDialog.decodeCp1252Bytes(var2, 67);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(90, "create_email_tooltip");
                if (null != var2) {
                  DialogMessagePane.field_I = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9378);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-116, "create_email_confirm_tooltip");
                if (var2 != null) {
                  GameTextResources.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, 14);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-117, "create_age_tooltip");
                if (null != var2) {
                  SocketArchiveNetworkClient.field_t = FullscreenStatusDialog.decodeCp1252Bytes(var2, 105);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-104, "create_optin_news_tooltip");
                if (null != var2) {
                  MineProgressSupport.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, 118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-124, "create_u13_email_tooltip");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -7);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-123, "create_u13_email_confirm_tooltip");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(110, "create_dob_tooltip");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9386);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(71, "create_country_tooltip");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 72);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(89, "create_optin_tooltip");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-112, "create_continue");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9332);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-121, "create_username_unavailable");
                if (null != var2) {
                  ModalDialogHost.field_L = FullscreenStatusDialog.decodeCp1252Bytes(var2, 67);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(38, "create_username_available");
                if (var2 != null) {
                  GameTextResources.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, 50);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(116, "create_alert_namelength");
                if (var2 != null) {
                  AppletStartupSupport.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-124, "create_alert_namechars");
                if (null != var2) {
                  CheckboxWidget.field_K = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9304);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-106, "create_alert_nameleadingspace");
                if (null != var2) {
                  FillOilEditorTool.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-118, "create_alert_doublespace");
                if (null != var2) {
                  AccountNameRules.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9218, "create_alert_passchars");
                if (var2 != null) {
                  ArchiveSourceManager.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, 42);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(82, "create_alert_passrepeated");
                if (null != var2) {
                  AccountNameRules.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-116, "create_alert_passlength");
                if (var2 != null) {
                  MineGridAndClientState.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-117, "create_alert_passcontainsname");
                if (null != var2) {
                  MineEditorShortcut.field_r = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9275);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-104, "create_alert_passcontainsemail");
                if (var2 != null) {
                  LoginMethodPreference.field_e = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(23, "create_alert_passcontainsname_partial");
                if (null != var2) {
                  MineFluidGrid.field_f = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9133);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(71, "create_alert_checkname");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 16);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9188, "create_alert_invalidemail");
                if (var2 != null) {
                  LoginCredentials.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(110, "create_alert_email_unavailable");
                if (var2 != null) {
                  ClientNoticeAndMouseSupport.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9311);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(39, "create_alert_invaliddate");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9303);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-111, "create_alert_invalidage");
                if (var2 != null) {
                  CrossfadingMidiPcmStream.field_r = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-118, "create_alert_yearrange");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9384);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(46, "create_alert_mismatch");
                if (null != var2) {
                  PacketBuffer.field_q = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9294, "create_passwordvalid");
                if (null != var2) {
                  EmailValidationError.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, 21);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-123, "create_emailvalid");
                if (null != var2) {
                  MineResultsProcessor.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(104, "create_account_success");
                if (var2 != null) {
                  AccountStatusText.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, 53);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9387, "invalid_name");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(39, "cannot_add_yourself");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(49, "unable_to_add_friend");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-127, "unable_to_add_ignore");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(35, "unable_to_delete_friend");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9274);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(84, "unable_to_delete_ignore");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(66, "friendlistfull");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 106);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(42, "friendlistdupe");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 102);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9296, "friendnotfound");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 76);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9289, "ignorelistfull");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(37, "ignorelistdupe");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9370, "ignorenotfound");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 26);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9364, "removeignorefirst");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(111, "removefriendfirst");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-120, "enterfriend_add");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9311, "enterfriend_del");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9381);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-111, "enterignore_add");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(52, "enterignore_del");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9261);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(98, "text_removed_from_game");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-103, "text_lobby_pleaselogin_free");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(123, "opengl");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9142);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9381, "sse");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-128, "purejava");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9290, "waitingfor_graphics");
                if (var2 != null) {
                  HuffmanDecoder.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, 27);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(74, "waitingfor_models");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-109, "waitingfor_fonts");
                if (null != var2) {
                  GameCanvas.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9207, "waitingfor_soundeffects");
                if (var2 != null) {
                  ModalDialogHost.field_M = FullscreenStatusDialog.decodeCp1252Bytes(var2, 54);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9287, "waitingfor_music");
                if (null != var2) {
                  ValidationStatusWidget.field_X = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-117, "waitingfor_instruments");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9376, "waitingfor_levels");
                if (null != var2) {
                  NameSuggestionsPanel.field_P = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9370, "waitingfor_extradata");
                if (null != var2) {
                  FullscreenFocusCanvas.field_e = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9309);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9365, "waitingfor_languages");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 11);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-117, "waitingfor_textures");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-111, "waitingfor_animations");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 116);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(59, "loading_graphics");
                if (var2 != null) {
                  ShowMinerAndLightAction.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, 110);
                }
                if (param0 != 9259) {
                  ToggleEndGameScreenAction.clearLocalizationSupportReferences((byte) -25);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9233, "loading_models");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 60);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(84, "loading_fonts");
                if (var2 != null) {
                  AccountDialogHostState.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9300);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(18, "loading_soundeffects");
                if (null != var2) {
                  MeshMaterial.field_f = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(80, "loading_music");
                if (null != var2) {
                  MineSplashSound.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, 51);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9372, "loading_instruments");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9380);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(102, "loading_levels");
                if (null != var2) {
                  NamedRgbSpriteLoader.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, 97);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-109, "loading_extradata");
                if (var2 != null) {
                  LoginCredentialKind.field_f = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9135);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9362, "loading_languages");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 113);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(41, "loading_textures");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 73);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-105, "loading_animations");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 54);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-115, "unpacking_graphics");
                if (null != var2) {
                  DialWidgetRenderer.field_e = FullscreenStatusDialog.decodeCp1252Bytes(var2, 9);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9199, "unpacking_models");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9384);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-115, "unpacking_soundeffects");
                if (null != var2) {
                  ClearRockEditorTool.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9300, "unpacking_music");
                if (null != var2) {
                  AccountRegistrationPanel.field_S = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(104, "unpacking_levels");
                if (var2 != null) {
                  RadialSelectorWidget.field_T = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9308, "unpacking_languages");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 80);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-118, "unpacking_animations");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9311);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9169, "unpacking_toolkit");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 96);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9368, "instructions");
                if (var2 != null) {
                  MusicPatch.field_w = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-117, "tutorial");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-112, "playtutorial");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(46, "sound_colon");
                if (null != var2) {
                  MusicPatchEnvelope.field_i = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9219);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-107, "music_colon");
                if (null != var2) {
                  ModalDialog.field_M = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9147);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-104, "fullscreen");
                if (var2 != null) {
                  AlternateEncodedNameLoginCredentials.field_p = FullscreenStatusDialog.decodeCp1252Bytes(var2, -6);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-108, "screensize");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(31, "highscores");
                if (var2 != null) {
                  FillWaterEditorTool.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9286);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(69, "rankings");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9304);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-125, "achievements");
                if (var2 != null) {
                  ArchiveRequest.field_u = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9385, "achievementsthisgame");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-110, "achievementsthissession");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(80, "watchintroduction");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(27, "quit");
                if (null != var2) {
                  MineEquipmentState.field_e = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(90, "login_createaccount");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 3);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-126, "tohighscores");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 11);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-126, "returntomainmenu");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 101);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(108, "returntopausemenu");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(72, "returntooptionsmenu_notpaused");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(21, "mainmenu");
                if (var2 != null) {
                  LoadingProgressSupport.field_v = FullscreenStatusDialog.decodeCp1252Bytes(var2, 42);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-124, "pausemenu");
                if (var2 != null) {
                  MineScoreAndPlayerAssets.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9226, "optionsmenu_notpaused");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-114, "menu");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9386, "selectlevel");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9256);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9177, "nextlevel");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9340);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-119, "startgame");
                if (null != var2) {
                  IterableNodeHashTable.field_e = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9306, "newgame");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(83, "resumegame");
                if (var2 != null) {
                  PlaceWalrusEditorTool.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, 92);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-104, "resumetutorial");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 45);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9284, "skip");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-120, "skiptutorial");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9299);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(45, "skipending");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9304);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-111, "restartlevel");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9329);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9366, "endtest");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(55, "endgame");
                if (var2 != null) {
                  ActiveDialogState.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, 46);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-103, "endtutorial");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 16);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-108, "ok");
                if (var2 != null) {
                  AccountStatusText.field_c = FullscreenStatusDialog.decodeCp1252Bytes(var2, 20);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(89, "on");
                if (var2 != null) {
                  MineSplashSound.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                var2 = PasswordValidator.loadNamedTextResourceBytes(-104, "off");
                if (var2 != null) {
                  MineDebrisParticles.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(75, "previous");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9297);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-119, "prev");
                if (var2 != null) {
                  EmailAvailabilityQuery.field_e = FullscreenStatusDialog.decodeCp1252Bytes(var2, -9);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9284, "next");
                if (null != var2) {
                  SocketConnector.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, 41);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(123, "graphics_colon");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-120, "hotseatmultiplayer");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 31);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(123, "entermultiplayerlobby");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 91);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-118, "singleplayergame");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 108);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-116, "returntogame");
                if (var2 != null) {
                  NetworkArchiveRequest.field_K = FullscreenStatusDialog.decodeCp1252Bytes(var2, 52);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(48, "endgameresign");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 112);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(111, "offerdraw");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9364, "canceldraw");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(112, "acceptdraw");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 49);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9382, "resign");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9387);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-127, "returntolobby");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 31);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-106, "cont");
                if (null != var2) {
                  StrongCacheValueEntry.field_A = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(26, "continue_spectating");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 102);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(29, "messages");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9378);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(35, "graphics_fastest");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-107, "graphics_medium");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9283);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-121, "graphics_best");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(122, "graphics_directx");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 87);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(42, "graphics_opengl");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 50);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9309, "graphics_java");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(48, "graphics_quality_high");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 84);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(52, "graphics_quality_low");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9372, "graphics_mode");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 9);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(18, "graphics_quality");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9340);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(29, "mode");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 9);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-127, "quality");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(40, "keys");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-120, "objective");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-128, "currentobjective");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 59);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-126, "pressescforpausemenu");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -4);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-103, "pressescforpausemenuortoskiptutorial");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9168);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9380, "pressescforoptionsmenu_doesntpause");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9136);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9373, "pressescforoptionsmenu_doesntpause_short");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 41);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-103, "powerups");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-115, "latestlevel_suffix");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9234, "unreachedlevel_name");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-123, "unreachedlevel_cannotplayreason");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-122, "unreachedlevel_cannotplayreason_shorter");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9367, "unreachedworld_cannotplayreason");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 79);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-118, "memberslevel_name");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9304);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-119, "memberslevel_cannotplayreason");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(48, "membersworld_cannotplayreason");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9171);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(51, "unreachedlevel_createtip");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -2);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9245, "unreachedlevel_createtip_line1");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-114, "unreachedlevel_createtip_line2");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9178);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(50, "unreachedlevel_logintip");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 116);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9301, "memberslevel_logintip");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(70, "displayname_none");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 22);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-123, "levelxofy1");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9299, "levelxofy2");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 103);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-119, "levelxofy");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 3);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-120, "ingame_level");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 86);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-125, "mouseoveranicon");
                if (null != var2) {
                  PlaceDiamondOreEditorTool.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(118, "notyetachieved");
                if (null != var2) {
                  MinerMarket.field_e = FullscreenStatusDialog.decodeCp1252Bytes(var2, 66);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-121, "achieved");
                if (var2 != null) {
                  ClientNoticeAndMouseSupport.field_f = FullscreenStatusDialog.decodeCp1252Bytes(var2, 51);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-126, "orbpoints");
                if (null != var2) {
                  DelimitedTextRecord.field_q = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(120, "orbcoins");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9147, "orbpoints_colon");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9261);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9306, "orbcoins_colon");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 94);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-105, "achieved_colon_description");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9385);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-108, "secretachievement");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 111);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-109, "no_highscores");
                if (null != var2) {
                  ClientConnectionState.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-104, "hs_name");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9274);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-111, "hs_level");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 20);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(57, "hs_fromlevel");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(78, "hs_tolevel");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9386);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(25, "hs_score");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 2);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-108, "hs_end");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9369, "ingame_score");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9225, "score_colon");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 90);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(84, "mp_leavegame");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9379);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9265, "mp_offerrematch");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 73);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-116, "mp_offerrematch_unrated");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9297);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9307, "mp_acceptrematch");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9301);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9189, "mp_acceptrematch_unrated");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 83);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(86, "mp_cancelrematch");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-127, "mp_cancelrematch_unrated");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 8);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-105, "mp_rematchnewgame");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(56, "mp_rematchnewgame_unrated");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(35, "mp_x_wantstodraw");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9238);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(88, "mp_x_offersrematch");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 25);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-111, "mp_x_offersrematch_unrated");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 78);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-113, "mp_youofferrematch");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9243);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9303, "mp_youofferrematch_unrated");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 23);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-111, "mp_youofferdraw");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-115, "mp_youresigned");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9299);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9328, "mp_youresigned_rematch");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 89);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(51, "mp_x_hasresignedandleft");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9322);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9283, "mp_x_hasresigned_rematch");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9202);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-116, "mp_x_hasresigned");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9300);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9305, "mp_x_hasleft");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9297, "mp_x_haswon");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9371, "mp_youhavewon");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9271);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-126, "mp_gamedrawn");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9373, "mp_timeremaining");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 100);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(71, "mp_x_turn");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9386);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(48, "mp_yourturn");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9233);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(74, "gameover");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 12);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(113, "mp_hidechat");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9304);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9307, "mp_showchat_nounread");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9323);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(98, "mp_showchat_unread1");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9383);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9288, "mp_showchat_unread2");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9303);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9291, "click_to_quickchat");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9328, "autorespond");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9306);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(76, "quickchat_help");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(83, "quickchat_help_title");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9336);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-116, "quickchat_shortcut_help,0");
                if (null != var2) {
                  ChatHistoryEntry.field_l[0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -3);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9332, "quickchat_shortcut_help,1");
                if (var2 != null) {
                  ChatHistoryEntry.field_l[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 10);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(110, "quickchat_shortcut_help,2");
                if (null != var2) {
                  ChatHistoryEntry.field_l[2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 68);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(117, "quickchat_shortcut_help,3");
                if (var2 != null) {
                  ChatHistoryEntry.field_l[3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 50);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(61, "quickchat_shortcut_help,4");
                if (var2 != null) {
                  ChatHistoryEntry.field_l[4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(111, "quickchat_shortcut_help,5");
                if (null != var2) {
                  ChatHistoryEntry.field_l[5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 110);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-110, "quickchat_shortcut_keys,0");
                if (null != var2) {
                  LoadingProgressSupport.field_u[0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9155);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9386, "quickchat_shortcut_keys,1");
                if (var2 != null) {
                  LoadingProgressSupport.field_u[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9362, "quickchat_shortcut_keys,2");
                if (var2 != null) {
                  LoadingProgressSupport.field_u[2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-125, "quickchat_shortcut_keys,3");
                if (var2 != null) {
                  LoadingProgressSupport.field_u[3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-114, "quickchat_shortcut_keys,4");
                if (var2 != null) {
                  LoadingProgressSupport.field_u[4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 45);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-117, "quickchat_shortcut_keys,5");
                if (var2 != null) {
                  LoadingProgressSupport.field_u[5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, DefaultTextWidgetRenderer.bitwiseXor(param0, -9259));
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9269, "keychar_the_character_under_questionmark");
                if (var2 != null) {
                  AccountDialogHostState.decodeCp1252Byte(false, var2[0]);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(113, "rating_noratings");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 14);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9308, "rating_rating");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9227);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-121, "rating_played");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(18, "rating_won");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9309);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9135, "rating_lost");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-115, "rating_drawn");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9176, "benefits_fullscreen");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 102);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9227, "benefits_noadverts");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9230);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9286, "benefits_price");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9298);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9386, "members_expansion_benefits,0");
                if (null != var2) {
                  SavedDataReadRequest.field_o[0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9221, "members_expansion_benefits,1");
                if (var2 != null) {
                  SavedDataReadRequest.field_o[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(18, "members_expansion_benefits,2");
                if (var2 != null) {
                  SavedDataReadRequest.field_o[2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 7);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(57, "members_expansion_price_top");
                if (null != var2) {
                  MineDebrisParticle.field_s = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9302);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-125, "members_expansion_price_bottom");
                if (var2 != null) {
                  OutgoingGamePacketState.field_e = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9370, "reconnect_lost_seq,0");
                if (var2 != null) {
                  MineMenuInitialization.field_c[0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9262);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9380, "reconnect_lost_seq,1");
                if (var2 != null) {
                  MineMenuInitialization.field_c[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 111);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(72, "reconnect_lost_seq,2");
                if (null != var2) {
                  MineMenuInitialization.field_c[2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9287, "reconnect_lost_seq,3");
                if (var2 != null) {
                  MineMenuInitialization.field_c[3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-120, "reconnect_lost");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9273);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(50, "reconnect_restored");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9379);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(122, "reconnect_please_check");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -6);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-113, "reconnect_wait");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(92, "reconnect_retry");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9238, "reconnect_resume");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 52);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(77, "reconnect_or");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-110, "reconnect_exitfs");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(67, "reconnect_exitfs_quit");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -6);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(86, "reconnect_quit");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9164, "reconnect_check_fs");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 38);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-124, "reconnect_check_nonfs");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(90, "fs_accept_beforeaccept");
                if (var2 != null) {
                  NanoFrameTimer.field_f = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-107, "fs_button_accept");
                if (null != var2) {
                  PlaceGoldOreEditorTool.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, 1);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(54, "fs_accept_afteraccept");
                if (null != var2) {
                  CanvasSupport.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9245);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9158, "fs_button_cancel");
                if (null != var2) {
                  PlaceEffluviumOreEditorTool.field_f = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(91, "fs_accept_aftercancel");
                if (null != var2) {
                  LoginDialogSupport.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, 127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9228, "fs_accept_countdown_sing");
                if (var2 != null) {
                  MineAchievementDescriptions.field_h = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9379);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(95, "fs_accept_countdown_pl");
                if (null != var2) {
                  MineMenuRenderSupport.field_e = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(52, "fs_nonmember");
                if (null != var2) {
                  IntrusiveDeque.field_a = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-115, "fs_button_close");
                if (var2 != null) {
                  AccountServiceResult.field_f = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(38, "fs_button_members");
                if (var2 != null) {
                  MeshMaterial.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(54, "fs_unavailable");
                if (null != var2) {
                  ShowMinerAndLightAction.field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, 22);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9364, "fs_unavailable_try_signed_applet");
                if (var2 != null) {
                  PlaceIceEditorTool.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(91, "fs_focus");
                if (null != var2) {
                  SoundCache.field_f = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9294, "fs_focus_or_resolution");
                if (null != var2) {
                  StatefulWidgetRenderer.field_s = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-123, "fs_timeout");
                if (null != var2) {
                  Bzip2State.field_F = FullscreenStatusDialog.decodeCp1252Bytes(var2, 118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(47, "fs_button_tryagain");
                if (var2 != null) {
                  field_b = FullscreenStatusDialog.decodeCp1252Bytes(var2, 51);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9219, "graphics_ui_fs_countdown");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 14);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9283, "mb_caption_title");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9246, "mb_including_gamename");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-126, "mb_full_access_1");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9244);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9223, "mb_full_access_2");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(93, "mb_achievement_count_1");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9385);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-109, "mb_achievement_count_2");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(66, "mb_exclusive_1");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9193, "mb_exclusive_2");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(105, "me_extra_benefits");
                if (null != var2) {
                  StatefulWidgetRenderer.field_z = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-117, "hs_friend_tip");
                if (null != var2) {
                  LabeledWidgetContainer.field_N = FullscreenStatusDialog.decodeCp1252Bytes(var2, 68);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9286, "hs_friend_tip_multi");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ -9297);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-104, "hs_mode_name,0");
                if (var2 != null) {
                  SpriteFrameLoader.field_c[0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-120, "hs_mode_name,1");
                if (var2 != null) {
                  SpriteFrameLoader.field_c[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 102);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9152, "hs_mode_name,2");
                if (null != var2) {
                  SpriteFrameLoader.field_c[2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, DefaultTextWidgetRenderer.bitwiseXor(param0, -9310));
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9378, "rating_mode_name,0");
                if (null != var2) {
                  EmailValidationError.field_a[0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9239, "rating_mode_name,1");
                if (null != var2) {
                  EmailValidationError.field_a[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 103);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-104, "rating_mode_long_name,0");
                if (var2 != null) {
                  TextLayout.field_a[0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, DefaultTextWidgetRenderer.bitwiseXor(param0, -9311));
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(95, "rating_mode_long_name,1");
                if (var2 != null) {
                  TextLayout.field_a[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 99);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9387, "graphics_config_fixed_size");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 14);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(63, "graphics_config_resizable");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 106);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(73, "graphics_config_fullscreen");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(78, "graphics_config_done");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-104, "graphics_config_apply");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9383);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9138, "graphics_config_title");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 74);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(86, "graphics_config_instruction");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9151);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(91, "graphics_config_need_memory");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -5);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-114, "pleasewait_dotdotdot");
                if (null != var2) {
                  MineMenuBackdrop.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, 43);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9288, "serviceunavailable");
                if (null != var2) {
                  MineMenuRenderSupport.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, 30);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9365, "createtouse");
                if (null != var2) {
                  ArchiveProvider.field_d = FullscreenStatusDialog.decodeCp1252Bytes(var2, 23);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-115, "achievementsoffline");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 ^ 9238);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ 9312, "warning");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9220, "DEFAULT_PLAYER_NAME");
                if (null != var2) {
                  RichTextLayout.field_r = FullscreenStatusDialog.decodeCp1252Bytes(var2, -121);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(85, "mustlogin1");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9145, "mustlogin2,1");
                if (var2 != null) {
                  EditableTextField.field_N[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -120);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-128, "mustlogin2,2");
                if (null != var2) {
                  EditableTextField.field_N[2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9380);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-125, "mustlogin2,3");
                if (var2 != null) {
                  EditableTextField.field_N[3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9370, "mustlogin2,4");
                if (null != var2) {
                  EditableTextField.field_N[4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-127, "mustlogin2,5");
                if (var2 != null) {
                  EditableTextField.field_N[5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, DefaultTextWidgetRenderer.bitwiseXor(param0, 9246));
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-105, "mustlogin2,6");
                if (var2 != null) {
                  EditableTextField.field_N[6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 20);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-109, "mustlogin2,7");
                if (var2 != null) {
                  EditableTextField.field_N[7] = FullscreenStatusDialog.decodeCp1252Bytes(var2, DefaultTextWidgetRenderer.bitwiseXor(param0, -9299));
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-109, "mustlogin3,1");
                if (var2 != null) {
                  MusicPatchPcmStream.field_C[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 26);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-106, "mustlogin3,2");
                if (null != var2) {
                  MusicPatchPcmStream.field_C[2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 43);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9302, "mustlogin3,3");
                if (null != var2) {
                  MusicPatchPcmStream.field_C[3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -119);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9362, "mustlogin3,4");
                if (null != var2) {
                  MusicPatchPcmStream.field_C[4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-125, "mustlogin3,5");
                if (null != var2) {
                  MusicPatchPcmStream.field_C[5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9377);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9161, "mustlogin3,6");
                if (null != var2) {
                  MusicPatchPcmStream.field_C[6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9241);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 ^ -9294, "mustlogin3,7");
                if (var2 != null) {
                  MusicPatchPcmStream.field_C[7] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(88, "discard");
                if (var2 != null) {
                  NetworkArchiveRequest.field_E = FullscreenStatusDialog.decodeCp1252Bytes(var2, 28);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-119, "mustlogin4,1");
                if (null != var2) {
                  DiskCacheWorker.field_f[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -128);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-128, "mustlogin4,2");
                if (var2 != null) {
                  DiskCacheWorker.field_f[2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 19);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(33, "mustlogin4,3");
                if (null != var2) {
                  DiskCacheWorker.field_f[3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -124);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9213, "mustlogin4,4");
                if (null != var2) {
                  DiskCacheWorker.field_f[4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(116, "mustlogin4,5");
                if (var2 != null) {
                  DiskCacheWorker.field_f[5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -122);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(41, "mustlogin4,6");
                if (null != var2) {
                  DiskCacheWorker.field_f[6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9380, "mustlogin4,7");
                if (var2 != null) {
                  DiskCacheWorker.field_f[7] = FullscreenStatusDialog.decodeCp1252Bytes(var2, DefaultTextWidgetRenderer.bitwiseXor(param0, 9228));
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(param0 - 9365, "mustlogin_notloggedin");
                if (var2 != null) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 110);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-111, "mustlogin_alternate,1");
                if (var2 != null) {
                  EmailValidationError.field_d[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -123);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-108, "mustlogin_alternate,2");
                if (var2 != null) {
                  EmailValidationError.field_d[2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, DefaultTextWidgetRenderer.bitwiseXor(param0, -9299));
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(65, "mustlogin_alternate,3");
                if (var2 != null) {
                  EmailValidationError.field_d[3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 49);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(75, "mustlogin_alternate,4");
                if (var2 != null) {
                  EmailValidationError.field_d[4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-116, "mustlogin_alternate,5");
                if (null != var2) {
                  EmailValidationError.field_d[5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 17);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-109, "mustlogin_alternate,6");
                if (null != var2) {
                  EmailValidationError.field_d[6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -125);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(106, "mustlogin_alternate,7");
                if (null != var2) {
                  EmailValidationError.field_d[7] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -127);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-115, "subscription_cost_monthly,0");
                if (var2 != null) {
                  ShowMinerAndLightAction.field_a[0] = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9383);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-107, "subscription_cost_monthly,1");
                if (var2 != null) {
                  ShowMinerAndLightAction.field_a[1] = FullscreenStatusDialog.decodeCp1252Bytes(var2, DefaultTextWidgetRenderer.bitwiseXor(param0, 9329));
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-112, "subscription_cost_monthly,2");
                if (var2 != null) {
                  ShowMinerAndLightAction.field_a[2] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 61);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-126, "subscription_cost_monthly,3");
                if (var2 != null) {
                  ShowMinerAndLightAction.field_a[3] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 84);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(92, "subscription_cost_monthly,4");
                if (var2 != null) {
                  ShowMinerAndLightAction.field_a[4] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -118);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(114, "subscription_cost_monthly,5");
                if (null != var2) {
                  ShowMinerAndLightAction.field_a[5] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 76);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(24, "subscription_cost_monthly,6");
                if (null != var2) {
                  ShowMinerAndLightAction.field_a[6] = FullscreenStatusDialog.decodeCp1252Bytes(var2, DefaultTextWidgetRenderer.bitwiseXor(param0, 9247));
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-126, "subscription_cost_monthly,7");
            }
            void loadSubscriptionText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  ShowMinerAndLightAction.field_a[7] = FullscreenStatusDialog.decodeCp1252Bytes(var2, param0 - 9232);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(28, "subscription_cost_monthly,8");
                if (var2 != null) {
                  ShowMinerAndLightAction.field_a[8] = FullscreenStatusDialog.decodeCp1252Bytes(var2, DefaultTextWidgetRenderer.bitwiseXor(param0, 9277));
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-109, "subscription_cost_monthly,9");
                if (null != var2) {
                  ShowMinerAndLightAction.field_a[9] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 0);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-104, "subscription_cost_monthly,10");
                if (null != var2) {
                  ShowMinerAndLightAction.field_a[10] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 48);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(108, "subscription_cost_monthly,11");
                if (null != var2) {
                  ShowMinerAndLightAction.field_a[11] = FullscreenStatusDialog.decodeCp1252Bytes(var2, 78);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(-108, "subscription_cost_monthly,12");
                if (null != var2) {
                  ShowMinerAndLightAction.field_a[12] = FullscreenStatusDialog.decodeCp1252Bytes(var2, -126);
                }
                var2 = PasswordValidator.loadNamedTextResourceBytes(108, "sentence_separator");
                if (null != var2) {
                  FullscreenStatusDialog.decodeCp1252Bytes(var2, 43);
                }
                QuickChatPhraseRepository.field_e = null;
            }
            void run() {
                var3 = MinerDisturbance.field_ab;
                try {
                  loadLoginLobbyAndChatText();
                  if (finished) return;
                  loadAccountFormsAndLoadingText();
                  if (finished) return;
                  loadMatchDisplayAndMembershipText();
                  if (finished) return;
                  loadSubscriptionText();
                  if (finished) return;
                } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var2_ref = decompiledCaughtException;
                  stackIn_2629_0 = (RuntimeException) (var2_ref);
                  stackIn_2629_1 = new StringBuilder().append("li.D(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_2630_2 = "null";
                  } else {
                    stackIn_2630_2 = "{...}";
                  }
                  throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_2629_0), ((StringBuilder) (Object) stackIn_2629_1).append(stackIn_2630_2).append(')').toString());
                }
                if (var3 != 0) {
                  stackIn_2638_0 = (!GameAppletShell.field_h);
                  GameAppletShell.field_h = stackIn_2638_0;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    public static void clearLocalizationSupportReferences(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          field_a = null;
          if (param0 > -76) {
            field_a = (int[]) null;
          }
          field_d = null;
          field_b = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1), "li.C(" + param0 + ')');
        }
    }

    static {
        field_d = new LoginMethodPreference("");
        field_b = "Try again";
    }
}
