/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AppletAndLocalizedTextSupport {
    static int field_a;
    static int[] field_c;
    static java.applet.Applet field_b;

    public static void clearAppletAndTextSupportReferences(byte param0) {
        try {
          field_c = null;
          int var1_int = -100 % ((40 - param0) / 55);
          field_b = null;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "ll.A(" + param0 + ')');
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
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                PasswordFieldPainter.field_z = param1;
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("loginm3", -107);
                if (null != var2) {
                  ModalDialogHost.field_E = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -112);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("loginm2", param0 ^ -17);
                if (var2 != null) {
                  AccountNameAvailabilityValidator.field_p = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -94);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("loginm1", -19);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 79);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("idlemessage20min", param0 - 89);
                if (null != var2) {
                  IterableNodeHashTable.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("error_js5crc", -91);
                if (var2 != null) {
                  LoginPanel.field_A = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -127);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("error_js5io", -100);
                if (var2 != null) {
                  ProxySocketConnector.field_c = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -54);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("error_js5connect_full", -13);
                if (null != var2) {
                  AccountDialogAndFishSupport.field_a = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -32);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("error_js5connect", -32);
                if (null != var2) {
                  ShortValueWriteRequest.field_h = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -94);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("login_gameupdated", -26);
                if (null != var2) {
                  ArchiveShutdownAndResponseSupport.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_unable", -118);
                if (var2 != null) {
                  RichTextLayout.field_q = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -74);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_ineligible", -34);
                if (null != var2) {
                  ClientNoticeTextResources.field_e = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("usernameprompt", -76);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 80);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("passwordprompt", param0 - 66);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -47);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("andagainprompt", -83);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 87);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("ticketing_read", -118);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -57);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("ticketing_ignore", -72);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("ticketing_oneunread", -79);
                if (null != var2) {
                  SliderPainter.field_i = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -128);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("ticketing_xunread", param0 ^ -36);
                if (var2 != null) {
                  IntrusiveDeque.field_d = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -89);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("ticketing_gotowebsite", param0 ^ -47);
                if (var2 != null) {
                  VineDistanceConstraint.field_n = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -29);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("ticketing_waitingformessages", param0 - 43);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -73);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_chat_on", -91);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -41);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_chat_friends", -77);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_chat_off", -14);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -32);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_chat_lobby", param0 - 51);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 87);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_chat_public", param0 ^ -18);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_chat_ignore", -79);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -87);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_chat_tips", -49);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -54);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_chat_game", -22);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 63);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_chat_private", -21);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -40);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_x_entered_game", -13);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -75);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_x_joined_your_game", -48);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_x_entered_other_game", param0 - 103);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_x_left_lobby", -39);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -115);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_x_lost_con", param0 ^ -80);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -29);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_x_cannot_join_full", -100);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 79);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_x_cannot_join_inprogress", param0 - 114);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 80);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_x_declined_invite", -19);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -83);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_x_withdrew_request", -116);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_x_removed", -58);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -82);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_x_dropped_out", -104);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -96);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_entered_other_game", -105);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -32);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_game_is_full", -108);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 71);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_game_has_started", -50);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 73);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_you_declined_invite", -44);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -72);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_invite_withdrawn", param0 ^ -65);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 113);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_request_declined", -97);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_request_withdrawn", -52);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -35);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_all_players_have_left", -100);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -88);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_lobby_name", -82);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -44);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_lobby_rating", -28);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -71);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_lobby_friend_add", -91);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -109);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_lobby_friend_rm", param0 ^ -109);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 127);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_lobby_name_add", -105);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -91);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_lobby_name_rm", -35);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -77);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_lobby_location", -89);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -37);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_gamelist_all_games", -80);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 75);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_gamelist_status", -43);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 77);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_gamelist_owner", -86);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_gamelist_players", -73);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -53);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_gamelist_avg_rating", -50);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -84);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_gamelist_options", -37);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -35);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_gamelist_elapsed_time", -59);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -76);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_play_rated", param0 ^ -18);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -88);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_create_unrated", -69);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -66);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_options", param0 ^ -71);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -96);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_options_whocanjoin", param0 ^ -50);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -27);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_options_players", -21);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 92);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_options_dontmind", -14);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 72);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_options_allow_spectate", -18);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -124);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_options_ratedgametype", -66);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -123);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("yes", -19);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("no", -46);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -46);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_invite_players", -67);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -94);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("close", -39);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("add_x_to_friends", -61);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -127);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("add_x_to_ignore", -104);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -48);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rm_x_from_friends", -24);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -35);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rm_x_from_ignore", param0 - 70);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("send_pm_to_x", -24);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -86);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("send_qc_to_x", -68);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -89);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("send_pm", -88);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("invite_accept_xs_game", param0 ^ -51);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -117);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("invite_decline_xs_game", param0 - 87);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -50);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("join_xs_game", -111);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 66);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("join_request_xs_game", -113);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -117);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("join_withdraw_request_xs_game", -92);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -32);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_gameopt_kick_x_from_this_game", param0 - 17);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_gameopt_withdraw_invite_to_x", -82);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 72);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_gameopt_accept_x_into_game", param0 ^ -35);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 111);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_gameopt_reject_x_from_game", param0 - 56);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 71);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_gameopt_invite_x_to_game", param0 - 34);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 67);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("report_x_for_abuse", -35);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 126);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unable_to_send_message_password_a", -23);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -77);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unable_to_send_message_password_b", param0 - 53);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -53);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_chat_lobby_show_all", param0 ^ -38);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_chat_lobby_friends_only", param0 - 117);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_chat_lobby_friends", -71);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_chat_lobby_hide", -23);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_chat_game_show_all", -69);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -49);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_chat_game_friends_only", -59);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -60);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_chat_game_friends", -96);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_chat_game_hide", -56);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -61);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_chat_pm_show_all", -76);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -78);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_chat_pm_friends_only", -101);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 126);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_chat_pm_friends", -103);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -39);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mu_chat_invisible_and_silent_mode", param0 ^ -25);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("you_have_been_removed_from_xs_game", -58);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -95);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("your_rating_is_x", -77);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("you_are_on_x_server", -81);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -34);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rated_game", -64);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -30);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unrated_game", param0 - 52);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rated_game_tips", -37);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("searching_for_opponent_singular", param0 - 84);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -58);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("searching_for_opponents_plural", -123);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -84);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("find_opponent_singular", -92);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -39);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("find_opponents_plural", -81);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -102);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rated_game_tips_setup_singular", -57);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 82);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rated_game_tips_setup_plural", -59);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -123);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("waiting_to_start_hint", param0 - 26);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -62);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("your_game", -123);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 120);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("game_full", -36);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 70);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("join_requests_one", -108);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 118);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("join_requests_many", -36);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 72);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("xs_game", param0 - 118);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -107);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("waiting_for_x_to_start_game", -32);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -102);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("game_options_changed", param0 - 90);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -28);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("players_x_of_y", -44);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -94);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("message_lobby", -14);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -97);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("quickchat_lobby", -31);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -28);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("message_game", -18);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("message_team", param0 - 117);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("quickchat_game", -103);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("kick", -57);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -96);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("inviting_x", param0 ^ -63);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("x_wants_to_join", -13);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -112);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("accept", -121);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("reject", -92);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("invite", -39);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -126);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("status_concluded", -113);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 66);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("status_spectate", -54);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -125);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("status_playing", param0 ^ -78);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -43);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("status_join", -121);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -52);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("status_private", -93);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -114);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("status_full", param0 ^ -64);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -42);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("players_in_game", -54);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("you_are_invited_to_xs_game", -112);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("asking_to_join_xs_game", -110);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 71);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("who_can_join", -66);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 111);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("you_can_join", -34);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -35);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("you_can_ask_to_join", param0 ^ -42);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("you_cannot_join_in_progress", -80);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 98);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("you_can_spectate", -92);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -53);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("you_can_not_spectate", param0 ^ -95);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 126);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("spectate_xs_game", -32);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -34);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("hide_players_in_xs_game", -35);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -39);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("show_players_in_xs_game", -26);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -108);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("connecting_to_friend_server_twoline", param0 - 124);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -61);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("loading", param0 - 22);
                if (null != var2) {
                  NoticeAndStartupArtwork.field_h = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -37);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("offline", param0 - 19);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -109);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("multiconst_invite_only", -116);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 114);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("multiconst_clan", -60);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -68);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("multiconst_friends", param0 ^ -16);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("multiconst_similar_rating", -109);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -42);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("multiconst_open", param0 ^ -85);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 82);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("no_options_available", -81);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 84);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("reportabuse", -86);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -101);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("presstabtochat", -32);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -62);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("pressf10toquickchat", -48);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("dob_chatdisabled", param0 - 58);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 118);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("dob_enterforchat", param0 ^ -122);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 85);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("tab_hidechattemporarily", -27);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -75);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("esc_cancelprivatemessage", param0 - 96);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 98);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("esc_cancelthisline", -58);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -105);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("privatequickchat_from_x", -109);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("privatequickchat_to_x", param0 ^ -117);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("privatechat_blankarea_explanation", -69);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -46);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("publicchat_unavailable_ratedgame", -102);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -113);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("privatechat_friend_offline", -47);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("privatechat_friend_notlisted", -18);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -68);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("chatviewscrolledup", -77);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("thisisrunescapeclan", param0 - 49);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -73);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("thisisrunescapeclan_notowner", -33);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 82);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("runescapeclan", -114);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -105);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rated_membersonly", -56);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -69);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_membersonly", -72);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 103);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_1moreratedgame", -70);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -105);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_moreratedgames", -53);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -47);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_needrating", -25);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -67);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_unratedonly", param0 - 112);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 114);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_notunlocked", -69);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 86);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_cannotbecombined1", param0 ^ -36);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -116);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_cannotbecombined2", -23);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -90);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_playernotmember", -38);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_younotmember", -12);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 127);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_playerneedsrating", param0 ^ -111);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 106);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_youneedrating", -31);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -38);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_playerneedsratedgames", param0 - 66);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_youneedratedgames", -46);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -115);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_playerneeds1ratedgame", param0 - 86);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -56);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_youneed1ratedgame", param0 ^ -106);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_playerhasntunlocked", -97);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -106);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_youhaventunlocked", param0 ^ -97);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 103);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_trychanging1", -116);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -102);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_trychanging2", -61);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_needchanging1", -86);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_needchanging2", -90);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 108);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_mightchange", param0 - 63);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -114);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_playersdontqualify", -89);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 67);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_playersdontqualify_selectgametab", -111);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -30);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_unselectedoptions", param0 ^ -125);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -127);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_pleaseselectoption1", -45);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 85);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_pleaseselectoption2", -117);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -89);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_badnumplayers", -114);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 87);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_inviteplayers_or_trychanging1", -67);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 107);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_inviteplayers_or_trychanging2", param0 ^ -81);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 72);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_novalidcombos", -45);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -50);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameopt_pleasetrychanging", param0 - 70);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("ra_title", -84);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -66);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("ra_mutethisplayer", param0 ^ -14);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -81);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("ra_suggestmute", -79);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 92);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("ra_intro", -49);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 98);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("ra_intro_no_name", -20);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -65);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("ra_explanation", -12);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -85);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rule_pillar_0", -52);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 76);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rule_0_0", -116);
                if (param0 != 2) {
                  finished = true; return;
                }
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -97);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rule_0_1", -116);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rule_0_2", -32);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 66);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rule_0_3", param0 ^ -127);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 126);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rule_0_4", -76);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 70);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rule_0_5", -26);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 121);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rule_pillar_1", -85);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -102);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rule_1_0", -39);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rule_1_1", -106);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 107);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rule_1_2", -111);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -88);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rule_1_3", -57);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 74);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rule_1_4", param0 - 99);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -91);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rule_pillar_2", -16);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rule_2_0", -71);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 75);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rule_2_1", param0 - 14);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 67);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rule_2_2", param0 - 91);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -37);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("createafreeaccount", param0 - 59);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -40);
                }
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("cancel", -120);
                if (var2 != null) {
                  CanvasInputAndNoticeSupport.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -116);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("pleaselogintoplay", -127);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 121);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("pleaselogin", param0 ^ -64);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 120);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("pleaselogin_member", -101);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 90);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("invaliduserorpass", -48);
                if (null != var2) {
                  AlternateAccountIdCredentials.field_o = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -120);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("pleasetryagain", -26);
                if (null != var2) {
                  DropTargetWidgetContainer.field_F = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -75);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("pleasereenterpass", -103);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 73);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("playfreeversion", -51);
                if (var2 != null) {
                  RasterBufferAndIntroSupport.field_d = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("reloadgame", -46);
                if (null != var2) {
                  NodeHashTableIterator.field_g = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -125);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("toserverlist", -40);
                if (var2 != null) {
                  GameApplet.field_m = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -50);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("tocustomersupport", -22);
                if (var2 != null) {
                  NanoFrameTimer.field_k = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 76);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("changedisplayname", -80);
                if (var2 != null) {
                  AsyncUrlDownload.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 113);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("returntohomepage", -100);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 66);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("justplay", -59);
                if (null != var2) {
                  GrowableIntArray.field_d = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("justplay_excl", -101);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("login", -37);
                if (var2 != null) {
                  ClientNoticeTextResources.field_c = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("goback", -67);
                if (var2 != null) {
                  AccountFormTextValue.field_d = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 85);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("otheroptions", -19);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("proceed", -120);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -83);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("connectingtoserver", -102);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 106);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("pleasewait", param0 ^ -17);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("logging_in", param0 ^ -72);
                if (null != var2) {
                  ProgressMarkerRequest.field_k = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -41);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("reconnect", -125);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 122);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("backtoerror", -120);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("pleasecheckinternet", -71);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -112);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("attemptingtoreconnect", -26);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 73);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("connectionlost_reconnecting", param0 ^ -21);
                if (var2 != null) {
                  DisplayMode.field_f = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 90);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("connectionlost_withreason", -20);
                if (var2 != null) {
                  MouseAndClearanceState.field_c = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("passwordverificationrequired", -110);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("invalidpass", -59);
                if (null != var2) {
                  FullscreenFocusCanvas.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -45);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("retry", -83);
                if (null != var2) {
                  EmailAndMembershipTextSupport.field_c = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 86);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("back", -85);
                if (var2 != null) {
                  ResizableModalDialog.field_E = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 98);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("exitfullscreenmode", -118);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -57);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("quittowebsite", param0 ^ -50);
                if (null != var2) {
                  ValidationStatusIcon.field_L = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -39);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("connectionrestored", -125);
                if (var2 != null) {
                  MenuSelectionController.field_h = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -119);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("warning_ifyouquit", -121);
                if (null != var2) {
                  AwtRasterBuffer.field_c = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -77);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("warning_ifyouquitorleavepage", -35);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -46);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("resubscribe_withoutlosing_fs", -52);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -51);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("resubscribe_withoutlosing", param0 - 80);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -43);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("customersupport_withoutlosing_fs", -18);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -48);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("customersupport_withoutlosing", -22);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("js5help_withoutlosing_fs", param0 - 93);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 108);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("js5help_withoutlosing", -102);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -120);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("checkinternet_withoutlosing_fs", param0 ^ -41);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 113);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("checkinternet_withoutlosing", param0 ^ -40);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 70);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_intro", -78);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 67);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_sameaccounttip_unnamed", param0 - 31);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 118);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("dateofbirthprompt", -73);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 72);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("fetchingcountrylist", -32);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("countryprompt", param0 ^ -111);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -30);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("countrylisterror", -35);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -81);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("theonlypersonalquestions", -60);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -57);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_submittingdata", -96);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("check", -32);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -124);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_pleasechooseausername", -64);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_usernameblurb", -126);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("checkingavailability", -70);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 84);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("checking", -38);
                if (var2 != null) {
                  RankingAndMusicSupport.field_a = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -71);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_namealreadytaken", param0 - 65);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_sameaccounttip_named", -41);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 75);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_nosuggestions", -88);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 107);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_alternativelygoback", param0 - 128);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -51);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_available", -23);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 103);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_willnowshowtermsandconditions", -119);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("fetchingterms", -119);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -33);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("termserror", -44);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -77);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_iagree", -33);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 87);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_idisagree", -111);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -87);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_pleasescrolldowntoaccept", param0 - 96);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -55);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_linkaddress", param0 ^ -61);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("openinpopupwindow", -101);
                if (var2 != null) {
                  FullscreenNoticeType.field_a = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create", -85);
                if (var2 != null) {
                  BoundedRandomAccessFile.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 82);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_pleasechooseapassword", -103);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -124);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_passwordblurb", -20);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 71);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_nevergivepassword", -56);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -103);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("creatingyouraccount", -107);
                if (var2 != null) {
                  ArchiveSourceManager.field_j = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 64);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_youmustaccept", param0 - 13);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 122);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_passwordsdifferent", -41);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -29);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_success", -128);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -80);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("day", -40);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 103);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("month", -94);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 63);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("year", -104);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -28);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("monthnames,0", param0 - 116);
                if (null != var2) {
                  ReflectionCheckRequest.field_m[0] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 108);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("monthnames,1", -30);
                if (var2 != null) {
                  ReflectionCheckRequest.field_m[1] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -53);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("monthnames,2", -35);
                if (null != var2) {
                  ReflectionCheckRequest.field_m[2] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 108);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("monthnames,3", -31);
                if (null != var2) {
                  ReflectionCheckRequest.field_m[3] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -91);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("monthnames,4", -39);
                if (var2 != null) {
                  ReflectionCheckRequest.field_m[4] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 93);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("monthnames,5", -48);
                if (var2 != null) {
                  ReflectionCheckRequest.field_m[5] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -117);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("monthnames,6", param0 ^ -121);
                if (null != var2) {
                  ReflectionCheckRequest.field_m[6] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 122);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("monthnames,7", param0 ^ -74);
                if (var2 != null) {
                  ReflectionCheckRequest.field_m[7] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -52);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("monthnames,8", -46);
                if (var2 != null) {
                  ReflectionCheckRequest.field_m[8] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 121);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("monthnames,9", -85);
                if (var2 != null) {
                  ReflectionCheckRequest.field_m[9] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 106);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("monthnames,10", param0 - 24);
                if (var2 != null) {
                  ReflectionCheckRequest.field_m[10] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("monthnames,11", -58);
                if (null != var2) {
                  ReflectionCheckRequest.field_m[11] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 90);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_welcome", param0 ^ -113);
                if (null != var2) {
                  HighscoreAndAccountResponseSupport.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -44);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_u13_welcome", -50);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 74);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_createanaccount", -78);
                if (null != var2) {
                  GrowableIntArray.field_g = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -78);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_username", param0 - 114);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 109);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_displayname", param0 - 99);
                if (null != var2) {
                  AchievementNoticeAndErrorSupport.field_e = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -128);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_password", param0 ^ -50);
                if (null != var2) {
                  ClientStartupAndDialogSupport.field_c = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -116);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_password_confirm", -11);
                if (var2 != null) {
                  ConfirmPasswordLabel.field_a = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -123);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_email", param0 ^ -67);
                if (null != var2) {
                  TextLineMetrics.field_e = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 76);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_email_confirm", -80);
                if (null != var2) {
                  TooltipStateSupport.field_a = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -89);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_age", param0 ^ -36);
                if (null != var2) {
                  BeveledTextWidget.field_v = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_u13_email", -27);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -74);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_u13_email_confirm", param0 - 105);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -48);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_dob", -125);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -84);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_country", param0 - 58);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -113);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_alternatives_header", param0 ^ -80);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 71);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_alternatives_select", -36);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_suggestions", -125);
                if (var2 != null) {
                  ArchiveRetryAndInputState.field_a = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 118);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_more_suggestions", -54);
                if (var2 != null) {
                  ArchiveConnectionSupport.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 111);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_select_alternative", -85);
                if (var2 != null) {
                  ResourceArchive.field_j = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -83);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_optin_news", param0 - 64);
                if (var2 != null) {
                  WeightedObjectCache.field_f = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_agreeterms", param0 - 115);
                if (null != var2) {
                  EmailFormatValidator.field_p = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -44);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_u13terms", param0 ^ -104);
                if (var2 != null) {
                  GrowableIntArray.field_i = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 93);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("login_username_email", -94);
                if (var2 != null) {
                  PendingIntegerRecordWrite.field_i = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("login_username", -46);
                if (var2 != null) {
                  RasterRestoreAndSpriteSupport.field_e = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -99);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("login_email", param0 - 108);
                if (null != var2) {
                  HighscoreAndAccountResponseSupport.field_c = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -33);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("login_username_tooltip", -55);
                if (null != var2) {
                  FullscreenFocusCanvas.field_f = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("login_password_tooltip", -104);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -108);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("login_login_tooltip", -100);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 64);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("login_create_tooltip", -87);
                if (var2 != null) {
                  ArchiveIndex.field_s = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("login_justplay_tooltip", -85);
                if (var2 != null) {
                  CachedArchiveSource.field_n = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -95);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("login_back_tooltip", -39);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -47);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("login_no_displayname", -55);
                if (var2 != null) {
                  ValidationStatusIcon.field_K = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 79);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_username_tooltip", param0 ^ -44);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 118);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_username_hint", param0 - 94);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 71);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_displayname_tooltip", param0 - 116);
                if (null != var2) {
                  DropTargetWidgetContainer.field_E = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -94);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_displayname_hint", param0 - 61);
                if (var2 != null) {
                  TextFieldValidator.field_l = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -118);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_password_tooltip", -123);
                if (null != var2) {
                  ArchiveSocketRequestState.field_d = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 113);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_password_hint", -94);
                if (var2 != null) {
                  RichTextWidget.field_B = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 127);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_password_confirm_tooltip", -74);
                if (var2 != null) {
                  BufferedSocket.field_h = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -99);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_email_tooltip", -34);
                if (var2 != null) {
                  ResourceArchive.field_f = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -111);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_email_confirm_tooltip", -103);
                if (null != var2) {
                  ArchiveProvider.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_age_tooltip", param0 ^ -99);
                if (null != var2) {
                  GameAssetsAndSpriteSupport.field_d = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -51);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_optin_news_tooltip", param0 - 102);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_j = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_u13_email_tooltip", param0 ^ -25);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_u13_email_confirm_tooltip", -121);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 107);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_dob_tooltip", -87);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 68);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_country_tooltip", -38);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_optin_tooltip", param0 ^ -63);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -117);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_continue", param0 - 101);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -109);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_username_unavailable", -15);
                if (var2 != null) {
                  ShortValueWriteRequest.field_l = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -111);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_username_available", -75);
                if (var2 != null) {
                  RasterBufferAndIntroSupport.field_c = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -66);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_alert_namelength", param0 - 72);
                if (null != var2) {
                  NameSuggestionsPanel.field_B = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 93);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_alert_namechars", -17);
                if (null != var2) {
                  ArchiveSocketRequestState.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 98);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_alert_nameleadingspace", -64);
                if (null != var2) {
                  BitmapFontAndProjectileSupport.field_c = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -77);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_alert_doublespace", -69);
                if (var2 != null) {
                  ClientRasterAndVectorSupport.field_d = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -56);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_alert_passchars", param0 - 36);
                if (null != var2) {
                  LoginPanel.field_E = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -52);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_alert_passrepeated", -83);
                if (var2 != null) {
                  DisplayNameSelectionPanel.field_E = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 109);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_alert_passlength", param0 - 120);
                if (null != var2) {
                  ClientException.field_a = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -81);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_alert_passcontainsname", -77);
                if (null != var2) {
                  GameApplet.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_alert_passcontainsemail", -107);
                if (var2 != null) {
                  ResourceArchive.field_d = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 63);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_alert_passcontainsname_partial", param0 ^ -44);
                if (var2 != null) {
                  DequeCursor.field_d = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 111);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_alert_checkname", -59);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -36);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_alert_invalidemail", -24);
                if (null != var2) {
                  AwtRasterBuffer.field_d = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 121);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_alert_email_unavailable", -36);
                if (null != var2) {
                  LoginPanel.field_J = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_alert_invaliddate", -86);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -105);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_alert_invalidage", -29);
                if (null != var2) {
                  LabeledWidgetContainer.field_H = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -38);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_alert_yearrange", -21);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 127);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_alert_mismatch", param0 - 44);
                if (null != var2) {
                  ResourceArchive.field_k = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_passwordvalid", -46);
                if (var2 != null) {
                  LabeledCheckboxPainter.field_i = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 126);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_emailvalid", -31);
                if (var2 != null) {
                  AlphaWidgetContainer.field_E = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -100);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("create_account_success", -63);
                if (var2 != null) {
                  IndexedSpriteState.field_h = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -94);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("invalid_name", -51);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("cannot_add_yourself", -85);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -56);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unable_to_add_friend", param0 ^ -9);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unable_to_add_ignore", -32);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unable_to_delete_friend", -119);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 78);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unable_to_delete_ignore", -82);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 63);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("friendlistfull", -84);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -125);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("friendlistdupe", -64);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -31);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("friendnotfound", -47);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 77);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("ignorelistfull", param0 - 79);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -33);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("ignorelistdupe", -28);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 108);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("ignorenotfound", param0 - 26);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 75);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("removeignorefirst", -53);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -32);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("removefriendfirst", -89);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -60);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("enterfriend_add", -76);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -54);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("enterfriend_del", -20);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -68);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("enterignore_add", -120);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("enterignore_del", -28);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("text_removed_from_game", -66);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 72);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("text_lobby_pleaselogin_free", -66);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 87);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("opengl", -14);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("sse", -55);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("purejava", param0 ^ -111);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -58);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("waitingfor_graphics", -123);
                if (var2 != null) {
                  MenuAndReconnectSupport.field_i = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("waitingfor_models", -35);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -118);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("waitingfor_fonts", param0 ^ -31);
                if (var2 != null) {
                  DiskCacheWorker.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -93);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("waitingfor_soundeffects", param0 ^ -126);
                if (null != var2) {
                  ButtonWidget.field_y = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("waitingfor_music", -36);
                if (var2 != null) {
                  NodeHashTableIterator.field_a = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -85);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("waitingfor_instruments", -91);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -40);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("waitingfor_levels", -30);
                if (null != var2) {
                  TutorialAndRasterBlendSupport.field_a = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -108);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("waitingfor_extradata", param0 - 33);
                if (var2 != null) {
                  EmailAvailabilityQuery.field_f = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -110);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("waitingfor_languages", -124);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -44);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("waitingfor_textures", param0 ^ -116);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("waitingfor_animations", param0 ^ -13);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 98);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("loading_graphics", -55);
                if (null != var2) {
                  LogoMeshMaterial.field_a = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -91);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("loading_models", -78);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 122);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("loading_fonts", -75);
                if (var2 != null) {
                  MouseAndClearanceState.field_e = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 103);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("loading_soundeffects", -86);
                if (null != var2) {
                  ClientNoticeTextResources.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 79);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("loading_music", -15);
                if (var2 != null) {
                  RasterCanvasAndPointerSupport.field_a = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -50);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("loading_instruments", -124);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("loading_levels", param0 - 93);
                if (var2 != null) {
                  PacketBuffer.field_f = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("loading_extradata", -112);
                if (var2 != null) {
                  CircularSelectorPainter.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -43);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("loading_languages", -11);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -29);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("loading_textures", param0 ^ -91);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -122);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("loading_animations", -11);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 78);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unpacking_graphics", -33);
                if (null != var2) {
                  IntegerRecordResponseSupport.field_a = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -83);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unpacking_models", param0 ^ -73);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 113);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unpacking_soundeffects", param0 - 16);
                if (var2 != null) {
                  LoginDialogAndPreviewState.field_a = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -122);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unpacking_music", -109);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -86);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unpacking_levels", param0 ^ -82);
                if (null != var2) {
                  AccountNameAndNoticeHitTesting.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -33);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unpacking_languages", -61);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -113);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unpacking_animations", -17);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unpacking_toolkit", param0 ^ -51);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -54);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("instructions", param0 - 32);
                if (var2 != null) {
                  DiscreteSliderWidget.field_E = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 103);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("tutorial", -40);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -114);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("playtutorial", -122);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -74);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("sound_colon", param0 - 60);
                if (null != var2) {
                  ArchiveLoadStage.field_a = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 110);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("music_colon", -94);
                if (var2 != null) {
                  DualLinkNodeDeque.field_f = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -75);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("fullscreen", -125);
                if (null != var2) {
                  ValidationStatusIcon.field_F = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 79);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("screensize", -61);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -78);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("highscores", -114);
                if (null != var2) {
                  AccountRequestState.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -126);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rankings", -29);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -35);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("achievements", -116);
                if (var2 != null) {
                  AccountNameAvailabilityValidator.field_t = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 110);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("achievementsthisgame", param0 ^ -89);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -96);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("achievementsthissession", -82);
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 106);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("watchintroduction", param0 - 18);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 127);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("quit", -123);
                if (var2 != null) {
                  AccountIdCredentials.field_e = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -54);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("login_createaccount", param0 - 67);
                if (var2 != null) {
                  NineSliceFrame.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -113);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("tohighscores", -117);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("returntomainmenu", -45);
                if (null != var2) {
                  ClientNoticeAndLevelHeaderSupport.field_c = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -27);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("returntopausemenu", param0 - 78);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -85);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("returntooptionsmenu_notpaused", -64);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mainmenu", param0 - 70);
                if (null != var2) {
                  BoundedRandomAccessFile.field_c = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -90);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("pausemenu", -97);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("optionsmenu_notpaused", -33);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 121);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("menu", -56);
                if (var2 != null) {
                  SignInPromptTextSupport.field_c = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -53);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("selectlevel", param0 - 52);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 121);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("nextlevel", -52);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -75);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("startgame", param0 ^ -66);
                if (var2 != null) {
                  HighscoreSubmissionAndStartupSupport.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -91);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("newgame", -82);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 106);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("resumegame", param0 - 70);
                if (var2 != null) {
                  StartupLogoAndLoginSupport.field_a = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 118);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("resumetutorial", -18);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -87);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("skip", -46);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -71);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("skiptutorial", -40);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -121);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("skipending", -108);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -91);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("restartlevel", -22);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 66);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("endtest", -115);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -111);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("endgame", -18);
                if (null != var2) {
                  ShortValueWriteRequest.field_n = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("endtutorial", param0 - 35);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("ok", param0 - 125);
                if (var2 != null) {
                  CheckboxPainter.field_a = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -57);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("on", -51);
                if (null != var2) {
                  IntHashTable.field_d = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("off", -83);
                if (var2 != null) {
                  GameSocketAndFullscreenSupport.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("previous", -31);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 71);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("prev", -120);
                if (null != var2) {
                  PreviousPageTextSupport.field_a = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -72);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("next", -73);
                if (var2 != null) {
                  PasswordPolicySupport.field_a = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -46);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("graphics_colon", -47);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 111);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("hotseatmultiplayer", -35);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("entermultiplayerlobby", -63);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -39);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("singleplayergame", -91);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("returntogame", param0 - 45);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_d = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -99);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("endgameresign", param0 - 117);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 107);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("offerdraw", -116);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -70);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("canceldraw", param0 - 17);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 103);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("acceptdraw", -83);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 106);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("resign", -20);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 108);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("returntolobby", param0 - 108);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -121);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("cont", param0 - 67);
                if (var2 != null) {
                  QuickChatPhraseDefinition.field_i = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("continue_spectating", -99);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 110);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("messages", -126);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -80);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("graphics_fastest", -115);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 113);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("graphics_medium", -86);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -55);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("graphics_best", param0 - 80);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 92);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("graphics_directx", -125);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -70);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("graphics_opengl", -23);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -110);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("graphics_java", param0 ^ -15);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("graphics_quality_high", -107);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -34);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("graphics_quality_low", -47);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -75);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("graphics_mode", -103);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -39);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("graphics_quality", -68);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mode", -86);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 68);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("quality", -72);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -118);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("keys", -88);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -61);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("objective", param0 - 26);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -93);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("currentobjective", -64);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 127);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("pressescforpausemenu", -75);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 67);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("pressescforpausemenuortoskiptutorial", -43);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -103);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("pressescforoptionsmenu_doesntpause", param0 - 114);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -110);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("pressescforoptionsmenu_doesntpause_short", -42);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 66);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("powerups", param0 ^ -58);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 76);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("latestlevel_suffix", param0 ^ -76);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unreachedlevel_name", -46);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -78);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unreachedlevel_cannotplayreason", -56);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -125);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unreachedlevel_cannotplayreason_shorter", -79);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -115);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unreachedworld_cannotplayreason", -105);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 70);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("memberslevel_name", param0 - 42);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -111);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("memberslevel_cannotplayreason", param0 - 109);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -96);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("membersworld_cannotplayreason", -70);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 126);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unreachedlevel_createtip", -107);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 86);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unreachedlevel_createtip_line1", -88);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -42);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unreachedlevel_createtip_line2", param0 - 65);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -104);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("unreachedlevel_logintip", param0 ^ -117);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -38);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("memberslevel_logintip", -61);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -72);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("displayname_none", -60);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("levelxofy1", param0 ^ -83);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -126);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("levelxofy2", -22);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -91);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("levelxofy", -111);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -27);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("ingame_level", -22);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -118);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mouseoveranicon", -53);
                if (var2 != null) {
                  QuickChatPhraseDefinition.field_m = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 71);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("notyetachieved", -123);
                if (var2 != null) {
                  NanoFrameTimer.field_e = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -63);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("achieved", -96);
                if (var2 != null) {
                  ClientNoticeAndLevelHeaderSupport.field_e = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -51);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("orbpoints", -101);
                if (null != var2) {
                  RadixParsingAndLoginState.field_c = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -29);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("orbcoins", param0 ^ -69);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_c = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("orbpoints_colon", -112);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -30);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("orbcoins_colon", param0 - 26);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("achieved_colon_description", -40);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 72);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("secretachievement", -81);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("no_highscores", -126);
                if (var2 != null) {
                  ValidatedTextField.field_O = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("hs_name", -15);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -54);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("hs_level", -24);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -48);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("hs_fromlevel", -80);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 113);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("hs_tolevel", -98);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -54);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("hs_score", -77);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 86);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("hs_end", param0 - 94);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -111);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("ingame_score", param0 ^ -27);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -50);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("score_colon", -32);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -118);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_leavegame", -62);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -69);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_offerrematch", -13);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -99);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_offerrematch_unrated", -66);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -98);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_acceptrematch", param0 - 64);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -107);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_acceptrematch_unrated", param0 - 31);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 68);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_cancelrematch", -62);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 74);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_cancelrematch_unrated", -34);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -120);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_rematchnewgame", -72);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -84);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_rematchnewgame_unrated", -58);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -112);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_x_wantstodraw", -61);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -84);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_x_offersrematch", param0 - 46);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -69);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_x_offersrematch_unrated", param0 - 107);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -123);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_youofferrematch", -123);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -51);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_youofferrematch_unrated", -84);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_youofferdraw", param0 - 121);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -126);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_youresigned", -62);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_youresigned_rematch", -53);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 84);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_x_hasresignedandleft", param0 - 76);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 93);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_x_hasresigned_rematch", -74);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 107);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_x_hasresigned", -24);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -32);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_x_hasleft", -41);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 64);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_x_haswon", -19);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_youhavewon", -27);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -41);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_gamedrawn", -18);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 122);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_timeremaining", -97);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 79);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_x_turn", -61);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 64);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_yourturn", param0 ^ -94);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -28);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("gameover", -96);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_hidechat", param0 ^ -101);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -62);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_showchat_nounread", -16);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_showchat_unread1", -43);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mp_showchat_unread2", -36);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 66);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("click_to_quickchat", param0 ^ -36);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("autorespond", -97);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("quickchat_help", -27);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -51);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("quickchat_help_title", -75);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -67);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("quickchat_shortcut_help,0", -16);
                if (var2 != null) {
                  ReflectionCheckRequest.field_j[0] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -106);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("quickchat_shortcut_help,1", -33);
                if (var2 != null) {
                  ReflectionCheckRequest.field_j[1] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -124);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("quickchat_shortcut_help,2", -49);
                if (var2 != null) {
                  ReflectionCheckRequest.field_j[2] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("quickchat_shortcut_help,3", param0 ^ -60);
                if (var2 != null) {
                  ReflectionCheckRequest.field_j[3] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -84);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("quickchat_shortcut_help,4", -55);
                if (var2 != null) {
                  ReflectionCheckRequest.field_j[4] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 92);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("quickchat_shortcut_help,5", param0 ^ -27);
                if (var2 != null) {
                  ReflectionCheckRequest.field_j[5] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -61);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("quickchat_shortcut_keys,0", -77);
                if (var2 != null) {
                  ValidatedTextField.field_R[0] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("quickchat_shortcut_keys,1", -73);
                if (var2 != null) {
                  ValidatedTextField.field_R[1] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 106);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("quickchat_shortcut_keys,2", -117);
                if (var2 != null) {
                  ValidatedTextField.field_R[2] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("quickchat_shortcut_keys,3", param0 - 45);
                if (null != var2) {
                  ValidatedTextField.field_R[3] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 70);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("quickchat_shortcut_keys,4", -117);
                if (null != var2) {
                  ValidatedTextField.field_R[4] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -35);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("quickchat_shortcut_keys,5", -85);
                if (var2 != null) {
                  ValidatedTextField.field_R[5] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -100);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("keychar_the_character_under_questionmark", -104);
                if (null != var2) {
                  FrameTimer.decodeCp1252Byte(param0 + 14, var2[0]);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rating_noratings", param0 ^ -86);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rating_rating", -93);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rating_played", -93);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -123);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rating_won", -71);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -58);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rating_lost", -34);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 92);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rating_drawn", -68);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("benefits_fullscreen", -75);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 87);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("benefits_noadverts", -67);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("benefits_price", -127);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -109);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("members_expansion_benefits,0", -20);
                if (null != var2) {
                  NameSuggestionsPanel.field_z[0] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 63);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("members_expansion_benefits,1", -109);
                if (var2 != null) {
                  NameSuggestionsPanel.field_z[1] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -70);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("members_expansion_benefits,2", param0 ^ -43);
                if (var2 != null) {
                  NameSuggestionsPanel.field_z[2] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -116);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("members_expansion_price_top", param0 ^ -39);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -37);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("members_expansion_price_bottom", -40);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -60);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("reconnect_lost_seq,0", -50);
                if (null != var2) {
                  ByteArrayPoolSupport.field_c[0] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -68);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("reconnect_lost_seq,1", -81);
                if (null != var2) {
                  ByteArrayPoolSupport.field_c[1] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("reconnect_lost_seq,2", -108);
                if (var2 != null) {
                  ByteArrayPoolSupport.field_c[2] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -87);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("reconnect_lost_seq,3", param0 - 24);
                if (null != var2) {
                  ByteArrayPoolSupport.field_c[3] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -58);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("reconnect_lost", -59);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("reconnect_restored", -30);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -58);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("reconnect_please_check", -62);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 107);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("reconnect_wait", -41);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -106);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("reconnect_retry", -48);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 108);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("reconnect_resume", -77);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("reconnect_or", -16);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 79);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("reconnect_exitfs", -74);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("reconnect_exitfs_quit", -123);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("reconnect_quit", -69);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 110);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("reconnect_check_fs", -104);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -127);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("reconnect_check_nonfs", -102);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -96);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("fs_accept_beforeaccept", -68);
                if (var2 != null) {
                  SoundEffectsAndAccountTextSupport.field_d = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -65);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("fs_button_accept", -59);
                if (null != var2) {
                  RasterStateSnapshot.field_p = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("fs_accept_afteraccept", -22);
                if (var2 != null) {
                  WidgetContainer.field_y = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 93);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("fs_button_cancel", -84);
                if (null != var2) {
                  NanoFrameTimer.field_c = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("fs_accept_aftercancel", -98);
                if (var2 != null) {
                  DialogMessagePane.field_F = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("fs_accept_countdown_sing", -128);
                if (null != var2) {
                  ArchiveLoadingProgress.field_h = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -71);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("fs_accept_countdown_pl", -62);
                if (var2 != null) {
                  SignInPromptTextSupport.field_d = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("fs_nonmember", param0 ^ -47);
                if (null != var2) {
                  ContentTransitionDialog.field_P = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -111);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("fs_button_close", -11);
                if (null != var2) {
                  CircularSelectorPainter.field_e = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("fs_button_members", -99);
                if (null != var2) {
                  EmailAndMembershipTextSupport.field_d = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -124);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("fs_unavailable", -75);
                if (null != var2) {
                  RasterAndAppletSupport.field_d = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 66);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("fs_unavailable_try_signed_applet", -128);
                if (null != var2) {
                  SessionAndAudioSupport.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -78);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("fs_focus", -51);
                if (var2 != null) {
                  ArchiveLoadingProgress.field_e = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 108);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("fs_focus_or_resolution", -66);
                if (var2 != null) {
                  GameMenuPage.field_h = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -48);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("fs_timeout", -56);
                if (var2 != null) {
                  BeveledTextWidget.field_r = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("fs_button_tryagain", param0 - 110);
                if (var2 != null) {
                  NoticeAndStartupArtwork.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("graphics_ui_fs_countdown", -19);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -71);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mb_caption_title", -23);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 75);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mb_including_gamename", -73);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mb_full_access_1", -60);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -58);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mb_full_access_2", param0 - 65);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mb_achievement_count_1", -12);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mb_achievement_count_2", param0 - 59);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 73);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mb_exclusive_1", -101);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -123);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mb_exclusive_2", -61);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 66);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("me_extra_benefits", -31);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 82);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("hs_friend_tip", -19);
                if (null != var2) {
                  StartupLogoAndLoginSupport.field_c = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -126);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("hs_friend_tip_multi", -71);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -108);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("hs_mode_name,0", -102);
                if (var2 != null) {
                  AccountRegistrationPanel.field_B[0] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -29);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("hs_mode_name,1", param0 ^ -25);
                if (null != var2) {
                  AccountRegistrationPanel.field_B[1] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -52);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("hs_mode_name,2", -77);
                if (null != var2) {
                  AccountRegistrationPanel.field_B[2] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -95);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rating_mode_name,0", -78);
                if (null != var2) {
                  FullscreenStatusDialog.field_Q[0] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 70);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rating_mode_name,1", -57);
                if (null != var2) {
                  FullscreenStatusDialog.field_Q[1] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rating_mode_long_name,0", -61);
                if (var2 != null) {
                  FullscreenNoticeType.field_b[0] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 110);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("rating_mode_long_name,1", -51);
                if (null != var2) {
                  FullscreenNoticeType.field_b[1] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -101);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("graphics_config_fixed_size", -95);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 78);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("graphics_config_resizable", param0 - 31);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 90);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("graphics_config_fullscreen", -23);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("graphics_config_done", -54);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("graphics_config_apply", -46);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("graphics_config_title", param0 - 99);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -118);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("graphics_config_instruction", -13);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 121);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("graphics_config_need_memory", param0 - 101);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -95);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("pleasewait_dotdotdot", -53);
                if (null != var2) {
                  DisplayMode.field_h = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -82);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("serviceunavailable", -25);
                if (null != var2) {
                  DistortionFalloffTables.field_b = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 63);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("createtouse", -96);
                if (null != var2) {
                  SceneModeSupport.field_c = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -37);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("achievementsoffline", -73);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 108);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("warning", -119);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("DEFAULT_PLAYER_NAME", -98);
                if (null != var2) {
                  ProxyAuthenticationRequiredException.field_c = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin1", -101);
                if (null != var2) {
                  AccountIdCredentials.field_f = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -61);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin2,1", -76);
                if (null != var2) {
                  LoginNoticeAndSpriteState.field_b[1] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -50);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin2,2", -14);
                if (null != var2) {
                  LoginNoticeAndSpriteState.field_b[2] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 66);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin2,3", -25);
                if (null != var2) {
                  LoginNoticeAndSpriteState.field_b[3] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 114);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin2,4", param0 - 62);
                if (null != var2) {
                  LoginNoticeAndSpriteState.field_b[4] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 71);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin2,5", -99);
                if (null != var2) {
                  LoginNoticeAndSpriteState.field_b[5] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 63);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin2,6", -37);
                if (var2 != null) {
                  LoginNoticeAndSpriteState.field_b[6] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -109);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin2,7", param0 - 78);
                if (null != var2) {
                  LoginNoticeAndSpriteState.field_b[7] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -56);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin3,1", -78);
            }
            void loadLoginPromptsAndSubscriptionText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  SharedInterfaceAssets.field_d[1] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin3,2", -80);
                if (var2 != null) {
                  SharedInterfaceAssets.field_d[2] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -100);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin3,3", -31);
                if (null != var2) {
                  SharedInterfaceAssets.field_d[3] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -36);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin3,4", -96);
                if (null != var2) {
                  SharedInterfaceAssets.field_d[4] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -45);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin3,5", param0 - 126);
                if (null != var2) {
                  SharedInterfaceAssets.field_d[5] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin3,6", -93);
                if (null != var2) {
                  SharedInterfaceAssets.field_d[6] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin3,7", -42);
                if (null != var2) {
                  SharedInterfaceAssets.field_d[7] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 126);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("discard", param0 - 13);
                if (null != var2) {
                  SharedInterfaceAssets.field_a = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -74);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin4,1", -52);
                if (var2 != null) {
                  MouseInputHandler.field_c[1] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -56);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin4,2", -31);
                if (null != var2) {
                  MouseInputHandler.field_c[2] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -117);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin4,3", -49);
                if (var2 != null) {
                  MouseInputHandler.field_c[3] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin4,4", -85);
                if (null != var2) {
                  MouseInputHandler.field_c[4] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 127);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin4,5", -18);
                if (null != var2) {
                  MouseInputHandler.field_c[5] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 82);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin4,6", -64);
                if (null != var2) {
                  MouseInputHandler.field_c[6] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 85);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin4,7", -51);
                if (null != var2) {
                  MouseInputHandler.field_c[7] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin_notloggedin", -128);
                if (null != var2) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -58);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin_alternate,1", param0 ^ -15);
                if (var2 != null) {
                  ClientNoticeAndLevelHeaderSupport.field_b[1] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -78);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin_alternate,2", -125);
                if (null != var2) {
                  ClientNoticeAndLevelHeaderSupport.field_b[2] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 71);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin_alternate,3", -75);
                if (null != var2) {
                  ClientNoticeAndLevelHeaderSupport.field_b[3] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin_alternate,4", param0 ^ -42);
                if (var2 != null) {
                  ClientNoticeAndLevelHeaderSupport.field_b[4] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -70);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin_alternate,5", -65);
                if (null != var2) {
                  ClientNoticeAndLevelHeaderSupport.field_b[5] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin_alternate,6", -80);
                if (null != var2) {
                  ClientNoticeAndLevelHeaderSupport.field_b[6] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -39);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("mustlogin_alternate,7", -22);
                if (var2 != null) {
                  ClientNoticeAndLevelHeaderSupport.field_b[7] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("subscription_cost_monthly,0", param0 - 101);
                if (null != var2) {
                  ClientNoticeAndMenuTransitions.field_b[0] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 122);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("subscription_cost_monthly,1", param0 - 31);
                if (var2 != null) {
                  ClientNoticeAndMenuTransitions.field_b[1] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("subscription_cost_monthly,2", param0 ^ -50);
                if (var2 != null) {
                  ClientNoticeAndMenuTransitions.field_b[2] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -111);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("subscription_cost_monthly,3", -81);
                if (var2 != null) {
                  ClientNoticeAndMenuTransitions.field_b[3] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 111);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("subscription_cost_monthly,4", -11);
                if (var2 != null) {
                  ClientNoticeAndMenuTransitions.field_b[4] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 80);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("subscription_cost_monthly,5", -14);
                if (var2 != null) {
                  ClientNoticeAndMenuTransitions.field_b[5] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("subscription_cost_monthly,6", -95);
                if (var2 != null) {
                  ClientNoticeAndMenuTransitions.field_b[6] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("subscription_cost_monthly,7", param0 - 63);
                if (var2 != null) {
                  ClientNoticeAndMenuTransitions.field_b[7] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -101);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("subscription_cost_monthly,8", param0 ^ -29);
                if (null != var2) {
                  ClientNoticeAndMenuTransitions.field_b[8] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -100);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("subscription_cost_monthly,9", -71);
                if (var2 != null) {
                  ClientNoticeAndMenuTransitions.field_b[9] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -85);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("subscription_cost_monthly,10", -91);
                if (var2 != null) {
                  ClientNoticeAndMenuTransitions.field_b[10] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -93);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("subscription_cost_monthly,11", -55);
                if (var2 != null) {
                  ClientNoticeAndMenuTransitions.field_b[11] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) -49);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("subscription_cost_monthly,12", -70);
                if (var2 != null) {
                  ClientNoticeAndMenuTransitions.field_b[12] = TextLineMetrics.decodeCp1252Bytes(var2, (byte) 110);
                }
                var2 = QuickChatParameterType.readLocalizedClientTextBytes("sentence_separator", param0 - 122);
                if (var2 != null) {
                  TextLineMetrics.decodeCp1252Bytes(var2, (byte) -64);
                }
                PasswordFieldPainter.field_z = null;
            }
            void run() {
                var3 = MonkeyPuzzle2.field_F ? 1 : 0;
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
                  stackIn_2609_1 = new StringBuilder().append("ll.D(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_2610_2 = "null";
                  } else {
                    stackIn_2610_2 = "{...}";
                  }
                  throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_2609_0), ((StringBuilder) (Object) stackIn_2609_1).append(stackIn_2610_2).append(')').toString());
                }
                if (var3 != 0) {
                  stackIn_2618_0 = (!GameApplet.field_c);
                  GameApplet.field_c = stackIn_2618_0;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    final static void showLoginDialogWithOptions(byte param0, boolean param1, boolean param2) {
        if (param0 != 91) {
          return;
        }
        try {
          LoginDialogAndPreviewState.showLoginDialogWithIntGuard(param2, 98, param1, (String) null);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "ll.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void drawActivePuzzlePieces(int param0) {
        RuntimeException runtimeException = null;
        PuzzlePiece var1 = null;
        int var2 = 0;
        int stackIn_20_0 = 0;
        int stackIn_20_1 = 0;
        PuzzlePiece stackIn_29_0 = null;
        RuntimeException decompiledCaughtException = null;
        PuzzlePiece var1Lifetime1;
        int stackIn_20_0Lifetime1;
        int stackIn_20_1Lifetime1;
        var2 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param0 != 24733) {
            return;
          }
          var1 = (PuzzlePiece) (GameMenuAndGuestPlaySupport.field_a.beginBackward((byte) -117));
          scanLoop1: while (true) {
            boolean decompiledFrameCompleted0 = true;
            if (null != var1) {
              stackIn_20_0 = var1.field_w;
              stackIn_20_1 = 2;
              if (var2 != 0) {
                while (true) {
                  if (stackIn_20_0 == stackIn_20_1 ||
                    var1.field_w == 3) {
                    var1.drawPiece((byte) -13);
                  }
                  var1 = (PuzzlePiece) (GameMenuAndGuestPlaySupport.field_a.nextBackward((byte) 63));
                  decompiledFrameCompleted0 = false;
                  break;
                }
              }
              if (decompiledFrameCompleted0) {
                if (stackIn_20_0 != stackIn_20_1 &&
                  var1.field_w != 3) {
                  var1.drawPiece((byte) -100);
                }
                var1 = (PuzzlePiece) (GameMenuAndGuestPlaySupport.field_a.nextBackward((byte) 63));
                if (var2 == 0) {
                  continue;
                }
              }
            }
            if (decompiledFrameCompleted0) {
              var1 = (PuzzlePiece) (GameMenuAndGuestPlaySupport.field_a.beginBackward((byte) -117));
              while (var1 != null) {
                stackIn_29_0 = var1;
                if (var2 != 0) {
                  break scanLoop1;
                }
                stackIn_20_0Lifetime1 = ~stackIn_29_0.field_w;
                stackIn_20_1Lifetime1 = -3;
                if (stackIn_20_0Lifetime1 == stackIn_20_1Lifetime1 ||
                  var1.field_w == 3) {
                  var1.drawPiece((byte) -13);
                }
                var1 = (PuzzlePiece) (GameMenuAndGuestPlaySupport.field_a.nextBackward((byte) 63));
              }
            }
            stackIn_29_0 = (PuzzlePiece) (MenuButtonPainter.field_u.beginForward(-1));
            break;
          }
          var1Lifetime1 = stackIn_29_0;
          while (var1Lifetime1 != null) {
            var1Lifetime1.drawPiece((byte) -21);
            var1Lifetime1 = (PuzzlePiece) (MenuButtonPainter.field_u.nextForward(true));
            if (var2 != 0) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "ll.C(" + param0 + ')');
        }
    }

    static {
        field_c = new int[10];
    }
}
