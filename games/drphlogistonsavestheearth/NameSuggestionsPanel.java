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
                var2 = ViewportSizingController.loadClientTextBytes("loginm3", param0 - 7);
                if (var2 != null) {
                  SecondaryNodeDeque.field_a = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -120, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("loginm2", 0);
                if (null != var2) {
                  Base37TextSupport.field_f = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -125, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("loginm1", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 62, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("idlemessage20min", param0 - 7);
                if (null != var2) {
                  EmailFormatValidator.field_u = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -13, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("error_js5crc", param0 - 7);
                if (var2 != null) {
                  IntrusiveDeque.field_e = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 23, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("error_js5io", 0);
                if (null != var2) {
                  MidiPcmStream.field_p = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -107, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("error_js5connect_full", 0);
                if (null != var2) {
                  ArchiveContainerDecoder.field_d = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -105, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("error_js5connect", param0 - 7);
                if (var2 != null) {
                  LoginPacketMethod.field_f = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 47, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("login_gameupdated", 0);
                if (var2 != null) {
                  ValidationStatusIcon.field_K = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -100, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_unable", 0);
                if (var2 != null) {
                  EmailLoginCredentials.field_n = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 73, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_ineligible", param0 ^ 7);
                if (var2 != null) {
                  MusicPatch.field_i = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -97, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("usernameprompt", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -128, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("passwordprompt", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 7, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("andagainprompt", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -116, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("ticketing_read", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -127, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("ticketing_ignore", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -1, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("ticketing_oneunread", 0);
                if (null != var2) {
                  HighscoreDisplayName.field_b = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 16, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("ticketing_xunread", 0);
                if (var2 != null) {
                  ActorParticleTrail.field_i = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -100, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("ticketing_gotowebsite", 0);
                if (var2 != null) {
                  TickMarkSliderPainter.field_b = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -120, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("ticketing_waitingformessages", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -98, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_chat_on", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -23, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_chat_friends", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 110, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_chat_off", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 49, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_chat_lobby", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 3, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_chat_public", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 92, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_chat_ignore", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 31, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_chat_tips", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -125, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_chat_game", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -105, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_chat_private", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -125, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_x_entered_game", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 74, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_x_joined_your_game", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 58, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_x_entered_other_game", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -2, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_x_left_lobby", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 90, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_x_lost_con", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 2, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_x_cannot_join_full", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -107, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_x_cannot_join_inprogress", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -103, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_x_declined_invite", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 66, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_x_withdrew_request", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -21, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_x_removed", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -110, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_x_dropped_out", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -111, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_entered_other_game", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -121, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_game_is_full", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 20, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_game_has_started", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 99, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_you_declined_invite", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -118, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_invite_withdrawn", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 111, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_request_declined", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -105, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_request_withdrawn", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -99, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_all_players_have_left", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -113, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_lobby_name", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 53, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_lobby_rating", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 65, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_lobby_friend_add", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -100, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_lobby_friend_rm", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 80, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_lobby_name_add", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -127, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_lobby_name_rm", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -116, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_lobby_location", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -106, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_gamelist_all_games", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -2, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_gamelist_status", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -102, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_gamelist_owner", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -112, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_gamelist_players", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -119, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_gamelist_avg_rating", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -123, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_gamelist_options", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -107, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_gamelist_elapsed_time", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 45, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_play_rated", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -97, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_create_unrated", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 92, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_options", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 2, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_options_whocanjoin", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -18, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_options_players", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 10, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_options_dontmind", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 59, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_options_allow_spectate", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 37, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_options_ratedgametype", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 13, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("yes", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -101, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("no", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -128, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_invite_players", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 9, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("close", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -127, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("add_x_to_friends", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -109, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("add_x_to_ignore", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -94, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rm_x_from_friends", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 27, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rm_x_from_ignore", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 74, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("send_pm_to_x", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 82, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("send_qc_to_x", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 31, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("send_pm", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -11, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("invite_accept_xs_game", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 55, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("invite_decline_xs_game", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -110, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("join_xs_game", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 56, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("join_request_xs_game", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 51, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("join_withdraw_request_xs_game", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 41, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_gameopt_kick_x_from_this_game", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -102, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_gameopt_withdraw_invite_to_x", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -119, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_gameopt_accept_x_into_game", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 91, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_gameopt_reject_x_from_game", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -121, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_gameopt_invite_x_to_game", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 47, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("report_x_for_abuse", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 79, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unable_to_send_message_password_a", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -101, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unable_to_send_message_password_b", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 9, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_chat_lobby_show_all", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 52, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_chat_lobby_friends_only", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -128, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_chat_lobby_friends", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 18, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_chat_lobby_hide", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -104, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_chat_game_show_all", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 0, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_chat_game_friends_only", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -115, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_chat_game_friends", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -101, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_chat_game_hide", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 70, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_chat_pm_show_all", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 47, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_chat_pm_friends_only", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -24, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_chat_pm_friends", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 78, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mu_chat_invisible_and_silent_mode", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -115, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("you_have_been_removed_from_xs_game", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -20, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("your_rating_is_x", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -5, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("you_are_on_x_server", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -116, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rated_game", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -128, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unrated_game", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -126, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rated_game_tips", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 54, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("searching_for_opponent_singular", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -121, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("searching_for_opponents_plural", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -5, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("find_opponent_singular", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -119, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("find_opponents_plural", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -107, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rated_game_tips_setup_singular", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -100, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rated_game_tips_setup_plural", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 8, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("waiting_to_start_hint", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 46, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("your_game", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -98, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("game_full", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -118, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("join_requests_one", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 88, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("join_requests_many", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 67, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("xs_game", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 124, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("waiting_for_x_to_start_game", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 37, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("game_options_changed", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 67, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("players_x_of_y", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -117, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("message_lobby", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 39, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("quickchat_lobby", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 21, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("message_game", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -104, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("message_team", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -113, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("quickchat_game", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -96, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("kick", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 87, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("inviting_x", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -126, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("x_wants_to_join", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 31, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("accept", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 12, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("reject", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -103, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("invite", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -97, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("status_concluded", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -100, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("status_spectate", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -97, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("status_playing", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 28, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("status_join", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -13, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("status_private", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 85, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("status_full", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -20, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("players_in_game", param0 ^ param0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -13, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("you_are_invited_to_xs_game", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 12, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("asking_to_join_xs_game", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -103, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("who_can_join", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 25, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("you_can_join", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 93, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("you_can_ask_to_join", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -104, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("you_cannot_join_in_progress", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -98, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("you_can_spectate", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 61, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("you_can_not_spectate", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -119, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("spectate_xs_game", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -126, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("hide_players_in_xs_game", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 105, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("show_players_in_xs_game", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -6, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("connecting_to_friend_server_twoline", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -118, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("loading", 0);
                if (var2 != null) {
                  AlienBackgroundArtwork.field_e = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -109, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("offline", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -127, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("multiconst_invite_only", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 90, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("multiconst_clan", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 59, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("multiconst_friends", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 23, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("multiconst_similar_rating", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 36, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("multiconst_open", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -127, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("no_options_available", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -1, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("reportabuse", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -126, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("presstabtochat", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 26, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("pressf10toquickchat", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -105, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("dob_chatdisabled", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 109, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("dob_enterforchat", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -108, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("tab_hidechattemporarily", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 99, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("esc_cancelprivatemessage", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -95, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("esc_cancelthisline", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -116, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("privatequickchat_from_x", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -118, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("privatequickchat_to_x", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -127, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("privatechat_blankarea_explanation", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -96, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("publicchat_unavailable_ratedgame", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -94, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("privatechat_friend_offline", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -112, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("privatechat_friend_notlisted", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -117, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("chatviewscrolledup", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -106, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("thisisrunescapeclan", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 81, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("thisisrunescapeclan_notowner", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -18, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("runescapeclan", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -106, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rated_membersonly", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -4, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_membersonly", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 24, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_1moreratedgame", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -116, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_moreratedgames", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 110, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_needrating", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -111, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_unratedonly", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 67, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_notunlocked", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 24, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_cannotbecombined1", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -110, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_cannotbecombined2", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -116, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_playernotmember", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 43, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_younotmember", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 32, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_playerneedsrating", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -12, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_youneedrating", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -4, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_playerneedsratedgames", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -128, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_youneedratedgames", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -108, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_playerneeds1ratedgame", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -102, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_youneed1ratedgame", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -117, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_playerhasntunlocked", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 127, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_youhaventunlocked", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 73, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_trychanging1", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 47, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_trychanging2", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 15, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_needchanging1", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -110, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_needchanging2", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 54, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_mightchange", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -118, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_playersdontqualify", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -98, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_playersdontqualify_selectgametab", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -121, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_unselectedoptions", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -95, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_pleaseselectoption1", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -127, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_pleaseselectoption2", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 32, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_badnumplayers", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 35, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_inviteplayers_or_trychanging1", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 11, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_inviteplayers_or_trychanging2", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -24, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_novalidcombos", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 15, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameopt_pleasetrychanging", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -121, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("ra_title", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -94, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("ra_mutethisplayer", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 66, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("ra_suggestmute", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -96, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("ra_intro", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 80, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("ra_intro_no_name", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -112, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("ra_explanation", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -105, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rule_pillar_0", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 8, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rule_0_0", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -116, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rule_0_1", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -117, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rule_0_2", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -107, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rule_0_3", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -9, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rule_0_4", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 76, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rule_0_5", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 106, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rule_pillar_1", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 82, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rule_1_0", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -101, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rule_1_1", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -8, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rule_1_2", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 34, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rule_1_3", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 11, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rule_1_4", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -21, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rule_pillar_2", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -6, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rule_2_0", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -115, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rule_2_1", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 30, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rule_2_2", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -15, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("createafreeaccount", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -3, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("cancel", 0);
                if (var2 != null) {
                  EmailValidationError.field_f = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -101, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("pleaselogintoplay", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 63, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("pleaselogin", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -124, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("pleaselogin_member", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -119, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("invaliduserorpass", 0);
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                if (null != var2) {
                  FrameTimer.field_c = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -123, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("pleasetryagain", 0);
                if (null != var2) {
                  ClientSocketSupport.field_b = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -127, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("pleasereenterpass", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -108, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("playfreeversion", 0);
                if (var2 != null) {
                  BufferedRandomAccessFile.field_g = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -115, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("reloadgame", param0 ^ 7);
                if (var2 != null) {
                  ContentTransitionDialog.field_fb = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -125, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("toserverlist", 0);
                if (null != var2) {
                  GameProgressUpdate.field_o = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -106, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("tocustomersupport", param0 - 7);
                if (null != var2) {
                  ClientConnectionPhase.field_d = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 11, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("changedisplayname", 0);
                if (var2 != null) {
                  ClientSocketSupport.field_g = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 34, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("returntohomepage", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -124, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("justplay", 0);
                if (null != var2) {
                  TrackedSoundEffect.field_m = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -10, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("justplay_excl", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -111, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("login", 0);
                if (null != var2) {
                  RankingAndProgressState.field_b = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -109, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("goback", param0 - 7);
                if (var2 != null) {
                  StartupMeshMaterial.field_c = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -121, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("otheroptions", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -103, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("proceed", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -97, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("connectingtoserver", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 58, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("pleasewait", param0 - 7);
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_e = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -17, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("logging_in", 0);
                if (var2 != null) {
                  LevelSession.field_Y = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 93, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("reconnect", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 29, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("backtoerror", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -116, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("pleasecheckinternet", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 78, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("attemptingtoreconnect", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -122, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("connectionlost_reconnecting", param0 ^ 7);
                if (var2 != null) {
                  NodeHashTableIterator.field_c = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -97, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("connectionlost_withreason", 0);
                if (null != var2) {
                  AlphaWidgetContainer.field_J = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -110, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("passwordverificationrequired", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -99, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("invalidpass", 0);
                if (null != var2) {
                  ProgressDialog.field_ib = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -14, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("retry", param0 ^ 7);
                if (null != var2) {
                  DrPhlogistonSavesTheEarth.field_E = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 97, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("back", param0 - 7);
                if (var2 != null) {
                  GameProgressQuery.field_m = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 112, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("exitfullscreenmode", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -118, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("quittowebsite", 0);
                if (null != var2) {
                  ProxyAuthenticationRequiredException.field_d = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -114, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("connectionrestored", 0);
                if (var2 != null) {
                  UsernameLoginCredentials.field_n = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -99, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("warning_ifyouquit", 0);
                if (null != var2) {
                  ProxySocketConnector.field_l = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 113, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("warning_ifyouquitorleavepage", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 49, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("resubscribe_withoutlosing_fs", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 100, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("resubscribe_withoutlosing", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -120, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("customersupport_withoutlosing_fs", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 84, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("customersupport_withoutlosing", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 5, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("js5help_withoutlosing_fs", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 14, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("js5help_withoutlosing", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 7, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("checkinternet_withoutlosing_fs", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -114, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("checkinternet_withoutlosing", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -99, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_intro", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 84, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_sameaccounttip_unnamed", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -101, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("dateofbirthprompt", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 67, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("fetchingcountrylist", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -116, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("countryprompt", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -109, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("countrylisterror", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -17, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("theonlypersonalquestions", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 25, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_submittingdata", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -100, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("check", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 46, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_pleasechooseausername", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 114, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_usernameblurb", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -116, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("checkingavailability", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -110, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("checking", param0 - 7);
                if (var2 != null) {
                  MidiPcmStream.field_T = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -128, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_namealreadytaken", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -122, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_sameaccounttip_named", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -9, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_nosuggestions", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -111, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_alternativelygoback", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -4, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_available", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -96, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_willnowshowtermsandconditions", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -118, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("fetchingterms", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -121, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("termserror", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -102, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_iagree", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 32, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_idisagree", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -107, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_pleasescrolldowntoaccept", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -3, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_linkaddress", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -98, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("openinpopupwindow", 0);
                if (null != var2) {
                  StartupProgressState.field_d = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -113, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create", param0 - 7);
                if (null != var2) {
                  IntrusiveDeque.field_d = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -105, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_pleasechooseapassword", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -108, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_passwordblurb", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -101, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_nevergivepassword", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -6, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("creatingyouraccount", 0);
                if (null != var2) {
                  LevelDefinition.field_d = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 123, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_youmustaccept", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -115, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_passwordsdifferent", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 5, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_success", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 73, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("day", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 104, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("month", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 2, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("year", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -124, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("monthnames,0", param0 - 7);
                if (null != var2) {
                  AccountCredentialValue.field_a[0] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 50, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("monthnames,1", 0);
                if (var2 != null) {
                  AccountCredentialValue.field_a[1] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 14, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("monthnames,2", param0 - 7);
                if (var2 != null) {
                  AccountCredentialValue.field_a[2] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 31, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("monthnames,3", param0 ^ 7);
                if (var2 != null) {
                  AccountCredentialValue.field_a[3] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -113, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("monthnames,4", 0);
                if (var2 != null) {
                  AccountCredentialValue.field_a[4] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 62, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("monthnames,5", 0);
                if (null != var2) {
                  AccountCredentialValue.field_a[5] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -106, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("monthnames,6", 0);
                if (null != var2) {
                  AccountCredentialValue.field_a[6] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 36, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("monthnames,7", 0);
                if (null != var2) {
                  AccountCredentialValue.field_a[7] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 122, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("monthnames,8", 0);
                if (null != var2) {
                  AccountCredentialValue.field_a[8] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 60, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("monthnames,9", 0);
                if (null != var2) {
                  AccountCredentialValue.field_a[9] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -99, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("monthnames,10", 0);
                if (var2 != null) {
                  AccountCredentialValue.field_a[10] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -94, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("monthnames,11", 0);
                if (var2 != null) {
                  AccountCredentialValue.field_a[11] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -14, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_welcome", 0);
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_a = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 13, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_u13_welcome", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -97, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_createanaccount", 0);
                if (null != var2) {
                  QuickChatPhrase.field_v = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -97, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_username", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -103, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_displayname", 0);
                if (null != var2) {
                  SocketConnector.field_h = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -102, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_password", 0);
                if (var2 != null) {
                  IntHashTable.field_a = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 69, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_password_confirm", 0);
                if (null != var2) {
                  SoundCache.field_a = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -111, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_email", 0);
                if (var2 != null) {
                  BufferedRandomAccessFile.field_c = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -21, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_email_confirm", 0);
                if (null != var2) {
                  IsaacRandom.field_a = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 32, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_age", 0);
                if (null != var2) {
                  MusicPatchEnvelope.field_c = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 75, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_u13_email", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 122, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_u13_email_confirm", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -121, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_dob", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -99, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_country", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -117, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_alternatives_header", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 63, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_alternatives_select", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -6, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_suggestions", param0 - 7);
                if (null != var2) {
                  StatefulWidgetStyle.field_t = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -98, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_more_suggestions", 0);
                if (null != var2) {
                  LevelArchiveSupport.field_e = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -96, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_select_alternative", param0 ^ 7);
                if (var2 != null) {
                  UsernameLoginCredentials.field_l = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 104, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_optin_news", 0);
                if (null != var2) {
                  GameAppletShell.field_d = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -99, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_agreeterms", param0 ^ 7);
                if (var2 != null) {
                  TextHotspotBounds.field_p = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 0, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_u13terms", param0 - 7);
                if (null != var2) {
                  DeferredGamePacket.field_l = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -23, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("login_username_email", 0);
                if (var2 != null) {
                  IndexedSpriteFrameLoader.field_b = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 19, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("login_username", param0 ^ 7);
                if (null != var2) {
                  NineSliceFrame.field_b = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 117, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("login_email", param0 ^ 7);
                if (null != var2) {
                  RankingAndProgressState.field_c = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -22, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("login_username_tooltip", param0 - 7);
                if (var2 != null) {
                  LevelActor.field_x = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 76, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("login_password_tooltip", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -122, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("login_login_tooltip", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -100, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("login_create_tooltip", 0);
                if (var2 != null) {
                  QuickChatPhrase.field_w = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -109, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("login_justplay_tooltip", 0);
                if (var2 != null) {
                  AccountRegistrationPanel.field_X = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -109, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("login_back_tooltip", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -120, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("login_no_displayname", 0);
                if (null != var2) {
                  ValidationIndicatorPainter.field_c = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -5, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_username_tooltip", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -99, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_username_hint", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -109, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_displayname_tooltip", 0);
                if (var2 != null) {
                  ProgressPacketAndFixedPointSupport.field_c = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -97, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_displayname_hint", 0);
                if (var2 != null) {
                  TextValidationStatus.field_b = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 62, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_password_tooltip", 0);
                if (null != var2) {
                  MembershipTextResources.field_b = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 119, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_password_hint", 0);
                if (var2 != null) {
                  ClientPreferencesSupport.field_d = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -118, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_password_confirm_tooltip", 0);
                if (null != var2) {
                  StatefulWidgetStyle.field_u = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -128, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_email_tooltip", 0);
                if (var2 != null) {
                  TickMarkSliderPainter.field_i = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -109, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_email_confirm_tooltip", 0);
                if (null != var2) {
                  PasswordValidator.field_r = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 12, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_age_tooltip", param0 ^ 7);
                if (var2 != null) {
                  ValidationStatusWidget.field_K = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -111, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_optin_news_tooltip", param0 ^ 7);
                if (null != var2) {
                  DebouncedFieldValidator.field_g = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -123, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_u13_email_tooltip", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 34, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_u13_email_confirm_tooltip", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -96, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_dob_tooltip", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 122, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_country_tooltip", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 10, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_optin_tooltip", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -109, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_continue", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 72, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_username_unavailable", 0);
                if (var2 != null) {
                  FullscreenFocusCanvas.field_g = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -110, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_username_available", param0 ^ 7);
                if (var2 != null) {
                  TextHotspotBounds.field_r = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 113, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_alert_namelength", 0);
                if (var2 != null) {
                  Cp1252TextSupport.field_b = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 74, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_alert_namechars", 0);
                if (var2 != null) {
                  GameMenuLayout.field_g = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 70, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_alert_nameleadingspace", 0);
                if (null != var2) {
                  IntrusiveDeque.field_a = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 90, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_alert_doublespace", 0);
                if (var2 != null) {
                  DraggableWidgetContainer.field_R = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -110, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_alert_passchars", 0);
                if (null != var2) {
                  PasswordValidator.field_p = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -120, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_alert_passrepeated", 0);
                if (var2 != null) {
                  PunctuationKeyMappings.field_b = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 15, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_alert_passlength", 0);
                if (var2 != null) {
                  WhirlpoolHasher.field_e = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -96, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_alert_passcontainsname", param0 ^ 7);
                if (var2 != null) {
                  WhirlpoolHasher.field_c = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 68, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_alert_passcontainsemail", 0);
                if (null != var2) {
                  StrongCacheEntry.field_E = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -127, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_alert_passcontainsname_partial", 0);
                if (null != var2) {
                  UiWidget.field_x = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -122, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_alert_checkname", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 72, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_alert_invalidemail", 0);
                if (null != var2) {
                  Base37TextSupport.field_d = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 115, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_alert_email_unavailable", param0 ^ 7);
                if (var2 != null) {
                  ArchiveContainerDecoder.field_c = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 78, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_alert_invaliddate", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -7, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_alert_invalidage", 0);
                if (var2 != null) {
                  ContentTransitionDialog.field_kb = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -116, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_alert_yearrange", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 41, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_alert_mismatch", 0);
                if (var2 != null) {
                  RegistrationAgreementPane.field_N = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 19, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_passwordvalid", 0);
                if (null != var2) {
                  FullscreenStatusDialog.field_jb = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 32, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_emailvalid", 0);
                if (null != var2) {
                  DisplayMode.field_e = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -121, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("create_account_success", 0);
                if (var2 != null) {
                  SecondaryNodeDequeIterator.field_c = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -124, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("invalid_name", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 57, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("cannot_add_yourself", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 125, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unable_to_add_friend", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -118, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unable_to_add_ignore", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 110, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unable_to_delete_friend", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 118, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unable_to_delete_ignore", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -98, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("friendlistfull", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 104, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("friendlistdupe", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 110, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("friendnotfound", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -117, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("ignorelistfull", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -127, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("ignorelistdupe", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -13, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("ignorenotfound", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -14, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("removeignorefirst", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -22, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("removefriendfirst", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 95, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("enterfriend_add", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -96, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("enterfriend_del", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 103, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("enterignore_add", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -105, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("enterignore_del", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -124, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("text_removed_from_game", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -95, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("text_lobby_pleaselogin_free", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -105, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("opengl", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -95, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("sse", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 111, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("purejava", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 70, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("waitingfor_graphics", 0);
                if (null != var2) {
                  LevelImpactEffect.field_o = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 5, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("waitingfor_models", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -110, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("waitingfor_fonts", 0);
                if (null != var2) {
                  ByteStorage.field_d = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -94, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("waitingfor_soundeffects", 0);
                if (var2 != null) {
                  AccountAndArchiveServices.field_h = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 28, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("waitingfor_music", 0);
                if (var2 != null) {
                  AccountCreationResultPanel.field_Fb = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 119, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("waitingfor_instruments", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -96, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("waitingfor_levels", param0 ^ 7);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_s = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -110, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("waitingfor_extradata", 0);
                if (null != var2) {
                  FullscreenNoticeType.field_b = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 98, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("waitingfor_languages", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 26, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("waitingfor_textures", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 1, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("waitingfor_animations", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -115, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("loading_graphics", 0);
                if (var2 != null) {
                  QuickChatParameterType.field_b = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -105, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("loading_models", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -122, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("loading_fonts", 0);
                if (var2 != null) {
                  IndexedSpriteFrameLoader.field_a = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -109, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("loading_soundeffects", 0);
                if (var2 != null) {
                  MusicPatch.field_o = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 1, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("loading_music", 0);
                if (var2 != null) {
                  GouraudRasterizer.field_a = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 109, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("loading_instruments", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -112, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("loading_levels", 0);
                if (null != var2) {
                  CursorBackedSecondaryDeque.field_e = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 111, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("loading_extradata", param0 - 7);
                if (null != var2) {
                  PcmOutputWorker.field_a = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 122, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("loading_languages", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 11, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("loading_textures", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -127, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("loading_animations", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -101, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unpacking_graphics", 0);
                if (null != var2) {
                  RichTextWidget.field_O = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -125, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unpacking_models", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -124, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unpacking_soundeffects", 0);
                if (var2 != null) {
                  GameClientShell.field_s = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 62, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unpacking_music", 0);
                if (var2 != null) {
                  QuickChatPhrase.field_x = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -106, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unpacking_levels", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -121, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unpacking_languages", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -109, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unpacking_animations", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -123, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unpacking_toolkit", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 92, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("instructions", 0);
                if (var2 != null) {
                  FullscreenFocusCanvas.field_d = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -106, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("tutorial", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 32, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("playtutorial", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 116, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("sound_colon", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -95, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("music_colon", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -110, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("fullscreen", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -101, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("screensize", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -122, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("highscores", param0 - 7);
                if (var2 != null) {
                  HighscoreSubmissionRequest.field_p = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 68, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rankings", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -96, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("achievements", param0 ^ 7);
                if (null != var2) {
                  DraggableWidgetContainer.field_W = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -23, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("achievementsthisgame", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -128, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("achievementsthissession", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -116, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("watchintroduction", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -105, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("quit", 0);
                if (var2 != null) {
                  DequeCursor.field_k = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 72, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("login_createaccount", param0 - 7);
                if (var2 != null) {
                  AccountCreationResultPanel.field_Db = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -103, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("tohighscores", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 109, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("returntomainmenu", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -103, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("returntopausemenu", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 34, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("returntooptionsmenu_notpaused", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 19, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mainmenu", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -96, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("pausemenu", 0);
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -119, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("optionsmenu_notpaused", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -105, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("menu", 0);
                if (var2 != null) {
                  ButtonSpriteResources.field_c = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 6, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("selectlevel", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 1, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("nextlevel", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 26, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("startgame", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -103, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("newgame", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 47, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("resumegame", 0);
                if (var2 != null) {
                  DrPhlogistonSavesTheEarth.field_L = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -121, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("resumetutorial", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 105, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("skip", 0);
                if (var2 != null) {
                  DualLinkNode.field_q = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 111, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("skiptutorial", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 114, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("skipending", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 86, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("restartlevel", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -118, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("endtest", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 17, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("endgame", 0);
                if (var2 != null) {
                  StripedProgressWidget.field_L = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -115, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("endtutorial", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 12, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("ok", 0);
                if (var2 != null) {
                  DebouncedFieldValidator.field_b = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -116, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("on", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -117, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("off", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -108, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("previous", 0);
                if (var2 != null) {
                  RichTextLayout.field_n = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 114, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("prev", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 40, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("next", 0);
                if (var2 != null) {
                  LoginPacketMethod.field_g = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 84, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("graphics_colon", 0);
                if (var2 != null) {
                  GameplayHudResources.field_b = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 71, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("hotseatmultiplayer", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -112, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("entermultiplayerlobby", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 51, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("singleplayergame", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 49, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("returntogame", 0);
                if (var2 != null) {
                  KeyboardInput.field_b = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -122, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("endgameresign", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -96, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("offerdraw", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 102, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("canceldraw", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 91, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("acceptdraw", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 90, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("resign", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -101, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("returntolobby", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 40, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("cont", param0 ^ 7);
                if (null != var2) {
                  DialogTransitionPhase.field_a = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 39, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("continue_spectating", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 126, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("messages", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 38, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("graphics_fastest", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 24, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("graphics_medium", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 118, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("graphics_best", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 113, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("graphics_directx", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 59, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("graphics_opengl", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -14, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("graphics_java", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 97, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("graphics_quality_high", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -101, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("graphics_quality_low", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 70, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("graphics_mode", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -10, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("graphics_quality", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 2, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mode", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -125, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("quality", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 102, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("keys", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -122, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("objective", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 50, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("currentobjective", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 40, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("pressescforpausemenu", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 117, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("pressescforpausemenuortoskiptutorial", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 55, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("pressescforoptionsmenu_doesntpause", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 34, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("pressescforoptionsmenu_doesntpause_short", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -12, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("powerups", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -125, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("latestlevel_suffix", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 56, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unreachedlevel_name", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -123, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unreachedlevel_cannotplayreason", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -98, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unreachedlevel_cannotplayreason_shorter", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -119, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unreachedworld_cannotplayreason", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 14, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("memberslevel_name", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 51, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("memberslevel_cannotplayreason", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -15, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("membersworld_cannotplayreason", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -109, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unreachedlevel_createtip", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 30, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unreachedlevel_createtip_line1", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 27, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unreachedlevel_createtip_line2", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 35, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("unreachedlevel_logintip", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 83, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("memberslevel_logintip", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 33, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("displayname_none", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 56, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("levelxofy1", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -123, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("levelxofy2", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 124, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("levelxofy", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -104, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("ingame_level", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -15, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mouseoveranicon", 0);
                if (var2 != null) {
                  NodeHashTableIterator.field_j = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -12, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("notyetachieved", 0);
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_q = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -94, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("achieved", 0);
                if (var2 != null) {
                  EmailAvailabilityQuery.field_d = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -118, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("orbpoints", param0 ^ 7);
                if (null != var2) {
                  RankingAndProgressState.field_f = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 6, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("orbcoins", 0);
                if (var2 != null) {
                  ProgressPacketAndFixedPointSupport.field_d = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -17, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("orbpoints_colon", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 88, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("orbcoins_colon", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 39, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("achieved_colon_description", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 67, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("secretachievement", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -100, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("no_highscores", 0);
                if (null != var2) {
                  EmailAddressValidator.field_g = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 31, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("hs_name", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -109, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("hs_level", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -99, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("hs_fromlevel", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 1, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("hs_tolevel", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -95, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("hs_score", 0);
                if (var2 != null) {
                  BufferedRandomAccessFile.field_i = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 91, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("hs_end", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 10, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("ingame_score", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 45, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("score_colon", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -127, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_leavegame", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -103, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_offerrematch", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 38, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_offerrematch_unrated", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -4, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_acceptrematch", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 122, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_acceptrematch_unrated", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 30, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_cancelrematch", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -108, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_cancelrematch_unrated", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -101, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_rematchnewgame", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 24, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_rematchnewgame_unrated", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 119, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_x_wantstodraw", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -124, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_x_offersrematch", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -98, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_x_offersrematch_unrated", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -22, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_youofferrematch", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -110, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_youofferrematch_unrated", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -116, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_youofferdraw", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -123, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_youresigned", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -125, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_youresigned_rematch", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 115, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_x_hasresignedandleft", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 98, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_x_hasresigned_rematch", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 87, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_x_hasresigned", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -113, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_x_hasleft", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 104, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_x_haswon", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -97, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_youhavewon", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -96, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_gamedrawn", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 54, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_timeremaining", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 51, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_x_turn", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 64, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_yourturn", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -119, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("gameover", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -102, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_hidechat", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -98, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_showchat_nounread", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 64, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_showchat_unread1", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -121, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mp_showchat_unread2", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 19, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("click_to_quickchat", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -96, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("autorespond", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -110, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("quickchat_help", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 125, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("quickchat_help_title", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 6, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("quickchat_shortcut_help,0", 0);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_e[0] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -123, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("quickchat_shortcut_help,1", 0);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_e[1] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 107, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("quickchat_shortcut_help,2", 0);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_e[2] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -122, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("quickchat_shortcut_help,3", 0);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_e[3] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -7, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("quickchat_shortcut_help,4", 0);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_e[4] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -24, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("quickchat_shortcut_help,5", 0);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_e[5] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -7, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("quickchat_shortcut_keys,0", 0);
                if (null != var2) {
                  ViewportSizingController.field_r[0] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 127, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("quickchat_shortcut_keys,1", 0);
                if (null != var2) {
                  ViewportSizingController.field_r[1] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -108, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("quickchat_shortcut_keys,2", 0);
                if (var2 != null) {
                  ViewportSizingController.field_r[2] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 62, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("quickchat_shortcut_keys,3", 0);
                if (null != var2) {
                  ViewportSizingController.field_r[3] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 72, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("quickchat_shortcut_keys,4", 0);
                if (var2 != null) {
                  ViewportSizingController.field_r[4] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 85, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("quickchat_shortcut_keys,5", 0);
                if (null != var2) {
                  ViewportSizingController.field_r[5] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -122, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("keychar_the_character_under_questionmark", 0);
                if (null != var2) {
                  GameLoginPacketSupport.decodeCp1252Byte(63, var2[0]);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rating_noratings", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -19, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rating_rating", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -119, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rating_played", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -114, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rating_won", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -114, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rating_lost", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 11, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rating_drawn", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -103, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("benefits_fullscreen", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 67, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("benefits_noadverts", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 91, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("benefits_price", 0);
                if (null != var2) {
                  PunctuationKeyMappings.field_d = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -109, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("members_expansion_benefits,0", 0);
                if (var2 != null) {
                  GameResourceArchive.field_b[0] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -116, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("members_expansion_benefits,1", 0);
                if (null != var2) {
                  GameResourceArchive.field_b[1] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -107, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("members_expansion_benefits,2", 0);
                if (null != var2) {
                  GameResourceArchive.field_b[2] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 111, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("members_expansion_price_top", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 84, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("members_expansion_price_bottom", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -97, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("reconnect_lost_seq,0", param0 ^ 7);
                if (null != var2) {
                  ClientPreferencesSupport.field_e[0] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 115, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("reconnect_lost_seq,1", param0 - 7);
                if (null != var2) {
                  ClientPreferencesSupport.field_e[1] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -119, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("reconnect_lost_seq,2", param0 ^ 7);
                if (var2 != null) {
                  ClientPreferencesSupport.field_e[2] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -127, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("reconnect_lost_seq,3", 0);
                if (var2 != null) {
                  ClientPreferencesSupport.field_e[3] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 78, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("reconnect_lost", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -105, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("reconnect_restored", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 86, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("reconnect_please_check", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 49, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("reconnect_wait", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -100, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("reconnect_retry", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -128, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("reconnect_resume", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -103, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("reconnect_or", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 5, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("reconnect_exitfs", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 27, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("reconnect_exitfs_quit", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 18, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("reconnect_quit", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 85, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("reconnect_check_fs", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 1, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("reconnect_check_nonfs", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -19, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("fs_accept_beforeaccept", 0);
                if (var2 != null) {
                  AwtRasterBuffer.field_d = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -116, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("fs_button_accept", 0);
                if (null != var2) {
                  DeferredGamePacket.field_h = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 71, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("fs_accept_afteraccept", 0);
                if (var2 != null) {
                  TitleScreenResources.field_d = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 59, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("fs_button_cancel", 0);
                if (null != var2) {
                  GuestPlayConfirmationForm.field_K = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 25, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("fs_accept_aftercancel", 0);
                if (var2 != null) {
                  GameClientShell.field_B = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -111, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("fs_accept_countdown_sing", 0);
                if (null != var2) {
                  LevelDefinition.field_b = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 86, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("fs_accept_countdown_pl", param0 - 7);
                if (var2 != null) {
                  AlphaWidgetContainer.field_I = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -102, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("fs_nonmember", 0);
                if (var2 != null) {
                  ProgressQuery.field_j = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -125, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("fs_button_close", 0);
                if (var2 != null) {
                  TextFieldValidator.field_h = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 11, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("fs_button_members", 0);
                if (var2 != null) {
                  RichTextWidget.field_N = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -107, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("fs_unavailable", 0);
                if (var2 != null) {
                  RankingAndProgressState.field_h = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -122, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("fs_unavailable_try_signed_applet", 0);
                if (var2 != null) {
                  ConnectionTimingSupport.field_u = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 66, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("fs_focus", 0);
                if (null != var2) {
                  RichTextLayout.field_f = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 5, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("fs_focus_or_resolution", 0);
                if (null != var2) {
                  TextFieldValidator.field_j = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 107, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("fs_timeout", 0);
                if (null != var2) {
                  CachedArchiveSource.field_z = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -117, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("fs_button_tryagain", 0);
                if (var2 != null) {
                  ActorParticleTrail.field_h = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 61, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("graphics_ui_fs_countdown", param0 - 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 123, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mb_caption_title", 0);
                if (null != var2) {
                  StartupMeshMaterial.field_b = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 0, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mb_including_gamename", param0 ^ 7);
                if (null != var2) {
                  PendingIndexedRequest.field_i = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -116, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mb_full_access_1", param0 - 7);
                if (null != var2) {
                  MutableModelMesh.field_g = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -105, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mb_full_access_2", 0);
                if (var2 != null) {
                  RasterStateSnapshot.field_p = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -113, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mb_achievement_count_1", 0);
                if (var2 != null) {
                  NineSliceFrame.field_a = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -118, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mb_achievement_count_2", 0);
                if (var2 != null) {
                  IsaacRandom.field_g = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 52, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mb_exclusive_1", 0);
                if (null != var2) {
                  PendingReflectionCheck.field_k = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -124, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mb_exclusive_2", 0);
                if (var2 != null) {
                  AppletAccess.field_c = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -12, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("me_extra_benefits", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -105, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("hs_friend_tip", param0 - 7);
                if (var2 != null) {
                  TextLineMetrics.field_h = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 109, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("hs_friend_tip_multi", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -97, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("hs_mode_name,0", 0);
                if (null != var2) {
                  EmailFormatValidator.field_r[0] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -7, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("hs_mode_name,1", 0);
                if (var2 != null) {
                  EmailFormatValidator.field_r[1] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -101, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("hs_mode_name,2", param0 - 7);
                if (var2 != null) {
                  EmailFormatValidator.field_r[2] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 18, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rating_mode_name,0", 0);
                if (var2 != null) {
                  GameProgressUpdate.field_i[0] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -115, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rating_mode_name,1", 0);
                if (var2 != null) {
                  GameProgressUpdate.field_i[1] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 9, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rating_mode_long_name,0", 0);
                if (var2 != null) {
                  ClientConnectionPhase.field_e[0] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -21, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("rating_mode_long_name,1", 0);
                if (var2 != null) {
                  ClientConnectionPhase.field_e[1] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 28, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("graphics_config_fixed_size", param0 ^ 7);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 96, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("graphics_config_resizable", param0 ^ 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -127, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("graphics_config_fullscreen", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -108, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("graphics_config_done", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 10, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("graphics_config_apply", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -115, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("graphics_config_title", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -126, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("graphics_config_instruction", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -125, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("graphics_config_need_memory", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 99, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("pleasewait_dotdotdot", 0);
                if (var2 != null) {
                  MarkerSliderWidget.field_J = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -3, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("serviceunavailable", 0);
                if (null != var2) {
                  EmailLoginCredentials.field_o = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 43, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("createtouse", 0);
                if (var2 != null) {
                  ClientException.field_f = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 44, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("achievementsoffline", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 110, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("warning", param0 - 7);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 123, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("DEFAULT_PLAYER_NAME", 0);
                if (null != var2) {
                  LoginCredentials.field_e = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 76, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin1", 0);
                if (null != var2) {
                  BalancedTextWrapper.field_c = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -101, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin2,1", 0);
                if (null != var2) {
                  ProgressDialog.field_nb[1] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -101, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin2,2", param0 - 7);
                if (null != var2) {
                  ProgressDialog.field_nb[2] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 2, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin2,3", 0);
                if (null != var2) {
                  ProgressDialog.field_nb[3] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -106, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin2,4", 0);
                if (var2 != null) {
                  ProgressDialog.field_nb[4] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 49, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin2,5", 0);
                if (null != var2) {
                  ProgressDialog.field_nb[5] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 126, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin2,6", 0);
                if (null != var2) {
                  ProgressDialog.field_nb[6] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -118, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin2,7", param0 - 7);
                if (var2 != null) {
                  ProgressDialog.field_nb[7] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -102, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin3,1", param0 ^ 7);
                if (null != var2) {
                  GameSoundArchive.field_a[1] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -125, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin3,2", param0 ^ 7);
                if (null != var2) {
                  GameSoundArchive.field_a[2] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -105, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin3,3", 0);
                if (null != var2) {
                  GameSoundArchive.field_a[3] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -120, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin3,4", 0);
                if (var2 != null) {
                  GameSoundArchive.field_a[4] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -94, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin3,5", param0 - 7);
                if (var2 != null) {
                  GameSoundArchive.field_a[5] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -20, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin3,6", param0 - 7);
                if (null != var2) {
                  GameSoundArchive.field_a[6] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 31, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin3,7", 0);
                if (var2 != null) {
                  GameSoundArchive.field_a[7] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 124, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("discard", 0);
                if (var2 != null) {
                  RegistrationAgreementPane.field_P = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 28, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin4,1", 0);
                if (null != var2) {
                  CommonInterfaceResources.field_d[1] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -113, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin4,2", 0);
                if (null != var2) {
                  CommonInterfaceResources.field_d[2] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -108, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin4,3", 0);
                if (null != var2) {
                  CommonInterfaceResources.field_d[3] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 35, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin4,4", 0);
                if (var2 != null) {
                  CommonInterfaceResources.field_d[4] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 77, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin4,5", 0);
            }
            void loadLoginPromptsAndSubscriptionText() throws java.lang.RuntimeException {
                if (null != var2) {
                  CommonInterfaceResources.field_d[5] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -118, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin4,6", 0);
                if (var2 != null) {
                  CommonInterfaceResources.field_d[6] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -112, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin4,7", 0);
                if (null != var2) {
                  CommonInterfaceResources.field_d[7] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 118, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin_notloggedin", 0);
                if (null != var2) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) 8, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin_alternate,1", 0);
                if (null != var2) {
                  AppletSessionSupport.field_c[1] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -97, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin_alternate,2", 0);
                if (null != var2) {
                  AppletSessionSupport.field_c[2] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -114, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin_alternate,3", 0);
                if (var2 != null) {
                  AppletSessionSupport.field_c[3] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -101, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin_alternate,4", 0);
                if (var2 != null) {
                  AppletSessionSupport.field_c[4] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -120, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin_alternate,5", 0);
                if (null != var2) {
                  AppletSessionSupport.field_c[5] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 10, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin_alternate,6", 0);
                if (var2 != null) {
                  AppletSessionSupport.field_c[6] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -119, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("mustlogin_alternate,7", 0);
                if (var2 != null) {
                  AppletSessionSupport.field_c[7] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -110, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("subscription_cost_monthly,0", 0);
                if (null != var2) {
                  ProxySocketConnector.field_p[0] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -112, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("subscription_cost_monthly,1", 0);
                if (null != var2) {
                  ProxySocketConnector.field_p[1] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -94, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("subscription_cost_monthly,2", 0);
                if (var2 != null) {
                  ProxySocketConnector.field_p[2] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 36, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("subscription_cost_monthly,3", 0);
                if (null != var2) {
                  ProxySocketConnector.field_p[3] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -115, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("subscription_cost_monthly,4", param0 ^ 7);
                if (var2 != null) {
                  ProxySocketConnector.field_p[4] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -114, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("subscription_cost_monthly,5", 0);
                if (null != var2) {
                  ProxySocketConnector.field_p[5] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 111, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("subscription_cost_monthly,6", 0);
                if (var2 != null) {
                  ProxySocketConnector.field_p[6] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -103, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("subscription_cost_monthly,7", 0);
                if (var2 != null) {
                  ProxySocketConnector.field_p[7] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -94, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("subscription_cost_monthly,8", param0 - 7);
                if (var2 != null) {
                  ProxySocketConnector.field_p[8] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -19, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("subscription_cost_monthly,9", param0 - 7);
                if (null != var2) {
                  ProxySocketConnector.field_p[9] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 48, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("subscription_cost_monthly,10", 0);
                if (var2 != null) {
                  ProxySocketConnector.field_p[10] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 74, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("subscription_cost_monthly,11", param0 ^ 7);
                if (var2 != null) {
                  ProxySocketConnector.field_p[11] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) -104, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("subscription_cost_monthly,12", 0);
                if (var2 != null) {
                  ProxySocketConnector.field_p[12] = BeveledTextFieldPainter.decodeCp1252Bytes((byte) 63, var2);
                }
                var2 = ViewportSizingController.loadClientTextBytes("sentence_separator", 0);
                if (var2 != null) {
                  BeveledTextFieldPainter.decodeCp1252Bytes((byte) -118, var2);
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
                  throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_2593_0), ((StringBuilder) (Object) stackIn_2593_1).append(stackIn_2594_2).append(')').toString());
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
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public static void clearAppWidgetReferences(byte param0) {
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
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var1), "jd.F(" + param0 + ')');
        }
    }

    final static void selectStartupLoadingMessages(byte param0, int param1) {
        try {
          AccountCredentialValue.field_c = AccountLoginSupport.field_d[param1];
          int var2_int = 55 % ((param0 - 57) / 55);
          TextLineMetrics.field_d = TitleScreenResources.field_f[param1];
          LabeledWidgetContainer.field_J = IntrusiveNodeHashTable.field_c[param1];
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "jd.E(" + param0 + ',' + param1 + ')');
        }
    }

    final static void decreaseMusicVolume(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          if (param0 >= -88) {
            return;
          }
          if (SecondaryNodeDequeIterator.field_b <= 10) {
            DeferredGamePacket.setMusicVolume(80, 0);
            if (!DrPhlogistonSavesTheEarth.field_D) {
              return;
            }
          }
          DeferredGamePacket.setMusicVolume(80, SecondaryNodeDequeIterator.field_b - 10);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var1), "jd.B(" + param0 + ')');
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
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param4).append(')').toString());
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
            var5.drawParagraph(StatefulWidgetStyle.field_t, param0 + this.field_o, this.field_m + param3, this.field_w, 20, 16777215, -1, 0, 0, var5.field_S + var5.field_x);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "jd.N(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static boolean pollIncomingBytes(int param0, int param1) {
        try {
          int var2_int = 0;
          RuntimeException var2 = null;
          Throwable decompiledCaughtException = null;
          IOException var2_ref = null;
          try {
            if (param0 <= LabeledWidgetContainer.field_N.position) {
              return true;
            }
            if (null == PendingPayloadRequest.field_j) {
              return false;
            }
            try {
              if (param1 != 5929) {
                field_Q = (IndexedSprite[]) null;
              }
              var2_int = PendingPayloadRequest.field_j.availableBytes((byte) -122);
              if (var2_int > 0) {
                if (var2_int > -LabeledWidgetContainer.field_N.position + param0) {
                  var2_int = -LabeledWidgetContainer.field_N.position + param0;
                }
                PendingPayloadRequest.field_j.readFully((byte) -14, LabeledWidgetContainer.field_N.payload, LabeledWidgetContainer.field_N.position, var2_int);
                StandardContentDialog.field_rb = InterfaceThemeAndRosterSupport.correctedCurrentTimeMillis(false);
                LabeledWidgetContainer.field_N.position = LabeledWidgetContainer.field_N.position + var2_int;
                if (param0 > LabeledWidgetContainer.field_N.position) {
                  return false;
                }
                LabeledWidgetContainer.field_N.position = 0;
                return true;
              }
              if (var2_int < 0 ||
                !(ConnectionTimingSupport.getConnectionIdleMillis((byte) -47) <= 30000L)) {
                ClientSocketSupport.closeClientSocket((byte) 126);
              }
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (IOException) (Object) decompiledCaughtException;
              ClientSocketSupport.closeClientSocket((byte) 126);
            }
            return false;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2 = (RuntimeException) (Object) decompiledCaughtException;
            throw TextButtonPainter.wrapClientException((Throwable) ((Object) var2), "jd.A(" + param0 + ',' + param1 + ')');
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
        HyperlinkPainter var4 = null;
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
              this.field_J[var4_int] = TrackedSoundEffect.formatCanonicalDisplayName((byte) 114, (CharSequence) ((Object) param1[var4_int])).replace(' ', ' ');
              var4_int++;
              if (var6 == 0) {
                continue;
              }
              break;
            }
            var4 = new HyperlinkPainter(DualLinkNode.field_i, 0, 1);
            this.field_K = new InteractiveWidget[1 + var3_int];
            var5 = 0;
            do {
              if (var5 >= var3_int) {
                this.field_K[var3_int] = new InteractiveWidget(LevelArchiveSupport.field_e, (WidgetEventListener) (this));
                this.field_K[var3_int].field_l = (WidgetRenderer) ((Object) var4);
                this.field_K[var3_int].setBounds(20 + 16 * (var3_int + 1), 15, 0, 16535, 100);
                this.addChild(this.field_K[var3_int], (byte) 78);
                break;
              }
              this.field_K[var5] = new InteractiveWidget(this.field_J[var5], (WidgetEventListener) (this));
              this.field_K[var5].field_l = (WidgetRenderer) ((Object) var4);
              this.field_K[var5].field_v = UsernameLoginCredentials.field_l;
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
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(')').toString());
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
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_L = new int[8192];
    }
}
