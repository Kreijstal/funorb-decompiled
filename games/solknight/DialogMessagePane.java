/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialogMessagePane extends WidgetContainer implements WidgetActivationListener {
    private int field_K;
    private int[] field_L;
    private BitmapFont field_J;
    static int[] field_D;
    private ProgressMessageDialog field_H;
    private String field_I;
    private InteractiveWidget[] field_E;
    static long field_G;

    final static boolean a(PacketBuffer param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int stackIn_4_0 = 0;
        int stackIn_5_0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = param0.readUnsignedByte(255);
          stackIn_4_0 = (param1 != ~var2_int) ? 0 : 1;
          var3 = stackIn_4_0;
          stackIn_5_0 = var3;
          return stackIn_5_0 != 0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_9_0 = var2;
          stackIn_9_1 = new StringBuilder().append("lj.J(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    final InteractiveWidget addListenerButton(int param0, String param1, WidgetEventListener param2) {
        InteractiveWidget var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        InteractiveWidget stackIn_1_0 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = new InteractiveWidget(param1, param2);
          var4.field_w = (WidgetRenderer) ((Object) new gh());
          var5 = -2 + this.field_x;
          this.setBounds(this.field_x + 34, this.field_t, param0, 0, 0);
          var4.setBounds(30, -14 + this.field_t, 7, 0, var5);
          this.addChild(var4, 5411);
          stackIn_1_0 = var4;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_5_0 = var4_ref;
          stackIn_5_1 = new StringBuilder().append("lj.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        try {
          super.drawWidget(param0, param1, param2, param3 ^ param3);
          this.field_J.drawParagraph(this.field_I, param2 + this.field_m + 14, this.field_j + param0 + 10, -28 + this.field_t, this.field_x, 16777215, -1, 0, 0, this.field_J.field_F);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "lj.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    DialogMessagePane(ProgressMessageDialog param0, BitmapFont param1, String param2) {
        super(0, 0, 288, 0, (WidgetRenderer) null);
        RuntimeException runtimeException = null;
        int var4_int = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        this.field_K = 0;
        try {
          this.field_J = param1;
          this.field_H = param0;
          this.field_I = param2;
          if (this.field_I != null) {
            stackIn_4_0 = this.field_J.textHeight(this.field_I, 260, this.field_J.field_F);
          } else {
            stackIn_4_0 = 0;
          }
          var4_int = stackIn_4_0;
          this.setBounds(var4_int + 22, 288, 0, 0, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_9_0 = runtimeException;
          stackIn_9_1 = new StringBuilder().append("lj.<init>(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    final static void loadSharedInterfaceText(int param0, Archive param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2614_0;
            StringBuilder stackIn_2614_1;
            String stackIn_2615_2;
            boolean stackIn_2623_0;
            RuntimeException decompiledCaughtException;
            byte[] var2;
            RuntimeException var2_ref;
            int var3;
            int param0;
            Archive param1;
            boolean finished;
            ClientTextLoader(int initialParam0, Archive initialParam1) {
                this.param0 = initialParam0;
                this.param1 = initialParam1;
                this.stackIn_2614_0 = null;
                this.stackIn_2614_1 = null;
                this.stackIn_2615_2 = null;
                this.stackIn_2623_0 = false;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                SoundCache.field_e = param1;
                var2 = vd.a("loginm3", param0 ^ 26704);
                if (null != var2) {
                  il.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("loginm2", 4);
                if (null != var2) {
                  AgeValidator.field_j = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("loginm1", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("idlemessage20min", param0 ^ 26704);
                if (var2 != null) {
                  MatchingFieldValidator.field_k = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("error_js5crc", 4);
                if (var2 != null) {
                  bl.field_m = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("error_js5io", param0 - 26704);
                if (null != var2) {
                  MatchingFieldValidator.field_m = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("error_js5connect_full", 4);
                if (null != var2) {
                  eb.field_c = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("error_js5connect", 4);
                if (null != var2) {
                  cd.field_c = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("login_gameupdated", 4);
                if (null != var2) {
                  SecondaryNodeDequeIterator.field_c = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_unable", 4);
                if (var2 != null) {
                  WhirlpoolHasher.field_j = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_ineligible", param0 - 26704);
                if (null != var2) {
                  ce.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("usernameprompt", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("passwordprompt", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("andagainprompt", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("ticketing_read", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("ticketing_ignore", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("ticketing_oneunread", 4);
                if (null != var2) {
                  bf.field_m = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("ticketing_xunread", 4);
                if (null != var2) {
                  vc.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("ticketing_gotowebsite", param0 ^ 26704);
                if (null != var2) {
                  RasterBuffer.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("ticketing_waitingformessages", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_chat_on", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_chat_friends", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_chat_off", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_chat_lobby", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_chat_public", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_chat_ignore", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_chat_tips", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_chat_game", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_chat_private", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_x_entered_game", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_x_joined_your_game", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_x_entered_other_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_x_left_lobby", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_x_lost_con", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_x_cannot_join_full", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_x_cannot_join_inprogress", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_x_declined_invite", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_x_withdrew_request", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_x_removed", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_x_dropped_out", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_entered_other_game", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_game_is_full", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_game_has_started", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_you_declined_invite", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_invite_withdrawn", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_request_declined", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_request_withdrawn", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_all_players_have_left", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_lobby_name", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_lobby_rating", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_lobby_friend_add", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_lobby_friend_rm", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_lobby_name_add", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_lobby_name_rm", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_lobby_location", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_gamelist_all_games", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_gamelist_status", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_gamelist_owner", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_gamelist_players", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_gamelist_avg_rating", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_gamelist_options", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_gamelist_elapsed_time", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_play_rated", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_create_unrated", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_options", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_options_whocanjoin", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_options_players", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_options_dontmind", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_options_allow_spectate", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_options_ratedgametype", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("yes", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("no", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_invite_players", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("close", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("add_x_to_friends", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("add_x_to_ignore", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rm_x_from_friends", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rm_x_from_ignore", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("send_pm_to_x", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("send_qc_to_x", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("send_pm", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("invite_accept_xs_game", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("invite_decline_xs_game", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("join_xs_game", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("join_request_xs_game", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("join_withdraw_request_xs_game", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_gameopt_kick_x_from_this_game", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_gameopt_withdraw_invite_to_x", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_gameopt_accept_x_into_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_gameopt_reject_x_from_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_gameopt_invite_x_to_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("report_x_for_abuse", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unable_to_send_message_password_a", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unable_to_send_message_password_b", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_chat_lobby_show_all", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_chat_lobby_friends_only", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_chat_lobby_friends", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_chat_lobby_hide", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_chat_game_show_all", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_chat_game_friends_only", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_chat_game_friends", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_chat_game_hide", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_chat_pm_show_all", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_chat_pm_friends_only", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_chat_pm_friends", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mu_chat_invisible_and_silent_mode", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("you_have_been_removed_from_xs_game", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("your_rating_is_x", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("you_are_on_x_server", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rated_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unrated_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rated_game_tips", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("searching_for_opponent_singular", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("searching_for_opponents_plural", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("find_opponent_singular", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("find_opponents_plural", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rated_game_tips_setup_singular", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rated_game_tips_setup_plural", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("waiting_to_start_hint", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("your_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("game_full", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("join_requests_one", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("join_requests_many", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("xs_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("waiting_for_x_to_start_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("game_options_changed", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("players_x_of_y", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("message_lobby", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("quickchat_lobby", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("message_game", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("message_team", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("quickchat_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("kick", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("inviting_x", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("x_wants_to_join", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("accept", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("reject", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("invite", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("status_concluded", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("status_spectate", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("status_playing", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("status_join", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("status_private", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("status_full", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("players_in_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("you_are_invited_to_xs_game", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("asking_to_join_xs_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("who_can_join", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("you_can_join", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("you_can_ask_to_join", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("you_cannot_join_in_progress", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("you_can_spectate", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("you_can_not_spectate", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("spectate_xs_game", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("hide_players_in_xs_game", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("show_players_in_xs_game", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("connecting_to_friend_server_twoline", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("loading", param0 - 26704);
                if (null != var2) {
                  AlphaWidgetContainer.field_J = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("offline", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("multiconst_invite_only", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("multiconst_clan", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("multiconst_friends", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("multiconst_similar_rating", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("multiconst_open", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("no_options_available", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("reportabuse", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("presstabtochat", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("pressf10toquickchat", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("dob_chatdisabled", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("dob_enterforchat", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("tab_hidechattemporarily", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("esc_cancelprivatemessage", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("esc_cancelthisline", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("privatequickchat_from_x", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("privatequickchat_to_x", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("privatechat_blankarea_explanation", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("publicchat_unavailable_ratedgame", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("privatechat_friend_offline", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("privatechat_friend_notlisted", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("chatviewscrolledup", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("thisisrunescapeclan", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("thisisrunescapeclan_notowner", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("runescapeclan", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rated_membersonly", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_membersonly", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_1moreratedgame", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_moreratedgames", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_needrating", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_unratedonly", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_notunlocked", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_cannotbecombined1", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_cannotbecombined2", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_playernotmember", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_younotmember", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_playerneedsrating", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_youneedrating", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_playerneedsratedgames", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_youneedratedgames", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_playerneeds1ratedgame", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_youneed1ratedgame", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_playerhasntunlocked", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_youhaventunlocked", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_trychanging1", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_trychanging2", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_needchanging1", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_needchanging2", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_mightchange", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_playersdontqualify", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_playersdontqualify_selectgametab", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_unselectedoptions", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_pleaseselectoption1", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_pleaseselectoption2", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_badnumplayers", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_inviteplayers_or_trychanging1", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_inviteplayers_or_trychanging2", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_novalidcombos", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameopt_pleasetrychanging", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("ra_title", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("ra_mutethisplayer", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("ra_suggestmute", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("ra_intro", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("ra_intro_no_name", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("ra_explanation", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rule_pillar_0", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rule_0_0", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rule_0_1", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rule_0_2", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rule_0_3", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rule_0_4", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rule_0_5", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rule_pillar_1", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rule_1_0", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rule_1_1", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rule_1_2", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rule_1_3", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rule_1_4", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rule_pillar_2", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rule_2_0", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rule_2_1", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rule_2_2", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("createafreeaccount", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("cancel", param0 - 26704);
                if (var2 != null) {
                  FullscreenStatusDialog.field_X = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("pleaselogintoplay", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("pleaselogin", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("pleaselogin_member", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("invaliduserorpass", 4);
                if (var2 != null) {
                  ah.field_h = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("pleasetryagain", 4);
                if (null != var2) {
                  ValidationStatusIcon.field_L = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("pleasereenterpass", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("playfreeversion", 4);
                if (null != var2) {
                  MidiPcmStream.field_l = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("reloadgame", 4);
                if (var2 != null) {
                  AgeValidator.field_k = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("toserverlist", 4);
                if (null != var2) {
                  IntrusiveNodeHashTable.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("tocustomersupport", param0 ^ 26704);
                if (null != var2) {
                  SecondaryNodeDeque.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("changedisplayname", 4);
                if (var2 != null) {
                  gh.field_r = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("returntohomepage", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("justplay", param0 - 26704);
                if (null != var2) {
                  pf.field_c = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("justplay_excl", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("login", 4);
                if (null != var2) {
                  DisplayNameSelectionPanel.field_H = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("goback", 4);
                if (null != var2) {
                  MidiPcmStream.field_F = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("otheroptions", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("proceed", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                var2 = vd.a("connectingtoserver", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("pleasewait", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("logging_in", 4);
                if (var2 != null) {
                  NetworkGameClient.field_p = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("reconnect", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("backtoerror", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("pleasecheckinternet", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("attemptingtoreconnect", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("connectionlost_reconnecting", 4);
                if (null != var2) {
                  kh.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("connectionlost_withreason", 4);
                if (null != var2) {
                  jc.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("passwordverificationrequired", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("invalidpass", 4);
                if (null != var2) {
                  CrossfadingMidiPcmStream.field_x = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("retry", 4);
                if (var2 != null) {
                  IntrusiveNode.field_c = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("back", 4);
                if (var2 != null) {
                  u.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("exitfullscreenmode", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("quittowebsite", 4);
                if (null != var2) {
                  IndexedSpriteState.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("connectionrestored", 4);
                if (var2 != null) {
                  EmailValidationError.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("warning_ifyouquit", 4);
                if (null != var2) {
                  BufferedCacheFile.field_j = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("warning_ifyouquitorleavepage", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("resubscribe_withoutlosing_fs", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("resubscribe_withoutlosing", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("customersupport_withoutlosing_fs", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("customersupport_withoutlosing", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("js5help_withoutlosing_fs", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("js5help_withoutlosing", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("checkinternet_withoutlosing_fs", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("checkinternet_withoutlosing", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_intro", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_sameaccounttip_unnamed", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("dateofbirthprompt", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("fetchingcountrylist", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("countryprompt", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("countrylisterror", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("theonlypersonalquestions", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_submittingdata", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("check", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_pleasechooseausername", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_usernameblurb", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("checkingavailability", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("checking", 4);
                if (null != var2) {
                  MusicPatchEnvelope.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_namealreadytaken", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_sameaccounttip_named", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_nosuggestions", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_alternativelygoback", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_available", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_willnowshowtermsandconditions", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("fetchingterms", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("termserror", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_iagree", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_idisagree", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_pleasescrolldowntoaccept", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_linkaddress", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("openinpopupwindow", param0 ^ 26704);
                if (null != var2) {
                  mj.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create", param0 ^ 26704);
                if (null != var2) {
                  IntHashTable.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_pleasechooseapassword", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_passwordblurb", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_nevergivepassword", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("creatingyouraccount", 4);
                if (var2 != null) {
                  UiWidget.field_p = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_youmustaccept", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_passwordsdifferent", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_success", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("day", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("month", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("year", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("monthnames,0", 4);
                if (null != var2) {
                  og.field_h[0] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("monthnames,1", 4);
                if (null != var2) {
                  og.field_h[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("monthnames,2", param0 ^ 26704);
                if (null != var2) {
                  og.field_h[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("monthnames,3", 4);
                if (var2 != null) {
                  og.field_h[3] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("monthnames,4", 4);
                if (var2 != null) {
                  og.field_h[4] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("monthnames,5", 4);
                if (null != var2) {
                  og.field_h[5] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("monthnames,6", 4);
                if (var2 != null) {
                  og.field_h[6] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("monthnames,7", 4);
                if (null != var2) {
                  og.field_h[7] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("monthnames,8", 4);
                if (var2 != null) {
                  og.field_h[8] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("monthnames,9", param0 - 26704);
                if (null != var2) {
                  og.field_h[9] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("monthnames,10", param0 ^ 26704);
                if (null != var2) {
                  og.field_h[10] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("monthnames,11", param0 ^ 26704);
                if (var2 != null) {
                  og.field_h[11] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_welcome", 4);
                if (var2 != null) {
                  CrossfadingMidiPcmStream.field_z = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_u13_welcome", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_createanaccount", param0 - 26704);
                if (null != var2) {
                  DelegatingCanvas.field_g = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_username", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_displayname", param0 ^ 26704);
                if (null != var2) {
                  eb.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_password", 4);
                if (var2 != null) {
                  ResizableModalDialog.field_O = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_password_confirm", 4);
                if (null != var2) {
                  ValidationStatusWidget.field_X = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_email", 4);
                if (var2 != null) {
                  MatchingFieldValidator.field_j = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_email_confirm", param0 ^ 26704);
                if (var2 != null) {
                  FrameTimer.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_age", 4);
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_u13_email", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_u13_email_confirm", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_dob", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                if (param0 != 26708) {
                  finished = true; return;
                }
                var2 = vd.a("create_country", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_alternatives_header", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_alternatives_select", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_suggestions", 4);
                if (var2 != null) {
                  nb.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_more_suggestions", param0 - 26704);
                if (var2 != null) {
                  wc.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_select_alternative", param0 - 26704);
                if (null != var2) {
                  he.field_f = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_optin_news", param0 - 26704);
                if (var2 != null) {
                  h.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_agreeterms", param0 - 26704);
                if (null != var2) {
                  ByteStorage.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_u13terms", 4);
                if (var2 != null) {
                  AccountRegistrationPanel.field_F = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("login_username_email", 4);
                if (null != var2) {
                  hh.field_J = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("login_username", 4);
                if (null != var2) {
                  ModalDialog.field_H = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("login_email", 4);
                if (var2 != null) {
                  UiWidget.field_y = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("login_username_tooltip", 4);
                if (null != var2) {
                  oc.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("login_password_tooltip", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("login_login_tooltip", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("login_create_tooltip", param0 - 26704);
                if (var2 != null) {
                  id.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("login_justplay_tooltip", param0 - 26704);
                if (var2 != null) {
                  TextFieldValidator.field_g = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("login_back_tooltip", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("login_no_displayname", 4);
                if (null != var2) {
                  cd.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_username_tooltip", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_username_hint", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_displayname_tooltip", 4);
                if (var2 != null) {
                  ql.field_u = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_displayname_hint", 4);
                if (null != var2) {
                  uc.field_k = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_password_tooltip", 4);
                if (null != var2) {
                  RichTextWidget.field_K = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_password_hint", 4);
                if (null != var2) {
                  uc.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_password_confirm_tooltip", 4);
                if (null != var2) {
                  wi.field_k = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_email_tooltip", param0 ^ 26704);
                if (var2 != null) {
                  GameKeyHandler.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_email_confirm_tooltip", 4);
                if (var2 != null) {
                  InteractiveWidget.field_G = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_age_tooltip", param0 - 26704);
                if (null != var2) {
                  ImageProducerRasterBuffer.field_i = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_optin_news_tooltip", 4);
                if (null != var2) {
                  wi.field_h = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_u13_email_tooltip", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_u13_email_confirm_tooltip", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_dob_tooltip", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_country_tooltip", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_optin_tooltip", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_continue", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_username_unavailable", param0 - 26704);
                if (null != var2) {
                  EmailValidationError.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_username_available", 4);
                if (var2 != null) {
                  Bzip2State.field_o = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_alert_namelength", 4);
                if (null != var2) {
                  ByteStorage.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_alert_namechars", 4);
                if (null != var2) {
                  ah.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_alert_nameleadingspace", 4);
                if (null != var2) {
                  qf.field_f = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_alert_doublespace", param0 ^ 26704);
                if (var2 != null) {
                  td.field_n = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_alert_passchars", 4);
                if (var2 != null) {
                  kb.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_alert_passrepeated", 4);
                if (var2 != null) {
                  uh.field_P = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_alert_passlength", 4);
                if (var2 != null) {
                  ub.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_alert_passcontainsname", 4);
                if (var2 != null) {
                  la.field_m = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_alert_passcontainsemail", 4);
                if (var2 != null) {
                  ji.field_c = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_alert_passcontainsname_partial", 4);
                if (null != var2) {
                  DebouncedFieldValidator.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_alert_checkname", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_alert_invalidemail", param0 - 26704);
                if (var2 != null) {
                  fg.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_alert_email_unavailable", param0 ^ 26704);
                if (var2 != null) {
                  ArchiveSource.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_alert_invaliddate", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_alert_invalidage", param0 ^ 26704);
                if (null != var2) {
                  GameKeyHandler.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_alert_yearrange", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_alert_mismatch", 4);
                if (null != var2) {
                  IterableNodeHashTable.field_c = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_passwordvalid", 4);
                if (var2 != null) {
                  SecondaryNodeDeque.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_emailvalid", 4);
                if (null != var2) {
                  EmailFormatValidator.field_l = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("create_account_success", param0 ^ 26704);
                if (null != var2) {
                  lk.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("invalid_name", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("cannot_add_yourself", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unable_to_add_friend", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unable_to_add_ignore", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unable_to_delete_friend", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unable_to_delete_ignore", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("friendlistfull", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("friendlistdupe", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("friendnotfound", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("ignorelistfull", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("ignorelistdupe", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("ignorenotfound", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("removeignorefirst", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("removefriendfirst", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("enterfriend_add", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("enterfriend_del", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("enterignore_add", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("enterignore_del", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("text_removed_from_game", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("text_lobby_pleaselogin_free", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("opengl", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("sse", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("purejava", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("waitingfor_graphics", 4);
                if (null != var2) {
                  IsaacRandom.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("waitingfor_models", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("waitingfor_fonts", 4);
                if (null != var2) {
                  ri.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("waitingfor_soundeffects", param0 - 26704);
                if (null != var2) {
                  rd.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("waitingfor_music", 4);
                if (null != var2) {
                  je.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("waitingfor_instruments", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("waitingfor_levels", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("waitingfor_extradata", 4);
                if (null != var2) {
                  bg.field_t = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("waitingfor_languages", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("waitingfor_textures", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("waitingfor_animations", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("loading_graphics", 4);
                if (var2 != null) {
                  vb.field_i = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("loading_models", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("loading_fonts", 4);
                if (null != var2) {
                  ValidatedTextField.field_bb = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("loading_soundeffects", 4);
                if (null != var2) {
                  l.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("loading_music", param0 ^ 26704);
                if (var2 != null) {
                  DropTargetWidgetContainer.field_L = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("loading_instruments", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("loading_levels", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("loading_extradata", 4);
                if (var2 != null) {
                  TextHotspotBounds.field_j = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("loading_languages", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("loading_textures", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("loading_animations", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unpacking_graphics", param0 ^ 26704);
                if (null != var2) {
                  RichTextWidget.field_N = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unpacking_models", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unpacking_soundeffects", param0 - 26704);
                if (var2 != null) {
                  SocketConnector.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unpacking_music", 4);
                if (null != var2) {
                  AccountRegistrationPanel.field_E = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unpacking_levels", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unpacking_languages", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unpacking_animations", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unpacking_toolkit", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("instructions", 4);
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_q = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("tutorial", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("playtutorial", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("sound_colon", 4);
                if (var2 != null) {
                  vb.field_f = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("music_colon", 4);
                if (null != var2) {
                  gd.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("fullscreen", 4);
                if (null != var2) {
                  og.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("screensize", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("highscores", 4);
                if (var2 != null) {
                  ti.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rankings", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("achievements", 4);
                if (null != var2) {
                  k.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("achievementsthisgame", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("achievementsthissession", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("watchintroduction", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("quit", param0 - 26704);
                if (null != var2) {
                  vh.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("login_createaccount", 4);
                if (null != var2) {
                  StripedProgressWidget.field_L = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("tohighscores", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("returntomainmenu", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("returntopausemenu", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("returntooptionsmenu_notpaused", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mainmenu", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("pausemenu", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("optionsmenu_notpaused", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("menu", param0 - 26704);
                if (var2 != null) {
                  h.field_f = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("selectlevel", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("nextlevel", param0 ^ 26704);
                if (var2 != null) {
                  UiWidget.field_s = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("startgame", param0 ^ 26704);
                if (var2 != null) {
                  FullscreenNoticeType.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("newgame", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("resumegame", 4);
                if (null != var2) {
                  ProgressDialog.field_T = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("resumetutorial", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("skip", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("skiptutorial", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("skipending", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("restartlevel", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("endtest", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("endgame", 4);
                if (null != var2) {
                  RegistrationAgreementPane.field_F = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("endtutorial", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("ok", 4);
                if (var2 != null) {
                  MidiPcmStream.field_x = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("on", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("off", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("previous", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("prev", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("next", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("graphics_colon", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("hotseatmultiplayer", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("entermultiplayerlobby", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("singleplayergame", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("returntogame", 4);
                if (null != var2) {
                  ModalDialog.field_F = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("endgameresign", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("offerdraw", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                var2 = vd.a("canceldraw", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("acceptdraw", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("resign", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("returntolobby", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("cont", param0 - 26704);
                if (null != var2) {
                  dd.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("continue_spectating", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("messages", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("graphics_fastest", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("graphics_medium", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("graphics_best", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("graphics_directx", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("graphics_opengl", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("graphics_java", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("graphics_quality_high", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("graphics_quality_low", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("graphics_mode", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("graphics_quality", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mode", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("quality", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("keys", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("objective", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("currentobjective", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("pressescforpausemenu", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("pressescforpausemenuortoskiptutorial", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("pressescforoptionsmenu_doesntpause", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("pressescforoptionsmenu_doesntpause_short", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("powerups", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("latestlevel_suffix", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unreachedlevel_name", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unreachedlevel_cannotplayreason", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unreachedlevel_cannotplayreason_shorter", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unreachedworld_cannotplayreason", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("memberslevel_name", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("memberslevel_cannotplayreason", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("membersworld_cannotplayreason", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unreachedlevel_createtip", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unreachedlevel_createtip_line1", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unreachedlevel_createtip_line2", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("unreachedlevel_logintip", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("memberslevel_logintip", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("displayname_none", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("levelxofy1", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("levelxofy2", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("levelxofy", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("ingame_level", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mouseoveranicon", 4);
                if (var2 != null) {
                  GzipDecompressor.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("notyetachieved", 4);
                if (null != var2) {
                  MouseWheelInput.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("achieved", 4);
                if (var2 != null) {
                  hc.field_f = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("orbpoints", 4);
                if (var2 != null) {
                  ff.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("orbcoins", 4);
                if (null != var2) {
                  cf.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("orbpoints_colon", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("orbcoins_colon", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("achieved_colon_description", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("secretachievement", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("no_highscores", param0 ^ 26704);
                if (var2 != null) {
                  og.field_k = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("hs_name", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("hs_level", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("hs_fromlevel", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("hs_tolevel", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("hs_score", 4);
                if (var2 != null) {
                  MidiPcmStream.field_K = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("hs_end", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("ingame_score", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("score_colon", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_leavegame", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_offerrematch", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_offerrematch_unrated", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_acceptrematch", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_acceptrematch_unrated", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_cancelrematch", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_cancelrematch_unrated", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_rematchnewgame", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_rematchnewgame_unrated", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_x_wantstodraw", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_x_offersrematch", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_x_offersrematch_unrated", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_youofferrematch", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_youofferrematch_unrated", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_youofferdraw", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_youresigned", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_youresigned_rematch", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_x_hasresignedandleft", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_x_hasresigned_rematch", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_x_hasresigned", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_x_hasleft", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_x_haswon", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_youhavewon", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_gamedrawn", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_timeremaining", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_x_turn", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_yourturn", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("gameover", 4);
                if (null != var2) {
                  rg.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_hidechat", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_showchat_nounread", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_showchat_unread1", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mp_showchat_unread2", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("click_to_quickchat", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("autorespond", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("quickchat_help", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("quickchat_help_title", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("quickchat_shortcut_help,0", 4);
                if (var2 != null) {
                  ProgressMessageDialog.field_mb[0] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("quickchat_shortcut_help,1", param0 - 26704);
                if (null != var2) {
                  ProgressMessageDialog.field_mb[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("quickchat_shortcut_help,2", 4);
                if (null != var2) {
                  ProgressMessageDialog.field_mb[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("quickchat_shortcut_help,3", 4);
                if (var2 != null) {
                  ProgressMessageDialog.field_mb[3] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("quickchat_shortcut_help,4", 4);
                if (var2 != null) {
                  ProgressMessageDialog.field_mb[4] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("quickchat_shortcut_help,5", 4);
                if (null != var2) {
                  ProgressMessageDialog.field_mb[5] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("quickchat_shortcut_keys,0", param0 - 26704);
                if (var2 != null) {
                  kb.field_a[0] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("quickchat_shortcut_keys,1", 4);
                if (null != var2) {
                  kb.field_a[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("quickchat_shortcut_keys,2", 4);
                if (var2 != null) {
                  kb.field_a[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("quickchat_shortcut_keys,3", 4);
                if (var2 != null) {
                  kb.field_a[3] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("quickchat_shortcut_keys,4", 4);
                if (null != var2) {
                  kb.field_a[4] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("quickchat_shortcut_keys,5", 4);
                if (null != var2) {
                  kb.field_a[5] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("keychar_the_character_under_questionmark", param0 ^ 26704);
                if (var2 != null) {
                  SpriteState.decodeCp1252Byte(var2[0], false);
                }
                var2 = vd.a("rating_noratings", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rating_rating", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rating_played", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rating_won", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rating_lost", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rating_drawn", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("benefits_fullscreen", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("benefits_noadverts", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("benefits_price", param0 - 26704);
                if (null != var2) {
                  tk.field_q = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("members_expansion_benefits,0", 4);
                if (null != var2) {
                  aj.field_s[0] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("members_expansion_benefits,1", 4);
                if (null != var2) {
                  aj.field_s[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("members_expansion_benefits,2", 4);
                if (var2 != null) {
                  aj.field_s[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("members_expansion_price_top", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("members_expansion_price_bottom", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("reconnect_lost_seq,0", param0 - 26704);
                if (var2 != null) {
                  AccountRegistrationPanel.field_H[0] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("reconnect_lost_seq,1", 4);
                if (null != var2) {
                  AccountRegistrationPanel.field_H[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("reconnect_lost_seq,2", 4);
                if (null != var2) {
                  AccountRegistrationPanel.field_H[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("reconnect_lost_seq,3", param0 - 26704);
                if (var2 != null) {
                  AccountRegistrationPanel.field_H[3] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("reconnect_lost", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("reconnect_restored", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("reconnect_please_check", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("reconnect_wait", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("reconnect_retry", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("reconnect_resume", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("reconnect_or", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("reconnect_exitfs", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("reconnect_exitfs_quit", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("reconnect_quit", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("reconnect_check_fs", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("reconnect_check_nonfs", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("fs_accept_beforeaccept", 4);
                if (var2 != null) {
                  SingleChildWidgetContainer.field_D = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("fs_button_accept", 4);
                if (var2 != null) {
                  cj.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("fs_accept_afteraccept", param0 ^ 26704);
                if (null != var2) {
                  ArchiveIndex.field_n = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("fs_button_cancel", 4);
                if (null != var2) {
                  ProxySocketConnector.field_j = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("fs_accept_aftercancel", 4);
                if (null != var2) {
                  CachedArchiveSource.field_r = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("fs_accept_countdown_sing", 4);
                if (var2 != null) {
                  AccountRequestState.field_f = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("fs_accept_countdown_pl", 4);
                if (var2 != null) {
                  ff.field_f = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("fs_nonmember", 4);
                if (var2 != null) {
                  ff.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("fs_button_close", 4);
                if (null != var2) {
                  TextLineMetrics.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("fs_button_members", 4);
                if (var2 != null) {
                  RadialSelectorWidget.field_J = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("fs_unavailable", 4);
                if (null != var2) {
                  tg.field_K = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("fs_unavailable_try_signed_applet", 4);
                if (null != var2) {
                  NetworkArchiveRequest.field_x = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("fs_focus", 4);
                if (var2 != null) {
                  ak.field_c = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("fs_focus_or_resolution", 4);
                if (null != var2) {
                  IntrusiveDeque.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("fs_timeout", 4);
                if (var2 != null) {
                  vh.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("fs_button_tryagain", 4);
                if (var2 != null) {
                  fg.field_c = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("graphics_ui_fs_countdown", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mb_caption_title", 4);
                if (null != var2) {
                  EmailFormatValidator.field_p = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mb_including_gamename", 4);
                if (var2 != null) {
                  wb.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mb_full_access_1", 4);
                if (null != var2) {
                  og.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mb_full_access_2", 4);
                if (var2 != null) {
                  b.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mb_achievement_count_1", param0 ^ 26704);
                if (var2 != null) {
                  l.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mb_achievement_count_2", param0 ^ 26704);
                if (var2 != null) {
                  BufferedCacheFile.field_l = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mb_exclusive_1", 4);
                if (var2 != null) {
                  TextLineMetrics.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mb_exclusive_2", param0 - 26704);
                if (null != var2) {
                  WidgetContainer.field_A = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("me_extra_benefits", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("hs_friend_tip", 4);
                if (var2 != null) {
                  BufferedSocket.field_o = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("hs_friend_tip_multi", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("hs_mode_name,0", 4);
                if (var2 != null) {
                  ContentTransitionDialog.field_X[0] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("hs_mode_name,1", 4);
                if (null != var2) {
                  ContentTransitionDialog.field_X[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("hs_mode_name,2", param0 ^ 26704);
                if (null != var2) {
                  ContentTransitionDialog.field_X[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rating_mode_name,0", param0 ^ 26704);
                if (var2 != null) {
                  ti.field_g[0] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rating_mode_name,1", 4);
                if (var2 != null) {
                  ti.field_g[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rating_mode_long_name,0", 4);
                if (null != var2) {
                  ak.field_d[0] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("rating_mode_long_name,1", 4);
                if (var2 != null) {
                  ak.field_d[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("graphics_config_fixed_size", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("graphics_config_resizable", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("graphics_config_fullscreen", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("graphics_config_done", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("graphics_config_apply", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("graphics_config_title", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("graphics_config_instruction", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("graphics_config_need_memory", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("pleasewait_dotdotdot", 4);
                if (var2 != null) {
                  qf.field_g = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("serviceunavailable", 4);
                if (null != var2) {
                  lk.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("createtouse", 4);
                if (null != var2) {
                  MidiPcmStream.field_n = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("achievementsoffline", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("warning", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("DEFAULT_PLAYER_NAME", 4);
                if (var2 != null) {
                  je.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin1", param0 - 26704);
                if (null != var2) {
                  ba.field_r = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin2,1", 4);
                if (null != var2) {
                  BufferedSocket.field_c[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin2,2", 4);
                if (null != var2) {
                  BufferedSocket.field_c[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin2,3", 4);
                if (var2 != null) {
                  BufferedSocket.field_c[3] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin2,4", param0 ^ 26704);
                if (null != var2) {
                  BufferedSocket.field_c[4] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin2,5", 4);
                if (null != var2) {
                  BufferedSocket.field_c[5] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin2,6", 4);
                if (null != var2) {
                  BufferedSocket.field_c[6] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin2,7", 4);
                if (var2 != null) {
                  BufferedSocket.field_c[7] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin3,1", 4);
                if (null != var2) {
                  NameSuggestionsPanel.field_M[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin3,2", 4);
                if (null != var2) {
                  NameSuggestionsPanel.field_M[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin3,3", 4);
                if (null != var2) {
                  NameSuggestionsPanel.field_M[3] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin3,4", 4);
                if (var2 != null) {
                  NameSuggestionsPanel.field_M[4] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin3,5", 4);
                if (null != var2) {
                  NameSuggestionsPanel.field_M[5] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin3,6", 4);
                if (var2 != null) {
                  NameSuggestionsPanel.field_M[6] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin3,7", 4);
                if (var2 != null) {
                  NameSuggestionsPanel.field_M[7] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("discard", 4);
                if (null != var2) {
                  ff.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin4,1", 4);
                if (var2 != null) {
                  dd.field_d[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin4,2", param0 ^ 26704);
                if (var2 != null) {
                  dd.field_d[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin4,3", 4);
                if (var2 != null) {
                  dd.field_d[3] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin4,4", 4);
                if (var2 != null) {
                  dd.field_d[4] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin4,5", 4);
                if (var2 != null) {
                  dd.field_d[5] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin4,6", 4);
                if (null != var2) {
                  dd.field_d[6] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin4,7", 4);
                if (null != var2) {
                  dd.field_d[7] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin_notloggedin", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin_alternate,1", 4);
                if (var2 != null) {
                  ta.field_c[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin_alternate,2", 4);
                if (var2 != null) {
                  ta.field_c[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin_alternate,3", 4);
                if (null != var2) {
                  ta.field_c[3] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin_alternate,4", 4);
                if (var2 != null) {
                  ta.field_c[4] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin_alternate,5", param0 - 26704);
                if (var2 != null) {
                  ta.field_c[5] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin_alternate,6", 4);
                if (null != var2) {
                  ta.field_c[6] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("mustlogin_alternate,7", 4);
                if (null != var2) {
                  ta.field_c[7] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("subscription_cost_monthly,0", 4);
                if (var2 != null) {
                  eb.field_d[0] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("subscription_cost_monthly,1", 4);
                if (null != var2) {
                  eb.field_d[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("subscription_cost_monthly,2", 4);
                if (null != var2) {
                  eb.field_d[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("subscription_cost_monthly,3", 4);
                if (null != var2) {
                  eb.field_d[3] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("subscription_cost_monthly,4", 4);
                if (null != var2) {
                  eb.field_d[4] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("subscription_cost_monthly,5", 4);
                if (var2 != null) {
                  eb.field_d[5] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("subscription_cost_monthly,6", param0 - 26704);
                if (null != var2) {
                  eb.field_d[6] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("subscription_cost_monthly,7", 4);
                if (var2 != null) {
                  eb.field_d[7] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("subscription_cost_monthly,8", 4);
                if (null != var2) {
                  eb.field_d[8] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("subscription_cost_monthly,9", param0 ^ 26704);
                if (var2 != null) {
                  eb.field_d[9] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("subscription_cost_monthly,10", 4);
                if (null != var2) {
                  eb.field_d[10] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("subscription_cost_monthly,11", 4);
                if (null != var2) {
                  eb.field_d[11] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("subscription_cost_monthly,12", param0 ^ 26704);
                if (null != var2) {
                  eb.field_d[12] = Archive.decodeCp1252(true, var2);
                }
                var2 = vd.a("sentence_separator", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                SoundCache.field_e = null;
            }
            void run() {
                var3 = SolKnight.field_L ? 1 : 0;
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
                  stackIn_2614_0 = (RuntimeException) (var2_ref);
                  stackIn_2614_1 = new StringBuilder().append("lj.G(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_2615_2 = "null";
                  } else {
                    stackIn_2615_2 = "{...}";
                  }
                  throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_2614_0), ((StringBuilder) (Object) stackIn_2614_1).append(stackIn_2615_2).append(')').toString());
                }
                if (var3 != 0) {
                  stackIn_2623_0 = (!GameApplet.field_l);
                  GameApplet.field_l = stackIn_2623_0;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    final static void e(boolean param0) {
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = SolKnight.field_L ? 1 : 0;
        try {
          if (!DefaultTextWidgetRenderer.b(-3)) {
            if (null != dj.field_k &&
              dj.field_k.field_a) {
              ProxySocketConnector.d(14995);
              EditableTextField.field_J.showDialog(new FullscreenStatusDialog(EditableTextField.field_J, ArchiveSourceManager.field_i), 100);
            }
            return;
          }
          if (param0) {
            field_D = (int[]) null;
          }
          EditableTextField.field_J.processPointerInput(-1, MusicPatchEnvelope.field_a, true, NameSuggestionsPanel.field_N);
          EditableTextField.field_J.advanceDialogs(param0);
          while (DelegatingCanvas.a((byte) -56)) {
            EditableTextField.field_J.processKeyInput(MatchingFieldValidator.field_n, ta.field_d, (byte) -108);
            if (var2 != 0) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var1), "lj.K(" + param0 + ')');
        }
    }

    public static void a(byte param0) {
        try {
          field_D = null;
          if (param0 >= -77) {
            field_G = -117L;
          }
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "lj.E(" + param0 + ')');
        }
    }

    final static void a(int param0, byte param1, BitmapFont param2, BitmapFont param3) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          SingleChildWidgetContainer.field_A = param0;
          kb.field_f = param3;
          LabeledWidgetContainer.field_H = param2;
          ProxySocketConnector.a(SoftwareRasterizer.field_a / 2, SoftwareRasterizer.field_d / 2, -120);
          FrameTimer.a(param3.field_s + param3.field_m, param3.field_m, (byte) 81, param2.field_s + param2.field_m, param2.field_m);
          if (param1 < 124) {
            DialogMessagePane.a(40, (byte) -107, (BitmapFont) null, (BitmapFont) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("lj.F(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    public final void onWidgetActivated(int param0, int param1, int param2, InteractiveWidget param3, boolean param4) {
        RuntimeException runtimeException = null;
        int var6_int = 0;
        int var7 = 0;
        int var8 = 0;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = SolKnight.field_L ? 1 : 0;
        try {
          var6_int = 0;
          scanLoop1: while (true) {
            if (this.field_K > var6_int) {
              if (var8 != 0) {
                return;
              }
              if (this.field_E[var6_int] == param3 ||
                var8 != 0) {
                var7 = this.field_L[var6_int];
                if (var7 == -1) {
                  this.field_H.closeDialog(param4);
                  break scanLoop1;
                }
                h.a(this.field_L[var6_int], true);
                break scanLoop1;
              }
              var6_int++;
              continue;
            }
            break;
          }
          if (!param4) {
            field_D = (int[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_27_0 = runtimeException;
          stackIn_27_1 = new StringBuilder().append("lj.I(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param4).append(')').toString());
        }
    }

    final void addActionButton(int param0, String param1, int param2) {
        RuntimeException runtimeException = null;
        int var4_int = 0;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = this.field_K;
          this.growActions(param2 + var4_int, param2 - 1);
          this.field_E[var4_int] = this.addListenerButton(param2 - 1, param1, (WidgetEventListener) (this));
          this.field_L[var4_int] = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("lj.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void growActions(int param0, int param1) {
        RuntimeException runtimeException = null;
        InteractiveWidget[] var3 = null;
        int[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        RuntimeException decompiledCaughtException = null;
        var6 = SolKnight.field_L ? 1 : 0;
        try {
          if (this.field_K >= param0) {
            return;
          }
          var3 = new InteractiveWidget[param0];
          var4 = new int[param0];
          var5 = param1;
          while (this.field_K > var5) {
            var3[var5] = this.field_E[var5];
            var4[var5] = this.field_L[var5];
            var5++;
            if (var6 != 0) {
              return;
            }
          }
          this.field_K = param0;
          this.field_L = var4;
          this.field_E = var3;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "lj.B(" + param0 + ',' + param1 + ')');
        }
    }

    static {
        field_G = 0L;
        field_D = new int[4];
    }
}
