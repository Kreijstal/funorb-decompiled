/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ContextualRuntimeException extends RuntimeException {
    String field_a;
    static int field_c;
    static String field_e;
    Throwable field_b;
    static String field_d;

    final static void drawShadedTriangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, byte param9, int param10, int param11, int param12, int param13, int param14, int param15) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var16 = null;
        int var17 = 0;
        var17 = Transmogrify.field_A ? 1 : 0;
        try {
          if (param9 != 44) {
            field_c = 38;
          }
          if (param1 < param5) {
            if (param3 <= param5) {
              if (param3 <= param1) {
                StandardContentDialog.a(param10, param8, param14, param11, param12, param5, param6, SoftwareRasterizer.field_h, 0, param4, param7, param2, param1, param15, param0, param13, param3);
                if (var17 == 0) {
                  return;
                }
              }
              StandardContentDialog.a(param13, param2, param7, param11, param12, param5, param15, SoftwareRasterizer.field_h, param9 - 44, param4, param14, param8, param3, param6, param0, param10, param1);
              if (var17 == 0) {
                return;
              }
            }
            StandardContentDialog.a(param13, param12, param7, param6, param2, param3, param15, SoftwareRasterizer.field_h, param9 - 44, param10, param0, param8, param5, param11, param14, param4, param1);
            if (var17 == 0) {
              return;
            }
          }
          if (param1 >= param3) {
            if (param5 < param3) {
              StandardContentDialog.a(param4, param2, param0, param15, param8, param1, param11, SoftwareRasterizer.field_h, 0, param13, param14, param12, param3, param6, param7, param10, param5);
              if (var17 == 0) {
                return;
              }
            }
            StandardContentDialog.a(param10, param12, param14, param15, param8, param1, param6, SoftwareRasterizer.field_h, 0, param13, param0, param2, param5, param11, param7, param4, param3);
            if (var17 == 0) {
              return;
            }
          }
          StandardContentDialog.a(param4, param8, param0, param6, param2, param3, param11, SoftwareRasterizer.field_h, param9 - 44, param10, param7, param12, param1, param15, param14, param13, param5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var16 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var16), "kl.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ',' + param10 + ',' + param11 + ',' + param12 + ',' + param13 + ',' + param14 + ',' + param15 + ')');
        }
    }

    final static void loadSharedInterfaceText(int param0, ResourceArchive param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2625_0;
            StringBuilder stackIn_2625_1;
            String stackIn_2626_2;
            boolean stackIn_2634_0;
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
                this.stackIn_2625_0 = null;
                this.stackIn_2625_1 = null;
                this.stackIn_2626_2 = null;
                this.stackIn_2634_0 = false;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                AchievementUnlockEvent.field_g = param1;
                var2 = kb.readSharedTextResource("loginm3", (byte) 119);
                if (var2 != null) {
                  LoadingCanvasPresenter.field_h = GameSubmissionSupport.decodeCp1252Bytes(125, var2);
                }
                var2 = kb.readSharedTextResource("loginm2", (byte) 123);
                if (null != var2) {
                  AlternateUsernameLoginCredentials.field_s = GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 110, var2);
                }
                var2 = kb.readSharedTextResource("loginm1", (byte) 125);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(126, var2);
                }
                var2 = kb.readSharedTextResource("idlemessage20min", (byte) 109);
                if (var2 != null) {
                  IndexedSpriteState.field_a = GameSubmissionSupport.decodeCp1252Bytes(88, var2);
                }
                var2 = kb.readSharedTextResource("error_js5crc", (byte) 115);
                if (var2 != null) {
                  uc.field_e = GameSubmissionSupport.decodeCp1252Bytes(125, var2);
                }
                var2 = kb.readSharedTextResource("error_js5io", (byte) 108);
                if (null != var2) {
                  il.field_b = GameSubmissionSupport.decodeCp1252Bytes(87, var2);
                }
                var2 = kb.readSharedTextResource("error_js5connect_full", (byte) 107);
                if (var2 != null) {
                  StartupLogoCompositor.field_b = GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 105, var2);
                }
                var2 = kb.readSharedTextResource("error_js5connect", (byte) 105);
                if (null != var2) {
                  BitPacketBuffer.field_o = GameSubmissionSupport.decodeCp1252Bytes(102, var2);
                }
                var2 = kb.readSharedTextResource("login_gameupdated", (byte) 120);
                if (var2 != null) {
                  LeaderboardPlayerEntry.field_g = GameSubmissionSupport.decodeCp1252Bytes(119, var2);
                }
                var2 = kb.readSharedTextResource("create_unable", (byte) 112);
                if (null != var2) {
                  TextHotspotBounds.field_j = GameSubmissionSupport.decodeCp1252Bytes(126, var2);
                }
                var2 = kb.readSharedTextResource("create_ineligible", (byte) 121);
                if (null != var2) {
                  MidiNoteMask.field_l = GameSubmissionSupport.decodeCp1252Bytes(109, var2);
                }
                var2 = kb.readSharedTextResource("usernameprompt", (byte) 108);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(96, var2);
                }
                var2 = kb.readSharedTextResource("passwordprompt", (byte) 119);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(92, var2);
                }
                var2 = kb.readSharedTextResource("andagainprompt", (byte) 127);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(101, var2);
                }
                var2 = kb.readSharedTextResource("ticketing_read", (byte) 105);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(112, var2);
                }
                var2 = kb.readSharedTextResource("ticketing_ignore", (byte) 106);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(121, var2);
                }
                var2 = kb.readSharedTextResource("ticketing_oneunread", (byte) 110);
                if (null != var2) {
                  LoginFieldValue.field_d = GameSubmissionSupport.decodeCp1252Bytes(109, var2);
                }
                var2 = kb.readSharedTextResource("ticketing_xunread", (byte) 122);
                if (null != var2) {
                  ArchiveNetworkClient.field_d = GameSubmissionSupport.decodeCp1252Bytes(103, var2);
                }
                var2 = kb.readSharedTextResource("ticketing_gotowebsite", (byte) 116);
                if (null != var2) {
                  IterableNodeHashTable.field_b = GameSubmissionSupport.decodeCp1252Bytes(param0 + 79, var2);
                }
                var2 = kb.readSharedTextResource("ticketing_waitingformessages", (byte) 108);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(120, var2);
                }
                var2 = kb.readSharedTextResource("mu_chat_on", (byte) 114);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(112, var2);
                }
                var2 = kb.readSharedTextResource("mu_chat_friends", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(88, var2);
                }
                var2 = kb.readSharedTextResource("mu_chat_off", (byte) 117);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 121, var2);
                }
                var2 = kb.readSharedTextResource("mu_chat_lobby", (byte) 115);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(94, var2);
                }
                var2 = kb.readSharedTextResource("mu_chat_public", (byte) 118);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(123, var2);
                }
                var2 = kb.readSharedTextResource("mu_chat_ignore", (byte) 126);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(106, var2);
                }
                var2 = kb.readSharedTextResource("mu_chat_tips", (byte) 119);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(89, var2);
                }
                var2 = kb.readSharedTextResource("mu_chat_game", (byte) 114);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(111, var2);
                }
                var2 = kb.readSharedTextResource("mu_chat_private", (byte) 114);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(88, var2);
                }
                var2 = kb.readSharedTextResource("mu_x_entered_game", (byte) 112);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(103, var2);
                }
                var2 = kb.readSharedTextResource("mu_x_joined_your_game", (byte) 105);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(113, var2);
                }
                var2 = kb.readSharedTextResource("mu_x_entered_other_game", (byte) 108);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 78, var2);
                }
                var2 = kb.readSharedTextResource("mu_x_left_lobby", (byte) 123);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 83, var2);
                }
                var2 = kb.readSharedTextResource("mu_x_lost_con", (byte) 120);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(120, var2);
                }
                var2 = kb.readSharedTextResource("mu_x_cannot_join_full", (byte) 121);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 111, var2);
                }
                var2 = kb.readSharedTextResource("mu_x_cannot_join_inprogress", (byte) 121);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(121, var2);
                }
                var2 = kb.readSharedTextResource("mu_x_declined_invite", (byte) 118);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(90, var2);
                }
                var2 = kb.readSharedTextResource("mu_x_withdrew_request", (byte) 120);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(126, var2);
                }
                var2 = kb.readSharedTextResource("mu_x_removed", (byte) 123);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(106, var2);
                }
                var2 = kb.readSharedTextResource("mu_x_dropped_out", (byte) 124);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(92, var2);
                }
                var2 = kb.readSharedTextResource("mu_entered_other_game", (byte) 115);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(85, var2);
                }
                var2 = kb.readSharedTextResource("mu_game_is_full", (byte) 118);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(114, var2);
                }
                var2 = kb.readSharedTextResource("mu_game_has_started", (byte) 117);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(91, var2);
                }
                var2 = kb.readSharedTextResource("mu_you_declined_invite", (byte) 110);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 121, var2);
                }
                var2 = kb.readSharedTextResource("mu_invite_withdrawn", (byte) 109);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(99, var2);
                }
                var2 = kb.readSharedTextResource("mu_request_declined", (byte) 125);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(100, var2);
                }
                var2 = kb.readSharedTextResource("mu_request_withdrawn", (byte) 127);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(127, var2);
                }
                var2 = kb.readSharedTextResource("mu_all_players_have_left", (byte) 105);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(125, var2);
                }
                var2 = kb.readSharedTextResource("mu_lobby_name", (byte) 123);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(92, var2);
                }
                var2 = kb.readSharedTextResource("mu_lobby_rating", (byte) 119);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(85, var2);
                }
                var2 = kb.readSharedTextResource("mu_lobby_friend_add", (byte) 113);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(127, var2);
                }
                var2 = kb.readSharedTextResource("mu_lobby_friend_rm", (byte) 118);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(99, var2);
                }
                var2 = kb.readSharedTextResource("mu_lobby_name_add", (byte) 112);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(86, var2);
                }
                var2 = kb.readSharedTextResource("mu_lobby_name_rm", (byte) 108);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(85, var2);
                }
                var2 = kb.readSharedTextResource("mu_lobby_location", (byte) 110);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(105, var2);
                }
                var2 = kb.readSharedTextResource("mu_gamelist_all_games", (byte) 113);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 94, var2);
                }
                var2 = kb.readSharedTextResource("mu_gamelist_status", (byte) 110);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 121, var2);
                }
                var2 = kb.readSharedTextResource("mu_gamelist_owner", (byte) 117);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(109, var2);
                }
                var2 = kb.readSharedTextResource("mu_gamelist_players", (byte) 121);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(93, var2);
                }
                var2 = kb.readSharedTextResource("mu_gamelist_avg_rating", (byte) 119);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(113, var2);
                }
                var2 = kb.readSharedTextResource("mu_gamelist_options", (byte) 121);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(97, var2);
                }
                var2 = kb.readSharedTextResource("mu_gamelist_elapsed_time", (byte) 126);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(109, var2);
                }
                var2 = kb.readSharedTextResource("mu_play_rated", (byte) 125);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(112, var2);
                }
                var2 = kb.readSharedTextResource("mu_create_unrated", (byte) 109);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 120, var2);
                }
                var2 = kb.readSharedTextResource("mu_options", (byte) 115);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(93, var2);
                }
                var2 = kb.readSharedTextResource("mu_options_whocanjoin", (byte) 114);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(106, var2);
                }
                var2 = kb.readSharedTextResource("mu_options_players", (byte) 115);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 118, var2);
                }
                var2 = kb.readSharedTextResource("mu_options_dontmind", (byte) 126);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(122, var2);
                }
                var2 = kb.readSharedTextResource("mu_options_allow_spectate", (byte) 111);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(86, var2);
                }
                var2 = kb.readSharedTextResource("mu_options_ratedgametype", (byte) 116);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(83, var2);
                }
                var2 = kb.readSharedTextResource("yes", (byte) 127);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(104, var2);
                }
                var2 = kb.readSharedTextResource("no", (byte) 119);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 84, var2);
                }
                var2 = kb.readSharedTextResource("mu_invite_players", (byte) 120);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 115, var2);
                }
                var2 = kb.readSharedTextResource("close", (byte) 123);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(117, var2);
                }
                var2 = kb.readSharedTextResource("add_x_to_friends", (byte) 123);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = kb.readSharedTextResource("add_x_to_ignore", (byte) 109);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(83, var2);
                }
                var2 = kb.readSharedTextResource("rm_x_from_friends", (byte) 115);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 88, var2);
                }
                var2 = kb.readSharedTextResource("rm_x_from_ignore", (byte) 108);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 112, var2);
                }
                var2 = kb.readSharedTextResource("send_pm_to_x", (byte) 116);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(120, var2);
                }
                var2 = kb.readSharedTextResource("send_qc_to_x", (byte) 115);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(110, var2);
                }
                var2 = kb.readSharedTextResource("send_pm", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(126, var2);
                }
                var2 = kb.readSharedTextResource("invite_accept_xs_game", (byte) 107);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 115, var2);
                }
                var2 = kb.readSharedTextResource("invite_decline_xs_game", (byte) 109);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(97, var2);
                }
                var2 = kb.readSharedTextResource("join_xs_game", (byte) 123);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(85, var2);
                }
                var2 = kb.readSharedTextResource("join_request_xs_game", (byte) 109);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 83, var2);
                }
                var2 = kb.readSharedTextResource("join_withdraw_request_xs_game", (byte) 120);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(95, var2);
                }
                var2 = kb.readSharedTextResource("mu_gameopt_kick_x_from_this_game", (byte) 119);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(93, var2);
                }
                var2 = kb.readSharedTextResource("mu_gameopt_withdraw_invite_to_x", (byte) 109);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(110, var2);
                }
                var2 = kb.readSharedTextResource("mu_gameopt_accept_x_into_game", (byte) 118);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 81, var2);
                }
                var2 = kb.readSharedTextResource("mu_gameopt_reject_x_from_game", (byte) 111);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(108, var2);
                }
                var2 = kb.readSharedTextResource("mu_gameopt_invite_x_to_game", (byte) 119);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(114, var2);
                }
                var2 = kb.readSharedTextResource("report_x_for_abuse", (byte) 122);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(102, var2);
                }
                var2 = kb.readSharedTextResource("unable_to_send_message_password_a", (byte) 105);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(102, var2);
                }
                var2 = kb.readSharedTextResource("unable_to_send_message_password_b", (byte) 118);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 90, var2);
                }
                var2 = kb.readSharedTextResource("mu_chat_lobby_show_all", (byte) 108);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(125, var2);
                }
                var2 = kb.readSharedTextResource("mu_chat_lobby_friends_only", (byte) 125);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(119, var2);
                }
                var2 = kb.readSharedTextResource("mu_chat_lobby_friends", (byte) 111);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(92, var2);
                }
                var2 = kb.readSharedTextResource("mu_chat_lobby_hide", (byte) 122);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(90, var2);
                }
                var2 = kb.readSharedTextResource("mu_chat_game_show_all", (byte) 127);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(110, var2);
                }
                var2 = kb.readSharedTextResource("mu_chat_game_friends_only", (byte) 112);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 85, var2);
                }
                var2 = kb.readSharedTextResource("mu_chat_game_friends", (byte) 121);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 111, var2);
                }
                var2 = kb.readSharedTextResource("mu_chat_game_hide", (byte) 124);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(102, var2);
                }
                var2 = kb.readSharedTextResource("mu_chat_pm_show_all", (byte) 123);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(116, var2);
                }
                var2 = kb.readSharedTextResource("mu_chat_pm_friends_only", (byte) 106);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(126, var2);
                }
                var2 = kb.readSharedTextResource("mu_chat_pm_friends", (byte) 108);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(117, var2);
                }
                var2 = kb.readSharedTextResource("mu_chat_invisible_and_silent_mode", (byte) 112);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(84, var2);
                }
                var2 = kb.readSharedTextResource("you_have_been_removed_from_xs_game", (byte) 123);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(127, var2);
                }
                var2 = kb.readSharedTextResource("your_rating_is_x", (byte) 112);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 79, var2);
                }
                var2 = kb.readSharedTextResource("you_are_on_x_server", (byte) 118);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(119, var2);
                }
                var2 = kb.readSharedTextResource("rated_game", (byte) 126);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(89, var2);
                }
                var2 = kb.readSharedTextResource("unrated_game", (byte) 115);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(114, var2);
                }
                var2 = kb.readSharedTextResource("rated_game_tips", (byte) 118);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(109, var2);
                }
                var2 = kb.readSharedTextResource("searching_for_opponent_singular", (byte) 121);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(120, var2);
                }
                var2 = kb.readSharedTextResource("searching_for_opponents_plural", (byte) 113);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(105, var2);
                }
                var2 = kb.readSharedTextResource("find_opponent_singular", (byte) 105);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = kb.readSharedTextResource("find_opponents_plural", (byte) 113);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 84, var2);
                }
                var2 = kb.readSharedTextResource("rated_game_tips_setup_singular", (byte) 118);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 82, var2);
                }
                var2 = kb.readSharedTextResource("rated_game_tips_setup_plural", (byte) 114);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 82, var2);
                }
                var2 = kb.readSharedTextResource("waiting_to_start_hint", (byte) 115);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(119, var2);
                }
                var2 = kb.readSharedTextResource("your_game", (byte) 106);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 77, var2);
                }
                var2 = kb.readSharedTextResource("game_full", (byte) 127);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 123, var2);
                }
                var2 = kb.readSharedTextResource("join_requests_one", (byte) 117);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(105, var2);
                }
                var2 = kb.readSharedTextResource("join_requests_many", (byte) 120);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(99, var2);
                }
                var2 = kb.readSharedTextResource("xs_game", (byte) 124);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(93, var2);
                }
                var2 = kb.readSharedTextResource("waiting_for_x_to_start_game", (byte) 107);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(95, var2);
                }
                var2 = kb.readSharedTextResource("game_options_changed", (byte) 106);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 105, var2);
                }
                var2 = kb.readSharedTextResource("players_x_of_y", (byte) 105);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(125, var2);
                }
                var2 = kb.readSharedTextResource("message_lobby", (byte) 126);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(107, var2);
                }
                var2 = kb.readSharedTextResource("quickchat_lobby", (byte) 115);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 101, var2);
                }
                var2 = kb.readSharedTextResource("message_game", (byte) 115);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(108, var2);
                }
                var2 = kb.readSharedTextResource("message_team", (byte) 108);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(99, var2);
                }
                var2 = kb.readSharedTextResource("quickchat_game", (byte) 105);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(114, var2);
                }
                var2 = kb.readSharedTextResource("kick", (byte) 111);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 106, var2);
                }
                var2 = kb.readSharedTextResource("inviting_x", (byte) 107);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(114, var2);
                }
                var2 = kb.readSharedTextResource("x_wants_to_join", (byte) 127);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(110, var2);
                }
                var2 = kb.readSharedTextResource("accept", (byte) 107);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(106, var2);
                }
                var2 = kb.readSharedTextResource("reject", (byte) 111);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(115, var2);
                }
                var2 = kb.readSharedTextResource("invite", (byte) 110);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(101, var2);
                }
                var2 = kb.readSharedTextResource("status_concluded", (byte) 112);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(104, var2);
                }
                var2 = kb.readSharedTextResource("status_spectate", (byte) 112);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(126, var2);
                }
                var2 = kb.readSharedTextResource("status_playing", (byte) 119);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(118, var2);
                }
                var2 = kb.readSharedTextResource("status_join", (byte) 118);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(96, var2);
                }
                var2 = kb.readSharedTextResource("status_private", (byte) 122);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 98, var2);
                }
                var2 = kb.readSharedTextResource("status_full", (byte) 117);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(126, var2);
                }
                var2 = kb.readSharedTextResource("players_in_game", (byte) 125);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 91, var2);
                }
                var2 = kb.readSharedTextResource("you_are_invited_to_xs_game", (byte) 106);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 112, var2);
                }
                var2 = kb.readSharedTextResource("asking_to_join_xs_game", (byte) 116);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 89, var2);
                }
                var2 = kb.readSharedTextResource("who_can_join", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(91, var2);
                }
                var2 = kb.readSharedTextResource("you_can_join", (byte) 107);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(121, var2);
                }
                var2 = kb.readSharedTextResource("you_can_ask_to_join", (byte) 111);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 80, var2);
                }
                var2 = kb.readSharedTextResource("you_cannot_join_in_progress", (byte) 111);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(85, var2);
                }
                var2 = kb.readSharedTextResource("you_can_spectate", (byte) 117);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 99, var2);
                }
                var2 = kb.readSharedTextResource("you_can_not_spectate", (byte) 108);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(125, var2);
                }
                var2 = kb.readSharedTextResource("spectate_xs_game", (byte) 124);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(93, var2);
                }
                var2 = kb.readSharedTextResource("hide_players_in_xs_game", (byte) 106);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(107, var2);
                }
                var2 = kb.readSharedTextResource("show_players_in_xs_game", (byte) 119);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 109, var2);
                }
                var2 = kb.readSharedTextResource("connecting_to_friend_server_twoline", (byte) 124);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 100, var2);
                }
                var2 = kb.readSharedTextResource("loading", (byte) 117);
                if (null != var2) {
                  TileRack.field_a = GameSubmissionSupport.decodeCp1252Bytes(83, var2);
                }
                var2 = kb.readSharedTextResource("offline", (byte) 126);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(126, var2);
                }
                var2 = kb.readSharedTextResource("multiconst_invite_only", (byte) 112);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(94, var2);
                }
                var2 = kb.readSharedTextResource("multiconst_clan", (byte) 110);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 97, var2);
                }
                var2 = kb.readSharedTextResource("multiconst_friends", (byte) 124);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(93, var2);
                }
                var2 = kb.readSharedTextResource("multiconst_similar_rating", (byte) 120);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(125, var2);
                }
                var2 = kb.readSharedTextResource("multiconst_open", (byte) 120);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(122, var2);
                }
                var2 = kb.readSharedTextResource("no_options_available", (byte) 115);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 112, var2);
                }
                var2 = kb.readSharedTextResource("reportabuse", (byte) 127);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(116, var2);
                }
                var2 = kb.readSharedTextResource("presstabtochat", (byte) 122);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(102, var2);
                }
                var2 = kb.readSharedTextResource("pressf10toquickchat", (byte) 108);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(95, var2);
                }
                var2 = kb.readSharedTextResource("dob_chatdisabled", (byte) 124);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(125, var2);
                }
                var2 = kb.readSharedTextResource("dob_enterforchat", (byte) 125);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(112, var2);
                }
                var2 = kb.readSharedTextResource("tab_hidechattemporarily", (byte) 125);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(101, var2);
                }
                var2 = kb.readSharedTextResource("esc_cancelprivatemessage", (byte) 126);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(118, var2);
                }
                var2 = kb.readSharedTextResource("esc_cancelthisline", (byte) 121);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(108, var2);
                }
                var2 = kb.readSharedTextResource("privatequickchat_from_x", (byte) 122);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(99, var2);
                }
                var2 = kb.readSharedTextResource("privatequickchat_to_x", (byte) 127);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(96, var2);
                }
                var2 = kb.readSharedTextResource("privatechat_blankarea_explanation", (byte) 109);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(115, var2);
                }
                var2 = kb.readSharedTextResource("publicchat_unavailable_ratedgame", (byte) 106);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(100, var2);
                }
                var2 = kb.readSharedTextResource("privatechat_friend_offline", (byte) 123);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(91, var2);
                }
                var2 = kb.readSharedTextResource("privatechat_friend_notlisted", (byte) 113);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(111, var2);
                }
                var2 = kb.readSharedTextResource("chatviewscrolledup", (byte) 118);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(110, var2);
                }
                var2 = kb.readSharedTextResource("thisisrunescapeclan", (byte) 127);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 85, var2);
                }
                var2 = kb.readSharedTextResource("thisisrunescapeclan_notowner", (byte) 108);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(119, var2);
                }
                var2 = kb.readSharedTextResource("runescapeclan", (byte) 122);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(85, var2);
                }
                var2 = kb.readSharedTextResource("rated_membersonly", (byte) 106);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(97, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_membersonly", (byte) 123);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(83, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_1moreratedgame", (byte) 122);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(106, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_moreratedgames", (byte) 123);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(87, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_needrating", (byte) 116);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(101, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_unratedonly", (byte) 115);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 92, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_notunlocked", (byte) 118);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(93, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_cannotbecombined1", (byte) 107);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(83, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_cannotbecombined2", (byte) 123);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(114, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_playernotmember", (byte) 126);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 81, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_younotmember", (byte) 106);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(116, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_playerneedsrating", (byte) 120);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(83, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_youneedrating", (byte) 109);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(119, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_playerneedsratedgames", (byte) 108);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(117, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_youneedratedgames", (byte) 107);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(92, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_playerneeds1ratedgame", (byte) 115);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(116, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_youneed1ratedgame", (byte) 105);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(107, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_playerhasntunlocked", (byte) 118);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(110, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_youhaventunlocked", (byte) 114);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(94, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_trychanging1", (byte) 105);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(97, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_trychanging2", (byte) 112);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(84, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_needchanging1", (byte) 108);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(101, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_needchanging2", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 94, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_mightchange", (byte) 111);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(87, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_playersdontqualify", (byte) 105);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(118, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_playersdontqualify_selectgametab", (byte) 115);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(90, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_unselectedoptions", (byte) 127);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(99, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_pleaseselectoption1", (byte) 126);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(112, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_pleaseselectoption2", (byte) 108);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(106, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_badnumplayers", (byte) 115);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(90, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_inviteplayers_or_trychanging1", (byte) 125);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(115, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_inviteplayers_or_trychanging2", (byte) 115);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(99, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_novalidcombos", (byte) 118);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(97, var2);
                }
                var2 = kb.readSharedTextResource("gameopt_pleasetrychanging", (byte) 126);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(87, var2);
                }
                var2 = kb.readSharedTextResource("ra_title", (byte) 107);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(97, var2);
                }
                var2 = kb.readSharedTextResource("ra_mutethisplayer", (byte) 108);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(87, var2);
                }
                var2 = kb.readSharedTextResource("ra_suggestmute", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(107, var2);
                }
                var2 = kb.readSharedTextResource("ra_intro", (byte) 115);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(98, var2);
                }
                var2 = kb.readSharedTextResource("ra_intro_no_name", (byte) 105);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(126, var2);
                }
                var2 = kb.readSharedTextResource("ra_explanation", (byte) 125);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(90, var2);
                }
                var2 = kb.readSharedTextResource("rule_pillar_0", (byte) 120);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(98, var2);
                }
                var2 = kb.readSharedTextResource("rule_0_0", (byte) 119);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(84, var2);
                }
                var2 = kb.readSharedTextResource("rule_0_1", (byte) 111);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(111, var2);
                }
                var2 = kb.readSharedTextResource("rule_0_2", (byte) 106);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(114, var2);
                }
                var2 = kb.readSharedTextResource("rule_0_3", (byte) 118);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(85, var2);
                }
                var2 = kb.readSharedTextResource("rule_0_4", (byte) 108);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(89, var2);
                }
                var2 = kb.readSharedTextResource("rule_0_5", (byte) 119);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(107, var2);
                }
                var2 = kb.readSharedTextResource("rule_pillar_1", (byte) 120);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(127, var2);
                }
                var2 = kb.readSharedTextResource("rule_1_0", (byte) 105);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(90, var2);
                }
                var2 = kb.readSharedTextResource("rule_1_1", (byte) 114);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(92, var2);
                }
                var2 = kb.readSharedTextResource("rule_1_2", (byte) 123);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(111, var2);
                }
                var2 = kb.readSharedTextResource("rule_1_3", (byte) 109);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(114, var2);
                }
                var2 = kb.readSharedTextResource("rule_1_4", (byte) 105);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(109, var2);
                }
                var2 = kb.readSharedTextResource("rule_pillar_2", (byte) 116);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(110, var2);
                }
                var2 = kb.readSharedTextResource("rule_2_0", (byte) 118);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(85, var2);
                }
                var2 = kb.readSharedTextResource("rule_2_1", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(122, var2);
                }
                var2 = kb.readSharedTextResource("rule_2_2", (byte) 125);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(112, var2);
                }
                var2 = kb.readSharedTextResource("createafreeaccount", (byte) 125);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 82, var2);
                }
                var2 = kb.readSharedTextResource("cancel", (byte) 118);
                if (var2 != null) {
                  SliderWidget.field_D = GameSubmissionSupport.decodeCp1252Bytes(109, var2);
                }
                var2 = kb.readSharedTextResource("pleaselogintoplay", (byte) 106);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 98, var2);
                }
                var2 = kb.readSharedTextResource("pleaselogin", (byte) 123);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 112, var2);
                }
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                var2 = kb.readSharedTextResource("pleaselogin_member", (byte) 108);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 110, var2);
                }
                var2 = kb.readSharedTextResource("invaliduserorpass", (byte) 111);
                if (var2 != null) {
                  UsernameLoginCredentials.field_k = GameSubmissionSupport.decodeCp1252Bytes(126, var2);
                }
                var2 = kb.readSharedTextResource("pleasetryagain", (byte) 126);
                if (var2 != null) {
                  GzipDecompressor.field_c = GameSubmissionSupport.decodeCp1252Bytes(127, var2);
                }
                var2 = kb.readSharedTextResource("pleasereenterpass", (byte) 125);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(92, var2);
                }
                var2 = kb.readSharedTextResource("playfreeversion", (byte) 113);
                if (null != var2) {
                  ClientExceptionFactory.field_a = GameSubmissionSupport.decodeCp1252Bytes(84, var2);
                }
                var2 = kb.readSharedTextResource("reloadgame", (byte) 113);
                if (null != var2) {
                  AsyncUrlDownload.field_a = GameSubmissionSupport.decodeCp1252Bytes(117, var2);
                }
                var2 = kb.readSharedTextResource("toserverlist", (byte) 107);
                if (null != var2) {
                  WordDictionary.field_f = GameSubmissionSupport.decodeCp1252Bytes(110, var2);
                }
                var2 = kb.readSharedTextResource("tocustomersupport", (byte) 105);
                if (var2 != null) {
                  DialogMessagePane.field_C = GameSubmissionSupport.decodeCp1252Bytes(114, var2);
                }
                var2 = kb.readSharedTextResource("changedisplayname", (byte) 124);
                if (null != var2) {
                  of.field_b = GameSubmissionSupport.decodeCp1252Bytes(104, var2);
                }
                var2 = kb.readSharedTextResource("returntohomepage", (byte) 127);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(106, var2);
                }
                var2 = kb.readSharedTextResource("justplay", (byte) 123);
                if (var2 != null) {
                  AlphaWidgetContainer.field_z = GameSubmissionSupport.decodeCp1252Bytes(param0 + 120, var2);
                }
                var2 = kb.readSharedTextResource("justplay_excl", (byte) 106);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(119, var2);
                }
                var2 = kb.readSharedTextResource("login", (byte) 117);
                if (null != var2) {
                  ModalDialogHost.field_B = GameSubmissionSupport.decodeCp1252Bytes(120, var2);
                }
                var2 = kb.readSharedTextResource("goback", (byte) 116);
                if (var2 != null) {
                  ArchiveIndex.field_a = GameSubmissionSupport.decodeCp1252Bytes(95, var2);
                }
                var2 = kb.readSharedTextResource("otheroptions", (byte) 119);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(116, var2);
                }
                var2 = kb.readSharedTextResource("proceed", (byte) 121);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(102, var2);
                }
                var2 = kb.readSharedTextResource("connectingtoserver", (byte) 105);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(98, var2);
                }
                var2 = kb.readSharedTextResource("pleasewait", (byte) 126);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(120, var2);
                }
                var2 = kb.readSharedTextResource("logging_in", (byte) 125);
                if (var2 != null) {
                  AppletSessionCookieWriter.field_c = GameSubmissionSupport.decodeCp1252Bytes(89, var2);
                }
                var2 = kb.readSharedTextResource("reconnect", (byte) 127);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(112, var2);
                }
                var2 = kb.readSharedTextResource("backtoerror", (byte) 118);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 117, var2);
                }
                var2 = kb.readSharedTextResource("pleasecheckinternet", (byte) 127);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(99, var2);
                }
                var2 = kb.readSharedTextResource("attemptingtoreconnect", (byte) 106);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(89, var2);
                }
                var2 = kb.readSharedTextResource("connectionlost_reconnecting", (byte) 108);
                if (var2 != null) {
                  LabeledWidgetContainer.field_E = GameSubmissionSupport.decodeCp1252Bytes(120, var2);
                }
                var2 = kb.readSharedTextResource("connectionlost_withreason", (byte) 122);
                if (null != var2) {
                  TextLineMetrics.field_e = GameSubmissionSupport.decodeCp1252Bytes(126, var2);
                }
                var2 = kb.readSharedTextResource("passwordverificationrequired", (byte) 109);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(93, var2);
                }
                var2 = kb.readSharedTextResource("invalidpass", (byte) 111);
                if (var2 != null) {
                  ArchiveProvider.field_a = GameSubmissionSupport.decodeCp1252Bytes(112, var2);
                }
                var2 = kb.readSharedTextResource("retry", (byte) 121);
                if (null != var2) {
                  rc.field_b = GameSubmissionSupport.decodeCp1252Bytes(101, var2);
                }
                var2 = kb.readSharedTextResource("back", (byte) 109);
                if (var2 != null) {
                  GrowableIntArray.field_f = GameSubmissionSupport.decodeCp1252Bytes(96, var2);
                }
                var2 = kb.readSharedTextResource("exitfullscreenmode", (byte) 106);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(122, var2);
                }
                var2 = kb.readSharedTextResource("quittowebsite", (byte) 119);
                if (null != var2) {
                  LeaderboardPlayerEntry.field_b = GameSubmissionSupport.decodeCp1252Bytes(param0 + 110, var2);
                }
                var2 = kb.readSharedTextResource("connectionrestored", (byte) 105);
                if (var2 != null) {
                  cc.field_b = GameSubmissionSupport.decodeCp1252Bytes(86, var2);
                }
                var2 = kb.readSharedTextResource("warning_ifyouquit", (byte) 120);
                if (null != var2) {
                  je.field_a = GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 106, var2);
                }
                var2 = kb.readSharedTextResource("warning_ifyouquitorleavepage", (byte) 122);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 87, var2);
                }
                var2 = kb.readSharedTextResource("resubscribe_withoutlosing_fs", (byte) 123);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(119, var2);
                }
                var2 = kb.readSharedTextResource("resubscribe_withoutlosing", (byte) 126);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(85, var2);
                }
                var2 = kb.readSharedTextResource("customersupport_withoutlosing_fs", (byte) 126);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(114, var2);
                }
                var2 = kb.readSharedTextResource("customersupport_withoutlosing", (byte) 116);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(85, var2);
                }
                var2 = kb.readSharedTextResource("js5help_withoutlosing_fs", (byte) 123);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(120, var2);
                }
                var2 = kb.readSharedTextResource("js5help_withoutlosing", (byte) 127);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(107, var2);
                }
                var2 = kb.readSharedTextResource("checkinternet_withoutlosing_fs", (byte) 115);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 119, var2);
                }
                var2 = kb.readSharedTextResource("checkinternet_withoutlosing", (byte) 105);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(109, var2);
                }
                var2 = kb.readSharedTextResource("create_intro", (byte) 126);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(84, var2);
                }
                var2 = kb.readSharedTextResource("create_sameaccounttip_unnamed", (byte) 110);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(85, var2);
                }
                var2 = kb.readSharedTextResource("dateofbirthprompt", (byte) 121);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 109, var2);
                }
                var2 = kb.readSharedTextResource("fetchingcountrylist", (byte) 126);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(84, var2);
                }
                var2 = kb.readSharedTextResource("countryprompt", (byte) 109);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(118, var2);
                }
                var2 = kb.readSharedTextResource("countrylisterror", (byte) 120);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(119, var2);
                }
                var2 = kb.readSharedTextResource("theonlypersonalquestions", (byte) 122);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(121, var2);
                }
                var2 = kb.readSharedTextResource("create_submittingdata", (byte) 123);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 92, var2);
                }
                var2 = kb.readSharedTextResource("check", (byte) 121);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 127, var2);
                }
                var2 = kb.readSharedTextResource("create_pleasechooseausername", (byte) 119);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(109, var2);
                }
                var2 = kb.readSharedTextResource("create_usernameblurb", (byte) 122);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(118, var2);
                }
                var2 = kb.readSharedTextResource("checkingavailability", (byte) 108);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 116, var2);
                }
                var2 = kb.readSharedTextResource("checking", (byte) 120);
                if (null != var2) {
                  WidgetStyleDefinition.field_X = GameSubmissionSupport.decodeCp1252Bytes(86, var2);
                }
                var2 = kb.readSharedTextResource("create_namealreadytaken", (byte) 113);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(113, var2);
                }
                var2 = kb.readSharedTextResource("create_sameaccounttip_named", (byte) 106);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(125, var2);
                }
                var2 = kb.readSharedTextResource("create_nosuggestions", (byte) 111);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(86, var2);
                }
                var2 = kb.readSharedTextResource("create_alternativelygoback", (byte) 127);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(121, var2);
                }
                var2 = kb.readSharedTextResource("create_available", (byte) 125);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(121, var2);
                }
                var2 = kb.readSharedTextResource("create_willnowshowtermsandconditions", (byte) 126);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(119, var2);
                }
                var2 = kb.readSharedTextResource("fetchingterms", (byte) 108);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 116, var2);
                }
                var2 = kb.readSharedTextResource("termserror", (byte) 120);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(83, var2);
                }
                var2 = kb.readSharedTextResource("create_iagree", (byte) 109);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(100, var2);
                }
                var2 = kb.readSharedTextResource("create_idisagree", (byte) 124);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(108, var2);
                }
                var2 = kb.readSharedTextResource("create_pleasescrolldowntoaccept", (byte) 126);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 107, var2);
                }
                var2 = kb.readSharedTextResource("create_linkaddress", (byte) 110);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(101, var2);
                }
                var2 = kb.readSharedTextResource("openinpopupwindow", (byte) 117);
                if (var2 != null) {
                  ModalDialog.field_E = GameSubmissionSupport.decodeCp1252Bytes(89, var2);
                }
                if (param0 != 7) {
                  ContextualRuntimeException.drawShadedTriangle(-73, -128, 4, -48, -51, 80, -121, -83, -75, (byte) 70, 69, 52, 57, -118, -119, -35);
                }
                var2 = kb.readSharedTextResource("create", (byte) 112);
                if (var2 != null) {
                  ModalDialogHost.field_A = GameSubmissionSupport.decodeCp1252Bytes(123, var2);
                }
                var2 = kb.readSharedTextResource("create_pleasechooseapassword", (byte) 116);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(124, var2);
                }
                var2 = kb.readSharedTextResource("create_passwordblurb", (byte) 111);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 119, var2);
                }
                var2 = kb.readSharedTextResource("create_nevergivepassword", (byte) 111);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 112, var2);
                }
                var2 = kb.readSharedTextResource("creatingyouraccount", (byte) 112);
                if (var2 != null) {
                  IterableNodeHashTable.field_i = GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 118, var2);
                }
                var2 = kb.readSharedTextResource("create_youmustaccept", (byte) 116);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(111, var2);
                }
                var2 = kb.readSharedTextResource("create_passwordsdifferent", (byte) 109);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(100, var2);
                }
                var2 = kb.readSharedTextResource("create_success", (byte) 111);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 107, var2);
                }
                var2 = kb.readSharedTextResource("day", (byte) 123);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 117, var2);
                }
                var2 = kb.readSharedTextResource("month", (byte) 109);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(88, var2);
                }
                var2 = kb.readSharedTextResource("year", (byte) 114);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(115, var2);
                }
                var2 = kb.readSharedTextResource("monthnames,0", (byte) 113);
                if (var2 != null) {
                  StripedProgressWidget.field_E[0] = GameSubmissionSupport.decodeCp1252Bytes(101, var2);
                }
                var2 = kb.readSharedTextResource("monthnames,1", (byte) 109);
                if (var2 != null) {
                  StripedProgressWidget.field_E[1] = GameSubmissionSupport.decodeCp1252Bytes(108, var2);
                }
                var2 = kb.readSharedTextResource("monthnames,2", (byte) 111);
                if (var2 != null) {
                  StripedProgressWidget.field_E[2] = GameSubmissionSupport.decodeCp1252Bytes(114, var2);
                }
                var2 = kb.readSharedTextResource("monthnames,3", (byte) 125);
                if (null != var2) {
                  StripedProgressWidget.field_E[3] = GameSubmissionSupport.decodeCp1252Bytes(86, var2);
                }
                var2 = kb.readSharedTextResource("monthnames,4", (byte) 117);
                if (null != var2) {
                  StripedProgressWidget.field_E[4] = GameSubmissionSupport.decodeCp1252Bytes(89, var2);
                }
                var2 = kb.readSharedTextResource("monthnames,5", (byte) 110);
                if (var2 != null) {
                  StripedProgressWidget.field_E[5] = GameSubmissionSupport.decodeCp1252Bytes(120, var2);
                }
                var2 = kb.readSharedTextResource("monthnames,6", (byte) 122);
                if (null != var2) {
                  StripedProgressWidget.field_E[6] = GameSubmissionSupport.decodeCp1252Bytes(100, var2);
                }
                var2 = kb.readSharedTextResource("monthnames,7", (byte) 105);
                if (null != var2) {
                  StripedProgressWidget.field_E[7] = GameSubmissionSupport.decodeCp1252Bytes(118, var2);
                }
                var2 = kb.readSharedTextResource("monthnames,8", (byte) 120);
                if (var2 != null) {
                  StripedProgressWidget.field_E[8] = GameSubmissionSupport.decodeCp1252Bytes(111, var2);
                }
                var2 = kb.readSharedTextResource("monthnames,9", (byte) 110);
                if (null != var2) {
                  StripedProgressWidget.field_E[9] = GameSubmissionSupport.decodeCp1252Bytes(98, var2);
                }
                var2 = kb.readSharedTextResource("monthnames,10", (byte) 109);
                if (null != var2) {
                  StripedProgressWidget.field_E[10] = GameSubmissionSupport.decodeCp1252Bytes(110, var2);
                }
                var2 = kb.readSharedTextResource("monthnames,11", (byte) 109);
                if (var2 != null) {
                  StripedProgressWidget.field_E[11] = GameSubmissionSupport.decodeCp1252Bytes(85, var2);
                }
                var2 = kb.readSharedTextResource("create_welcome", (byte) 105);
                if (null != var2) {
                  SecondaryLinkHashTable.field_d = GameSubmissionSupport.decodeCp1252Bytes(106, var2);
                }
                var2 = kb.readSharedTextResource("create_u13_welcome", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(107, var2);
                }
                var2 = kb.readSharedTextResource("create_createanaccount", (byte) 114);
                if (null != var2) {
                  je.field_c = GameSubmissionSupport.decodeCp1252Bytes(98, var2);
                }
                var2 = kb.readSharedTextResource("create_username", (byte) 109);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(104, var2);
                }
                var2 = kb.readSharedTextResource("create_displayname", (byte) 112);
                if (null != var2) {
                  ResizableModalDialog.field_O = GameSubmissionSupport.decodeCp1252Bytes(123, var2);
                }
                var2 = kb.readSharedTextResource("create_password", (byte) 116);
                if (var2 != null) {
                  DialogMessagePane.field_y = GameSubmissionSupport.decodeCp1252Bytes(86, var2);
                }
                var2 = kb.readSharedTextResource("create_password_confirm", (byte) 112);
                if (null != var2) {
                  field_d = GameSubmissionSupport.decodeCp1252Bytes(109, var2);
                }
                var2 = kb.readSharedTextResource("create_email", (byte) 118);
                if (var2 != null) {
                  EditableTextField.field_I = GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 121, var2);
                }
                var2 = kb.readSharedTextResource("create_email_confirm", (byte) 110);
                if (var2 != null) {
                  SecondaryNodeDeque.field_i = GameSubmissionSupport.decodeCp1252Bytes(117, var2);
                }
                var2 = kb.readSharedTextResource("create_age", (byte) 113);
                if (null != var2) {
                  StripedProgressWidget.field_A = GameSubmissionSupport.decodeCp1252Bytes(96, var2);
                }
                var2 = kb.readSharedTextResource("create_u13_email", (byte) 105);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(102, var2);
                }
                var2 = kb.readSharedTextResource("create_u13_email_confirm", (byte) 126);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 117, var2);
                }
                var2 = kb.readSharedTextResource("create_dob", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 76, var2);
                }
                var2 = kb.readSharedTextResource("create_country", (byte) 108);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(115, var2);
                }
                var2 = kb.readSharedTextResource("create_alternatives_header", (byte) 124);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 97, var2);
                }
                var2 = kb.readSharedTextResource("create_alternatives_select", (byte) 116);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(108, var2);
                }
                var2 = kb.readSharedTextResource("create_suggestions", (byte) 112);
                if (var2 != null) {
                  ae.field_d = GameSubmissionSupport.decodeCp1252Bytes(122, var2);
                }
                var2 = kb.readSharedTextResource("create_more_suggestions", (byte) 110);
                if (null != var2) {
                  TextHotspotBounds.field_p = GameSubmissionSupport.decodeCp1252Bytes(122, var2);
                }
                var2 = kb.readSharedTextResource("create_select_alternative", (byte) 118);
                if (null != var2) {
                  ae.field_c = GameSubmissionSupport.decodeCp1252Bytes(param0 + 86, var2);
                }
                var2 = kb.readSharedTextResource("create_optin_news", (byte) 111);
                if (null != var2) {
                  ArchiveNetworkClient.field_o = GameSubmissionSupport.decodeCp1252Bytes(120, var2);
                }
                var2 = kb.readSharedTextResource("create_agreeterms", (byte) 106);
                if (null != var2) {
                  gk.field_g = GameSubmissionSupport.decodeCp1252Bytes(83, var2);
                }
                var2 = kb.readSharedTextResource("create_u13terms", (byte) 119);
                if (var2 != null) {
                  ua.field_b = GameSubmissionSupport.decodeCp1252Bytes(90, var2);
                }
                var2 = kb.readSharedTextResource("login_username_email", (byte) 112);
                if (var2 != null) {
                  SoftwareMesh.field_q = GameSubmissionSupport.decodeCp1252Bytes(93, var2);
                }
                var2 = kb.readSharedTextResource("login_username", (byte) 127);
                if (var2 != null) {
                  GrowableIntArray.field_b = GameSubmissionSupport.decodeCp1252Bytes(96, var2);
                }
                var2 = kb.readSharedTextResource("login_email", (byte) 117);
                if (var2 != null) {
                  SecondaryNodeDeque.field_c = GameSubmissionSupport.decodeCp1252Bytes(99, var2);
                }
                var2 = kb.readSharedTextResource("login_username_tooltip", (byte) 113);
                if (null != var2) {
                  AccountNameValidationResult.field_e = GameSubmissionSupport.decodeCp1252Bytes(83, var2);
                }
                var2 = kb.readSharedTextResource("login_password_tooltip", (byte) 121);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(88, var2);
                }
                var2 = kb.readSharedTextResource("login_login_tooltip", (byte) 114);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 109, var2);
                }
                var2 = kb.readSharedTextResource("login_create_tooltip", (byte) 117);
                if (var2 != null) {
                  uf.field_b = GameSubmissionSupport.decodeCp1252Bytes(111, var2);
                }
                var2 = kb.readSharedTextResource("login_justplay_tooltip", (byte) 126);
                if (var2 != null) {
                  DialRenderer.field_a = GameSubmissionSupport.decodeCp1252Bytes(98, var2);
                }
                var2 = kb.readSharedTextResource("login_back_tooltip", (byte) 107);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(106, var2);
                }
                var2 = kb.readSharedTextResource("login_no_displayname", (byte) 114);
                if (null != var2) {
                  WidgetStyleDefinition.field_P = GameSubmissionSupport.decodeCp1252Bytes(113, var2);
                }
                var2 = kb.readSharedTextResource("create_username_tooltip", (byte) 127);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 107, var2);
                }
                var2 = kb.readSharedTextResource("create_username_hint", (byte) 113);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(90, var2);
                }
                var2 = kb.readSharedTextResource("create_displayname_tooltip", (byte) 110);
                if (var2 != null) {
                  mf.field_a = GameSubmissionSupport.decodeCp1252Bytes(96, var2);
                }
                var2 = kb.readSharedTextResource("create_displayname_hint", (byte) 115);
                if (null != var2) {
                  StartupMenuSupport.field_b = GameSubmissionSupport.decodeCp1252Bytes(93, var2);
                }
                var2 = kb.readSharedTextResource("create_password_tooltip", (byte) 116);
                if (null != var2) {
                  GameApplet.field_g = GameSubmissionSupport.decodeCp1252Bytes(param0 + 108, var2);
                }
                var2 = kb.readSharedTextResource("create_password_hint", (byte) 112);
                if (null != var2) {
                  BoundedRandomAccessFile.field_a = GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 117, var2);
                }
                var2 = kb.readSharedTextResource("create_password_confirm_tooltip", (byte) 127);
                if (null != var2) {
                  AppletSessionCookieWriter.field_b = GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 123, var2);
                }
                var2 = kb.readSharedTextResource("create_email_tooltip", (byte) 117);
                if (null != var2) {
                  aa.field_c = GameSubmissionSupport.decodeCp1252Bytes(83, var2);
                }
                var2 = kb.readSharedTextResource("create_email_confirm_tooltip", (byte) 126);
                if (null != var2) {
                  ProgressDialog.field_V = GameSubmissionSupport.decodeCp1252Bytes(86, var2);
                }
                var2 = kb.readSharedTextResource("create_age_tooltip", (byte) 124);
                if (null != var2) {
                  UsernameLoginCredentials.field_l = GameSubmissionSupport.decodeCp1252Bytes(param0 + 81, var2);
                }
                var2 = kb.readSharedTextResource("create_optin_news_tooltip", (byte) 117);
                if (var2 != null) {
                  RasterStateSnapshot.field_l = GameSubmissionSupport.decodeCp1252Bytes(106, var2);
                }
                var2 = kb.readSharedTextResource("create_u13_email_tooltip", (byte) 117);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 91, var2);
                }
                var2 = kb.readSharedTextResource("create_u13_email_confirm_tooltip", (byte) 107);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(116, var2);
                }
                var2 = kb.readSharedTextResource("create_dob_tooltip", (byte) 115);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(101, var2);
                }
                var2 = kb.readSharedTextResource("create_country_tooltip", (byte) 113);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(86, var2);
                }
                var2 = kb.readSharedTextResource("create_optin_tooltip", (byte) 105);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(86, var2);
                }
                var2 = kb.readSharedTextResource("create_continue", (byte) 121);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(104, var2);
                }
                var2 = kb.readSharedTextResource("create_username_unavailable", (byte) 125);
                if (var2 != null) {
                  AppletSessionCookieWriter.field_e = GameSubmissionSupport.decodeCp1252Bytes(113, var2);
                }
                var2 = kb.readSharedTextResource("create_username_available", (byte) 122);
                if (null != var2) {
                  WeightedLruCache.field_e = GameSubmissionSupport.decodeCp1252Bytes(106, var2);
                }
                var2 = kb.readSharedTextResource("create_alert_namelength", (byte) 119);
                if (null != var2) {
                  SpriteState.field_o = GameSubmissionSupport.decodeCp1252Bytes(param0 + 103, var2);
                }
                var2 = kb.readSharedTextResource("create_alert_namechars", (byte) 127);
                if (null != var2) {
                  LoginPanel.field_C = GameSubmissionSupport.decodeCp1252Bytes(105, var2);
                }
                var2 = kb.readSharedTextResource("create_alert_nameleadingspace", (byte) 127);
                if (null != var2) {
                  CheckboxStyle.field_d = GameSubmissionSupport.decodeCp1252Bytes(120, var2);
                }
                var2 = kb.readSharedTextResource("create_alert_doublespace", (byte) 111);
                if (null != var2) {
                  LoadingCanvasPresenter.field_g = GameSubmissionSupport.decodeCp1252Bytes(83, var2);
                }
                var2 = kb.readSharedTextResource("create_alert_passchars", (byte) 118);
                if (var2 != null) {
                  StripedProgressWidget.field_H = GameSubmissionSupport.decodeCp1252Bytes(125, var2);
                }
                var2 = kb.readSharedTextResource("create_alert_passrepeated", (byte) 112);
                if (var2 != null) {
                  DualLinkNode.field_i = GameSubmissionSupport.decodeCp1252Bytes(119, var2);
                }
                var2 = kb.readSharedTextResource("create_alert_passlength", (byte) 126);
                if (var2 != null) {
                  ValidationStatusWidget.field_I = GameSubmissionSupport.decodeCp1252Bytes(114, var2);
                }
                var2 = kb.readSharedTextResource("create_alert_passcontainsname", (byte) 113);
                if (null != var2) {
                  ae.field_b = GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 96, var2);
                }
                var2 = kb.readSharedTextResource("create_alert_passcontainsemail", (byte) 113);
                if (var2 != null) {
                  AppletSessionCookieWriter.field_d = GameSubmissionSupport.decodeCp1252Bytes(121, var2);
                }
                var2 = kb.readSharedTextResource("create_alert_passcontainsname_partial", (byte) 110);
                if (null != var2) {
                  IntrusiveDeque.field_c = GameSubmissionSupport.decodeCp1252Bytes(87, var2);
                }
                var2 = kb.readSharedTextResource("create_alert_checkname", (byte) 108);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(120, var2);
                }
                var2 = kb.readSharedTextResource("create_alert_invalidemail", (byte) 119);
                if (null != var2) {
                  uc.field_c = GameSubmissionSupport.decodeCp1252Bytes(110, var2);
                }
                var2 = kb.readSharedTextResource("create_alert_email_unavailable", (byte) 107);
                if (null != var2) {
                  hk.field_b = GameSubmissionSupport.decodeCp1252Bytes(111, var2);
                }
                var2 = kb.readSharedTextResource("create_alert_invaliddate", (byte) 112);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(107, var2);
                }
                var2 = kb.readSharedTextResource("create_alert_invalidage", (byte) 123);
                if (null != var2) {
                  SocketArchiveNetworkClient.field_A = GameSubmissionSupport.decodeCp1252Bytes(84, var2);
                }
                var2 = kb.readSharedTextResource("create_alert_yearrange", (byte) 111);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(91, var2);
                }
                var2 = kb.readSharedTextResource("create_alert_mismatch", (byte) 117);
                if (null != var2) {
                  AlphaWidgetContainer.field_C = GameSubmissionSupport.decodeCp1252Bytes(118, var2);
                }
                var2 = kb.readSharedTextResource("create_passwordvalid", (byte) 113);
                if (null != var2) {
                  EmailValidationError.field_g = GameSubmissionSupport.decodeCp1252Bytes(116, var2);
                }
                var2 = kb.readSharedTextResource("create_emailvalid", (byte) 115);
                if (null != var2) {
                  UsernameLoginCredentials.field_i = GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 81, var2);
                }
                var2 = kb.readSharedTextResource("create_account_success", (byte) 118);
                if (null != var2) {
                  PacketBuffer.field_i = GameSubmissionSupport.decodeCp1252Bytes(127, var2);
                }
                var2 = kb.readSharedTextResource("invalid_name", (byte) 107);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 88, var2);
                }
                var2 = kb.readSharedTextResource("cannot_add_yourself", (byte) 112);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 83, var2);
                }
                var2 = kb.readSharedTextResource("unable_to_add_friend", (byte) 118);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(103, var2);
                }
                var2 = kb.readSharedTextResource("unable_to_add_ignore", (byte) 125);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(103, var2);
                }
                var2 = kb.readSharedTextResource("unable_to_delete_friend", (byte) 110);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(89, var2);
                }
                var2 = kb.readSharedTextResource("unable_to_delete_ignore", (byte) 107);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(92, var2);
                }
                var2 = kb.readSharedTextResource("friendlistfull", (byte) 125);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(109, var2);
                }
                var2 = kb.readSharedTextResource("friendlistdupe", (byte) 113);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(114, var2);
                }
                var2 = kb.readSharedTextResource("friendnotfound", (byte) 112);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 104, var2);
                }
                var2 = kb.readSharedTextResource("ignorelistfull", (byte) 107);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(111, var2);
                }
                var2 = kb.readSharedTextResource("ignorelistdupe", (byte) 127);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(112, var2);
                }
                var2 = kb.readSharedTextResource("ignorenotfound", (byte) 113);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 91, var2);
                }
                var2 = kb.readSharedTextResource("removeignorefirst", (byte) 114);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(118, var2);
                }
                var2 = kb.readSharedTextResource("removefriendfirst", (byte) 114);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 78, var2);
                }
                var2 = kb.readSharedTextResource("enterfriend_add", (byte) 123);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 90, var2);
                }
                var2 = kb.readSharedTextResource("enterfriend_del", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(116, var2);
                }
                var2 = kb.readSharedTextResource("enterignore_add", (byte) 108);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(89, var2);
                }
                var2 = kb.readSharedTextResource("enterignore_del", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 88, var2);
                }
                var2 = kb.readSharedTextResource("text_removed_from_game", (byte) 107);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(91, var2);
                }
                var2 = kb.readSharedTextResource("text_lobby_pleaselogin_free", (byte) 126);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(110, var2);
                }
                var2 = kb.readSharedTextResource("opengl", (byte) 114);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(119, var2);
                }
                var2 = kb.readSharedTextResource("sse", (byte) 118);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(100, var2);
                }
                var2 = kb.readSharedTextResource("purejava", (byte) 125);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(102, var2);
                }
                var2 = kb.readSharedTextResource("waitingfor_graphics", (byte) 111);
                if (null != var2) {
                  GameMenuScreen.field_a = GameSubmissionSupport.decodeCp1252Bytes(119, var2);
                }
                var2 = kb.readSharedTextResource("waitingfor_models", (byte) 121);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(125, var2);
                }
                var2 = kb.readSharedTextResource("waitingfor_fonts", (byte) 122);
                if (null != var2) {
                  ByteStorage.field_a = GameSubmissionSupport.decodeCp1252Bytes(param0 + 84, var2);
                }
                var2 = kb.readSharedTextResource("waitingfor_soundeffects", (byte) 113);
                if (null != var2) {
                  LabeledWidgetContainer.field_H = GameSubmissionSupport.decodeCp1252Bytes(116, var2);
                }
                var2 = kb.readSharedTextResource("waitingfor_music", (byte) 112);
                if (var2 != null) {
                  i.field_d = GameSubmissionSupport.decodeCp1252Bytes(125, var2);
                }
                var2 = kb.readSharedTextResource("waitingfor_instruments", (byte) 114);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 106, var2);
                }
                var2 = kb.readSharedTextResource("waitingfor_levels", (byte) 121);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(96, var2);
                }
                var2 = kb.readSharedTextResource("waitingfor_extradata", (byte) 124);
                if (var2 != null) {
                  gk.field_a = GameSubmissionSupport.decodeCp1252Bytes(85, var2);
                }
                var2 = kb.readSharedTextResource("waitingfor_languages", (byte) 111);
                if (null != var2) {
                  AlternateUsernameLoginCredentials.field_r = GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 80, var2);
                }
                var2 = kb.readSharedTextResource("waitingfor_textures", (byte) 111);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(104, var2);
                }
                var2 = kb.readSharedTextResource("waitingfor_animations", (byte) 122);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(99, var2);
                }
                var2 = kb.readSharedTextResource("loading_graphics", (byte) 119);
                if (var2 != null) {
                  aa.field_f = GameSubmissionSupport.decodeCp1252Bytes(127, var2);
                }
                var2 = kb.readSharedTextResource("loading_models", (byte) 106);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(90, var2);
                }
                var2 = kb.readSharedTextResource("loading_fonts", (byte) 113);
                if (var2 != null) {
                  i.field_c = GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 92, var2);
                }
                var2 = kb.readSharedTextResource("loading_soundeffects", (byte) 108);
                if (var2 != null) {
                  IndexedSpriteState.field_e = GameSubmissionSupport.decodeCp1252Bytes(88, var2);
                }
                var2 = kb.readSharedTextResource("loading_music", (byte) 115);
                if (var2 != null) {
                  LoginMethod.field_e = GameSubmissionSupport.decodeCp1252Bytes(85, var2);
                }
                var2 = kb.readSharedTextResource("loading_instruments", (byte) 108);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(103, var2);
                }
                var2 = kb.readSharedTextResource("loading_levels", (byte) 108);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(91, var2);
                }
                var2 = kb.readSharedTextResource("loading_extradata", (byte) 112);
                if (null != var2) {
                  fj.field_b = GameSubmissionSupport.decodeCp1252Bytes(109, var2);
                }
                var2 = kb.readSharedTextResource("loading_languages", (byte) 110);
                if (null != var2) {
                  ne.field_c = GameSubmissionSupport.decodeCp1252Bytes(91, var2);
                }
                var2 = kb.readSharedTextResource("loading_textures", (byte) 107);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(101, var2);
                }
                var2 = kb.readSharedTextResource("loading_animations", (byte) 124);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(102, var2);
                }
                var2 = kb.readSharedTextResource("unpacking_graphics", (byte) 105);
                if (var2 != null) {
                  AppletHostLookup.field_b = GameSubmissionSupport.decodeCp1252Bytes(119, var2);
                }
                var2 = kb.readSharedTextResource("unpacking_models", (byte) 109);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 85, var2);
                }
                var2 = kb.readSharedTextResource("unpacking_soundeffects", (byte) 113);
                if (null != var2) {
                  EmailValidationError.field_c = GameSubmissionSupport.decodeCp1252Bytes(param0 + 116, var2);
                }
                var2 = kb.readSharedTextResource("unpacking_music", (byte) 106);
                if (null != var2) {
                  IntHashTable.field_f = GameSubmissionSupport.decodeCp1252Bytes(83, var2);
                }
                var2 = kb.readSharedTextResource("unpacking_levels", (byte) 117);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(87, var2);
                }
                var2 = kb.readSharedTextResource("unpacking_languages", (byte) 123);
                if (null != var2) {
                  EmailFormatValidator.field_k = GameSubmissionSupport.decodeCp1252Bytes(104, var2);
                }
                var2 = kb.readSharedTextResource("unpacking_animations", (byte) 116);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(123, var2);
                }
                var2 = kb.readSharedTextResource("unpacking_toolkit", (byte) 114);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(111, var2);
                }
                var2 = kb.readSharedTextResource("instructions", (byte) 120);
                if (null != var2) {
                  StripedProgressWidget.field_v = GameSubmissionSupport.decodeCp1252Bytes(param0 + 85, var2);
                }
                var2 = kb.readSharedTextResource("tutorial", (byte) 121);
                if (var2 != null) {
                  field_e = GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 82, var2);
                }
                var2 = kb.readSharedTextResource("playtutorial", (byte) 123);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(98, var2);
                }
                var2 = kb.readSharedTextResource("sound_colon", (byte) 109);
                if (var2 != null) {
                  SecondaryNodeDeque.field_f = GameSubmissionSupport.decodeCp1252Bytes(94, var2);
                }
                var2 = kb.readSharedTextResource("music_colon", (byte) 109);
                if (null != var2) {
                  LoginCredentials.field_e = GameSubmissionSupport.decodeCp1252Bytes(116, var2);
                }
                var2 = kb.readSharedTextResource("fullscreen", (byte) 116);
                if (null != var2) {
                  TextHotspotBounds.field_m = GameSubmissionSupport.decodeCp1252Bytes(116, var2);
                }
                var2 = kb.readSharedTextResource("screensize", (byte) 106);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 110, var2);
                }
                var2 = kb.readSharedTextResource("highscores", (byte) 115);
                if (var2 != null) {
                  CacheEntry.field_m = GameSubmissionSupport.decodeCp1252Bytes(param0 + 120, var2);
                }
                var2 = kb.readSharedTextResource("rankings", (byte) 122);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(105, var2);
                }
                var2 = kb.readSharedTextResource("achievements", (byte) 116);
                if (null != var2) {
                  aa.field_h = GameSubmissionSupport.decodeCp1252Bytes(116, var2);
                }
                var2 = kb.readSharedTextResource("achievementsthisgame", (byte) 123);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(103, var2);
                }
                var2 = kb.readSharedTextResource("achievementsthissession", (byte) 112);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 100, var2);
                }
                var2 = kb.readSharedTextResource("watchintroduction", (byte) 124);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(91, var2);
                }
                var2 = kb.readSharedTextResource("quit", (byte) 120);
                if (null != var2) {
                  cc.field_c = GameSubmissionSupport.decodeCp1252Bytes(102, var2);
                }
                var2 = kb.readSharedTextResource("login_createaccount", (byte) 110);
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  BufferedRandomAccessFile.field_b = GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 123, var2);
                }
                var2 = kb.readSharedTextResource("tohighscores", (byte) 109);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(114, var2);
                }
                var2 = kb.readSharedTextResource("returntomainmenu", (byte) 116);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 80, var2);
                }
                var2 = kb.readSharedTextResource("returntopausemenu", (byte) 108);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 80, var2);
                }
                var2 = kb.readSharedTextResource("returntooptionsmenu_notpaused", (byte) 116);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(94, var2);
                }
                var2 = kb.readSharedTextResource("mainmenu", (byte) 119);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 101, var2);
                }
                var2 = kb.readSharedTextResource("pausemenu", (byte) 108);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 127, var2);
                }
                var2 = kb.readSharedTextResource("optionsmenu_notpaused", (byte) 120);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(99, var2);
                }
                var2 = kb.readSharedTextResource("menu", (byte) 108);
                if (null != var2) {
                  RasterStateSnapshot.field_i = GameSubmissionSupport.decodeCp1252Bytes(102, var2);
                }
                var2 = kb.readSharedTextResource("selectlevel", (byte) 114);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(83, var2);
                }
                var2 = kb.readSharedTextResource("nextlevel", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 97, var2);
                }
                var2 = kb.readSharedTextResource("startgame", (byte) 117);
                if (null != var2) {
                  EmailFormatValidator.field_j = GameSubmissionSupport.decodeCp1252Bytes(110, var2);
                }
                var2 = kb.readSharedTextResource("newgame", (byte) 119);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(118, var2);
                }
                var2 = kb.readSharedTextResource("resumegame", (byte) 125);
                if (var2 != null) {
                  IntrusiveNode.field_e = GameSubmissionSupport.decodeCp1252Bytes(122, var2);
                }
                var2 = kb.readSharedTextResource("resumetutorial", (byte) 113);
                if (null != var2) {
                  SectorCacheStore.field_c = GameSubmissionSupport.decodeCp1252Bytes(125, var2);
                }
                var2 = kb.readSharedTextResource("skip", (byte) 112);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(91, var2);
                }
                var2 = kb.readSharedTextResource("skiptutorial", (byte) 117);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(113, var2);
                }
                var2 = kb.readSharedTextResource("skipending", (byte) 106);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(124, var2);
                }
                var2 = kb.readSharedTextResource("restartlevel", (byte) 117);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 96, var2);
                }
                var2 = kb.readSharedTextResource("endtest", (byte) 112);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(102, var2);
                }
                var2 = kb.readSharedTextResource("endgame", (byte) 120);
                if (var2 != null) {
                  PendingServiceAcknowledgement.endGameLabel = GameSubmissionSupport.decodeCp1252Bytes(param0 + 101, var2);
                }
                var2 = kb.readSharedTextResource("endtutorial", (byte) 108);
                if (null != var2) {
                  i.field_e = GameSubmissionSupport.decodeCp1252Bytes(99, var2);
                }
                var2 = kb.readSharedTextResource("ok", (byte) 115);
                if (null != var2) {
                  Transmogrify.field_E = GameSubmissionSupport.decodeCp1252Bytes(109, var2);
                }
                var2 = kb.readSharedTextResource("on", (byte) 111);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(107, var2);
                }
                var2 = kb.readSharedTextResource("off", (byte) 112);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(102, var2);
                }
                var2 = kb.readSharedTextResource("previous", (byte) 115);
                if (var2 != null) {
                  ValidationStatusWidget.field_M = GameSubmissionSupport.decodeCp1252Bytes(89, var2);
                }
                var2 = kb.readSharedTextResource("prev", (byte) 111);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(113, var2);
                }
                var2 = kb.readSharedTextResource("next", (byte) 117);
                if (null != var2) {
                  ArchiveSourceManager.field_a = GameSubmissionSupport.decodeCp1252Bytes(114, var2);
                }
                var2 = kb.readSharedTextResource("graphics_colon", (byte) 119);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(126, var2);
                }
                var2 = kb.readSharedTextResource("hotseatmultiplayer", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(119, var2);
                }
                var2 = kb.readSharedTextResource("entermultiplayerlobby", (byte) 127);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(93, var2);
                }
                var2 = kb.readSharedTextResource("singleplayergame", (byte) 117);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(113, var2);
                }
                var2 = kb.readSharedTextResource("returntogame", (byte) 114);
                if (var2 != null) {
                  MidiPcmStream.field_L = GameSubmissionSupport.decodeCp1252Bytes(120, var2);
                }
                var2 = kb.readSharedTextResource("endgameresign", (byte) 108);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(97, var2);
                }
                var2 = kb.readSharedTextResource("offerdraw", (byte) 116);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 111, var2);
                }
                var2 = kb.readSharedTextResource("canceldraw", (byte) 126);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 113, var2);
                }
                var2 = kb.readSharedTextResource("acceptdraw", (byte) 111);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(86, var2);
                }
                var2 = kb.readSharedTextResource("resign", (byte) 113);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(107, var2);
                }
                var2 = kb.readSharedTextResource("returntolobby", (byte) 105);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 90, var2);
                }
                var2 = kb.readSharedTextResource("cont", (byte) 114);
                if (var2 != null) {
                  StripedProgressWidget.field_I = GameSubmissionSupport.decodeCp1252Bytes(121, var2);
                }
                var2 = kb.readSharedTextResource("continue_spectating", (byte) 121);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(120, var2);
                }
                var2 = kb.readSharedTextResource("messages", (byte) 116);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(112, var2);
                }
                var2 = kb.readSharedTextResource("graphics_fastest", (byte) 112);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(99, var2);
                }
                var2 = kb.readSharedTextResource("graphics_medium", (byte) 106);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 112, var2);
                }
                var2 = kb.readSharedTextResource("graphics_best", (byte) 125);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(96, var2);
                }
                var2 = kb.readSharedTextResource("graphics_directx", (byte) 113);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(118, var2);
                }
                var2 = kb.readSharedTextResource("graphics_opengl", (byte) 110);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 97, var2);
                }
                var2 = kb.readSharedTextResource("graphics_java", (byte) 119);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(115, var2);
                }
                var2 = kb.readSharedTextResource("graphics_quality_high", (byte) 121);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(93, var2);
                }
                var2 = kb.readSharedTextResource("graphics_quality_low", (byte) 107);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(113, var2);
                }
                var2 = kb.readSharedTextResource("graphics_mode", (byte) 116);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(83, var2);
                }
                var2 = kb.readSharedTextResource("graphics_quality", (byte) 111);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(124, var2);
                }
                var2 = kb.readSharedTextResource("mode", (byte) 123);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(119, var2);
                }
                var2 = kb.readSharedTextResource("quality", (byte) 111);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 90, var2);
                }
                var2 = kb.readSharedTextResource("keys", (byte) 117);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 127, var2);
                }
                var2 = kb.readSharedTextResource("objective", (byte) 123);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(87, var2);
                }
                var2 = kb.readSharedTextResource("currentobjective", (byte) 116);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(91, var2);
                }
                var2 = kb.readSharedTextResource("pressescforpausemenu", (byte) 117);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(126, var2);
                }
                var2 = kb.readSharedTextResource("pressescforpausemenuortoskiptutorial", (byte) 119);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(93, var2);
                }
                var2 = kb.readSharedTextResource("pressescforoptionsmenu_doesntpause", (byte) 108);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 110, var2);
                }
                var2 = kb.readSharedTextResource("pressescforoptionsmenu_doesntpause_short", (byte) 115);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(120, var2);
                }
                var2 = kb.readSharedTextResource("powerups", (byte) 127);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 116, var2);
                }
                var2 = kb.readSharedTextResource("latestlevel_suffix", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 90, var2);
                }
                var2 = kb.readSharedTextResource("unreachedlevel_name", (byte) 120);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(124, var2);
                }
                var2 = kb.readSharedTextResource("unreachedlevel_cannotplayreason", (byte) 106);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(112, var2);
                }
                var2 = kb.readSharedTextResource("unreachedlevel_cannotplayreason_shorter", (byte) 113);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 98, var2);
                }
                var2 = kb.readSharedTextResource("unreachedworld_cannotplayreason", (byte) 112);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 115, var2);
                }
                var2 = kb.readSharedTextResource("memberslevel_name", (byte) 118);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(113, var2);
                }
                var2 = kb.readSharedTextResource("memberslevel_cannotplayreason", (byte) 114);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(98, var2);
                }
                var2 = kb.readSharedTextResource("membersworld_cannotplayreason", (byte) 123);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(96, var2);
                }
                var2 = kb.readSharedTextResource("unreachedlevel_createtip", (byte) 109);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 84, var2);
                }
                var2 = kb.readSharedTextResource("unreachedlevel_createtip_line1", (byte) 117);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 88, var2);
                }
                var2 = kb.readSharedTextResource("unreachedlevel_createtip_line2", (byte) 106);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(84, var2);
                }
                var2 = kb.readSharedTextResource("unreachedlevel_logintip", (byte) 106);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(94, var2);
                }
                var2 = kb.readSharedTextResource("memberslevel_logintip", (byte) 110);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 77, var2);
                }
                var2 = kb.readSharedTextResource("displayname_none", (byte) 114);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(101, var2);
                }
                var2 = kb.readSharedTextResource("levelxofy1", (byte) 122);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(99, var2);
                }
                var2 = kb.readSharedTextResource("levelxofy2", (byte) 120);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(91, var2);
                }
                var2 = kb.readSharedTextResource("levelxofy", (byte) 127);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 97, var2);
                }
                var2 = kb.readSharedTextResource("ingame_level", (byte) 117);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(97, var2);
                }
                var2 = kb.readSharedTextResource("mouseoveranicon", (byte) 118);
                if (null != var2) {
                  DequeWidgetContainer.field_v = GameSubmissionSupport.decodeCp1252Bytes(105, var2);
                }
                var2 = kb.readSharedTextResource("notyetachieved", (byte) 120);
                if (var2 != null) {
                  LoginPanel.field_x = GameSubmissionSupport.decodeCp1252Bytes(106, var2);
                }
                var2 = kb.readSharedTextResource("achieved", (byte) 109);
                if (var2 != null) {
                  WhirlpoolHasher.field_i = GameSubmissionSupport.decodeCp1252Bytes(109, var2);
                }
                var2 = kb.readSharedTextResource("orbpoints", (byte) 108);
                if (null != var2) {
                  BufferedSocket.field_f = GameSubmissionSupport.decodeCp1252Bytes(111, var2);
                }
                var2 = kb.readSharedTextResource("orbcoins", (byte) 124);
                if (null != var2) {
                  DisplayNameSelectionPanel.field_F = GameSubmissionSupport.decodeCp1252Bytes(92, var2);
                }
                var2 = kb.readSharedTextResource("orbpoints_colon", (byte) 105);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(92, var2);
                }
                var2 = kb.readSharedTextResource("orbcoins_colon", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 94, var2);
                }
                var2 = kb.readSharedTextResource("achieved_colon_description", (byte) 124);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(94, var2);
                }
                var2 = kb.readSharedTextResource("secretachievement", (byte) 111);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 98, var2);
                }
                var2 = kb.readSharedTextResource("no_highscores", (byte) 120);
                if (var2 != null) {
                  th.field_e = GameSubmissionSupport.decodeCp1252Bytes(107, var2);
                }
                var2 = kb.readSharedTextResource("hs_name", (byte) 107);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 108, var2);
                }
                var2 = kb.readSharedTextResource("hs_level", (byte) 117);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 110, var2);
                }
                var2 = kb.readSharedTextResource("hs_fromlevel", (byte) 121);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(103, var2);
                }
                var2 = kb.readSharedTextResource("hs_tolevel", (byte) 108);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(115, var2);
                }
                var2 = kb.readSharedTextResource("hs_score", (byte) 112);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(96, var2);
                }
                var2 = kb.readSharedTextResource("hs_end", (byte) 115);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(110, var2);
                }
                var2 = kb.readSharedTextResource("ingame_score", (byte) 120);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(120, var2);
                }
                var2 = kb.readSharedTextResource("score_colon", (byte) 127);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(110, var2);
                }
                var2 = kb.readSharedTextResource("mp_leavegame", (byte) 109);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(113, var2);
                }
                var2 = kb.readSharedTextResource("mp_offerrematch", (byte) 120);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(121, var2);
                }
                var2 = kb.readSharedTextResource("mp_offerrematch_unrated", (byte) 125);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(104, var2);
                }
                var2 = kb.readSharedTextResource("mp_acceptrematch", (byte) 108);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(92, var2);
                }
                var2 = kb.readSharedTextResource("mp_acceptrematch_unrated", (byte) 127);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(124, var2);
                }
                var2 = kb.readSharedTextResource("mp_cancelrematch", (byte) 114);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(119, var2);
                }
                var2 = kb.readSharedTextResource("mp_cancelrematch_unrated", (byte) 127);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 117, var2);
                }
                var2 = kb.readSharedTextResource("mp_rematchnewgame", (byte) 123);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(109, var2);
                }
                var2 = kb.readSharedTextResource("mp_rematchnewgame_unrated", (byte) 123);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 112, var2);
                }
                var2 = kb.readSharedTextResource("mp_x_wantstodraw", (byte) 105);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(99, var2);
                }
                var2 = kb.readSharedTextResource("mp_x_offersrematch", (byte) 127);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(93, var2);
                }
                var2 = kb.readSharedTextResource("mp_x_offersrematch_unrated", (byte) 108);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(125, var2);
                }
                var2 = kb.readSharedTextResource("mp_youofferrematch", (byte) 127);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 115, var2);
                }
                var2 = kb.readSharedTextResource("mp_youofferrematch_unrated", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(121, var2);
                }
                var2 = kb.readSharedTextResource("mp_youofferdraw", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(122, var2);
                }
                var2 = kb.readSharedTextResource("mp_youresigned", (byte) 105);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(120, var2);
                }
                var2 = kb.readSharedTextResource("mp_youresigned_rematch", (byte) 125);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(127, var2);
                }
                var2 = kb.readSharedTextResource("mp_x_hasresignedandleft", (byte) 120);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(108, var2);
                }
                var2 = kb.readSharedTextResource("mp_x_hasresigned_rematch", (byte) 126);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(107, var2);
                }
                var2 = kb.readSharedTextResource("mp_x_hasresigned", (byte) 127);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(105, var2);
                }
                var2 = kb.readSharedTextResource("mp_x_hasleft", (byte) 127);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(124, var2);
                }
                var2 = kb.readSharedTextResource("mp_x_haswon", (byte) 110);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(112, var2);
                }
                var2 = kb.readSharedTextResource("mp_youhavewon", (byte) 114);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(93, var2);
                }
                var2 = kb.readSharedTextResource("mp_gamedrawn", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(122, var2);
                }
                var2 = kb.readSharedTextResource("mp_timeremaining", (byte) 107);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(84, var2);
                }
                var2 = kb.readSharedTextResource("mp_x_turn", (byte) 112);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(113, var2);
                }
                var2 = kb.readSharedTextResource("mp_yourturn", (byte) 115);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(119, var2);
                }
                var2 = kb.readSharedTextResource("gameover", (byte) 113);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(125, var2);
                }
                var2 = kb.readSharedTextResource("mp_hidechat", (byte) 115);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(89, var2);
                }
                var2 = kb.readSharedTextResource("mp_showchat_nounread", (byte) 105);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(111, var2);
                }
                var2 = kb.readSharedTextResource("mp_showchat_unread1", (byte) 122);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(101, var2);
                }
                var2 = kb.readSharedTextResource("mp_showchat_unread2", (byte) 119);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(124, var2);
                }
                var2 = kb.readSharedTextResource("click_to_quickchat", (byte) 122);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(105, var2);
                }
                var2 = kb.readSharedTextResource("autorespond", (byte) 118);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 84, var2);
                }
                var2 = kb.readSharedTextResource("quickchat_help", (byte) 118);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 81, var2);
                }
                var2 = kb.readSharedTextResource("quickchat_help_title", (byte) 108);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(90, var2);
                }
                var2 = kb.readSharedTextResource("quickchat_shortcut_help,0", (byte) 124);
                if (null != var2) {
                  qf.field_a[0] = GameSubmissionSupport.decodeCp1252Bytes(94, var2);
                }
                var2 = kb.readSharedTextResource("quickchat_shortcut_help,1", (byte) 120);
                if (null != var2) {
                  qf.field_a[1] = GameSubmissionSupport.decodeCp1252Bytes(SectorCacheStore.bitwiseXor(param0, 115), var2);
                }
                var2 = kb.readSharedTextResource("quickchat_shortcut_help,2", (byte) 117);
                if (null != var2) {
                  qf.field_a[2] = GameSubmissionSupport.decodeCp1252Bytes(112, var2);
                }
                var2 = kb.readSharedTextResource("quickchat_shortcut_help,3", (byte) 113);
                if (var2 != null) {
                  qf.field_a[3] = GameSubmissionSupport.decodeCp1252Bytes(92, var2);
                }
                var2 = kb.readSharedTextResource("quickchat_shortcut_help,4", (byte) 126);
                if (var2 != null) {
                  qf.field_a[4] = GameSubmissionSupport.decodeCp1252Bytes(86, var2);
                }
                var2 = kb.readSharedTextResource("quickchat_shortcut_help,5", (byte) 127);
                if (null != var2) {
                  qf.field_a[5] = GameSubmissionSupport.decodeCp1252Bytes(SectorCacheStore.bitwiseXor(param0, 102), var2);
                }
                var2 = kb.readSharedTextResource("quickchat_shortcut_keys,0", (byte) 119);
                if (null != var2) {
                  TextHotspotBounds.field_k[0] = GameSubmissionSupport.decodeCp1252Bytes(99, var2);
                }
                var2 = kb.readSharedTextResource("quickchat_shortcut_keys,1", (byte) 108);
                if (var2 != null) {
                  TextHotspotBounds.field_k[1] = GameSubmissionSupport.decodeCp1252Bytes(110, var2);
                }
                var2 = kb.readSharedTextResource("quickchat_shortcut_keys,2", (byte) 107);
                if (var2 != null) {
                  TextHotspotBounds.field_k[2] = GameSubmissionSupport.decodeCp1252Bytes(SectorCacheStore.bitwiseXor(param0, 120), var2);
                }
                var2 = kb.readSharedTextResource("quickchat_shortcut_keys,3", (byte) 117);
                if (var2 != null) {
                  TextHotspotBounds.field_k[3] = GameSubmissionSupport.decodeCp1252Bytes(99, var2);
                }
                var2 = kb.readSharedTextResource("quickchat_shortcut_keys,4", (byte) 107);
                if (null != var2) {
                  TextHotspotBounds.field_k[4] = GameSubmissionSupport.decodeCp1252Bytes(param0 + 87, var2);
                }
                var2 = kb.readSharedTextResource("quickchat_shortcut_keys,5", (byte) 123);
                if (var2 != null) {
                  TextHotspotBounds.field_k[5] = GameSubmissionSupport.decodeCp1252Bytes(param0 + 93, var2);
                }
                var2 = kb.readSharedTextResource("keychar_the_character_under_questionmark", (byte) 105);
                if (var2 != null) {
                  BoundedRandomAccessFile.decodeCp1252Byte(97, var2[0]);
                }
                var2 = kb.readSharedTextResource("rating_noratings", (byte) 105);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(112, var2);
                }
                var2 = kb.readSharedTextResource("rating_rating", (byte) 115);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(96, var2);
                }
                var2 = kb.readSharedTextResource("rating_played", (byte) 121);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 89, var2);
                }
                var2 = kb.readSharedTextResource("rating_won", (byte) 122);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 120, var2);
                }
                var2 = kb.readSharedTextResource("rating_lost", (byte) 117);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(104, var2);
                }
                var2 = kb.readSharedTextResource("rating_drawn", (byte) 116);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(98, var2);
                }
                var2 = kb.readSharedTextResource("benefits_fullscreen", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(87, var2);
                }
                var2 = kb.readSharedTextResource("benefits_noadverts", (byte) 118);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(90, var2);
                }
                var2 = kb.readSharedTextResource("benefits_price", (byte) 114);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(86, var2);
                }
                var2 = kb.readSharedTextResource("members_expansion_benefits,0", (byte) 118);
                if (var2 != null) {
                  LoadingCanvasPresenter.field_l[0] = GameSubmissionSupport.decodeCp1252Bytes(SectorCacheStore.bitwiseXor(param0, 122), var2);
                }
                var2 = kb.readSharedTextResource("members_expansion_benefits,1", (byte) 118);
                if (var2 != null) {
                  LoadingCanvasPresenter.field_l[1] = GameSubmissionSupport.decodeCp1252Bytes(89, var2);
                }
                var2 = kb.readSharedTextResource("members_expansion_benefits,2", (byte) 110);
                if (var2 != null) {
                  LoadingCanvasPresenter.field_l[2] = GameSubmissionSupport.decodeCp1252Bytes(param0 + 111, var2);
                }
                var2 = kb.readSharedTextResource("members_expansion_price_top", (byte) 122);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(105, var2);
                }
                var2 = kb.readSharedTextResource("members_expansion_price_bottom", (byte) 105);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(103, var2);
                }
                var2 = kb.readSharedTextResource("reconnect_lost_seq,0", (byte) 123);
                if (var2 != null) {
                  RasterBuffer.field_e[0] = GameSubmissionSupport.decodeCp1252Bytes(116, var2);
                }
                var2 = kb.readSharedTextResource("reconnect_lost_seq,1", (byte) 114);
                if (var2 != null) {
                  RasterBuffer.field_e[1] = GameSubmissionSupport.decodeCp1252Bytes(123, var2);
                }
                var2 = kb.readSharedTextResource("reconnect_lost_seq,2", (byte) 123);
                if (var2 != null) {
                  RasterBuffer.field_e[2] = GameSubmissionSupport.decodeCp1252Bytes(110, var2);
                }
                var2 = kb.readSharedTextResource("reconnect_lost_seq,3", (byte) 111);
                if (var2 != null) {
                  RasterBuffer.field_e[3] = GameSubmissionSupport.decodeCp1252Bytes(122, var2);
                }
                var2 = kb.readSharedTextResource("reconnect_lost", (byte) 117);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 84, var2);
                }
                var2 = kb.readSharedTextResource("reconnect_restored", (byte) 113);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(122, var2);
                }
                var2 = kb.readSharedTextResource("reconnect_please_check", (byte) 105);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 102, var2);
                }
                var2 = kb.readSharedTextResource("reconnect_wait", (byte) 121);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 124, var2);
                }
                var2 = kb.readSharedTextResource("reconnect_retry", (byte) 114);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 107, var2);
                }
                var2 = kb.readSharedTextResource("reconnect_resume", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(110, var2);
                }
                var2 = kb.readSharedTextResource("reconnect_or", (byte) 119);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(114, var2);
                }
                var2 = kb.readSharedTextResource("reconnect_exitfs", (byte) 116);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(126, var2);
                }
                var2 = kb.readSharedTextResource("reconnect_exitfs_quit", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(125, var2);
                }
                var2 = kb.readSharedTextResource("reconnect_quit", (byte) 125);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(123, var2);
                }
                var2 = kb.readSharedTextResource("reconnect_check_fs", (byte) 122);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(99, var2);
                }
                var2 = kb.readSharedTextResource("reconnect_check_nonfs", (byte) 118);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(98, var2);
                }
                var2 = kb.readSharedTextResource("fs_accept_beforeaccept", (byte) 105);
                if (var2 != null) {
                  WidgetStateStyle.field_a = GameSubmissionSupport.decodeCp1252Bytes(106, var2);
                }
                var2 = kb.readSharedTextResource("fs_button_accept", (byte) 120);
                if (null != var2) {
                  MidiNoteMask.field_i = GameSubmissionSupport.decodeCp1252Bytes(95, var2);
                }
                var2 = kb.readSharedTextResource("fs_accept_afteraccept", (byte) 112);
                if (null != var2) {
                  TextHotspotBounds.field_l = GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 96, var2);
                }
                var2 = kb.readSharedTextResource("fs_button_cancel", (byte) 123);
                if (null != var2) {
                  EmailLoginCredentials.field_h = GameSubmissionSupport.decodeCp1252Bytes(114, var2);
                }
                var2 = kb.readSharedTextResource("fs_accept_aftercancel", (byte) 108);
                if (null != var2) {
                  PendingAchievementProgressRequest.field_j = GameSubmissionSupport.decodeCp1252Bytes(113, var2);
                }
                var2 = kb.readSharedTextResource("fs_accept_countdown_sing", (byte) 122);
                if (var2 != null) {
                  PcmOutputWorker.field_c = GameSubmissionSupport.decodeCp1252Bytes(100, var2);
                }
                var2 = kb.readSharedTextResource("fs_accept_countdown_pl", (byte) 108);
                if (var2 != null) {
                  ModalDialog.field_C = GameSubmissionSupport.decodeCp1252Bytes(90, var2);
                }
                var2 = kb.readSharedTextResource("fs_nonmember", (byte) 115);
                if (null != var2) {
                  MouseInputHandler.field_b = GameSubmissionSupport.decodeCp1252Bytes(103, var2);
                }
                var2 = kb.readSharedTextResource("fs_button_close", (byte) 112);
                if (null != var2) {
                  MeshMaterial.field_a = GameSubmissionSupport.decodeCp1252Bytes(124, var2);
                }
                var2 = kb.readSharedTextResource("fs_button_members", (byte) 111);
                if (null != var2) {
                  GameMenuScreen.field_g = GameSubmissionSupport.decodeCp1252Bytes(123, var2);
                }
                var2 = kb.readSharedTextResource("fs_unavailable", (byte) 115);
                if (var2 != null) {
                  SoftwareMesh.field_x = GameSubmissionSupport.decodeCp1252Bytes(param0 + 100, var2);
                }
                var2 = kb.readSharedTextResource("fs_unavailable_try_signed_applet", (byte) 115);
                if (var2 != null) {
                  MusicPatchEnvelope.field_m = GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 121, var2);
                }
                var2 = kb.readSharedTextResource("fs_focus", (byte) 113);
                if (var2 != null) {
                  n.field_b = GameSubmissionSupport.decodeCp1252Bytes(105, var2);
                }
                var2 = kb.readSharedTextResource("fs_focus_or_resolution", (byte) 125);
                if (null != var2) {
                  lk.field_a = GameSubmissionSupport.decodeCp1252Bytes(121, var2);
                }
                var2 = kb.readSharedTextResource("fs_timeout", (byte) 110);
                if (var2 != null) {
                  FullscreenFocusCanvas.field_e = GameSubmissionSupport.decodeCp1252Bytes(108, var2);
                }
                var2 = kb.readSharedTextResource("fs_button_tryagain", (byte) 108);
                if (null != var2) {
                  HuffmanDecoder.field_a = GameSubmissionSupport.decodeCp1252Bytes(110, var2);
                }
                var2 = kb.readSharedTextResource("graphics_ui_fs_countdown", (byte) 127);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(83, var2);
                }
                var2 = kb.readSharedTextResource("mb_caption_title", (byte) 121);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 97, var2);
                }
                var2 = kb.readSharedTextResource("mb_including_gamename", (byte) 105);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(101, var2);
                }
                var2 = kb.readSharedTextResource("mb_full_access_1", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(102, var2);
                }
                var2 = kb.readSharedTextResource("mb_full_access_2", (byte) 112);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(87, var2);
                }
                var2 = kb.readSharedTextResource("mb_achievement_count_1", (byte) 115);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(98, var2);
                }
                var2 = kb.readSharedTextResource("mb_achievement_count_2", (byte) 112);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(97, var2);
                }
                var2 = kb.readSharedTextResource("mb_exclusive_1", (byte) 115);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(98, var2);
                }
                var2 = kb.readSharedTextResource("mb_exclusive_2", (byte) 125);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(110, var2);
                }
                var2 = kb.readSharedTextResource("me_extra_benefits", (byte) 113);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 94, var2);
                }
                var2 = kb.readSharedTextResource("hs_friend_tip", (byte) 110);
                if (var2 != null) {
                  GameSessionSummary.field_o = GameSubmissionSupport.decodeCp1252Bytes(97, var2);
                }
                var2 = kb.readSharedTextResource("hs_friend_tip_multi", (byte) 127);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(97, var2);
                }
                var2 = kb.readSharedTextResource("hs_mode_name,0", (byte) 123);
                if (null != var2) {
                  EmailLoginCredentials.field_k[0] = GameSubmissionSupport.decodeCp1252Bytes(92, var2);
                }
                var2 = kb.readSharedTextResource("hs_mode_name,1", (byte) 107);
                if (null != var2) {
                  EmailLoginCredentials.field_k[1] = GameSubmissionSupport.decodeCp1252Bytes(102, var2);
                }
                var2 = kb.readSharedTextResource("hs_mode_name,2", (byte) 112);
                if (var2 != null) {
                  EmailLoginCredentials.field_k[2] = GameSubmissionSupport.decodeCp1252Bytes(param0 + 105, var2);
                }
                var2 = kb.readSharedTextResource("rating_mode_name,0", (byte) 123);
                if (null != var2) {
                  LongKeyObjectTable.field_f[0] = GameSubmissionSupport.decodeCp1252Bytes(121, var2);
                }
                var2 = kb.readSharedTextResource("rating_mode_name,1", (byte) 124);
                if (null != var2) {
                  LongKeyObjectTable.field_f[1] = GameSubmissionSupport.decodeCp1252Bytes(104, var2);
                }
                var2 = kb.readSharedTextResource("rating_mode_long_name,0", (byte) 105);
                if (null != var2) {
                  GzipDecompressor.field_e[0] = GameSubmissionSupport.decodeCp1252Bytes(110, var2);
                }
                var2 = kb.readSharedTextResource("rating_mode_long_name,1", (byte) 120);
                if (var2 != null) {
                  GzipDecompressor.field_e[1] = GameSubmissionSupport.decodeCp1252Bytes(104, var2);
                }
                var2 = kb.readSharedTextResource("graphics_config_fixed_size", (byte) 113);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 92, var2);
                }
                var2 = kb.readSharedTextResource("graphics_config_resizable", (byte) 127);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(107, var2);
                }
                var2 = kb.readSharedTextResource("graphics_config_fullscreen", (byte) 106);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(121, var2);
                }
                var2 = kb.readSharedTextResource("graphics_config_done", (byte) 124);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 96, var2);
                }
                var2 = kb.readSharedTextResource("graphics_config_apply", (byte) 113);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(122, var2);
                }
                var2 = kb.readSharedTextResource("graphics_config_title", (byte) 116);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(94, var2);
                }
                var2 = kb.readSharedTextResource("graphics_config_instruction", (byte) 119);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(88, var2);
                }
                var2 = kb.readSharedTextResource("graphics_config_need_memory", (byte) 118);
                if (var2 != null) {
                  GameSubmissionSupport.decodeCp1252Bytes(89, var2);
                }
                var2 = kb.readSharedTextResource("pleasewait_dotdotdot", (byte) 106);
                if (var2 != null) {
                  mh.field_d = GameSubmissionSupport.decodeCp1252Bytes(99, var2);
                }
                var2 = kb.readSharedTextResource("serviceunavailable", (byte) 116);
                if (var2 != null) {
                  SecondaryNodeDequeIterator.field_e = GameSubmissionSupport.decodeCp1252Bytes(95, var2);
                }
                var2 = kb.readSharedTextResource("createtouse", (byte) 121);
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_t = GameSubmissionSupport.decodeCp1252Bytes(param0 + 82, var2);
                }
                var2 = kb.readSharedTextResource("achievementsoffline", (byte) 127);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 101, var2);
                }
                var2 = kb.readSharedTextResource("warning", (byte) 110);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(param0 + 96, var2);
                }
                var2 = kb.readSharedTextResource("DEFAULT_PLAYER_NAME", (byte) 108);
                if (var2 != null) {
                  WordLanguage.field_q = GameSubmissionSupport.decodeCp1252Bytes(87, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin1", (byte) 105);
                if (null != var2) {
                  ProgressDialog.field_Q = GameSubmissionSupport.decodeCp1252Bytes(90, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin2,1", (byte) 112);
                if (var2 != null) {
                  StandardContentDialog.field_cb[1] = GameSubmissionSupport.decodeCp1252Bytes(param0 + 120, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin2,2", (byte) 118);
                if (var2 != null) {
                  StandardContentDialog.field_cb[2] = GameSubmissionSupport.decodeCp1252Bytes(119, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin2,3", (byte) 127);
                if (var2 != null) {
                  StandardContentDialog.field_cb[3] = GameSubmissionSupport.decodeCp1252Bytes(SectorCacheStore.bitwiseXor(param0, 124), var2);
                }
                var2 = kb.readSharedTextResource("mustlogin2,4", (byte) 106);
                if (var2 != null) {
                  StandardContentDialog.field_cb[4] = GameSubmissionSupport.decodeCp1252Bytes(SectorCacheStore.bitwiseXor(param0, 126), var2);
                }
                var2 = kb.readSharedTextResource("mustlogin2,5", (byte) 106);
                if (null != var2) {
                  StandardContentDialog.field_cb[5] = GameSubmissionSupport.decodeCp1252Bytes(106, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin2,6", (byte) 109);
                if (null != var2) {
                  StandardContentDialog.field_cb[6] = GameSubmissionSupport.decodeCp1252Bytes(param0 + 80, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin2,7", (byte) 121);
                if (null != var2) {
                  StandardContentDialog.field_cb[7] = GameSubmissionSupport.decodeCp1252Bytes(114, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin3,1", (byte) 120);
                if (null != var2) {
                  ReflectionCheckRequest.field_l[1] = GameSubmissionSupport.decodeCp1252Bytes(83, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin3,2", (byte) 106);
                if (null != var2) {
                  ReflectionCheckRequest.field_l[2] = GameSubmissionSupport.decodeCp1252Bytes(param0 + 83, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin3,3", (byte) 120);
                if (null != var2) {
                  ReflectionCheckRequest.field_l[3] = GameSubmissionSupport.decodeCp1252Bytes(param0 + 119, var2);
                }
            }
            void loadLoginPromptsAndSubscriptionText() throws java.lang.RuntimeException {
                var2 = kb.readSharedTextResource("mustlogin3,4", (byte) 116);
                if (var2 != null) {
                  ReflectionCheckRequest.field_l[4] = GameSubmissionSupport.decodeCp1252Bytes(SectorCacheStore.bitwiseXor(param0, 113), var2);
                }
                var2 = kb.readSharedTextResource("mustlogin3,5", (byte) 109);
                if (var2 != null) {
                  ReflectionCheckRequest.field_l[5] = GameSubmissionSupport.decodeCp1252Bytes(SectorCacheStore.bitwiseXor(param0, 119), var2);
                }
                var2 = kb.readSharedTextResource("mustlogin3,6", (byte) 126);
                if (var2 != null) {
                  ReflectionCheckRequest.field_l[6] = GameSubmissionSupport.decodeCp1252Bytes(SectorCacheStore.bitwiseXor(param0, 125), var2);
                }
                var2 = kb.readSharedTextResource("mustlogin3,7", (byte) 107);
                if (null != var2) {
                  ReflectionCheckRequest.field_l[7] = GameSubmissionSupport.decodeCp1252Bytes(param0 + 114, var2);
                }
                var2 = kb.readSharedTextResource("discard", (byte) 112);
                if (null != var2) {
                  MusicPatchEnvelope.field_l = GameSubmissionSupport.decodeCp1252Bytes(param0 ^ 80, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin4,1", (byte) 118);
                if (null != var2) {
                  og.field_c[1] = GameSubmissionSupport.decodeCp1252Bytes(116, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin4,2", (byte) 111);
                if (null != var2) {
                  og.field_c[2] = GameSubmissionSupport.decodeCp1252Bytes(91, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin4,3", (byte) 120);
                if (null != var2) {
                  og.field_c[3] = GameSubmissionSupport.decodeCp1252Bytes(107, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin4,4", (byte) 107);
                if (var2 != null) {
                  og.field_c[4] = GameSubmissionSupport.decodeCp1252Bytes(84, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin4,5", (byte) 113);
                if (var2 != null) {
                  og.field_c[5] = GameSubmissionSupport.decodeCp1252Bytes(96, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin4,6", (byte) 105);
                if (var2 != null) {
                  og.field_c[6] = GameSubmissionSupport.decodeCp1252Bytes(param0 + 87, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin4,7", (byte) 105);
                if (var2 != null) {
                  og.field_c[7] = GameSubmissionSupport.decodeCp1252Bytes(112, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin_notloggedin", (byte) 113);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(93, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin_alternate,1", (byte) 120);
                if (null != var2) {
                  qf.field_c[1] = GameSubmissionSupport.decodeCp1252Bytes(89, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin_alternate,2", (byte) 113);
                if (null != var2) {
                  qf.field_c[2] = GameSubmissionSupport.decodeCp1252Bytes(89, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin_alternate,3", (byte) 108);
                if (null != var2) {
                  qf.field_c[3] = GameSubmissionSupport.decodeCp1252Bytes(SectorCacheStore.bitwiseXor(param0, 103), var2);
                }
                var2 = kb.readSharedTextResource("mustlogin_alternate,4", (byte) 116);
                if (null != var2) {
                  qf.field_c[4] = GameSubmissionSupport.decodeCp1252Bytes(99, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin_alternate,5", (byte) 115);
                if (var2 != null) {
                  qf.field_c[5] = GameSubmissionSupport.decodeCp1252Bytes(127, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin_alternate,6", (byte) 124);
                if (null != var2) {
                  qf.field_c[6] = GameSubmissionSupport.decodeCp1252Bytes(param0 + 111, var2);
                }
                var2 = kb.readSharedTextResource("mustlogin_alternate,7", (byte) 122);
                if (null != var2) {
                  qf.field_c[7] = GameSubmissionSupport.decodeCp1252Bytes(126, var2);
                }
                var2 = kb.readSharedTextResource("subscription_cost_monthly,0", (byte) 116);
                if (null != var2) {
                  LetterTile.field_w[0] = GameSubmissionSupport.decodeCp1252Bytes(90, var2);
                }
                var2 = kb.readSharedTextResource("subscription_cost_monthly,1", (byte) 109);
                if (null != var2) {
                  LetterTile.field_w[1] = GameSubmissionSupport.decodeCp1252Bytes(83, var2);
                }
                var2 = kb.readSharedTextResource("subscription_cost_monthly,2", (byte) 117);
                if (null != var2) {
                  LetterTile.field_w[2] = GameSubmissionSupport.decodeCp1252Bytes(107, var2);
                }
                var2 = kb.readSharedTextResource("subscription_cost_monthly,3", (byte) 126);
                if (var2 != null) {
                  LetterTile.field_w[3] = GameSubmissionSupport.decodeCp1252Bytes(108, var2);
                }
                var2 = kb.readSharedTextResource("subscription_cost_monthly,4", (byte) 118);
                if (var2 != null) {
                  LetterTile.field_w[4] = GameSubmissionSupport.decodeCp1252Bytes(SectorCacheStore.bitwiseXor(param0, 83), var2);
                }
                var2 = kb.readSharedTextResource("subscription_cost_monthly,5", (byte) 107);
                if (var2 != null) {
                  LetterTile.field_w[5] = GameSubmissionSupport.decodeCp1252Bytes(91, var2);
                }
                var2 = kb.readSharedTextResource("subscription_cost_monthly,6", (byte) 114);
                if (var2 != null) {
                  LetterTile.field_w[6] = GameSubmissionSupport.decodeCp1252Bytes(104, var2);
                }
                var2 = kb.readSharedTextResource("subscription_cost_monthly,7", (byte) 105);
                if (var2 != null) {
                  LetterTile.field_w[7] = GameSubmissionSupport.decodeCp1252Bytes(95, var2);
                }
                var2 = kb.readSharedTextResource("subscription_cost_monthly,8", (byte) 106);
                if (null != var2) {
                  LetterTile.field_w[8] = GameSubmissionSupport.decodeCp1252Bytes(99, var2);
                }
                var2 = kb.readSharedTextResource("subscription_cost_monthly,9", (byte) 117);
                if (var2 != null) {
                  LetterTile.field_w[9] = GameSubmissionSupport.decodeCp1252Bytes(117, var2);
                }
                var2 = kb.readSharedTextResource("subscription_cost_monthly,10", (byte) 109);
                if (null != var2) {
                  LetterTile.field_w[10] = GameSubmissionSupport.decodeCp1252Bytes(114, var2);
                }
                var2 = kb.readSharedTextResource("subscription_cost_monthly,11", (byte) 116);
                if (var2 != null) {
                  LetterTile.field_w[11] = GameSubmissionSupport.decodeCp1252Bytes(SectorCacheStore.bitwiseXor(param0, 83), var2);
                }
                var2 = kb.readSharedTextResource("subscription_cost_monthly,12", (byte) 110);
                if (var2 != null) {
                  LetterTile.field_w[12] = GameSubmissionSupport.decodeCp1252Bytes(110, var2);
                }
                var2 = kb.readSharedTextResource("sentence_separator", (byte) 127);
                if (null != var2) {
                  GameSubmissionSupport.decodeCp1252Bytes(93, var2);
                }
                AchievementUnlockEvent.field_g = null;
            }
            void run() {
                var3 = Transmogrify.field_A ? 1 : 0;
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
                  stackIn_2625_0 = (RuntimeException) (var2_ref);
                  stackIn_2625_1 = new StringBuilder().append("kl.C(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_2626_2 = "null";
                  } else {
                    stackIn_2626_2 = "{...}";
                  }
                  throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_2625_0), ((StringBuilder) (Object) stackIn_2625_1).append(stackIn_2626_2).append(')').toString());
                }
                if (var3 != 0) {
                  stackIn_2634_0 = (!GameApplet.field_b);
                  GameApplet.field_b = stackIn_2634_0;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    public static void clearSharedClientReferences(int param0) {
        field_e = null;
        if (param0 != 6) {
          ContextualRuntimeException.loadSpriteFramesByName((ResourceArchive) null, (byte) -102, (String) null, (String) null);
        }
        field_d = null;
    }

    final static java.awt.Frame enterFullscreenDisplayMode(int param0, int param1, PlatformTaskDispatcher param2, int param3, int param4, int param5) {
        Object stackIn_3_0 = null;
        Object stackIn_7_0 = null;
        int stackIn_32_0 = 0;
        Object stackIn_35_0 = null;
        Object stackIn_43_0 = null;
        Object stackIn_48_0 = null;
        java.awt.Frame stackIn_50_0 = null;
        RuntimeException stackIn_54_0 = null;
        StringBuilder stackIn_54_1 = null;
        String stackIn_55_2 = null;
        RuntimeException decompiledCaughtException = null;
        DisplayMode[] var6 = null;
        PlatformTask var6_ref = null;
        RuntimeException var6_ref2 = null;
        int var7_int = 0;
        java.awt.Frame var7 = null;
        int var8 = 0;
        int var9 = 0;
        var9 = Transmogrify.field_A ? 1 : 0;
        try {
          if (!param2.isFullscreenAvailable(5)) {
            stackIn_3_0 = null;
            return (java.awt.Frame) (stackIn_3_0);
          }
          if (0 == param4) {
            var6 = AppletSessionCookieWriter.listFullscreenDisplayModes(param2, (byte) -122);
            if (null == var6) {
              stackIn_7_0 = null;
              return (java.awt.Frame) (stackIn_7_0);
            }
            var7_int = 0;
            var8 = 0;
            while (true) {
              boolean decompiledFrameRemainder0 = true;
              if (var6.length > var8) {
                stackIn_32_0 = ~param3;
                decompiledFrameRemainder0 = (var9 == 0);
                if (decompiledFrameRemainder0) {
                  if (stackIn_32_0 == ~var6[var8].field_a &&
                    ~param0 == ~var6[var8].field_d && ((0 == param5 ||
                    param5 == var6[var8].field_e) &&
                    (var7_int == 0 ||
                    !(var6[var8].field_b <= param4)))) {
                    param4 = var6[var8].field_b;
                    var7_int = 1;
                  }
                  var8++;
                  if (var9 == 0) {
                    continue;
                  }
                }
              }
              if (decompiledFrameRemainder0) {
                stackIn_32_0 = var7_int;
              }
              if (stackIn_32_0 != 0) {
                break;
              }
              stackIn_35_0 = null;
              return (java.awt.Frame) (stackIn_35_0);
            }
          }
          var6_ref = param2.requestFullscreenEnter(param0, param4, -7573, param3, param5);
          while (var6_ref.status == 0) {
            NineSliceSpriteRenderer.sleepMillis(10L, -99);
            if (var9 == 0) {
              continue;
            }
            break;
          }
          var7 = (java.awt.Frame) (var6_ref.result);
          if (var7 == null) {
            stackIn_43_0 = null;
            return (java.awt.Frame) (stackIn_43_0);
          }
          if (~var6_ref.status != param1) {
            stackIn_50_0 = var7;
            return stackIn_50_0;
          }
          ra.exitFullscreenAndDisposeFrame(param2, var7, 100);
          stackIn_48_0 = null;
          return (java.awt.Frame) (stackIn_48_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref2 = decompiledCaughtException;
          stackIn_54_0 = var6_ref2;
          stackIn_54_1 = new StringBuilder().append("kl.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_55_2 = "null";
          } else {
            stackIn_55_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_54_0), ((StringBuilder) (Object) stackIn_54_1).append(stackIn_55_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    ContextualRuntimeException(Throwable param0, String param1) {
        this.field_a = param1;
        this.field_b = param0;
    }

    final static Sprite[] loadSpriteFramesByName(ResourceArchive param0, byte param1, String param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        Sprite[] stackIn_4_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 < 120) {
            field_c = -113;
          }
          var4_int = param0.getGroupIdByName(65, param2);
          var5 = param0.getFileIdByName(-1, param3, var4_int);
          stackIn_4_0 = IntrusiveDeque.loadSpritesFromArchive(var4_int, var5, param0, (byte) -57);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("kl.D(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param3 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final static WordDictionary[] loadWordDictionaries(int param0, ResourceArchive param1) {
        int stackIn_13_0 = 0;
        WordDictionary[] stackIn_14_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        WordDictionary[] var2 = null;
        RuntimeException var2_ref = null;
        PacketBuffer var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        WordDictionary var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var4Lifetime1;
        var9 = Transmogrify.field_A ? 1 : 0;
        try {
          var2 = new WordDictionary[64];
          var3 = new PacketBuffer(param1.getFileByName("", (byte) 92, "index"));
          scanLoop1: while (true) {
            if (var3.position < var3.payload.length) {
              var4 = var3.readUnsignedByte((byte) 89);
              var5 = var3.readUnsignedShort((byte) -120);
              var6 = var3.readUnsignedByte((byte) 92);
              var7 = new WordDictionary(var4, var3.readUnsignedShort((byte) -106));
              var2[var7.field_d] = var7;
              stackIn_13_0 = 0;
              if (var9 != 0) {
                break scanLoop1;
              }
              var8 = stackIn_13_0;
              while (var8 < var7.field_c.length) {
                var7.field_c[var8][0] = var3.readString(12248);
                var7.field_c[var8][1] = var3.readString(12248);
                var8++;
              }
              var7.readPackedDictionary(new PacketBuffer(param1.getFile((byte) -93, var6, var5)), 1);
              continue scanLoop1;
            }
            stackIn_13_0 = 102 / ((param0 - 30) / 63);
            break;
          }
          var4Lifetime1 = stackIn_13_0;
          stackIn_14_0 = var2;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_18_0 = var2_ref;
          stackIn_18_1 = new StringBuilder().append("kl.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    static {
        field_e = "Tutorial";
        field_d = "Confirm Password: ";
    }
}
