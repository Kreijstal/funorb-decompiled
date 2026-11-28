/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientInterfaceTextResources {
    static int field_a;

    final static boolean isDefaultMenuMode(int param0) {
        RuntimeException var1 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 1) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var1), "cg.A(" + param0 + ')');
        }
    }

    final static void loadSharedInterfaceText(byte param0, ResourceArchive param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2609_0;
            StringBuilder stackIn_2609_1;
            String stackIn_2610_2;
            RuntimeException decompiledCaughtException;
            byte[] var2;
            RuntimeException var2_ref;
            int var3;
            int var4;
            byte param0;
            ResourceArchive param1;
            boolean finished;
            ClientTextLoader(byte initialParam0, ResourceArchive initialParam1) {
                this.param0 = initialParam0;
                this.param1 = initialParam1;
                this.stackIn_2609_0 = null;
                this.stackIn_2609_1 = null;
                this.stackIn_2610_2 = null;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
                this.var4 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                ValidationStatusIcon.field_D = param1;
                var2 = AgeValidator.loadClientTextBytes((byte) 117, "loginm3");
                if (var2 != null) {
                  SpriteButtonStyle.field_t = ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 100, "loginm2");
                if (null != var2) {
                  Platform.field_k = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "loginm1");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "idlemessage20min");
                if (null != var2) {
                  PcmResampler.field_a = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "error_js5crc");
                if (var2 != null) {
                  StartupLogoResources.field_c = ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 120, "error_js5io");
                if (null != var2) {
                  StartupLogoResources.field_d = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 127, "error_js5connect_full");
                if (var2 != null) {
                  LoginCredentialsFactory.field_e = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 86, "error_js5connect");
                if (var2 != null) {
                  ProgressDialog.field_O = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 103, "login_gameupdated");
                if (var2 != null) {
                  TextHotspotBounds.field_k = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 119, "create_unable");
                if (null != var2) {
                  LoginPacketWriter.field_a = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 110, "create_ineligible");
                if (null != var2) {
                  InheritableRenderProperties.field_P = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "usernameprompt");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 85, "passwordprompt");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 94, "andagainprompt");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 88, "ticketing_read");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 123, "ticketing_ignore");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "ticketing_oneunread");
                if (null != var2) {
                  AccountCreationController.field_d = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 110, "ticketing_xunread");
                if (null != var2) {
                  DiskArchiveRequest.field_v = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 119, "ticketing_gotowebsite");
                if (null != var2) {
                  NameSuggestionsPanel.field_G = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 97, "ticketing_waitingformessages");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 101, "mu_chat_on");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "mu_chat_friends");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "mu_chat_off");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 117, "mu_chat_lobby");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 122, "mu_chat_public");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 118, "mu_chat_ignore");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 122, "mu_chat_tips");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 115, "mu_chat_game");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 97, "mu_chat_private");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 92, "mu_x_entered_game");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 116, "mu_x_joined_your_game");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 121, "mu_x_entered_other_game");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "mu_x_left_lobby");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 116, "mu_x_lost_con");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 87, "mu_x_cannot_join_full");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 94, "mu_x_cannot_join_inprogress");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 114, "mu_x_declined_invite");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 120, "mu_x_withdrew_request");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "mu_x_removed");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 101, "mu_x_dropped_out");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 108, "mu_entered_other_game");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "mu_game_is_full");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 95, "mu_game_has_started");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "mu_you_declined_invite");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 122, "mu_invite_withdrawn");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 91, "mu_request_declined");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 114, "mu_request_withdrawn");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 97, "mu_all_players_have_left");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 93, "mu_lobby_name");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "mu_lobby_rating");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 97, "mu_lobby_friend_add");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 125, "mu_lobby_friend_rm");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "mu_lobby_name_add");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 88, "mu_lobby_name_rm");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 121, "mu_lobby_location");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "mu_gamelist_all_games");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "mu_gamelist_status");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 126, "mu_gamelist_owner");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 97, "mu_gamelist_players");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 86, "mu_gamelist_avg_rating");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 89, "mu_gamelist_options");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "mu_gamelist_elapsed_time");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 93, "mu_play_rated");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 116, "mu_create_unrated");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "mu_options");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 114, "mu_options_whocanjoin");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "mu_options_players");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "mu_options_dontmind");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 110, "mu_options_allow_spectate");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 97, "mu_options_ratedgametype");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "yes");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "no");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "mu_invite_players");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 115, "close");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 105, "add_x_to_friends");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "add_x_to_ignore");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 97, "rm_x_from_friends");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "rm_x_from_ignore");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 89, "send_pm_to_x");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 105, "send_qc_to_x");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 88, "send_pm");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "invite_accept_xs_game");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "invite_decline_xs_game");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "join_xs_game");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 85, "join_request_xs_game");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 87, "join_withdraw_request_xs_game");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 93, "mu_gameopt_kick_x_from_this_game");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 93, "mu_gameopt_withdraw_invite_to_x");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "mu_gameopt_accept_x_into_game");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "mu_gameopt_reject_x_from_game");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 127, "mu_gameopt_invite_x_to_game");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 125, "report_x_for_abuse");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 123, "unable_to_send_message_password_a");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "unable_to_send_message_password_b");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "mu_chat_lobby_show_all");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 102, "mu_chat_lobby_friends_only");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "mu_chat_lobby_friends");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 88, "mu_chat_lobby_hide");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 107, "mu_chat_game_show_all");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 103, "mu_chat_game_friends_only");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "mu_chat_game_friends");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 119, "mu_chat_game_hide");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 120, "mu_chat_pm_show_all");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 87, "mu_chat_pm_friends_only");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 126, "mu_chat_pm_friends");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 107, "mu_chat_invisible_and_silent_mode");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 125, "you_have_been_removed_from_xs_game");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 113, "your_rating_is_x");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 95, "you_are_on_x_server");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 114, "rated_game");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "unrated_game");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 110, "rated_game_tips");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 108, "searching_for_opponent_singular");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 93, "searching_for_opponents_plural");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 110, "find_opponent_singular");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 97, "find_opponents_plural");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "rated_game_tips_setup_singular");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 118, "rated_game_tips_setup_plural");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 113, "waiting_to_start_hint");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "your_game");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 94, "game_full");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 113, "join_requests_one");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 103, "join_requests_many");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 117, "xs_game");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "waiting_for_x_to_start_game");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 113, "game_options_changed");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 100, "players_x_of_y");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 89, "message_lobby");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "quickchat_lobby");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "message_game");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "message_team");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 117, "quickchat_game");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "kick");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 94, "inviting_x");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 118, "x_wants_to_join");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 101, "accept");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 103, "reject");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "invite");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 103, "status_concluded");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "status_spectate");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 94, "status_playing");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 113, "status_join");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 121, "status_private");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 101, "status_full");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 108, "players_in_game");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 108, "you_are_invited_to_xs_game");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 114, "asking_to_join_xs_game");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "who_can_join");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "you_can_join");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 121, "you_can_ask_to_join");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "you_cannot_join_in_progress");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 89, "you_can_spectate");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "you_can_not_spectate");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 88, "spectate_xs_game");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "hide_players_in_xs_game");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 126, "show_players_in_xs_game");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 93, "connecting_to_friend_server_twoline");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 125, "loading");
                if (null != var2) {
                  NodeHashTableIterator.field_d = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "offline");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 114, "multiconst_invite_only");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 127, "multiconst_clan");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "multiconst_friends");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 102, "multiconst_similar_rating");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 99, "multiconst_open");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 109, "no_options_available");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "reportabuse");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 123, "presstabtochat");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 110, "pressf10toquickchat");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 91, "dob_chatdisabled");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 118, "dob_enterforchat");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "tab_hidechattemporarily");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 100, "esc_cancelprivatemessage");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 86, "esc_cancelthisline");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 101, "privatequickchat_from_x");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 122, "privatequickchat_to_x");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 109, "privatechat_blankarea_explanation");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 95, "publicchat_unavailable_ratedgame");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 109, "privatechat_friend_offline");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 102, "privatechat_friend_notlisted");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 118, "chatviewscrolledup");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 89, "thisisrunescapeclan");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 89, "thisisrunescapeclan_notowner");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 117, "runescapeclan");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 123, "rated_membersonly");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 101, "gameopt_membersonly");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 123, "gameopt_1moreratedgame");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 114, "gameopt_moreratedgames");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 94, "gameopt_needrating");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 119, "gameopt_unratedonly");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "gameopt_notunlocked");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 104, "gameopt_cannotbecombined1");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 115, "gameopt_cannotbecombined2");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "gameopt_playernotmember");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 123, "gameopt_younotmember");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 92, "gameopt_playerneedsrating");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 115, "gameopt_youneedrating");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 102, "gameopt_playerneedsratedgames");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 120, "gameopt_youneedratedgames");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "gameopt_playerneeds1ratedgame");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 122, "gameopt_youneed1ratedgame");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "gameopt_playerhasntunlocked");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 119, "gameopt_youhaventunlocked");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 88, "gameopt_trychanging1");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 117, "gameopt_trychanging2");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 117, "gameopt_needchanging1");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 91, "gameopt_needchanging2");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 107, "gameopt_mightchange");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 92, "gameopt_playersdontqualify");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "gameopt_playersdontqualify_selectgametab");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 104, "gameopt_unselectedoptions");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 87, "gameopt_pleaseselectoption1");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 113, "gameopt_pleaseselectoption2");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 105, "gameopt_badnumplayers");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 101, "gameopt_inviteplayers_or_trychanging1");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 99, "gameopt_inviteplayers_or_trychanging2");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 119, "gameopt_novalidcombos");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "gameopt_pleasetrychanging");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "ra_title");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "ra_mutethisplayer");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 93, "ra_suggestmute");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 85, "ra_intro");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 122, "ra_intro_no_name");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 89, "ra_explanation");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 89, "rule_pillar_0");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 114, "rule_0_0");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 93, "rule_0_1");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "rule_0_2");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 91, "rule_0_3");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 117, "rule_0_4");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "rule_0_5");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "rule_pillar_1");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 104, "rule_1_0");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 120, "rule_1_1");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 107, "rule_1_2");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 103, "rule_1_3");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 110, "rule_1_4");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 122, "rule_pillar_2");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "rule_2_0");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "rule_2_1");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "rule_2_2");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 100, "createafreeaccount");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 119, "cancel");
                if (var2 != null) {
                  AccountNameFormatter.field_g = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 105, "pleaselogintoplay");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "pleaselogin");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "pleaselogin_member");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "invaliduserorpass");
                if (var2 != null) {
                  LoginScreenData.field_c = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 109, "pleasetryagain");
                if (var2 != null) {
                  ModalDialogHost.field_B = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 100, "pleasereenterpass");
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 127, "playfreeversion");
                if (var2 != null) {
                  DebouncedFieldValidator.field_f = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 109, "reloadgame");
                if (null != var2) {
                  StartupLogoRenderer.field_e = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 94, "toserverlist");
                if (var2 != null) {
                  MeshFaceBucketState.field_c = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 109, "tocustomersupport");
                if (null != var2) {
                  IntHashTable.field_c = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 109, "changedisplayname");
                if (null != var2) {
                  AppletShell.field_d = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 116, "returntohomepage");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "justplay");
                if (var2 != null) {
                  LoginMenuResources.field_i = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 125, "justplay_excl");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "login");
                if (var2 != null) {
                  LoginMenuResources.field_k = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 108, "goback");
                if (var2 != null) {
                  AccountServiceResult.field_e = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 115, "otheroptions");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 117, "proceed");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 105, "connectingtoserver");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 113, "pleasewait");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 86, "logging_in");
                if (var2 != null) {
                  ProgressMessageDialog.field_jb = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "reconnect");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 127, "backtoerror");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 116, "pleasecheckinternet");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "attemptingtoreconnect");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 88, "connectionlost_reconnecting");
                if (var2 != null) {
                  FlatCheckboxStyle.field_o = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 103, "connectionlost_withreason");
                if (var2 != null) {
                  StartupLogoRenderer.field_b = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 108, "passwordverificationrequired");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 122, "invalidpass");
                if (var2 != null) {
                  DisplayNameSelectionPanel.field_J = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 101, "retry");
                if (null != var2) {
                  ContentTransitionDialog.field_W = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 123, "back");
                if (null != var2) {
                  LeaderboardQueries.field_h = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 103, "exitfullscreenmode");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 109, "quittowebsite");
                if (var2 != null) {
                  SoundCache.field_g = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "connectionrestored");
                if (null != var2) {
                  NodeHashTableIterator.field_e = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 103, "warning_ifyouquit");
                if (var2 != null) {
                  MenuSelectionInput.field_e = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 91, "warning_ifyouquitorleavepage");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 100, "resubscribe_withoutlosing_fs");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 118, "resubscribe_withoutlosing");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 93, "customersupport_withoutlosing_fs");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 108, "customersupport_withoutlosing");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 127, "js5help_withoutlosing_fs");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "js5help_withoutlosing");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 89, "checkinternet_withoutlosing_fs");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 105, "checkinternet_withoutlosing");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 89, "create_intro");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 121, "create_sameaccounttip_unnamed");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 107, "dateofbirthprompt");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 121, "fetchingcountrylist");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 125, "countryprompt");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 127, "countrylisterror");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 123, "theonlypersonalquestions");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "create_submittingdata");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 87, "check");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 116, "create_pleasechooseausername");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 103, "create_usernameblurb");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 93, "checkingavailability");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 125, "checking");
                if (var2 != null) {
                  LeaderboardSubmission.field_l = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 85, "create_namealreadytaken");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 100, "create_sameaccounttip_named");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 117, "create_nosuggestions");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "create_alternativelygoback");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 101, "create_available");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "create_willnowshowtermsandconditions");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 110, "fetchingterms");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 103, "termserror");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 94, "create_iagree");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 95, "create_idisagree");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "create_pleasescrolldowntoaccept");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "create_linkaddress");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 105, "openinpopupwindow");
                if (null != var2) {
                  Slime.field_b = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 93, "create");
                if (var2 != null) {
                  MarkerSliderRenderer.field_l = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 116, "create_pleasechooseapassword");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 95, "create_passwordblurb");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 86, "create_nevergivepassword");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "creatingyouraccount");
                if (null != var2) {
                  CachedArchiveSource.field_t = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 100, "create_youmustaccept");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 101, "create_passwordsdifferent");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 108, "create_success");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 121, "day");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 105, "month");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 109, "year");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 125, "monthnames,0");
                if (var2 != null) {
                  HighscoresMenuState.field_e[0] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 109, "monthnames,1");
                if (null != var2) {
                  HighscoresMenuState.field_e[1] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 119, "monthnames,2");
                if (null != var2) {
                  HighscoresMenuState.field_e[2] = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "monthnames,3");
                if (var2 != null) {
                  HighscoresMenuState.field_e[3] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 85, "monthnames,4");
                if (var2 != null) {
                  HighscoresMenuState.field_e[4] = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 104, "monthnames,5");
                if (null != var2) {
                  HighscoresMenuState.field_e[5] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 107, "monthnames,6");
                if (var2 != null) {
                  HighscoresMenuState.field_e[6] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 89, "monthnames,7");
                if (var2 != null) {
                  HighscoresMenuState.field_e[7] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 99, "monthnames,8");
                if (null != var2) {
                  HighscoresMenuState.field_e[8] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "monthnames,9");
                if (null != var2) {
                  HighscoresMenuState.field_e[9] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 104, "monthnames,10");
                if (null != var2) {
                  HighscoresMenuState.field_e[10] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 100, "monthnames,11");
                if (null != var2) {
                  HighscoresMenuState.field_e[11] = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 102, "create_welcome");
                if (var2 != null) {
                  LinkTextStyle.field_d = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 126, "create_u13_welcome");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 107, "create_createanaccount");
                if (null != var2) {
                  ResourceArchive.field_m = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 117, "create_username");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "create_displayname");
                if (var2 != null) {
                  LeaderboardQueries.field_b = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "create_password");
                if (null != var2) {
                  HuffmanDecoder.field_d = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 87, "create_password_confirm");
                if (null != var2) {
                  DualLinkNodeDeque.field_c = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 101, "create_email");
                if (null != var2) {
                  ClientResourceDecoders.field_d = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 114, "create_email_confirm");
                if (var2 != null) {
                  ClientMenuSupport.field_a = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "create_age");
                if (var2 != null) {
                  MusicPatch.field_h = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 113, "create_u13_email");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 91, "create_u13_email_confirm");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 104, "create_dob");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 114, "create_country");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 105, "create_alternatives_header");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 113, "create_alternatives_select");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 95, "create_suggestions");
                if (var2 != null) {
                  BouncedownMenuEntry.field_e = ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "create_more_suggestions");
                if (null != var2) {
                  MidiNoteMask.field_g = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 89, "create_select_alternative");
                if (null != var2) {
                  WeightedCacheEntry.field_p = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 97, "create_optin_news");
                if (null != var2) {
                  StripedProgressWidget.field_D = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 121, "create_agreeterms");
                if (null != var2) {
                  BouncedownMenu.field_j = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 97, "create_u13terms");
                if (null != var2) {
                  WhirlpoolHasher.field_b = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "login_username_email");
                if (null != var2) {
                  PanelSpriteFactory.field_b = ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 121, "login_username");
                if (var2 != null) {
                  LoginRetryState.field_a = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 101, "login_email");
                if (null != var2) {
                  AsyncAssetDownload.field_j = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 107, "login_username_tooltip");
                if (null != var2) {
                  ArchiveConnectionHandshake.field_a = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "login_password_tooltip");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 101, "login_login_tooltip");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 104, "login_create_tooltip");
                if (null != var2) {
                  ClientTypeLists.field_a = ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 121, "login_justplay_tooltip");
                if (null != var2) {
                  KeyboardInputHandler.field_a = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 87, "login_back_tooltip");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 125, "login_no_displayname");
                if (null != var2) {
                  SectorCacheStore.field_d = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 86, "create_username_tooltip");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 94, "create_username_hint");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 126, "create_displayname_tooltip");
                if (var2 != null) {
                  AccountServiceResponseHandler.field_e = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 87, "create_displayname_hint");
                if (var2 != null) {
                  Platform.field_i = ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 122, "create_password_tooltip");
                if (var2 != null) {
                  AccountServiceResult.field_b = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "create_password_hint");
                if (var2 != null) {
                  NameCheckRequest.field_d = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 99, "create_password_confirm_tooltip");
                if (var2 != null) {
                  StartupAndLoginResources.field_o = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 127, "create_email_tooltip");
                if (var2 != null) {
                  StartupLogoRenderer.field_d = ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 105, "create_email_confirm_tooltip");
                if (null != var2) {
                  BufferedSocket.field_c = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 115, "create_age_tooltip");
                if (null != var2) {
                  FullscreenFocusCanvas.field_b = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "create_optin_news_tooltip");
                if (null != var2) {
                  ViewportSizingController.field_g = ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "create_u13_email_tooltip");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 122, "create_u13_email_confirm_tooltip");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 107, "create_dob_tooltip");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "create_country_tooltip");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 102, "create_optin_tooltip");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "create_continue");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 122, "create_username_unavailable");
                if (null != var2) {
                  SpriteGeometry.field_n = ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "create_username_available");
                if (null != var2) {
                  QuickChatPhraseDefinition.field_q = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 99, "create_alert_namelength");
                if (null != var2) {
                  StartupLogoResources.field_e = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 88, "create_alert_namechars");
                if (null != var2) {
                  AccountErrorFactory.field_d = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 103, "create_alert_nameleadingspace");
                if (null != var2) {
                  AccountMenuAvailability.field_a = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "create_alert_doublespace");
                if (null != var2) {
                  FrameTimer.field_c = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 109, "create_alert_passchars");
                if (null != var2) {
                  AwtRasterBuffer.field_d = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 125, "create_alert_passrepeated");
                if (var2 != null) {
                  RichTextLayout.field_k = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 87, "create_alert_passlength");
                if (null != var2) {
                  LoginNameValue.field_b = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 113, "create_alert_passcontainsname");
                if (var2 != null) {
                  StripedProgressWidget.field_J = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 115, "create_alert_passcontainsemail");
                if (var2 != null) {
                  MatchingFieldValidator.field_m = ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 114, "create_alert_passcontainsname_partial");
                if (var2 != null) {
                  GameClient.field_t = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 89, "create_alert_checkname");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 97, "create_alert_invalidemail");
                if (var2 != null) {
                  AchievementSubmission.field_l = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "create_alert_email_unavailable");
                if (var2 != null) {
                  LabeledWidgetContainer.field_C = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 102, "create_alert_invaliddate");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 125, "create_alert_invalidage");
                if (null != var2) {
                  ClientConnectionSupport.field_b = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 109, "create_alert_yearrange");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 120, "create_alert_mismatch");
                if (var2 != null) {
                  AccountRequestState.field_c = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 113, "create_passwordvalid");
                if (null != var2) {
                  UiWidget.field_s = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 104, "create_emailvalid");
                if (null != var2) {
                  AsyncAssetDownload.field_g = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 89, "create_account_success");
                if (null != var2) {
                  AsyncAssetDownload.field_k = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "invalid_name");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "cannot_add_yourself");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 121, "unable_to_add_friend");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "unable_to_add_ignore");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "unable_to_delete_friend");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 122, "unable_to_delete_ignore");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "friendlistfull");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 110, "friendlistdupe");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 114, "friendnotfound");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "ignorelistfull");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 95, "ignorelistdupe");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 91, "ignorenotfound");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 122, "removeignorefirst");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "removefriendfirst");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 86, "enterfriend_add");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 92, "enterfriend_del");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 87, "enterignore_add");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 108, "enterignore_del");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "text_removed_from_game");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "text_lobby_pleaselogin_free");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 108, "opengl");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 119, "sse");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 120, "purejava");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "waitingfor_graphics");
                if (null != var2) {
                  CredentialPacketEncoder.field_b = ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 126, "waitingfor_models");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "waitingfor_fonts");
                if (null != var2) {
                  AccountNameAvailabilityValidator.field_k = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "waitingfor_soundeffects");
                if (null != var2) {
                  LoadingTextLabels.field_a = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 92, "waitingfor_music");
                if (var2 != null) {
                  AchievementSubmission.field_n = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 101, "waitingfor_instruments");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 100, "waitingfor_levels");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 86, "waitingfor_extradata");
                if (var2 != null) {
                  DropTargetWidgetContainer.field_F = ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "waitingfor_languages");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "waitingfor_textures");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 123, "waitingfor_animations");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "loading_graphics");
                if (var2 != null) {
                  GraphicsLoadingStatus.field_a = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 118, "loading_models");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 117, "loading_fonts");
                if (var2 != null) {
                  RichTextWidget.field_B = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 91, "loading_soundeffects");
                if (var2 != null) {
                  AppletShell.field_k = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 95, "loading_music");
                if (var2 != null) {
                  LoginFormResources.field_e = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 115, "loading_instruments");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "loading_levels");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 126, "loading_extradata");
                if (null != var2) {
                  IntHashTable.field_b = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 126, "loading_languages");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 110, "loading_textures");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 102, "loading_animations");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "unpacking_graphics");
                if (null != var2) {
                  LeaderboardSubmission.field_i = ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "unpacking_models");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 94, "unpacking_soundeffects");
                if (var2 != null) {
                  SecondaryNodeDequeIterator.field_a = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "unpacking_music");
                if (var2 != null) {
                  LobbyReconnectController.field_g = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 113, "unpacking_levels");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "unpacking_languages");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 100, "unpacking_animations");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 89, "unpacking_toolkit");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 113, "instructions");
                if (var2 != null) {
                  EmailLoginCredentials.field_j = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 89, "tutorial");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 119, "playtutorial");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 120, "sound_colon");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 108, "music_colon");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 116, "fullscreen");
                if (null != var2) {
                  AppletShell.field_g = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 113, "screensize");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 97, "highscores");
                if (null != var2) {
                  HighscoresMenuState.field_d = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "rankings");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 86, "achievements");
                if (var2 != null) {
                  ClientConnectionSupport.field_d = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 108, "achievementsthisgame");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 93, "achievementsthissession");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "watchintroduction");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "quit");
                if (null != var2) {
                  RasterStateStack.field_c = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 85, "login_createaccount");
                if (null != var2) {
                  EmailLoginCredentials.field_c = ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 93, "tohighscores");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "returntomainmenu");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 109, "returntopausemenu");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "returntooptionsmenu_notpaused");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 94, "mainmenu");
                if (null != var2) {
                  AccountMenuAvailability.field_b = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 125, "pausemenu");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 107, "optionsmenu_notpaused");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "menu");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 118, "selectlevel");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 88, "nextlevel");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 119, "startgame");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "newgame");
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 123, "resumegame");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 121, "resumetutorial");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 91, "skip");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 92, "skiptutorial");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 121, "skipending");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 102, "restartlevel");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "endtest");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 97, "endgame");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 101, "endtutorial");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "ok");
                if (null != var2) {
                  ClientException.field_b = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 85, "on");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 118, "off");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 95, "previous");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 120, "prev");
                if (null != var2) {
                  WeightedObjectCache.field_c = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 89, "next");
                if (null != var2) {
                  FrameTimer.field_b = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 118, "graphics_colon");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 120, "hotseatmultiplayer");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 118, "entermultiplayerlobby");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 85, "singleplayergame");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 101, "returntogame");
                if (null != var2) {
                  ClientMenuSupport.field_f = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "endgameresign");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 85, "offerdraw");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "canceldraw");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 116, "acceptdraw");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "resign");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 86, "returntolobby");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "cont");
                if (null != var2) {
                  BufferedSocket.field_i = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "continue_spectating");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 117, "messages");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "graphics_fastest");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 116, "graphics_medium");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 92, "graphics_best");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "graphics_directx");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 102, "graphics_opengl");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 114, "graphics_java");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "graphics_quality_high");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 120, "graphics_quality_low");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 89, "graphics_mode");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 92, "graphics_quality");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 100, "mode");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "quality");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 88, "keys");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 122, "objective");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 93, "currentobjective");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 95, "pressescforpausemenu");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "pressescforpausemenuortoskiptutorial");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 114, "pressescforoptionsmenu_doesntpause");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 99, "pressescforoptionsmenu_doesntpause_short");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "powerups");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 99, "latestlevel_suffix");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 95, "unreachedlevel_name");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 113, "unreachedlevel_cannotplayreason");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 107, "unreachedlevel_cannotplayreason_shorter");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 117, "unreachedworld_cannotplayreason");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 119, "memberslevel_name");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "memberslevel_cannotplayreason");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 107, "membersworld_cannotplayreason");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 118, "unreachedlevel_createtip");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 115, "unreachedlevel_createtip_line1");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 116, "unreachedlevel_createtip_line2");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 123, "unreachedlevel_logintip");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 116, "memberslevel_logintip");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 104, "displayname_none");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "levelxofy1");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 105, "levelxofy2");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "levelxofy");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 104, "ingame_level");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 101, "mouseoveranicon");
                if (var2 != null) {
                  LoginScreenController.field_b = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 94, "notyetachieved");
                if (var2 != null) {
                  GameLoginHandshake.field_c = ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 109, "achieved");
                if (var2 != null) {
                  NineSliceSprite.field_f = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 123, "orbpoints");
                if (null != var2) {
                  BufferedRandomAccessFile.field_g = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 92, "orbcoins");
                if (null != var2) {
                  AsyncAssetDownload.field_m = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 115, "orbpoints_colon");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 118, "orbcoins_colon");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 105, "achieved_colon_description");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "secretachievement");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "no_highscores");
                if (null != var2) {
                  GameClient.field_w = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 110, "hs_name");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 123, "hs_level");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 100, "hs_fromlevel");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 115, "hs_tolevel");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 91, "hs_score");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 104, "hs_end");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 92, "ingame_score");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "score_colon");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 117, "mp_leavegame");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 97, "mp_offerrematch");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "mp_offerrematch_unrated");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 86, "mp_acceptrematch");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 85, "mp_acceptrematch_unrated");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 125, "mp_cancelrematch");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 121, "mp_cancelrematch_unrated");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 117, "mp_rematchnewgame");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "mp_rematchnewgame_unrated");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 91, "mp_x_wantstodraw");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 87, "mp_x_offersrematch");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "mp_x_offersrematch_unrated");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 88, "mp_youofferrematch");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 97, "mp_youofferrematch_unrated");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 104, "mp_youofferdraw");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 113, "mp_youresigned");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 94, "mp_youresigned_rematch");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 88, "mp_x_hasresignedandleft");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 120, "mp_x_hasresigned_rematch");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "mp_x_hasresigned");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 122, "mp_x_hasleft");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 123, "mp_x_haswon");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 123, "mp_youhavewon");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 104, "mp_gamedrawn");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 117, "mp_timeremaining");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "mp_x_turn");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 102, "mp_yourturn");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 114, "gameover");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "mp_hidechat");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 101, "mp_showchat_nounread");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 87, "mp_showchat_unread1");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 126, "mp_showchat_unread2");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 105, "click_to_quickchat");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 87, "autorespond");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 119, "quickchat_help");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "quickchat_help_title");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 110, "quickchat_shortcut_help,0");
                if (var2 != null) {
                  DiskCacheWorker.field_f[0] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "quickchat_shortcut_help,1");
                if (null != var2) {
                  DiskCacheWorker.field_f[1] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 102, "quickchat_shortcut_help,2");
                if (null != var2) {
                  DiskCacheWorker.field_f[2] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 94, "quickchat_shortcut_help,3");
                if (var2 != null) {
                  DiskCacheWorker.field_f[3] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 102, "quickchat_shortcut_help,4");
                if (var2 != null) {
                  DiskCacheWorker.field_f[4] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 94, "quickchat_shortcut_help,5");
                if (var2 != null) {
                  DiskCacheWorker.field_f[5] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 105, "quickchat_shortcut_keys,0");
                if (null != var2) {
                  UnreadMessageState.field_h[0] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 113, "quickchat_shortcut_keys,1");
                if (null != var2) {
                  UnreadMessageState.field_h[1] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "quickchat_shortcut_keys,2");
                if (null != var2) {
                  UnreadMessageState.field_h[2] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "quickchat_shortcut_keys,3");
                if (var2 != null) {
                  UnreadMessageState.field_h[3] = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 127, "quickchat_shortcut_keys,4");
                if (var2 != null) {
                  UnreadMessageState.field_h[4] = ClientResourceDecoders.decodeCp1252Bytes(Slime.xorIntegers((int) param0, -99), var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "quickchat_shortcut_keys,5");
                if (null != var2) {
                  UnreadMessageState.field_h[5] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 105, "keychar_the_character_under_questionmark");
                if (var2 != null) {
                  ViewportSizingController.decodeCp1252Byte(var2[0], (byte) 111);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 85, "rating_noratings");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 114, "rating_rating");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "rating_played");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 109, "rating_won");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 86, "rating_lost");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 127, "rating_drawn");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 104, "benefits_fullscreen");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 103, "benefits_noadverts");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 91, "benefits_price");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 108, "members_expansion_benefits,0");
                if (var2 != null) {
                  NineSliceSprite.field_d[0] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "members_expansion_benefits,1");
                if (var2 != null) {
                  NineSliceSprite.field_d[1] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 122, "members_expansion_benefits,2");
                if (null != var2) {
                  NineSliceSprite.field_d[2] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 121, "members_expansion_price_top");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 118, "members_expansion_price_bottom");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 91, "reconnect_lost_seq,0");
                if (null != var2) {
                  PasswordValidator.field_m[0] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 107, "reconnect_lost_seq,1");
                if (null != var2) {
                  PasswordValidator.field_m[1] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "reconnect_lost_seq,2");
                if (var2 != null) {
                  PasswordValidator.field_m[2] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 101, "reconnect_lost_seq,3");
                if (null != var2) {
                  PasswordValidator.field_m[3] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 118, "reconnect_lost");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 86, "reconnect_restored");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 87, "reconnect_please_check");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 122, "reconnect_wait");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 87, "reconnect_retry");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 95, "reconnect_resume");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 118, "reconnect_or");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 120, "reconnect_exitfs");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 86, "reconnect_exitfs_quit");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "reconnect_quit");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 116, "reconnect_check_fs");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 121, "reconnect_check_nonfs");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 119, "fs_accept_beforeaccept");
                if (var2 != null) {
                  AccountNameAvailabilityValidator.field_l = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "fs_button_accept");
                if (var2 != null) {
                  RegistrationAgreementPane.field_F = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 108, "fs_accept_afteraccept");
                if (null != var2) {
                  EmailFormatValidator.field_j = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 95, "fs_button_cancel");
                if (null != var2) {
                  AchievementPopup.field_g = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "fs_accept_aftercancel");
                if (var2 != null) {
                  SpriteGeometry.field_u = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 115, "fs_accept_countdown_sing");
                if (var2 != null) {
                  TextFieldValidator.field_g = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 110, "fs_accept_countdown_pl");
                if (null != var2) {
                  DropTargetWidgetContainer.field_B = ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 94, "fs_nonmember");
                if (var2 != null) {
                  MarkerSliderRenderer.field_g = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 101, "fs_button_close");
                if (null != var2) {
                  IntrusiveNodeHashTable.field_b = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 91, "fs_button_members");
                if (null != var2) {
                  SocketArchiveNetworkClient.field_o = ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 115, "fs_unavailable");
                if (var2 != null) {
                  MarkerSliderRenderer.field_f = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 95, "fs_unavailable_try_signed_applet");
                if (null != var2) {
                  ProxySocketConnector.field_f = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "fs_focus");
                if (var2 != null) {
                  MenuOverlay.field_a = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 102, "fs_focus_or_resolution");
                if (null != var2) {
                  GuestPlayConfirmationForm.field_E = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 103, "fs_timeout");
                if (var2 != null) {
                  LeaderboardQueries.field_g = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 97, "fs_button_tryagain");
                if (var2 != null) {
                  RasterStateStack.field_f = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "graphics_ui_fs_countdown");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 119, "mb_caption_title");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 119, "mb_including_gamename");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "mb_full_access_1");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "mb_full_access_2");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 112, "mb_achievement_count_1");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 123, "mb_achievement_count_2");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 97, "mb_exclusive_1");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 104, "mb_exclusive_2");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 118, "me_extra_benefits");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "hs_friend_tip");
                if (null != var2) {
                  TaggedServerDataRequest.field_m = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 115, "hs_friend_tip_multi");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 104, "hs_mode_name,0");
                if (null != var2) {
                  MenuOverlay.field_d[0] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 93, "hs_mode_name,1");
                if (var2 != null) {
                  MenuOverlay.field_d[1] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 97, "hs_mode_name,2");
                if (null != var2) {
                  MenuOverlay.field_d[2] = ClientResourceDecoders.decodeCp1252Bytes(Slime.xorIntegers((int) param0, -99), var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 110, "rating_mode_name,0");
                if (null != var2) {
                  Platform.field_f[0] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 88, "rating_mode_name,1");
                if (var2 != null) {
                  Platform.field_f[1] = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 109, "rating_mode_long_name,0");
                if (var2 != null) {
                  ModalDialogHost.field_D[0] = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 85, "rating_mode_long_name,1");
                if (null != var2) {
                  ModalDialogHost.field_D[1] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 120, "graphics_config_fixed_size");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 107, "graphics_config_resizable");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 96, "graphics_config_fullscreen");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 95, "graphics_config_done");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "graphics_config_apply");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "graphics_config_title");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 88, "graphics_config_instruction");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 110, "graphics_config_need_memory");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 101, "pleasewait_dotdotdot");
                if (var2 != null) {
                  DecimalInputParser.field_h = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                if (param0 != -99) {
                  finished = true; return;
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 85, "serviceunavailable");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 ^ -99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 95, "createtouse");
                if (var2 != null) {
                  LayeredWidgetStyle.field_d = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 125, "achievementsoffline");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 126, "warning");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 123, "DEFAULT_PLAYER_NAME");
                if (var2 != null) {
                  ResizableModalDialog.field_H = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 100, "mustlogin1");
                if (var2 != null) {
                  TextFieldStyle.field_q = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 97, "mustlogin2,1");
                if (null != var2) {
                  DualLinkNodeHashTable.field_e[1] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 123, "mustlogin2,2");
                if (null != var2) {
                  DualLinkNodeHashTable.field_e[2] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 122, "mustlogin2,3");
                if (null != var2) {
                  DualLinkNodeHashTable.field_e[3] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 105, "mustlogin2,4");
                if (null != var2) {
                  DualLinkNodeHashTable.field_e[4] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 117, "mustlogin2,5");
                if (var2 != null) {
                  DualLinkNodeHashTable.field_e[5] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 119, "mustlogin2,6");
                if (var2 != null) {
                  DualLinkNodeHashTable.field_e[6] = ClientResourceDecoders.decodeCp1252Bytes(Slime.xorIntegers((int) param0, -99), var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 90, "mustlogin2,7");
                if (var2 != null) {
                  DualLinkNodeHashTable.field_e[7] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 113, "mustlogin3,1");
                if (null != var2) {
                  SocketArchiveNetworkClient.field_r[1] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "mustlogin3,2");
                if (null != var2) {
                  SocketArchiveNetworkClient.field_r[2] = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 126, "mustlogin3,3");
                if (null != var2) {
                  SocketArchiveNetworkClient.field_r[3] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 116, "mustlogin3,4");
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_r[4] = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 97, "mustlogin3,5");
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_r[5] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 116, "mustlogin3,6");
                if (null != var2) {
                  SocketArchiveNetworkClient.field_r[6] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 89, "mustlogin3,7");
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_r[7] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 120, "discard");
                if (var2 != null) {
                  ProgressDialog.field_T = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 113, "mustlogin4,1");
                if (var2 != null) {
                  MarkerSliderRenderer.field_a[1] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 93, "mustlogin4,2");
                if (var2 != null) {
                  MarkerSliderRenderer.field_a[2] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 86, "mustlogin4,3");
                if (null != var2) {
                  MarkerSliderRenderer.field_a[3] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 111, "mustlogin4,4");
                if (null != var2) {
                  MarkerSliderRenderer.field_a[4] = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 114, "mustlogin4,5");
                if (var2 != null) {
                  MarkerSliderRenderer.field_a[5] = ClientResourceDecoders.decodeCp1252Bytes(Slime.xorIntegers((int) param0, -99), var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 119, "mustlogin4,6");
                if (var2 != null) {
                  MarkerSliderRenderer.field_a[6] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 85, "mustlogin4,7");
                if (var2 != null) {
                  MarkerSliderRenderer.field_a[7] = ClientResourceDecoders.decodeCp1252Bytes(Slime.xorIntegers((int) param0, -99), var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "mustlogin_notloggedin");
                if (var2 != null) {
                  ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 85, "mustlogin_alternate,1");
                if (null != var2) {
                  LayeredButtonRenderer.field_s[1] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 118, "mustlogin_alternate,2");
                if (var2 != null) {
                  LayeredButtonRenderer.field_s[2] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 106, "mustlogin_alternate,3");
                if (var2 != null) {
                  LayeredButtonRenderer.field_s[3] = ClientResourceDecoders.decodeCp1252Bytes(Slime.xorIntegers((int) param0, -99), var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 98, "mustlogin_alternate,4");
            }
            void loadLoginPromptsAndSubscriptionText() throws java.lang.RuntimeException {
                if (null != var2) {
                  LayeredButtonRenderer.field_s[4] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 117, "mustlogin_alternate,5");
                if (var2 != null) {
                  LayeredButtonRenderer.field_s[5] = ClientResourceDecoders.decodeCp1252Bytes(Slime.xorIntegers((int) param0, -99), var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 120, "mustlogin_alternate,6");
                if (null != var2) {
                  LayeredButtonRenderer.field_s[6] = ClientResourceDecoders.decodeCp1252Bytes(Slime.xorIntegers((int) param0, -99), var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 123, "mustlogin_alternate,7");
                if (var2 != null) {
                  LayeredButtonRenderer.field_s[7] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 125, "subscription_cost_monthly,0");
                if (null != var2) {
                  AppletNavigation.field_b[0] = ClientResourceDecoders.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 123, "subscription_cost_monthly,1");
                if (null != var2) {
                  AppletNavigation.field_b[1] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "subscription_cost_monthly,2");
                if (var2 != null) {
                  AppletNavigation.field_b[2] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 116, "subscription_cost_monthly,3");
                if (var2 != null) {
                  AppletNavigation.field_b[3] = ClientResourceDecoders.decodeCp1252Bytes(Slime.xorIntegers((int) param0, -99), var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 103, "subscription_cost_monthly,4");
                if (null != var2) {
                  AppletNavigation.field_b[4] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 93, "subscription_cost_monthly,5");
                if (null != var2) {
                  AppletNavigation.field_b[5] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 121, "subscription_cost_monthly,6");
                if (null != var2) {
                  AppletNavigation.field_b[6] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 124, "subscription_cost_monthly,7");
                if (null != var2) {
                  AppletNavigation.field_b[7] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 104, "subscription_cost_monthly,8");
                if (var2 != null) {
                  AppletNavigation.field_b[8] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 102, "subscription_cost_monthly,9");
                if (null != var2) {
                  AppletNavigation.field_b[9] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 118, "subscription_cost_monthly,10");
                if (null != var2) {
                  AppletNavigation.field_b[10] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 103, "subscription_cost_monthly,11");
                if (var2 != null) {
                  AppletNavigation.field_b[11] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 108, "subscription_cost_monthly,12");
                if (var2 != null) {
                  AppletNavigation.field_b[12] = ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                var2 = AgeValidator.loadClientTextBytes((byte) 88, "sentence_separator");
                if (null != var2) {
                  ClientResourceDecoders.decodeCp1252Bytes(0, var2);
                }
                ValidationStatusIcon.field_D = null;
            }
            void run() {
                var3 = Bounce.field_N;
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
                  stackIn_2609_0 = (RuntimeException) (var2_ref);
                  stackIn_2609_1 = new StringBuilder().append("cg.B(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_2610_2 = "null";
                  } else {
                    stackIn_2610_2 = "{...}";
                  }
                  throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_2609_0), ((StringBuilder) (Object) stackIn_2609_1).append(stackIn_2610_2).append(')').toString());
                }
                if (var3 != 0) {
                  var4 = AppletShell.field_j;
                  var4++;
                  AppletShell.field_j = var4;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    static {
    }
}
