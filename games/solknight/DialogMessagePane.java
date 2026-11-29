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

    final static boolean readBooleanByte(PacketBuffer param0, int param1) {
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
          var4.field_w = (WidgetRenderer) ((Object) new ButtonFrameRenderer());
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
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("loginm3", param0 ^ 26704);
                if (null != var2) {
                  UsernameLoginCredentials.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("loginm2", 4);
                if (null != var2) {
                  AgeValidator.field_j = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("loginm1", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("idlemessage20min", param0 ^ 26704);
                if (var2 != null) {
                  MatchingFieldValidator.field_k = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("error_js5crc", 4);
                if (var2 != null) {
                  PendingAchievementSubmission.field_m = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("error_js5io", param0 - 26704);
                if (null != var2) {
                  MatchingFieldValidator.field_m = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("error_js5connect_full", 4);
                if (null != var2) {
                  RegistrationAndArchiveErrorText.field_c = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("error_js5connect", 4);
                if (null != var2) {
                  DisplayNameAndConnectionText.field_c = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("login_gameupdated", 4);
                if (null != var2) {
                  SecondaryNodeDequeIterator.field_c = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_unable", 4);
                if (var2 != null) {
                  WhirlpoolHasher.field_j = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_ineligible", param0 - 26704);
                if (null != var2) {
                  AccountValidationResult.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("usernameprompt", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("passwordprompt", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("andagainprompt", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("ticketing_read", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("ticketing_ignore", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("ticketing_oneunread", 4);
                if (null != var2) {
                  SpriteBackedWidgetStyle.field_m = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("ticketing_xunread", 4);
                if (null != var2) {
                  MenuTextAndArchiveResponseState.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("ticketing_gotowebsite", param0 ^ 26704);
                if (null != var2) {
                  RasterBuffer.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("ticketing_waitingformessages", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_chat_on", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_chat_friends", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_chat_off", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_chat_lobby", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_chat_public", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_chat_ignore", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_chat_tips", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_chat_game", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_chat_private", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_x_entered_game", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_x_joined_your_game", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_x_entered_other_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_x_left_lobby", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_x_lost_con", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_x_cannot_join_full", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_x_cannot_join_inprogress", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_x_declined_invite", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_x_withdrew_request", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_x_removed", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_x_dropped_out", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_entered_other_game", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_game_is_full", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_game_has_started", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_you_declined_invite", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_invite_withdrawn", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_request_declined", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_request_withdrawn", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_all_players_have_left", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_lobby_name", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_lobby_rating", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_lobby_friend_add", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_lobby_friend_rm", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_lobby_name_add", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_lobby_name_rm", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_lobby_location", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_gamelist_all_games", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_gamelist_status", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_gamelist_owner", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_gamelist_players", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_gamelist_avg_rating", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_gamelist_options", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_gamelist_elapsed_time", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_play_rated", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_create_unrated", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_options", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_options_whocanjoin", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_options_players", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_options_dontmind", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_options_allow_spectate", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_options_ratedgametype", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("yes", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("no", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_invite_players", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("close", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("add_x_to_friends", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("add_x_to_ignore", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rm_x_from_friends", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rm_x_from_ignore", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("send_pm_to_x", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("send_qc_to_x", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("send_pm", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("invite_accept_xs_game", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("invite_decline_xs_game", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("join_xs_game", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("join_request_xs_game", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("join_withdraw_request_xs_game", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_gameopt_kick_x_from_this_game", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_gameopt_withdraw_invite_to_x", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_gameopt_accept_x_into_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_gameopt_reject_x_from_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_gameopt_invite_x_to_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("report_x_for_abuse", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unable_to_send_message_password_a", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unable_to_send_message_password_b", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_chat_lobby_show_all", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_chat_lobby_friends_only", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_chat_lobby_friends", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_chat_lobby_hide", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_chat_game_show_all", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_chat_game_friends_only", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_chat_game_friends", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_chat_game_hide", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_chat_pm_show_all", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_chat_pm_friends_only", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_chat_pm_friends", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mu_chat_invisible_and_silent_mode", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("you_have_been_removed_from_xs_game", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("your_rating_is_x", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("you_are_on_x_server", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rated_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unrated_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rated_game_tips", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("searching_for_opponent_singular", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("searching_for_opponents_plural", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("find_opponent_singular", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("find_opponents_plural", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rated_game_tips_setup_singular", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rated_game_tips_setup_plural", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("waiting_to_start_hint", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("your_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("game_full", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("join_requests_one", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("join_requests_many", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("xs_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("waiting_for_x_to_start_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("game_options_changed", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("players_x_of_y", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("message_lobby", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("quickchat_lobby", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("message_game", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("message_team", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("quickchat_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("kick", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("inviting_x", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("x_wants_to_join", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("accept", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("reject", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("invite", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("status_concluded", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("status_spectate", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("status_playing", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("status_join", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("status_private", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("status_full", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("players_in_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("you_are_invited_to_xs_game", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("asking_to_join_xs_game", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("who_can_join", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("you_can_join", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("you_can_ask_to_join", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("you_cannot_join_in_progress", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("you_can_spectate", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("you_can_not_spectate", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("spectate_xs_game", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("hide_players_in_xs_game", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("show_players_in_xs_game", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("connecting_to_friend_server_twoline", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("loading", param0 - 26704);
                if (null != var2) {
                  AlphaWidgetContainer.field_J = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("offline", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("multiconst_invite_only", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("multiconst_clan", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("multiconst_friends", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("multiconst_similar_rating", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("multiconst_open", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("no_options_available", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("reportabuse", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("presstabtochat", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("pressf10toquickchat", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("dob_chatdisabled", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("dob_enterforchat", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("tab_hidechattemporarily", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("esc_cancelprivatemessage", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("esc_cancelthisline", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("privatequickchat_from_x", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("privatequickchat_to_x", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("privatechat_blankarea_explanation", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("publicchat_unavailable_ratedgame", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("privatechat_friend_offline", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("privatechat_friend_notlisted", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("chatviewscrolledup", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("thisisrunescapeclan", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("thisisrunescapeclan_notowner", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("runescapeclan", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rated_membersonly", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_membersonly", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_1moreratedgame", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_moreratedgames", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_needrating", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_unratedonly", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_notunlocked", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_cannotbecombined1", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_cannotbecombined2", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_playernotmember", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_younotmember", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_playerneedsrating", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_youneedrating", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_playerneedsratedgames", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_youneedratedgames", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_playerneeds1ratedgame", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_youneed1ratedgame", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_playerhasntunlocked", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_youhaventunlocked", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_trychanging1", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_trychanging2", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_needchanging1", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_needchanging2", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_mightchange", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_playersdontqualify", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_playersdontqualify_selectgametab", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_unselectedoptions", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_pleaseselectoption1", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_pleaseselectoption2", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_badnumplayers", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_inviteplayers_or_trychanging1", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_inviteplayers_or_trychanging2", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_novalidcombos", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameopt_pleasetrychanging", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("ra_title", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("ra_mutethisplayer", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("ra_suggestmute", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("ra_intro", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("ra_intro_no_name", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("ra_explanation", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rule_pillar_0", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rule_0_0", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rule_0_1", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rule_0_2", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rule_0_3", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rule_0_4", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rule_0_5", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rule_pillar_1", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rule_1_0", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rule_1_1", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rule_1_2", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rule_1_3", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rule_1_4", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rule_pillar_2", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rule_2_0", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rule_2_1", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rule_2_2", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("createafreeaccount", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("cancel", param0 - 26704);
                if (var2 != null) {
                  FullscreenStatusDialog.field_X = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("pleaselogintoplay", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("pleaselogin", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("pleaselogin_member", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("invaliduserorpass", 4);
                if (var2 != null) {
                  AccountAndGameInputState.field_h = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("pleasetryagain", 4);
                if (null != var2) {
                  ValidationStatusIcon.field_L = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("pleasereenterpass", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("playfreeversion", 4);
                if (null != var2) {
                  MidiPcmStream.field_l = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("reloadgame", 4);
                if (var2 != null) {
                  AgeValidator.field_k = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("toserverlist", 4);
                if (null != var2) {
                  IntrusiveNodeHashTable.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("tocustomersupport", param0 ^ 26704);
                if (null != var2) {
                  SecondaryNodeDeque.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("changedisplayname", 4);
                if (var2 != null) {
                  ButtonFrameRenderer.field_r = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("returntohomepage", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("justplay", param0 - 26704);
                if (null != var2) {
                  ArchiveDiskAndBenefitsResources.field_c = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("justplay_excl", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("login", 4);
                if (null != var2) {
                  DisplayNameSelectionPanel.field_H = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("goback", 4);
                if (null != var2) {
                  MidiPcmStream.field_F = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("otheroptions", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("proceed", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("connectingtoserver", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("pleasewait", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("logging_in", 4);
                if (var2 != null) {
                  NetworkGameClient.field_p = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("reconnect", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("backtoerror", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("pleasecheckinternet", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("attemptingtoreconnect", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("connectionlost_reconnecting", 4);
                if (null != var2) {
                  ReconnectAndVictoryState.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("connectionlost_withreason", 4);
                if (null != var2) {
                  ConnectionLostAndAchievementResources.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("passwordverificationrequired", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("invalidpass", 4);
                if (null != var2) {
                  CrossfadingMidiPcmStream.field_x = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("retry", 4);
                if (var2 != null) {
                  IntrusiveNode.field_c = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("back", 4);
                if (var2 != null) {
                  AccountControlsAndOrbCoinResources.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("exitfullscreenmode", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("quittowebsite", 4);
                if (null != var2) {
                  IndexedSpriteState.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("connectionrestored", 4);
                if (var2 != null) {
                  EmailValidationError.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("warning_ifyouquit", 4);
                if (null != var2) {
                  BufferedCacheFile.field_j = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("warning_ifyouquitorleavepage", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("resubscribe_withoutlosing_fs", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("resubscribe_withoutlosing", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("customersupport_withoutlosing_fs", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("customersupport_withoutlosing", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("js5help_withoutlosing_fs", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("js5help_withoutlosing", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("checkinternet_withoutlosing_fs", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("checkinternet_withoutlosing", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_intro", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_sameaccounttip_unnamed", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("dateofbirthprompt", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("fetchingcountrylist", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("countryprompt", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("countrylisterror", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("theonlypersonalquestions", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_submittingdata", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("check", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_pleasechooseausername", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_usernameblurb", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("checkingavailability", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("checking", 4);
                if (null != var2) {
                  MusicPatchEnvelope.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_namealreadytaken", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_sameaccounttip_named", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_nosuggestions", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_alternativelygoback", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_available", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_willnowshowtermsandconditions", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("fetchingterms", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("termserror", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_iagree", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_idisagree", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_pleasescrolldowntoaccept", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_linkaddress", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("openinpopupwindow", param0 ^ 26704);
                if (null != var2) {
                  FrameTimingAndPopupResources.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create", param0 ^ 26704);
                if (null != var2) {
                  IntHashTable.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_pleasechooseapassword", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_passwordblurb", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_nevergivepassword", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("creatingyouraccount", 4);
                if (var2 != null) {
                  UiWidget.field_p = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_youmustaccept", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_passwordsdifferent", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_success", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("day", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("month", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("year", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("monthnames,0", 4);
                if (null != var2) {
                  FullscreenAndAccountMenuResources.field_h[0] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("monthnames,1", 4);
                if (null != var2) {
                  FullscreenAndAccountMenuResources.field_h[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("monthnames,2", param0 ^ 26704);
                if (null != var2) {
                  FullscreenAndAccountMenuResources.field_h[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("monthnames,3", 4);
                if (var2 != null) {
                  FullscreenAndAccountMenuResources.field_h[3] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("monthnames,4", 4);
                if (var2 != null) {
                  FullscreenAndAccountMenuResources.field_h[4] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("monthnames,5", 4);
                if (null != var2) {
                  FullscreenAndAccountMenuResources.field_h[5] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("monthnames,6", 4);
                if (var2 != null) {
                  FullscreenAndAccountMenuResources.field_h[6] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("monthnames,7", 4);
                if (null != var2) {
                  FullscreenAndAccountMenuResources.field_h[7] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("monthnames,8", 4);
                if (var2 != null) {
                  FullscreenAndAccountMenuResources.field_h[8] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("monthnames,9", param0 - 26704);
                if (null != var2) {
                  FullscreenAndAccountMenuResources.field_h[9] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("monthnames,10", param0 ^ 26704);
                if (null != var2) {
                  FullscreenAndAccountMenuResources.field_h[10] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("monthnames,11", param0 ^ 26704);
                if (var2 != null) {
                  FullscreenAndAccountMenuResources.field_h[11] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_welcome", 4);
                if (var2 != null) {
                  CrossfadingMidiPcmStream.field_z = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_u13_welcome", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_createanaccount", param0 - 26704);
                if (null != var2) {
                  DelegatingCanvas.field_g = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_username", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_displayname", param0 ^ 26704);
                if (null != var2) {
                  RegistrationAndArchiveErrorText.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_password", 4);
                if (var2 != null) {
                  ResizableModalDialog.field_O = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_password_confirm", 4);
                if (null != var2) {
                  ValidationStatusWidget.field_X = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_email", 4);
                if (var2 != null) {
                  MatchingFieldValidator.field_j = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_email_confirm", param0 ^ 26704);
                if (var2 != null) {
                  FrameTimer.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_age", 4);
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_u13_email", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_u13_email_confirm", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_dob", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                if (param0 != 26708) {
                  finished = true; return;
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_country", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_alternatives_header", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_alternatives_select", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_suggestions", 4);
                if (var2 != null) {
                  NameSuggestionAndLockedAchievementResources.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_more_suggestions", param0 - 26704);
                if (var2 != null) {
                  DialogLayoutAndTextState.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_select_alternative", param0 - 26704);
                if (null != var2) {
                  LevelResultsAndNameSuggestionResources.field_f = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_optin_news", param0 - 26704);
                if (var2 != null) {
                  PlayfieldAndMenuResources.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_agreeterms", param0 - 26704);
                if (null != var2) {
                  ByteStorage.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_u13terms", 4);
                if (var2 != null) {
                  AccountRegistrationPanel.field_F = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("login_username_email", 4);
                if (null != var2) {
                  AccountLinkButton.field_J = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("login_username", 4);
                if (null != var2) {
                  ModalDialog.field_H = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("login_email", 4);
                if (var2 != null) {
                  UiWidget.field_y = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("login_username_tooltip", 4);
                if (null != var2) {
                  QuickChatPhraseLoader.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("login_password_tooltip", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("login_login_tooltip", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("login_create_tooltip", param0 - 26704);
                if (var2 != null) {
                  OutgoingPacketAndAccountPromptState.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("login_justplay_tooltip", param0 - 26704);
                if (var2 != null) {
                  TextFieldValidator.field_g = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("login_back_tooltip", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("login_no_displayname", 4);
                if (null != var2) {
                  DisplayNameAndConnectionText.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_username_tooltip", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_username_hint", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_displayname_tooltip", 4);
                if (var2 != null) {
                  StatefulWidgetTheme.field_u = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_displayname_hint", 4);
                if (null != var2) {
                  RegistrationTextAndFrameState.field_k = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_password_tooltip", 4);
                if (null != var2) {
                  RichTextWidget.field_K = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_password_hint", 4);
                if (null != var2) {
                  RegistrationTextAndFrameState.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_password_confirm_tooltip", 4);
                if (null != var2) {
                  AsteroidSpritesAndRegistrationHints.field_k = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_email_tooltip", param0 ^ 26704);
                if (var2 != null) {
                  GameKeyHandler.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_email_confirm_tooltip", 4);
                if (var2 != null) {
                  InteractiveWidget.field_G = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_age_tooltip", param0 - 26704);
                if (null != var2) {
                  ImageProducerRasterBuffer.field_i = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_optin_news_tooltip", 4);
                if (null != var2) {
                  AsteroidSpritesAndRegistrationHints.field_h = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_u13_email_tooltip", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_u13_email_confirm_tooltip", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_dob_tooltip", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_country_tooltip", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_optin_tooltip", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_continue", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_username_unavailable", param0 - 26704);
                if (null != var2) {
                  EmailValidationError.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_username_available", 4);
                if (var2 != null) {
                  Bzip2State.field_o = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_alert_namelength", 4);
                if (null != var2) {
                  ByteStorage.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_alert_namechars", 4);
                if (null != var2) {
                  AccountAndGameInputState.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_alert_nameleadingspace", 4);
                if (null != var2) {
                  AccountFeedbackAndFrameHistory.field_f = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_alert_doublespace", param0 ^ 26704);
                if (var2 != null) {
                  MenuPainterAndWeaponResources.field_n = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_alert_passchars", 4);
                if (var2 != null) {
                  ClientProtocolPhaseAndLevelState.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_alert_passrepeated", 4);
                if (var2 != null) {
                  StarSpritesAndAccountText.field_P = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_alert_passlength", 4);
                if (var2 != null) {
                  AudioSetupAndPasswordText.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_alert_passcontainsname", 4);
                if (var2 != null) {
                  PendingAchievementNotice.field_m = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_alert_passcontainsemail", 4);
                if (var2 != null) {
                  SharedWidgetThemeAndValidationText.field_c = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_alert_passcontainsname_partial", 4);
                if (null != var2) {
                  DebouncedFieldValidator.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_alert_checkname", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_alert_invalidemail", param0 - 26704);
                if (var2 != null) {
                  LoginRetryAndKeyboardState.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_alert_email_unavailable", param0 ^ 26704);
                if (var2 != null) {
                  ArchiveSource.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_alert_invaliddate", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_alert_invalidage", param0 ^ 26704);
                if (null != var2) {
                  GameKeyHandler.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_alert_yearrange", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_alert_mismatch", 4);
                if (null != var2) {
                  IterableNodeHashTable.field_c = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_passwordvalid", 4);
                if (var2 != null) {
                  SecondaryNodeDeque.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_emailvalid", 4);
                if (null != var2) {
                  EmailFormatValidator.field_l = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("create_account_success", param0 ^ 26704);
                if (null != var2) {
                  ResultsAndAccountStatusState.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("invalid_name", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("cannot_add_yourself", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unable_to_add_friend", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unable_to_add_ignore", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unable_to_delete_friend", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unable_to_delete_ignore", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("friendlistfull", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("friendlistdupe", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("friendnotfound", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("ignorelistfull", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("ignorelistdupe", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("ignorenotfound", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("removeignorefirst", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("removefriendfirst", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("enterfriend_add", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("enterfriend_del", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("enterignore_add", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("enterignore_del", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("text_removed_from_game", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("text_lobby_pleaselogin_free", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("opengl", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("sse", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("purejava", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("waitingfor_graphics", 4);
                if (null != var2) {
                  IsaacRandom.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("waitingfor_models", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("waitingfor_fonts", 4);
                if (null != var2) {
                  MenuPainterAndFontLoadingState.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("waitingfor_soundeffects", param0 - 26704);
                if (null != var2) {
                  RegistrationAndSoundStatusText.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("waitingfor_music", 4);
                if (null != var2) {
                  ClientClockAndMusicLoadingText.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("waitingfor_instruments", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("waitingfor_levels", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("waitingfor_extradata", 4);
                if (null != var2) {
                  LoginFieldRenderer.field_t = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("waitingfor_languages", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("waitingfor_textures", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("waitingfor_animations", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("loading_graphics", 4);
                if (var2 != null) {
                  AlternateUsernameLoginCredentials.field_i = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("loading_models", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("loading_fonts", 4);
                if (null != var2) {
                  ValidatedTextField.field_bb = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("loading_soundeffects", 4);
                if (null != var2) {
                  SoundLoadingAndRankingState.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("loading_music", param0 ^ 26704);
                if (var2 != null) {
                  DropTargetWidgetContainer.field_L = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("loading_instruments", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("loading_levels", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("loading_extradata", 4);
                if (var2 != null) {
                  TextHotspotBounds.field_j = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("loading_languages", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("loading_textures", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("loading_animations", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unpacking_graphics", param0 ^ 26704);
                if (null != var2) {
                  RichTextWidget.field_N = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unpacking_models", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unpacking_soundeffects", param0 - 26704);
                if (var2 != null) {
                  SocketConnector.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unpacking_music", 4);
                if (null != var2) {
                  AccountRegistrationPanel.field_E = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unpacking_levels", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unpacking_languages", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unpacking_animations", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unpacking_toolkit", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("instructions", 4);
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_q = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("tutorial", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("playtutorial", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("sound_colon", 4);
                if (var2 != null) {
                  AlternateUsernameLoginCredentials.field_f = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("music_colon", 4);
                if (null != var2) {
                  WeaponAndMusicMenuLabels.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("fullscreen", 4);
                if (null != var2) {
                  FullscreenAndAccountMenuResources.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("screensize", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("highscores", 4);
                if (var2 != null) {
                  HighscoreMenuResources.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rankings", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("achievements", 4);
                if (null != var2) {
                  RegistrationAndAchievementState.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("achievementsthisgame", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("achievementsthissession", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("watchintroduction", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("quit", param0 - 26704);
                if (null != var2) {
                  FullscreenTimeoutAndFrameRate.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("login_createaccount", 4);
                if (null != var2) {
                  StripedProgressWidget.field_L = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("tohighscores", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("returntomainmenu", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("returntopausemenu", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("returntooptionsmenu_notpaused", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mainmenu", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("pausemenu", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("optionsmenu_notpaused", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("menu", param0 - 26704);
                if (var2 != null) {
                  PlayfieldAndMenuResources.field_f = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("selectlevel", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("nextlevel", param0 ^ 26704);
                if (var2 != null) {
                  UiWidget.field_s = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("startgame", param0 ^ 26704);
                if (var2 != null) {
                  FullscreenNoticeType.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("newgame", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("resumegame", 4);
                if (null != var2) {
                  ProgressDialog.field_T = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("resumetutorial", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("skip", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("skiptutorial", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("skipending", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("restartlevel", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("endtest", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("endgame", 4);
                if (null != var2) {
                  RegistrationAgreementPane.field_F = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("endtutorial", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("ok", 4);
                if (var2 != null) {
                  MidiPcmStream.field_x = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("on", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("off", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("previous", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("prev", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("next", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("graphics_colon", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("hotseatmultiplayer", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("entermultiplayerlobby", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("singleplayergame", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("returntogame", 4);
                if (null != var2) {
                  ModalDialog.field_F = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("endgameresign", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("offerdraw", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("canceldraw", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("acceptdraw", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("resign", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("returntolobby", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("cont", param0 - 26704);
                if (null != var2) {
                  DialogNoticeAndContinueResources.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("continue_spectating", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("messages", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("graphics_fastest", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("graphics_medium", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("graphics_best", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("graphics_directx", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("graphics_opengl", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("graphics_java", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("graphics_quality_high", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("graphics_quality_low", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("graphics_mode", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("graphics_quality", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mode", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("quality", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("keys", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("objective", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("currentobjective", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("pressescforpausemenu", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("pressescforpausemenuortoskiptutorial", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("pressescforoptionsmenu_doesntpause", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("pressescforoptionsmenu_doesntpause_short", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("powerups", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("latestlevel_suffix", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unreachedlevel_name", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unreachedlevel_cannotplayreason", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unreachedlevel_cannotplayreason_shorter", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unreachedworld_cannotplayreason", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("memberslevel_name", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("memberslevel_cannotplayreason", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("membersworld_cannotplayreason", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unreachedlevel_createtip", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unreachedlevel_createtip_line1", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unreachedlevel_createtip_line2", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("unreachedlevel_logintip", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("memberslevel_logintip", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("displayname_none", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("levelxofy1", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("levelxofy2", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("levelxofy", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("ingame_level", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mouseoveranicon", 4);
                if (var2 != null) {
                  GzipDecompressor.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("notyetachieved", 4);
                if (null != var2) {
                  MouseWheelInput.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("achieved", 4);
                if (var2 != null) {
                  MenuAndCacheResources.field_f = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("orbpoints", 4);
                if (var2 != null) {
                  FullscreenAndScoreMenuState.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("orbcoins", 4);
                if (null != var2) {
                  BitCountAndViewportState.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("orbpoints_colon", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("orbcoins_colon", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("achieved_colon_description", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("secretachievement", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("no_highscores", param0 ^ 26704);
                if (var2 != null) {
                  FullscreenAndAccountMenuResources.field_k = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("hs_name", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("hs_level", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("hs_fromlevel", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("hs_tolevel", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("hs_score", 4);
                if (var2 != null) {
                  MidiPcmStream.field_K = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("hs_end", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("ingame_score", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("score_colon", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_leavegame", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_offerrematch", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_offerrematch_unrated", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_acceptrematch", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_acceptrematch_unrated", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_cancelrematch", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_cancelrematch_unrated", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_rematchnewgame", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_rematchnewgame_unrated", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_x_wantstodraw", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_x_offersrematch", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_x_offersrematch_unrated", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_youofferrematch", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_youofferrematch_unrated", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_youofferdraw", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_youresigned", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_youresigned_rematch", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_x_hasresignedandleft", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_x_hasresigned_rematch", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_x_hasresigned", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_x_hasleft", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_x_haswon", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_youhavewon", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_gamedrawn", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_timeremaining", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_x_turn", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_yourturn", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("gameover", 4);
                if (null != var2) {
                  NameValidationAndGameOverResources.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_hidechat", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_showchat_nounread", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_showchat_unread1", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mp_showchat_unread2", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("click_to_quickchat", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("autorespond", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("quickchat_help", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("quickchat_help_title", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("quickchat_shortcut_help,0", 4);
                if (var2 != null) {
                  ProgressMessageDialog.field_mb[0] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("quickchat_shortcut_help,1", param0 - 26704);
                if (null != var2) {
                  ProgressMessageDialog.field_mb[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("quickchat_shortcut_help,2", 4);
                if (null != var2) {
                  ProgressMessageDialog.field_mb[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("quickchat_shortcut_help,3", 4);
                if (var2 != null) {
                  ProgressMessageDialog.field_mb[3] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("quickchat_shortcut_help,4", 4);
                if (var2 != null) {
                  ProgressMessageDialog.field_mb[4] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("quickchat_shortcut_help,5", 4);
                if (null != var2) {
                  ProgressMessageDialog.field_mb[5] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("quickchat_shortcut_keys,0", param0 - 26704);
                if (var2 != null) {
                  ClientProtocolPhaseAndLevelState.field_a[0] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("quickchat_shortcut_keys,1", 4);
                if (null != var2) {
                  ClientProtocolPhaseAndLevelState.field_a[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("quickchat_shortcut_keys,2", 4);
                if (var2 != null) {
                  ClientProtocolPhaseAndLevelState.field_a[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("quickchat_shortcut_keys,3", 4);
                if (var2 != null) {
                  ClientProtocolPhaseAndLevelState.field_a[3] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("quickchat_shortcut_keys,4", 4);
                if (null != var2) {
                  ClientProtocolPhaseAndLevelState.field_a[4] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("quickchat_shortcut_keys,5", 4);
                if (null != var2) {
                  ClientProtocolPhaseAndLevelState.field_a[5] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("keychar_the_character_under_questionmark", param0 ^ 26704);
                if (var2 != null) {
                  SpriteState.decodeCp1252Byte(var2[0], false);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rating_noratings", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rating_rating", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rating_played", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rating_won", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rating_lost", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rating_drawn", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("benefits_fullscreen", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("benefits_noadverts", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("benefits_price", param0 - 26704);
                if (null != var2) {
                  StrongCacheEntry.field_q = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("members_expansion_benefits,0", 4);
                if (null != var2) {
                  WidgetThemeDefinition.field_s[0] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("members_expansion_benefits,1", 4);
                if (null != var2) {
                  WidgetThemeDefinition.field_s[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("members_expansion_benefits,2", 4);
                if (var2 != null) {
                  WidgetThemeDefinition.field_s[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("members_expansion_price_top", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("members_expansion_price_bottom", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("reconnect_lost_seq,0", param0 - 26704);
                if (var2 != null) {
                  AccountRegistrationPanel.field_H[0] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("reconnect_lost_seq,1", 4);
                if (null != var2) {
                  AccountRegistrationPanel.field_H[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("reconnect_lost_seq,2", 4);
                if (null != var2) {
                  AccountRegistrationPanel.field_H[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("reconnect_lost_seq,3", param0 - 26704);
                if (var2 != null) {
                  AccountRegistrationPanel.field_H[3] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("reconnect_lost", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("reconnect_restored", param0 - 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("reconnect_please_check", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("reconnect_wait", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("reconnect_retry", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("reconnect_resume", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("reconnect_or", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("reconnect_exitfs", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("reconnect_exitfs_quit", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("reconnect_quit", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("reconnect_check_fs", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("reconnect_check_nonfs", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("fs_accept_beforeaccept", 4);
                if (var2 != null) {
                  SingleChildWidgetContainer.field_D = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("fs_button_accept", 4);
                if (var2 != null) {
                  AccountTimeoutAndPooledRecords.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("fs_accept_afteraccept", param0 ^ 26704);
                if (null != var2) {
                  ArchiveIndex.field_n = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("fs_button_cancel", 4);
                if (null != var2) {
                  ProxySocketConnector.field_j = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("fs_accept_aftercancel", 4);
                if (null != var2) {
                  CachedArchiveSource.field_r = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("fs_accept_countdown_sing", 4);
                if (var2 != null) {
                  AccountRequestState.field_f = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("fs_accept_countdown_pl", 4);
                if (var2 != null) {
                  FullscreenAndScoreMenuState.field_f = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("fs_nonmember", 4);
                if (var2 != null) {
                  FullscreenAndScoreMenuState.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("fs_button_close", 4);
                if (null != var2) {
                  TextLineMetrics.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("fs_button_members", 4);
                if (var2 != null) {
                  RadialSelectorWidget.field_J = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("fs_unavailable", 4);
                if (null != var2) {
                  ActionLinkButton.field_K = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("fs_unavailable_try_signed_applet", 4);
                if (null != var2) {
                  NetworkArchiveRequest.field_x = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("fs_focus", 4);
                if (var2 != null) {
                  FullscreenAndPlanetResources.field_c = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("fs_focus_or_resolution", 4);
                if (null != var2) {
                  IntrusiveDeque.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("fs_timeout", 4);
                if (var2 != null) {
                  FullscreenTimeoutAndFrameRate.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("fs_button_tryagain", 4);
                if (var2 != null) {
                  LoginRetryAndKeyboardState.field_c = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("graphics_ui_fs_countdown", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mb_caption_title", 4);
                if (null != var2) {
                  EmailFormatValidator.field_p = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mb_including_gamename", 4);
                if (var2 != null) {
                  LoginCredentialType.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mb_full_access_1", 4);
                if (null != var2) {
                  FullscreenAndAccountMenuResources.field_e = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mb_full_access_2", 4);
                if (var2 != null) {
                  LoginOptionsAndTextSupport.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mb_achievement_count_1", param0 ^ 26704);
                if (var2 != null) {
                  SoundLoadingAndRankingState.field_d = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mb_achievement_count_2", param0 ^ 26704);
                if (var2 != null) {
                  BufferedCacheFile.field_l = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mb_exclusive_1", 4);
                if (var2 != null) {
                  TextLineMetrics.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mb_exclusive_2", param0 - 26704);
                if (null != var2) {
                  WidgetContainer.field_A = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("me_extra_benefits", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("hs_friend_tip", 4);
                if (var2 != null) {
                  BufferedSocket.field_o = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("hs_friend_tip_multi", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("hs_mode_name,0", 4);
                if (var2 != null) {
                  ContentTransitionDialog.field_X[0] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("hs_mode_name,1", 4);
                if (null != var2) {
                  ContentTransitionDialog.field_X[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("hs_mode_name,2", param0 ^ 26704);
                if (null != var2) {
                  ContentTransitionDialog.field_X[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rating_mode_name,0", param0 ^ 26704);
                if (var2 != null) {
                  HighscoreMenuResources.field_g[0] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rating_mode_name,1", 4);
                if (var2 != null) {
                  HighscoreMenuResources.field_g[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rating_mode_long_name,0", 4);
                if (null != var2) {
                  FullscreenAndPlanetResources.field_d[0] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("rating_mode_long_name,1", 4);
                if (var2 != null) {
                  FullscreenAndPlanetResources.field_d[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("graphics_config_fixed_size", param0 ^ 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("graphics_config_resizable", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("graphics_config_fullscreen", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("graphics_config_done", param0 - 26704);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("graphics_config_apply", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("graphics_config_title", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("graphics_config_instruction", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("graphics_config_need_memory", 4);
                if (var2 != null) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("pleasewait_dotdotdot", 4);
                if (var2 != null) {
                  AccountFeedbackAndFrameHistory.field_g = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("serviceunavailable", 4);
                if (null != var2) {
                  ResultsAndAccountStatusState.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("createtouse", 4);
                if (null != var2) {
                  MidiPcmStream.field_n = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("achievementsoffline", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("warning", param0 ^ 26704);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("DEFAULT_PLAYER_NAME", 4);
                if (var2 != null) {
                  ClientClockAndMusicLoadingText.field_a = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin1", param0 - 26704);
                if (null != var2) {
                  QuickChatPhraseDefinition.field_r = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin2,1", 4);
                if (null != var2) {
                  BufferedSocket.field_c[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin2,2", 4);
                if (null != var2) {
                  BufferedSocket.field_c[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin2,3", 4);
                if (var2 != null) {
                  BufferedSocket.field_c[3] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin2,4", param0 ^ 26704);
                if (null != var2) {
                  BufferedSocket.field_c[4] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin2,5", 4);
                if (null != var2) {
                  BufferedSocket.field_c[5] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin2,6", 4);
                if (null != var2) {
                  BufferedSocket.field_c[6] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin2,7", 4);
                if (var2 != null) {
                  BufferedSocket.field_c[7] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin3,1", 4);
                if (null != var2) {
                  NameSuggestionsPanel.field_M[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin3,2", 4);
                if (null != var2) {
                  NameSuggestionsPanel.field_M[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin3,3", 4);
                if (null != var2) {
                  NameSuggestionsPanel.field_M[3] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin3,4", 4);
                if (var2 != null) {
                  NameSuggestionsPanel.field_M[4] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin3,5", 4);
                if (null != var2) {
                  NameSuggestionsPanel.field_M[5] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin3,6", 4);
                if (var2 != null) {
                  NameSuggestionsPanel.field_M[6] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin3,7", 4);
                if (var2 != null) {
                  NameSuggestionsPanel.field_M[7] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("discard", 4);
                if (null != var2) {
                  FullscreenAndScoreMenuState.field_b = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin4,1", 4);
                if (var2 != null) {
                  DialogNoticeAndContinueResources.field_d[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin4,2", param0 ^ 26704);
                if (var2 != null) {
                  DialogNoticeAndContinueResources.field_d[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin4,3", 4);
                if (var2 != null) {
                  DialogNoticeAndContinueResources.field_d[3] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin4,4", 4);
                if (var2 != null) {
                  DialogNoticeAndContinueResources.field_d[4] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin4,5", 4);
                if (var2 != null) {
                  DialogNoticeAndContinueResources.field_d[5] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin4,6", 4);
                if (null != var2) {
                  DialogNoticeAndContinueResources.field_d[6] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin4,7", 4);
                if (null != var2) {
                  DialogNoticeAndContinueResources.field_d[7] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin_notloggedin", 4);
                if (null != var2) {
                  Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin_alternate,1", 4);
                if (var2 != null) {
                  KeyQueueAndTickInterval.field_c[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin_alternate,2", 4);
                if (var2 != null) {
                  KeyQueueAndTickInterval.field_c[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin_alternate,3", 4);
                if (null != var2) {
                  KeyQueueAndTickInterval.field_c[3] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin_alternate,4", 4);
                if (var2 != null) {
                  KeyQueueAndTickInterval.field_c[4] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin_alternate,5", param0 - 26704);
                if (var2 != null) {
                  KeyQueueAndTickInterval.field_c[5] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin_alternate,6", 4);
                if (null != var2) {
                  KeyQueueAndTickInterval.field_c[6] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("mustlogin_alternate,7", 4);
                if (null != var2) {
                  KeyQueueAndTickInterval.field_c[7] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("subscription_cost_monthly,0", 4);
                if (var2 != null) {
                  RegistrationAndArchiveErrorText.field_d[0] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("subscription_cost_monthly,1", 4);
                if (null != var2) {
                  RegistrationAndArchiveErrorText.field_d[1] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("subscription_cost_monthly,2", 4);
                if (null != var2) {
                  RegistrationAndArchiveErrorText.field_d[2] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("subscription_cost_monthly,3", 4);
                if (null != var2) {
                  RegistrationAndArchiveErrorText.field_d[3] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("subscription_cost_monthly,4", 4);
                if (null != var2) {
                  RegistrationAndArchiveErrorText.field_d[4] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("subscription_cost_monthly,5", 4);
                if (var2 != null) {
                  RegistrationAndArchiveErrorText.field_d[5] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("subscription_cost_monthly,6", param0 - 26704);
                if (null != var2) {
                  RegistrationAndArchiveErrorText.field_d[6] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("subscription_cost_monthly,7", 4);
                if (var2 != null) {
                  RegistrationAndArchiveErrorText.field_d[7] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("subscription_cost_monthly,8", 4);
                if (null != var2) {
                  RegistrationAndArchiveErrorText.field_d[8] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("subscription_cost_monthly,9", param0 ^ 26704);
                if (var2 != null) {
                  RegistrationAndArchiveErrorText.field_d[9] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("subscription_cost_monthly,10", 4);
                if (null != var2) {
                  RegistrationAndArchiveErrorText.field_d[10] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("subscription_cost_monthly,11", 4);
                if (null != var2) {
                  RegistrationAndArchiveErrorText.field_d[11] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("subscription_cost_monthly,12", param0 ^ 26704);
                if (null != var2) {
                  RegistrationAndArchiveErrorText.field_d[12] = Archive.decodeCp1252(true, var2);
                }
                var2 = MenuScreensAndTextLoading.readNamedClientTextBytes("sentence_separator", param0 ^ 26704);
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

    final static void processFullscreenDialogInput(boolean param0) {
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = SolKnight.field_L ? 1 : 0;
        try {
          if (!DefaultTextWidgetRenderer.hasVisibleFullscreenDialog(-3)) {
            if (null != FullscreenCanvasState.field_k &&
              FullscreenCanvasState.field_k.field_a) {
              ProxySocketConnector.restoreCanvasAfterResize(14995);
              EditableTextField.field_J.showDialog(new FullscreenStatusDialog(EditableTextField.field_J, ArchiveSourceManager.field_i), 100);
            }
            return;
          }
          if (param0) {
            field_D = (int[]) null;
          }
          EditableTextField.field_J.processPointerInput(-1, MusicPatchEnvelope.field_a, true, NameSuggestionsPanel.field_N);
          EditableTextField.field_J.advanceDialogs(param0);
          while (DelegatingCanvas.pollKeyboardEvent((byte) -56)) {
            EditableTextField.field_J.processKeyInput(MatchingFieldValidator.field_n, KeyQueueAndTickInterval.field_d, (byte) -108);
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

    public static void clearDialogMessageResources(byte param0) {
        try {
          field_D = null;
          if (param0 >= -77) {
            field_G = -117L;
          }
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "lj.E(" + param0 + ')');
        }
    }

    final static void configureMenuFontMetrics(int param0, byte param1, BitmapFont param2, BitmapFont param3) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          SingleChildWidgetContainer.field_A = param0;
          ClientProtocolPhaseAndLevelState.field_f = param3;
          LabeledWidgetContainer.field_H = param2;
          ProxySocketConnector.setOverlayCenter(SoftwareRasterizer.field_a / 2, SoftwareRasterizer.field_d / 2, -120);
          FrameTimer.configureOverlayFontMetrics(param3.field_s + param3.field_m, param3.field_m, (byte) 81, param2.field_s + param2.field_m, param2.field_m);
          if (param1 < 124) {
            DialogMessagePane.configureMenuFontMetrics(40, (byte) -107, (BitmapFont) null, (BitmapFont) null);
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
                PlayfieldAndMenuResources.setAccountDialogResult(this.field_L[var6_int], true);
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
