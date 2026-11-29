/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LocalizedClientText {
    static int[] field_e;
    static Sprite field_d;
    static int[] field_a;
    static int field_f;
    static Sprite field_b;
    static int field_c;
    static int[][] field_g;

    public static void clearStaticReferences(int param0) {
        try {
          field_g = (int[][]) null;
          int var1_int = -32 % ((17 - param0) / 56);
          field_b = null;
          field_d = null;
          field_e = null;
          field_a = null;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "oj.B(" + param0 + ')');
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
                HighscoreSubmission.field_r = param1;
                var2 = MusicPatchNode.readLocalizedGameTextBytes("loginm3", false);
                if (var2 != null) {
                  AccountAndRankingSupport.field_d = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("loginm2", false);
                if (var2 != null) {
                  FullscreenStatusDialog.field_ib = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("loginm1", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("idlemessage20min", false);
                if (null != var2) {
                  TowerSoundAndEffectState.field_a = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("error_js5crc", false);
                if (null != var2) {
                  Bzip2State.field_y = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("error_js5io", false);
                if (var2 != null) {
                  RadialSelectorWidget.field_R = StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("error_js5connect_full", false);
                if (var2 != null) {
                  EmailValidationError.field_b = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("error_js5connect", false);
                if (var2 != null) {
                  LevelResultSubmission.field_r = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("login_gameupdated", false);
                if (null != var2) {
                  AccountInputValue.field_d = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_unable", false);
                if (var2 != null) {
                  StatefulWidgetStyle.field_u = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_ineligible", false);
                if (null != var2) {
                  IsaacPacketBuffer.field_u = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("usernameprompt", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("passwordprompt", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("andagainprompt", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("ticketing_read", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("ticketing_ignore", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("ticketing_oneunread", false);
                if (null != var2) {
                  ButtonSpriteRenderer.field_A = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("ticketing_xunread", false);
                if (var2 != null) {
                  ReflectionCheckRequest.field_r = StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("ticketing_gotowebsite", false);
                if (var2 != null) {
                  NanoFrameTimer.field_j = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("ticketing_waitingformessages", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_chat_on", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_chat_friends", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_chat_off", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_chat_lobby", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_chat_public", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_chat_ignore", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_chat_tips", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_chat_game", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_chat_private", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_x_entered_game", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_x_joined_your_game", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_x_entered_other_game", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_x_left_lobby", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_x_lost_con", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_x_cannot_join_full", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_x_cannot_join_inprogress", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_x_declined_invite", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_x_withdrew_request", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_x_removed", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_x_dropped_out", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_entered_other_game", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_game_is_full", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_game_has_started", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_you_declined_invite", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_invite_withdrawn", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_request_declined", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_request_withdrawn", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_all_players_have_left", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_lobby_name", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_lobby_rating", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_lobby_friend_add", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_lobby_friend_rm", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_lobby_name_add", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_lobby_name_rm", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_lobby_location", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_gamelist_all_games", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_gamelist_status", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_gamelist_owner", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_gamelist_players", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_gamelist_avg_rating", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_gamelist_options", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_gamelist_elapsed_time", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_play_rated", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_create_unrated", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_options", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_options_whocanjoin", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_options_players", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_options_dontmind", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_options_allow_spectate", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_options_ratedgametype", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("yes", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("no", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_invite_players", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("close", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("add_x_to_friends", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("add_x_to_ignore", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rm_x_from_friends", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rm_x_from_ignore", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("send_pm_to_x", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("send_qc_to_x", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("send_pm", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("invite_accept_xs_game", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("invite_decline_xs_game", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("join_xs_game", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("join_request_xs_game", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("join_withdraw_request_xs_game", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_gameopt_kick_x_from_this_game", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_gameopt_withdraw_invite_to_x", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_gameopt_accept_x_into_game", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_gameopt_reject_x_from_game", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_gameopt_invite_x_to_game", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("report_x_for_abuse", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unable_to_send_message_password_a", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unable_to_send_message_password_b", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_chat_lobby_show_all", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_chat_lobby_friends_only", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_chat_lobby_friends", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_chat_lobby_hide", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_chat_game_show_all", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_chat_game_friends_only", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_chat_game_friends", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_chat_game_hide", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_chat_pm_show_all", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_chat_pm_friends_only", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_chat_pm_friends", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mu_chat_invisible_and_silent_mode", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("you_have_been_removed_from_xs_game", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("your_rating_is_x", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("you_are_on_x_server", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rated_game", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unrated_game", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rated_game_tips", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("searching_for_opponent_singular", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("searching_for_opponents_plural", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("find_opponent_singular", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("find_opponents_plural", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rated_game_tips_setup_singular", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rated_game_tips_setup_plural", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("waiting_to_start_hint", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("your_game", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("game_full", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("join_requests_one", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("join_requests_many", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("xs_game", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("waiting_for_x_to_start_game", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("game_options_changed", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("players_x_of_y", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("message_lobby", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("quickchat_lobby", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("message_game", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("message_team", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("quickchat_game", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("kick", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("inviting_x", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("x_wants_to_join", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("accept", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("reject", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("invite", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("status_concluded", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("status_spectate", false);
                if (param0 != -3798) {
                  field_f = 65;
                }
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("status_playing", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("status_join", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("status_private", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("status_full", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("players_in_game", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("you_are_invited_to_xs_game", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("asking_to_join_xs_game", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("who_can_join", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("you_can_join", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("you_can_ask_to_join", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("you_cannot_join_in_progress", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("you_can_spectate", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("you_can_not_spectate", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("spectate_xs_game", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("hide_players_in_xs_game", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("show_players_in_xs_game", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("connecting_to_friend_server_twoline", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("loading", false);
                if (null != var2) {
                  BufferedSocket.field_m = StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("offline", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("multiconst_invite_only", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("multiconst_clan", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("multiconst_friends", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("multiconst_similar_rating", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("multiconst_open", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("no_options_available", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("reportabuse", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("presstabtochat", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("pressf10toquickchat", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("dob_chatdisabled", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("dob_enterforchat", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("tab_hidechattemporarily", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("esc_cancelprivatemessage", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("esc_cancelthisline", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("privatequickchat_from_x", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("privatequickchat_to_x", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("privatechat_blankarea_explanation", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("publicchat_unavailable_ratedgame", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("privatechat_friend_offline", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("privatechat_friend_notlisted", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("chatviewscrolledup", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("thisisrunescapeclan", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("thisisrunescapeclan_notowner", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("runescapeclan", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rated_membersonly", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_membersonly", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_1moreratedgame", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_moreratedgames", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_needrating", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_unratedonly", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_notunlocked", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_cannotbecombined1", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_cannotbecombined2", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_playernotmember", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_younotmember", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_playerneedsrating", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_youneedrating", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_playerneedsratedgames", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_youneedratedgames", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_playerneeds1ratedgame", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_youneed1ratedgame", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_playerhasntunlocked", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_youhaventunlocked", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_trychanging1", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_trychanging2", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_needchanging1", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_needchanging2", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_mightchange", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_playersdontqualify", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_playersdontqualify_selectgametab", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_unselectedoptions", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_pleaseselectoption1", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_pleaseselectoption2", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_badnumplayers", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_inviteplayers_or_trychanging1", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_inviteplayers_or_trychanging2", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_novalidcombos", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameopt_pleasetrychanging", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("ra_title", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("ra_mutethisplayer", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("ra_suggestmute", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("ra_intro", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("ra_intro_no_name", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("ra_explanation", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rule_pillar_0", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rule_0_0", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rule_0_1", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rule_0_2", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rule_0_3", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rule_0_4", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rule_0_5", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rule_pillar_1", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rule_1_0", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rule_1_1", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rule_1_2", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rule_1_3", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rule_1_4", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rule_pillar_2", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rule_2_0", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rule_2_1", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rule_2_2", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("createafreeaccount", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("cancel", false);
                if (null != var2) {
                  FullscreenStatusDialog.field_fb = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("pleaselogintoplay", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("pleaselogin", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("pleaselogin_member", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("invaliduserorpass", false);
                if (null != var2) {
                  QuickChatFieldType.field_f = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("pleasetryagain", false);
                if (null != var2) {
                  StrongCacheEntry.field_z = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("pleasereenterpass", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("playfreeversion", false);
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  BenefitsAndLoginState.field_d = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("reloadgame", false);
                if (var2 != null) {
                  KeyboardAndLoginSupport.field_c = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("toserverlist", false);
                if (null != var2) {
                  AccountAndRankingSupport.field_a = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("tocustomersupport", false);
                if (var2 != null) {
                  InterfaceAndGamePacketState.field_b = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("changedisplayname", false);
                if (var2 != null) {
                  CommonInterfaceAssets.field_e = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("returntohomepage", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("justplay", false);
                if (var2 != null) {
                  LevelSelectionAndSoundState.field_k = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("justplay_excl", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("login", false);
                if (null != var2) {
                  MidiNoteMask.field_p = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("goback", false);
                if (var2 != null) {
                  DraggableWidgetContainer.field_Q = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("otheroptions", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("proceed", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("connectingtoserver", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("pleasewait", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("logging_in", false);
                if (var2 != null) {
                  FrameTimingAndBossAssets.field_c = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("reconnect", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("backtoerror", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("pleasecheckinternet", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("attemptingtoreconnect", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("connectionlost_reconnecting", false);
                if (null != var2) {
                  BenefitsAndTileCollisionState.field_g = StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("connectionlost_withreason", false);
                if (var2 != null) {
                  GameApplet.field_a = StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("passwordverificationrequired", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("invalidpass", false);
                if (null != var2) {
                  ContentTransitionDialog.field_fb = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("retry", false);
                if (var2 != null) {
                  PointerAndTowerProjectionSupport.field_e = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("back", false);
                if (var2 != null) {
                  ModalDialog.field_R = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("exitfullscreenmode", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("quittowebsite", false);
                if (var2 != null) {
                  MarkedSliderRenderer.field_f = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("connectionrestored", false);
                if (var2 != null) {
                  LevelResultSubmission.field_n = StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("warning_ifyouquit", false);
                if (null != var2) {
                  InteractiveWidget.field_J = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("warning_ifyouquitorleavepage", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("resubscribe_withoutlosing_fs", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("resubscribe_withoutlosing", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("customersupport_withoutlosing_fs", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("customersupport_withoutlosing", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("js5help_withoutlosing_fs", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("js5help_withoutlosing", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("checkinternet_withoutlosing_fs", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("checkinternet_withoutlosing", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_intro", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_sameaccounttip_unnamed", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("dateofbirthprompt", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("fetchingcountrylist", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("countryprompt", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("countrylisterror", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("theonlypersonalquestions", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_submittingdata", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("check", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_pleasechooseausername", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_usernameblurb", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("checkingavailability", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("checking", false);
                if (null != var2) {
                  LoginMethodPreference.field_h = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_namealreadytaken", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_sameaccounttip_named", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_nosuggestions", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_alternativelygoback", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_available", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_willnowshowtermsandconditions", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("fetchingterms", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("termserror", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_iagree", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_idisagree", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_pleasescrolldowntoaccept", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_linkaddress", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("openinpopupwindow", false);
                if (null != var2) {
                  ReflectionCheckRequest.field_z = StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create", false);
                if (var2 != null) {
                  ClientTimingAndPacketState.field_c = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_pleasechooseapassword", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_passwordblurb", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_nevergivepassword", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("creatingyouraccount", false);
                if (var2 != null) {
                  ViewportSizingController.field_a = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_youmustaccept", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_passwordsdifferent", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_success", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("day", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("month", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("year", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("monthnames,0", false);
                if (var2 != null) {
                  AccountAndRankingSupport.field_e[0] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("monthnames,1", false);
                if (var2 != null) {
                  AccountAndRankingSupport.field_e[1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("monthnames,2", false);
                if (null != var2) {
                  AccountAndRankingSupport.field_e[2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("monthnames,3", false);
                if (var2 != null) {
                  AccountAndRankingSupport.field_e[3] = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("monthnames,4", false);
                if (null != var2) {
                  AccountAndRankingSupport.field_e[4] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("monthnames,5", false);
                if (var2 != null) {
                  AccountAndRankingSupport.field_e[5] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("monthnames,6", false);
                if (var2 != null) {
                  AccountAndRankingSupport.field_e[6] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("monthnames,7", false);
                if (null != var2) {
                  AccountAndRankingSupport.field_e[7] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("monthnames,8", false);
                if (null != var2) {
                  AccountAndRankingSupport.field_e[8] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("monthnames,9", false);
                if (null != var2) {
                  AccountAndRankingSupport.field_e[9] = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("monthnames,10", false);
                if (var2 != null) {
                  AccountAndRankingSupport.field_e[10] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("monthnames,11", false);
                if (var2 != null) {
                  AccountAndRankingSupport.field_e[11] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_welcome", false);
                if (var2 != null) {
                  TooltipAndWidgetTheme.field_g = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_u13_welcome", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_createanaccount", false);
                if (var2 != null) {
                  RandomAccessCacheFile.field_a = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_username", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_displayname", false);
                if (var2 != null) {
                  IsaacPacketBuffer.field_t = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_password", false);
                if (var2 != null) {
                  NanoFrameTimer.field_n = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_password_confirm", false);
                if (null != var2) {
                  AlternateNumericLoginCredentials.field_k = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_email", false);
                if (var2 != null) {
                  SocketConnector.field_j = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_email_confirm", false);
                if (var2 != null) {
                  FullscreenFocusCanvas.field_f = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_age", false);
                if (null != var2) {
                  MusicPatchEnvelope.field_m = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_u13_email", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_u13_email_confirm", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_dob", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_country", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_alternatives_header", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_alternatives_select", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_suggestions", false);
                if (var2 != null) {
                  AccountRegistrationPanel.field_Y = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_more_suggestions", false);
                if (null != var2) {
                  UiComponent.field_y = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_select_alternative", false);
                if (var2 != null) {
                  DualLinkNodeHashTable.field_c = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_optin_news", false);
                if (var2 != null) {
                  LogoMeshMaterial.field_a = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_agreeterms", false);
                if (var2 != null) {
                  EmailAvailabilityResult.field_g = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_u13terms", false);
                if (var2 != null) {
                  DelayedGamePacket.field_m = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("login_username_email", false);
                if (null != var2) {
                  TowerEntityAndLevelState.field_b = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("login_username", false);
                if (var2 != null) {
                  DisplayNameSelectionPanel.field_N = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("login_email", false);
                if (null != var2) {
                  TowerLevelSession.field_d = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("login_username_tooltip", false);
                if (var2 != null) {
                  MenuFontResources.field_d = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("login_password_tooltip", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("login_login_tooltip", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("login_create_tooltip", false);
                if (var2 != null) {
                  LoginCredentialKind.field_c = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("login_justplay_tooltip", false);
                if (var2 != null) {
                  RosterEntryAndVolumeSupport.field_c = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("login_back_tooltip", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("login_no_displayname", false);
                if (var2 != null) {
                  WidgetStyleProperties.field_eb = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_username_tooltip", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_username_hint", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_displayname_tooltip", false);
                if (var2 != null) {
                  AgeValidator.field_o = StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_displayname_hint", false);
                if (null != var2) {
                  KeyboardAndLoginSupport.field_a = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_password_tooltip", false);
                if (var2 != null) {
                  OfflineSessionAndSaveSupport.field_c = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_password_hint", false);
                if (var2 != null) {
                  TextLayoutAndKeySprites.field_b = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_password_confirm_tooltip", false);
                if (null != var2) {
                  TowerEntityRenderState.field_c = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_email_tooltip", false);
                if (null != var2) {
                  SecondaryNodeDeque.field_c = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_email_confirm_tooltip", false);
                if (null != var2) {
                  GameScreen.field_d = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_age_tooltip", false);
                if (null != var2) {
                  SecondaryNodeDeque.field_d = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_optin_news_tooltip", false);
                if (null != var2) {
                  AccountInputValue.field_c = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_u13_email_tooltip", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_u13_email_confirm_tooltip", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_dob_tooltip", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_country_tooltip", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_optin_tooltip", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_continue", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_username_unavailable", false);
                if (null != var2) {
                  PointerAndTowerProjectionSupport.field_f = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_username_available", false);
                if (var2 != null) {
                  PacketBuffer.field_l = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_alert_namelength", false);
                if (null != var2) {
                  BenefitsAndLoginState.field_b = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_alert_namechars", false);
                if (null != var2) {
                  IsaacRandom.field_h = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_alert_nameleadingspace", false);
                if (var2 != null) {
                  InteractiveWidget.field_E = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_alert_doublespace", false);
                if (var2 != null) {
                  LoginAndHighscoreState.field_b = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_alert_passchars", false);
                if (null != var2) {
                  AchievementSubmission.field_j = StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_alert_passrepeated", false);
                if (null != var2) {
                  TowerProjectionSetup.field_c = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_alert_passlength", false);
                if (var2 != null) {
                  WhirlpoolAndBrowserSupport.field_c = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_alert_passcontainsname", false);
                if (null != var2) {
                  RankingAndTowerRenderState.field_f = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_alert_passcontainsemail", false);
                if (null != var2) {
                  GameScreen.field_a = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_alert_passcontainsname_partial", false);
                if (null != var2) {
                  QuickChatFieldType.field_k = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_alert_checkname", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_alert_invalidemail", false);
                if (var2 != null) {
                  GameClientBase.field_r = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_alert_email_unavailable", false);
                if (null != var2) {
                  WidgetStyleProperties.field_cb = StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_alert_invaliddate", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_alert_invalidage", false);
                if (var2 != null) {
                  RankingQuery.field_l = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_alert_yearrange", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_alert_mismatch", false);
                if (var2 != null) {
                  NoticeTextAndSoundState.field_c = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_passwordvalid", false);
                if (null != var2) {
                  ClientTimingAndPlayback.field_i = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_emailvalid", false);
                if (null != var2) {
                  BufferedCacheFile.field_c = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("create_account_success", false);
                if (null != var2) {
                  SecondaryNodeDeque.field_e = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("invalid_name", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("cannot_add_yourself", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unable_to_add_friend", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unable_to_add_ignore", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unable_to_delete_friend", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unable_to_delete_ignore", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("friendlistfull", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("friendlistdupe", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("friendnotfound", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("ignorelistfull", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("ignorelistdupe", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("ignorenotfound", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("removeignorefirst", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("removefriendfirst", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("enterfriend_add", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("enterfriend_del", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("enterignore_add", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("enterignore_del", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("text_removed_from_game", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("text_lobby_pleaselogin_free", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("opengl", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("sse", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("purejava", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("waitingfor_graphics", false);
                if (null != var2) {
                  DraggableWidgetContainer.field_K = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("waitingfor_models", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("waitingfor_fonts", false);
                if (null != var2) {
                  NoticeAndArchiveSupport.field_a = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("waitingfor_soundeffects", false);
                if (null != var2) {
                  TowerPassageAndCombatState.field_a = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("waitingfor_music", false);
                if (var2 != null) {
                  RegistrationAgreementPane.field_L = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("waitingfor_instruments", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("waitingfor_levels", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("waitingfor_extradata", false);
                if (null != var2) {
                  ProgressMessageDialog.field_qb = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("waitingfor_languages", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("waitingfor_textures", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("waitingfor_animations", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("loading_graphics", false);
                if (null != var2) {
                  TowerSceneRenderer.field_m = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("loading_models", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("loading_fonts", false);
                if (var2 != null) {
                  PasswordFieldRenderer.field_x = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("loading_soundeffects", false);
                if (null != var2) {
                  RasterStateAndInterfaceResources.field_c = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("loading_music", false);
                if (var2 != null) {
                  DebouncedFieldValidator.field_e = StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("loading_instruments", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("loading_levels", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("loading_extradata", false);
                if (null != var2) {
                  LevelResultSubmission.field_l = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("loading_languages", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("loading_textures", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("loading_animations", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unpacking_graphics", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_e = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unpacking_models", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unpacking_soundeffects", false);
                if (null != var2) {
                  DelegatingCanvas.field_a = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unpacking_music", false);
                if (var2 != null) {
                  RankingAndTowerRenderState.field_a = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unpacking_levels", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unpacking_languages", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unpacking_animations", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unpacking_toolkit", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("instructions", false);
                if (var2 != null) {
                  DebouncedFieldValidator.field_g = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("tutorial", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("playtutorial", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("sound_colon", false);
                if (null != var2) {
                  DequeWidgetContainer.field_H = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("music_colon", false);
                if (null != var2) {
                  LoopingSoundAndInputSupport.field_f = StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("fullscreen", false);
                if (null != var2) {
                  MouseWheelInput.field_b = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("screensize", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("highscores", false);
                if (null != var2) {
                  LoginAndHighscoreState.field_e = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rankings", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("achievements", false);
                if (null != var2) {
                  LoginAndClientSupport.field_b = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("achievementsthisgame", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("achievementsthissession", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("watchintroduction", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("quit", false);
                if (var2 != null) {
                  ResourceArchive.field_d = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("login_createaccount", false);
                if (var2 != null) {
                  AccountServiceResult.field_f = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("tohighscores", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("returntomainmenu", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("returntopausemenu", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("returntooptionsmenu_notpaused", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mainmenu", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("pausemenu", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("optionsmenu_notpaused", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("menu", false);
                if (var2 != null) {
                  ImageProducerRasterBuffer.field_o = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("selectlevel", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("nextlevel", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("startgame", false);
                if (null != var2) {
                  ModalDialogHost.field_M = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("newgame", false);
                if (null != var2) {
                  NoticeAndArchiveSupport.field_f = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                var2 = MusicPatchNode.readLocalizedGameTextBytes("resumegame", false);
                if (var2 != null) {
                  SavedGameLoadRequest.field_i = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("resumetutorial", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("skip", false);
                if (var2 != null) {
                  DebouncedFieldValidator.field_d = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("skiptutorial", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("skipending", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("restartlevel", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("endtest", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("endgame", false);
                if (null != var2) {
                  ButtonSpriteRenderer.field_w = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("endtutorial", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("ok", false);
                if (var2 != null) {
                  FrameTimer.field_g = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("on", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("off", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("previous", false);
                if (var2 != null) {
                  GameOverlayController.field_e = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("prev", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("next", false);
                if (null != var2) {
                  ClientClockAndInterfaceSupport.field_a = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("graphics_colon", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("hotseatmultiplayer", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("entermultiplayerlobby", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("singleplayergame", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("returntogame", false);
                if (var2 != null) {
                  DequeWidgetContainer.field_E = StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("endgameresign", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("offerdraw", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("canceldraw", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("acceptdraw", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("resign", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("returntolobby", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("cont", false);
                if (var2 != null) {
                  MenuAndAccountSupport.field_a = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("continue_spectating", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("messages", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("graphics_fastest", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("graphics_medium", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("graphics_best", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("graphics_directx", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("graphics_opengl", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("graphics_java", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("graphics_quality_high", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("graphics_quality_low", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("graphics_mode", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("graphics_quality", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mode", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("quality", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("keys", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("objective", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("currentobjective", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("pressescforpausemenu", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("pressescforpausemenuortoskiptutorial", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("pressescforoptionsmenu_doesntpause", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("pressescforoptionsmenu_doesntpause_short", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("powerups", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("latestlevel_suffix", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unreachedlevel_name", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unreachedlevel_cannotplayreason", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unreachedlevel_cannotplayreason_shorter", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unreachedworld_cannotplayreason", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("memberslevel_name", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("memberslevel_cannotplayreason", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("membersworld_cannotplayreason", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unreachedlevel_createtip", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unreachedlevel_createtip_line1", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unreachedlevel_createtip_line2", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("unreachedlevel_logintip", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("memberslevel_logintip", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("displayname_none", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("levelxofy1", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("levelxofy2", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("levelxofy", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("ingame_level", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mouseoveranicon", false);
                if (null != var2) {
                  EmailLoginCredentials.field_c = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("notyetachieved", false);
                if (var2 != null) {
                  IntrusiveNode.field_a = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("achieved", false);
                if (null != var2) {
                  ViewportSizingController.field_p = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("orbpoints", false);
                if (var2 != null) {
                  CommonInterfaceAssets.field_a = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("orbcoins", false);
                if (null != var2) {
                  HuffmanDecoder.field_c = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("orbpoints_colon", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("orbcoins_colon", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("achieved_colon_description", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("secretachievement", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("no_highscores", false);
                if (var2 != null) {
                  MouseInputHandler.field_c = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("hs_name", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("hs_level", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("hs_fromlevel", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("hs_tolevel", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("hs_score", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("hs_end", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("ingame_score", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("score_colon", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_leavegame", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_offerrematch", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_offerrematch_unrated", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_acceptrematch", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_acceptrematch_unrated", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_cancelrematch", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_cancelrematch_unrated", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_rematchnewgame", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_rematchnewgame_unrated", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_x_wantstodraw", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_x_offersrematch", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_x_offersrematch_unrated", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_youofferrematch", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_youofferrematch_unrated", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_youofferdraw", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_youresigned", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_youresigned_rematch", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_x_hasresignedandleft", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_x_hasresigned_rematch", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_x_hasresigned", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_x_hasleft", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_x_haswon", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_youhavewon", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_gamedrawn", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_timeremaining", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_x_turn", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_yourturn", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("gameover", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_hidechat", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_showchat_nounread", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_showchat_unread1", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mp_showchat_unread2", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("click_to_quickchat", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("autorespond", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("quickchat_help", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("quickchat_help_title", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("quickchat_shortcut_help,0", false);
                if (null != var2) {
                  TowerWallArtwork.field_c[0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("quickchat_shortcut_help,1", false);
                if (null != var2) {
                  TowerWallArtwork.field_c[1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("quickchat_shortcut_help,2", false);
                if (null != var2) {
                  TowerWallArtwork.field_c[2] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("quickchat_shortcut_help,3", false);
                if (null != var2) {
                  TowerWallArtwork.field_c[3] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("quickchat_shortcut_help,4", false);
                if (null != var2) {
                  TowerWallArtwork.field_c[4] = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("quickchat_shortcut_help,5", false);
                if (var2 != null) {
                  TowerWallArtwork.field_c[5] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("quickchat_shortcut_keys,0", false);
                if (null != var2) {
                  HighscoreSubmission.field_u[0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("quickchat_shortcut_keys,1", false);
                if (null != var2) {
                  HighscoreSubmission.field_u[1] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("quickchat_shortcut_keys,2", false);
                if (null != var2) {
                  HighscoreSubmission.field_u[2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("quickchat_shortcut_keys,3", false);
                if (var2 != null) {
                  HighscoreSubmission.field_u[3] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("quickchat_shortcut_keys,4", false);
                if (var2 != null) {
                  HighscoreSubmission.field_u[4] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("quickchat_shortcut_keys,5", false);
                if (var2 != null) {
                  HighscoreSubmission.field_u[5] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("keychar_the_character_under_questionmark", false);
                if (var2 != null) {
                  SingleChildWidgetContainer.decodeCp1252Byte(var2[0], param0 ^ 8989);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rating_noratings", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rating_rating", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rating_played", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rating_won", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rating_lost", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rating_drawn", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("benefits_fullscreen", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("benefits_noadverts", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("benefits_price", false);
                if (var2 != null) {
                  ClientException.field_f = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("members_expansion_benefits,0", false);
                if (var2 != null) {
                  TowerEntityRenderState.field_b[0] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("members_expansion_benefits,1", false);
                if (var2 != null) {
                  TowerEntityRenderState.field_b[1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("members_expansion_benefits,2", false);
                if (null != var2) {
                  TowerEntityRenderState.field_b[2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("members_expansion_price_top", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("members_expansion_price_bottom", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("reconnect_lost_seq,0", false);
                if (var2 != null) {
                  MarkedSliderRenderer.field_a[0] = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("reconnect_lost_seq,1", false);
                if (null != var2) {
                  MarkedSliderRenderer.field_a[1] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("reconnect_lost_seq,2", false);
                if (null != var2) {
                  MarkedSliderRenderer.field_a[2] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("reconnect_lost_seq,3", false);
                if (var2 != null) {
                  MarkedSliderRenderer.field_a[3] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("reconnect_lost", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("reconnect_restored", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("reconnect_please_check", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("reconnect_wait", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("reconnect_retry", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("reconnect_resume", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("reconnect_or", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("reconnect_exitfs", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("reconnect_exitfs_quit", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("reconnect_quit", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("reconnect_check_fs", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("reconnect_check_nonfs", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("fs_accept_beforeaccept", false);
                if (null != var2) {
                  ArchiveProvider.field_c = StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("fs_button_accept", false);
                if (null != var2) {
                  TextLayoutAndKeySprites.field_a = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("fs_accept_afteraccept", false);
                if (var2 != null) {
                  MusicPatch.field_i = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("fs_button_cancel", false);
                if (var2 != null) {
                  LogoMeshMaterial.field_c = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("fs_accept_aftercancel", false);
                if (var2 != null) {
                  ValidationStatusIcon.field_T = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("fs_accept_countdown_sing", false);
                if (var2 != null) {
                  MenuFontResources.field_b = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("fs_accept_countdown_pl", false);
                if (null != var2) {
                  BufferedSocket.field_q = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("fs_nonmember", false);
                if (var2 != null) {
                  FullscreenNoticeType.field_c = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("fs_button_close", false);
                if (var2 != null) {
                  MusicPatchEnvelope.field_n = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("fs_button_members", false);
                if (var2 != null) {
                  TowerPassageAndCombatState.field_d = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("fs_unavailable", false);
                if (var2 != null) {
                  LevelSelectionAndSoundState.field_a = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("fs_unavailable_try_signed_applet", false);
                if (null != var2) {
                  GameClientBase.field_z = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("fs_focus", false);
                if (null != var2) {
                  RadialSelectorWidget.field_T = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("fs_focus_or_resolution", false);
                if (null != var2) {
                  GzipDecoder.field_g = StrongCacheEntry.decodeCp1252Bytes(param0 ^ -17660, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("fs_timeout", false);
                if (var2 != null) {
                  ClientException.field_d = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("fs_button_tryagain", false);
                if (null != var2) {
                  SecondaryNodeDeque.field_g = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("graphics_ui_fs_countdown", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mb_caption_title", false);
                if (null != var2) {
                  ImageProducerRasterBuffer.field_r = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mb_including_gamename", false);
                if (null != var2) {
                  DualLinkNode.field_n = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mb_full_access_1", false);
                if (var2 != null) {
                  ReflectionCheckRequest.field_v = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mb_full_access_2", false);
                if (var2 != null) {
                  FrameTimer.field_d = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mb_achievement_count_1", false);
                if (var2 != null) {
                  ConfirmedEmailAvailabilityValidator.field_t = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mb_achievement_count_2", false);
                if (null != var2) {
                  CachedArchiveSource.field_n = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mb_exclusive_1", false);
                if (null != var2) {
                  BenefitsAndTileCollisionState.field_m = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mb_exclusive_2", false);
                if (null != var2) {
                  IntHashTable.field_b = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("me_extra_benefits", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("hs_friend_tip", false);
                if (var2 != null) {
                  SoundEffectPlayback.field_j = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("hs_friend_tip_multi", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("hs_mode_name,0", false);
                if (var2 != null) {
                  MidiNoteMask.field_j[0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("hs_mode_name,1", false);
                if (var2 != null) {
                  MidiNoteMask.field_j[1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("hs_mode_name,2", false);
                if (null != var2) {
                  MidiNoteMask.field_j[2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rating_mode_name,0", false);
                if (var2 != null) {
                  LoginCredentials.field_a[0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rating_mode_name,1", false);
                if (var2 != null) {
                  LoginCredentials.field_a[1] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rating_mode_long_name,0", false);
                if (null != var2) {
                  WhirlpoolHasher.field_c[0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("rating_mode_long_name,1", false);
                if (null != var2) {
                  WhirlpoolHasher.field_c[1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("graphics_config_fixed_size", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("graphics_config_resizable", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("graphics_config_fullscreen", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("graphics_config_done", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("graphics_config_apply", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("graphics_config_title", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("graphics_config_instruction", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("graphics_config_need_memory", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("pleasewait_dotdotdot", false);
                if (null != var2) {
                  QuickChatPhrase.field_y = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("serviceunavailable", false);
                if (var2 != null) {
                  SecondaryNodeDeque.field_b = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("createtouse", false);
                if (null != var2) {
                  ArchiveAndInterfaceSupport.field_e = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("achievementsoffline", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("warning", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("DEFAULT_PLAYER_NAME", false);
                if (null != var2) {
                  RankingAndTowerRenderState.field_i = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin1", false);
                if (null != var2) {
                  InterfaceAndGamePacketState.field_e = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin2,1", false);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin2,2", false);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin2,3", false);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[3] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin2,4", false);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[4] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin2,5", false);
                if (var2 != null) {
                  DualLinkNodeDeque.field_g[5] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin2,6", false);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[6] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin2,7", false);
                if (null != var2) {
                  DualLinkNodeDeque.field_g[7] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin3,1", false);
                if (var2 != null) {
                  ArchiveIndex.field_z[1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin3,2", false);
                if (null != var2) {
                  ArchiveIndex.field_z[2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin3,3", false);
                if (var2 != null) {
                  ArchiveIndex.field_z[3] = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin3,4", false);
                if (var2 != null) {
                  ArchiveIndex.field_z[4] = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin3,5", false);
                if (var2 != null) {
                  ArchiveIndex.field_z[5] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin3,6", false);
                if (var2 != null) {
                  ArchiveIndex.field_z[6] = StrongCacheEntry.decodeCp1252Bytes(TorChallenge.bitwiseXor(param0, -17660), var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin3,7", false);
                if (var2 != null) {
                  ArchiveIndex.field_z[7] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("discard", false);
                if (null != var2) {
                  DualLinkNodeHashTable.field_b = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin4,1", false);
                if (null != var2) {
                  ContactAndAchievementSupport.field_s[1] = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin4,2", false);
                if (null != var2) {
                  ContactAndAchievementSupport.field_s[2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin4,3", false);
                if (null != var2) {
                  ContactAndAchievementSupport.field_s[3] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin4,4", false);
                if (null != var2) {
                  ContactAndAchievementSupport.field_s[4] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin4,5", false);
                if (null != var2) {
                  ContactAndAchievementSupport.field_s[5] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin4,6", false);
                if (null != var2) {
                  ContactAndAchievementSupport.field_s[6] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin4,7", false);
                if (null != var2) {
                  ContactAndAchievementSupport.field_s[7] = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin_notloggedin", false);
                if (var2 != null) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin_alternate,1", false);
                if (var2 != null) {
                  SpriteAndPanelRenderSupport.field_c[1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin_alternate,2", false);
                if (null != var2) {
                  SpriteAndPanelRenderSupport.field_c[2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin_alternate,3", false);
            }
            void loadLoginPromptsAndSubscriptionText() throws java.lang.RuntimeException {
                if (null != var2) {
                  SpriteAndPanelRenderSupport.field_c[3] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin_alternate,4", false);
                if (null != var2) {
                  SpriteAndPanelRenderSupport.field_c[4] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin_alternate,5", false);
                if (null != var2) {
                  SpriteAndPanelRenderSupport.field_c[5] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin_alternate,6", false);
                if (var2 != null) {
                  SpriteAndPanelRenderSupport.field_c[6] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("mustlogin_alternate,7", false);
                if (var2 != null) {
                  SpriteAndPanelRenderSupport.field_c[7] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("subscription_cost_monthly,0", false);
                if (null != var2) {
                  FrameTimingAndBossAssets.field_g[0] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("subscription_cost_monthly,1", false);
                if (null != var2) {
                  FrameTimingAndBossAssets.field_g[1] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("subscription_cost_monthly,2", false);
                if (var2 != null) {
                  FrameTimingAndBossAssets.field_g[2] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("subscription_cost_monthly,3", false);
                if (null != var2) {
                  FrameTimingAndBossAssets.field_g[3] = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("subscription_cost_monthly,4", false);
                if (null != var2) {
                  FrameTimingAndBossAssets.field_g[4] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("subscription_cost_monthly,5", false);
                if (null != var2) {
                  FrameTimingAndBossAssets.field_g[5] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("subscription_cost_monthly,6", false);
                if (var2 != null) {
                  FrameTimingAndBossAssets.field_g[6] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("subscription_cost_monthly,7", false);
                if (var2 != null) {
                  FrameTimingAndBossAssets.field_g[7] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("subscription_cost_monthly,8", false);
                if (null != var2) {
                  FrameTimingAndBossAssets.field_g[8] = StrongCacheEntry.decodeCp1252Bytes(param0 + 22788, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("subscription_cost_monthly,9", false);
                if (var2 != null) {
                  FrameTimingAndBossAssets.field_g[9] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("subscription_cost_monthly,10", false);
                if (null != var2) {
                  FrameTimingAndBossAssets.field_g[10] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("subscription_cost_monthly,11", false);
                if (var2 != null) {
                  FrameTimingAndBossAssets.field_g[11] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("subscription_cost_monthly,12", false);
                if (null != var2) {
                  FrameTimingAndBossAssets.field_g[12] = StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                var2 = MusicPatchNode.readLocalizedGameTextBytes("sentence_separator", false);
                if (null != var2) {
                  StrongCacheEntry.decodeCp1252Bytes(18990, var2);
                }
                HighscoreSubmission.field_r = null;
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
                  throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_2620_0), ((StringBuilder) (Object) stackIn_2620_1).append(stackIn_2621_2).append(')').toString());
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

    final static void loadMembershipAppletSettings(java.applet.Applet param0, int param1, int param2, boolean param3, String[] param4, int param5) {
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
          WidgetStyleProperties.field_db = param0.getParameter("overxgames");
          if (WidgetStyleProperties.field_db == null) {
            WidgetStyleProperties.field_db = "0";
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
            Bzip2State.isDecimalInteger((byte) -117, (CharSequence) ((Object) var6))) {
            CachedArchiveSource.field_A = RegistrationAgreementPane.parseSignedDecimalInt((CharSequence) ((Object) var6), (byte) -102);
            if (var8 != 0) {
              CachedArchiveSource.field_A = 2;
            }
          } else {
            CachedArchiveSource.field_A = 2;
          }
          MatchingFieldValidator.field_u = param1;
          TowerEntityAndLevelState.field_c = param2;
          EmailAvailabilityResult.field_h = param5;
          SecondaryNodeDeque.field_i = new Sprite[param4.length];
          var7 = 0;
          while (var7 < param4.length) {
            SecondaryNodeDeque.field_i[var7] = new Sprite(317, 34);
            var7++;
            if (var8 != 0) {
              return;
            }
          }
          LoginMethodPreference.field_g = param4;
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
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(',').append(param5).append(')').toString());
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
