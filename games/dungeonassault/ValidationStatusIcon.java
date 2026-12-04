/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidationStatusIcon extends InteractiveWidget {
    static String field_K;
    static String field_L;
    private int field_O;
    static String field_N;
    static int field_I;
    private FieldValidator field_M;
    static String field_J;

    public static void clearLocalizationLoaderStatics(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          field_J = null;
          field_N = null;
          field_K = null;
          if (param0 != 124) {
            field_J = (String) null;
          }
          field_L = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var1), "ng.C(" + param0 + ')');
        }
    }

    final void updatePointer(int param0, int param1, UiWidget param2, boolean param3) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_O = this.field_O + 1;
          super.updatePointer(param0, param1, param2, param3);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("ng.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param3).append(')').toString());
        }
    }

    final String getTooltipText(byte param0) {
        RuntimeException var2 = null;
        String stackIn_4_0 = null;
        String stackIn_7_0 = null;
        Object stackIn_9_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_u) {
            stackIn_4_0 = this.field_M.getValidationMessage(true);
            return stackIn_4_0;
          }
          if (param0 >= 3) {
            stackIn_9_0 = null;
            return (String) (stackIn_9_0);
          }
          stackIn_7_0 = (String) null;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "ng.D(" + param0 + ')');
        }
    }

    final static void loadSharedInterfaceText(int param0, ResourceArchive param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2626_0;
            StringBuilder stackIn_2626_1;
            String stackIn_2627_2;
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
                this.stackIn_2626_0 = null;
                this.stackIn_2626_1 = null;
                this.stackIn_2627_2 = null;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                ArchiveNetworkClient.field_b = param1;
                var2 = ClientSecureRandomState.readNamedGameTextBytes("loginm3", param0 ^ -27018);
                if (var2 != null) {
                  ClientWidgetTheme.field_r = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("loginm2", 45);
                if (null != var2) {
                  RaiderDetailsTooltip.field_l = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("loginm1", 100);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("idlemessage20min", param0 + 27178);
                if (null != var2) {
                  ResizableModalDialog.field_V = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("error_js5crc", param0 ^ -27057);
                if (var2 != null) {
                  InteractiveWidget.field_D = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("error_js5io", 116);
                if (var2 != null) {
                  OverheadDungeonViewport.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("error_js5connect_full", 111);
                if (var2 != null) {
                  ChatHistory.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("error_js5connect", 124);
                if (null != var2) {
                  ClientException.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("login_gameupdated", 73);
                if (var2 != null) {
                  ScrollableWidgetContainer.field_W = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_unable", 70);
                if (var2 != null) {
                  DebouncedFieldValidator.field_f = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_ineligible", 70);
                if (null != var2) {
                  LinearSliderRenderer.field_l = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("usernameprompt", 110);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("passwordprompt", 115);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("andagainprompt", param0 + 27214);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("ticketing_read", 53);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("ticketing_ignore", 122);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("ticketing_oneunread", 79);
                if (null != var2) {
                  WidgetTransitionPhase.field_g = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("ticketing_xunread", 127);
                if (var2 != null) {
                  AchievementIconEntry.field_j = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("ticketing_gotowebsite", param0 + 27194);
                if (null != var2) {
                  ArchiveProvider.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("ticketing_waitingformessages", 67);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_chat_on", 67);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_chat_friends", 51);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_chat_off", param0 ^ -27010);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_chat_lobby", 88);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_chat_public", param0 + 27141);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_chat_ignore", param0 ^ -27012);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_chat_tips", 117);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_chat_game", 76);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_chat_private", 49);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_x_entered_game", 106);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_x_joined_your_game", 120);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_x_entered_other_game", param0 ^ -27060);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_x_left_lobby", 126);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_x_lost_con", 99);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_x_cannot_join_full", 84);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_x_cannot_join_inprogress", 102);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_x_declined_invite", param0 ^ -27129);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_x_withdrew_request", 96);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_x_removed", 79);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_x_dropped_out", 48);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_entered_other_game", 124);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_game_is_full", 66);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_game_has_started", 57);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_you_declined_invite", 88);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_invite_withdrawn", param0 ^ -27044);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_request_declined", 74);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_request_withdrawn", 70);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_all_players_have_left", 104);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_lobby_name", 44);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_lobby_rating", 119);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_lobby_friend_add", 127);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_lobby_friend_rm", 63);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_lobby_name_add", param0 + 27129);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_lobby_name_rm", 49);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_lobby_location", 120);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_gamelist_all_games", 46);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_gamelist_status", 122);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_gamelist_owner", 72);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_gamelist_players", param0 + 27212);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_gamelist_avg_rating", 115);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_gamelist_options", 46);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_gamelist_elapsed_time", 47);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_play_rated", 63);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_create_unrated", 55);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_options", 76);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_options_whocanjoin", 118);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_options_players", 46);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_options_dontmind", 66);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_options_allow_spectate", 84);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                if (param0 != -27088) {
                  ValidationStatusIcon.exitFullscreenFrame((PlatformTaskDispatcher) null, 86, (java.awt.Frame) null);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_options_ratedgametype", 120);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("yes", param0 + 27147);
                if (var2 != null) {
                  ClientSoundAndTextSupport.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("no", 69);
                if (var2 != null) {
                  SocketConnector.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_invite_players", 105);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("close", 107);
                if (var2 != null) {
                  MeshRenderTables.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("add_x_to_friends", 64);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("add_x_to_ignore", 93);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rm_x_from_friends", 98);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rm_x_from_ignore", 116);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("send_pm_to_x", 75);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("send_qc_to_x", 95);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("send_pm", 49);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("invite_accept_xs_game", 44);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("invite_decline_xs_game", 79);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("join_xs_game", 117);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("join_request_xs_game", param0 ^ -27061);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("join_withdraw_request_xs_game", 77);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_gameopt_kick_x_from_this_game", 104);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_gameopt_withdraw_invite_to_x", 127);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_gameopt_accept_x_into_game", 79);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_gameopt_reject_x_from_game", 41);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_gameopt_invite_x_to_game", 118);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("report_x_for_abuse", 54);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unable_to_send_message_password_a", param0 + 27168);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unable_to_send_message_password_b", param0 + 27205);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_chat_lobby_show_all", 50);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_chat_lobby_friends_only", 55);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_chat_lobby_friends", 119);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_chat_lobby_hide", param0 + 27199);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_chat_game_show_all", 68);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_chat_game_friends_only", 107);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_chat_game_friends", param0 + 27149);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_chat_game_hide", 71);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_chat_pm_show_all", 81);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_chat_pm_friends_only", 107);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_chat_pm_friends", 86);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mu_chat_invisible_and_silent_mode", 106);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("you_have_been_removed_from_xs_game", 103);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("your_rating_is_x", param0 + 27210);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("you_are_on_x_server", param0 + 27171);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rated_game", 81);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unrated_game", 42);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rated_game_tips", 98);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("searching_for_opponent_singular", param0 ^ -27056);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("searching_for_opponents_plural", 91);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("find_opponent_singular", 49);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("find_opponents_plural", 64);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rated_game_tips_setup_singular", 92);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rated_game_tips_setup_plural", 58);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("waiting_to_start_hint", 53);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("your_game", 102);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("game_full", 64);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("join_requests_one", param0 + 27214);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("join_requests_many", param0 + 27190);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("xs_game", 51);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("waiting_for_x_to_start_game", param0 ^ -27026);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("game_options_changed", 112);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("players_x_of_y", 63);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("message_lobby", 79);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("quickchat_lobby", 54);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("message_game", param0 ^ -27014);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("message_team", 59);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("quickchat_game", 74);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("kick", 103);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("inviting_x", 116);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("x_wants_to_join", 103);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("accept", 64);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("reject", 126);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("invite", 116);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("status_concluded", param0 ^ -27070);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("status_spectate", 101);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("status_playing", 42);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("status_join", 97);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("status_private", 68);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("status_full", 98);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("players_in_game", 115);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("you_are_invited_to_xs_game", 58);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("asking_to_join_xs_game", 124);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("who_can_join", 52);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("you_can_join", 60);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("you_can_ask_to_join", 52);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("you_cannot_join_in_progress", param0 ^ -27123);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("you_can_spectate", 82);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("you_can_not_spectate", 107);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("spectate_xs_game", 78);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("hide_players_in_xs_game", param0 ^ -27056);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("show_players_in_xs_game", 87);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("connecting_to_friend_server_twoline", 63);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("loading", 97);
                if (var2 != null) {
                  RenownRankingsScreen.field_t = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("offline", 48);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("multiconst_invite_only", param0 + 27161);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("multiconst_clan", 61);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("multiconst_friends", 78);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("multiconst_similar_rating", 89);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("multiconst_open", 118);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("no_options_available", 126);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("reportabuse", param0 + 27215);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("presstabtochat", 126);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("pressf10toquickchat", param0 + 27150);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("dob_chatdisabled", 49);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("dob_enterforchat", param0 ^ -27034);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("tab_hidechattemporarily", param0 + 27209);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("esc_cancelprivatemessage", 87);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("esc_cancelthisline", 69);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("privatequickchat_from_x", 80);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("privatequickchat_to_x", 96);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("privatechat_blankarea_explanation", 98);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("publicchat_unavailable_ratedgame", 91);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("privatechat_friend_offline", 90);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("privatechat_friend_notlisted", 111);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("chatviewscrolledup", 67);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("thisisrunescapeclan", 56);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("thisisrunescapeclan_notowner", 102);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("runescapeclan", 103);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rated_membersonly", param0 + 27178);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_membersonly", 115);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_1moreratedgame", 79);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_moreratedgames", 123);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_needrating", 61);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_unratedonly", param0 + 27166);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_notunlocked", param0 + 27165);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_cannotbecombined1", 102);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_cannotbecombined2", param0 ^ -27045);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_playernotmember", 116);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_younotmember", param0 ^ -27067);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_playerneedsrating", 73);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_youneedrating", param0 + 27150);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_playerneedsratedgames", 91);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_youneedratedgames", 96);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_playerneeds1ratedgame", param0 ^ -27136);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_youneed1ratedgame", 49);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_playerhasntunlocked", 61);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_youhaventunlocked", 76);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_trychanging1", param0 ^ -27045);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_trychanging2", param0 ^ -27050);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_needchanging1", 47);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_needchanging2", param0 + 27215);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_mightchange", 110);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_playersdontqualify", 104);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_playersdontqualify_selectgametab", 53);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_unselectedoptions", param0 + 27182);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_pleaseselectoption1", 126);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_pleaseselectoption2", param0 + 27213);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_badnumplayers", 88);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_inviteplayers_or_trychanging1", 60);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_inviteplayers_or_trychanging2", 42);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_novalidcombos", 124);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameopt_pleasetrychanging", 76);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("ra_title", 46);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("ra_mutethisplayer", 78);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("ra_suggestmute", 62);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("ra_intro", param0 + 27152);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("ra_intro_no_name", 91);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("ra_explanation", param0 ^ -27134);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rule_pillar_0", param0 ^ -27106);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rule_0_0", param0 + 27152);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rule_0_1", 57);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rule_0_2", 101);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rule_0_3", 69);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rule_0_4", param0 ^ -27030);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rule_0_5", 126);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rule_pillar_1", 82);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rule_1_0", 81);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rule_1_1", 84);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rule_1_2", param0 ^ -27108);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rule_1_3", param0 + 27176);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rule_1_4", 53);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rule_pillar_2", param0 ^ -27065);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rule_2_0", param0 + 27150);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rule_2_1", param0 + 27155);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rule_2_2", param0 ^ -27071);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("createafreeaccount", 97);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("cancel", 78);
                if (null != var2) {
                  Bzip2State.field_v = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("pleaselogintoplay", 72);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("pleaselogin", 99);
                if (var2 != null) {
                  RichTextWidget.field_Q = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("pleaselogin_member", 88);
                if (null != var2) {
                  FixedPointVector3.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("invaliduserorpass", 86);
                if (var2 != null) {
                  RaidPartySelectionDialog.field_s = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("pleasetryagain", 61);
                if (null != var2) {
                  MusicPatch.field_t = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("pleasereenterpass", 71);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("playfreeversion", 50);
                if (var2 != null) {
                  NodeHashTableIterator.field_f = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("reloadgame", 104);
                if (var2 != null) {
                  InsetIconLabelRenderer.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("toserverlist", 84);
                if (var2 != null) {
                  RaidActionResult.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("tocustomersupport", param0 ^ -27135);
                if (null != var2) {
                  TextFieldValidator.field_i = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("changedisplayname", param0 ^ -27126);
                if (null != var2) {
                  LogoMeshDecoder.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                var2 = ClientSecureRandomState.readNamedGameTextBytes("returntohomepage", 125);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("justplay", param0 + 27139);
                if (var2 != null) {
                  DungeonAssetInitialization.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("justplay_excl", 52);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("login", param0 + 27196);
                if (var2 != null) {
                  CachedResourceArchiveFactory.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("goback", 78);
                if (var2 != null) {
                  MultiStateSpriteButton.field_I = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("otheroptions", param0 + 27194);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("proceed", 96);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("connectingtoserver", 73);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("pleasewait", param0 + 27204);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("logging_in", 125);
                if (null != var2) {
                  MembershipStartupResources.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("reconnect", param0 + 27153);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("backtoerror", 121);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("pleasecheckinternet", 51);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("attemptingtoreconnect", 96);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("connectionlost_reconnecting", 40);
                if (var2 != null) {
                  ProxySocketConnector.field_o = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("connectionlost_withreason", param0 + 27171);
                if (var2 != null) {
                  DraggableWidgetContainer.field_G = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("passwordverificationrequired", 106);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("invalidpass", 94);
                if (null != var2) {
                  DungeonLocalizationResources.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("retry", 116);
                if (null != var2) {
                  ByteArrayPoolSupport.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("back", 102);
                if (null != var2) {
                  DisplayNameSelectionPanel.field_O = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("exitfullscreenmode", param0 ^ -27025);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("quittowebsite", param0 + 27163);
                if (var2 != null) {
                  DungeonOverviewScreen.field_u = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("connectionrestored", 100);
                if (var2 != null) {
                  DungeonImageButton.field_J = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("warning_ifyouquit", 108);
                if (null != var2) {
                  DungeonImageButton.field_D = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("warning_ifyouquitorleavepage", 121);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("resubscribe_withoutlosing_fs", 78);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("resubscribe_withoutlosing", 114);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("customersupport_withoutlosing_fs", 66);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("customersupport_withoutlosing", 82);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("js5help_withoutlosing_fs", 90);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("js5help_withoutlosing", param0 + 27181);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("checkinternet_withoutlosing_fs", 115);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("checkinternet_withoutlosing", param0 + 27173);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_intro", 77);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_sameaccounttip_unnamed", 126);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("dateofbirthprompt", 58);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("fetchingcountrylist", 110);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("countryprompt", 48);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("countrylisterror", 123);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("theonlypersonalquestions", 91);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_submittingdata", param0 ^ -27014);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("check", param0 + 27152);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_pleasechooseausername", 54);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_usernameblurb", 74);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("checkingavailability", 42);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("checking", 83);
                if (null != var2) {
                  ProgressLookupRequest.field_k = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_namealreadytaken", 83);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_sameaccounttip_named", param0 ^ -27122);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_nosuggestions", 97);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_alternativelygoback", 63);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_available", 58);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_willnowshowtermsandconditions", 74);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("fetchingterms", param0 ^ -27037);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("termserror", 70);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_iagree", 76);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_idisagree", 56);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_pleasescrolldowntoaccept", 66);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_linkaddress", 94);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("openinpopupwindow", 114);
                if (var2 != null) {
                  ByteArrayPoolSupport.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create", 65);
                if (var2 != null) {
                  ConnectionStage.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_pleasechooseapassword", 100);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_passwordblurb", 106);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_nevergivepassword", 66);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("creatingyouraccount", param0 ^ -27036);
                if (null != var2) {
                  RaidPartySelectionState.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_youmustaccept", param0 ^ -27106);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_passwordsdifferent", 89);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_success", 71);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("day", 102);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("month", 123);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("year", 77);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("monthnames,0", param0 ^ -27071);
                if (var2 != null) {
                  GouraudTriangleDrawing.field_e[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("monthnames,1", 76);
                if (null != var2) {
                  GouraudTriangleDrawing.field_e[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("monthnames,2", 57);
                if (null != var2) {
                  GouraudTriangleDrawing.field_e[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("monthnames,3", param0 ^ -27070);
                if (var2 != null) {
                  GouraudTriangleDrawing.field_e[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("monthnames,4", param0 ^ -27070);
                if (var2 != null) {
                  GouraudTriangleDrawing.field_e[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("monthnames,5", 46);
                if (null != var2) {
                  GouraudTriangleDrawing.field_e[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("monthnames,6", param0 + 27186);
                if (var2 != null) {
                  GouraudTriangleDrawing.field_e[6] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("monthnames,7", 73);
                if (var2 != null) {
                  GouraudTriangleDrawing.field_e[7] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("monthnames,8", 45);
                if (null != var2) {
                  GouraudTriangleDrawing.field_e[8] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("monthnames,9", 69);
                if (null != var2) {
                  GouraudTriangleDrawing.field_e[9] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("monthnames,10", 65);
                if (var2 != null) {
                  GouraudTriangleDrawing.field_e[10] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("monthnames,11", param0 + 27138);
                if (null != var2) {
                  GouraudTriangleDrawing.field_e[11] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_welcome", param0 ^ -27058);
                if (var2 != null) {
                  AgeValidator.field_q = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_u13_welcome", 41);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_createanaccount", 55);
                if (null != var2) {
                  BoundedRandomAccessFile.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_username", 114);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_displayname", 116);
                if (var2 != null) {
                  WeightedCacheEntry.field_B = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_password", 56);
                if (null != var2) {
                  RaidPartySelectionDialog.field_r = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_password_confirm", 85);
                if (var2 != null) {
                  DungeonRoomPreviewState.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_email", param0 + 27138);
                if (null != var2) {
                  ClientSoundAndTextSupport.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_email_confirm", 62);
                if (null != var2) {
                  RaiderTypeDefinitions.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_age", 82);
                if (null != var2) {
                  ScaledAnimationFrameCache.field_o = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_u13_email", 100);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_u13_email_confirm", 99);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_dob", 119);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_country", 89);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_alternatives_header", 90);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_alternatives_select", 72);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_suggestions", param0 + 27155);
                if (var2 != null) {
                  AlternateUsernameLoginCredentials.field_p = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_more_suggestions", 98);
                if (null != var2) {
                  RaidRankingsQueue.field_i = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_select_alternative", 77);
                if (null != var2) {
                  SectorCacheStore.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_optin_news", 45);
                if (null != var2) {
                  SaveChangesDialog.field_q = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_agreeterms", param0 ^ -27135);
                if (var2 != null) {
                  MenuSelectionInput.field_h = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_u13terms", 94);
                if (var2 != null) {
                  AchievementDisplayState.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("login_username_email", 84);
                if (null != var2) {
                  RoomConstructionOptionWidget.field_T = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("login_username", 111);
                if (var2 != null) {
                  ContentTransitionDialog.field_ub = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("login_email", 76);
                if (var2 != null) {
                  DisplayNameAvailabilityCheck.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("login_username_tooltip", 74);
                if (var2 != null) {
                  DungeonWidget.field_y = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("login_password_tooltip", 58);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("login_login_tooltip", 122);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("login_create_tooltip", 122);
                if (null != var2) {
                  RaiderSelectionWidget.field_U = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("login_justplay_tooltip", 123);
                if (null != var2) {
                  InsetIconLabelRenderer.field_n = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("login_back_tooltip", 120);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("login_no_displayname", 125);
                if (null != var2) {
                  PasswordValidator.field_q = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_username_tooltip", 113);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_username_hint", 89);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_displayname_tooltip", 51);
                if (var2 != null) {
                  ByteStorage.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_displayname_hint", 59);
                if (null != var2) {
                  StateStyledWidget.field_z = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_password_tooltip", 122);
                if (var2 != null) {
                  FindDragonDialog.field_t = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_password_hint", 97);
                if (var2 != null) {
                  AccountCreationFlow.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_password_confirm_tooltip", param0 + 27141);
                if (var2 != null) {
                  UiWidget.field_p = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_email_tooltip", 75);
                if (var2 != null) {
                  MasteryOrbWidget.field_Q = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_email_confirm_tooltip", 53);
                if (null != var2) {
                  PcmOutputWorker.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_age_tooltip", 86);
                if (var2 != null) {
                  AccountServiceResult.field_h = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_optin_news_tooltip", 90);
                if (var2 != null) {
                  AnimatedTooltipDisplay.field_h = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_u13_email_tooltip", 54);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_u13_email_confirm_tooltip", 125);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_dob_tooltip", 58);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_country_tooltip", 71);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_optin_tooltip", 66);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_continue", 91);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_username_unavailable", 48);
                if (null != var2) {
                  MainMenuTitleArtwork.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_username_available", 64);
                if (var2 != null) {
                  field_N = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_alert_namelength", param0 + 27197);
                if (null != var2) {
                  ContentTransitionDialog.field_zb = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_alert_namechars", 120);
                if (null != var2) {
                  DisplayNameAvailabilityCheck.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_alert_nameleadingspace", param0 ^ -27136);
                if (null != var2) {
                  ClientSocialListSupport.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_alert_doublespace", 102);
                if (var2 != null) {
                  SecondaryNodeDequeIterator.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_alert_passchars", 120);
                if (var2 != null) {
                  QuickChatParameterType.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_alert_passrepeated", param0 ^ -27058);
                if (var2 != null) {
                  RenownRankingEntry.field_k = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_alert_passlength", param0 + 27138);
                if (null != var2) {
                  TextTemplateVariables.field_j = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_alert_passcontainsname", 125);
                if (null != var2) {
                  RaidPartySelectionState.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_alert_passcontainsemail", param0 ^ -27056);
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_x = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_alert_passcontainsname_partial", 96);
                if (var2 != null) {
                  DungeonMaskArtwork.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_alert_checkname", 90);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_alert_invalidemail", 116);
                if (null != var2) {
                  BoundedRandomSupport.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_alert_email_unavailable", 122);
                if (null != var2) {
                  CombatState.field_n = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_alert_invaliddate", param0 ^ -27037);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_alert_invalidage", 95);
                if (var2 != null) {
                  LogoMeshMaterial.field_f = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_alert_yearrange", 48);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_alert_mismatch", 126);
                if (null != var2) {
                  DirectByteStorage.field_j = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_passwordvalid", 84);
                if (var2 != null) {
                  KeyboardQueueState.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_emailvalid", 106);
                if (var2 != null) {
                  DungeonTraversalAndSoundSupport.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("create_account_success", 46);
                if (null != var2) {
                  IntrusiveNodeHashTable.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("invalid_name", 56);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("cannot_add_yourself", 78);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unable_to_add_friend", param0 + 27144);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unable_to_add_ignore", 96);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unable_to_delete_friend", 74);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unable_to_delete_ignore", 93);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("friendlistfull", 47);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("friendlistdupe", 105);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("friendnotfound", param0 ^ -27129);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("ignorelistfull", 61);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("ignorelistdupe", 120);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("ignorenotfound", 67);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("removeignorefirst", param0 ^ -27068);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("removefriendfirst", 54);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("enterfriend_add", 124);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("enterfriend_del", 115);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("enterignore_add", 89);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("enterignore_del", 53);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("text_removed_from_game", 78);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("text_lobby_pleaselogin_free", param0 + 27173);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("opengl", 101);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("sse", 112);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("purejava", param0 ^ -27041);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("waitingfor_graphics", param0 ^ -27105);
                if (var2 != null) {
                  SpriteFrameSkin.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("waitingfor_models", 45);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("waitingfor_fonts", param0 + 27170);
                if (null != var2) {
                  ModalDialog.field_L = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("waitingfor_soundeffects", param0 + 27191);
                if (var2 != null) {
                  LoginDialogState.field_h = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("waitingfor_music", 45);
                if (var2 != null) {
                  SecondaryNodeDequeIterator.field_f = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("waitingfor_instruments", param0 + 27159);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("waitingfor_levels", param0 ^ -27056);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("waitingfor_extradata", 46);
                if (var2 != null) {
                  NanoFrameTimer.field_m = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("waitingfor_languages", 110);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("waitingfor_textures", 40);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("waitingfor_animations", param0 + 27165);
                if (null != var2) {
                  StripedProgressWidget.field_L = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("loading_graphics", 93);
                if (var2 != null) {
                  AnimatedTooltipDisplay.field_w = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("loading_models", 67);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("loading_fonts", param0 + 27183);
                if (var2 != null) {
                  ClientSoundAndTextSupport.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("loading_soundeffects", param0 + 27193);
                if (null != var2) {
                  StableScreenAssets.field_k = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("loading_music", 57);
                if (null != var2) {
                  LabeledWidgetContainer.field_P = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("loading_instruments", param0 + 27129);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("loading_levels", 84);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("loading_extradata", 62);
                if (null != var2) {
                  ProgressLookupRequest.field_m = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("loading_languages", param0 + 27179);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("loading_textures", 68);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("loading_animations", param0 ^ -27030);
                if (null != var2) {
                  ChatMessageBuffer.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unpacking_graphics", param0 ^ -27042);
                if (var2 != null) {
                  DungeonGridDimensions.field_i = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unpacking_models", param0 ^ -27058);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unpacking_soundeffects", 78);
                if (var2 != null) {
                  SavedRasterState.field_s = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unpacking_music", param0 + 27149);
                if (null != var2) {
                  CurrentRaidView.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unpacking_levels", 46);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unpacking_languages", 86);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unpacking_animations", 71);
                if (null != var2) {
                  AgeValidator.field_n = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unpacking_toolkit", 62);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("instructions", 108);
                if (null != var2) {
                  QueuedBinaryServiceSubmission.field_m = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("tutorial", param0 ^ -27022);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("playtutorial", 89);
                if (var2 != null) {
                  DecodedSpritePixelBuffers.field_k = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("sound_colon", 85);
                if (null != var2) {
                  VerticalScrollbar.field_B = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("music_colon", 91);
                if (var2 != null) {
                  HuffmanDecoder.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("fullscreen", 48);
                if (var2 != null) {
                  DungeonAssetInitialization.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("screensize", 108);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("highscores", 93);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rankings", param0 ^ -27014);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("achievements", param0 + 27144);
                if (var2 != null) {
                  ConnectionStage.field_g = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("achievementsthisgame", 73);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("achievementsthissession", 65);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("watchintroduction", param0 + 27157);
                if (null != var2) {
                  ArchiveRequest.field_y = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("quit", 117);
                if (null != var2) {
                  LoginIdentifier.field_h = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("login_createaccount", 99);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("tohighscores", 110);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("returntomainmenu", param0 + 27180);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("returntopausemenu", param0 + 27174);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("returntooptionsmenu_notpaused", 101);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mainmenu", param0 + 27157);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("pausemenu", 102);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("optionsmenu_notpaused", 40);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("menu", 125);
                if (null != var2) {
                  LoginDialogState.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("selectlevel", param0 ^ -27036);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("nextlevel", 107);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("startgame", 96);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("newgame", 61);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("resumegame", param0 ^ -27033);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("resumetutorial", 41);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("skip", 82);
                if (var2 != null) {
                  DequeWidgetContainer.field_E = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("skiptutorial", 43);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("skipending", param0 ^ -27072);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("restartlevel", 126);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("endtest", 112);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("endgame", 70);
                if (var2 != null) {
                  RaidTargetSelectionState.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("endtutorial", 95);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("ok", 81);
                if (var2 != null) {
                  DebouncedFieldValidator.field_g = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("on", 86);
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                if (null != var2) {
                  Bzip2State.field_k = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("off", 47);
                if (null != var2) {
                  LayeredWidgetTreeNode.field_Kb = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("previous", 82);
                if (null != var2) {
                  PlayerDungeonProfile.field_E = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("prev", param0 ^ -27136);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("next", 42);
                if (null != var2) {
                  ArchiveLoadStep.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("graphics_colon", param0 + 27149);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("hotseatmultiplayer", 73);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("entermultiplayerlobby", 78);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("singleplayergame", 113);
                if (null != var2) {
                  DungeonSoundEffectPlayback.field_q = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("returntogame", 72);
                if (null != var2) {
                  DisplayNameAvailabilityCheck.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("endgameresign", 118);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("offerdraw", 98);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("canceldraw", 46);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("acceptdraw", 122);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("resign", 109);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("returntolobby", 103);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("cont", 106);
                if (null != var2) {
                  DungeonViewSettings.field_Jb = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("continue_spectating", 60);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("messages", 41);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("graphics_fastest", 68);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("graphics_medium", 105);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("graphics_best", 86);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("graphics_directx", 103);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("graphics_opengl", param0 + 27180);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("graphics_java", 56);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("graphics_quality_high", 122);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("graphics_quality_low", 46);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("graphics_mode", 109);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("graphics_quality", 110);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mode", param0 ^ -27071);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("quality", 115);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("keys", 126);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("objective", param0 ^ -27135);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("currentobjective", 101);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("pressescforpausemenu", 62);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("pressescforpausemenuortoskiptutorial", 86);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("pressescforoptionsmenu_doesntpause", 60);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("pressescforoptionsmenu_doesntpause_short", 85);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("powerups", 126);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("latestlevel_suffix", param0 + 27158);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unreachedlevel_name", 61);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unreachedlevel_cannotplayreason", 63);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unreachedlevel_cannotplayreason_shorter", 75);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unreachedworld_cannotplayreason", 114);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("memberslevel_name", 51);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("memberslevel_cannotplayreason", 121);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("membersworld_cannotplayreason", param0 ^ -27021);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unreachedlevel_createtip", param0 + 27141);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unreachedlevel_createtip_line1", 83);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unreachedlevel_createtip_line2", 55);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("unreachedlevel_logintip", 113);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("memberslevel_logintip", 79);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("displayname_none", 81);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("levelxofy1", 119);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("levelxofy2", param0 ^ -27055);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("levelxofy", 123);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("ingame_level", 91);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mouseoveranicon", param0 + 27151);
                if (var2 != null) {
                  DelegatingCanvas.field_h = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("notyetachieved", 118);
                if (var2 != null) {
                  InstructionsScreen.field_x = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("achieved", 49);
                if (null != var2) {
                  SoundEffectHandle.field_m = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("orbpoints", 72);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("orbcoins", 52);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("orbpoints_colon", 53);
                if (var2 != null) {
                  AccountCreationService.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("orbcoins_colon", param0 ^ -27051);
                if (null != var2) {
                  ClientSoundAndTextSupport.field_f = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("achieved_colon_description", 83);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("secretachievement", 120);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("no_highscores", 91);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("hs_name", 57);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("hs_level", param0 + 27206);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("hs_fromlevel", 42);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("hs_tolevel", param0 + 27173);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("hs_score", 52);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("hs_end", param0 + 27139);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("ingame_score", 115);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("score_colon", 45);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_leavegame", 50);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_offerrematch", param0 ^ -27044);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_offerrematch_unrated", 107);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_acceptrematch", 93);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_acceptrematch_unrated", 61);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_cancelrematch", 120);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_cancelrematch_unrated", param0 + 27141);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_rematchnewgame", 63);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_rematchnewgame_unrated", 109);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_x_wantstodraw", param0 ^ -27040);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_x_offersrematch", 116);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_x_offersrematch_unrated", 124);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_youofferrematch", 66);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_youofferrematch_unrated", param0 + 27188);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_youofferdraw", param0 ^ -27028);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_youresigned", param0 + 27209);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_youresigned_rematch", 82);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_x_hasresignedandleft", 64);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_x_hasresigned_rematch", 62);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_x_hasresigned", 99);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_x_hasleft", 125);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_x_haswon", 105);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_youhavewon", 126);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_gamedrawn", 74);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_timeremaining", param0 ^ -27029);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_x_turn", 72);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_yourturn", 65);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("gameover", 90);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_hidechat", param0 + 27179);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_showchat_nounread", param0 + 27168);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_showchat_unread1", param0 ^ -27029);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mp_showchat_unread2", param0 + 27213);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("click_to_quickchat", 71);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("autorespond", 76);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("quickchat_help", 63);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("quickchat_help_title", param0 ^ -27065);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("quickchat_shortcut_help,0", param0 ^ -27107);
                if (null != var2) {
                  DequeWidgetContainer.field_I[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("quickchat_shortcut_help,1", 119);
                if (var2 != null) {
                  DequeWidgetContainer.field_I[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("quickchat_shortcut_help,2", param0 ^ -27040);
                if (var2 != null) {
                  DequeWidgetContainer.field_I[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("quickchat_shortcut_help,3", 77);
                if (var2 != null) {
                  DequeWidgetContainer.field_I[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("quickchat_shortcut_help,4", 82);
                if (var2 != null) {
                  DequeWidgetContainer.field_I[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("quickchat_shortcut_help,5", 64);
                if (var2 != null) {
                  DequeWidgetContainer.field_I[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("quickchat_shortcut_keys,0", 68);
                if (var2 != null) {
                  SocialListConnectionState.field_c[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("quickchat_shortcut_keys,1", 100);
                if (var2 != null) {
                  SocialListConnectionState.field_c[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("quickchat_shortcut_keys,2", 64);
                if (var2 != null) {
                  SocialListConnectionState.field_c[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("quickchat_shortcut_keys,3", 78);
                if (var2 != null) {
                  SocialListConnectionState.field_c[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("quickchat_shortcut_keys,4", 106);
                if (null != var2) {
                  SocialListConnectionState.field_c[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("quickchat_shortcut_keys,5", 118);
                if (null != var2) {
                  SocialListConnectionState.field_c[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("keychar_the_character_under_questionmark", 62);
                if (null != var2) {
                  IndexedParticleEmitter.decodeCp1252Byte(var2[0], 99);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rating_noratings", 48);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rating_rating", param0 + 27208);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rating_played", param0 + 27161);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rating_won", 92);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rating_lost", 79);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rating_drawn", 58);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("benefits_fullscreen", param0 ^ -27046);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("benefits_noadverts", 48);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("benefits_price", param0 ^ -27035);
                if (var2 != null) {
                  TutorialScrollResources.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("members_expansion_benefits,0", 69);
                if (var2 != null) {
                  TextLinkRenderer.field_d[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("members_expansion_benefits,1", 101);
                if (var2 != null) {
                  TextLinkRenderer.field_d[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("members_expansion_benefits,2", 60);
                if (null != var2) {
                  TextLinkRenderer.field_d[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("members_expansion_price_top", param0 ^ -27131);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("members_expansion_price_bottom", 79);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("reconnect_lost_seq,0", 122);
                if (var2 != null) {
                  RoomDetailsTooltip.field_e[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("reconnect_lost_seq,1", 55);
                if (null != var2) {
                  RoomDetailsTooltip.field_e[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("reconnect_lost_seq,2", param0 + 27207);
                if (var2 != null) {
                  RoomDetailsTooltip.field_e[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("reconnect_lost_seq,3", 108);
                if (var2 != null) {
                  RoomDetailsTooltip.field_e[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("reconnect_lost", 84);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("reconnect_restored", param0 + 27178);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("reconnect_please_check", param0 + 27165);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("reconnect_wait", 44);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("reconnect_retry", param0 + 27186);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("reconnect_resume", 95);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("reconnect_or", param0 ^ -27111);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("reconnect_exitfs", 49);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("reconnect_exitfs_quit", 63);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("reconnect_quit", param0 + 27136);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("reconnect_check_fs", param0 + 27205);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("reconnect_check_nonfs", 94);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("fs_accept_beforeaccept", 44);
                if (null != var2) {
                  HighscorePlayerNameRecord.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("fs_button_accept", 50);
                if (null != var2) {
                  IndexedParticleEmitter.field_l = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("fs_accept_afteraccept", param0 + 27131);
                if (var2 != null) {
                  ConnectionStage.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("fs_button_cancel", 104);
                if (null != var2) {
                  FixedPointCosineLookup.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("fs_accept_aftercancel", 54);
                if (var2 != null) {
                  BoundedRandomAccessFile.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("fs_accept_countdown_sing", 43);
                if (var2 != null) {
                  ConnectionStage.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("fs_accept_countdown_pl", 57);
                if (var2 != null) {
                  ViewportSizingController.field_i = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("fs_nonmember", 51);
                if (var2 != null) {
                  DelegatingCanvas.field_k = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("fs_button_close", 88);
                if (var2 != null) {
                  GameSocketState.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("fs_button_members", 68);
                if (var2 != null) {
                  ClientScreenTransitionState.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("fs_unavailable", param0 ^ -27130);
                if (null != var2) {
                  NanoFrameTimer.field_g = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("fs_unavailable_try_signed_applet", param0 ^ -27012);
                if (null != var2) {
                  InsetIconLabelRenderer.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("fs_focus", 50);
                if (null != var2) {
                  FixedPointCosineLookup.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("fs_focus_or_resolution", param0 ^ -27020);
                if (var2 != null) {
                  CachedArchiveSource.field_v = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("fs_timeout", 91);
                if (null != var2) {
                  SecondaryNodeDequeIterator.field_g = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("fs_button_tryagain", 114);
                if (null != var2) {
                  RaiderDetailsTooltip.field_j = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("graphics_ui_fs_countdown", 108);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mb_caption_title", 76);
                if (var2 != null) {
                  ClientSecureRandomState.field_h = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mb_including_gamename", param0 + 27187);
                if (var2 != null) {
                  ArchiveSourceManager.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mb_full_access_1", 78);
                if (null != var2) {
                  IntrusiveDeque.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mb_full_access_2", 70);
                if (null != var2) {
                  AchievementIconEntry.field_t = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mb_achievement_count_1", 95);
                if (var2 != null) {
                  RichTextWidget.field_K = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mb_achievement_count_2", 52);
                if (var2 != null) {
                  ClientSocialListSupport.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mb_exclusive_1", 66);
                if (null != var2) {
                  ArchiveSourceManager.field_l = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mb_exclusive_2", 89);
                if (null != var2) {
                  AchievementTitleArtwork.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("me_extra_benefits", 49);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("hs_friend_tip", 107);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("hs_friend_tip_multi", param0 + 27149);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("hs_mode_name,0", 107);
                if (null != var2) {
                  KeyboardInput.field_b[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("hs_mode_name,1", 57);
                if (null != var2) {
                  KeyboardInput.field_b[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("hs_mode_name,2", 53);
                if (null != var2) {
                  KeyboardInput.field_b[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rating_mode_name,0", param0 ^ -27121);
                if (var2 != null) {
                  DirectByteStorage.field_f[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rating_mode_name,1", 87);
                if (var2 != null) {
                  DirectByteStorage.field_f[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rating_mode_long_name,0", 61);
                if (null != var2) {
                  RadialSelectorWidget.field_L[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("rating_mode_long_name,1", 100);
                if (var2 != null) {
                  RadialSelectorWidget.field_L[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("graphics_config_fixed_size", 91);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("graphics_config_resizable", 43);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("graphics_config_fullscreen", 59);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("graphics_config_done", 45);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("graphics_config_apply", param0 + 27206);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("graphics_config_title", param0 + 27214);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("graphics_config_instruction", 120);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("graphics_config_need_memory", 119);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("pleasewait_dotdotdot", 49);
                if (null != var2) {
                  DungeonBuilderScreen.field_K = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("serviceunavailable", 63);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("createtouse", 79);
                if (var2 != null) {
                  DungeonPreviewSelection.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("achievementsoffline", 76);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("warning", param0 + 27139);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("DEFAULT_PLAYER_NAME", 77);
                if (var2 != null) {
                  WidgetTransitionPhase.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin1", 122);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin2,1", 121);
                if (null != var2) {
                  ProxySocketConnector.field_n[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin2,2", 50);
                if (var2 != null) {
                  ProxySocketConnector.field_n[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin2,3", 70);
                if (null != var2) {
                  ProxySocketConnector.field_n[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin2,4", param0 + 27189);
                if (var2 != null) {
                  ProxySocketConnector.field_n[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin2,5", 60);
                if (var2 != null) {
                  ProxySocketConnector.field_n[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin2,6", 51);
                if (var2 != null) {
                  ProxySocketConnector.field_n[6] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin2,7", 97);
                if (null != var2) {
                  ProxySocketConnector.field_n[7] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin3,1", 45);
                if (var2 != null) {
                  StableScreenAssets.field_g[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin3,2", 52);
                if (null != var2) {
                  StableScreenAssets.field_g[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin3,3", param0 + 27184);
                if (var2 != null) {
                  StableScreenAssets.field_g[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin3,4", 124);
                if (null != var2) {
                  StableScreenAssets.field_g[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin3,5", 66);
                if (null != var2) {
                  StableScreenAssets.field_g[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin3,6", 51);
                if (var2 != null) {
                  StableScreenAssets.field_g[6] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin3,7", param0 ^ -27109);
                if (var2 != null) {
                  StableScreenAssets.field_g[7] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("discard", 105);
                if (var2 != null) {
                  FixedPointCosineLookup.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin4,1", 83);
                if (var2 != null) {
                  MouseWheelInput.field_b[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin4,2", 103);
                if (var2 != null) {
                  MouseWheelInput.field_b[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin4,3", param0 ^ -27046);
                if (null != var2) {
                  MouseWheelInput.field_b[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin4,4", param0 ^ -27128);
                if (null != var2) {
                  MouseWheelInput.field_b[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin4,5", 108);
                if (var2 != null) {
                  MouseWheelInput.field_b[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin4,6", 49);
                if (null != var2) {
                  MouseWheelInput.field_b[6] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin4,7", 71);
                if (var2 != null) {
                  MouseWheelInput.field_b[7] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin_notloggedin", 66);
                if (var2 != null) {
                  ClientShutdownSupport.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin_alternate,1", 121);
                if (var2 != null) {
                  TextLinkRenderer.field_c[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin_alternate,2", param0 + 27138);
                if (var2 != null) {
                  TextLinkRenderer.field_c[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin_alternate,3", 50);
                if (var2 != null) {
                  TextLinkRenderer.field_c[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin_alternate,4", 99);
                if (var2 != null) {
                  TextLinkRenderer.field_c[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin_alternate,5", 126);
                if (null != var2) {
                  TextLinkRenderer.field_c[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin_alternate,6", 66);
                if (null != var2) {
                  TextLinkRenderer.field_c[6] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("mustlogin_alternate,7", 64);
                if (null != var2) {
                  TextLinkRenderer.field_c[7] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("subscription_cost_monthly,0", param0 ^ -27050);
                if (null != var2) {
                  DungeonModalDialog.field_c[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("subscription_cost_monthly,1", 59);
                if (null != var2) {
                  DungeonModalDialog.field_c[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("subscription_cost_monthly,2", param0 + 27171);
                if (var2 != null) {
                  DungeonModalDialog.field_c[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("subscription_cost_monthly,3", param0 + 27198);
                if (var2 != null) {
                  DungeonModalDialog.field_c[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("subscription_cost_monthly,4", 95);
                if (var2 != null) {
                  DungeonModalDialog.field_c[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("subscription_cost_monthly,5", 44);
                if (null != var2) {
                  DungeonModalDialog.field_c[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("subscription_cost_monthly,6", 61);
                if (var2 != null) {
                  DungeonModalDialog.field_c[6] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("subscription_cost_monthly,7", 99);
                if (var2 != null) {
                  DungeonModalDialog.field_c[7] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("subscription_cost_monthly,8", 121);
            }
            void loadSubscriptionText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  DungeonModalDialog.field_c[8] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("subscription_cost_monthly,9", 100);
                if (var2 != null) {
                  DungeonModalDialog.field_c[9] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("subscription_cost_monthly,10", 67);
                if (null != var2) {
                  DungeonModalDialog.field_c[10] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("subscription_cost_monthly,11", param0 + 27159);
                if (var2 != null) {
                  DungeonModalDialog.field_c[11] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("subscription_cost_monthly,12", 106);
                if (null != var2) {
                  DungeonModalDialog.field_c[12] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = ClientSecureRandomState.readNamedGameTextBytes("sentence_separator", 103);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                ArchiveNetworkClient.field_b = null;
            }
            void run() {
                var3 = DungeonAssault.field_K;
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
                  stackIn_2626_0 = (RuntimeException) (var2_ref);
                  stackIn_2626_1 = new StringBuilder().append("ng.A(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_2627_2 = "null";
                  } else {
                    stackIn_2627_2 = "{...}";
                  }
                  throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_2626_0), ((StringBuilder) (Object) stackIn_2626_1).append(stackIn_2627_2).append(')').toString());
                }
                if (GameAppletShell.field_j) {
                  var3++;
                  DungeonAssault.field_K = var3;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    ValidationStatusIcon(FieldValidator param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_M = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("ng.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static java.net.URL rewriteAppletUrlContext(int param0, int param1, String param2, String param3, java.net.URL param4) {
        try {
          StringBuilder discarded$0 = null;
          StringBuilder discarded$1 = null;
          StringBuilder discarded$2 = null;
          StringBuilder discarded$3 = null;
          StringBuilder discarded$4 = null;
          StringBuilder discarded$5 = null;
          StringBuilder discarded$6 = null;
          StringBuilder discarded$7 = null;
          StringBuilder discarded$8 = null;
          int stackIn_19_0 = 0;
          int stackIn_19_1 = 0;
          java.net.URL stackIn_62_0 = null;
          java.net.URL stackIn_64_0 = null;
          RuntimeException stackIn_68_0 = null;
          StringBuilder stackIn_68_1 = null;
          String stackIn_69_2 = null;
          StringBuilder stackIn_72_1 = null;
          String stackIn_73_2 = null;
          StringBuilder stackIn_76_1 = null;
          String stackIn_77_2 = null;
          Throwable decompiledCaughtException = null;
          String var5 = null;
          RuntimeException var5_ref = null;
          int var6 = 0;
          int var7_int = 0;
          StringBuilder var7 = null;
          Exception var8 = null;
          int var9 = 0;
          int var7_intLifetime1;
          var9 = DungeonAssault.field_K;
          try {
            var5 = param4.getFile();
            var6 = 0;
            while (true) {
              boolean decompiledFrameRemainder1 = true;
              boolean decompiledFrameRemainder0 = true;
              if (var5.regionMatches(var6, "/l=", 0, 3)) {
                var7_int = var5.indexOf('/', var6 + 1);
                stackIn_19_0 = -1;
                stackIn_19_1 = ~var7_int;
                decompiledFrameRemainder0 = (var9 == 0);
                if ((decompiledFrameRemainder0) &&
                  (stackIn_19_0 >= stackIn_19_1)) {
                  if (0 > param0) {
                    var6 = var7_int;
                    continue;
                  }
                  var5 = var5.substring(0, var6) + var5.substring(var7_int);
                  continue;
                }
              }
              if (decompiledFrameRemainder0) {
                if (var5.regionMatches(var6, "/a=", 0, 3)) {
                  var7_int = var5.indexOf('/', 1 + var6);
                  if (var7_int >= 0) {
                    var6 = var7_int;
                    if (var9 == 0) {
                      continue;
                    }
                  }
                }
                decompiledFrameRemainder1 = !(!var5.regionMatches(var6, "/p=", 0, 3));
                if (decompiledFrameRemainder1) {
                  var7_int = var5.indexOf('/', var6 + 1);
                  stackIn_19_0 = ~var7_int;
                  stackIn_19_1 = -1;
                }
              }
              if ((decompiledFrameRemainder1) &&
                (stackIn_19_0 <= stackIn_19_1)) {
                if (param3 == null) {
                  var6 = var7_int;
                  if (var9 == 0) {
                    continue;
                  }
                }
                var5 = var5.substring(0, var6) + var5.substring(var7_int);
                if (var9 == 0) {
                  continue;
                }
              }
              if (var5.regionMatches(var6, "/s=", 0, 3) ||
                var5.regionMatches(var6, "/c=", 0, 3)) {
                var7_intLifetime1 = var5.indexOf('/', 1 + var6);
                if (var7_intLifetime1 >= 0) {
                  if (param2 != null) {
                    var5 = var5.substring(0, var6) + var5.substring(var7_intLifetime1);
                    if (var9 == 0) {
                      continue;
                    }
                  }
                  var6 = var7_intLifetime1;
                  if (var9 == 0) {
                    continue;
                  }
                }
              }
              break;
            }
            var7 = new StringBuilder(var6);
            discarded$0 = var7.append(var5.substring(param1, var6));
            if (param0 > 0) {
              discarded$1 = var7.append("/l=");
              discarded$2 = var7.append(Integer.toString(param0));
            }
            if (param3 != null &&
              0 < param3.length()) {
              discarded$3 = var7.append("/p=");
              discarded$4 = var7.append(param3);
            }
            if (param2 != null &&
              param2.length() > 0) {
              discarded$5 = var7.append("/s=");
              discarded$6 = var7.append(param2);
            }
            if (var5.length() > var6) {
              discarded$7 = var7.append(var5.substring(var6, var5.length()));
              if (var9 != 0) {
                discarded$8 = var7.append('/');
              }
            } else {
              discarded$8 = var7.append('/');
            }
            try {
              stackIn_62_0 = new java.net.URL(param4, var7.toString());
              return stackIn_62_0;
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var8 = (Exception) (Object) decompiledCaughtException;
              var8.printStackTrace();
              stackIn_64_0 = (java.net.URL) (param4);
              return stackIn_64_0;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var5_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_68_0 = var5_ref;
            stackIn_68_1 = new StringBuilder().append("ng.E(").append(param0).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_69_2 = "null";
            } else {
              stackIn_69_2 = "{...}";
            }
            stackIn_72_1 = ((StringBuilder) (Object) stackIn_68_1).append(stackIn_69_2).append(',');
            if (param3 == null) {
              stackIn_73_2 = "null";
            } else {
              stackIn_73_2 = "{...}";
            }
            stackIn_76_1 = ((StringBuilder) (Object) stackIn_72_1).append(stackIn_73_2).append(',');
            if (param4 == null) {
              stackIn_77_2 = "null";
            } else {
              stackIn_77_2 = "{...}";
            }
            throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_68_0), ((StringBuilder) (Object) stackIn_76_1).append(stackIn_77_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        RgbSprite var7 = null;
        FieldValidationState var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        RgbSprite var7Lifetime1;
        RgbSprite var7Lifetime2;
        var11 = DungeonAssault.field_K;
        try {
          super.drawWidget(param0, param1, 0, param3);
          if (param0 != param2) {
            return;
          }
          var5_int = (this.field_x >> 1) + (param1 + this.field_q);
          var6 = (this.field_s >> 1) + (this.field_v + param3);
          var8 = this.field_M.getValidationStatus((byte) -127);
          if (DecodedSpritePixelBuffers.field_s == var8 ||
            RaidEncounterDialog.field_A == var8) {
            var7 = MembershipStartupResources.field_c[0];
            var9 = var7.field_E << 1;
            var10 = var7.field_G << 1;
            boolean decompiledSharedTail0 = (GameRequestBuffers.field_b == null ||
              !(var9 <= GameRequestBuffers.field_b.field_y) ||
              !(GameRequestBuffers.field_b.field_v >= var10));
            if (!decompiledSharedTail0) {
              UiWidget.pushSpriteRasterTarget(GameRequestBuffers.field_b, (byte) -111);
              SoftwareRasterizer.clearRaster();
              decompiledSharedTail0 = (var11 != 0);
            }
            if (decompiledSharedTail0) {
              GameRequestBuffers.field_b = new RgbSprite(var9, var10);
              UiWidget.pushSpriteRasterTarget(GameRequestBuffers.field_b, (byte) 108);
            }
            var7.drawRotatedAboutBilinear(112, 144, var7.field_E << 4, var7.field_G << 4, -this.field_O << 10, 4096);
            CachedArchiveSource.popRasterState(true);
            GameRequestBuffers.field_b.drawAdditive(-var7.field_E + var5_int, -var7.field_G + var6, 256);
            if (var11 == 0) {
              return;
            }
          }
          if (var8 != VerticalScrollbar.field_J) {
            if (AwtRasterBuffer.field_d != var8) {
              return;
            }
            var7Lifetime1 = MembershipStartupResources.field_c[1];
            var7Lifetime1.drawAdditive(-(var7Lifetime1.field_y >> 1) + var5_int, var6 - (var7Lifetime1.field_v >> 1), 256);
            if (var11 == 0) {
              return;
            }
          }
          var7Lifetime2 = MembershipStartupResources.field_c[2];
          var7Lifetime2.drawAdditive(var5_int - (var7Lifetime2.field_y >> 1), -(var7Lifetime2.field_v >> 1) + var6, 256);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var5), "ng.I(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final boolean takeFocus(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 34) {
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("ng.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final static void exitFullscreenFrame(PlatformTaskDispatcher param0, int param1, java.awt.Frame param2) {
        PlatformTask var3 = null;
        int var4 = 0;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var4 = DungeonAssault.field_K;
        try {
          if (param1 < 38) {
            field_K = (String) null;
          }
          scanLoop1: while (true) {
            var3 = param0.requestFullscreenExit(param2, (byte) -61);
            while (true) {
              if (0 == var3.status) {
                CombatState.sleepMillis(0, 10L);
                if (var4 != 0) {
                  return;
                }
                continue;
              }
              break;
            }
            if (var3.status != 1) {
              CombatState.sleepMillis(0, 100L);
              if (var4 == 0) {
                continue scanLoop1;
              }
            }
            break;
          }
          param2.setVisible(false);
          param2.dispose();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_19_0 = var3_ref;
          stackIn_19_1 = new StringBuilder().append("ng.F(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_23_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
        }
    }

    static {
        field_L = "You are not currently charging any Orbs<br>of Mastery.";
        field_K = "...";
        field_N = "Name is available";
        field_J = "Saurus Spawn";
    }
}
