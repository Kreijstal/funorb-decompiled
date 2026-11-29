/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class oj {
    static int[] field_e;
    static Sprite field_d;
    static int[] field_a;
    static int field_f;
    static Sprite field_b;
    static int field_c;
    static int[][] field_g;

    public static void a(int param0) {
        try {
          field_g = (int[][]) null;
          int var1_int = -32 % ((17 - param0) / 56);
          field_b = null;
          field_d = null;
          field_e = null;
          field_a = null;
        } catch (RuntimeException runtimeException) {
          throw oj.wrapException((Throwable) ((Object) runtimeException), "oj.B(" + param0 + ')');
        }
    }

    final static void loadSharedInterfaceText(int param0, ResourceArchive param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2620_0;
            StringBuilder stackIn_2620_1;
            String stackIn_2621_2;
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
                this.stackIn_2620_0 = null;
                this.stackIn_2620_1 = null;
                this.stackIn_2621_2 = null;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
                this.var4 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                ji.field_r = param1;
                var2 = MusicPatchNode.a("loginm3", false);
                if (var2 != null) {
                  aj.field_d = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("loginm2", false);
                if (var2 != null) {
                  FullscreenStatusDialog.field_ib = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("loginm1", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("idlemessage20min", false);
                if (null != var2) {
                  wh.field_a = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("error_js5crc", false);
                if (null != var2) {
                  Bzip2State.field_y = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("error_js5io", false);
                if (var2 != null) {
                  RadialSelectorWidget.field_R = StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("error_js5connect_full", false);
                if (var2 != null) {
                  vi.field_b = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("error_js5connect", false);
                if (var2 != null) {
                  bk.field_r = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("login_gameupdated", false);
                if (null != var2) {
                  AccountInputValue.field_d = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_unable", false);
                if (var2 != null) {
                  StatefulWidgetStyle.field_u = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("create_ineligible", false);
                if (null != var2) {
                  pa.field_u = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("usernameprompt", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("passwordprompt", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("andagainprompt", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("ticketing_read", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("ticketing_ignore", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("ticketing_oneunread", false);
                if (null != var2) {
                  cl.field_A = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("ticketing_xunread", false);
                if (var2 != null) {
                  gh.field_r = StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("ticketing_gotowebsite", false);
                if (var2 != null) {
                  NanoFrameTimer.field_j = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("ticketing_waitingformessages", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_chat_on", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_chat_friends", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_chat_off", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_chat_lobby", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_chat_public", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_chat_ignore", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_chat_tips", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_chat_game", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_chat_private", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_x_entered_game", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_x_joined_your_game", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_x_entered_other_game", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_x_left_lobby", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_x_lost_con", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_x_cannot_join_full", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_x_cannot_join_inprogress", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_x_declined_invite", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_x_withdrew_request", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_x_removed", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_x_dropped_out", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("mu_entered_other_game", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_game_is_full", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("mu_game_has_started", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_you_declined_invite", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_invite_withdrawn", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_request_declined", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("mu_request_withdrawn", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_all_players_have_left", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_lobby_name", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_lobby_rating", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("mu_lobby_friend_add", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_lobby_friend_rm", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_lobby_name_add", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_lobby_name_rm", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("mu_lobby_location", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_gamelist_all_games", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("mu_gamelist_status", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_gamelist_owner", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_gamelist_players", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_gamelist_avg_rating", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_gamelist_options", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_gamelist_elapsed_time", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_play_rated", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_create_unrated", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_options", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("mu_options_whocanjoin", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_options_players", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_options_dontmind", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("mu_options_allow_spectate", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_options_ratedgametype", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("yes", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("no", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_invite_players", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("close", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("add_x_to_friends", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("add_x_to_ignore", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rm_x_from_friends", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rm_x_from_ignore", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("send_pm_to_x", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("send_qc_to_x", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("send_pm", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("invite_accept_xs_game", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("invite_decline_xs_game", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("join_xs_game", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("join_request_xs_game", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("join_withdraw_request_xs_game", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_gameopt_kick_x_from_this_game", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_gameopt_withdraw_invite_to_x", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_gameopt_accept_x_into_game", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_gameopt_reject_x_from_game", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_gameopt_invite_x_to_game", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("report_x_for_abuse", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("unable_to_send_message_password_a", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("unable_to_send_message_password_b", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("mu_chat_lobby_show_all", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_chat_lobby_friends_only", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_chat_lobby_friends", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_chat_lobby_hide", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("mu_chat_game_show_all", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_chat_game_friends_only", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_chat_game_friends", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_chat_game_hide", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_chat_pm_show_all", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_chat_pm_friends_only", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_chat_pm_friends", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mu_chat_invisible_and_silent_mode", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("you_have_been_removed_from_xs_game", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("your_rating_is_x", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("you_are_on_x_server", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rated_game", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("unrated_game", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rated_game_tips", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("searching_for_opponent_singular", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("searching_for_opponents_plural", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("find_opponent_singular", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("find_opponents_plural", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("rated_game_tips_setup_singular", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("rated_game_tips_setup_plural", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("waiting_to_start_hint", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("your_game", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("game_full", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("join_requests_one", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("join_requests_many", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("xs_game", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("waiting_for_x_to_start_game", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("game_options_changed", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("players_x_of_y", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("message_lobby", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("quickchat_lobby", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("message_game", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("message_team", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("quickchat_game", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("kick", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("inviting_x", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("x_wants_to_join", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("accept", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("reject", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("invite", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("status_concluded", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("status_spectate", false);
                if (param0 != -3798) {
                  field_f = 65;
                }
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("status_playing", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("status_join", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("status_private", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("status_full", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("players_in_game", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("you_are_invited_to_xs_game", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("asking_to_join_xs_game", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("who_can_join", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("you_can_join", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("you_can_ask_to_join", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("you_cannot_join_in_progress", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("you_can_spectate", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("you_can_not_spectate", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("spectate_xs_game", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("hide_players_in_xs_game", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("show_players_in_xs_game", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("connecting_to_friend_server_twoline", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("loading", false);
                if (null != var2) {
                  BufferedSocket.field_m = StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("offline", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("multiconst_invite_only", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("multiconst_clan", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("multiconst_friends", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("multiconst_similar_rating", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("multiconst_open", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("no_options_available", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("reportabuse", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("presstabtochat", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("pressf10toquickchat", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("dob_chatdisabled", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("dob_enterforchat", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("tab_hidechattemporarily", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("esc_cancelprivatemessage", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("esc_cancelthisline", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("privatequickchat_from_x", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("privatequickchat_to_x", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("privatechat_blankarea_explanation", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("publicchat_unavailable_ratedgame", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("privatechat_friend_offline", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("privatechat_friend_notlisted", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("chatviewscrolledup", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("thisisrunescapeclan", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("thisisrunescapeclan_notowner", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("runescapeclan", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("rated_membersonly", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_membersonly", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_1moreratedgame", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_moreratedgames", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_needrating", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("gameopt_unratedonly", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("gameopt_notunlocked", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_cannotbecombined1", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_cannotbecombined2", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("gameopt_playernotmember", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("gameopt_younotmember", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_playerneedsrating", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_youneedrating", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("gameopt_playerneedsratedgames", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_youneedratedgames", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_playerneeds1ratedgame", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_youneed1ratedgame", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("gameopt_playerhasntunlocked", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("gameopt_youhaventunlocked", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_trychanging1", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_trychanging2", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("gameopt_needchanging1", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_needchanging2", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_mightchange", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_playersdontqualify", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_playersdontqualify_selectgametab", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_unselectedoptions", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("gameopt_pleaseselectoption1", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_pleaseselectoption2", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("gameopt_badnumplayers", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_inviteplayers_or_trychanging1", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("gameopt_inviteplayers_or_trychanging2", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_novalidcombos", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("gameopt_pleasetrychanging", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("ra_title", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("ra_mutethisplayer", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("ra_suggestmute", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("ra_intro", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("ra_intro_no_name", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("ra_explanation", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rule_pillar_0", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rule_0_0", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rule_0_1", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rule_0_2", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("rule_0_3", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("rule_0_4", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rule_0_5", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rule_pillar_1", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rule_1_0", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("rule_1_1", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("rule_1_2", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rule_1_3", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("rule_1_4", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rule_pillar_2", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("rule_2_0", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rule_2_1", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rule_2_2", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("createafreeaccount", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("cancel", false);
                if (null != var2) {
                  FullscreenStatusDialog.field_fb = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("pleaselogintoplay", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("pleaselogin", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("pleaselogin_member", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("invaliduserorpass", false);
                if (null != var2) {
                  k.field_f = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("pleasetryagain", false);
                if (null != var2) {
                  StrongCacheEntry.field_z = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("pleasereenterpass", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("playfreeversion", false);
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  le.field_d = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("reloadgame", false);
                if (var2 != null) {
                  te.field_c = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("toserverlist", false);
                if (null != var2) {
                  aj.field_a = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("tocustomersupport", false);
                if (var2 != null) {
                  qc.field_b = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("changedisplayname", false);
                if (var2 != null) {
                  vj.field_e = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("returntohomepage", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("justplay", false);
                if (var2 != null) {
                  cj.field_k = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("justplay_excl", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("login", false);
                if (null != var2) {
                  MidiNoteMask.field_p = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("goback", false);
                if (var2 != null) {
                  DraggableWidgetContainer.field_Q = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("otheroptions", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("proceed", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("connectingtoserver", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("pleasewait", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("logging_in", false);
                if (var2 != null) {
                  nk.field_c = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("reconnect", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("backtoerror", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("pleasecheckinternet", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("attemptingtoreconnect", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("connectionlost_reconnecting", false);
                if (null != var2) {
                  ub.field_g = StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("connectionlost_withreason", false);
                if (var2 != null) {
                  GameApplet.field_a = StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("passwordverificationrequired", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("invalidpass", false);
                if (null != var2) {
                  ContentTransitionDialog.field_fb = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("retry", false);
                if (var2 != null) {
                  qb.field_e = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("back", false);
                if (var2 != null) {
                  ModalDialog.field_R = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("exitfullscreenmode", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("quittowebsite", false);
                if (var2 != null) {
                  ph.field_f = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("connectionrestored", false);
                if (var2 != null) {
                  bk.field_n = StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("warning_ifyouquit", false);
                if (null != var2) {
                  InteractiveWidget.field_J = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("warning_ifyouquitorleavepage", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("resubscribe_withoutlosing_fs", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("resubscribe_withoutlosing", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("customersupport_withoutlosing_fs", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("customersupport_withoutlosing", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("js5help_withoutlosing_fs", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("js5help_withoutlosing", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("checkinternet_withoutlosing_fs", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("checkinternet_withoutlosing", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_intro", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_sameaccounttip_unnamed", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("dateofbirthprompt", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("fetchingcountrylist", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("countryprompt", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("countrylisterror", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("theonlypersonalquestions", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_submittingdata", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("check", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_pleasechooseausername", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_usernameblurb", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("checkingavailability", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("checking", false);
                if (null != var2) {
                  hb.field_h = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_namealreadytaken", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_sameaccounttip_named", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_nosuggestions", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_alternativelygoback", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_available", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("create_willnowshowtermsandconditions", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("fetchingterms", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("termserror", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_iagree", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("create_idisagree", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_pleasescrolldowntoaccept", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_linkaddress", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("openinpopupwindow", false);
                if (null != var2) {
                  gh.field_z = StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("create", false);
                if (var2 != null) {
                  id.field_c = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_pleasechooseapassword", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_passwordblurb", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("create_nevergivepassword", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("creatingyouraccount", false);
                if (var2 != null) {
                  ViewportSizingController.field_a = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_youmustaccept", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_passwordsdifferent", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_success", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("day", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("month", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("year", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("monthnames,0", false);
                if (var2 != null) {
                  aj.field_e[0] = StrongCacheEntry.a(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.a("monthnames,1", false);
                if (var2 != null) {
                  aj.field_e[1] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("monthnames,2", false);
                if (null != var2) {
                  aj.field_e[2] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("monthnames,3", false);
                if (var2 != null) {
                  aj.field_e[3] = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("monthnames,4", false);
                if (null != var2) {
                  aj.field_e[4] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("monthnames,5", false);
                if (var2 != null) {
                  aj.field_e[5] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("monthnames,6", false);
                if (var2 != null) {
                  aj.field_e[6] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("monthnames,7", false);
                if (null != var2) {
                  aj.field_e[7] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("monthnames,8", false);
                if (null != var2) {
                  aj.field_e[8] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("monthnames,9", false);
                if (null != var2) {
                  aj.field_e[9] = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("monthnames,10", false);
                if (var2 != null) {
                  aj.field_e[10] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("monthnames,11", false);
                if (var2 != null) {
                  aj.field_e[11] = StrongCacheEntry.a(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.a("create_welcome", false);
                if (var2 != null) {
                  dk.field_g = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("create_u13_welcome", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_createanaccount", false);
                if (var2 != null) {
                  RandomAccessCacheFile.field_a = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_username", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_displayname", false);
                if (var2 != null) {
                  pa.field_t = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_password", false);
                if (var2 != null) {
                  NanoFrameTimer.field_n = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_password_confirm", false);
                if (null != var2) {
                  AlternateNumericLoginCredentials.field_k = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_email", false);
                if (var2 != null) {
                  SocketConnector.field_j = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("create_email_confirm", false);
                if (var2 != null) {
                  FullscreenFocusCanvas.field_f = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_age", false);
                if (null != var2) {
                  MusicPatchEnvelope.field_m = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_u13_email", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_u13_email_confirm", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_dob", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_country", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_alternatives_header", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_alternatives_select", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("create_suggestions", false);
                if (var2 != null) {
                  AccountRegistrationPanel.field_Y = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_more_suggestions", false);
                if (null != var2) {
                  UiComponent.field_y = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("create_select_alternative", false);
                if (var2 != null) {
                  aa.field_c = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_optin_news", false);
                if (var2 != null) {
                  ti.field_a = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_agreeterms", false);
                if (var2 != null) {
                  vh.field_g = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_u13terms", false);
                if (var2 != null) {
                  lc.field_m = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("login_username_email", false);
                if (null != var2) {
                  ea.field_b = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("login_username", false);
                if (var2 != null) {
                  DisplayNameSelectionPanel.field_N = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("login_email", false);
                if (null != var2) {
                  TowerLevelSession.field_d = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("login_username_tooltip", false);
                if (var2 != null) {
                  MenuFontResources.field_d = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("login_password_tooltip", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("login_login_tooltip", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("login_create_tooltip", false);
                if (var2 != null) {
                  am.field_c = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("login_justplay_tooltip", false);
                if (var2 != null) {
                  vk.field_c = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("login_back_tooltip", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("login_no_displayname", false);
                if (var2 != null) {
                  kg.field_eb = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("create_username_tooltip", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("create_username_hint", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_displayname_tooltip", false);
                if (var2 != null) {
                  AgeValidator.field_o = StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("create_displayname_hint", false);
                if (null != var2) {
                  te.field_a = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_password_tooltip", false);
                if (var2 != null) {
                  vl.field_c = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_password_hint", false);
                if (var2 != null) {
                  ua.field_b = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_password_confirm_tooltip", false);
                if (null != var2) {
                  bi.field_c = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("create_email_tooltip", false);
                if (null != var2) {
                  SecondaryNodeDeque.field_c = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_email_confirm_tooltip", false);
                if (null != var2) {
                  GameScreen.field_d = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_age_tooltip", false);
                if (null != var2) {
                  SecondaryNodeDeque.field_d = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_optin_news_tooltip", false);
                if (null != var2) {
                  AccountInputValue.field_c = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_u13_email_tooltip", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("create_u13_email_confirm_tooltip", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_dob_tooltip", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_country_tooltip", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("create_optin_tooltip", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_continue", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_username_unavailable", false);
                if (null != var2) {
                  qb.field_f = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_username_available", false);
                if (var2 != null) {
                  PacketBuffer.field_l = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_alert_namelength", false);
                if (null != var2) {
                  le.field_b = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_alert_namechars", false);
                if (null != var2) {
                  IsaacRandom.field_h = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_alert_nameleadingspace", false);
                if (var2 != null) {
                  InteractiveWidget.field_E = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_alert_doublespace", false);
                if (var2 != null) {
                  a.field_b = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_alert_passchars", false);
                if (null != var2) {
                  rd.field_j = StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("create_alert_passrepeated", false);
                if (null != var2) {
                  ah.field_c = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_alert_passlength", false);
                if (var2 != null) {
                  oh.field_c = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_alert_passcontainsname", false);
                if (null != var2) {
                  wc.field_f = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_alert_passcontainsemail", false);
                if (null != var2) {
                  GameScreen.field_a = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_alert_passcontainsname_partial", false);
                if (null != var2) {
                  k.field_k = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("create_alert_checkname", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_alert_invalidemail", false);
                if (var2 != null) {
                  GameClientBase.field_r = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_alert_email_unavailable", false);
                if (null != var2) {
                  kg.field_cb = StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("create_alert_invaliddate", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_alert_invalidage", false);
                if (var2 != null) {
                  ue.field_l = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_alert_yearrange", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_alert_mismatch", false);
                if (var2 != null) {
                  ki.field_c = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_passwordvalid", false);
                if (null != var2) {
                  ol.field_i = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_emailvalid", false);
                if (null != var2) {
                  BufferedCacheFile.field_c = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("create_account_success", false);
                if (null != var2) {
                  SecondaryNodeDeque.field_e = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("invalid_name", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("cannot_add_yourself", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("unable_to_add_friend", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("unable_to_add_ignore", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("unable_to_delete_friend", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("unable_to_delete_ignore", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("friendlistfull", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("friendlistdupe", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("friendnotfound", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("ignorelistfull", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("ignorelistdupe", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("ignorenotfound", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("removeignorefirst", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("removefriendfirst", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("enterfriend_add", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("enterfriend_del", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("enterignore_add", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("enterignore_del", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("text_removed_from_game", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("text_lobby_pleaselogin_free", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("opengl", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("sse", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("purejava", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("waitingfor_graphics", false);
                if (null != var2) {
                  DraggableWidgetContainer.field_K = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("waitingfor_models", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("waitingfor_fonts", false);
                if (null != var2) {
                  wf.field_a = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("waitingfor_soundeffects", false);
                if (null != var2) {
                  TowerPassageAndCombatState.field_a = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("waitingfor_music", false);
                if (var2 != null) {
                  RegistrationAgreementPane.field_L = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("waitingfor_instruments", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("waitingfor_levels", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("waitingfor_extradata", false);
                if (null != var2) {
                  ProgressMessageDialog.field_qb = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("waitingfor_languages", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("waitingfor_textures", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("waitingfor_animations", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("loading_graphics", false);
                if (null != var2) {
                  TowerSceneRenderer.field_m = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("loading_models", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("loading_fonts", false);
                if (var2 != null) {
                  ij.field_x = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("loading_soundeffects", false);
                if (null != var2) {
                  ie.field_c = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("loading_music", false);
                if (var2 != null) {
                  DebouncedFieldValidator.field_e = StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("loading_instruments", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("loading_levels", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("loading_extradata", false);
                if (null != var2) {
                  bk.field_l = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("loading_languages", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("loading_textures", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("loading_animations", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("unpacking_graphics", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_e = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("unpacking_models", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("unpacking_soundeffects", false);
                if (null != var2) {
                  DelegatingCanvas.field_a = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("unpacking_music", false);
                if (var2 != null) {
                  wc.field_a = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("unpacking_levels", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("unpacking_languages", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("unpacking_animations", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("unpacking_toolkit", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("instructions", false);
                if (var2 != null) {
                  DebouncedFieldValidator.field_g = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("tutorial", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("playtutorial", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("sound_colon", false);
                if (null != var2) {
                  DequeWidgetContainer.field_H = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("music_colon", false);
                if (null != var2) {
                  sd.field_f = StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("fullscreen", false);
                if (null != var2) {
                  MouseWheelInput.field_b = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("screensize", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("highscores", false);
                if (null != var2) {
                  a.field_e = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rankings", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("achievements", false);
                if (null != var2) {
                  ac.field_b = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("achievementsthisgame", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("achievementsthissession", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("watchintroduction", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("quit", false);
                if (var2 != null) {
                  ResourceArchive.field_d = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("login_createaccount", false);
                if (var2 != null) {
                  AccountServiceResult.field_f = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("tohighscores", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("returntomainmenu", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("returntopausemenu", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("returntooptionsmenu_notpaused", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mainmenu", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("pausemenu", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("optionsmenu_notpaused", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("menu", false);
                if (var2 != null) {
                  ImageProducerRasterBuffer.field_o = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("selectlevel", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("nextlevel", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("startgame", false);
                if (null != var2) {
                  ModalDialogHost.field_M = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("newgame", false);
                if (null != var2) {
                  wf.field_f = StrongCacheEntry.a(18990, var2);
                }
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                var2 = MusicPatchNode.a("resumegame", false);
                if (var2 != null) {
                  eb.field_i = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("resumetutorial", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("skip", false);
                if (var2 != null) {
                  DebouncedFieldValidator.field_d = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("skiptutorial", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("skipending", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("restartlevel", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("endtest", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("endgame", false);
                if (null != var2) {
                  cl.field_w = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("endtutorial", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("ok", false);
                if (var2 != null) {
                  FrameTimer.field_g = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("on", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("off", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("previous", false);
                if (var2 != null) {
                  ik.field_e = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("prev", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("next", false);
                if (null != var2) {
                  hl.field_a = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("graphics_colon", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("hotseatmultiplayer", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("entermultiplayerlobby", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("singleplayergame", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("returntogame", false);
                if (var2 != null) {
                  DequeWidgetContainer.field_E = StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("endgameresign", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("offerdraw", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("canceldraw", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("acceptdraw", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("resign", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("returntolobby", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("cont", false);
                if (var2 != null) {
                  be.field_a = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("continue_spectating", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("messages", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("graphics_fastest", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("graphics_medium", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("graphics_best", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("graphics_directx", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("graphics_opengl", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("graphics_java", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("graphics_quality_high", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("graphics_quality_low", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("graphics_mode", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("graphics_quality", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("mode", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("quality", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("keys", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("objective", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("currentobjective", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("pressescforpausemenu", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("pressescforpausemenuortoskiptutorial", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("pressescforoptionsmenu_doesntpause", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("pressescforoptionsmenu_doesntpause_short", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("powerups", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("latestlevel_suffix", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("unreachedlevel_name", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("unreachedlevel_cannotplayreason", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("unreachedlevel_cannotplayreason_shorter", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("unreachedworld_cannotplayreason", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("memberslevel_name", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("memberslevel_cannotplayreason", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("membersworld_cannotplayreason", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("unreachedlevel_createtip", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("unreachedlevel_createtip_line1", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("unreachedlevel_createtip_line2", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("unreachedlevel_logintip", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("memberslevel_logintip", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("displayname_none", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("levelxofy1", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("levelxofy2", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("levelxofy", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("ingame_level", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mouseoveranicon", false);
                if (null != var2) {
                  EmailLoginCredentials.field_c = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("notyetachieved", false);
                if (var2 != null) {
                  IntrusiveNode.field_a = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("achieved", false);
                if (null != var2) {
                  ViewportSizingController.field_p = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("orbpoints", false);
                if (var2 != null) {
                  vj.field_a = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("orbcoins", false);
                if (null != var2) {
                  ca.field_c = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("orbpoints_colon", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("orbcoins_colon", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("achieved_colon_description", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("secretachievement", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("no_highscores", false);
                if (var2 != null) {
                  MouseInputHandler.field_c = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("hs_name", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("hs_level", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("hs_fromlevel", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("hs_tolevel", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("hs_score", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("hs_end", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("ingame_score", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("score_colon", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_leavegame", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("mp_offerrematch", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_offerrematch_unrated", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("mp_acceptrematch", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_acceptrematch_unrated", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_cancelrematch", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_cancelrematch_unrated", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_rematchnewgame", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_rematchnewgame_unrated", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_x_wantstodraw", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("mp_x_offersrematch", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_x_offersrematch_unrated", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("mp_youofferrematch", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_youofferrematch_unrated", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_youofferdraw", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("mp_youresigned", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_youresigned_rematch", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_x_hasresignedandleft", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_x_hasresigned_rematch", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("mp_x_hasresigned", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_x_hasleft", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_x_haswon", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_youhavewon", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_gamedrawn", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_timeremaining", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_x_turn", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("mp_yourturn", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("gameover", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_hidechat", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_showchat_nounread", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_showchat_unread1", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mp_showchat_unread2", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("click_to_quickchat", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("autorespond", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("quickchat_help", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("quickchat_help_title", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("quickchat_shortcut_help,0", false);
                if (null != var2) {
                  TowerWallArtwork.field_c[0] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("quickchat_shortcut_help,1", false);
                if (null != var2) {
                  TowerWallArtwork.field_c[1] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("quickchat_shortcut_help,2", false);
                if (null != var2) {
                  TowerWallArtwork.field_c[2] = StrongCacheEntry.a(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.a("quickchat_shortcut_help,3", false);
                if (null != var2) {
                  TowerWallArtwork.field_c[3] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("quickchat_shortcut_help,4", false);
                if (null != var2) {
                  TowerWallArtwork.field_c[4] = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("quickchat_shortcut_help,5", false);
                if (var2 != null) {
                  TowerWallArtwork.field_c[5] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("quickchat_shortcut_keys,0", false);
                if (null != var2) {
                  ji.field_u[0] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("quickchat_shortcut_keys,1", false);
                if (null != var2) {
                  ji.field_u[1] = StrongCacheEntry.a(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.a("quickchat_shortcut_keys,2", false);
                if (null != var2) {
                  ji.field_u[2] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("quickchat_shortcut_keys,3", false);
                if (var2 != null) {
                  ji.field_u[3] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("quickchat_shortcut_keys,4", false);
                if (var2 != null) {
                  ji.field_u[4] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("quickchat_shortcut_keys,5", false);
                if (var2 != null) {
                  ji.field_u[5] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("keychar_the_character_under_questionmark", false);
                if (var2 != null) {
                  SingleChildWidgetContainer.decodeCp1252Byte(var2[0], param0 ^ 8989);
                }
                var2 = MusicPatchNode.a("rating_noratings", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rating_rating", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rating_played", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rating_won", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rating_lost", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("rating_drawn", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("benefits_fullscreen", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("benefits_noadverts", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("benefits_price", false);
                if (var2 != null) {
                  ClientException.field_f = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("members_expansion_benefits,0", false);
                if (var2 != null) {
                  bi.field_b[0] = StrongCacheEntry.a(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.a("members_expansion_benefits,1", false);
                if (var2 != null) {
                  bi.field_b[1] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("members_expansion_benefits,2", false);
                if (null != var2) {
                  bi.field_b[2] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("members_expansion_price_top", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("members_expansion_price_bottom", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("reconnect_lost_seq,0", false);
                if (var2 != null) {
                  ph.field_a[0] = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("reconnect_lost_seq,1", false);
                if (null != var2) {
                  ph.field_a[1] = StrongCacheEntry.a(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.a("reconnect_lost_seq,2", false);
                if (null != var2) {
                  ph.field_a[2] = StrongCacheEntry.a(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.a("reconnect_lost_seq,3", false);
                if (var2 != null) {
                  ph.field_a[3] = StrongCacheEntry.a(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.a("reconnect_lost", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("reconnect_restored", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("reconnect_please_check", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("reconnect_wait", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("reconnect_retry", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("reconnect_resume", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("reconnect_or", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("reconnect_exitfs", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("reconnect_exitfs_quit", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("reconnect_quit", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("reconnect_check_fs", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("reconnect_check_nonfs", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("fs_accept_beforeaccept", false);
                if (null != var2) {
                  ArchiveProvider.field_c = StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("fs_button_accept", false);
                if (null != var2) {
                  ua.field_a = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("fs_accept_afteraccept", false);
                if (var2 != null) {
                  MusicPatch.field_i = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("fs_button_cancel", false);
                if (var2 != null) {
                  ti.field_c = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("fs_accept_aftercancel", false);
                if (var2 != null) {
                  ValidationStatusIcon.field_T = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("fs_accept_countdown_sing", false);
                if (var2 != null) {
                  MenuFontResources.field_b = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("fs_accept_countdown_pl", false);
                if (null != var2) {
                  BufferedSocket.field_q = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("fs_nonmember", false);
                if (var2 != null) {
                  FullscreenNoticeType.field_c = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("fs_button_close", false);
                if (var2 != null) {
                  MusicPatchEnvelope.field_n = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("fs_button_members", false);
                if (var2 != null) {
                  TowerPassageAndCombatState.field_d = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("fs_unavailable", false);
                if (var2 != null) {
                  cj.field_a = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("fs_unavailable_try_signed_applet", false);
                if (null != var2) {
                  GameClientBase.field_z = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("fs_focus", false);
                if (null != var2) {
                  RadialSelectorWidget.field_T = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("fs_focus_or_resolution", false);
                if (null != var2) {
                  GzipDecoder.field_g = StrongCacheEntry.a(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.a("fs_timeout", false);
                if (var2 != null) {
                  ClientException.field_d = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("fs_button_tryagain", false);
                if (null != var2) {
                  SecondaryNodeDeque.field_g = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("graphics_ui_fs_countdown", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mb_caption_title", false);
                if (null != var2) {
                  ImageProducerRasterBuffer.field_r = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mb_including_gamename", false);
                if (null != var2) {
                  DualLinkNode.field_n = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mb_full_access_1", false);
                if (var2 != null) {
                  gh.field_v = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mb_full_access_2", false);
                if (var2 != null) {
                  FrameTimer.field_d = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mb_achievement_count_1", false);
                if (var2 != null) {
                  ConfirmedEmailAvailabilityValidator.field_t = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mb_achievement_count_2", false);
                if (null != var2) {
                  CachedArchiveSource.field_n = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mb_exclusive_1", false);
                if (null != var2) {
                  ub.field_m = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mb_exclusive_2", false);
                if (null != var2) {
                  IntHashTable.field_b = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("me_extra_benefits", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("hs_friend_tip", false);
                if (var2 != null) {
                  e.field_j = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("hs_friend_tip_multi", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("hs_mode_name,0", false);
                if (var2 != null) {
                  MidiNoteMask.field_j[0] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("hs_mode_name,1", false);
                if (var2 != null) {
                  MidiNoteMask.field_j[1] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("hs_mode_name,2", false);
                if (null != var2) {
                  MidiNoteMask.field_j[2] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rating_mode_name,0", false);
                if (var2 != null) {
                  LoginCredentials.field_a[0] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rating_mode_name,1", false);
                if (var2 != null) {
                  LoginCredentials.field_a[1] = StrongCacheEntry.a(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.a("rating_mode_long_name,0", false);
                if (null != var2) {
                  WhirlpoolHasher.field_c[0] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("rating_mode_long_name,1", false);
                if (null != var2) {
                  WhirlpoolHasher.field_c[1] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("graphics_config_fixed_size", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("graphics_config_resizable", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("graphics_config_fullscreen", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("graphics_config_done", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("graphics_config_apply", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("graphics_config_title", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("graphics_config_instruction", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("graphics_config_need_memory", false);
                if (var2 != null) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("pleasewait_dotdotdot", false);
                if (null != var2) {
                  lh.field_y = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("serviceunavailable", false);
                if (var2 != null) {
                  SecondaryNodeDeque.field_b = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("createtouse", false);
                if (null != var2) {
                  gb.field_e = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("achievementsoffline", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("warning", false);
                if (null != var2) {
                  StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("DEFAULT_PLAYER_NAME", false);
                if (null != var2) {
                  wc.field_i = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin1", false);
                if (null != var2) {
                  qc.field_e = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin2,1", false);
                if (var2 != null) {
                  ii.field_g[1] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin2,2", false);
                if (var2 != null) {
                  ii.field_g[2] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin2,3", false);
                if (var2 != null) {
                  ii.field_g[3] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin2,4", false);
                if (var2 != null) {
                  ii.field_g[4] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin2,5", false);
                if (var2 != null) {
                  ii.field_g[5] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin2,6", false);
                if (null != var2) {
                  ii.field_g[6] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin2,7", false);
                if (null != var2) {
                  ii.field_g[7] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin3,1", false);
                if (var2 != null) {
                  ArchiveIndex.field_z[1] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin3,2", false);
                if (null != var2) {
                  ArchiveIndex.field_z[2] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin3,3", false);
                if (var2 != null) {
                  ArchiveIndex.field_z[3] = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("mustlogin3,4", false);
                if (var2 != null) {
                  ArchiveIndex.field_z[4] = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("mustlogin3,5", false);
                if (var2 != null) {
                  ArchiveIndex.field_z[5] = StrongCacheEntry.a(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.a("mustlogin3,6", false);
                if (var2 != null) {
                  ArchiveIndex.field_z[6] = StrongCacheEntry.a(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.a("mustlogin3,7", false);
                if (var2 != null) {
                  ArchiveIndex.field_z[7] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("discard", false);
                if (null != var2) {
                  aa.field_b = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin4,1", false);
                if (null != var2) {
                  rc.field_s[1] = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("mustlogin4,2", false);
                if (null != var2) {
                  rc.field_s[2] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin4,3", false);
                if (null != var2) {
                  rc.field_s[3] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin4,4", false);
                if (null != var2) {
                  rc.field_s[4] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin4,5", false);
                if (null != var2) {
                  rc.field_s[5] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin4,6", false);
                if (null != var2) {
                  rc.field_s[6] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin4,7", false);
                if (null != var2) {
                  rc.field_s[7] = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("mustlogin_notloggedin", false);
                if (var2 != null) {
                  StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin_alternate,1", false);
                if (var2 != null) {
                  ba.field_c[1] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin_alternate,2", false);
                if (null != var2) {
                  ba.field_c[2] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin_alternate,3", false);
            }
            void loadLoginPromptsAndSubscriptionText() throws java.lang.RuntimeException {
                if (null != var2) {
                  ba.field_c[3] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin_alternate,4", false);
                if (null != var2) {
                  ba.field_c[4] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin_alternate,5", false);
                if (null != var2) {
                  ba.field_c[5] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin_alternate,6", false);
                if (var2 != null) {
                  ba.field_c[6] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("mustlogin_alternate,7", false);
                if (var2 != null) {
                  ba.field_c[7] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("subscription_cost_monthly,0", false);
                if (null != var2) {
                  nk.field_g[0] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("subscription_cost_monthly,1", false);
                if (null != var2) {
                  nk.field_g[1] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("subscription_cost_monthly,2", false);
                if (var2 != null) {
                  nk.field_g[2] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("subscription_cost_monthly,3", false);
                if (null != var2) {
                  nk.field_g[3] = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("subscription_cost_monthly,4", false);
                if (null != var2) {
                  nk.field_g[4] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("subscription_cost_monthly,5", false);
                if (null != var2) {
                  nk.field_g[5] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("subscription_cost_monthly,6", false);
                if (var2 != null) {
                  nk.field_g[6] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("subscription_cost_monthly,7", false);
                if (var2 != null) {
                  nk.field_g[7] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("subscription_cost_monthly,8", false);
                if (null != var2) {
                  nk.field_g[8] = StrongCacheEntry.a(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.a("subscription_cost_monthly,9", false);
                if (var2 != null) {
                  nk.field_g[9] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("subscription_cost_monthly,10", false);
                if (null != var2) {
                  nk.field_g[10] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("subscription_cost_monthly,11", false);
                if (var2 != null) {
                  nk.field_g[11] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("subscription_cost_monthly,12", false);
                if (null != var2) {
                  nk.field_g[12] = StrongCacheEntry.a(18990, var2);
                }
                var2 = MusicPatchNode.a("sentence_separator", false);
                if (null != var2) {
                  StrongCacheEntry.a(18990, var2);
                }
                ji.field_r = null;
            }
            void run() {
                var3 = TorChallenge.field_F ? 1 : 0;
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
                  stackIn_2620_0 = (RuntimeException) (var2_ref);
                  stackIn_2620_1 = new StringBuilder().append("oj.D(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_2621_2 = "null";
                  } else {
                    stackIn_2621_2 = "{...}";
                  }
                  throw oj.wrapException((Throwable) ((Object) stackIn_2620_0), ((StringBuilder) (Object) stackIn_2620_1).append(stackIn_2621_2).append(')').toString());
                }
                if (var3 != 0) {
                  var4 = GameApplet.field_k;
                  var4++;
                  GameApplet.field_k = var4;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    final static void a(java.applet.Applet param0, int param1, int param2, boolean param3, String[] param4, int param5) {
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        StringBuilder stackIn_35_1 = null;
        String stackIn_36_2 = null;
        RuntimeException decompiledCaughtException = null;
        String var6 = null;
        RuntimeException var6_ref = null;
        int var7 = 0;
        int var8 = 0;
        var8 = TorChallenge.field_F ? 1 : 0;
        try {
          kg.field_db = param0.getParameter("overxgames");
          if (kg.field_db == null) {
            kg.field_db = "0";
          }
          LevelEntity.field_J = param0.getParameter("overxachievements");
          if (null == LevelEntity.field_J) {
            LevelEntity.field_J = "0";
          }
          if (param3) {
            field_c = 37;
          }
          var6 = param0.getParameter("currency");
          if (var6 != null &&
            Bzip2State.a((byte) -117, (CharSequence) ((Object) var6))) {
            CachedArchiveSource.field_A = RegistrationAgreementPane.a((CharSequence) ((Object) var6), (byte) -102);
            if (var8 != 0) {
              CachedArchiveSource.field_A = 2;
            }
          } else {
            CachedArchiveSource.field_A = 2;
          }
          MatchingFieldValidator.field_u = param1;
          ea.field_c = param2;
          vh.field_h = param5;
          SecondaryNodeDeque.field_i = new Sprite[param4.length];
          var7 = 0;
          while (var7 < param4.length) {
            SecondaryNodeDeque.field_i[var7] = new Sprite(317, 34);
            var7++;
            if (var8 != 0) {
              return;
            }
          }
          hb.field_g = param4;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_31_0 = var6_ref;
          stackIn_31_1 = new StringBuilder().append("oj.C(");
          if (param0 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          stackIn_35_1 = ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_36_2 = "null";
          } else {
            stackIn_36_2 = "{...}";
          }
          throw oj.wrapException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(',').append(param5).append(')').toString());
        }
    }

    final static ClientException wrapException(Throwable param0, String param1) {
        ClientException var2;
        RuntimeException var2_ref;
        if (!(param0 instanceof ClientException)) {
          var2 = new ClientException(param0, param1);
        } else {
          var2 = (ClientException) ((Object) param0);
          var2.context = var2.context + ' ' + param1;
        }
        return var2;
    }

    static {
        field_e = new int[]{261, 435, 69, 38};
        field_a = new int[]{0, 50, 200, 450};
        field_c = 0;
        field_g = new int[][]{new int[]{2, 7}, new int[]{3, 7}, new int[]{3, 8}};
    }
}
