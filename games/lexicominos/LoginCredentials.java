/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class LoginCredentials {
    static int field_a;
    static ArchiveNetworkClient field_b;

    public static void clearCredentialSupportReference(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          if (param0) {
            LoginCredentials.clearCredentialSupportReference(true);
          }
          field_b = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var1), "kb.C(" + param0 + ')');
        }
    }

    final static void loadSharedInterfaceText(int param0, ResourceArchive param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2609_0;
            StringBuilder stackIn_2609_1;
            String stackIn_2610_2;
            boolean stackIn_2618_0;
            RuntimeException decompiledCaughtException;
            byte[] var2;
            RuntimeException var2_ref;
            int var3;
            int var4;
            int param0;
            ResourceArchive param1;
            boolean finished;
            ClientTextLoader(int initialParam0, ResourceArchive initialParam1) {
                this.param0 = initialParam0;
                this.param1 = initialParam1;
                this.stackIn_2609_0 = null;
                this.stackIn_2609_1 = null;
                this.stackIn_2610_2 = null;
                this.stackIn_2618_0 = false;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
                this.var4 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                SocialContactEntry.field_eb = param1;
                var2 = StandardContentDialog.readSharedTextResource(33, "loginm3");
                if (var2 != null) {
                  NetworkGameClient.field_t = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "loginm2");
                if (var2 != null) {
                  ArchiveLoadStep.field_h = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "loginm1");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "idlemessage20min");
                if (var2 != null) {
                  RichTextLayout.field_i = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "error_js5crc");
                if (var2 != null) {
                  GuestPlayConfirmationForm.field_H = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "error_js5io");
                if (var2 != null) {
                  AppletCanvasSupport.field_b = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "error_js5connect_full");
                if (null != var2) {
                  DialWidgetPainter.field_b = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "error_js5connect");
                if (var2 != null) {
                  ArchiveIndex.field_g = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "login_gameupdated");
                if (null != var2) {
                  DebouncedFieldValidator.field_f = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_unable");
                if (null != var2) {
                  IntHashTable.field_d = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_ineligible");
                if (var2 != null) {
                  DualLinkHashTable.field_b = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "usernameprompt");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "passwordprompt");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "andagainprompt");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "ticketing_read");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "ticketing_ignore");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "ticketing_oneunread");
                if (null != var2) {
                  WordBoardDictionary.field_d = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "ticketing_xunread");
                if (var2 != null) {
                  PendingIntArrayQuery.field_m = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "ticketing_gotowebsite");
                if (null != var2) {
                  StrongCacheEntry.field_u = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "ticketing_waitingformessages");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_chat_on");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_chat_friends");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_chat_off");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_chat_lobby");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_chat_public");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_chat_ignore");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_chat_tips");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_chat_game");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_chat_private");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_x_entered_game");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_x_joined_your_game");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_x_entered_other_game");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_x_left_lobby");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_x_lost_con");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_x_cannot_join_full");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_x_cannot_join_inprogress");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_x_declined_invite");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_x_withdrew_request");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_x_removed");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_x_dropped_out");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_entered_other_game");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_game_is_full");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_game_has_started");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_you_declined_invite");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_invite_withdrawn");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_request_declined");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_request_withdrawn");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_all_players_have_left");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_lobby_name");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_lobby_rating");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_lobby_friend_add");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_lobby_friend_rm");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_lobby_name_add");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_lobby_name_rm");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_lobby_location");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_gamelist_all_games");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_gamelist_status");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_gamelist_owner");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_gamelist_players");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_gamelist_avg_rating");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_gamelist_options");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_gamelist_elapsed_time");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_play_rated");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_create_unrated");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_options");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_options_whocanjoin");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_options_players");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_options_dontmind");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_options_allow_spectate");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_options_ratedgametype");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "yes");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "no");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_invite_players");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "close");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "add_x_to_friends");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "add_x_to_ignore");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rm_x_from_friends");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rm_x_from_ignore");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "send_pm_to_x");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "send_qc_to_x");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "send_pm");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "invite_accept_xs_game");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "invite_decline_xs_game");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "join_xs_game");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "join_request_xs_game");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "join_withdraw_request_xs_game");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_gameopt_kick_x_from_this_game");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_gameopt_withdraw_invite_to_x");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_gameopt_accept_x_into_game");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_gameopt_reject_x_from_game");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_gameopt_invite_x_to_game");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "report_x_for_abuse");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var3 = -84 / ((-46 - param0) / 53);
                var2 = StandardContentDialog.readSharedTextResource(33, "unable_to_send_message_password_a");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unable_to_send_message_password_b");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_chat_lobby_show_all");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_chat_lobby_friends_only");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_chat_lobby_friends");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_chat_lobby_hide");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_chat_game_show_all");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_chat_game_friends_only");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_chat_game_friends");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_chat_game_hide");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_chat_pm_show_all");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_chat_pm_friends_only");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_chat_pm_friends");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mu_chat_invisible_and_silent_mode");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "you_have_been_removed_from_xs_game");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "your_rating_is_x");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "you_are_on_x_server");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rated_game");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unrated_game");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rated_game_tips");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "searching_for_opponent_singular");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "searching_for_opponents_plural");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "find_opponent_singular");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "find_opponents_plural");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rated_game_tips_setup_singular");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rated_game_tips_setup_plural");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "waiting_to_start_hint");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "your_game");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "game_full");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "join_requests_one");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "join_requests_many");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "xs_game");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "waiting_for_x_to_start_game");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "game_options_changed");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "players_x_of_y");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "message_lobby");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "quickchat_lobby");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "message_game");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "message_team");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "quickchat_game");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "kick");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "inviting_x");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "x_wants_to_join");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "accept");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "reject");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "invite");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "status_concluded");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "status_spectate");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "status_playing");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "status_join");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "status_private");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "status_full");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "players_in_game");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "you_are_invited_to_xs_game");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "asking_to_join_xs_game");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "who_can_join");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "you_can_join");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "you_can_ask_to_join");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "you_cannot_join_in_progress");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "you_can_spectate");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "you_can_not_spectate");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "spectate_xs_game");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "hide_players_in_xs_game");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "show_players_in_xs_game");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "connecting_to_friend_server_twoline");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "loading");
                if (var2 != null) {
                  ArchiveContainerDecoder.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "offline");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "multiconst_invite_only");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "multiconst_clan");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "multiconst_friends");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "multiconst_similar_rating");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "multiconst_open");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "no_options_available");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "reportabuse");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "presstabtochat");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "pressf10toquickchat");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "dob_chatdisabled");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "dob_enterforchat");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "tab_hidechattemporarily");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "esc_cancelprivatemessage");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "esc_cancelthisline");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "privatequickchat_from_x");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "privatequickchat_to_x");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "privatechat_blankarea_explanation");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "publicchat_unavailable_ratedgame");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "privatechat_friend_offline");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "privatechat_friend_notlisted");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "chatviewscrolledup");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "thisisrunescapeclan");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "thisisrunescapeclan_notowner");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "runescapeclan");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rated_membersonly");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_membersonly");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_1moreratedgame");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_moreratedgames");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_needrating");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_unratedonly");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_notunlocked");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_cannotbecombined1");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_cannotbecombined2");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_playernotmember");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_younotmember");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_playerneedsrating");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_youneedrating");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_playerneedsratedgames");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_youneedratedgames");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_playerneeds1ratedgame");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_youneed1ratedgame");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_playerhasntunlocked");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_youhaventunlocked");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_trychanging1");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_trychanging2");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_needchanging1");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_needchanging2");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_mightchange");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_playersdontqualify");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_playersdontqualify_selectgametab");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_unselectedoptions");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_pleaseselectoption1");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_pleaseselectoption2");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_badnumplayers");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_inviteplayers_or_trychanging1");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_inviteplayers_or_trychanging2");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_novalidcombos");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameopt_pleasetrychanging");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "ra_title");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "ra_mutethisplayer");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "ra_suggestmute");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "ra_intro");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "ra_intro_no_name");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "ra_explanation");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rule_pillar_0");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rule_0_0");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rule_0_1");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rule_0_2");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rule_0_3");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rule_0_4");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rule_0_5");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rule_pillar_1");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rule_1_0");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rule_1_1");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rule_1_2");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rule_1_3");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rule_1_4");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rule_pillar_2");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rule_2_0");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rule_2_1");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rule_2_2");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "createafreeaccount");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "cancel");
                if (null != var2) {
                  DualLinkHashTable.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "pleaselogintoplay");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "pleaselogin");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "pleaselogin_member");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "invaliduserorpass");
                if (var2 != null) {
                  DropTargetWidgetContainer.field_C = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "pleasetryagain");
                if (null != var2) {
                  GradientPanelPainter.field_u = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "pleasereenterpass");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "playfreeversion");
                if (var2 != null) {
                  RankingRequestQueue.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "reloadgame");
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  StripedProgressWidget.field_B = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "toserverlist");
                if (var2 != null) {
                  SocialUpdateHandler.field_b = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "tocustomersupport");
                if (null != var2) {
                  OverlayMenuInput.field_b = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "changedisplayname");
                if (null != var2) {
                  StandardContentDialog.field_eb = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "returntohomepage");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "justplay");
                if (null != var2) {
                  EmailLoginCredentials.field_f = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "justplay_excl");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "login");
                if (var2 != null) {
                  BufferedRandomAccessFile.field_i = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "goback");
                if (null != var2) {
                  ProxySocketConnector.field_g = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "otheroptions");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "proceed");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "connectingtoserver");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "pleasewait");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "logging_in");
                if (var2 != null) {
                  DualLinkNode.field_o = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "reconnect");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "backtoerror");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "pleasecheckinternet");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "attemptingtoreconnect");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "connectionlost_reconnecting");
                if (null != var2) {
                  TileLetterRenderer.field_c = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "connectionlost_withreason");
                if (var2 != null) {
                  Lexicominos.field_F = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "passwordverificationrequired");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "invalidpass");
                if (var2 != null) {
                  Base37LoginCredentials.field_j = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "retry");
                if (var2 != null) {
                  SliderWidgetPainter.field_j = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "back");
                if (var2 != null) {
                  EmailLoginCredentials.field_e = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "exitfullscreenmode");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "quittowebsite");
                if (var2 != null) {
                  AppletCanvasSupport.field_d = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "connectionrestored");
                if (null != var2) {
                  LoginIdentifier.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "warning_ifyouquit");
                if (var2 != null) {
                  IntroAnimationDecoder.field_d = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "warning_ifyouquitorleavepage");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "resubscribe_withoutlosing_fs");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "resubscribe_withoutlosing");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "customersupport_withoutlosing_fs");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "customersupport_withoutlosing");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "js5help_withoutlosing_fs");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "js5help_withoutlosing");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "checkinternet_withoutlosing_fs");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "checkinternet_withoutlosing");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_intro");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_sameaccounttip_unnamed");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "dateofbirthprompt");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "fetchingcountrylist");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "countryprompt");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "countrylisterror");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "theonlypersonalquestions");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_submittingdata");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "check");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_pleasechooseausername");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_usernameblurb");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "checkingavailability");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "checking");
                if (var2 != null) {
                  ConnectedGameState.field_c = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_namealreadytaken");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_sameaccounttip_named");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_nosuggestions");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_alternativelygoback");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_available");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_willnowshowtermsandconditions");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "fetchingterms");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "termserror");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_iagree");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_idisagree");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_pleasescrolldowntoaccept");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_linkaddress");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "openinpopupwindow");
                if (null != var2) {
                  EncryptedBufferWriter.field_b = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create");
                if (null != var2) {
                  NameSuggestionsPanel.field_K = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_pleasechooseapassword");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_passwordblurb");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_nevergivepassword");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "creatingyouraccount");
                if (null != var2) {
                  LoginMethod.field_b = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_youmustaccept");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_passwordsdifferent");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_success");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "day");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "month");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "year");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "monthnames,0");
                if (var2 != null) {
                  Base37LoginCredentials.field_c[0] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "monthnames,1");
                if (null != var2) {
                  Base37LoginCredentials.field_c[1] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "monthnames,2");
                if (null != var2) {
                  Base37LoginCredentials.field_c[2] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "monthnames,3");
                if (null != var2) {
                  Base37LoginCredentials.field_c[3] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "monthnames,4");
                if (var2 != null) {
                  Base37LoginCredentials.field_c[4] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "monthnames,5");
                if (var2 != null) {
                  Base37LoginCredentials.field_c[5] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "monthnames,6");
                if (var2 != null) {
                  Base37LoginCredentials.field_c[6] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "monthnames,7");
                if (var2 != null) {
                  Base37LoginCredentials.field_c[7] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "monthnames,8");
                if (null != var2) {
                  Base37LoginCredentials.field_c[8] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "monthnames,9");
                if (null != var2) {
                  Base37LoginCredentials.field_c[9] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "monthnames,10");
                if (var2 != null) {
                  Base37LoginCredentials.field_c[10] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "monthnames,11");
                if (var2 != null) {
                  Base37LoginCredentials.field_c[11] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_welcome");
                if (null != var2) {
                  PendingAchievementSubmission.field_k = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_u13_welcome");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_createanaccount");
                if (var2 != null) {
                  DebouncedFieldValidator.field_d = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_username");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_displayname");
                if (null != var2) {
                  SocialContactEntry.field_kb = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_password");
                if (var2 != null) {
                  PayloadRequestWriter.field_b = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_password_confirm");
                if (null != var2) {
                  FieldValidationState.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_email");
                if (var2 != null) {
                  ArchiveLoadStep.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_email_confirm");
                if (null != var2) {
                  LoginPanel.field_C = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_age");
                if (var2 != null) {
                  AgeValidator.field_o = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_u13_email");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_u13_email_confirm");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_dob");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_country");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_alternatives_header");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_alternatives_select");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_suggestions");
                if (var2 != null) {
                  AccountDialogInput.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_more_suggestions");
                if (var2 != null) {
                  RichTextWidget.field_J = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_select_alternative");
                if (null != var2) {
                  MusicPatchNode.field_A = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_optin_news");
                if (null != var2) {
                  IsaacRandom.field_j = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_agreeterms");
                if (null != var2) {
                  PasswordFieldPainter.field_y = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_u13terms");
                if (var2 != null) {
                  AccountNameAvailabilityValidator.field_p = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "login_username_email");
                if (null != var2) {
                  DequeWidgetContainer.field_y = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "login_username");
                if (null != var2) {
                  EmailLocalPartValidator.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "login_email");
                if (null != var2) {
                  GamePacketLengthTable.field_d = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "login_username_tooltip");
                if (var2 != null) {
                  DialWidgetPainter.field_i = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "login_password_tooltip");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "login_login_tooltip");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "login_create_tooltip");
                if (var2 != null) {
                  GameOverlayRenderer.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "login_justplay_tooltip");
                if (null != var2) {
                  CachedArchiveFactory.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "login_back_tooltip");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "login_no_displayname");
                if (var2 != null) {
                  FullscreenFrameSupport.field_c = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_username_tooltip");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_username_hint");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_displayname_tooltip");
                if (var2 != null) {
                  ValidatedTextField.field_Q = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_displayname_hint");
                if (var2 != null) {
                  NetworkGameClient.field_C = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_password_tooltip");
                if (null != var2) {
                  WeightedLruCache.field_f = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_password_hint");
                if (var2 != null) {
                  ProgressMessageDialog.field_nb = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_password_confirm_tooltip");
                if (var2 != null) {
                  DisplayNameSelectionPanel.field_C = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_email_tooltip");
                if (null != var2) {
                  AccountRegistrationPanel.field_L = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_email_confirm_tooltip");
                if (var2 != null) {
                  TileFallConstraint.field_l = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_age_tooltip");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.field_b = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_optin_news_tooltip");
                if (null != var2) {
                  ArchiveNetworkClient.field_c = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_u13_email_tooltip");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_u13_email_confirm_tooltip");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_dob_tooltip");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_country_tooltip");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_optin_tooltip");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_continue");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_username_unavailable");
                if (var2 != null) {
                  GameMusicSelector.field_b = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_username_available");
                if (var2 != null) {
                  GuestPlayConfirmationForm.field_D = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_alert_namelength");
                if (var2 != null) {
                  NineSliceFrame.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_alert_namechars");
                if (null != var2) {
                  NineSliceFrame.field_c = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_alert_nameleadingspace");
                if (var2 != null) {
                  HorizontalFrameRenderer.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_alert_doublespace");
                if (var2 != null) {
                  StartupLogoRenderer.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_alert_passchars");
                if (null != var2) {
                  StartupLogoRenderer.field_d = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_alert_passrepeated");
                if (null != var2) {
                  ArchiveLoadingProgress.field_b = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_alert_passlength");
                if (null != var2) {
                  IsaacRandom.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_alert_passcontainsname");
                if (null != var2) {
                  AgeValidator.field_l = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_alert_passcontainsemail");
                if (var2 != null) {
                  DialogTransitionPhase.field_e = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_alert_passcontainsname_partial");
                if (var2 != null) {
                  WordTileAnimation.field_s = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_alert_checkname");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_alert_invalidemail");
                if (null != var2) {
                  FloatingScoreLabel.field_j = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_alert_email_unavailable");
                if (var2 != null) {
                  QuickChatPhrase.field_t = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_alert_invaliddate");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_alert_invalidage");
                if (null != var2) {
                  Bzip2State.field_d = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_alert_yearrange");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_alert_mismatch");
                if (var2 != null) {
                  ContentTransitionDialog.field_cb = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_passwordvalid");
                if (null != var2) {
                  GameAppletShell.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_emailvalid");
                if (var2 != null) {
                  DiskArchiveRequest.field_x = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "create_account_success");
                if (null != var2) {
                  DialogMessagePane.field_G = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "invalid_name");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "cannot_add_yourself");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unable_to_add_friend");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unable_to_add_ignore");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unable_to_delete_friend");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unable_to_delete_ignore");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "friendlistfull");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "friendlistdupe");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "friendnotfound");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "ignorelistfull");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "ignorelistdupe");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "ignorenotfound");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "removeignorefirst");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "removefriendfirst");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "enterfriend_add");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "enterfriend_del");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "enterignore_add");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "enterignore_del");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "text_removed_from_game");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "text_lobby_pleaselogin_free");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "opengl");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "sse");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "purejava");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "waitingfor_graphics");
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_s = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "waitingfor_models");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "waitingfor_fonts");
                if (null != var2) {
                  ValidationStatusWidget.field_P = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "waitingfor_soundeffects");
                if (var2 != null) {
                  ArchiveIndex.field_h = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "waitingfor_music");
                if (null != var2) {
                  DiskArchiveRequest.field_y = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "waitingfor_instruments");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "waitingfor_levels");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "waitingfor_extradata");
                if (null != var2) {
                  LoginCredentialsFactory.field_c = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "waitingfor_languages");
                if (var2 != null) {
                  GameMenuController.field_f = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "waitingfor_textures");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "waitingfor_animations");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "loading_graphics");
                if (null != var2) {
                  IsaacRandom.field_e = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "loading_models");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "loading_fonts");
                if (null != var2) {
                  TintedButtonPainter.field_t = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "loading_soundeffects");
                if (var2 != null) {
                  MusicPatchPcmStream.field_p = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "loading_music");
                if (null != var2) {
                  AccountTextSupport.field_d = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "loading_instruments");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "loading_levels");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "loading_extradata");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_c = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "loading_languages");
                if (null != var2) {
                  GamePacketLengthTable.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "loading_textures");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "loading_animations");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unpacking_graphics");
                if (null != var2) {
                  ViewportSizingController.field_q = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unpacking_models");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unpacking_soundeffects");
                if (var2 != null) {
                  ArchiveContainerDecoder.field_b = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unpacking_music");
                if (var2 != null) {
                  OfflineStartupSupport.field_b = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unpacking_levels");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unpacking_languages");
                if (null != var2) {
                  DisplayMode.field_j = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unpacking_animations");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unpacking_toolkit");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "instructions");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "tutorial");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "playtutorial");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "sound_colon");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "music_colon");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "fullscreen");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "screensize");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "highscores");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rankings");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "achievements");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "achievementsthisgame");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "achievementsthissession");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "watchintroduction");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "quit");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "login_createaccount");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "tohighscores");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "returntomainmenu");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "returntopausemenu");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "returntooptionsmenu_notpaused");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mainmenu");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "pausemenu");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "optionsmenu_notpaused");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "menu");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "selectlevel");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "nextlevel");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "startgame");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "newgame");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "resumegame");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "resumetutorial");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "skip");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                var2 = StandardContentDialog.readSharedTextResource(33, "skiptutorial");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "skipending");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "restartlevel");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "endtest");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "endgame");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "endtutorial");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "ok");
                if (var2 != null) {
                  PasswordValidator.field_l = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "on");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "off");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "previous");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "prev");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "next");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "graphics_colon");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "hotseatmultiplayer");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "entermultiplayerlobby");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "singleplayergame");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "returntogame");
                if (var2 != null) {
                  ArchiveIndex.field_e = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "endgameresign");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "offerdraw");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "canceldraw");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "acceptdraw");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "resign");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "returntolobby");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "cont");
                if (null != var2) {
                  WidgetStateStyle.field_h = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "continue_spectating");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "messages");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "graphics_fastest");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "graphics_medium");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "graphics_best");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "graphics_directx");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "graphics_opengl");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "graphics_java");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "graphics_quality_high");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "graphics_quality_low");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "graphics_mode");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "graphics_quality");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mode");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "quality");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "keys");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "objective");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "currentobjective");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "pressescforpausemenu");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "pressescforpausemenuortoskiptutorial");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "pressescforoptionsmenu_doesntpause");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "pressescforoptionsmenu_doesntpause_short");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "powerups");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "latestlevel_suffix");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unreachedlevel_name");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unreachedlevel_cannotplayreason");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unreachedlevel_cannotplayreason_shorter");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unreachedworld_cannotplayreason");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "memberslevel_name");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "memberslevel_cannotplayreason");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "membersworld_cannotplayreason");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unreachedlevel_createtip");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unreachedlevel_createtip_line1");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unreachedlevel_createtip_line2");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "unreachedlevel_logintip");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "memberslevel_logintip");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "displayname_none");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "levelxofy1");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "levelxofy2");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "levelxofy");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "ingame_level");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mouseoveranicon");
                if (null != var2) {
                  TextFieldValidator.field_k = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "notyetachieved");
                if (null != var2) {
                  ProgressMessageDialog.field_mb = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "achieved");
                if (null != var2) {
                  AccountTextSupport.field_c = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "orbpoints");
                if (null != var2) {
                  UiWidget.field_s = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "orbcoins");
                if (null != var2) {
                  DualLinkHashTable.field_i = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "orbpoints_colon");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "orbcoins_colon");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "achieved_colon_description");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "secretachievement");
                if (null != var2) {
                  TileDropGraphBuilder.field_b = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "no_highscores");
                if (null != var2) {
                  PcmOutputWorker.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "hs_name");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "hs_level");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "hs_fromlevel");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "hs_tolevel");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "hs_score");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "hs_end");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "ingame_score");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "score_colon");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_leavegame");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_offerrematch");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_offerrematch_unrated");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_acceptrematch");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_acceptrematch_unrated");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_cancelrematch");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_cancelrematch_unrated");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_rematchnewgame");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_rematchnewgame_unrated");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_x_wantstodraw");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_x_offersrematch");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_x_offersrematch_unrated");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_youofferrematch");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_youofferrematch_unrated");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_youofferdraw");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_youresigned");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_youresigned_rematch");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_x_hasresignedandleft");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_x_hasresigned_rematch");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_x_hasresigned");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_x_hasleft");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_x_haswon");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_youhavewon");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_gamedrawn");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_timeremaining");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_x_turn");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_yourturn");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "gameover");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_hidechat");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_showchat_nounread");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_showchat_unread1");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mp_showchat_unread2");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "click_to_quickchat");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "autorespond");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "quickchat_help");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "quickchat_help_title");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "quickchat_shortcut_help,0");
                if (var2 != null) {
                  AchievementSubmissionQueue.field_b[0] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "quickchat_shortcut_help,1");
                if (var2 != null) {
                  AchievementSubmissionQueue.field_b[1] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "quickchat_shortcut_help,2");
                if (null != var2) {
                  AchievementSubmissionQueue.field_b[2] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "quickchat_shortcut_help,3");
                if (null != var2) {
                  AchievementSubmissionQueue.field_b[3] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "quickchat_shortcut_help,4");
                if (null != var2) {
                  AchievementSubmissionQueue.field_b[4] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "quickchat_shortcut_help,5");
                if (null != var2) {
                  AchievementSubmissionQueue.field_b[5] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "quickchat_shortcut_keys,0");
                if (var2 != null) {
                  LocalizedGameTextLoader.field_a[0] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "quickchat_shortcut_keys,1");
                if (var2 != null) {
                  LocalizedGameTextLoader.field_a[1] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "quickchat_shortcut_keys,2");
                if (null != var2) {
                  LocalizedGameTextLoader.field_a[2] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "quickchat_shortcut_keys,3");
                if (null != var2) {
                  LocalizedGameTextLoader.field_a[3] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "quickchat_shortcut_keys,4");
                if (var2 != null) {
                  LocalizedGameTextLoader.field_a[4] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "quickchat_shortcut_keys,5");
                if (null != var2) {
                  LocalizedGameTextLoader.field_a[5] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "keychar_the_character_under_questionmark");
                if (null != var2) {
                  IntHashTable.decodeCp1252Byte(var2[0], (byte) 26);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rating_noratings");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rating_rating");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rating_played");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rating_won");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rating_lost");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rating_drawn");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "benefits_fullscreen");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "benefits_noadverts");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "benefits_price");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "members_expansion_benefits,0");
                if (var2 != null) {
                  QuickChatPhraseLoader.field_c[0] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "members_expansion_benefits,1");
                if (null != var2) {
                  QuickChatPhraseLoader.field_c[1] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "members_expansion_benefits,2");
                if (null != var2) {
                  QuickChatPhraseLoader.field_c[2] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "members_expansion_price_top");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "members_expansion_price_bottom");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "reconnect_lost_seq,0");
                if (null != var2) {
                  RichTextWidget.field_L[0] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "reconnect_lost_seq,1");
                if (null != var2) {
                  RichTextWidget.field_L[1] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "reconnect_lost_seq,2");
                if (var2 != null) {
                  RichTextWidget.field_L[2] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "reconnect_lost_seq,3");
                if (var2 != null) {
                  RichTextWidget.field_L[3] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "reconnect_lost");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "reconnect_restored");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "reconnect_please_check");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "reconnect_wait");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "reconnect_retry");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "reconnect_resume");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "reconnect_or");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "reconnect_exitfs");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "reconnect_exitfs_quit");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "reconnect_quit");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "reconnect_check_fs");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "reconnect_check_nonfs");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "fs_accept_beforeaccept");
                if (null != var2) {
                  WidgetStateStyle.field_c = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "fs_button_accept");
                if (var2 != null) {
                  AlternateBase37LoginCredentials.field_l = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "fs_accept_afteraccept");
                if (var2 != null) {
                  ModalDialogHost.field_F = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "fs_button_cancel");
                if (null != var2) {
                  SocialUpdateHandler.field_c = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "fs_accept_aftercancel");
                if (var2 != null) {
                  ClientConnectionSetup.field_b = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "fs_accept_countdown_sing");
                if (var2 != null) {
                  OfflineStartupSupport.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "fs_accept_countdown_pl");
                if (null != var2) {
                  SingleChildWidgetContainer.field_z = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "fs_nonmember");
                if (var2 != null) {
                  EmailFormatValidator.field_m = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "fs_button_close");
                if (null != var2) {
                  NodeHashTableIterator.field_d = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "fs_button_members");
                if (null != var2) {
                  DropTargetWidgetContainer.field_E = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "fs_unavailable");
                if (null != var2) {
                  GameAppletShell.field_m = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "fs_unavailable_try_signed_applet");
                if (var2 != null) {
                  OverlayMenuInput.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "fs_focus");
                if (var2 != null) {
                  AccountRegistrationPanel.field_B = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "fs_focus_or_resolution");
                if (var2 != null) {
                  BufferedSocket.field_e = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "fs_timeout");
                if (var2 != null) {
                  StandardContentDialog.field_db = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "fs_button_tryagain");
                if (var2 != null) {
                  MidiPcmStream.field_p = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "graphics_ui_fs_countdown");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mb_caption_title");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mb_including_gamename");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mb_full_access_1");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mb_full_access_2");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mb_achievement_count_1");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mb_achievement_count_2");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mb_exclusive_1");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mb_exclusive_2");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "me_extra_benefits");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "hs_friend_tip");
                if (var2 != null) {
                  CoverageFontBuilder.field_b = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "hs_friend_tip_multi");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "hs_mode_name,0");
                if (null != var2) {
                  CoverageFontBuilder.field_a[0] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "hs_mode_name,1");
                if (var2 != null) {
                  CoverageFontBuilder.field_a[1] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "hs_mode_name,2");
                if (null != var2) {
                  CoverageFontBuilder.field_a[2] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rating_mode_name,0");
                if (null != var2) {
                  DualLinkHashTable.field_f[0] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rating_mode_name,1");
                if (var2 != null) {
                  DualLinkHashTable.field_f[1] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rating_mode_long_name,0");
                if (null != var2) {
                  PayloadRequestWriter.field_a[0] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "rating_mode_long_name,1");
                if (var2 != null) {
                  PayloadRequestWriter.field_a[1] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "graphics_config_fixed_size");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "graphics_config_resizable");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "graphics_config_fullscreen");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "graphics_config_done");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "graphics_config_apply");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "graphics_config_title");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "graphics_config_instruction");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "graphics_config_need_memory");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "pleasewait_dotdotdot");
                if (null != var2) {
                  IntrusiveDequeCursor.field_b = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "serviceunavailable");
                if (var2 != null) {
                  EmailFormatValidator.field_l = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "createtouse");
                if (var2 != null) {
                  ModalDialog.field_G = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "achievementsoffline");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "warning");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "DEFAULT_PLAYER_NAME");
                if (null != var2) {
                  ValidationStatusIcon.field_G = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin1");
                if (null != var2) {
                  QuickChatPhrase.field_u = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin2,1");
                if (var2 != null) {
                  LabeledWidgetContainer.field_C[1] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin2,2");
                if (var2 != null) {
                  LabeledWidgetContainer.field_C[2] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin2,3");
                if (null != var2) {
                  LabeledWidgetContainer.field_C[3] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin2,4");
                if (null != var2) {
                  LabeledWidgetContainer.field_C[4] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin2,5");
                if (null != var2) {
                  LabeledWidgetContainer.field_C[5] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin2,6");
                if (null != var2) {
                  LabeledWidgetContainer.field_C[6] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin2,7");
                if (var2 != null) {
                  LabeledWidgetContainer.field_C[7] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin3,1");
                if (null != var2) {
                  QuickChatPhraseLoader.field_e[1] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin3,2");
                if (var2 != null) {
                  QuickChatPhraseLoader.field_e[2] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin3,3");
                if (var2 != null) {
                  QuickChatPhraseLoader.field_e[3] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin3,4");
                if (var2 != null) {
                  QuickChatPhraseLoader.field_e[4] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin3,5");
                if (var2 != null) {
                  QuickChatPhraseLoader.field_e[5] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin3,6");
                if (var2 != null) {
                  QuickChatPhraseLoader.field_e[6] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin3,7");
                if (var2 != null) {
                  QuickChatPhraseLoader.field_e[7] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "discard");
                if (null != var2) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin4,1");
                if (null != var2) {
                  ClientConnectionSetup.field_c[1] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin4,2");
                if (null != var2) {
                  ClientConnectionSetup.field_c[2] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin4,3");
                if (var2 != null) {
                  ClientConnectionSetup.field_c[3] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin4,4");
                if (null != var2) {
                  ClientConnectionSetup.field_c[4] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin4,5");
                if (var2 != null) {
                  ClientConnectionSetup.field_c[5] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin4,6");
                if (var2 != null) {
                  ClientConnectionSetup.field_c[6] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin4,7");
                if (var2 != null) {
                  ClientConnectionSetup.field_c[7] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin_notloggedin");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin_alternate,1");
                if (null != var2) {
                  LogoRotationTransform.field_a[1] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin_alternate,2");
                if (null != var2) {
                  LogoRotationTransform.field_a[2] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin_alternate,3");
                if (var2 != null) {
                  LogoRotationTransform.field_a[3] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin_alternate,4");
                if (null != var2) {
                  LogoRotationTransform.field_a[4] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin_alternate,5");
                if (null != var2) {
                  LogoRotationTransform.field_a[5] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin_alternate,6");
                if (var2 != null) {
                  LogoRotationTransform.field_a[6] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "mustlogin_alternate,7");
                if (var2 != null) {
                  LogoRotationTransform.field_a[7] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "subscription_cost_monthly,0");
            }
            void loadSubscriptionText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  LogoMaterial.field_b[0] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "subscription_cost_monthly,1");
                if (null != var2) {
                  LogoMaterial.field_b[1] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "subscription_cost_monthly,2");
                if (var2 != null) {
                  LogoMaterial.field_b[2] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "subscription_cost_monthly,3");
                if (null != var2) {
                  LogoMaterial.field_b[3] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "subscription_cost_monthly,4");
                if (null != var2) {
                  LogoMaterial.field_b[4] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "subscription_cost_monthly,5");
                if (var2 != null) {
                  LogoMaterial.field_b[5] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "subscription_cost_monthly,6");
                if (null != var2) {
                  LogoMaterial.field_b[6] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "subscription_cost_monthly,7");
                if (var2 != null) {
                  LogoMaterial.field_b[7] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "subscription_cost_monthly,8");
                if (var2 != null) {
                  LogoMaterial.field_b[8] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "subscription_cost_monthly,9");
                if (var2 != null) {
                  LogoMaterial.field_b[9] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "subscription_cost_monthly,10");
                if (var2 != null) {
                  LogoMaterial.field_b[10] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "subscription_cost_monthly,11");
                if (var2 != null) {
                  LogoMaterial.field_b[11] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "subscription_cost_monthly,12");
                if (null != var2) {
                  LogoMaterial.field_b[12] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                var2 = StandardContentDialog.readSharedTextResource(33, "sentence_separator");
                if (var2 != null) {
                  AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
                }
                SocialContactEntry.field_eb = null;
            }
            void run() {
                var4 = Lexicominos.field_L ? 1 : 0;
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
                  stackIn_2609_0 = (RuntimeException) (var2_ref);
                  stackIn_2609_1 = new StringBuilder().append("kb.F(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_2610_2 = "null";
                  } else {
                    stackIn_2610_2 = "{...}";
                  }
                  throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_2609_0), ((StringBuilder) (Object) stackIn_2609_1).append(stackIn_2610_2).append(')').toString());
                }
                if (var4 != 0) {
                  stackIn_2618_0 = (!GameAppletShell.field_k);
                  GameAppletShell.field_k = stackIn_2618_0;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    abstract LoginCredentialKind getCredentialKind(byte param0);

    abstract void writeCredentials(PacketBuffer param0, int param1);

    final static LoginMethod readRememberedLoginMethod(byte param0, java.applet.Applet param1) {
        String var2 = null;
        RuntimeException var2_ref = null;
        LoginMethod[] var3 = null;
        int var4 = 0;
        LoginMethod var5 = null;
        int var6 = 0;
        LoginMethod stackIn_3_0 = null;
        boolean stackIn_7_0 = false;
        LoginMethod stackIn_11_0 = null;
        int stackIn_14_0 = 0;
        LoginMethod stackIn_18_0 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_6_0;
        var6 = Lexicominos.field_L ? 1 : 0;
        try {
          var2 = LogoMaterial.getCookieValue((byte) 117, "jagex-last-login-method", param1);
          if (null == var2) {
            stackIn_3_0 = IntHashTable.field_b;
            return stackIn_3_0;
          }
          var3 = Bzip2State.getSupportedLoginMethods((byte) -100);
          var4 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var3.length <= var4))) {
            var5 = var3[var4];
            stackOut_6_0 = var5.matchesLoginMethod(84, var2);
            stackIn_14_0 = stackOut_6_0 ? 1 : 0;
            stackIn_7_0 = stackOut_6_0;
            if (var6 == 0) {
              if (stackIn_7_0) {
                stackIn_11_0 = var5;
                return stackIn_11_0;
              }
              var4++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_14_0 = param0;
          }
          if (stackIn_14_0 > -15) {
            field_a = -65;
          }
          stackIn_18_0 = IntHashTable.field_b;
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_22_0 = var2_ref;
          stackIn_22_1 = new StringBuilder().append("kb.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    final static int bitLength(int param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int stackIn_21_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = 0;
          if (param0 < 0 ||
            param0 >= 65536) {
            param0 = param0 >>> 16;
            var2_int += 16;
          }
          if (param0 >= 256) {
            param0 = param0 >>> 8;
            var2_int += 8;
          }
          if (param0 >= 16) {
            param0 = param0 >>> 4;
            var2_int += 4;
          }
          if (param0 >= 4) {
            var2_int += 2;
            param0 = param0 >>> 2;
          }
          if (param1 != 16) {
            LoginCredentials.loadSharedInterfaceText(17, (ResourceArchive) null);
          }
          if (param0 >= 1) {
            var2_int++;
            param0 = param0 >>> 1;
          }
          stackIn_21_0 = var2_int + param0;
          return stackIn_21_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var2), "kb.D(" + param0 + ',' + param1 + ')');
        }
    }

    static {
    }
}
