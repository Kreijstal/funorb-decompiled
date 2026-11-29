/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidationStatusIcon extends InteractiveWidget {
    private int field_L;
    static EmailValidationError field_M;
    private FieldValidator field_K;
    static LoginProtocolState field_P;
    static RgbSprite[] field_O;
    static int[] field_N;

    public static void clearGameResourceReferences(int param0) {
        if (param0 < 77) {
          return;
        }
        try {
          field_N = null;
          field_O = null;
          field_M = null;
          field_P = null;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "je.CA(" + param0 + ')');
        }
    }

    final void updatePointer(int param0, int param1, UiComponent param2, byte param3) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (param3 > -85) {
            field_O = (RgbSprite[]) null;
          }
          this.field_L = this.field_L + 1;
          super.updatePointer(param0, param1, param2, (byte) -104);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("je.I(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void loadSharedInterfaceText(ResourceArchive param0, int param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2610_0;
            StringBuilder stackIn_2610_1;
            String stackIn_2611_2;
            boolean stackIn_2619_0;
            RuntimeException decompiledCaughtException;
            byte[] var2;
            RuntimeException var2_ref;
            int var3;
            int var4;
            ResourceArchive param0;
            int param1;
            boolean finished;
            ClientTextLoader(ResourceArchive initialParam0, int initialParam1) {
                this.param0 = initialParam0;
                this.param1 = initialParam1;
                this.stackIn_2610_0 = null;
                this.stackIn_2610_1 = null;
                this.stackIn_2611_2 = null;
                this.stackIn_2619_0 = false;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
                this.var4 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                LoginMethodCookie.field_e = param0;
                var2 = LoginHandshakeValue.readNamedTextResource("loginm3", 0);
                if (var2 != null) {
                  FadingTooltip.field_B = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("loginm2", 0);
                if (null != var2) {
                  FramedCheckboxPainter.field_d = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("loginm1", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("idlemessage20min", 0);
                if (var2 != null) {
                  MenuControl.field_m = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("error_js5crc", 0);
                if (var2 != null) {
                  IterableNodeHashTable.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("error_js5io", 0);
                if (null != var2) {
                  HuffmanDecoder.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("error_js5connect_full", 0);
                if (null != var2) {
                  ArchiveNetworkClient.field_j = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("error_js5connect", 0);
                if (null != var2) {
                  TintedButtonPainter.field_r = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("login_gameupdated", 0);
                if (var2 != null) {
                  TextFieldValidator.field_j = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_unable", 0);
                if (null != var2) {
                  ArchiveIndex.field_q = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_ineligible", 0);
                if (null != var2) {
                  PendingControlRequestState.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("usernameprompt", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("passwordprompt", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("andagainprompt", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("ticketing_read", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("ticketing_ignore", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("ticketing_oneunread", 0);
                if (var2 != null) {
                  TintedButtonPainter.field_q = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("ticketing_xunread", 0);
                if (var2 != null) {
                  AlternateUsernameLoginCredentials.field_r = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("ticketing_gotowebsite", 0);
                if (null != var2) {
                  ProxySocketConnector.field_p = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("ticketing_waitingformessages", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_chat_on", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_chat_friends", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_chat_off", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_chat_lobby", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_chat_public", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_chat_ignore", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_chat_tips", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_chat_game", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_chat_private", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_x_entered_game", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_x_joined_your_game", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_x_entered_other_game", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_x_left_lobby", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_x_lost_con", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_x_cannot_join_full", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_x_cannot_join_inprogress", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_x_declined_invite", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_x_withdrew_request", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_x_removed", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_x_dropped_out", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_entered_other_game", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_game_is_full", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_game_has_started", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_you_declined_invite", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_invite_withdrawn", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_request_declined", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_request_withdrawn", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_all_players_have_left", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_lobby_name", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_lobby_rating", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_lobby_friend_add", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_lobby_friend_rm", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_lobby_name_add", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_lobby_name_rm", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_lobby_location", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_gamelist_all_games", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_gamelist_status", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_gamelist_owner", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_gamelist_players", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_gamelist_avg_rating", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_gamelist_options", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_gamelist_elapsed_time", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_play_rated", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_create_unrated", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_options", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_options_whocanjoin", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_options_players", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_options_dontmind", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_options_allow_spectate", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_options_ratedgametype", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("yes", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("no", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_invite_players", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("close", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("add_x_to_friends", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("add_x_to_ignore", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rm_x_from_friends", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rm_x_from_ignore", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("send_pm_to_x", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("send_qc_to_x", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("send_pm", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("invite_accept_xs_game", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("invite_decline_xs_game", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("join_xs_game", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("join_request_xs_game", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("join_withdraw_request_xs_game", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_gameopt_kick_x_from_this_game", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_gameopt_withdraw_invite_to_x", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_gameopt_accept_x_into_game", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_gameopt_reject_x_from_game", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_gameopt_invite_x_to_game", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("report_x_for_abuse", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unable_to_send_message_password_a", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unable_to_send_message_password_b", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_chat_lobby_show_all", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_chat_lobby_friends_only", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_chat_lobby_friends", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_chat_lobby_hide", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_chat_game_show_all", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_chat_game_friends_only", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_chat_game_friends", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_chat_game_hide", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_chat_pm_show_all", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_chat_pm_friends_only", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_chat_pm_friends", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mu_chat_invisible_and_silent_mode", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("you_have_been_removed_from_xs_game", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("your_rating_is_x", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("you_are_on_x_server", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rated_game", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unrated_game", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rated_game_tips", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("searching_for_opponent_singular", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("searching_for_opponents_plural", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("find_opponent_singular", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("find_opponents_plural", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rated_game_tips_setup_singular", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rated_game_tips_setup_plural", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("waiting_to_start_hint", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("your_game", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("game_full", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("join_requests_one", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("join_requests_many", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("xs_game", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("waiting_for_x_to_start_game", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("game_options_changed", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("players_x_of_y", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("message_lobby", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("quickchat_lobby", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("message_game", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("message_team", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("quickchat_game", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("kick", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("inviting_x", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("x_wants_to_join", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("accept", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("reject", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("invite", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("status_concluded", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("status_spectate", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("status_playing", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("status_join", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("status_private", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("status_full", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("players_in_game", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("you_are_invited_to_xs_game", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("asking_to_join_xs_game", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("who_can_join", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("you_can_join", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("you_can_ask_to_join", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("you_cannot_join_in_progress", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("you_can_spectate", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("you_can_not_spectate", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("spectate_xs_game", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("hide_players_in_xs_game", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("show_players_in_xs_game", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("connecting_to_friend_server_twoline", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("loading", 0);
                if (null != var2) {
                  MouseWheelInput.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("offline", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("multiconst_invite_only", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("multiconst_clan", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("multiconst_friends", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("multiconst_similar_rating", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("multiconst_open", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("no_options_available", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("reportabuse", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("presstabtochat", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("pressf10toquickchat", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("dob_chatdisabled", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("dob_enterforchat", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("tab_hidechattemporarily", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("esc_cancelprivatemessage", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("esc_cancelthisline", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("privatequickchat_from_x", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("privatequickchat_to_x", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("privatechat_blankarea_explanation", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("publicchat_unavailable_ratedgame", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("privatechat_friend_offline", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("privatechat_friend_notlisted", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("chatviewscrolledup", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("thisisrunescapeclan", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("thisisrunescapeclan_notowner", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("runescapeclan", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rated_membersonly", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_membersonly", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_1moreratedgame", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_moreratedgames", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_needrating", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_unratedonly", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_notunlocked", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_cannotbecombined1", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_cannotbecombined2", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_playernotmember", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_younotmember", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_playerneedsrating", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_youneedrating", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_playerneedsratedgames", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_youneedratedgames", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_playerneeds1ratedgame", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_youneed1ratedgame", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_playerhasntunlocked", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_youhaventunlocked", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_trychanging1", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_trychanging2", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_needchanging1", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_needchanging2", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_mightchange", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_playersdontqualify", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_playersdontqualify_selectgametab", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_unselectedoptions", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_pleaseselectoption1", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_pleaseselectoption2", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_badnumplayers", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_inviteplayers_or_trychanging1", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_inviteplayers_or_trychanging2", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_novalidcombos", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameopt_pleasetrychanging", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("ra_title", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("ra_mutethisplayer", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("ra_suggestmute", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("ra_intro", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("ra_intro_no_name", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("ra_explanation", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rule_pillar_0", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rule_0_0", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rule_0_1", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rule_0_2", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rule_0_3", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rule_0_4", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rule_0_5", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rule_pillar_1", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rule_1_0", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rule_1_1", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rule_1_2", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rule_1_3", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rule_1_4", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rule_pillar_2", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rule_2_0", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rule_2_1", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rule_2_2", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("createafreeaccount", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("cancel", 0);
                if (null != var2) {
                  MouseXState.field_d = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("pleaselogintoplay", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("pleaselogin", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("pleaselogin_member", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("invaliduserorpass", 0);
                if (null != var2) {
                  NanoFrameTimer.field_g = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("pleasetryagain", 0);
                if (null != var2) {
                  BufferedRandomAccessFile.field_e = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("pleasereenterpass", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("playfreeversion", 0);
                if (var2 != null) {
                  LoginCredentialType.field_e = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("reloadgame", 0);
                if (var2 != null) {
                  DelegatingCanvas.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("toserverlist", 0);
                if (null != var2) {
                  DialogMessagePane.field_N = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("tocustomersupport", 0);
                if (null != var2) {
                  WeightedCacheEntry.field_s = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("changedisplayname", 0);
                if (null != var2) {
                  FullscreenNoticeType.field_d = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("returntohomepage", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("justplay", 0);
                if (var2 != null) {
                  ArchiveLoadStep.field_g = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("justplay_excl", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("login", 0);
                if (var2 != null) {
                  MenuControl.field_h = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("goback", 0);
                if (null != var2) {
                  DropTargetWidgetContainer.field_J = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("otheroptions", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("proceed", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("connectingtoserver", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("pleasewait", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("logging_in", 0);
                if (null != var2) {
                  HighscoreTableRequest.field_o = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("reconnect", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("backtoerror", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("pleasecheckinternet", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("attemptingtoreconnect", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("connectionlost_reconnecting", 0);
                if (var2 != null) {
                  ReconnectOverlaySupport.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("connectionlost_withreason", 0);
                if (null != var2) {
                  OutgoingPacketState.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("passwordverificationrequired", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("invalidpass", 0);
                if (var2 != null) {
                  LinkTextPainter.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("retry", 0);
                if (var2 != null) {
                  RasterStateSnapshot.field_o = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("back", 0);
                if (var2 != null) {
                  TextHotspotBounds.field_k = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("exitfullscreenmode", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("quittowebsite", 0);
                if (var2 != null) {
                  CheckboxWidget.field_K = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("connectionrestored", 0);
                if (null != var2) {
                  RecentAwardUnlock.field_m = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("warning_ifyouquit", 0);
                if (null != var2) {
                  ModalDialog.field_F = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("warning_ifyouquitorleavepage", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                var2 = LoginHandshakeValue.readNamedTextResource("resubscribe_withoutlosing_fs", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("resubscribe_withoutlosing", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("customersupport_withoutlosing_fs", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("customersupport_withoutlosing", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("js5help_withoutlosing_fs", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("js5help_withoutlosing", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("checkinternet_withoutlosing_fs", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("checkinternet_withoutlosing", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_intro", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_sameaccounttip_unnamed", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("dateofbirthprompt", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("fetchingcountrylist", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("countryprompt", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("countrylisterror", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("theonlypersonalquestions", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_submittingdata", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("check", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_pleasechooseausername", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_usernameblurb", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("checkingavailability", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("checking", 0);
                if (var2 != null) {
                  AccountDialogSupport.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_namealreadytaken", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_sameaccounttip_named", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_nosuggestions", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_alternativelygoback", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_available", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_willnowshowtermsandconditions", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("fetchingterms", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("termserror", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_iagree", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_idisagree", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_pleasescrolldowntoaccept", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_linkaddress", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("openinpopupwindow", 0);
                if (var2 != null) {
                  TextLineMetrics.field_f = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create", 0);
                if (null != var2) {
                  MusicPatchNode.field_y = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_pleasechooseapassword", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_passwordblurb", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_nevergivepassword", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("creatingyouraccount", 0);
                if (null != var2) {
                  GameAudioResources.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_youmustaccept", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_passwordsdifferent", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_success", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("day", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("month", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("year", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("monthnames,0", 0);
                if (var2 != null) {
                  LevelProgressRequest.field_o[0] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("monthnames,1", 0);
                if (null != var2) {
                  LevelProgressRequest.field_o[1] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("monthnames,2", 0);
                if (var2 != null) {
                  LevelProgressRequest.field_o[2] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("monthnames,3", 0);
                if (null != var2) {
                  LevelProgressRequest.field_o[3] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("monthnames,4", 0);
                if (var2 != null) {
                  LevelProgressRequest.field_o[4] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("monthnames,5", 0);
                if (var2 != null) {
                  LevelProgressRequest.field_o[5] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("monthnames,6", 0);
                if (null != var2) {
                  LevelProgressRequest.field_o[6] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("monthnames,7", 0);
                if (var2 != null) {
                  LevelProgressRequest.field_o[7] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("monthnames,8", 0);
                if (null != var2) {
                  LevelProgressRequest.field_o[8] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("monthnames,9", 0);
                if (var2 != null) {
                  LevelProgressRequest.field_o[9] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("monthnames,10", 0);
                if (var2 != null) {
                  LevelProgressRequest.field_o[10] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("monthnames,11", 0);
                if (var2 != null) {
                  LevelProgressRequest.field_o[11] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_welcome", 0);
                if (null != var2) {
                  MouseInputHandler.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_u13_welcome", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_createanaccount", 0);
                if (null != var2) {
                  SecondaryNodeHashTable.field_h = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_username", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_displayname", 0);
                if (null != var2) {
                  LinkTextPainter.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_password", 0);
                if (var2 != null) {
                  LoginCredentials.field_g = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_password_confirm", 0);
                if (null != var2) {
                  MouseXState.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_email", 0);
                if (var2 != null) {
                  EmailFieldResources.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_email_confirm", 0);
                if (null != var2) {
                  PlayerDisplayNameState.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_age", 0);
                if (var2 != null) {
                  LinkTextPainter.field_f = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_u13_email", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_u13_email_confirm", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_dob", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_country", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_alternatives_header", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_alternatives_select", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_suggestions", 0);
                if (var2 != null) {
                  ArchiveConnectionState.field_s = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_more_suggestions", 0);
                if (var2 != null) {
                  GouraudSpanRenderer.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_select_alternative", 0);
                if (var2 != null) {
                  IntrusiveNode.field_d = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_optin_news", 0);
                if (var2 != null) {
                  NoticeFrameSetup.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_agreeterms", 0);
                if (null != var2) {
                  MidiPcmStream.field_v = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_u13terms", 0);
                if (null != var2) {
                  ContentTransitionDialog.field_jb = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("login_username_email", 0);
                if (null != var2) {
                  TerrainBackdropSprites.field_e = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("login_username", 0);
                if (null != var2) {
                  SpriteSheetDecoder.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("login_email", 0);
                if (null != var2) {
                  ConfirmedEmailAvailabilityValidator.field_q = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("login_username_tooltip", 0);
                if (null != var2) {
                  ArchiveSourceManager.field_l = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("login_password_tooltip", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("login_login_tooltip", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("login_create_tooltip", 0);
                if (var2 != null) {
                  TerrainBackdropSprites.field_f = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("login_justplay_tooltip", 0);
                if (var2 != null) {
                  AgeValidator.field_n = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("login_back_tooltip", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("login_no_displayname", 0);
                if (null != var2) {
                  GameMenuController.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_username_tooltip", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_username_hint", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_displayname_tooltip", 0);
                if (null != var2) {
                  TooltipState.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_displayname_hint", 0);
                if (var2 != null) {
                  InteractiveWidget.field_J = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_password_tooltip", 0);
                if (var2 != null) {
                  TypeDescriptorResolver.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_password_hint", 0);
                if (var2 != null) {
                  ByteStorage.field_f = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_password_confirm_tooltip", 0);
                if (null != var2) {
                  LevelSelectionArtwork.field_h = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_email_tooltip", 0);
                if (var2 != null) {
                  ImageProducerRasterBuffer.field_i = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_email_confirm_tooltip", 0);
                if (null != var2) {
                  CachedArchiveSource.field_v = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_age_tooltip", 0);
                if (var2 != null) {
                  ViewportSizingController.field_k = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_optin_news_tooltip", 0);
                if (null != var2) {
                  ByteArrayPoolSupport.field_f = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_u13_email_tooltip", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_u13_email_confirm_tooltip", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_dob_tooltip", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_country_tooltip", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_optin_tooltip", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_continue", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_username_unavailable", 0);
                if (null != var2) {
                  MusicPatchEnvelope.field_o = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_username_available", 0);
                if (null != var2) {
                  NoticeFrameSetup.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_alert_namelength", 0);
                if (var2 != null) {
                  AchievementUnlockRequest.field_k = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_alert_namechars", 0);
                if (var2 != null) {
                  LoginBufferState.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_alert_nameleadingspace", 0);
                if (null != var2) {
                  DelayedInboundPacket.field_m = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_alert_doublespace", 0);
                if (var2 != null) {
                  SecondaryNodeDeque.field_e = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_alert_passchars", 0);
                if (var2 != null) {
                  UiComponent.field_t = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_alert_passrepeated", 0);
                if (var2 != null) {
                  FleaHorizontalMotionState.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_alert_passlength", 0);
                if (var2 != null) {
                  PendingControlRequest.field_k = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_alert_passcontainsname", 0);
                if (null != var2) {
                  WidgetStyleLayer.field_i = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_alert_passcontainsemail", 0);
                if (var2 != null) {
                  GrowableIntArray.field_j = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_alert_passcontainsname_partial", 0);
                if (null != var2) {
                  VolumeSlider.field_B = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_alert_checkname", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_alert_invalidemail", 0);
                if (null != var2) {
                  AccountDialogSupport.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_alert_email_unavailable", 0);
                if (var2 != null) {
                  QuickChatPhraseDefinition.field_r = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_alert_invaliddate", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_alert_invalidage", 0);
                if (null != var2) {
                  ContextualRuntimeException.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_alert_yearrange", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_alert_mismatch", 0);
                if (var2 != null) {
                  PendingControlRequestState.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_passwordvalid", 0);
                if (var2 != null) {
                  UsernameLoginCredentials.field_m = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_emailvalid", 0);
                if (var2 != null) {
                  DelayedInboundPacket.field_j = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("create_account_success", 0);
                if (var2 != null) {
                  ArchiveConnectionState.field_q = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("invalid_name", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("cannot_add_yourself", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unable_to_add_friend", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unable_to_add_ignore", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unable_to_delete_friend", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unable_to_delete_ignore", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("friendlistfull", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("friendlistdupe", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("friendnotfound", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("ignorelistfull", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("ignorelistdupe", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("ignorenotfound", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("removeignorefirst", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("removefriendfirst", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("enterfriend_add", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("enterfriend_del", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("enterignore_add", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("enterignore_del", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("text_removed_from_game", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("text_lobby_pleaselogin_free", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("opengl", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("sse", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("purejava", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("waitingfor_graphics", 0);
                if (var2 != null) {
                  SecondaryNodeQueue.field_f = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("waitingfor_models", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("waitingfor_fonts", 0);
                if (null != var2) {
                  MusicPatchEnvelope.field_j = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("waitingfor_soundeffects", 0);
                if (null != var2) {
                  NetworkArchiveRequest.field_x = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("waitingfor_music", 0);
                if (var2 != null) {
                  CurrentLevelState.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("waitingfor_instruments", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("waitingfor_levels", 0);
                if (null != var2) {
                  Bzip2State.field_G = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("waitingfor_extradata", 0);
                if (var2 != null) {
                  IterableNodeHashTable.field_h = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("waitingfor_languages", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("waitingfor_textures", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("waitingfor_animations", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("loading_graphics", 0);
                if (var2 != null) {
                  IterableNodeHashTable.field_e = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("loading_models", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("loading_fonts", 0);
                if (var2 != null) {
                  AlternateUsernameLoginCredentials.field_q = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("loading_soundeffects", 0);
                if (null != var2) {
                  AccountNameAvailabilityValidator.field_n = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("loading_music", 0);
                if (var2 != null) {
                  TextHotspotBounds.field_p = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("loading_instruments", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("loading_levels", 0);
                if (var2 != null) {
                  KeyboardSnapshotSupport.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("loading_extradata", 0);
                if (null != var2) {
                  EmailValidationError.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("loading_languages", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("loading_textures", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("loading_animations", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unpacking_graphics", 0);
                if (var2 != null) {
                  ModalDialogHost.field_H = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unpacking_models", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unpacking_soundeffects", 0);
                if (var2 != null) {
                  TintedButtonPainter.field_s = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unpacking_music", 0);
                if (var2 != null) {
                  WeightedCacheEntry.field_q = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unpacking_levels", 0);
                if (null != var2) {
                  GuestProgressText.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unpacking_languages", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unpacking_animations", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unpacking_toolkit", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("instructions", 0);
                if (null != var2) {
                  FireworkParticle.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("tutorial", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("playtutorial", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("sound_colon", 0);
                if (var2 != null) {
                  StrongCacheEntry.field_z = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("music_colon", 0);
                if (var2 != null) {
                  ByteStorage.field_e = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("fullscreen", 0);
                if (null != var2) {
                  AccountServiceResult.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("screensize", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("highscores", 0);
                if (var2 != null) {
                  RasterStateSnapshot.field_t = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rankings", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("achievements", 0);
                if (null != var2) {
                  IsaacRandom.field_d = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("achievementsthisgame", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("achievementsthissession", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("watchintroduction", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("quit", 0);
                if (var2 != null) {
                  TutorialAndNoticeDrawing.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("login_createaccount", 0);
                if (null != var2) {
                  DiskArchiveRequest.field_C = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("tohighscores", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("returntomainmenu", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("returntopausemenu", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("returntooptionsmenu_notpaused", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mainmenu", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("pausemenu", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("optionsmenu_notpaused", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("menu", 0);
                if (null != var2) {
                  RankingRequest.field_l = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("selectlevel", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("nextlevel", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("startgame", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("newgame", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("resumegame", 0);
                if (null != var2) {
                  LoginCredentialType.field_f = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("resumetutorial", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("skip", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("skiptutorial", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("skipending", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("restartlevel", 0);
                if (var2 != null) {
                  PendingGameDataQuery.field_l = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("endtest", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("endgame", 0);
                if (var2 != null) {
                  LevelSelectionArtwork.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("endtutorial", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("ok", 0);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_g = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("on", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("off", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("previous", 0);
                if (null != var2) {
                  ResourceArchive.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("prev", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("next", 0);
                if (null != var2) {
                  InteractiveWidget.field_I = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("graphics_colon", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("hotseatmultiplayer", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("entermultiplayerlobby", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("singleplayergame", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("returntogame", 0);
                if (var2 != null) {
                  SecondaryNodeDequeIterator.field_f = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("endgameresign", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("offerdraw", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("canceldraw", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("acceptdraw", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("resign", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("returntolobby", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("cont", 0);
                if (null != var2) {
                  DialControlPainter.field_k = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("continue_spectating", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("messages", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("graphics_fastest", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("graphics_medium", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("graphics_best", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("graphics_directx", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("graphics_opengl", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("graphics_java", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("graphics_quality_high", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("graphics_quality_low", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("graphics_mode", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("graphics_quality", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mode", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("quality", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("keys", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("objective", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("currentobjective", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("pressescforpausemenu", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("pressescforpausemenuortoskiptutorial", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("pressescforoptionsmenu_doesntpause", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("pressescforoptionsmenu_doesntpause_short", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("powerups", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("latestlevel_suffix", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unreachedlevel_name", 0);
                if (var2 != null) {
                  FullscreenNoticeType.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unreachedlevel_cannotplayreason", 0);
                if (var2 != null) {
                  QuickChatPhraseRepository.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unreachedlevel_cannotplayreason_shorter", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unreachedworld_cannotplayreason", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("memberslevel_name", 0);
                if (var2 != null) {
                  AccountDialogState.field_e = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("memberslevel_cannotplayreason", 0);
                if (var2 != null) {
                  TintedButtonPainter.field_u = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("membersworld_cannotplayreason", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unreachedlevel_createtip", 0);
                if (var2 != null) {
                  IsaacRandom.field_m = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unreachedlevel_createtip_line1", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unreachedlevel_createtip_line2", 0);
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("unreachedlevel_logintip", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("memberslevel_logintip", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("displayname_none", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("levelxofy1", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("levelxofy2", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("levelxofy", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("ingame_level", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mouseoveranicon", 0);
                if (null != var2) {
                  PendingControlRequestState.field_d = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("notyetachieved", 0);
                if (null != var2) {
                  ProxySocketConnector.field_i = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("achieved", 0);
                if (null != var2) {
                  CheckboxWidget.field_M = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("orbpoints", 0);
                if (null != var2) {
                  ClientErrorFormatting.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("orbcoins", 0);
                if (null != var2) {
                  LinkTextPainter.field_e = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("orbpoints_colon", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("orbcoins_colon", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("achieved_colon_description", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("secretachievement", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("no_highscores", 0);
                if (var2 != null) {
                  HighscoreSubmission.field_n = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("hs_name", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("hs_level", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("hs_fromlevel", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("hs_tolevel", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("hs_score", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("hs_end", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("ingame_score", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("score_colon", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_leavegame", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_offerrematch", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_offerrematch_unrated", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_acceptrematch", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_acceptrematch_unrated", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_cancelrematch", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_cancelrematch_unrated", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_rematchnewgame", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_rematchnewgame_unrated", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_x_wantstodraw", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_x_offersrematch", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_x_offersrematch_unrated", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_youofferrematch", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_youofferrematch_unrated", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_youofferdraw", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_youresigned", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_youresigned_rematch", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_x_hasresignedandleft", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_x_hasresigned_rematch", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_x_hasresigned", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_x_hasleft", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_x_haswon", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_youhavewon", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_gamedrawn", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_timeremaining", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_x_turn", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_yourturn", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("gameover", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_hidechat", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_showchat_nounread", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_showchat_unread1", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mp_showchat_unread2", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("click_to_quickchat", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("autorespond", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("quickchat_help", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("quickchat_help_title", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("quickchat_shortcut_help,0", 0);
                if (var2 != null) {
                  FramedCheckboxPainter.field_a[0] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("quickchat_shortcut_help,1", 0);
                if (var2 != null) {
                  FramedCheckboxPainter.field_a[1] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("quickchat_shortcut_help,2", 0);
                if (var2 != null) {
                  FramedCheckboxPainter.field_a[2] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("quickchat_shortcut_help,3", 0);
                if (null != var2) {
                  FramedCheckboxPainter.field_a[3] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("quickchat_shortcut_help,4", 0);
                if (var2 != null) {
                  FramedCheckboxPainter.field_a[4] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("quickchat_shortcut_help,5", 0);
                if (null != var2) {
                  FramedCheckboxPainter.field_a[5] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("quickchat_shortcut_keys,0", 0);
                if (var2 != null) {
                  LevelBackgroundSprites.field_b[0] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("quickchat_shortcut_keys,1", 0);
                if (var2 != null) {
                  LevelBackgroundSprites.field_b[1] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("quickchat_shortcut_keys,2", 0);
                if (var2 != null) {
                  LevelBackgroundSprites.field_b[2] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("quickchat_shortcut_keys,3", 0);
                if (var2 != null) {
                  LevelBackgroundSprites.field_b[3] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("quickchat_shortcut_keys,4", 0);
                if (var2 != null) {
                  LevelBackgroundSprites.field_b[4] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("quickchat_shortcut_keys,5", 0);
                if (null != var2) {
                  LevelBackgroundSprites.field_b[5] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("keychar_the_character_under_questionmark", 0);
                if (null != var2) {
                  GuestProgressText.decodeCp1252Byte(var2[0], 115);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rating_noratings", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rating_rating", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rating_played", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rating_won", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rating_lost", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rating_drawn", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("benefits_fullscreen", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("benefits_noadverts", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("benefits_price", 0);
                if (null != var2) {
                  StatefulWidgetPainter.field_q = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("members_expansion_benefits,0", 0);
                if (var2 != null) {
                  AccountCreationStage.field_b[0] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("members_expansion_benefits,1", 0);
                if (null != var2) {
                  AccountCreationStage.field_b[1] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("members_expansion_benefits,2", 0);
                if (var2 != null) {
                  AccountCreationStage.field_b[2] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("members_expansion_price_top", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("members_expansion_price_bottom", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("reconnect_lost_seq,0", 0);
                if (null != var2) {
                  AwardListRequest.field_s[0] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("reconnect_lost_seq,1", 0);
                if (null != var2) {
                  AwardListRequest.field_s[1] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("reconnect_lost_seq,2", 0);
                if (var2 != null) {
                  AwardListRequest.field_s[2] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("reconnect_lost_seq,3", 0);
                if (null != var2) {
                  AwardListRequest.field_s[3] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("reconnect_lost", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("reconnect_restored", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("reconnect_please_check", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("reconnect_wait", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("reconnect_retry", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("reconnect_resume", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("reconnect_or", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("reconnect_exitfs", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("reconnect_exitfs_quit", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("reconnect_quit", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("reconnect_check_fs", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("reconnect_check_nonfs", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("fs_accept_beforeaccept", 0);
                if (var2 != null) {
                  AwardListRequests.field_e = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("fs_button_accept", 0);
                if (var2 != null) {
                  ConfirmedEmailAvailabilityValidator.field_p = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("fs_accept_afteraccept", 0);
                if (var2 != null) {
                  GameLoginRequestState.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("fs_button_cancel", 0);
                if (var2 != null) {
                  SecondaryNodeDequeIterator.field_h = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("fs_accept_aftercancel", 0);
                if (var2 != null) {
                  MarkerSliderPainter.field_d = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("fs_accept_countdown_sing", 0);
                if (var2 != null) {
                  WhirlpoolHasher.field_q = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("fs_accept_countdown_pl", 0);
                if (null != var2) {
                  GameAppletShell.field_g = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("fs_nonmember", 0);
                if (var2 != null) {
                  ResourceArchive.field_o = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("fs_button_close", 0);
                if (null != var2) {
                  RichTextWidget.field_O = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("fs_button_members", 0);
                if (var2 != null) {
                  RadialSelectorWidget.field_M = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("fs_unavailable", 0);
                if (null != var2) {
                  QuickChatPhraseDefinition.field_x = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("fs_unavailable_try_signed_applet", 0);
                if (var2 != null) {
                  LoadingMessageSupport.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("fs_focus", 0);
                if (null != var2) {
                  HuffmanDecoder.field_c = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("fs_focus_or_resolution", 0);
                if (null != var2) {
                  PcmOutputWorker.field_e = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("fs_timeout", 0);
                if (var2 != null) {
                  TrigonometricLookupTables.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("fs_button_tryagain", 0);
                if (var2 != null) {
                  GameSubmissionPackets.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("graphics_ui_fs_countdown", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mb_caption_title", 0);
                if (null != var2) {
                  ContextualRuntimeException.field_d = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mb_including_gamename", 0);
                if (var2 != null) {
                  NetworkArchiveRequest.field_B = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mb_full_access_1", 0);
                if (null != var2) {
                  IterableNodeHashTable.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mb_full_access_2", 0);
                if (null != var2) {
                  ResizableModalDialog.field_Y = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mb_achievement_count_1", 0);
                if (var2 != null) {
                  NetworkGameClient.field_w = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mb_achievement_count_2", 0);
                if (null != var2) {
                  CorrectedClock.field_i = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mb_exclusive_1", 0);
                if (null != var2) {
                  MidiPcmStream.field_N = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mb_exclusive_2", 0);
                if (var2 != null) {
                  Cp1252BufferSupport.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("me_extra_benefits", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("hs_friend_tip", 0);
                if (null != var2) {
                  ArchiveContainerDecoder.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("hs_friend_tip_multi", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("hs_mode_name,0", 0);
                if (var2 != null) {
                  GameDataReplySupport.field_b[0] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("hs_mode_name,1", 0);
                if (null != var2) {
                  GameDataReplySupport.field_b[1] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("hs_mode_name,2", 0);
                if (var2 != null) {
                  GameDataReplySupport.field_b[2] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rating_mode_name,0", 0);
                if (null != var2) {
                  DequeWidgetContainer.field_B[0] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rating_mode_name,1", 0);
                if (var2 != null) {
                  DequeWidgetContainer.field_B[1] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rating_mode_long_name,0", 0);
                if (var2 != null) {
                  Bzip2State.field_e[0] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("rating_mode_long_name,1", 0);
                if (var2 != null) {
                  Bzip2State.field_e[1] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("graphics_config_fixed_size", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("graphics_config_resizable", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("graphics_config_fullscreen", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("graphics_config_done", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("graphics_config_apply", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("graphics_config_title", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("graphics_config_instruction", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("graphics_config_need_memory", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("pleasewait_dotdotdot", 0);
                if (null != var2) {
                  RichTextWidget.field_L = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("serviceunavailable", 0);
                if (null != var2) {
                  ArchiveContainerDecoder.field_e = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var3 = -82 / ((54 - param1) / 58);
                var2 = LoginHandshakeValue.readNamedTextResource("createtouse", 0);
                if (var2 != null) {
                  KeyboardSnapshotSupport.field_b = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("achievementsoffline", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("warning", 0);
                if (null != var2) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("DEFAULT_PLAYER_NAME", 0);
                if (var2 != null) {
                  DebouncedFieldValidator.field_a = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin1", 0);
                if (null != var2) {
                  ResizableModalDialog.field_X = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin2,1", 0);
                if (null != var2) {
                  AppletCanvasState.field_a[1] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin2,2", 0);
                if (null != var2) {
                  AppletCanvasState.field_a[2] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin2,3", 0);
                if (null != var2) {
                  AppletCanvasState.field_a[3] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin2,4", 0);
                if (var2 != null) {
                  AppletCanvasState.field_a[4] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin2,5", 0);
                if (null != var2) {
                  AppletCanvasState.field_a[5] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin2,6", 0);
                if (var2 != null) {
                  AppletCanvasState.field_a[6] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin2,7", 0);
                if (null != var2) {
                  AppletCanvasState.field_a[7] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin3,1", 0);
                if (null != var2) {
                  GameSubmissionPackets.field_c[1] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin3,2", 0);
                if (var2 != null) {
                  GameSubmissionPackets.field_c[2] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin3,3", 0);
                if (null != var2) {
                  GameSubmissionPackets.field_c[3] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin3,4", 0);
                if (null != var2) {
                  GameSubmissionPackets.field_c[4] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin3,5", 0);
                if (var2 != null) {
                  GameSubmissionPackets.field_c[5] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin3,6", 0);
                if (var2 != null) {
                  GameSubmissionPackets.field_c[6] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin3,7", 0);
                if (var2 != null) {
                  GameSubmissionPackets.field_c[7] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("discard", 0);
                if (var2 != null) {
                  StrongCacheEntry.field_y = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin4,1", 0);
                if (null != var2) {
                  ArchiveProvider.field_a[1] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin4,2", 0);
                if (var2 != null) {
                  ArchiveProvider.field_a[2] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin4,3", 0);
                if (var2 != null) {
                  ArchiveProvider.field_a[3] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin4,4", 0);
                if (null != var2) {
                  ArchiveProvider.field_a[4] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin4,5", 0);
                if (var2 != null) {
                  ArchiveProvider.field_a[5] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin4,6", 0);
                if (null != var2) {
                  ArchiveProvider.field_a[6] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin4,7", 0);
                if (var2 != null) {
                  ArchiveProvider.field_a[7] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin_notloggedin", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin_alternate,1", 0);
                if (null != var2) {
                  LabeledWidgetContainer.field_N[1] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin_alternate,2", 0);
                if (var2 != null) {
                  LabeledWidgetContainer.field_N[2] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin_alternate,3", 0);
                if (null != var2) {
                  LabeledWidgetContainer.field_N[3] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin_alternate,4", 0);
                if (null != var2) {
                  LabeledWidgetContainer.field_N[4] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin_alternate,5", 0);
                if (null != var2) {
                  LabeledWidgetContainer.field_N[5] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin_alternate,6", 0);
                if (var2 != null) {
                  LabeledWidgetContainer.field_N[6] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("mustlogin_alternate,7", 0);
                if (var2 != null) {
                  LabeledWidgetContainer.field_N[7] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("subscription_cost_monthly,0", 0);
                if (null != var2) {
                  SoundCache.field_g[0] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("subscription_cost_monthly,1", 0);
                if (var2 != null) {
                  SoundCache.field_g[1] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("subscription_cost_monthly,2", 0);
                if (var2 != null) {
                  SoundCache.field_g[2] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("subscription_cost_monthly,3", 0);
                if (var2 != null) {
                  SoundCache.field_g[3] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("subscription_cost_monthly,4", 0);
                if (var2 != null) {
                  SoundCache.field_g[4] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("subscription_cost_monthly,5", 0);
                if (null != var2) {
                  SoundCache.field_g[5] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("subscription_cost_monthly,6", 0);
                if (var2 != null) {
                  SoundCache.field_g[6] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("subscription_cost_monthly,7", 0);
                if (var2 != null) {
                  SoundCache.field_g[7] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("subscription_cost_monthly,8", 0);
                if (null != var2) {
                  SoundCache.field_g[8] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("subscription_cost_monthly,9", 0);
                if (null != var2) {
                  SoundCache.field_g[9] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("subscription_cost_monthly,10", 0);
                if (var2 != null) {
                  SoundCache.field_g[10] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("subscription_cost_monthly,11", 0);
                if (var2 != null) {
                  SoundCache.field_g[11] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("subscription_cost_monthly,12", 0);
                if (null != var2) {
                  SoundCache.field_g[12] = Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                var2 = LoginHandshakeValue.readNamedTextResource("sentence_separator", 0);
                if (var2 != null) {
                  Cp1252TextDecoder.decodeCp1252Bytes(0, var2);
                }
                LoginMethodCookie.field_e = null;
            }
            void run() {
                var4 = fleas.field_A ? 1 : 0;
                try {
                  loadLoginLobbyAndChatText();
                  if (finished) return;
                  loadAccountFormsAndLoadingText();
                  if (finished) return;
                  loadMatchDisplayAndMembershipText();
                  if (finished) return;
                } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var2_ref = decompiledCaughtException;
                  stackIn_2610_0 = (RuntimeException) (var2_ref);
                  stackIn_2610_1 = new StringBuilder().append("je.BA(");
                  if (param0 == null) {
                    stackIn_2611_2 = "null";
                  } else {
                    stackIn_2611_2 = "{...}";
                  }
                  throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_2610_0), ((StringBuilder) (Object) stackIn_2610_1).append(stackIn_2611_2).append(',').append(param1).append(')').toString());
                }
                if (var4 != 0) {
                  stackIn_2619_0 = (!GameAppletShell.field_e);
                  GameAppletShell.field_e = stackIn_2619_0;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    final boolean takeFocus(UiComponent param0, int param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 >= -26) {
            this.field_K = (FieldValidator) null;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("je.A(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    final void drawWidget(int param0, int param1, boolean param2, int param3) {
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        RgbSprite var7 = null;
        LoginPacketSupport var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        RgbSprite var7Lifetime1;
        RgbSprite var7Lifetime2;
        var11 = fleas.field_A ? 1 : 0;
        try {
          super.drawWidget(param0, param1, param2, param3);
          if (param3 != 0) {
            return;
          }
          var5_int = (this.field_u >> 1) + (param1 + this.field_y);
          var6 = param0 + (this.field_z + (this.field_j >> 1));
          var8 = this.field_K.getValidationStatus(false);
          if (AppletSettingsSupport.field_b == var8 ||
            var8 == ArchiveNetworkClient.field_e) {
            var7 = GameMenuController.field_h[0];
            var9 = var7.field_x << 1;
            var10 = var7.field_r << 1;
            if (GameAudioResources.field_c == null ||
              !(GameAudioResources.field_c.field_w >= var9) ||
              !(var10 <= GameAudioResources.field_c.field_t)) {
              GameAudioResources.field_c = new RgbSprite(var9, var10);
              TextFieldValidator.pushSpriteRasterTarget(GameAudioResources.field_c, 45);
              if (var11 != 0) {
                TextFieldValidator.pushSpriteRasterTarget(GameAudioResources.field_c, 45);
                SoftwareRasterizer.clearRaster();
              }
            } else {
              TextFieldValidator.pushSpriteRasterTarget(GameAudioResources.field_c, 45);
              SoftwareRasterizer.clearRaster();
            }
            var7.drawRotatedAbout(112, 144, var7.field_x << 4, var7.field_r << 4, -this.field_L << 10, 4096);
            AwardListRequest.restoreSavedRasterState(-80);
            GameAudioResources.field_c.drawAdditive(var5_int - var7.field_x, var6 - var7.field_r, 256);
            if (var11 == 0) {
              return;
            }
          }
          if (LabeledWidgetContainer.field_K != var8) {
            if (var8 != SocketConnector.field_b) {
              return;
            }
            var7Lifetime1 = GameMenuController.field_h[1];
            var7Lifetime1.drawAdditive(-(var7Lifetime1.field_w >> 1) + var5_int, var6 - (var7Lifetime1.field_t >> 1), 256);
            if (var11 == 0) {
              return;
            }
          }
          var7Lifetime2 = GameMenuController.field_h[2];
          var7Lifetime2.drawAdditive(-(var7Lifetime2.field_w >> 1) + var5_int, var6 - (var7Lifetime2.field_t >> 1), 256);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var5), "je.E(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final String getTooltipText(int param0) {
        RuntimeException var2 = null;
        String stackIn_7_0 = null;
        Object stackIn_9_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 4) {
            this.getTooltipText(97);
          }
          if (this.field_x) {
            stackIn_7_0 = this.field_K.getValidationMessage(90);
            return stackIn_7_0;
          }
          stackIn_9_0 = null;
          return (String) (stackIn_9_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var2), "je.U(" + param0 + ')');
        }
    }

    ValidationStatusIcon(FieldValidator param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_K = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("je.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
        field_M = new EmailValidationError();
        field_P = new LoginProtocolState();
        field_N = new int[8192];
    }
}
