/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class NameSuggestionsPanel extends DequeWidgetContainer implements WidgetActivationListener {
    private InteractiveWidget[] field_K;
    static int field_P;
    private NameSuggestionListener field_R;
    static int field_O;
    static IndexedSprite[] field_Q;
    private String[] field_J;
    static IndexedSprite[] field_M;
    static int field_N;
    static int[] field_L;

    final static void loadSharedInterfaceText(int param0, ResourceArchive param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2593_0;
            StringBuilder stackIn_2593_1;
            String stackIn_2594_2;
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
                this.stackIn_2593_0 = null;
                this.stackIn_2593_1 = null;
                this.stackIn_2594_2 = null;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
                this.var4 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                TextHotspotBounds.field_h = param1;
                var2 = ViewportSizingController.a("loginm3", param0 - 7);
                if (var2 != null) {
                  SecondaryNodeDeque.field_a = mj.a((byte) -120, var2);
                }
                var2 = ViewportSizingController.a("loginm2", 0);
                if (null != var2) {
                  lf.field_f = mj.a((byte) -125, var2);
                }
                var2 = ViewportSizingController.a("loginm1", 0);
                if (var2 != null) {
                  mj.a((byte) 62, var2);
                }
                var2 = ViewportSizingController.a("idlemessage20min", param0 - 7);
                if (null != var2) {
                  EmailFormatValidator.field_u = mj.a((byte) -13, var2);
                }
                var2 = ViewportSizingController.a("error_js5crc", param0 - 7);
                if (var2 != null) {
                  IntrusiveDeque.field_e = mj.a((byte) 23, var2);
                }
                var2 = ViewportSizingController.a("error_js5io", 0);
                if (null != var2) {
                  MidiPcmStream.field_p = mj.a((byte) -107, var2);
                }
                var2 = ViewportSizingController.a("error_js5connect_full", 0);
                if (null != var2) {
                  ce.field_d = mj.a((byte) -105, var2);
                }
                var2 = ViewportSizingController.a("error_js5connect", param0 - 7);
                if (var2 != null) {
                  db.field_f = mj.a((byte) 47, var2);
                }
                var2 = ViewportSizingController.a("login_gameupdated", 0);
                if (var2 != null) {
                  ValidationStatusIcon.field_K = mj.a((byte) -100, var2);
                }
                var2 = ViewportSizingController.a("create_unable", 0);
                if (var2 != null) {
                  dd.field_n = mj.a((byte) 73, var2);
                }
                var2 = ViewportSizingController.a("create_ineligible", param0 ^ 7);
                if (var2 != null) {
                  MusicPatch.field_i = mj.a((byte) -97, var2);
                }
                var2 = ViewportSizingController.a("usernameprompt", 0);
                if (var2 != null) {
                  mj.a((byte) -128, var2);
                }
                var2 = ViewportSizingController.a("passwordprompt", 0);
                if (var2 != null) {
                  mj.a((byte) 7, var2);
                }
                var2 = ViewportSizingController.a("andagainprompt", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) -116, var2);
                }
                var2 = ViewportSizingController.a("ticketing_read", 0);
                if (null != var2) {
                  mj.a((byte) -127, var2);
                }
                var2 = ViewportSizingController.a("ticketing_ignore", 0);
                if (var2 != null) {
                  mj.a((byte) -1, var2);
                }
                var2 = ViewportSizingController.a("ticketing_oneunread", 0);
                if (null != var2) {
                  sj.field_b = mj.a((byte) 16, var2);
                }
                var2 = ViewportSizingController.a("ticketing_xunread", 0);
                if (var2 != null) {
                  hi.field_i = mj.a((byte) -100, var2);
                }
                var2 = ViewportSizingController.a("ticketing_gotowebsite", 0);
                if (var2 != null) {
                  fm.field_b = mj.a((byte) -120, var2);
                }
                var2 = ViewportSizingController.a("ticketing_waitingformessages", 0);
                if (null != var2) {
                  mj.a((byte) -98, var2);
                }
                var2 = ViewportSizingController.a("mu_chat_on", 0);
                if (null != var2) {
                  mj.a((byte) -23, var2);
                }
                var2 = ViewportSizingController.a("mu_chat_friends", param0 - 7);
                if (null != var2) {
                  mj.a((byte) 110, var2);
                }
                var2 = ViewportSizingController.a("mu_chat_off", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) 49, var2);
                }
                var2 = ViewportSizingController.a("mu_chat_lobby", 0);
                if (var2 != null) {
                  mj.a((byte) 3, var2);
                }
                var2 = ViewportSizingController.a("mu_chat_public", 0);
                if (null != var2) {
                  mj.a((byte) 92, var2);
                }
                var2 = ViewportSizingController.a("mu_chat_ignore", 0);
                if (null != var2) {
                  mj.a((byte) 31, var2);
                }
                var2 = ViewportSizingController.a("mu_chat_tips", 0);
                if (null != var2) {
                  mj.a((byte) -125, var2);
                }
                var2 = ViewportSizingController.a("mu_chat_game", 0);
                if (var2 != null) {
                  mj.a((byte) -105, var2);
                }
                var2 = ViewportSizingController.a("mu_chat_private", 0);
                if (var2 != null) {
                  mj.a((byte) -125, var2);
                }
                var2 = ViewportSizingController.a("mu_x_entered_game", 0);
                if (var2 != null) {
                  mj.a((byte) 74, var2);
                }
                var2 = ViewportSizingController.a("mu_x_joined_your_game", 0);
                if (null != var2) {
                  mj.a((byte) 58, var2);
                }
                var2 = ViewportSizingController.a("mu_x_entered_other_game", 0);
                if (var2 != null) {
                  mj.a((byte) -2, var2);
                }
                var2 = ViewportSizingController.a("mu_x_left_lobby", 0);
                if (var2 != null) {
                  mj.a((byte) 90, var2);
                }
                var2 = ViewportSizingController.a("mu_x_lost_con", 0);
                if (null != var2) {
                  mj.a((byte) 2, var2);
                }
                var2 = ViewportSizingController.a("mu_x_cannot_join_full", 0);
                if (null != var2) {
                  mj.a((byte) -107, var2);
                }
                var2 = ViewportSizingController.a("mu_x_cannot_join_inprogress", 0);
                if (null != var2) {
                  mj.a((byte) -103, var2);
                }
                var2 = ViewportSizingController.a("mu_x_declined_invite", 0);
                if (var2 != null) {
                  mj.a((byte) 66, var2);
                }
                var2 = ViewportSizingController.a("mu_x_withdrew_request", 0);
                if (null != var2) {
                  mj.a((byte) -21, var2);
                }
                var2 = ViewportSizingController.a("mu_x_removed", 0);
                if (var2 != null) {
                  mj.a((byte) -110, var2);
                }
                var2 = ViewportSizingController.a("mu_x_dropped_out", 0);
                if (var2 != null) {
                  mj.a((byte) -111, var2);
                }
                var2 = ViewportSizingController.a("mu_entered_other_game", 0);
                if (null != var2) {
                  mj.a((byte) -121, var2);
                }
                var2 = ViewportSizingController.a("mu_game_is_full", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) 20, var2);
                }
                var2 = ViewportSizingController.a("mu_game_has_started", param0 - 7);
                if (null != var2) {
                  mj.a((byte) 99, var2);
                }
                var2 = ViewportSizingController.a("mu_you_declined_invite", 0);
                if (var2 != null) {
                  mj.a((byte) -118, var2);
                }
                var2 = ViewportSizingController.a("mu_invite_withdrawn", 0);
                if (var2 != null) {
                  mj.a((byte) 111, var2);
                }
                var2 = ViewportSizingController.a("mu_request_declined", 0);
                if (var2 != null) {
                  mj.a((byte) -105, var2);
                }
                var2 = ViewportSizingController.a("mu_request_withdrawn", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) -99, var2);
                }
                var2 = ViewportSizingController.a("mu_all_players_have_left", 0);
                if (null != var2) {
                  mj.a((byte) -113, var2);
                }
                var2 = ViewportSizingController.a("mu_lobby_name", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) 53, var2);
                }
                var2 = ViewportSizingController.a("mu_lobby_rating", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) 65, var2);
                }
                var2 = ViewportSizingController.a("mu_lobby_friend_add", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -100, var2);
                }
                var2 = ViewportSizingController.a("mu_lobby_friend_rm", 0);
                if (null != var2) {
                  mj.a((byte) 80, var2);
                }
                var2 = ViewportSizingController.a("mu_lobby_name_add", 0);
                if (var2 != null) {
                  mj.a((byte) -127, var2);
                }
                var2 = ViewportSizingController.a("mu_lobby_name_rm", 0);
                if (var2 != null) {
                  mj.a((byte) -116, var2);
                }
                var2 = ViewportSizingController.a("mu_lobby_location", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) -106, var2);
                }
                var2 = ViewportSizingController.a("mu_gamelist_all_games", 0);
                if (var2 != null) {
                  mj.a((byte) -2, var2);
                }
                var2 = ViewportSizingController.a("mu_gamelist_status", 0);
                if (var2 != null) {
                  mj.a((byte) -102, var2);
                }
                var2 = ViewportSizingController.a("mu_gamelist_owner", 0);
                if (null != var2) {
                  mj.a((byte) -112, var2);
                }
                var2 = ViewportSizingController.a("mu_gamelist_players", 0);
                if (var2 != null) {
                  mj.a((byte) -119, var2);
                }
                var2 = ViewportSizingController.a("mu_gamelist_avg_rating", 0);
                if (null != var2) {
                  mj.a((byte) -123, var2);
                }
                var2 = ViewportSizingController.a("mu_gamelist_options", 0);
                if (var2 != null) {
                  mj.a((byte) -107, var2);
                }
                var2 = ViewportSizingController.a("mu_gamelist_elapsed_time", 0);
                if (null != var2) {
                  mj.a((byte) 45, var2);
                }
                var2 = ViewportSizingController.a("mu_play_rated", 0);
                if (var2 != null) {
                  mj.a((byte) -97, var2);
                }
                var2 = ViewportSizingController.a("mu_create_unrated", 0);
                if (var2 != null) {
                  mj.a((byte) 92, var2);
                }
                var2 = ViewportSizingController.a("mu_options", 0);
                if (null != var2) {
                  mj.a((byte) 2, var2);
                }
                var2 = ViewportSizingController.a("mu_options_whocanjoin", 0);
                if (var2 != null) {
                  mj.a((byte) -18, var2);
                }
                var2 = ViewportSizingController.a("mu_options_players", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) 10, var2);
                }
                var2 = ViewportSizingController.a("mu_options_dontmind", 0);
                if (null != var2) {
                  mj.a((byte) 59, var2);
                }
                var2 = ViewportSizingController.a("mu_options_allow_spectate", param0 - 7);
                if (null != var2) {
                  mj.a((byte) 37, var2);
                }
                var2 = ViewportSizingController.a("mu_options_ratedgametype", 0);
                if (var2 != null) {
                  mj.a((byte) 13, var2);
                }
                var2 = ViewportSizingController.a("yes", 0);
                if (var2 != null) {
                  mj.a((byte) -101, var2);
                }
                var2 = ViewportSizingController.a("no", 0);
                if (null != var2) {
                  mj.a((byte) -128, var2);
                }
                var2 = ViewportSizingController.a("mu_invite_players", 0);
                if (var2 != null) {
                  mj.a((byte) 9, var2);
                }
                var2 = ViewportSizingController.a("close", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) -127, var2);
                }
                var2 = ViewportSizingController.a("add_x_to_friends", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -109, var2);
                }
                var2 = ViewportSizingController.a("add_x_to_ignore", 0);
                if (var2 != null) {
                  mj.a((byte) -94, var2);
                }
                var2 = ViewportSizingController.a("rm_x_from_friends", 0);
                if (null != var2) {
                  mj.a((byte) 27, var2);
                }
                var2 = ViewportSizingController.a("rm_x_from_ignore", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) 74, var2);
                }
                var2 = ViewportSizingController.a("send_pm_to_x", 0);
                if (null != var2) {
                  mj.a((byte) 82, var2);
                }
                var2 = ViewportSizingController.a("send_qc_to_x", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) 31, var2);
                }
                var2 = ViewportSizingController.a("send_pm", 0);
                if (var2 != null) {
                  mj.a((byte) -11, var2);
                }
                var2 = ViewportSizingController.a("invite_accept_xs_game", 0);
                if (null != var2) {
                  mj.a((byte) 55, var2);
                }
                var2 = ViewportSizingController.a("invite_decline_xs_game", 0);
                if (null != var2) {
                  mj.a((byte) -110, var2);
                }
                var2 = ViewportSizingController.a("join_xs_game", 0);
                if (null != var2) {
                  mj.a((byte) 56, var2);
                }
                var2 = ViewportSizingController.a("join_request_xs_game", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) 51, var2);
                }
                var2 = ViewportSizingController.a("join_withdraw_request_xs_game", 0);
                if (null != var2) {
                  mj.a((byte) 41, var2);
                }
                var2 = ViewportSizingController.a("mu_gameopt_kick_x_from_this_game", 0);
                if (null != var2) {
                  mj.a((byte) -102, var2);
                }
                var2 = ViewportSizingController.a("mu_gameopt_withdraw_invite_to_x", 0);
                if (var2 != null) {
                  mj.a((byte) -119, var2);
                }
                var2 = ViewportSizingController.a("mu_gameopt_accept_x_into_game", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) 91, var2);
                }
                var2 = ViewportSizingController.a("mu_gameopt_reject_x_from_game", 0);
                if (var2 != null) {
                  mj.a((byte) -121, var2);
                }
                var2 = ViewportSizingController.a("mu_gameopt_invite_x_to_game", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) 47, var2);
                }
                var2 = ViewportSizingController.a("report_x_for_abuse", 0);
                if (var2 != null) {
                  mj.a((byte) 79, var2);
                }
                var2 = ViewportSizingController.a("unable_to_send_message_password_a", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -101, var2);
                }
                var2 = ViewportSizingController.a("unable_to_send_message_password_b", 0);
                if (null != var2) {
                  mj.a((byte) 9, var2);
                }
                var2 = ViewportSizingController.a("mu_chat_lobby_show_all", 0);
                if (var2 != null) {
                  mj.a((byte) 52, var2);
                }
                var2 = ViewportSizingController.a("mu_chat_lobby_friends_only", 0);
                if (null != var2) {
                  mj.a((byte) -128, var2);
                }
                var2 = ViewportSizingController.a("mu_chat_lobby_friends", 0);
                if (var2 != null) {
                  mj.a((byte) 18, var2);
                }
                var2 = ViewportSizingController.a("mu_chat_lobby_hide", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -104, var2);
                }
                var2 = ViewportSizingController.a("mu_chat_game_show_all", 0);
                if (var2 != null) {
                  mj.a((byte) 0, var2);
                }
                var2 = ViewportSizingController.a("mu_chat_game_friends_only", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) -115, var2);
                }
                var2 = ViewportSizingController.a("mu_chat_game_friends", 0);
                if (null != var2) {
                  mj.a((byte) -101, var2);
                }
                var2 = ViewportSizingController.a("mu_chat_game_hide", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) 70, var2);
                }
                var2 = ViewportSizingController.a("mu_chat_pm_show_all", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) 47, var2);
                }
                var2 = ViewportSizingController.a("mu_chat_pm_friends_only", 0);
                if (var2 != null) {
                  mj.a((byte) -24, var2);
                }
                var2 = ViewportSizingController.a("mu_chat_pm_friends", 0);
                if (var2 != null) {
                  mj.a((byte) 78, var2);
                }
                var2 = ViewportSizingController.a("mu_chat_invisible_and_silent_mode", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -115, var2);
                }
                var2 = ViewportSizingController.a("you_have_been_removed_from_xs_game", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -20, var2);
                }
                var2 = ViewportSizingController.a("your_rating_is_x", 0);
                if (var2 != null) {
                  mj.a((byte) -5, var2);
                }
                var2 = ViewportSizingController.a("you_are_on_x_server", 0);
                if (var2 != null) {
                  mj.a((byte) -116, var2);
                }
                var2 = ViewportSizingController.a("rated_game", 0);
                if (var2 != null) {
                  mj.a((byte) -128, var2);
                }
                var2 = ViewportSizingController.a("unrated_game", 0);
                if (null != var2) {
                  mj.a((byte) -126, var2);
                }
                var2 = ViewportSizingController.a("rated_game_tips", 0);
                if (null != var2) {
                  mj.a((byte) 54, var2);
                }
                var2 = ViewportSizingController.a("searching_for_opponent_singular", 0);
                if (var2 != null) {
                  mj.a((byte) -121, var2);
                }
                var2 = ViewportSizingController.a("searching_for_opponents_plural", 0);
                if (null != var2) {
                  mj.a((byte) -5, var2);
                }
                var2 = ViewportSizingController.a("find_opponent_singular", 0);
                if (var2 != null) {
                  mj.a((byte) -119, var2);
                }
                var2 = ViewportSizingController.a("find_opponents_plural", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) -107, var2);
                }
                var2 = ViewportSizingController.a("rated_game_tips_setup_singular", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -100, var2);
                }
                var2 = ViewportSizingController.a("rated_game_tips_setup_plural", 0);
                if (var2 != null) {
                  mj.a((byte) 8, var2);
                }
                var2 = ViewportSizingController.a("waiting_to_start_hint", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) 46, var2);
                }
                var2 = ViewportSizingController.a("your_game", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) -98, var2);
                }
                var2 = ViewportSizingController.a("game_full", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -118, var2);
                }
                var2 = ViewportSizingController.a("join_requests_one", 0);
                if (var2 != null) {
                  mj.a((byte) 88, var2);
                }
                var2 = ViewportSizingController.a("join_requests_many", 0);
                if (var2 != null) {
                  mj.a((byte) 67, var2);
                }
                var2 = ViewportSizingController.a("xs_game", 0);
                if (var2 != null) {
                  mj.a((byte) 124, var2);
                }
                var2 = ViewportSizingController.a("waiting_for_x_to_start_game", 0);
                if (null != var2) {
                  mj.a((byte) 37, var2);
                }
                var2 = ViewportSizingController.a("game_options_changed", 0);
                if (var2 != null) {
                  mj.a((byte) 67, var2);
                }
                var2 = ViewportSizingController.a("players_x_of_y", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -117, var2);
                }
                var2 = ViewportSizingController.a("message_lobby", param0 - 7);
                if (null != var2) {
                  mj.a((byte) 39, var2);
                }
                var2 = ViewportSizingController.a("quickchat_lobby", 0);
                if (null != var2) {
                  mj.a((byte) 21, var2);
                }
                var2 = ViewportSizingController.a("message_game", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -104, var2);
                }
                var2 = ViewportSizingController.a("message_team", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -113, var2);
                }
                var2 = ViewportSizingController.a("quickchat_game", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -96, var2);
                }
                var2 = ViewportSizingController.a("kick", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) 87, var2);
                }
                var2 = ViewportSizingController.a("inviting_x", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -126, var2);
                }
                var2 = ViewportSizingController.a("x_wants_to_join", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) 31, var2);
                }
                var2 = ViewportSizingController.a("accept", 0);
                if (var2 != null) {
                  mj.a((byte) 12, var2);
                }
                var2 = ViewportSizingController.a("reject", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) -103, var2);
                }
                var2 = ViewportSizingController.a("invite", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -97, var2);
                }
                var2 = ViewportSizingController.a("status_concluded", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) -100, var2);
                }
                var2 = ViewportSizingController.a("status_spectate", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -97, var2);
                }
                var2 = ViewportSizingController.a("status_playing", 0);
                if (var2 != null) {
                  mj.a((byte) 28, var2);
                }
                var2 = ViewportSizingController.a("status_join", 0);
                if (var2 != null) {
                  mj.a((byte) -13, var2);
                }
                var2 = ViewportSizingController.a("status_private", 0);
                if (var2 != null) {
                  mj.a((byte) 85, var2);
                }
                var2 = ViewportSizingController.a("status_full", 0);
                if (var2 != null) {
                  mj.a((byte) -20, var2);
                }
                var2 = ViewportSizingController.a("players_in_game", param0 ^ param0);
                if (null != var2) {
                  mj.a((byte) -13, var2);
                }
                var2 = ViewportSizingController.a("you_are_invited_to_xs_game", 0);
                if (var2 != null) {
                  mj.a((byte) 12, var2);
                }
                var2 = ViewportSizingController.a("asking_to_join_xs_game", 0);
                if (null != var2) {
                  mj.a((byte) -103, var2);
                }
                var2 = ViewportSizingController.a("who_can_join", 0);
                if (var2 != null) {
                  mj.a((byte) 25, var2);
                }
                var2 = ViewportSizingController.a("you_can_join", param0 - 7);
                if (null != var2) {
                  mj.a((byte) 93, var2);
                }
                var2 = ViewportSizingController.a("you_can_ask_to_join", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -104, var2);
                }
                var2 = ViewportSizingController.a("you_cannot_join_in_progress", 0);
                if (null != var2) {
                  mj.a((byte) -98, var2);
                }
                var2 = ViewportSizingController.a("you_can_spectate", 0);
                if (null != var2) {
                  mj.a((byte) 61, var2);
                }
                var2 = ViewportSizingController.a("you_can_not_spectate", 0);
                if (null != var2) {
                  mj.a((byte) -119, var2);
                }
                var2 = ViewportSizingController.a("spectate_xs_game", 0);
                if (var2 != null) {
                  mj.a((byte) -126, var2);
                }
                var2 = ViewportSizingController.a("hide_players_in_xs_game", 0);
                if (var2 != null) {
                  mj.a((byte) 105, var2);
                }
                var2 = ViewportSizingController.a("show_players_in_xs_game", 0);
                if (var2 != null) {
                  mj.a((byte) -6, var2);
                }
                var2 = ViewportSizingController.a("connecting_to_friend_server_twoline", 0);
                if (null != var2) {
                  mj.a((byte) -118, var2);
                }
                var2 = ViewportSizingController.a("loading", 0);
                if (var2 != null) {
                  ha.field_e = mj.a((byte) -109, var2);
                }
                var2 = ViewportSizingController.a("offline", 0);
                if (null != var2) {
                  mj.a((byte) -127, var2);
                }
                var2 = ViewportSizingController.a("multiconst_invite_only", 0);
                if (null != var2) {
                  mj.a((byte) 90, var2);
                }
                var2 = ViewportSizingController.a("multiconst_clan", param0 - 7);
                if (null != var2) {
                  mj.a((byte) 59, var2);
                }
                var2 = ViewportSizingController.a("multiconst_friends", param0 - 7);
                if (null != var2) {
                  mj.a((byte) 23, var2);
                }
                var2 = ViewportSizingController.a("multiconst_similar_rating", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) 36, var2);
                }
                var2 = ViewportSizingController.a("multiconst_open", 0);
                if (null != var2) {
                  mj.a((byte) -127, var2);
                }
                var2 = ViewportSizingController.a("no_options_available", 0);
                if (var2 != null) {
                  mj.a((byte) -1, var2);
                }
                var2 = ViewportSizingController.a("reportabuse", 0);
                if (null != var2) {
                  mj.a((byte) -126, var2);
                }
                var2 = ViewportSizingController.a("presstabtochat", param0 - 7);
                if (null != var2) {
                  mj.a((byte) 26, var2);
                }
                var2 = ViewportSizingController.a("pressf10toquickchat", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) -105, var2);
                }
                var2 = ViewportSizingController.a("dob_chatdisabled", 0);
                if (null != var2) {
                  mj.a((byte) 109, var2);
                }
                var2 = ViewportSizingController.a("dob_enterforchat", 0);
                if (null != var2) {
                  mj.a((byte) -108, var2);
                }
                var2 = ViewportSizingController.a("tab_hidechattemporarily", 0);
                if (null != var2) {
                  mj.a((byte) 99, var2);
                }
                var2 = ViewportSizingController.a("esc_cancelprivatemessage", 0);
                if (null != var2) {
                  mj.a((byte) -95, var2);
                }
                var2 = ViewportSizingController.a("esc_cancelthisline", 0);
                if (null != var2) {
                  mj.a((byte) -116, var2);
                }
                var2 = ViewportSizingController.a("privatequickchat_from_x", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -118, var2);
                }
                var2 = ViewportSizingController.a("privatequickchat_to_x", 0);
                if (var2 != null) {
                  mj.a((byte) -127, var2);
                }
                var2 = ViewportSizingController.a("privatechat_blankarea_explanation", 0);
                if (null != var2) {
                  mj.a((byte) -96, var2);
                }
                var2 = ViewportSizingController.a("publicchat_unavailable_ratedgame", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -94, var2);
                }
                var2 = ViewportSizingController.a("privatechat_friend_offline", 0);
                if (var2 != null) {
                  mj.a((byte) -112, var2);
                }
                var2 = ViewportSizingController.a("privatechat_friend_notlisted", 0);
                if (null != var2) {
                  mj.a((byte) -117, var2);
                }
                var2 = ViewportSizingController.a("chatviewscrolledup", 0);
                if (var2 != null) {
                  mj.a((byte) -106, var2);
                }
                var2 = ViewportSizingController.a("thisisrunescapeclan", 0);
                if (null != var2) {
                  mj.a((byte) 81, var2);
                }
                var2 = ViewportSizingController.a("thisisrunescapeclan_notowner", 0);
                if (null != var2) {
                  mj.a((byte) -18, var2);
                }
                var2 = ViewportSizingController.a("runescapeclan", 0);
                if (var2 != null) {
                  mj.a((byte) -106, var2);
                }
                var2 = ViewportSizingController.a("rated_membersonly", 0);
                if (null != var2) {
                  mj.a((byte) -4, var2);
                }
                var2 = ViewportSizingController.a("gameopt_membersonly", 0);
                if (var2 != null) {
                  mj.a((byte) 24, var2);
                }
                var2 = ViewportSizingController.a("gameopt_1moreratedgame", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) -116, var2);
                }
                var2 = ViewportSizingController.a("gameopt_moreratedgames", 0);
                if (var2 != null) {
                  mj.a((byte) 110, var2);
                }
                var2 = ViewportSizingController.a("gameopt_needrating", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -111, var2);
                }
                var2 = ViewportSizingController.a("gameopt_unratedonly", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) 67, var2);
                }
                var2 = ViewportSizingController.a("gameopt_notunlocked", 0);
                if (null != var2) {
                  mj.a((byte) 24, var2);
                }
                var2 = ViewportSizingController.a("gameopt_cannotbecombined1", 0);
                if (null != var2) {
                  mj.a((byte) -110, var2);
                }
                var2 = ViewportSizingController.a("gameopt_cannotbecombined2", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -116, var2);
                }
                var2 = ViewportSizingController.a("gameopt_playernotmember", 0);
                if (var2 != null) {
                  mj.a((byte) 43, var2);
                }
                var2 = ViewportSizingController.a("gameopt_younotmember", 0);
                if (var2 != null) {
                  mj.a((byte) 32, var2);
                }
                var2 = ViewportSizingController.a("gameopt_playerneedsrating", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) -12, var2);
                }
                var2 = ViewportSizingController.a("gameopt_youneedrating", 0);
                if (null != var2) {
                  mj.a((byte) -4, var2);
                }
                var2 = ViewportSizingController.a("gameopt_playerneedsratedgames", 0);
                if (null != var2) {
                  mj.a((byte) -128, var2);
                }
                var2 = ViewportSizingController.a("gameopt_youneedratedgames", 0);
                if (var2 != null) {
                  mj.a((byte) -108, var2);
                }
                var2 = ViewportSizingController.a("gameopt_playerneeds1ratedgame", 0);
                if (null != var2) {
                  mj.a((byte) -102, var2);
                }
                var2 = ViewportSizingController.a("gameopt_youneed1ratedgame", 0);
                if (null != var2) {
                  mj.a((byte) -117, var2);
                }
                var2 = ViewportSizingController.a("gameopt_playerhasntunlocked", 0);
                if (null != var2) {
                  mj.a((byte) 127, var2);
                }
                var2 = ViewportSizingController.a("gameopt_youhaventunlocked", 0);
                if (null != var2) {
                  mj.a((byte) 73, var2);
                }
                var2 = ViewportSizingController.a("gameopt_trychanging1", 0);
                if (null != var2) {
                  mj.a((byte) 47, var2);
                }
                var2 = ViewportSizingController.a("gameopt_trychanging2", 0);
                if (var2 != null) {
                  mj.a((byte) 15, var2);
                }
                var2 = ViewportSizingController.a("gameopt_needchanging1", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) -110, var2);
                }
                var2 = ViewportSizingController.a("gameopt_needchanging2", param0 - 7);
                if (null != var2) {
                  mj.a((byte) 54, var2);
                }
                var2 = ViewportSizingController.a("gameopt_mightchange", 0);
                if (var2 != null) {
                  mj.a((byte) -118, var2);
                }
                var2 = ViewportSizingController.a("gameopt_playersdontqualify", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -98, var2);
                }
                var2 = ViewportSizingController.a("gameopt_playersdontqualify_selectgametab", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -121, var2);
                }
                var2 = ViewportSizingController.a("gameopt_unselectedoptions", 0);
                if (null != var2) {
                  mj.a((byte) -95, var2);
                }
                var2 = ViewportSizingController.a("gameopt_pleaseselectoption1", 0);
                if (var2 != null) {
                  mj.a((byte) -127, var2);
                }
                var2 = ViewportSizingController.a("gameopt_pleaseselectoption2", 0);
                if (null != var2) {
                  mj.a((byte) 32, var2);
                }
                var2 = ViewportSizingController.a("gameopt_badnumplayers", 0);
                if (var2 != null) {
                  mj.a((byte) 35, var2);
                }
                var2 = ViewportSizingController.a("gameopt_inviteplayers_or_trychanging1", 0);
                if (null != var2) {
                  mj.a((byte) 11, var2);
                }
                var2 = ViewportSizingController.a("gameopt_inviteplayers_or_trychanging2", 0);
                if (null != var2) {
                  mj.a((byte) -24, var2);
                }
                var2 = ViewportSizingController.a("gameopt_novalidcombos", param0 - 7);
                if (null != var2) {
                  mj.a((byte) 15, var2);
                }
                var2 = ViewportSizingController.a("gameopt_pleasetrychanging", 0);
                if (var2 != null) {
                  mj.a((byte) -121, var2);
                }
                var2 = ViewportSizingController.a("ra_title", 0);
                if (var2 != null) {
                  mj.a((byte) -94, var2);
                }
                var2 = ViewportSizingController.a("ra_mutethisplayer", 0);
                if (null != var2) {
                  mj.a((byte) 66, var2);
                }
                var2 = ViewportSizingController.a("ra_suggestmute", 0);
                if (null != var2) {
                  mj.a((byte) -96, var2);
                }
                var2 = ViewportSizingController.a("ra_intro", 0);
                if (var2 != null) {
                  mj.a((byte) 80, var2);
                }
                var2 = ViewportSizingController.a("ra_intro_no_name", 0);
                if (var2 != null) {
                  mj.a((byte) -112, var2);
                }
                var2 = ViewportSizingController.a("ra_explanation", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -105, var2);
                }
                var2 = ViewportSizingController.a("rule_pillar_0", 0);
                if (var2 != null) {
                  mj.a((byte) 8, var2);
                }
                var2 = ViewportSizingController.a("rule_0_0", 0);
                if (null != var2) {
                  mj.a((byte) -116, var2);
                }
                var2 = ViewportSizingController.a("rule_0_1", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) -117, var2);
                }
                var2 = ViewportSizingController.a("rule_0_2", 0);
                if (null != var2) {
                  mj.a((byte) -107, var2);
                }
                var2 = ViewportSizingController.a("rule_0_3", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) -9, var2);
                }
                var2 = ViewportSizingController.a("rule_0_4", 0);
                if (null != var2) {
                  mj.a((byte) 76, var2);
                }
                var2 = ViewportSizingController.a("rule_0_5", 0);
                if (null != var2) {
                  mj.a((byte) 106, var2);
                }
                var2 = ViewportSizingController.a("rule_pillar_1", 0);
                if (var2 != null) {
                  mj.a((byte) 82, var2);
                }
                var2 = ViewportSizingController.a("rule_1_0", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) -101, var2);
                }
                var2 = ViewportSizingController.a("rule_1_1", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -8, var2);
                }
                var2 = ViewportSizingController.a("rule_1_2", 0);
                if (null != var2) {
                  mj.a((byte) 34, var2);
                }
                var2 = ViewportSizingController.a("rule_1_3", 0);
                if (null != var2) {
                  mj.a((byte) 11, var2);
                }
                var2 = ViewportSizingController.a("rule_1_4", 0);
                if (var2 != null) {
                  mj.a((byte) -21, var2);
                }
                var2 = ViewportSizingController.a("rule_pillar_2", 0);
                if (var2 != null) {
                  mj.a((byte) -6, var2);
                }
                var2 = ViewportSizingController.a("rule_2_0", 0);
                if (null != var2) {
                  mj.a((byte) -115, var2);
                }
                var2 = ViewportSizingController.a("rule_2_1", 0);
                if (var2 != null) {
                  mj.a((byte) 30, var2);
                }
                var2 = ViewportSizingController.a("rule_2_2", 0);
                if (var2 != null) {
                  mj.a((byte) -15, var2);
                }
                var2 = ViewportSizingController.a("createafreeaccount", 0);
                if (null != var2) {
                  mj.a((byte) -3, var2);
                }
                var2 = ViewportSizingController.a("cancel", 0);
                if (var2 != null) {
                  vi.field_f = mj.a((byte) -101, var2);
                }
                var2 = ViewportSizingController.a("pleaselogintoplay", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) 63, var2);
                }
                var2 = ViewportSizingController.a("pleaselogin", 0);
                if (var2 != null) {
                  mj.a((byte) -124, var2);
                }
                var2 = ViewportSizingController.a("pleaselogin_member", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -119, var2);
                }
                var2 = ViewportSizingController.a("invaliduserorpass", 0);
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                if (null != var2) {
                  FrameTimer.field_c = mj.a((byte) -123, var2);
                }
                var2 = ViewportSizingController.a("pleasetryagain", 0);
                if (null != var2) {
                  eg.field_b = mj.a((byte) -127, var2);
                }
                var2 = ViewportSizingController.a("pleasereenterpass", 0);
                if (null != var2) {
                  mj.a((byte) -108, var2);
                }
                var2 = ViewportSizingController.a("playfreeversion", 0);
                if (var2 != null) {
                  BufferedRandomAccessFile.field_g = mj.a((byte) -115, var2);
                }
                var2 = ViewportSizingController.a("reloadgame", param0 ^ 7);
                if (var2 != null) {
                  ContentTransitionDialog.field_fb = mj.a((byte) -125, var2);
                }
                var2 = ViewportSizingController.a("toserverlist", 0);
                if (null != var2) {
                  nl.field_o = mj.a((byte) -106, var2);
                }
                var2 = ViewportSizingController.a("tocustomersupport", param0 - 7);
                if (null != var2) {
                  bb.field_d = mj.a((byte) 11, var2);
                }
                var2 = ViewportSizingController.a("changedisplayname", 0);
                if (var2 != null) {
                  eg.field_g = mj.a((byte) 34, var2);
                }
                var2 = ViewportSizingController.a("returntohomepage", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -124, var2);
                }
                var2 = ViewportSizingController.a("justplay", 0);
                if (null != var2) {
                  ml.field_m = mj.a((byte) -10, var2);
                }
                var2 = ViewportSizingController.a("justplay_excl", 0);
                if (null != var2) {
                  mj.a((byte) -111, var2);
                }
                var2 = ViewportSizingController.a("login", 0);
                if (null != var2) {
                  rc.field_b = mj.a((byte) -109, var2);
                }
                var2 = ViewportSizingController.a("goback", param0 - 7);
                if (var2 != null) {
                  ej.field_c = mj.a((byte) -121, var2);
                }
                var2 = ViewportSizingController.a("otheroptions", 0);
                if (null != var2) {
                  mj.a((byte) -103, var2);
                }
                var2 = ViewportSizingController.a("proceed", 0);
                if (var2 != null) {
                  mj.a((byte) -97, var2);
                }
                var2 = ViewportSizingController.a("connectingtoserver", 0);
                if (var2 != null) {
                  mj.a((byte) 58, var2);
                }
                var2 = ViewportSizingController.a("pleasewait", param0 - 7);
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_e = mj.a((byte) -17, var2);
                }
                var2 = ViewportSizingController.a("logging_in", 0);
                if (var2 != null) {
                  LevelSession.field_Y = mj.a((byte) 93, var2);
                }
                var2 = ViewportSizingController.a("reconnect", 0);
                if (var2 != null) {
                  mj.a((byte) 29, var2);
                }
                var2 = ViewportSizingController.a("backtoerror", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) -116, var2);
                }
                var2 = ViewportSizingController.a("pleasecheckinternet", 0);
                if (null != var2) {
                  mj.a((byte) 78, var2);
                }
                var2 = ViewportSizingController.a("attemptingtoreconnect", 0);
                if (var2 != null) {
                  mj.a((byte) -122, var2);
                }
                var2 = ViewportSizingController.a("connectionlost_reconnecting", param0 ^ 7);
                if (var2 != null) {
                  NodeHashTableIterator.field_c = mj.a((byte) -97, var2);
                }
                var2 = ViewportSizingController.a("connectionlost_withreason", 0);
                if (null != var2) {
                  AlphaWidgetContainer.field_J = mj.a((byte) -110, var2);
                }
                var2 = ViewportSizingController.a("passwordverificationrequired", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -99, var2);
                }
                var2 = ViewportSizingController.a("invalidpass", 0);
                if (null != var2) {
                  ProgressDialog.field_ib = mj.a((byte) -14, var2);
                }
                var2 = ViewportSizingController.a("retry", param0 ^ 7);
                if (null != var2) {
                  DrPhlogistonSavesTheEarth.field_E = mj.a((byte) 97, var2);
                }
                var2 = ViewportSizingController.a("back", param0 - 7);
                if (var2 != null) {
                  f.field_m = mj.a((byte) 112, var2);
                }
                var2 = ViewportSizingController.a("exitfullscreenmode", 0);
                if (null != var2) {
                  mj.a((byte) -118, var2);
                }
                var2 = ViewportSizingController.a("quittowebsite", 0);
                if (null != var2) {
                  ProxyAuthenticationRequiredException.field_d = mj.a((byte) -114, var2);
                }
                var2 = ViewportSizingController.a("connectionrestored", 0);
                if (var2 != null) {
                  lk.field_n = mj.a((byte) -99, var2);
                }
                var2 = ViewportSizingController.a("warning_ifyouquit", 0);
                if (null != var2) {
                  ProxySocketConnector.field_l = mj.a((byte) 113, var2);
                }
                var2 = ViewportSizingController.a("warning_ifyouquitorleavepage", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) 49, var2);
                }
                var2 = ViewportSizingController.a("resubscribe_withoutlosing_fs", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) 100, var2);
                }
                var2 = ViewportSizingController.a("resubscribe_withoutlosing", 0);
                if (var2 != null) {
                  mj.a((byte) -120, var2);
                }
                var2 = ViewportSizingController.a("customersupport_withoutlosing_fs", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) 84, var2);
                }
                var2 = ViewportSizingController.a("customersupport_withoutlosing", 0);
                if (var2 != null) {
                  mj.a((byte) 5, var2);
                }
                var2 = ViewportSizingController.a("js5help_withoutlosing_fs", 0);
                if (null != var2) {
                  mj.a((byte) 14, var2);
                }
                var2 = ViewportSizingController.a("js5help_withoutlosing", 0);
                if (var2 != null) {
                  mj.a((byte) 7, var2);
                }
                var2 = ViewportSizingController.a("checkinternet_withoutlosing_fs", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) -114, var2);
                }
                var2 = ViewportSizingController.a("checkinternet_withoutlosing", 0);
                if (null != var2) {
                  mj.a((byte) -99, var2);
                }
                var2 = ViewportSizingController.a("create_intro", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) 84, var2);
                }
                var2 = ViewportSizingController.a("create_sameaccounttip_unnamed", 0);
                if (null != var2) {
                  mj.a((byte) -101, var2);
                }
                var2 = ViewportSizingController.a("dateofbirthprompt", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) 67, var2);
                }
                var2 = ViewportSizingController.a("fetchingcountrylist", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) -116, var2);
                }
                var2 = ViewportSizingController.a("countryprompt", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) -109, var2);
                }
                var2 = ViewportSizingController.a("countrylisterror", 0);
                if (var2 != null) {
                  mj.a((byte) -17, var2);
                }
                var2 = ViewportSizingController.a("theonlypersonalquestions", 0);
                if (var2 != null) {
                  mj.a((byte) 25, var2);
                }
                var2 = ViewportSizingController.a("create_submittingdata", 0);
                if (var2 != null) {
                  mj.a((byte) -100, var2);
                }
                var2 = ViewportSizingController.a("check", 0);
                if (null != var2) {
                  mj.a((byte) 46, var2);
                }
                var2 = ViewportSizingController.a("create_pleasechooseausername", 0);
                if (var2 != null) {
                  mj.a((byte) 114, var2);
                }
                var2 = ViewportSizingController.a("create_usernameblurb", 0);
                if (var2 != null) {
                  mj.a((byte) -116, var2);
                }
                var2 = ViewportSizingController.a("checkingavailability", 0);
                if (null != var2) {
                  mj.a((byte) -110, var2);
                }
                var2 = ViewportSizingController.a("checking", param0 - 7);
                if (var2 != null) {
                  MidiPcmStream.field_T = mj.a((byte) -128, var2);
                }
                var2 = ViewportSizingController.a("create_namealreadytaken", 0);
                if (var2 != null) {
                  mj.a((byte) -122, var2);
                }
                var2 = ViewportSizingController.a("create_sameaccounttip_named", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -9, var2);
                }
                var2 = ViewportSizingController.a("create_nosuggestions", 0);
                if (var2 != null) {
                  mj.a((byte) -111, var2);
                }
                var2 = ViewportSizingController.a("create_alternativelygoback", 0);
                if (null != var2) {
                  mj.a((byte) -4, var2);
                }
                var2 = ViewportSizingController.a("create_available", 0);
                if (null != var2) {
                  mj.a((byte) -96, var2);
                }
                var2 = ViewportSizingController.a("create_willnowshowtermsandconditions", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -118, var2);
                }
                var2 = ViewportSizingController.a("fetchingterms", 0);
                if (var2 != null) {
                  mj.a((byte) -121, var2);
                }
                var2 = ViewportSizingController.a("termserror", 0);
                if (var2 != null) {
                  mj.a((byte) -102, var2);
                }
                var2 = ViewportSizingController.a("create_iagree", 0);
                if (var2 != null) {
                  mj.a((byte) 32, var2);
                }
                var2 = ViewportSizingController.a("create_idisagree", 0);
                if (var2 != null) {
                  mj.a((byte) -107, var2);
                }
                var2 = ViewportSizingController.a("create_pleasescrolldowntoaccept", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) -3, var2);
                }
                var2 = ViewportSizingController.a("create_linkaddress", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) -98, var2);
                }
                var2 = ViewportSizingController.a("openinpopupwindow", 0);
                if (null != var2) {
                  we.field_d = mj.a((byte) -113, var2);
                }
                var2 = ViewportSizingController.a("create", param0 - 7);
                if (null != var2) {
                  IntrusiveDeque.field_d = mj.a((byte) -105, var2);
                }
                var2 = ViewportSizingController.a("create_pleasechooseapassword", 0);
                if (var2 != null) {
                  mj.a((byte) -108, var2);
                }
                var2 = ViewportSizingController.a("create_passwordblurb", 0);
                if (null != var2) {
                  mj.a((byte) -101, var2);
                }
                var2 = ViewportSizingController.a("create_nevergivepassword", 0);
                if (null != var2) {
                  mj.a((byte) -6, var2);
                }
                var2 = ViewportSizingController.a("creatingyouraccount", 0);
                if (null != var2) {
                  mk.field_d = mj.a((byte) 123, var2);
                }
                var2 = ViewportSizingController.a("create_youmustaccept", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -115, var2);
                }
                var2 = ViewportSizingController.a("create_passwordsdifferent", 0);
                if (null != var2) {
                  mj.a((byte) 5, var2);
                }
                var2 = ViewportSizingController.a("create_success", 0);
                if (null != var2) {
                  mj.a((byte) 73, var2);
                }
                var2 = ViewportSizingController.a("day", 0);
                if (null != var2) {
                  mj.a((byte) 104, var2);
                }
                var2 = ViewportSizingController.a("month", 0);
                if (var2 != null) {
                  mj.a((byte) 2, var2);
                }
                var2 = ViewportSizingController.a("year", 0);
                if (var2 != null) {
                  mj.a((byte) -124, var2);
                }
                var2 = ViewportSizingController.a("monthnames,0", param0 - 7);
                if (null != var2) {
                  a.field_a[0] = mj.a((byte) 50, var2);
                }
                var2 = ViewportSizingController.a("monthnames,1", 0);
                if (var2 != null) {
                  a.field_a[1] = mj.a((byte) 14, var2);
                }
                var2 = ViewportSizingController.a("monthnames,2", param0 - 7);
                if (var2 != null) {
                  a.field_a[2] = mj.a((byte) 31, var2);
                }
                var2 = ViewportSizingController.a("monthnames,3", param0 ^ 7);
                if (var2 != null) {
                  a.field_a[3] = mj.a((byte) -113, var2);
                }
                var2 = ViewportSizingController.a("monthnames,4", 0);
                if (var2 != null) {
                  a.field_a[4] = mj.a((byte) 62, var2);
                }
                var2 = ViewportSizingController.a("monthnames,5", 0);
                if (null != var2) {
                  a.field_a[5] = mj.a((byte) -106, var2);
                }
                var2 = ViewportSizingController.a("monthnames,6", 0);
                if (null != var2) {
                  a.field_a[6] = mj.a((byte) 36, var2);
                }
                var2 = ViewportSizingController.a("monthnames,7", 0);
                if (null != var2) {
                  a.field_a[7] = mj.a((byte) 122, var2);
                }
                var2 = ViewportSizingController.a("monthnames,8", 0);
                if (null != var2) {
                  a.field_a[8] = mj.a((byte) 60, var2);
                }
                var2 = ViewportSizingController.a("monthnames,9", 0);
                if (null != var2) {
                  a.field_a[9] = mj.a((byte) -99, var2);
                }
                var2 = ViewportSizingController.a("monthnames,10", 0);
                if (var2 != null) {
                  a.field_a[10] = mj.a((byte) -94, var2);
                }
                var2 = ViewportSizingController.a("monthnames,11", 0);
                if (var2 != null) {
                  a.field_a[11] = mj.a((byte) -14, var2);
                }
                var2 = ViewportSizingController.a("create_welcome", 0);
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_a = mj.a((byte) 13, var2);
                }
                var2 = ViewportSizingController.a("create_u13_welcome", 0);
                if (var2 != null) {
                  mj.a((byte) -97, var2);
                }
                var2 = ViewportSizingController.a("create_createanaccount", 0);
                if (null != var2) {
                  ai.field_v = mj.a((byte) -97, var2);
                }
                var2 = ViewportSizingController.a("create_username", 0);
                if (null != var2) {
                  mj.a((byte) -103, var2);
                }
                var2 = ViewportSizingController.a("create_displayname", 0);
                if (null != var2) {
                  SocketConnector.field_h = mj.a((byte) -102, var2);
                }
                var2 = ViewportSizingController.a("create_password", 0);
                if (var2 != null) {
                  IntHashTable.field_a = mj.a((byte) 69, var2);
                }
                var2 = ViewportSizingController.a("create_password_confirm", 0);
                if (null != var2) {
                  SoundCache.field_a = mj.a((byte) -111, var2);
                }
                var2 = ViewportSizingController.a("create_email", 0);
                if (var2 != null) {
                  BufferedRandomAccessFile.field_c = mj.a((byte) -21, var2);
                }
                var2 = ViewportSizingController.a("create_email_confirm", 0);
                if (null != var2) {
                  IsaacRandom.field_a = mj.a((byte) 32, var2);
                }
                var2 = ViewportSizingController.a("create_age", 0);
                if (null != var2) {
                  MusicPatchEnvelope.field_c = mj.a((byte) 75, var2);
                }
                var2 = ViewportSizingController.a("create_u13_email", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) 122, var2);
                }
                var2 = ViewportSizingController.a("create_u13_email_confirm", 0);
                if (null != var2) {
                  mj.a((byte) -121, var2);
                }
                var2 = ViewportSizingController.a("create_dob", 0);
                if (null != var2) {
                  mj.a((byte) -99, var2);
                }
                var2 = ViewportSizingController.a("create_country", 0);
                if (var2 != null) {
                  mj.a((byte) -117, var2);
                }
                var2 = ViewportSizingController.a("create_alternatives_header", 0);
                if (null != var2) {
                  mj.a((byte) 63, var2);
                }
                var2 = ViewportSizingController.a("create_alternatives_select", 0);
                if (null != var2) {
                  mj.a((byte) -6, var2);
                }
                var2 = ViewportSizingController.a("create_suggestions", param0 - 7);
                if (null != var2) {
                  ch.field_t = mj.a((byte) -98, var2);
                }
                var2 = ViewportSizingController.a("create_more_suggestions", 0);
                if (null != var2) {
                  mh.field_e = mj.a((byte) -96, var2);
                }
                var2 = ViewportSizingController.a("create_select_alternative", param0 ^ 7);
                if (var2 != null) {
                  lk.field_l = mj.a((byte) 104, var2);
                }
                var2 = ViewportSizingController.a("create_optin_news", 0);
                if (null != var2) {
                  GameAppletShell.field_d = mj.a((byte) -99, var2);
                }
                var2 = ViewportSizingController.a("create_agreeterms", param0 ^ 7);
                if (var2 != null) {
                  TextHotspotBounds.field_p = mj.a((byte) 0, var2);
                }
                var2 = ViewportSizingController.a("create_u13terms", param0 - 7);
                if (null != var2) {
                  wk.field_l = mj.a((byte) -23, var2);
                }
                var2 = ViewportSizingController.a("login_username_email", 0);
                if (var2 != null) {
                  ij.field_b = mj.a((byte) 19, var2);
                }
                var2 = ViewportSizingController.a("login_username", param0 ^ 7);
                if (null != var2) {
                  gk.field_b = mj.a((byte) 117, var2);
                }
                var2 = ViewportSizingController.a("login_email", param0 ^ 7);
                if (null != var2) {
                  rc.field_c = mj.a((byte) -22, var2);
                }
                var2 = ViewportSizingController.a("login_username_tooltip", param0 - 7);
                if (var2 != null) {
                  bf.field_x = mj.a((byte) 76, var2);
                }
                var2 = ViewportSizingController.a("login_password_tooltip", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) -122, var2);
                }
                var2 = ViewportSizingController.a("login_login_tooltip", 0);
                if (null != var2) {
                  mj.a((byte) -100, var2);
                }
                var2 = ViewportSizingController.a("login_create_tooltip", 0);
                if (var2 != null) {
                  ai.field_w = mj.a((byte) -109, var2);
                }
                var2 = ViewportSizingController.a("login_justplay_tooltip", 0);
                if (var2 != null) {
                  AccountRegistrationPanel.field_X = mj.a((byte) -109, var2);
                }
                var2 = ViewportSizingController.a("login_back_tooltip", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -120, var2);
                }
                var2 = ViewportSizingController.a("login_no_displayname", 0);
                if (null != var2) {
                  ue.field_c = mj.a((byte) -5, var2);
                }
                var2 = ViewportSizingController.a("create_username_tooltip", 0);
                if (var2 != null) {
                  mj.a((byte) -99, var2);
                }
                var2 = ViewportSizingController.a("create_username_hint", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) -109, var2);
                }
                var2 = ViewportSizingController.a("create_displayname_tooltip", 0);
                if (var2 != null) {
                  bj.field_c = mj.a((byte) -97, var2);
                }
                var2 = ViewportSizingController.a("create_displayname_hint", 0);
                if (var2 != null) {
                  vh.field_b = mj.a((byte) 62, var2);
                }
                var2 = ViewportSizingController.a("create_password_tooltip", 0);
                if (null != var2) {
                  md.field_b = mj.a((byte) 119, var2);
                }
                var2 = ViewportSizingController.a("create_password_hint", 0);
                if (var2 != null) {
                  ob.field_d = mj.a((byte) -118, var2);
                }
                var2 = ViewportSizingController.a("create_password_confirm_tooltip", 0);
                if (null != var2) {
                  ch.field_u = mj.a((byte) -128, var2);
                }
                var2 = ViewportSizingController.a("create_email_tooltip", 0);
                if (var2 != null) {
                  fm.field_i = mj.a((byte) -109, var2);
                }
                var2 = ViewportSizingController.a("create_email_confirm_tooltip", 0);
                if (null != var2) {
                  PasswordValidator.field_r = mj.a((byte) 12, var2);
                }
                var2 = ViewportSizingController.a("create_age_tooltip", param0 ^ 7);
                if (var2 != null) {
                  ValidationStatusWidget.field_K = mj.a((byte) -111, var2);
                }
                var2 = ViewportSizingController.a("create_optin_news_tooltip", param0 ^ 7);
                if (null != var2) {
                  DebouncedFieldValidator.field_g = mj.a((byte) -123, var2);
                }
                var2 = ViewportSizingController.a("create_u13_email_tooltip", 0);
                if (var2 != null) {
                  mj.a((byte) 34, var2);
                }
                var2 = ViewportSizingController.a("create_u13_email_confirm_tooltip", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -96, var2);
                }
                var2 = ViewportSizingController.a("create_dob_tooltip", 0);
                if (null != var2) {
                  mj.a((byte) 122, var2);
                }
                var2 = ViewportSizingController.a("create_country_tooltip", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) 10, var2);
                }
                var2 = ViewportSizingController.a("create_optin_tooltip", 0);
                if (var2 != null) {
                  mj.a((byte) -109, var2);
                }
                var2 = ViewportSizingController.a("create_continue", 0);
                if (var2 != null) {
                  mj.a((byte) 72, var2);
                }
                var2 = ViewportSizingController.a("create_username_unavailable", 0);
                if (var2 != null) {
                  FullscreenFocusCanvas.field_g = mj.a((byte) -110, var2);
                }
                var2 = ViewportSizingController.a("create_username_available", param0 ^ 7);
                if (var2 != null) {
                  TextHotspotBounds.field_r = mj.a((byte) 113, var2);
                }
                var2 = ViewportSizingController.a("create_alert_namelength", 0);
                if (var2 != null) {
                  p.field_b = mj.a((byte) 74, var2);
                }
                var2 = ViewportSizingController.a("create_alert_namechars", 0);
                if (var2 != null) {
                  ul.field_g = mj.a((byte) 70, var2);
                }
                var2 = ViewportSizingController.a("create_alert_nameleadingspace", 0);
                if (null != var2) {
                  IntrusiveDeque.field_a = mj.a((byte) 90, var2);
                }
                var2 = ViewportSizingController.a("create_alert_doublespace", 0);
                if (var2 != null) {
                  DraggableWidgetContainer.field_R = mj.a((byte) -110, var2);
                }
                var2 = ViewportSizingController.a("create_alert_passchars", 0);
                if (null != var2) {
                  PasswordValidator.field_p = mj.a((byte) -120, var2);
                }
                var2 = ViewportSizingController.a("create_alert_passrepeated", 0);
                if (var2 != null) {
                  rg.field_b = mj.a((byte) 15, var2);
                }
                var2 = ViewportSizingController.a("create_alert_passlength", 0);
                if (var2 != null) {
                  WhirlpoolHasher.field_e = mj.a((byte) -96, var2);
                }
                var2 = ViewportSizingController.a("create_alert_passcontainsname", param0 ^ 7);
                if (var2 != null) {
                  WhirlpoolHasher.field_c = mj.a((byte) 68, var2);
                }
                var2 = ViewportSizingController.a("create_alert_passcontainsemail", 0);
                if (null != var2) {
                  rd.field_E = mj.a((byte) -127, var2);
                }
                var2 = ViewportSizingController.a("create_alert_passcontainsname_partial", 0);
                if (null != var2) {
                  UiWidget.field_x = mj.a((byte) -122, var2);
                }
                var2 = ViewportSizingController.a("create_alert_checkname", 0);
                if (null != var2) {
                  mj.a((byte) 72, var2);
                }
                var2 = ViewportSizingController.a("create_alert_invalidemail", 0);
                if (null != var2) {
                  lf.field_d = mj.a((byte) 115, var2);
                }
                var2 = ViewportSizingController.a("create_alert_email_unavailable", param0 ^ 7);
                if (var2 != null) {
                  ce.field_c = mj.a((byte) 78, var2);
                }
                var2 = ViewportSizingController.a("create_alert_invaliddate", 0);
                if (null != var2) {
                  mj.a((byte) -7, var2);
                }
                var2 = ViewportSizingController.a("create_alert_invalidage", 0);
                if (var2 != null) {
                  ContentTransitionDialog.field_kb = mj.a((byte) -116, var2);
                }
                var2 = ViewportSizingController.a("create_alert_yearrange", 0);
                if (null != var2) {
                  mj.a((byte) 41, var2);
                }
                var2 = ViewportSizingController.a("create_alert_mismatch", 0);
                if (var2 != null) {
                  RegistrationAgreementPane.field_N = mj.a((byte) 19, var2);
                }
                var2 = ViewportSizingController.a("create_passwordvalid", 0);
                if (null != var2) {
                  FullscreenStatusDialog.field_jb = mj.a((byte) 32, var2);
                }
                var2 = ViewportSizingController.a("create_emailvalid", 0);
                if (null != var2) {
                  fl.field_e = mj.a((byte) -121, var2);
                }
                var2 = ViewportSizingController.a("create_account_success", 0);
                if (var2 != null) {
                  SecondaryNodeDequeIterator.field_c = mj.a((byte) -124, var2);
                }
                var2 = ViewportSizingController.a("invalid_name", 0);
                if (null != var2) {
                  mj.a((byte) 57, var2);
                }
                var2 = ViewportSizingController.a("cannot_add_yourself", 0);
                if (null != var2) {
                  mj.a((byte) 125, var2);
                }
                var2 = ViewportSizingController.a("unable_to_add_friend", 0);
                if (var2 != null) {
                  mj.a((byte) -118, var2);
                }
                var2 = ViewportSizingController.a("unable_to_add_ignore", 0);
                if (null != var2) {
                  mj.a((byte) 110, var2);
                }
                var2 = ViewportSizingController.a("unable_to_delete_friend", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) 118, var2);
                }
                var2 = ViewportSizingController.a("unable_to_delete_ignore", 0);
                if (var2 != null) {
                  mj.a((byte) -98, var2);
                }
                var2 = ViewportSizingController.a("friendlistfull", 0);
                if (null != var2) {
                  mj.a((byte) 104, var2);
                }
                var2 = ViewportSizingController.a("friendlistdupe", 0);
                if (var2 != null) {
                  mj.a((byte) 110, var2);
                }
                var2 = ViewportSizingController.a("friendnotfound", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) -117, var2);
                }
                var2 = ViewportSizingController.a("ignorelistfull", 0);
                if (null != var2) {
                  mj.a((byte) -127, var2);
                }
                var2 = ViewportSizingController.a("ignorelistdupe", 0);
                if (var2 != null) {
                  mj.a((byte) -13, var2);
                }
                var2 = ViewportSizingController.a("ignorenotfound", 0);
                if (var2 != null) {
                  mj.a((byte) -14, var2);
                }
                var2 = ViewportSizingController.a("removeignorefirst", 0);
                if (null != var2) {
                  mj.a((byte) -22, var2);
                }
                var2 = ViewportSizingController.a("removefriendfirst", 0);
                if (var2 != null) {
                  mj.a((byte) 95, var2);
                }
                var2 = ViewportSizingController.a("enterfriend_add", 0);
                if (null != var2) {
                  mj.a((byte) -96, var2);
                }
                var2 = ViewportSizingController.a("enterfriend_del", 0);
                if (null != var2) {
                  mj.a((byte) 103, var2);
                }
                var2 = ViewportSizingController.a("enterignore_add", 0);
                if (var2 != null) {
                  mj.a((byte) -105, var2);
                }
                var2 = ViewportSizingController.a("enterignore_del", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) -124, var2);
                }
                var2 = ViewportSizingController.a("text_removed_from_game", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -95, var2);
                }
                var2 = ViewportSizingController.a("text_lobby_pleaselogin_free", 0);
                if (var2 != null) {
                  mj.a((byte) -105, var2);
                }
                var2 = ViewportSizingController.a("opengl", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -95, var2);
                }
                var2 = ViewportSizingController.a("sse", 0);
                if (var2 != null) {
                  mj.a((byte) 111, var2);
                }
                var2 = ViewportSizingController.a("purejava", 0);
                if (null != var2) {
                  mj.a((byte) 70, var2);
                }
                var2 = ViewportSizingController.a("waitingfor_graphics", 0);
                if (null != var2) {
                  td.field_o = mj.a((byte) 5, var2);
                }
                var2 = ViewportSizingController.a("waitingfor_models", 0);
                if (var2 != null) {
                  mj.a((byte) -110, var2);
                }
                var2 = ViewportSizingController.a("waitingfor_fonts", 0);
                if (null != var2) {
                  ByteStorage.field_d = mj.a((byte) -94, var2);
                }
                var2 = ViewportSizingController.a("waitingfor_soundeffects", 0);
                if (var2 != null) {
                  wi.field_h = mj.a((byte) 28, var2);
                }
                var2 = ViewportSizingController.a("waitingfor_music", 0);
                if (var2 != null) {
                  AccountCreationResultPanel.field_Fb = mj.a((byte) 119, var2);
                }
                var2 = ViewportSizingController.a("waitingfor_instruments", 0);
                if (var2 != null) {
                  mj.a((byte) -96, var2);
                }
                var2 = ViewportSizingController.a("waitingfor_levels", param0 ^ 7);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_s = mj.a((byte) -110, var2);
                }
                var2 = ViewportSizingController.a("waitingfor_extradata", 0);
                if (null != var2) {
                  FullscreenNoticeType.field_b = mj.a((byte) 98, var2);
                }
                var2 = ViewportSizingController.a("waitingfor_languages", 0);
                if (var2 != null) {
                  mj.a((byte) 26, var2);
                }
                var2 = ViewportSizingController.a("waitingfor_textures", 0);
                if (var2 != null) {
                  mj.a((byte) 1, var2);
                }
                var2 = ViewportSizingController.a("waitingfor_animations", 0);
                if (var2 != null) {
                  mj.a((byte) -115, var2);
                }
                var2 = ViewportSizingController.a("loading_graphics", 0);
                if (var2 != null) {
                  sa.field_b = mj.a((byte) -105, var2);
                }
                var2 = ViewportSizingController.a("loading_models", 0);
                if (null != var2) {
                  mj.a((byte) -122, var2);
                }
                var2 = ViewportSizingController.a("loading_fonts", 0);
                if (var2 != null) {
                  ij.field_a = mj.a((byte) -109, var2);
                }
                var2 = ViewportSizingController.a("loading_soundeffects", 0);
                if (var2 != null) {
                  MusicPatch.field_o = mj.a((byte) 1, var2);
                }
                var2 = ViewportSizingController.a("loading_music", 0);
                if (var2 != null) {
                  r.field_a = mj.a((byte) 109, var2);
                }
                var2 = ViewportSizingController.a("loading_instruments", 0);
                if (null != var2) {
                  mj.a((byte) -112, var2);
                }
                var2 = ViewportSizingController.a("loading_levels", 0);
                if (null != var2) {
                  hl.field_e = mj.a((byte) 111, var2);
                }
                var2 = ViewportSizingController.a("loading_extradata", param0 - 7);
                if (null != var2) {
                  PcmOutputWorker.field_a = mj.a((byte) 122, var2);
                }
                var2 = ViewportSizingController.a("loading_languages", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) 11, var2);
                }
                var2 = ViewportSizingController.a("loading_textures", 0);
                if (var2 != null) {
                  mj.a((byte) -127, var2);
                }
                var2 = ViewportSizingController.a("loading_animations", 0);
                if (var2 != null) {
                  mj.a((byte) -101, var2);
                }
                var2 = ViewportSizingController.a("unpacking_graphics", 0);
                if (null != var2) {
                  RichTextWidget.field_O = mj.a((byte) -125, var2);
                }
                var2 = ViewportSizingController.a("unpacking_models", 0);
                if (var2 != null) {
                  mj.a((byte) -124, var2);
                }
                var2 = ViewportSizingController.a("unpacking_soundeffects", 0);
                if (var2 != null) {
                  GameClientShell.field_s = mj.a((byte) 62, var2);
                }
                var2 = ViewportSizingController.a("unpacking_music", 0);
                if (var2 != null) {
                  ai.field_x = mj.a((byte) -106, var2);
                }
                var2 = ViewportSizingController.a("unpacking_levels", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) -121, var2);
                }
                var2 = ViewportSizingController.a("unpacking_languages", 0);
                if (var2 != null) {
                  mj.a((byte) -109, var2);
                }
                var2 = ViewportSizingController.a("unpacking_animations", 0);
                if (null != var2) {
                  mj.a((byte) -123, var2);
                }
                var2 = ViewportSizingController.a("unpacking_toolkit", param0 - 7);
                if (null != var2) {
                  mj.a((byte) 92, var2);
                }
                var2 = ViewportSizingController.a("instructions", 0);
                if (var2 != null) {
                  FullscreenFocusCanvas.field_d = mj.a((byte) -106, var2);
                }
                var2 = ViewportSizingController.a("tutorial", 0);
                if (var2 != null) {
                  mj.a((byte) 32, var2);
                }
                var2 = ViewportSizingController.a("playtutorial", 0);
                if (null != var2) {
                  mj.a((byte) 116, var2);
                }
                var2 = ViewportSizingController.a("sound_colon", 0);
                if (null != var2) {
                  mj.a((byte) -95, var2);
                }
                var2 = ViewportSizingController.a("music_colon", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -110, var2);
                }
                var2 = ViewportSizingController.a("fullscreen", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) -101, var2);
                }
                var2 = ViewportSizingController.a("screensize", 0);
                if (null != var2) {
                  mj.a((byte) -122, var2);
                }
                var2 = ViewportSizingController.a("highscores", param0 - 7);
                if (var2 != null) {
                  bg.field_p = mj.a((byte) 68, var2);
                }
                var2 = ViewportSizingController.a("rankings", 0);
                if (null != var2) {
                  mj.a((byte) -96, var2);
                }
                var2 = ViewportSizingController.a("achievements", param0 ^ 7);
                if (null != var2) {
                  DraggableWidgetContainer.field_W = mj.a((byte) -23, var2);
                }
                var2 = ViewportSizingController.a("achievementsthisgame", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) -128, var2);
                }
                var2 = ViewportSizingController.a("achievementsthissession", 0);
                if (var2 != null) {
                  mj.a((byte) -116, var2);
                }
                var2 = ViewportSizingController.a("watchintroduction", 0);
                if (var2 != null) {
                  mj.a((byte) -105, var2);
                }
                var2 = ViewportSizingController.a("quit", 0);
                if (var2 != null) {
                  rh.field_k = mj.a((byte) 72, var2);
                }
                var2 = ViewportSizingController.a("login_createaccount", param0 - 7);
                if (var2 != null) {
                  AccountCreationResultPanel.field_Db = mj.a((byte) -103, var2);
                }
                var2 = ViewportSizingController.a("tohighscores", 0);
                if (var2 != null) {
                  mj.a((byte) 109, var2);
                }
                var2 = ViewportSizingController.a("returntomainmenu", 0);
                if (var2 != null) {
                  mj.a((byte) -103, var2);
                }
                var2 = ViewportSizingController.a("returntopausemenu", param0 - 7);
                if (null != var2) {
                  mj.a((byte) 34, var2);
                }
                var2 = ViewportSizingController.a("returntooptionsmenu_notpaused", 0);
                if (var2 != null) {
                  mj.a((byte) 19, var2);
                }
                var2 = ViewportSizingController.a("mainmenu", 0);
                if (null != var2) {
                  mj.a((byte) -96, var2);
                }
                var2 = ViewportSizingController.a("pausemenu", 0);
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  mj.a((byte) -119, var2);
                }
                var2 = ViewportSizingController.a("optionsmenu_notpaused", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) -105, var2);
                }
                var2 = ViewportSizingController.a("menu", 0);
                if (var2 != null) {
                  rk.field_c = mj.a((byte) 6, var2);
                }
                var2 = ViewportSizingController.a("selectlevel", 0);
                if (var2 != null) {
                  mj.a((byte) 1, var2);
                }
                var2 = ViewportSizingController.a("nextlevel", 0);
                if (var2 != null) {
                  mj.a((byte) 26, var2);
                }
                var2 = ViewportSizingController.a("startgame", 0);
                if (var2 != null) {
                  mj.a((byte) -103, var2);
                }
                var2 = ViewportSizingController.a("newgame", param0 - 7);
                if (null != var2) {
                  mj.a((byte) 47, var2);
                }
                var2 = ViewportSizingController.a("resumegame", 0);
                if (var2 != null) {
                  DrPhlogistonSavesTheEarth.field_L = mj.a((byte) -121, var2);
                }
                var2 = ViewportSizingController.a("resumetutorial", 0);
                if (null != var2) {
                  mj.a((byte) 105, var2);
                }
                var2 = ViewportSizingController.a("skip", 0);
                if (var2 != null) {
                  DualLinkNode.field_q = mj.a((byte) 111, var2);
                }
                var2 = ViewportSizingController.a("skiptutorial", 0);
                if (null != var2) {
                  mj.a((byte) 114, var2);
                }
                var2 = ViewportSizingController.a("skipending", 0);
                if (null != var2) {
                  mj.a((byte) 86, var2);
                }
                var2 = ViewportSizingController.a("restartlevel", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) -118, var2);
                }
                var2 = ViewportSizingController.a("endtest", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) 17, var2);
                }
                var2 = ViewportSizingController.a("endgame", 0);
                if (var2 != null) {
                  StripedProgressWidget.field_L = mj.a((byte) -115, var2);
                }
                var2 = ViewportSizingController.a("endtutorial", 0);
                if (null != var2) {
                  mj.a((byte) 12, var2);
                }
                var2 = ViewportSizingController.a("ok", 0);
                if (var2 != null) {
                  DebouncedFieldValidator.field_b = mj.a((byte) -116, var2);
                }
                var2 = ViewportSizingController.a("on", 0);
                if (null != var2) {
                  mj.a((byte) -117, var2);
                }
                var2 = ViewportSizingController.a("off", 0);
                if (var2 != null) {
                  mj.a((byte) -108, var2);
                }
                var2 = ViewportSizingController.a("previous", 0);
                if (var2 != null) {
                  RichTextLayout.field_n = mj.a((byte) 114, var2);
                }
                var2 = ViewportSizingController.a("prev", param0 - 7);
                if (null != var2) {
                  mj.a((byte) 40, var2);
                }
                var2 = ViewportSizingController.a("next", 0);
                if (var2 != null) {
                  db.field_g = mj.a((byte) 84, var2);
                }
                var2 = ViewportSizingController.a("graphics_colon", 0);
                if (var2 != null) {
                  ea.field_b = mj.a((byte) 71, var2);
                }
                var2 = ViewportSizingController.a("hotseatmultiplayer", 0);
                if (null != var2) {
                  mj.a((byte) -112, var2);
                }
                var2 = ViewportSizingController.a("entermultiplayerlobby", 0);
                if (null != var2) {
                  mj.a((byte) 51, var2);
                }
                var2 = ViewportSizingController.a("singleplayergame", 0);
                if (null != var2) {
                  mj.a((byte) 49, var2);
                }
                var2 = ViewportSizingController.a("returntogame", 0);
                if (var2 != null) {
                  KeyboardInput.field_b = mj.a((byte) -122, var2);
                }
                var2 = ViewportSizingController.a("endgameresign", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) -96, var2);
                }
                var2 = ViewportSizingController.a("offerdraw", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) 102, var2);
                }
                var2 = ViewportSizingController.a("canceldraw", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) 91, var2);
                }
                var2 = ViewportSizingController.a("acceptdraw", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) 90, var2);
                }
                var2 = ViewportSizingController.a("resign", 0);
                if (null != var2) {
                  mj.a((byte) -101, var2);
                }
                var2 = ViewportSizingController.a("returntolobby", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) 40, var2);
                }
                var2 = ViewportSizingController.a("cont", param0 ^ 7);
                if (null != var2) {
                  cd.field_a = mj.a((byte) 39, var2);
                }
                var2 = ViewportSizingController.a("continue_spectating", 0);
                if (var2 != null) {
                  mj.a((byte) 126, var2);
                }
                var2 = ViewportSizingController.a("messages", 0);
                if (var2 != null) {
                  mj.a((byte) 38, var2);
                }
                var2 = ViewportSizingController.a("graphics_fastest", 0);
                if (var2 != null) {
                  mj.a((byte) 24, var2);
                }
                var2 = ViewportSizingController.a("graphics_medium", 0);
                if (var2 != null) {
                  mj.a((byte) 118, var2);
                }
                var2 = ViewportSizingController.a("graphics_best", param0 - 7);
                if (null != var2) {
                  mj.a((byte) 113, var2);
                }
                var2 = ViewportSizingController.a("graphics_directx", 0);
                if (var2 != null) {
                  mj.a((byte) 59, var2);
                }
                var2 = ViewportSizingController.a("graphics_opengl", 0);
                if (var2 != null) {
                  mj.a((byte) -14, var2);
                }
                var2 = ViewportSizingController.a("graphics_java", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) 97, var2);
                }
                var2 = ViewportSizingController.a("graphics_quality_high", 0);
                if (var2 != null) {
                  mj.a((byte) -101, var2);
                }
                var2 = ViewportSizingController.a("graphics_quality_low", 0);
                if (null != var2) {
                  mj.a((byte) 70, var2);
                }
                var2 = ViewportSizingController.a("graphics_mode", 0);
                if (var2 != null) {
                  mj.a((byte) -10, var2);
                }
                var2 = ViewportSizingController.a("graphics_quality", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) 2, var2);
                }
                var2 = ViewportSizingController.a("mode", 0);
                if (null != var2) {
                  mj.a((byte) -125, var2);
                }
                var2 = ViewportSizingController.a("quality", 0);
                if (null != var2) {
                  mj.a((byte) 102, var2);
                }
                var2 = ViewportSizingController.a("keys", 0);
                if (null != var2) {
                  mj.a((byte) -122, var2);
                }
                var2 = ViewportSizingController.a("objective", 0);
                if (var2 != null) {
                  mj.a((byte) 50, var2);
                }
                var2 = ViewportSizingController.a("currentobjective", 0);
                if (var2 != null) {
                  mj.a((byte) 40, var2);
                }
                var2 = ViewportSizingController.a("pressescforpausemenu", 0);
                if (null != var2) {
                  mj.a((byte) 117, var2);
                }
                var2 = ViewportSizingController.a("pressescforpausemenuortoskiptutorial", 0);
                if (null != var2) {
                  mj.a((byte) 55, var2);
                }
                var2 = ViewportSizingController.a("pressescforoptionsmenu_doesntpause", 0);
                if (var2 != null) {
                  mj.a((byte) 34, var2);
                }
                var2 = ViewportSizingController.a("pressescforoptionsmenu_doesntpause_short", 0);
                if (null != var2) {
                  mj.a((byte) -12, var2);
                }
                var2 = ViewportSizingController.a("powerups", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -125, var2);
                }
                var2 = ViewportSizingController.a("latestlevel_suffix", 0);
                if (var2 != null) {
                  mj.a((byte) 56, var2);
                }
                var2 = ViewportSizingController.a("unreachedlevel_name", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) -123, var2);
                }
                var2 = ViewportSizingController.a("unreachedlevel_cannotplayreason", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -98, var2);
                }
                var2 = ViewportSizingController.a("unreachedlevel_cannotplayreason_shorter", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -119, var2);
                }
                var2 = ViewportSizingController.a("unreachedworld_cannotplayreason", 0);
                if (var2 != null) {
                  mj.a((byte) 14, var2);
                }
                var2 = ViewportSizingController.a("memberslevel_name", 0);
                if (null != var2) {
                  mj.a((byte) 51, var2);
                }
                var2 = ViewportSizingController.a("memberslevel_cannotplayreason", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -15, var2);
                }
                var2 = ViewportSizingController.a("membersworld_cannotplayreason", 0);
                if (null != var2) {
                  mj.a((byte) -109, var2);
                }
                var2 = ViewportSizingController.a("unreachedlevel_createtip", param0 - 7);
                if (null != var2) {
                  mj.a((byte) 30, var2);
                }
                var2 = ViewportSizingController.a("unreachedlevel_createtip_line1", 0);
                if (var2 != null) {
                  mj.a((byte) 27, var2);
                }
                var2 = ViewportSizingController.a("unreachedlevel_createtip_line2", 0);
                if (null != var2) {
                  mj.a((byte) 35, var2);
                }
                var2 = ViewportSizingController.a("unreachedlevel_logintip", 0);
                if (var2 != null) {
                  mj.a((byte) 83, var2);
                }
                var2 = ViewportSizingController.a("memberslevel_logintip", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) 33, var2);
                }
                var2 = ViewportSizingController.a("displayname_none", param0 - 7);
                if (null != var2) {
                  mj.a((byte) 56, var2);
                }
                var2 = ViewportSizingController.a("levelxofy1", 0);
                if (var2 != null) {
                  mj.a((byte) -123, var2);
                }
                var2 = ViewportSizingController.a("levelxofy2", 0);
                if (var2 != null) {
                  mj.a((byte) 124, var2);
                }
                var2 = ViewportSizingController.a("levelxofy", 0);
                if (null != var2) {
                  mj.a((byte) -104, var2);
                }
                var2 = ViewportSizingController.a("ingame_level", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) -15, var2);
                }
                var2 = ViewportSizingController.a("mouseoveranicon", 0);
                if (var2 != null) {
                  NodeHashTableIterator.field_j = mj.a((byte) -12, var2);
                }
                var2 = ViewportSizingController.a("notyetachieved", 0);
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_q = mj.a((byte) -94, var2);
                }
                var2 = ViewportSizingController.a("achieved", 0);
                if (var2 != null) {
                  vc.field_d = mj.a((byte) -118, var2);
                }
                var2 = ViewportSizingController.a("orbpoints", param0 ^ 7);
                if (null != var2) {
                  rc.field_f = mj.a((byte) 6, var2);
                }
                var2 = ViewportSizingController.a("orbcoins", 0);
                if (var2 != null) {
                  bj.field_d = mj.a((byte) -17, var2);
                }
                var2 = ViewportSizingController.a("orbpoints_colon", 0);
                if (null != var2) {
                  mj.a((byte) 88, var2);
                }
                var2 = ViewportSizingController.a("orbcoins_colon", 0);
                if (var2 != null) {
                  mj.a((byte) 39, var2);
                }
                var2 = ViewportSizingController.a("achieved_colon_description", 0);
                if (var2 != null) {
                  mj.a((byte) 67, var2);
                }
                var2 = ViewportSizingController.a("secretachievement", 0);
                if (null != var2) {
                  mj.a((byte) -100, var2);
                }
                var2 = ViewportSizingController.a("no_highscores", 0);
                if (null != var2) {
                  bc.field_g = mj.a((byte) 31, var2);
                }
                var2 = ViewportSizingController.a("hs_name", 0);
                if (var2 != null) {
                  mj.a((byte) -109, var2);
                }
                var2 = ViewportSizingController.a("hs_level", 0);
                if (var2 != null) {
                  mj.a((byte) -99, var2);
                }
                var2 = ViewportSizingController.a("hs_fromlevel", 0);
                if (var2 != null) {
                  mj.a((byte) 1, var2);
                }
                var2 = ViewportSizingController.a("hs_tolevel", 0);
                if (var2 != null) {
                  mj.a((byte) -95, var2);
                }
                var2 = ViewportSizingController.a("hs_score", 0);
                if (var2 != null) {
                  BufferedRandomAccessFile.field_i = mj.a((byte) 91, var2);
                }
                var2 = ViewportSizingController.a("hs_end", 0);
                if (null != var2) {
                  mj.a((byte) 10, var2);
                }
                var2 = ViewportSizingController.a("ingame_score", 0);
                if (var2 != null) {
                  mj.a((byte) 45, var2);
                }
                var2 = ViewportSizingController.a("score_colon", 0);
                if (null != var2) {
                  mj.a((byte) -127, var2);
                }
                var2 = ViewportSizingController.a("mp_leavegame", 0);
                if (var2 != null) {
                  mj.a((byte) -103, var2);
                }
                var2 = ViewportSizingController.a("mp_offerrematch", param0 - 7);
                if (null != var2) {
                  mj.a((byte) 38, var2);
                }
                var2 = ViewportSizingController.a("mp_offerrematch_unrated", 0);
                if (null != var2) {
                  mj.a((byte) -4, var2);
                }
                var2 = ViewportSizingController.a("mp_acceptrematch", 0);
                if (null != var2) {
                  mj.a((byte) 122, var2);
                }
                var2 = ViewportSizingController.a("mp_acceptrematch_unrated", 0);
                if (null != var2) {
                  mj.a((byte) 30, var2);
                }
                var2 = ViewportSizingController.a("mp_cancelrematch", 0);
                if (null != var2) {
                  mj.a((byte) -108, var2);
                }
                var2 = ViewportSizingController.a("mp_cancelrematch_unrated", 0);
                if (null != var2) {
                  mj.a((byte) -101, var2);
                }
                var2 = ViewportSizingController.a("mp_rematchnewgame", 0);
                if (var2 != null) {
                  mj.a((byte) 24, var2);
                }
                var2 = ViewportSizingController.a("mp_rematchnewgame_unrated", 0);
                if (var2 != null) {
                  mj.a((byte) 119, var2);
                }
                var2 = ViewportSizingController.a("mp_x_wantstodraw", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -124, var2);
                }
                var2 = ViewportSizingController.a("mp_x_offersrematch", 0);
                if (var2 != null) {
                  mj.a((byte) -98, var2);
                }
                var2 = ViewportSizingController.a("mp_x_offersrematch_unrated", 0);
                if (null != var2) {
                  mj.a((byte) -22, var2);
                }
                var2 = ViewportSizingController.a("mp_youofferrematch", 0);
                if (null != var2) {
                  mj.a((byte) -110, var2);
                }
                var2 = ViewportSizingController.a("mp_youofferrematch_unrated", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) -116, var2);
                }
                var2 = ViewportSizingController.a("mp_youofferdraw", 0);
                if (null != var2) {
                  mj.a((byte) -123, var2);
                }
                var2 = ViewportSizingController.a("mp_youresigned", 0);
                if (null != var2) {
                  mj.a((byte) -125, var2);
                }
                var2 = ViewportSizingController.a("mp_youresigned_rematch", 0);
                if (null != var2) {
                  mj.a((byte) 115, var2);
                }
                var2 = ViewportSizingController.a("mp_x_hasresignedandleft", 0);
                if (null != var2) {
                  mj.a((byte) 98, var2);
                }
                var2 = ViewportSizingController.a("mp_x_hasresigned_rematch", 0);
                if (var2 != null) {
                  mj.a((byte) 87, var2);
                }
                var2 = ViewportSizingController.a("mp_x_hasresigned", 0);
                if (null != var2) {
                  mj.a((byte) -113, var2);
                }
                var2 = ViewportSizingController.a("mp_x_hasleft", 0);
                if (var2 != null) {
                  mj.a((byte) 104, var2);
                }
                var2 = ViewportSizingController.a("mp_x_haswon", 0);
                if (var2 != null) {
                  mj.a((byte) -97, var2);
                }
                var2 = ViewportSizingController.a("mp_youhavewon", 0);
                if (var2 != null) {
                  mj.a((byte) -96, var2);
                }
                var2 = ViewportSizingController.a("mp_gamedrawn", 0);
                if (var2 != null) {
                  mj.a((byte) 54, var2);
                }
                var2 = ViewportSizingController.a("mp_timeremaining", 0);
                if (null != var2) {
                  mj.a((byte) 51, var2);
                }
                var2 = ViewportSizingController.a("mp_x_turn", 0);
                if (null != var2) {
                  mj.a((byte) 64, var2);
                }
                var2 = ViewportSizingController.a("mp_yourturn", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -119, var2);
                }
                var2 = ViewportSizingController.a("gameover", 0);
                if (null != var2) {
                  mj.a((byte) -102, var2);
                }
                var2 = ViewportSizingController.a("mp_hidechat", 0);
                if (var2 != null) {
                  mj.a((byte) -98, var2);
                }
                var2 = ViewportSizingController.a("mp_showchat_nounread", 0);
                if (null != var2) {
                  mj.a((byte) 64, var2);
                }
                var2 = ViewportSizingController.a("mp_showchat_unread1", 0);
                if (var2 != null) {
                  mj.a((byte) -121, var2);
                }
                var2 = ViewportSizingController.a("mp_showchat_unread2", 0);
                if (var2 != null) {
                  mj.a((byte) 19, var2);
                }
                var2 = ViewportSizingController.a("click_to_quickchat", 0);
                if (var2 != null) {
                  mj.a((byte) -96, var2);
                }
                var2 = ViewportSizingController.a("autorespond", 0);
                if (null != var2) {
                  mj.a((byte) -110, var2);
                }
                var2 = ViewportSizingController.a("quickchat_help", 0);
                if (var2 != null) {
                  mj.a((byte) 125, var2);
                }
                var2 = ViewportSizingController.a("quickchat_help_title", 0);
                if (null != var2) {
                  mj.a((byte) 6, var2);
                }
                var2 = ViewportSizingController.a("quickchat_shortcut_help,0", 0);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_e[0] = mj.a((byte) -123, var2);
                }
                var2 = ViewportSizingController.a("quickchat_shortcut_help,1", 0);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_e[1] = mj.a((byte) 107, var2);
                }
                var2 = ViewportSizingController.a("quickchat_shortcut_help,2", 0);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_e[2] = mj.a((byte) -122, var2);
                }
                var2 = ViewportSizingController.a("quickchat_shortcut_help,3", 0);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_e[3] = mj.a((byte) -7, var2);
                }
                var2 = ViewportSizingController.a("quickchat_shortcut_help,4", 0);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_e[4] = mj.a((byte) -24, var2);
                }
                var2 = ViewportSizingController.a("quickchat_shortcut_help,5", 0);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_e[5] = mj.a((byte) -7, var2);
                }
                var2 = ViewportSizingController.a("quickchat_shortcut_keys,0", 0);
                if (null != var2) {
                  ViewportSizingController.field_r[0] = mj.a((byte) 127, var2);
                }
                var2 = ViewportSizingController.a("quickchat_shortcut_keys,1", 0);
                if (null != var2) {
                  ViewportSizingController.field_r[1] = mj.a((byte) -108, var2);
                }
                var2 = ViewportSizingController.a("quickchat_shortcut_keys,2", 0);
                if (var2 != null) {
                  ViewportSizingController.field_r[2] = mj.a((byte) 62, var2);
                }
                var2 = ViewportSizingController.a("quickchat_shortcut_keys,3", 0);
                if (null != var2) {
                  ViewportSizingController.field_r[3] = mj.a((byte) 72, var2);
                }
                var2 = ViewportSizingController.a("quickchat_shortcut_keys,4", 0);
                if (var2 != null) {
                  ViewportSizingController.field_r[4] = mj.a((byte) 85, var2);
                }
                var2 = ViewportSizingController.a("quickchat_shortcut_keys,5", 0);
                if (null != var2) {
                  ViewportSizingController.field_r[5] = mj.a((byte) -122, var2);
                }
                var2 = ViewportSizingController.a("keychar_the_character_under_questionmark", 0);
                if (null != var2) {
                  le.decodeCp1252Byte(63, var2[0]);
                }
                var2 = ViewportSizingController.a("rating_noratings", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -19, var2);
                }
                var2 = ViewportSizingController.a("rating_rating", 0);
                if (var2 != null) {
                  mj.a((byte) -119, var2);
                }
                var2 = ViewportSizingController.a("rating_played", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) -114, var2);
                }
                var2 = ViewportSizingController.a("rating_won", 0);
                if (var2 != null) {
                  mj.a((byte) -114, var2);
                }
                var2 = ViewportSizingController.a("rating_lost", 0);
                if (var2 != null) {
                  mj.a((byte) 11, var2);
                }
                var2 = ViewportSizingController.a("rating_drawn", 0);
                if (var2 != null) {
                  mj.a((byte) -103, var2);
                }
                var2 = ViewportSizingController.a("benefits_fullscreen", 0);
                if (var2 != null) {
                  mj.a((byte) 67, var2);
                }
                var2 = ViewportSizingController.a("benefits_noadverts", 0);
                if (null != var2) {
                  mj.a((byte) 91, var2);
                }
                var2 = ViewportSizingController.a("benefits_price", 0);
                if (null != var2) {
                  rg.field_d = mj.a((byte) -109, var2);
                }
                var2 = ViewportSizingController.a("members_expansion_benefits,0", 0);
                if (var2 != null) {
                  kf.field_b[0] = mj.a((byte) -116, var2);
                }
                var2 = ViewportSizingController.a("members_expansion_benefits,1", 0);
                if (null != var2) {
                  kf.field_b[1] = mj.a((byte) -107, var2);
                }
                var2 = ViewportSizingController.a("members_expansion_benefits,2", 0);
                if (null != var2) {
                  kf.field_b[2] = mj.a((byte) 111, var2);
                }
                var2 = ViewportSizingController.a("members_expansion_price_top", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) 84, var2);
                }
                var2 = ViewportSizingController.a("members_expansion_price_bottom", 0);
                if (null != var2) {
                  mj.a((byte) -97, var2);
                }
                var2 = ViewportSizingController.a("reconnect_lost_seq,0", param0 ^ 7);
                if (null != var2) {
                  ob.field_e[0] = mj.a((byte) 115, var2);
                }
                var2 = ViewportSizingController.a("reconnect_lost_seq,1", param0 - 7);
                if (null != var2) {
                  ob.field_e[1] = mj.a((byte) -119, var2);
                }
                var2 = ViewportSizingController.a("reconnect_lost_seq,2", param0 ^ 7);
                if (var2 != null) {
                  ob.field_e[2] = mj.a((byte) -127, var2);
                }
                var2 = ViewportSizingController.a("reconnect_lost_seq,3", 0);
                if (var2 != null) {
                  ob.field_e[3] = mj.a((byte) 78, var2);
                }
                var2 = ViewportSizingController.a("reconnect_lost", 0);
                if (var2 != null) {
                  mj.a((byte) -105, var2);
                }
                var2 = ViewportSizingController.a("reconnect_restored", 0);
                if (null != var2) {
                  mj.a((byte) 86, var2);
                }
                var2 = ViewportSizingController.a("reconnect_please_check", 0);
                if (var2 != null) {
                  mj.a((byte) 49, var2);
                }
                var2 = ViewportSizingController.a("reconnect_wait", 0);
                if (var2 != null) {
                  mj.a((byte) -100, var2);
                }
                var2 = ViewportSizingController.a("reconnect_retry", 0);
                if (null != var2) {
                  mj.a((byte) -128, var2);
                }
                var2 = ViewportSizingController.a("reconnect_resume", 0);
                if (var2 != null) {
                  mj.a((byte) -103, var2);
                }
                var2 = ViewportSizingController.a("reconnect_or", 0);
                if (var2 != null) {
                  mj.a((byte) 5, var2);
                }
                var2 = ViewportSizingController.a("reconnect_exitfs", 0);
                if (null != var2) {
                  mj.a((byte) 27, var2);
                }
                var2 = ViewportSizingController.a("reconnect_exitfs_quit", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) 18, var2);
                }
                var2 = ViewportSizingController.a("reconnect_quit", 0);
                if (null != var2) {
                  mj.a((byte) 85, var2);
                }
                var2 = ViewportSizingController.a("reconnect_check_fs", 0);
                if (var2 != null) {
                  mj.a((byte) 1, var2);
                }
                var2 = ViewportSizingController.a("reconnect_check_nonfs", 0);
                if (null != var2) {
                  mj.a((byte) -19, var2);
                }
                var2 = ViewportSizingController.a("fs_accept_beforeaccept", 0);
                if (var2 != null) {
                  AwtRasterBuffer.field_d = mj.a((byte) -116, var2);
                }
                var2 = ViewportSizingController.a("fs_button_accept", 0);
                if (null != var2) {
                  wk.field_h = mj.a((byte) 71, var2);
                }
                var2 = ViewportSizingController.a("fs_accept_afteraccept", 0);
                if (var2 != null) {
                  ph.field_d = mj.a((byte) 59, var2);
                }
                var2 = ViewportSizingController.a("fs_button_cancel", 0);
                if (null != var2) {
                  GuestPlayConfirmationForm.field_K = mj.a((byte) 25, var2);
                }
                var2 = ViewportSizingController.a("fs_accept_aftercancel", 0);
                if (var2 != null) {
                  GameClientShell.field_B = mj.a((byte) -111, var2);
                }
                var2 = ViewportSizingController.a("fs_accept_countdown_sing", 0);
                if (null != var2) {
                  mk.field_b = mj.a((byte) 86, var2);
                }
                var2 = ViewportSizingController.a("fs_accept_countdown_pl", param0 - 7);
                if (var2 != null) {
                  AlphaWidgetContainer.field_I = mj.a((byte) -102, var2);
                }
                var2 = ViewportSizingController.a("fs_nonmember", 0);
                if (var2 != null) {
                  kc.field_j = mj.a((byte) -125, var2);
                }
                var2 = ViewportSizingController.a("fs_button_close", 0);
                if (var2 != null) {
                  TextFieldValidator.field_h = mj.a((byte) 11, var2);
                }
                var2 = ViewportSizingController.a("fs_button_members", 0);
                if (var2 != null) {
                  RichTextWidget.field_N = mj.a((byte) -107, var2);
                }
                var2 = ViewportSizingController.a("fs_unavailable", 0);
                if (var2 != null) {
                  rc.field_h = mj.a((byte) -122, var2);
                }
                var2 = ViewportSizingController.a("fs_unavailable_try_signed_applet", 0);
                if (var2 != null) {
                  of.field_u = mj.a((byte) 66, var2);
                }
                var2 = ViewportSizingController.a("fs_focus", 0);
                if (null != var2) {
                  RichTextLayout.field_f = mj.a((byte) 5, var2);
                }
                var2 = ViewportSizingController.a("fs_focus_or_resolution", 0);
                if (null != var2) {
                  TextFieldValidator.field_j = mj.a((byte) 107, var2);
                }
                var2 = ViewportSizingController.a("fs_timeout", 0);
                if (null != var2) {
                  CachedArchiveSource.field_z = mj.a((byte) -117, var2);
                }
                var2 = ViewportSizingController.a("fs_button_tryagain", 0);
                if (var2 != null) {
                  hi.field_h = mj.a((byte) 61, var2);
                }
                var2 = ViewportSizingController.a("graphics_ui_fs_countdown", param0 - 7);
                if (var2 != null) {
                  mj.a((byte) 123, var2);
                }
                var2 = ViewportSizingController.a("mb_caption_title", 0);
                if (null != var2) {
                  ej.field_b = mj.a((byte) 0, var2);
                }
                var2 = ViewportSizingController.a("mb_including_gamename", param0 ^ 7);
                if (null != var2) {
                  jl.field_i = mj.a((byte) -116, var2);
                }
                var2 = ViewportSizingController.a("mb_full_access_1", param0 - 7);
                if (null != var2) {
                  ja.field_g = mj.a((byte) -105, var2);
                }
                var2 = ViewportSizingController.a("mb_full_access_2", 0);
                if (var2 != null) {
                  ek.field_p = mj.a((byte) -113, var2);
                }
                var2 = ViewportSizingController.a("mb_achievement_count_1", 0);
                if (var2 != null) {
                  gk.field_a = mj.a((byte) -118, var2);
                }
                var2 = ViewportSizingController.a("mb_achievement_count_2", 0);
                if (var2 != null) {
                  IsaacRandom.field_g = mj.a((byte) 52, var2);
                }
                var2 = ViewportSizingController.a("mb_exclusive_1", 0);
                if (null != var2) {
                  lc.field_k = mj.a((byte) -124, var2);
                }
                var2 = ViewportSizingController.a("mb_exclusive_2", 0);
                if (var2 != null) {
                  nb.field_c = mj.a((byte) -12, var2);
                }
                var2 = ViewportSizingController.a("me_extra_benefits", 0);
                if (null != var2) {
                  mj.a((byte) -105, var2);
                }
                var2 = ViewportSizingController.a("hs_friend_tip", param0 - 7);
                if (var2 != null) {
                  TextLineMetrics.field_h = mj.a((byte) 109, var2);
                }
                var2 = ViewportSizingController.a("hs_friend_tip_multi", 0);
                if (var2 != null) {
                  mj.a((byte) -97, var2);
                }
                var2 = ViewportSizingController.a("hs_mode_name,0", 0);
                if (null != var2) {
                  EmailFormatValidator.field_r[0] = mj.a((byte) -7, var2);
                }
                var2 = ViewportSizingController.a("hs_mode_name,1", 0);
                if (var2 != null) {
                  EmailFormatValidator.field_r[1] = mj.a((byte) -101, var2);
                }
                var2 = ViewportSizingController.a("hs_mode_name,2", param0 - 7);
                if (var2 != null) {
                  EmailFormatValidator.field_r[2] = mj.a((byte) 18, var2);
                }
                var2 = ViewportSizingController.a("rating_mode_name,0", 0);
                if (var2 != null) {
                  nl.field_i[0] = mj.a((byte) -115, var2);
                }
                var2 = ViewportSizingController.a("rating_mode_name,1", 0);
                if (var2 != null) {
                  nl.field_i[1] = mj.a((byte) 9, var2);
                }
                var2 = ViewportSizingController.a("rating_mode_long_name,0", 0);
                if (var2 != null) {
                  bb.field_e[0] = mj.a((byte) -21, var2);
                }
                var2 = ViewportSizingController.a("rating_mode_long_name,1", 0);
                if (var2 != null) {
                  bb.field_e[1] = mj.a((byte) 28, var2);
                }
                var2 = ViewportSizingController.a("graphics_config_fixed_size", param0 ^ 7);
                if (var2 != null) {
                  mj.a((byte) 96, var2);
                }
                var2 = ViewportSizingController.a("graphics_config_resizable", param0 ^ 7);
                if (null != var2) {
                  mj.a((byte) -127, var2);
                }
                var2 = ViewportSizingController.a("graphics_config_fullscreen", 0);
                if (var2 != null) {
                  mj.a((byte) -108, var2);
                }
                var2 = ViewportSizingController.a("graphics_config_done", 0);
                if (null != var2) {
                  mj.a((byte) 10, var2);
                }
                var2 = ViewportSizingController.a("graphics_config_apply", param0 - 7);
                if (null != var2) {
                  mj.a((byte) -115, var2);
                }
                var2 = ViewportSizingController.a("graphics_config_title", 0);
                if (null != var2) {
                  mj.a((byte) -126, var2);
                }
                var2 = ViewportSizingController.a("graphics_config_instruction", 0);
                if (null != var2) {
                  mj.a((byte) -125, var2);
                }
                var2 = ViewportSizingController.a("graphics_config_need_memory", 0);
                if (null != var2) {
                  mj.a((byte) 99, var2);
                }
                var2 = ViewportSizingController.a("pleasewait_dotdotdot", 0);
                if (var2 != null) {
                  tl.field_J = mj.a((byte) -3, var2);
                }
                var2 = ViewportSizingController.a("serviceunavailable", 0);
                if (null != var2) {
                  dd.field_o = mj.a((byte) 43, var2);
                }
                var2 = ViewportSizingController.a("createtouse", 0);
                if (var2 != null) {
                  ClientException.field_f = mj.a((byte) 44, var2);
                }
                var2 = ViewportSizingController.a("achievementsoffline", 0);
                if (var2 != null) {
                  mj.a((byte) 110, var2);
                }
                var2 = ViewportSizingController.a("warning", param0 - 7);
                if (null != var2) {
                  mj.a((byte) 123, var2);
                }
                var2 = ViewportSizingController.a("DEFAULT_PLAYER_NAME", 0);
                if (null != var2) {
                  u.field_e = mj.a((byte) 76, var2);
                }
                var2 = ViewportSizingController.a("mustlogin1", 0);
                if (null != var2) {
                  ab.field_c = mj.a((byte) -101, var2);
                }
                var2 = ViewportSizingController.a("mustlogin2,1", 0);
                if (null != var2) {
                  ProgressDialog.field_nb[1] = mj.a((byte) -101, var2);
                }
                var2 = ViewportSizingController.a("mustlogin2,2", param0 - 7);
                if (null != var2) {
                  ProgressDialog.field_nb[2] = mj.a((byte) 2, var2);
                }
                var2 = ViewportSizingController.a("mustlogin2,3", 0);
                if (null != var2) {
                  ProgressDialog.field_nb[3] = mj.a((byte) -106, var2);
                }
                var2 = ViewportSizingController.a("mustlogin2,4", 0);
                if (var2 != null) {
                  ProgressDialog.field_nb[4] = mj.a((byte) 49, var2);
                }
                var2 = ViewportSizingController.a("mustlogin2,5", 0);
                if (null != var2) {
                  ProgressDialog.field_nb[5] = mj.a((byte) 126, var2);
                }
                var2 = ViewportSizingController.a("mustlogin2,6", 0);
                if (null != var2) {
                  ProgressDialog.field_nb[6] = mj.a((byte) -118, var2);
                }
                var2 = ViewportSizingController.a("mustlogin2,7", param0 - 7);
                if (var2 != null) {
                  ProgressDialog.field_nb[7] = mj.a((byte) -102, var2);
                }
                var2 = ViewportSizingController.a("mustlogin3,1", param0 ^ 7);
                if (null != var2) {
                  aa.field_a[1] = mj.a((byte) -125, var2);
                }
                var2 = ViewportSizingController.a("mustlogin3,2", param0 ^ 7);
                if (null != var2) {
                  aa.field_a[2] = mj.a((byte) -105, var2);
                }
                var2 = ViewportSizingController.a("mustlogin3,3", 0);
                if (null != var2) {
                  aa.field_a[3] = mj.a((byte) -120, var2);
                }
                var2 = ViewportSizingController.a("mustlogin3,4", 0);
                if (var2 != null) {
                  aa.field_a[4] = mj.a((byte) -94, var2);
                }
                var2 = ViewportSizingController.a("mustlogin3,5", param0 - 7);
                if (var2 != null) {
                  aa.field_a[5] = mj.a((byte) -20, var2);
                }
                var2 = ViewportSizingController.a("mustlogin3,6", param0 - 7);
                if (null != var2) {
                  aa.field_a[6] = mj.a((byte) 31, var2);
                }
                var2 = ViewportSizingController.a("mustlogin3,7", 0);
                if (var2 != null) {
                  aa.field_a[7] = mj.a((byte) 124, var2);
                }
                var2 = ViewportSizingController.a("discard", 0);
                if (var2 != null) {
                  RegistrationAgreementPane.field_P = mj.a((byte) 28, var2);
                }
                var2 = ViewportSizingController.a("mustlogin4,1", 0);
                if (null != var2) {
                  kk.field_d[1] = mj.a((byte) -113, var2);
                }
                var2 = ViewportSizingController.a("mustlogin4,2", 0);
                if (null != var2) {
                  kk.field_d[2] = mj.a((byte) -108, var2);
                }
                var2 = ViewportSizingController.a("mustlogin4,3", 0);
                if (null != var2) {
                  kk.field_d[3] = mj.a((byte) 35, var2);
                }
                var2 = ViewportSizingController.a("mustlogin4,4", 0);
                if (var2 != null) {
                  kk.field_d[4] = mj.a((byte) 77, var2);
                }
                var2 = ViewportSizingController.a("mustlogin4,5", 0);
            }
            void loadLoginPromptsAndSubscriptionText() throws java.lang.RuntimeException {
                if (null != var2) {
                  kk.field_d[5] = mj.a((byte) -118, var2);
                }
                var2 = ViewportSizingController.a("mustlogin4,6", 0);
                if (var2 != null) {
                  kk.field_d[6] = mj.a((byte) -112, var2);
                }
                var2 = ViewportSizingController.a("mustlogin4,7", 0);
                if (null != var2) {
                  kk.field_d[7] = mj.a((byte) 118, var2);
                }
                var2 = ViewportSizingController.a("mustlogin_notloggedin", 0);
                if (null != var2) {
                  mj.a((byte) 8, var2);
                }
                var2 = ViewportSizingController.a("mustlogin_alternate,1", 0);
                if (null != var2) {
                  sg.field_c[1] = mj.a((byte) -97, var2);
                }
                var2 = ViewportSizingController.a("mustlogin_alternate,2", 0);
                if (null != var2) {
                  sg.field_c[2] = mj.a((byte) -114, var2);
                }
                var2 = ViewportSizingController.a("mustlogin_alternate,3", 0);
                if (var2 != null) {
                  sg.field_c[3] = mj.a((byte) -101, var2);
                }
                var2 = ViewportSizingController.a("mustlogin_alternate,4", 0);
                if (var2 != null) {
                  sg.field_c[4] = mj.a((byte) -120, var2);
                }
                var2 = ViewportSizingController.a("mustlogin_alternate,5", 0);
                if (null != var2) {
                  sg.field_c[5] = mj.a((byte) 10, var2);
                }
                var2 = ViewportSizingController.a("mustlogin_alternate,6", 0);
                if (var2 != null) {
                  sg.field_c[6] = mj.a((byte) -119, var2);
                }
                var2 = ViewportSizingController.a("mustlogin_alternate,7", 0);
                if (var2 != null) {
                  sg.field_c[7] = mj.a((byte) -110, var2);
                }
                var2 = ViewportSizingController.a("subscription_cost_monthly,0", 0);
                if (null != var2) {
                  ProxySocketConnector.field_p[0] = mj.a((byte) -112, var2);
                }
                var2 = ViewportSizingController.a("subscription_cost_monthly,1", 0);
                if (null != var2) {
                  ProxySocketConnector.field_p[1] = mj.a((byte) -94, var2);
                }
                var2 = ViewportSizingController.a("subscription_cost_monthly,2", 0);
                if (var2 != null) {
                  ProxySocketConnector.field_p[2] = mj.a((byte) 36, var2);
                }
                var2 = ViewportSizingController.a("subscription_cost_monthly,3", 0);
                if (null != var2) {
                  ProxySocketConnector.field_p[3] = mj.a((byte) -115, var2);
                }
                var2 = ViewportSizingController.a("subscription_cost_monthly,4", param0 ^ 7);
                if (var2 != null) {
                  ProxySocketConnector.field_p[4] = mj.a((byte) -114, var2);
                }
                var2 = ViewportSizingController.a("subscription_cost_monthly,5", 0);
                if (null != var2) {
                  ProxySocketConnector.field_p[5] = mj.a((byte) 111, var2);
                }
                var2 = ViewportSizingController.a("subscription_cost_monthly,6", 0);
                if (var2 != null) {
                  ProxySocketConnector.field_p[6] = mj.a((byte) -103, var2);
                }
                var2 = ViewportSizingController.a("subscription_cost_monthly,7", 0);
                if (var2 != null) {
                  ProxySocketConnector.field_p[7] = mj.a((byte) -94, var2);
                }
                var2 = ViewportSizingController.a("subscription_cost_monthly,8", param0 - 7);
                if (var2 != null) {
                  ProxySocketConnector.field_p[8] = mj.a((byte) -19, var2);
                }
                var2 = ViewportSizingController.a("subscription_cost_monthly,9", param0 - 7);
                if (null != var2) {
                  ProxySocketConnector.field_p[9] = mj.a((byte) 48, var2);
                }
                var2 = ViewportSizingController.a("subscription_cost_monthly,10", 0);
                if (var2 != null) {
                  ProxySocketConnector.field_p[10] = mj.a((byte) 74, var2);
                }
                var2 = ViewportSizingController.a("subscription_cost_monthly,11", param0 ^ 7);
                if (var2 != null) {
                  ProxySocketConnector.field_p[11] = mj.a((byte) -104, var2);
                }
                var2 = ViewportSizingController.a("subscription_cost_monthly,12", 0);
                if (var2 != null) {
                  ProxySocketConnector.field_p[12] = mj.a((byte) 63, var2);
                }
                var2 = ViewportSizingController.a("sentence_separator", 0);
                if (var2 != null) {
                  mj.a((byte) -118, var2);
                }
                TextHotspotBounds.field_h = null;
            }
            void run() {
                var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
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
                  stackIn_2593_0 = (RuntimeException) (var2_ref);
                  stackIn_2593_1 = new StringBuilder().append("jd.H(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_2594_2 = "null";
                  } else {
                    stackIn_2594_2 = "{...}";
                  }
                  throw ie.wrapClientException((Throwable) ((Object) stackIn_2593_0), ((StringBuilder) (Object) stackIn_2593_1).append(stackIn_2594_2).append(')').toString());
                }
                if (var3 != 0) {
                  var4 = GameAppletShell.field_g;
                  var4++;
                  GameAppletShell.field_g = var4;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    NameSuggestionsPanel(NameSuggestionListener param0) {
        super(0, 0, 0, 0, (WidgetRenderer) null);
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_R = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("jd.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ie.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public static void a(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          if (param0 != 108) {
            field_P = 48;
          }
          field_L = null;
          field_M = null;
          field_Q = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ie.wrapClientException((Throwable) ((Object) var1), "jd.F(" + param0 + ')');
        }
    }

    final static void a(byte param0, int param1) {
        try {
          a.field_c = eb.field_d[param1];
          int var2_int = 55 % ((param0 - 57) / 55);
          TextLineMetrics.field_d = ph.field_f[param1];
          LabeledWidgetContainer.field_J = IntrusiveNodeHashTable.field_c[param1];
        } catch (RuntimeException runtimeException) {
          throw ie.wrapClientException((Throwable) ((Object) runtimeException), "jd.E(" + param0 + ',' + param1 + ')');
        }
    }

    final static void g(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          if (param0 >= -88) {
            return;
          }
          if (SecondaryNodeDequeIterator.field_b <= 10) {
            wk.a(80, 0);
            if (!DrPhlogistonSavesTheEarth.field_D) {
              return;
            }
          }
          wk.a(80, SecondaryNodeDequeIterator.field_b - 10);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ie.wrapClientException((Throwable) ((Object) var1), "jd.B(" + param0 + ')');
        }
    }

    public final void onWidgetActivated(int param0, int param1, boolean param2, InteractiveWidget param3, int param4) {
        int var6_int = 0;
        int var7 = 0;
        InteractiveWidget stackIn_11_0 = null;
        InteractiveWidget stackIn_11_1 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var6_int = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (this.field_J.length <= var6_int))) {
            stackIn_11_0 = this.field_K[var6_int];
            stackIn_11_1 = (InteractiveWidget) (param3);
            if (var7 == 0) {
              if (stackIn_11_0 == stackIn_11_1) {
                this.field_R.onNameSuggestionSelected(this.field_J[var6_int], 0);
              }
              var6_int++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_11_0 = this.field_K[this.field_J.length];
            stackIn_11_1 = (InteractiveWidget) (param3);
          }
          if (stackIn_11_0 == stackIn_11_1) {
            this.field_R.onNameSuggestionsRefreshRequested((byte) -80);
          }
          if (!param2) {
            this.field_J = (String[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_21_0 = var6;
          stackIn_21_1 = new StringBuilder().append("jd.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw ie.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param4).append(')').toString());
        }
    }

    final void drawWidget(int param0, int param1, byte param2, int param3) {
        RuntimeException runtimeException = null;
        BitmapFont var5 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          super.drawWidget(param0, param1, param2, param3);
          if (param1 != 0) {
            return;
          }
          var5 = DualLinkNode.field_i;
          if (this.field_J != null) {
            var5.drawParagraph(ch.field_t, param0 + this.field_o, this.field_m + param3, this.field_w, 20, 16777215, -1, 0, 0, var5.field_S + var5.field_x);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw ie.wrapClientException((Throwable) ((Object) runtimeException), "jd.N(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static boolean a(int param0, int param1) {
        try {
          int var2_int = 0;
          RuntimeException var2 = null;
          Throwable decompiledCaughtException = null;
          IOException var2_ref = null;
          try {
            if (param0 <= LabeledWidgetContainer.field_N.position) {
              return true;
            }
            if (null == uj.field_j) {
              return false;
            }
            try {
              if (param1 != 5929) {
                field_Q = (IndexedSprite[]) null;
              }
              var2_int = uj.field_j.availableBytes((byte) -122);
              if (var2_int > 0) {
                if (var2_int > -LabeledWidgetContainer.field_N.position + param0) {
                  var2_int = -LabeledWidgetContainer.field_N.position + param0;
                }
                uj.field_j.readFully((byte) -14, LabeledWidgetContainer.field_N.payload, LabeledWidgetContainer.field_N.position, var2_int);
                StandardContentDialog.field_rb = la.correctedCurrentTimeMillis(false);
                LabeledWidgetContainer.field_N.position = LabeledWidgetContainer.field_N.position + var2_int;
                if (param0 > LabeledWidgetContainer.field_N.position) {
                  return false;
                }
                LabeledWidgetContainer.field_N.position = 0;
                return true;
              }
              if (var2_int < 0 ||
                !(of.a((byte) -47) <= 30000L)) {
                eg.a((byte) 126);
              }
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (IOException) (Object) decompiledCaughtException;
              eg.a((byte) 126);
            }
            return false;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2 = (RuntimeException) (Object) decompiledCaughtException;
            throw ie.wrapClientException((Throwable) ((Object) var2), "jd.A(" + param0 + ',' + param1 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void setNameSuggestions(int param0, String[] param1) {
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4_int = 0;
        uk var4 = null;
        int var5 = 0;
        int var6 = 0;
        var6 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          this.field_I.clear(255);
          if (null != param1 &&
            0 != param1.length) {
            var3_int = param1.length;
            this.field_J = new String[var3_int];
            var4_int = 0;
            while (var3_int > var4_int) {
              this.field_J[var4_int] = ml.b((byte) 114, (CharSequence) ((Object) param1[var4_int])).replace(' ', ' ');
              var4_int++;
              if (var6 == 0) {
                continue;
              }
              break;
            }
            var4 = new uk(DualLinkNode.field_i, 0, 1);
            this.field_K = new InteractiveWidget[1 + var3_int];
            var5 = 0;
            do {
              if (var5 >= var3_int) {
                this.field_K[var3_int] = new InteractiveWidget(mh.field_e, (WidgetEventListener) (this));
                this.field_K[var3_int].field_l = (WidgetRenderer) ((Object) var4);
                this.field_K[var3_int].setBounds(20 + 16 * (var3_int + 1), 15, 0, 16535, 100);
                this.addChild(this.field_K[var3_int], (byte) 78);
                break;
              }
              this.field_K[var5] = new InteractiveWidget(this.field_J[var5], (WidgetEventListener) (this));
              this.field_K[var5].field_l = (WidgetRenderer) ((Object) var4);
              this.field_K[var5].field_v = lk.field_l;
              this.field_K[var5].setBounds(16 * var5 + 20, 15, 0, 16535, 80);
              this.addChild(this.field_K[var5], (byte) 33);
              var5++;
            } while (var6 == 0);
            if (param0 != 2) {
              this.onWidgetActivated(-109, -92, false, (InteractiveWidget) null, -10);
            }
            return;
          }
          this.field_J = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_26_0 = var3;
          stackIn_26_1 = new StringBuilder().append("jd.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw ie.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(')').toString());
        }
    }

    final boolean handleKey(int param0, char param1, UiWidget param2, int param3) {
        RuntimeException var5 = null;
        boolean stackIn_12_0 = false;
        boolean stackIn_17_0 = false;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, 85)) {
            return true;
          }
          if (param3 < 63) {
            return true;
          }
          if (param0 == 98) {
            stackIn_12_0 = this.focusPreviousChild(param2, 65535);
            return stackIn_12_0;
          }
          if (param0 == 99) {
            stackIn_17_0 = this.focusNextChild(param2, (byte) 121);
            return stackIn_17_0;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_23_0 = var5;
          stackIn_23_1 = new StringBuilder().append("jd.BA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw ie.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_L = new int[8192];
    }
}
