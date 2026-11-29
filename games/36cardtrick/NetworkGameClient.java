/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class NetworkGameClient extends GameApplet {
    private boolean field_v;
    private int field_m;
    private int field_q;
    private int field_p;
    String field_t;
    private boolean field_n;
    static HighscorePlayerEntry[] field_w;
    private int field_s;
    private int field_o;
    private boolean field_r;
    private long field_x;
    private int field_l;
    static QuickChatDynamicCommand field_k;
    static BitmapFont field_u;

    final void updateLoginFlow(byte param0) {
        int discarded$2 = 0;
        int discarded$3 = 0;
        int var2_int = 0;
        int var3 = 0;
        boolean stackIn_26_1 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = Main.field_T;
        try {
          if (!PlayerNameAndInterfaceText.isMainUiReady((byte) 23)) {
            if (!(DequeWidgetContainer.field_A < 10)) {
              if (StartupMusicState.hasStartupDelayElapsed((byte) -94)) {
                if (SecondaryLinkDeque.field_e == 0) {
                  discarded$2 = this.processAccountUiActions(false, false, 10);
                  if (var3 != 0) {
                    AccountNameAvailabilityValidator.updateAccountDialogInput(2, ButtonSpritesAndOverlayState.field_f);
                    AccountRequestState.advanceStartupFrame((byte) 20);
                    stackIn_26_1 = (null != DiskCacheWorker.field_a);
                    discarded$3 = this.processAccountUiActions(stackIn_26_1, false, 10);
                  }
                } else {
                  AccountNameAvailabilityValidator.updateAccountDialogInput(2, ButtonSpritesAndOverlayState.field_f);
                  if (var3 != 0) {
                    AccountRequestState.advanceStartupFrame((byte) 20);
                    stackIn_26_1 = (null != DiskCacheWorker.field_a);
                    discarded$3 = this.processAccountUiActions(stackIn_26_1, false, 10);
                  }
                }
              } else {
                AccountRequestState.advanceStartupFrame((byte) 20);
                if (var3 != 0) {
                  stackIn_26_1 = (null != DiskCacheWorker.field_a);
                  discarded$3 = this.processAccountUiActions(stackIn_26_1, false, 10);
                }
              }
            }
          } else {
            stackIn_26_1 = (null != DiskCacheWorker.field_a);
            discarded$3 = this.processAccountUiActions(stackIn_26_1, false, 10);
          }
          var2_int = -98 % ((param0 + 32) / 51);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var2), "c.A(" + param0 + ')');
        }
    }

    private final void enablePacketTwo(int param0) {
        try {
          PointerAndMeshState.field_e[2] = true;
          int var2_int = -80 / ((param0 - 41) / 62);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "c.I(" + param0 + ')');
        }
    }

    private final static void loadSharedInterfaceText(int param0, ResourceArchive param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2608_0;
            StringBuilder stackIn_2608_1;
            String stackIn_2609_2;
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
                this.stackIn_2608_0 = null;
                this.stackIn_2608_1 = null;
                this.stackIn_2609_2 = null;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                FrameTimer.field_d = param1;
                var2 = SectorCacheStore.getNamedClientTextBytes("loginm3", (byte) -127);
                if (null != var2) {
                  ImageProducerRasterBuffer.field_k = GzipInflater.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("loginm2", (byte) -127);
                if (var2 != null) {
                  FaceNormal.field_f = GzipInflater.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("loginm1", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 92);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("idlemessage20min", (byte) -127);
                if (null != var2) {
                  ResizableModalDialog.field_S = GzipInflater.decodeCp1252Bytes(var2, (byte) 113);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("error_js5crc", (byte) -127);
                if (null != var2) {
                  LogoMeshResources.field_a = GzipInflater.decodeCp1252Bytes(var2, (byte) 120);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("error_js5io", (byte) -127);
                if (var2 != null) {
                  ClientExceptionFactory.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 126);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("error_js5connect_full", (byte) -127);
                if (var2 != null) {
                  PendingAchievementAcknowledgement.field_g = GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("error_js5connect", (byte) -127);
                if (null != var2) {
                  ClientException.field_c = GzipInflater.decodeCp1252Bytes(var2, (byte) 108);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("login_gameupdated", (byte) -127);
                if (var2 != null) {
                  StartupFlagsAndSoundState.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_unable", (byte) -127);
                if (var2 != null) {
                  ResourceArchive.field_i = GzipInflater.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_ineligible", (byte) -127);
                if (var2 != null) {
                  ValidationStatusWidget.field_N = GzipInflater.decodeCp1252Bytes(var2, (byte) 121);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("usernameprompt", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("passwordprompt", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("andagainprompt", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("ticketing_read", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 84);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("ticketing_ignore", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 86);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("ticketing_oneunread", (byte) -127);
                if (var2 != null) {
                  AchievementSubmission.field_g = GzipInflater.decodeCp1252Bytes(var2, (byte) 122);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("ticketing_xunread", (byte) -127);
                if (null != var2) {
                  EmailValidationError.field_a = GzipInflater.decodeCp1252Bytes(var2, (byte) 85);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("ticketing_gotowebsite", (byte) -127);
                if (null != var2) {
                  TextHotspotBounds.field_l = GzipInflater.decodeCp1252Bytes(var2, (byte) 79);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("ticketing_waitingformessages", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 109);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_chat_on", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_chat_friends", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_chat_off", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_chat_lobby", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 111);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_chat_public", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_chat_ignore", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_chat_tips", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 108);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_chat_game", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 90);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_chat_private", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 110);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_x_entered_game", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 86);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_x_joined_your_game", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_x_entered_other_game", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 111);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_x_left_lobby", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 78);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_x_lost_con", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 108);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_x_cannot_join_full", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 110);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_x_cannot_join_inprogress", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 84);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_x_declined_invite", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_x_withdrew_request", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_x_removed", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_x_dropped_out", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 114);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_entered_other_game", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 79);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_game_is_full", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 118);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_game_has_started", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_you_declined_invite", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_invite_withdrawn", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_request_declined", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_request_withdrawn", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 109);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_all_players_have_left", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_lobby_name", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_lobby_rating", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 110);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_lobby_friend_add", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_lobby_friend_rm", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 82);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_lobby_name_add", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_lobby_name_rm", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 114);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_lobby_location", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_gamelist_all_games", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 122);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_gamelist_status", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 113);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_gamelist_owner", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_gamelist_players", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_gamelist_avg_rating", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_gamelist_options", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 86);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_gamelist_elapsed_time", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_play_rated", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 113);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_create_unrated", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_options", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_options_whocanjoin", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_options_players", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 84);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_options_dontmind", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 107);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_options_allow_spectate", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 111);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_options_ratedgametype", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 118);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("yes", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("no", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 122);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_invite_players", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 85);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("close", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 92);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("add_x_to_friends", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("add_x_to_ignore", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rm_x_from_friends", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rm_x_from_ignore", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 114);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("send_pm_to_x", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 110);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("send_qc_to_x", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 80);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("send_pm", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 90);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("invite_accept_xs_game", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("invite_decline_xs_game", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 121);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("join_xs_game", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 127);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("join_request_xs_game", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("join_withdraw_request_xs_game", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_gameopt_kick_x_from_this_game", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_gameopt_withdraw_invite_to_x", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 109);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_gameopt_accept_x_into_game", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_gameopt_reject_x_from_game", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_gameopt_invite_x_to_game", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 118);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("report_x_for_abuse", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 90);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unable_to_send_message_password_a", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 90);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unable_to_send_message_password_b", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_chat_lobby_show_all", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 114);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_chat_lobby_friends_only", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 110);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_chat_lobby_friends", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_chat_lobby_hide", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 85);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_chat_game_show_all", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 103);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_chat_game_friends_only", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 118);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_chat_game_friends", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 118);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_chat_game_hide", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 80);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_chat_pm_show_all", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_chat_pm_friends_only", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 127);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_chat_pm_friends", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mu_chat_invisible_and_silent_mode", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 90);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("you_have_been_removed_from_xs_game", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 92);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("your_rating_is_x", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("you_are_on_x_server", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rated_game", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unrated_game", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rated_game_tips", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 87);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("searching_for_opponent_singular", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 87);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("searching_for_opponents_plural", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("find_opponent_singular", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 92);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("find_opponents_plural", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rated_game_tips_setup_singular", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 86);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rated_game_tips_setup_plural", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("waiting_to_start_hint", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("your_game", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("game_full", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 110);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("join_requests_one", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("join_requests_many", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 126);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("xs_game", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("waiting_for_x_to_start_game", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("game_options_changed", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("players_x_of_y", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 114);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("message_lobby", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 103);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("quickchat_lobby", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("message_game", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("message_team", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 109);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("quickchat_game", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("kick", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("inviting_x", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("x_wants_to_join", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("accept", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("reject", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 122);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("invite", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("status_concluded", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("status_spectate", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 121);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("status_playing", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("status_join", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 106);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("status_private", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 111);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("status_full", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 78);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("players_in_game", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("you_are_invited_to_xs_game", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("asking_to_join_xs_game", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 110);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("who_can_join", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 98);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("you_can_join", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("you_can_ask_to_join", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 78);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("you_cannot_join_in_progress", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 108);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("you_can_spectate", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 108);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("you_can_not_spectate", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 79);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("spectate_xs_game", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("hide_players_in_xs_game", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 79);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("show_players_in_xs_game", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("connecting_to_friend_server_twoline", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("loading", (byte) -127);
                if (null != var2) {
                  FrameTimer.field_c = GzipInflater.decodeCp1252Bytes(var2, (byte) 120);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("offline", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 107);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("multiconst_invite_only", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("multiconst_clan", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 90);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("multiconst_friends", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 110);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("multiconst_similar_rating", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("multiconst_open", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 93);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("no_options_available", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("reportabuse", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 107);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("presstabtochat", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 86);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("pressf10toquickchat", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 98);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("dob_chatdisabled", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 79);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("dob_enterforchat", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 93);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("tab_hidechattemporarily", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("esc_cancelprivatemessage", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("esc_cancelthisline", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("privatequickchat_from_x", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 121);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("privatequickchat_to_x", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("privatechat_blankarea_explanation", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("publicchat_unavailable_ratedgame", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("privatechat_friend_offline", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 111);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("privatechat_friend_notlisted", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("chatviewscrolledup", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("thisisrunescapeclan", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 103);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("thisisrunescapeclan_notowner", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("runescapeclan", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rated_membersonly", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 114);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_membersonly", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 127);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_1moreratedgame", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_moreratedgames", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_needrating", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 114);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_unratedonly", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 90);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_notunlocked", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_cannotbecombined1", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 79);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_cannotbecombined2", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_playernotmember", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_younotmember", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_playerneedsrating", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_youneedrating", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_playerneedsratedgames", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_youneedratedgames", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_playerneeds1ratedgame", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_youneed1ratedgame", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_playerhasntunlocked", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_youhaventunlocked", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 93);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_trychanging1", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 106);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_trychanging2", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_needchanging1", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_needchanging2", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_mightchange", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_playersdontqualify", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 106);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_playersdontqualify_selectgametab", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_unselectedoptions", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_pleaseselectoption1", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_pleaseselectoption2", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_badnumplayers", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 114);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_inviteplayers_or_trychanging1", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 122);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_inviteplayers_or_trychanging2", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 82);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_novalidcombos", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 84);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameopt_pleasetrychanging", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("ra_title", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 120);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("ra_mutethisplayer", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 87);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("ra_suggestmute", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 86);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("ra_intro", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 93);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("ra_intro_no_name", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 108);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("ra_explanation", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rule_pillar_0", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 82);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rule_0_0", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 87);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rule_0_1", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rule_0_2", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rule_0_3", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rule_0_4", (byte) -127);
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rule_0_5", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 84);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rule_pillar_1", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rule_1_0", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rule_1_1", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 103);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rule_1_2", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 106);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rule_1_3", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 103);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rule_1_4", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 79);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rule_pillar_2", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rule_2_0", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rule_2_1", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rule_2_2", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("createafreeaccount", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 111);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("cancel", (byte) -127);
                if (null != var2) {
                  AccountUiResourceNode.field_m = GzipInflater.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("pleaselogintoplay", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 92);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("pleaselogin", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("pleaselogin_member", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 108);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("invaliduserorpass", (byte) -127);
                if (null != var2) {
                  LoginMessagesAndChatCount.field_d = GzipInflater.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("pleasetryagain", (byte) -127);
                if (var2 != null) {
                  SecondaryNodeHashTable.field_a = GzipInflater.decodeCp1252Bytes(var2, (byte) 92);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("pleasereenterpass", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 108);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("playfreeversion", (byte) -127);
                if (null != var2) {
                  TextJustification.field_a = GzipInflater.decodeCp1252Bytes(var2, (byte) 86);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("reloadgame", (byte) -127);
                if (var2 != null) {
                  NetworkArchiveRequest.field_p = GzipInflater.decodeCp1252Bytes(var2, (byte) 90);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("toserverlist", (byte) -127);
                if (null != var2) {
                  LogoMeshAndViewportState.field_a = GzipInflater.decodeCp1252Bytes(var2, (byte) 114);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("tocustomersupport", (byte) -127);
                if (null != var2) {
                  LoginMessagesAndChatCount.field_a = GzipInflater.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("changedisplayname", (byte) -127);
                if (null != var2) {
                  MusicVolumeAndNamedTextResources.field_a = GzipInflater.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("returntohomepage", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 78);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("justplay", (byte) -127);
                if (null != var2) {
                  AudioAndViewportState.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("justplay_excl", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 90);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("login", (byte) -127);
                if (var2 != null) {
                  ProxySocketConnector.field_f = GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("goback", (byte) -127);
                if (var2 != null) {
                  LeaderboardDataRequest.field_j = GzipInflater.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("otheroptions", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 120);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("proceed", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 87);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("connectingtoserver", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("pleasewait", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("logging_in", (byte) -127);
                if (var2 != null) {
                  InheritableRenderProperties.field_q = GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("reconnect", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 84);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("backtoerror", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("pleasecheckinternet", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 122);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("attemptingtoreconnect", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("connectionlost_reconnecting", (byte) -127);
                if (null != var2) {
                  LoginStatusAndMusicResources.field_e = GzipInflater.decodeCp1252Bytes(var2, (byte) 92);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("connectionlost_withreason", (byte) -127);
                if (var2 != null) {
                  UiWidget.field_p = GzipInflater.decodeCp1252Bytes(var2, (byte) 107);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("passwordverificationrequired", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("invalidpass", (byte) -127);
                if (null != var2) {
                  UiFontTextWidgetRenderer.field_t = GzipInflater.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("retry", (byte) -127);
                if (var2 != null) {
                  OverlayFrameResources.field_c = GzipInflater.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("back", (byte) -127);
                if (var2 != null) {
                  CachedArchiveSource.field_r = GzipInflater.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("exitfullscreenmode", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 85);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("quittowebsite", (byte) -127);
                if (var2 != null) {
                  WeightedObjectCache.field_f = GzipInflater.decodeCp1252Bytes(var2, (byte) 107);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("connectionrestored", (byte) -127);
                if (var2 != null) {
                  RichTextWidget.field_E = GzipInflater.decodeCp1252Bytes(var2, (byte) 98);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("warning_ifyouquit", (byte) -127);
                if (null != var2) {
                  NineSliceFrame.field_c = GzipInflater.decodeCp1252Bytes(var2, (byte) 90);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("warning_ifyouquitorleavepage", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("resubscribe_withoutlosing_fs", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("resubscribe_withoutlosing", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 106);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("customersupport_withoutlosing_fs", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 110);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("customersupport_withoutlosing", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 118);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("js5help_withoutlosing_fs", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("js5help_withoutlosing", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 121);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("checkinternet_withoutlosing_fs", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("checkinternet_withoutlosing", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 84);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_intro", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_sameaccounttip_unnamed", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("dateofbirthprompt", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 111);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("fetchingcountrylist", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 107);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("countryprompt", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("countrylisterror", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("theonlypersonalquestions", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 103);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_submittingdata", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 80);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("check", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_pleasechooseausername", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_usernameblurb", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("checkingavailability", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("checking", (byte) -127);
                if (null != var2) {
                  AlphaWidgetContainer.field_C = GzipInflater.decodeCp1252Bytes(var2, (byte) 114);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_namealreadytaken", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_sameaccounttip_named", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_nosuggestions", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 98);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_alternativelygoback", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_available", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_willnowshowtermsandconditions", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 82);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("fetchingterms", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("termserror", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 127);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_iagree", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_idisagree", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 107);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_pleasescrolldowntoaccept", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 120);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_linkaddress", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("openinpopupwindow", (byte) -127);
                if (var2 != null) {
                  LoginStatusAndMusicResources.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create", (byte) -127);
                if (null != var2) {
                  ResourceArchive.field_h = GzipInflater.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_pleasechooseapassword", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_passwordblurb", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 103);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_nevergivepassword", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 109);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("creatingyouraccount", (byte) -127);
                if (var2 != null) {
                  ResizableModalDialog.field_R = GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_youmustaccept", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_passwordsdifferent", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_success", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 122);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("day", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("month", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 85);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("year", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("monthnames,0", (byte) -127);
                if (var2 != null) {
                  RadialSelectorWidget.field_O[0] = GzipInflater.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("monthnames,1", (byte) -127);
                if (var2 != null) {
                  RadialSelectorWidget.field_O[1] = GzipInflater.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("monthnames,2", (byte) -127);
                if (var2 != null) {
                  RadialSelectorWidget.field_O[2] = GzipInflater.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("monthnames,3", (byte) -127);
                if (null != var2) {
                  RadialSelectorWidget.field_O[3] = GzipInflater.decodeCp1252Bytes(var2, (byte) 86);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("monthnames,4", (byte) -127);
                if (null != var2) {
                  RadialSelectorWidget.field_O[4] = GzipInflater.decodeCp1252Bytes(var2, (byte) 120);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("monthnames,5", (byte) -127);
                if (var2 != null) {
                  RadialSelectorWidget.field_O[5] = GzipInflater.decodeCp1252Bytes(var2, (byte) 90);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("monthnames,6", (byte) -127);
                if (var2 != null) {
                  RadialSelectorWidget.field_O[6] = GzipInflater.decodeCp1252Bytes(var2, (byte) 86);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("monthnames,7", (byte) -127);
                if (var2 != null) {
                  RadialSelectorWidget.field_O[7] = GzipInflater.decodeCp1252Bytes(var2, (byte) 110);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("monthnames,8", (byte) -127);
                if (null != var2) {
                  RadialSelectorWidget.field_O[8] = GzipInflater.decodeCp1252Bytes(var2, (byte) 92);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("monthnames,9", (byte) -127);
                if (null != var2) {
                  RadialSelectorWidget.field_O[9] = GzipInflater.decodeCp1252Bytes(var2, (byte) 122);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("monthnames,10", (byte) -127);
                if (null != var2) {
                  RadialSelectorWidget.field_O[10] = GzipInflater.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("monthnames,11", (byte) -127);
                if (null != var2) {
                  RadialSelectorWidget.field_O[11] = GzipInflater.decodeCp1252Bytes(var2, (byte) 109);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_welcome", (byte) -127);
                if (null != var2) {
                  FrameTimer.field_e = GzipInflater.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_u13_welcome", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 78);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_createanaccount", (byte) -127);
                if (var2 != null) {
                  SoftwareMeshGeometry.field_K = GzipInflater.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_username", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 82);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_displayname", (byte) -127);
                if (null != var2) {
                  TextLayout.field_a = GzipInflater.decodeCp1252Bytes(var2, (byte) 121);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_password", (byte) -127);
                if (null != var2) {
                  GrowableIntArray.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 80);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_password_confirm", (byte) -127);
                if (null != var2) {
                  MeshMaterialAndFontResources.field_c = GzipInflater.decodeCp1252Bytes(var2, (byte) 82);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_email", (byte) -127);
                if (var2 != null) {
                  SpriteTextureProvider.field_a = GzipInflater.decodeCp1252Bytes(var2, (byte) 127);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_email_confirm", (byte) -127);
                if (null != var2) {
                  LoginAndMenuTextResources.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_age", (byte) -127);
                if (var2 != null) {
                  CardFaceAndAchievementSupport.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_u13_email", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 90);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_u13_email_confirm", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 127);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_dob", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 98);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_country", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 107);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_alternatives_header", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_alternatives_select", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 98);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_suggestions", (byte) -127);
                if (null != var2) {
                  GameConnectionState.field_h = GzipInflater.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_more_suggestions", (byte) -127);
                if (null != var2) {
                  LoginAndSoundState.field_f = GzipInflater.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_select_alternative", (byte) -127);
                if (null != var2) {
                  AccountNameValidationResult.field_e = GzipInflater.decodeCp1252Bytes(var2, (byte) 114);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_optin_news", (byte) -127);
                if (var2 != null) {
                  Main.field_M = GzipInflater.decodeCp1252Bytes(var2, (byte) 86);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_agreeterms", (byte) -127);
                if (null != var2) {
                  UiWidget.field_t = GzipInflater.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_u13terms", (byte) -127);
                if (null != var2) {
                  WhirlpoolHasher.field_h = GzipInflater.decodeCp1252Bytes(var2, (byte) 118);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("login_username_email", (byte) -127);
                if (var2 != null) {
                  LabeledWidgetContainer.field_F = GzipInflater.decodeCp1252Bytes(var2, (byte) 103);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("login_username", (byte) -127);
                if (null != var2) {
                  DiskArchiveRequest.field_q = GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("login_email", (byte) -127);
                if (null != var2) {
                  QuickChatPhraseLoader.field_d = GzipInflater.decodeCp1252Bytes(var2, (byte) 110);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("login_username_tooltip", (byte) -127);
                if (null != var2) {
                  IgnoreListState.field_c = GzipInflater.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("login_password_tooltip", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("login_login_tooltip", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 80);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("login_create_tooltip", (byte) -127);
                if (var2 != null) {
                  HighscorePlayerEntry.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("login_justplay_tooltip", (byte) -127);
                if (null != var2) {
                  BitPacketBuffer.field_m = GzipInflater.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("login_back_tooltip", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("login_no_displayname", (byte) -127);
                if (var2 != null) {
                  DialogMessagePane.field_F = GzipInflater.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_username_tooltip", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_username_hint", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_displayname_tooltip", (byte) -127);
                if (var2 != null) {
                  GameMenuScreen.field_h = GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_displayname_hint", (byte) -127);
                if (var2 != null) {
                  LeaderboardSubmissionAndLabels.field_c = GzipInflater.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_password_tooltip", (byte) -127);
                if (null != var2) {
                  CheckboxRenderer.field_f = GzipInflater.decodeCp1252Bytes(var2, (byte) 127);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_password_hint", (byte) -127);
                if (var2 != null) {
                  GameConnectionCleanup.field_a = GzipInflater.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_password_confirm_tooltip", (byte) -127);
                if (null != var2) {
                  QuickChatPhraseLoader.field_c = GzipInflater.decodeCp1252Bytes(var2, (byte) 80);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_email_tooltip", (byte) -127);
                if (null != var2) {
                  PendingAchievementDataRequest.field_g = GzipInflater.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_email_confirm_tooltip", (byte) -127);
                if (var2 != null) {
                  MouseWheelInput.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_age_tooltip", (byte) -127);
                if (var2 != null) {
                  ClientProtocolPhase.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_optin_news_tooltip", (byte) -127);
                if (var2 != null) {
                  EmailValidationError.field_c = GzipInflater.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_u13_email_tooltip", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_u13_email_confirm_tooltip", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_dob_tooltip", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_country_tooltip", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_optin_tooltip", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 118);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_continue", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 108);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_username_unavailable", (byte) -127);
                if (null != var2) {
                  DialogMessagePane.field_K = GzipInflater.decodeCp1252Bytes(var2, (byte) 87);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_username_available", (byte) -127);
                if (null != var2) {
                  QuickChatPhraseDefinition.field_k = GzipInflater.decodeCp1252Bytes(var2, (byte) 118);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_alert_namelength", (byte) -127);
                if (var2 != null) {
                  IntHashTable.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 87);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_alert_namechars", (byte) -127);
                if (null != var2) {
                  AccountScreenAndDateResources.field_a = GzipInflater.decodeCp1252Bytes(var2, (byte) 86);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_alert_nameleadingspace", (byte) -127);
                if (var2 != null) {
                  AccountRegistrationPanel.field_P = GzipInflater.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_alert_doublespace", (byte) -127);
                if (null != var2) {
                  DequeWidgetContainer.field_B = GzipInflater.decodeCp1252Bytes(var2, (byte) 121);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_alert_passchars", (byte) -127);
                if (null != var2) {
                  InteractiveWidget.field_C = GzipInflater.decodeCp1252Bytes(var2, (byte) 79);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_alert_passrepeated", (byte) -127);
                if (null != var2) {
                  ContentTransitionDialog.field_fb = GzipInflater.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_alert_passlength", (byte) -127);
                if (var2 != null) {
                  TextJustification.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 110);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_alert_passcontainsname", (byte) -127);
                if (null != var2) {
                  DraggableWidgetContainer.field_F = GzipInflater.decodeCp1252Bytes(var2, (byte) 92);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_alert_passcontainsemail", (byte) -127);
                if (null != var2) {
                  ViewportSizingController.field_u = GzipInflater.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_alert_passcontainsname_partial", (byte) -127);
                if (var2 != null) {
                  LoginDialogState.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_alert_checkname", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_alert_invalidemail", (byte) -127);
                if (var2 != null) {
                  MeshMaterial.field_c = GzipInflater.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_alert_email_unavailable", (byte) -127);
                if (var2 != null) {
                  IntrusiveDeque.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 118);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_alert_invaliddate", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 87);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_alert_invalidage", (byte) -127);
                if (var2 != null) {
                  ArchiveIndex.field_j = GzipInflater.decodeCp1252Bytes(var2, (byte) 90);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_alert_yearrange", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 93);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_alert_mismatch", (byte) -127);
                if (null != var2) {
                  OutlinedTextWidgetRenderer.field_r = GzipInflater.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_passwordvalid", (byte) -127);
                if (null != var2) {
                  FullscreenAndAccountMessages.field_g = GzipInflater.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_emailvalid", (byte) -127);
                if (var2 != null) {
                  SoundPlaybackNode.field_g = GzipInflater.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("create_account_success", (byte) -127);
                if (null != var2) {
                  IntrusiveDeque.field_e = GzipInflater.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("invalid_name", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("cannot_add_yourself", (byte) -127);
                var3 = 22 / ((-14 - param0) / 59);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unable_to_add_friend", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unable_to_add_ignore", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 107);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unable_to_delete_friend", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 111);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unable_to_delete_ignore", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 78);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("friendlistfull", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("friendlistdupe", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("friendnotfound", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("ignorelistfull", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("ignorelistdupe", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 79);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("ignorenotfound", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("removeignorefirst", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 98);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("removefriendfirst", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("enterfriend_add", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("enterfriend_del", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("enterignore_add", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 80);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("enterignore_del", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("text_removed_from_game", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("text_lobby_pleaselogin_free", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("opengl", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("sse", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("purejava", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("waitingfor_graphics", (byte) -127);
                if (var2 != null) {
                  DelayedIncomingPacket.field_j = GzipInflater.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("waitingfor_models", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 86);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("waitingfor_fonts", (byte) -127);
                if (var2 != null) {
                  LoginPanel.field_L = GzipInflater.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("waitingfor_soundeffects", (byte) -127);
                if (null != var2) {
                  ButtonSpritesAndOverlayState.field_e = GzipInflater.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("waitingfor_music", (byte) -127);
                if (null != var2) {
                  MusicLoadAndRankingState.field_a = GzipInflater.decodeCp1252Bytes(var2, (byte) 98);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("waitingfor_instruments", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 109);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("waitingfor_levels", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("waitingfor_extradata", (byte) -127);
                if (var2 != null) {
                  MarkerSliderRenderer.field_e = GzipInflater.decodeCp1252Bytes(var2, (byte) 92);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("waitingfor_languages", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 78);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("waitingfor_textures", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 122);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("waitingfor_animations", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("loading_graphics", (byte) -127);
                if (var2 != null) {
                  IntrusiveDeque.field_f = GzipInflater.decodeCp1252Bytes(var2, (byte) 121);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("loading_models", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 126);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("loading_fonts", (byte) -127);
                if (var2 != null) {
                  EmailValidationError.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("loading_soundeffects", (byte) -127);
                if (var2 != null) {
                  RankingAndAccountDialogSupport.field_a = GzipInflater.decodeCp1252Bytes(var2, (byte) 103);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("loading_music", (byte) -127);
                if (null != var2) {
                  AchievementSubmission.field_o = GzipInflater.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("loading_instruments", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("loading_levels", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 106);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("loading_extradata", (byte) -127);
                if (var2 != null) {
                  SampledMusicTrack.field_w = GzipInflater.decodeCp1252Bytes(var2, (byte) 93);
                }
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                var2 = SectorCacheStore.getNamedClientTextBytes("loading_languages", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("loading_textures", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("loading_animations", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 109);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unpacking_graphics", (byte) -127);
                if (var2 != null) {
                  AccountNameValidationResult.field_f = GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unpacking_models", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unpacking_soundeffects", (byte) -127);
                if (var2 != null) {
                  AccountRequestState.field_c = GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unpacking_music", (byte) -127);
                if (null != var2) {
                  ModalDialogHost.field_A = GzipInflater.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unpacking_levels", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 120);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unpacking_languages", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 103);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unpacking_animations", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 87);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unpacking_toolkit", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("instructions", (byte) -127);
                if (null != var2) {
                  SectorCacheStore.field_e = GzipInflater.decodeCp1252Bytes(var2, (byte) 113);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("tutorial", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 82);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("playtutorial", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("sound_colon", (byte) -127);
                if (null != var2) {
                  DialogTransitionPhase.field_a = GzipInflater.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("music_colon", (byte) -127);
                if (null != var2) {
                  ArchiveFactoryAndRenderBuffers.field_d = GzipInflater.decodeCp1252Bytes(var2, (byte) 90);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("fullscreen", (byte) -127);
                if (var2 != null) {
                  WeightedObjectCache.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 93);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("screensize", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("highscores", (byte) -127);
                if (var2 != null) {
                  AlphaWidgetContainer.field_D = GzipInflater.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rankings", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("achievements", (byte) -127);
                if (null != var2) {
                  SectorCacheStore.field_a = GzipInflater.decodeCp1252Bytes(var2, (byte) 92);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("achievementsthisgame", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("achievementsthissession", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("watchintroduction", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("quit", (byte) -127);
                if (null != var2) {
                  ClientFocusAndValidationState.field_f = GzipInflater.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("login_createaccount", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("tohighscores", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("returntomainmenu", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("returntopausemenu", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("returntooptionsmenu_notpaused", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mainmenu", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 107);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("pausemenu", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("optionsmenu_notpaused", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 78);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("menu", (byte) -127);
                if (null != var2) {
                  CheckboxRenderer.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 121);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("selectlevel", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("nextlevel", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("startgame", (byte) -127);
                if (var2 != null) {
                  GuestPlayConfirmationForm.field_J = GzipInflater.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("newgame", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 121);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("resumegame", (byte) -127);
                if (null != var2) {
                  ClientClockAndStartupResources.field_f = GzipInflater.decodeCp1252Bytes(var2, (byte) 103);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("resumetutorial", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("skip", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 93);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("skiptutorial", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 93);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("skipending", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("restartlevel", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("endtest", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 103);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("endgame", (byte) -127);
                if (null != var2) {
                  StrongCacheEntry.field_m = GzipInflater.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("endtutorial", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("ok", (byte) -127);
                if (var2 != null) {
                  HighscorePlayerEntry.field_g = GzipInflater.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("on", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 111);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("off", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("previous", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 101);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("prev", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("next", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("graphics_colon", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 85);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("hotseatmultiplayer", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("entermultiplayerlobby", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("singleplayergame", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("returntogame", (byte) -127);
                if (var2 != null) {
                  LoginAndSoundState.field_h = GzipInflater.decodeCp1252Bytes(var2, (byte) 82);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("endgameresign", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 107);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("offerdraw", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 98);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("canceldraw", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("acceptdraw", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 90);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("resign", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 86);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("returntolobby", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 93);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("cont", (byte) -127);
                if (null != var2) {
                  ViewportSizingController.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 106);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("continue_spectating", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 120);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("messages", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("graphics_fastest", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 82);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("graphics_medium", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 118);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("graphics_best", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 120);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("graphics_directx", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("graphics_opengl", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("graphics_java", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("graphics_quality_high", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 85);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("graphics_quality_low", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 109);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("graphics_mode", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 127);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("graphics_quality", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mode", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 86);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("quality", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("keys", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 92);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("objective", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("currentobjective", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 85);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("pressescforpausemenu", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 87);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("pressescforpausemenuortoskiptutorial", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 93);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("pressescforoptionsmenu_doesntpause", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("pressescforoptionsmenu_doesntpause_short", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 109);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("powerups", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("latestlevel_suffix", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unreachedlevel_name", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 80);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unreachedlevel_cannotplayreason", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unreachedlevel_cannotplayreason_shorter", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unreachedworld_cannotplayreason", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 118);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("memberslevel_name", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("memberslevel_cannotplayreason", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("membersworld_cannotplayreason", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unreachedlevel_createtip", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unreachedlevel_createtip_line1", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 122);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unreachedlevel_createtip_line2", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("unreachedlevel_logintip", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("memberslevel_logintip", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 87);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("displayname_none", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("levelxofy1", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 82);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("levelxofy2", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 108);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("levelxofy", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("ingame_level", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mouseoveranicon", (byte) -127);
                if (var2 != null) {
                  ClientClockAndStartupResources.field_d = GzipInflater.decodeCp1252Bytes(var2, (byte) 78);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("notyetachieved", (byte) -127);
                if (var2 != null) {
                  QuickChatPhraseDefinition.field_n = GzipInflater.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("achieved", (byte) -127);
                if (null != var2) {
                  LeaderboardSubmissionAndLabels.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("orbpoints", (byte) -127);
                if (null != var2) {
                  ButtonSpritesAndOverlayState.field_a = GzipInflater.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("orbcoins", (byte) -127);
                if (var2 != null) {
                  PointerAndMeshState.field_a = GzipInflater.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("orbpoints_colon", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 122);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("orbcoins_colon", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 111);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("achieved_colon_description", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("secretachievement", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("no_highscores", (byte) -127);
                if (null != var2) {
                  ModalDialogHost.field_F = GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("hs_name", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("hs_level", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("hs_fromlevel", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("hs_tolevel", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 122);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("hs_score", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 110);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("hs_end", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("ingame_score", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("score_colon", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_leavegame", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 108);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_offerrematch", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_offerrematch_unrated", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_acceptrematch", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 86);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_acceptrematch_unrated", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_cancelrematch", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 98);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_cancelrematch_unrated", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_rematchnewgame", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_rematchnewgame_unrated", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_x_wantstodraw", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_x_offersrematch", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 78);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_x_offersrematch_unrated", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 87);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_youofferrematch", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_youofferrematch_unrated", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 107);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_youofferdraw", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_youresigned", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 85);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_youresigned_rematch", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_x_hasresignedandleft", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_x_hasresigned_rematch", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_x_hasresigned", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_x_hasleft", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 103);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_x_haswon", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_youhavewon", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_gamedrawn", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_timeremaining", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 108);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_x_turn", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_yourturn", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("gameover", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 106);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_hidechat", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_showchat_nounread", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 92);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_showchat_unread1", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 106);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mp_showchat_unread2", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 84);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("click_to_quickchat", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 84);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("autorespond", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("quickchat_help", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 92);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("quickchat_help_title", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 107);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("quickchat_shortcut_help,0", (byte) -127);
                if (var2 != null) {
                  ResizableModalDialog.field_L[0] = GzipInflater.decodeCp1252Bytes(var2, (byte) 90);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("quickchat_shortcut_help,1", (byte) -127);
                if (null != var2) {
                  ResizableModalDialog.field_L[1] = GzipInflater.decodeCp1252Bytes(var2, (byte) 93);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("quickchat_shortcut_help,2", (byte) -127);
                if (null != var2) {
                  ResizableModalDialog.field_L[2] = GzipInflater.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("quickchat_shortcut_help,3", (byte) -127);
                if (var2 != null) {
                  ResizableModalDialog.field_L[3] = GzipInflater.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("quickchat_shortcut_help,4", (byte) -127);
                if (null != var2) {
                  ResizableModalDialog.field_L[4] = GzipInflater.decodeCp1252Bytes(var2, (byte) 85);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("quickchat_shortcut_help,5", (byte) -127);
                if (null != var2) {
                  ResizableModalDialog.field_L[5] = GzipInflater.decodeCp1252Bytes(var2, (byte) 80);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("quickchat_shortcut_keys,0", (byte) -127);
                if (null != var2) {
                  AccountServiceResult.field_f[0] = GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("quickchat_shortcut_keys,1", (byte) -127);
                if (var2 != null) {
                  AccountServiceResult.field_f[1] = GzipInflater.decodeCp1252Bytes(var2, (byte) 118);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("quickchat_shortcut_keys,2", (byte) -127);
                if (var2 != null) {
                  AccountServiceResult.field_f[2] = GzipInflater.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("quickchat_shortcut_keys,3", (byte) -127);
                if (var2 != null) {
                  AccountServiceResult.field_f[3] = GzipInflater.decodeCp1252Bytes(var2, (byte) 79);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("quickchat_shortcut_keys,4", (byte) -127);
                if (var2 != null) {
                  AccountServiceResult.field_f[4] = GzipInflater.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("quickchat_shortcut_keys,5", (byte) -127);
                if (var2 != null) {
                  AccountServiceResult.field_f[5] = GzipInflater.decodeCp1252Bytes(var2, (byte) 111);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("keychar_the_character_under_questionmark", (byte) -127);
                if (var2 != null) {
                  ClientProtocolPhase.decodeCp1252Byte(var2[0], 63);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rating_noratings", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 80);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rating_rating", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rating_played", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 84);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rating_won", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rating_lost", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rating_drawn", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 114);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("benefits_fullscreen", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 127);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("benefits_noadverts", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("benefits_price", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("members_expansion_benefits,0", (byte) -127);
                if (var2 != null) {
                  AlphaWidgetContainer.field_B[0] = GzipInflater.decodeCp1252Bytes(var2, (byte) 93);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("members_expansion_benefits,1", (byte) -127);
                if (var2 != null) {
                  AlphaWidgetContainer.field_B[1] = GzipInflater.decodeCp1252Bytes(var2, (byte) 109);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("members_expansion_benefits,2", (byte) -127);
                if (var2 != null) {
                  AlphaWidgetContainer.field_B[2] = GzipInflater.decodeCp1252Bytes(var2, (byte) 121);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("members_expansion_price_top", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 93);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("members_expansion_price_bottom", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 109);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("reconnect_lost_seq,0", (byte) -127);
                if (null != var2) {
                  MenuThemeAndChatHistory.field_d[0] = GzipInflater.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("reconnect_lost_seq,1", (byte) -127);
                if (null != var2) {
                  MenuThemeAndChatHistory.field_d[1] = GzipInflater.decodeCp1252Bytes(var2, (byte) 118);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("reconnect_lost_seq,2", (byte) -127);
                if (null != var2) {
                  MenuThemeAndChatHistory.field_d[2] = GzipInflater.decodeCp1252Bytes(var2, (byte) 78);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("reconnect_lost_seq,3", (byte) -127);
                if (null != var2) {
                  MenuThemeAndChatHistory.field_d[3] = GzipInflater.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("reconnect_lost", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("reconnect_restored", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 114);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("reconnect_please_check", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("reconnect_wait", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 78);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("reconnect_retry", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 83);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("reconnect_resume", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 109);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("reconnect_or", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 82);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("reconnect_exitfs", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 118);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("reconnect_exitfs_quit", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 122);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("reconnect_quit", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("reconnect_check_fs", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 112);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("reconnect_check_nonfs", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("fs_accept_beforeaccept", (byte) -127);
                if (var2 != null) {
                  AudioAndViewportState.field_c = GzipInflater.decodeCp1252Bytes(var2, (byte) 98);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("fs_button_accept", (byte) -127);
                if (var2 != null) {
                  IntrusiveDequeIterator.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 111);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("fs_accept_afteraccept", (byte) -127);
                if (null != var2) {
                  AgeValidator.field_l = GzipInflater.decodeCp1252Bytes(var2, (byte) 84);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("fs_button_cancel", (byte) -127);
                if (var2 != null) {
                  ArchiveLoadProgress.field_a = GzipInflater.decodeCp1252Bytes(var2, (byte) 85);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("fs_accept_aftercancel", (byte) -127);
                if (var2 != null) {
                  FullscreenAndAccountMessages.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("fs_accept_countdown_sing", (byte) -127);
                if (null != var2) {
                  AsyncUrlDownload.field_g = GzipInflater.decodeCp1252Bytes(var2, (byte) 116);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("fs_accept_countdown_pl", (byte) -127);
                if (null != var2) {
                  FullscreenAndLoginResources.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("fs_nonmember", (byte) -127);
                if (var2 != null) {
                  BufferedRandomAccessFile.field_l = GzipInflater.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("fs_button_close", (byte) -127);
                if (var2 != null) {
                  PendingLeaderboardAcknowledgement.field_i = GzipInflater.decodeCp1252Bytes(var2, (byte) 93);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("fs_button_members", (byte) -127);
                if (null != var2) {
                  LabeledWidgetContainer.field_I = GzipInflater.decodeCp1252Bytes(var2, (byte) 120);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("fs_unavailable", (byte) -127);
                if (null != var2) {
                  UsernameLoginAndArchiveState.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("fs_unavailable_try_signed_applet", (byte) -127);
                if (var2 != null) {
                  FullscreenAndAccountMessages.field_a = GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("fs_focus", (byte) -127);
                if (null != var2) {
                  LoginCredentialType.field_d = GzipInflater.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("fs_focus_or_resolution", (byte) -127);
                if (var2 != null) {
                  GameApplet.field_f = GzipInflater.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("fs_timeout", (byte) -127);
                if (var2 != null) {
                  AchievementQueueAndOverlayResources.field_b = GzipInflater.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("fs_button_tryagain", (byte) -127);
                if (null != var2) {
                  DisplayNameSelectionPanel.field_D = GzipInflater.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("graphics_ui_fs_countdown", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mb_caption_title", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 91);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mb_including_gamename", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mb_full_access_1", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 103);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mb_full_access_2", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mb_achievement_count_1", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 106);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mb_achievement_count_2", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mb_exclusive_1", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 93);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mb_exclusive_2", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("me_extra_benefits", (byte) -127);
            }
            void loadRankingsLoginAndSubscriptionText() throws java.lang.RuntimeException {
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 122);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("hs_friend_tip", (byte) -127);
                if (var2 != null) {
                  AchievementQueueAndOverlayResources.field_d = GzipInflater.decodeCp1252Bytes(var2, (byte) 126);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("hs_friend_tip_multi", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("hs_mode_name,0", (byte) -127);
                if (var2 != null) {
                  AccountRequestText.field_d[0] = GzipInflater.decodeCp1252Bytes(var2, (byte) 84);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("hs_mode_name,1", (byte) -127);
                if (null != var2) {
                  AccountRequestText.field_d[1] = GzipInflater.decodeCp1252Bytes(var2, (byte) 97);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("hs_mode_name,2", (byte) -127);
                if (var2 != null) {
                  AccountRequestText.field_d[2] = GzipInflater.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rating_mode_name,0", (byte) -127);
                if (null != var2) {
                  MatchingFieldValidator.field_m[0] = GzipInflater.decodeCp1252Bytes(var2, (byte) 122);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rating_mode_name,1", (byte) -127);
                if (var2 != null) {
                  MatchingFieldValidator.field_m[1] = GzipInflater.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rating_mode_long_name,0", (byte) -127);
                if (var2 != null) {
                  TextLayout.field_c[0] = GzipInflater.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("rating_mode_long_name,1", (byte) -127);
                if (null != var2) {
                  TextLayout.field_c[1] = GzipInflater.decodeCp1252Bytes(var2, (byte) 80);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("graphics_config_fixed_size", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 78);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("graphics_config_resizable", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 85);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("graphics_config_fullscreen", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 89);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("graphics_config_done", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("graphics_config_apply", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("graphics_config_title", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("graphics_config_instruction", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 86);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("graphics_config_need_memory", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 111);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("pleasewait_dotdotdot", (byte) -127);
                if (var2 != null) {
                  GuestPlayConfirmationForm.field_H = GzipInflater.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("serviceunavailable", (byte) -127);
                if (var2 != null) {
                  ArchiveLoadStep.field_f = GzipInflater.decodeCp1252Bytes(var2, (byte) 109);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("createtouse", (byte) -127);
                if (null != var2) {
                  MouseInputHandler.field_g = GzipInflater.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("achievementsoffline", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 100);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("warning", (byte) -127);
                if (null != var2) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("DEFAULT_PLAYER_NAME", (byte) -127);
                if (var2 != null) {
                  QuickChatPhraseDefinition.field_l = GzipInflater.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin1", (byte) -127);
                if (var2 != null) {
                  ArchiveIndex.field_e = GzipInflater.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin2,1", (byte) -127);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_a[1] = GzipInflater.decodeCp1252Bytes(var2, (byte) 126);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin2,2", (byte) -127);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_a[2] = GzipInflater.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin2,3", (byte) -127);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_a[3] = GzipInflater.decodeCp1252Bytes(var2, (byte) 80);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin2,4", (byte) -127);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_a[4] = GzipInflater.decodeCp1252Bytes(var2, (byte) 115);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin2,5", (byte) -127);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_a[5] = GzipInflater.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin2,6", (byte) -127);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_a[6] = GzipInflater.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin2,7", (byte) -127);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_a[7] = GzipInflater.decodeCp1252Bytes(var2, (byte) 84);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin3,1", (byte) -127);
                if (null != var2) {
                  FullscreenAndLoginResources.field_d[1] = GzipInflater.decodeCp1252Bytes(var2, (byte) 98);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin3,2", (byte) -127);
                if (null != var2) {
                  FullscreenAndLoginResources.field_d[2] = GzipInflater.decodeCp1252Bytes(var2, (byte) 102);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin3,3", (byte) -127);
                if (var2 != null) {
                  FullscreenAndLoginResources.field_d[3] = GzipInflater.decodeCp1252Bytes(var2, (byte) 113);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin3,4", (byte) -127);
                if (null != var2) {
                  FullscreenAndLoginResources.field_d[4] = GzipInflater.decodeCp1252Bytes(var2, (byte) 106);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin3,5", (byte) -127);
                if (null != var2) {
                  FullscreenAndLoginResources.field_d[5] = GzipInflater.decodeCp1252Bytes(var2, (byte) 119);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin3,6", (byte) -127);
                if (null != var2) {
                  FullscreenAndLoginResources.field_d[6] = GzipInflater.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin3,7", (byte) -127);
                if (var2 != null) {
                  FullscreenAndLoginResources.field_d[7] = GzipInflater.decodeCp1252Bytes(var2, (byte) 80);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("discard", (byte) -127);
                if (null != var2) {
                  RasterRestoreAndMusicSupport.field_c = GzipInflater.decodeCp1252Bytes(var2, (byte) 86);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin4,1", (byte) -127);
                if (var2 != null) {
                  IncomingMessageAndDiscardPrompts.field_b[1] = GzipInflater.decodeCp1252Bytes(var2, (byte) 88);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin4,2", (byte) -127);
                if (var2 != null) {
                  IncomingMessageAndDiscardPrompts.field_b[2] = GzipInflater.decodeCp1252Bytes(var2, (byte) 80);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin4,3", (byte) -127);
                if (var2 != null) {
                  IncomingMessageAndDiscardPrompts.field_b[3] = GzipInflater.decodeCp1252Bytes(var2, (byte) 81);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin4,4", (byte) -127);
                if (var2 != null) {
                  IncomingMessageAndDiscardPrompts.field_b[4] = GzipInflater.decodeCp1252Bytes(var2, (byte) 94);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin4,5", (byte) -127);
                if (null != var2) {
                  IncomingMessageAndDiscardPrompts.field_b[5] = GzipInflater.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin4,6", (byte) -127);
                if (var2 != null) {
                  IncomingMessageAndDiscardPrompts.field_b[6] = GzipInflater.decodeCp1252Bytes(var2, (byte) 124);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin4,7", (byte) -127);
                if (var2 != null) {
                  IncomingMessageAndDiscardPrompts.field_b[7] = GzipInflater.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin_notloggedin", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 85);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin_alternate,1", (byte) -127);
                if (var2 != null) {
                  LoginPanel.field_N[1] = GzipInflater.decodeCp1252Bytes(var2, (byte) 109);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin_alternate,2", (byte) -127);
                if (null != var2) {
                  LoginPanel.field_N[2] = GzipInflater.decodeCp1252Bytes(var2, (byte) 105);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin_alternate,3", (byte) -127);
                if (null != var2) {
                  LoginPanel.field_N[3] = GzipInflater.decodeCp1252Bytes(var2, (byte) 80);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin_alternate,4", (byte) -127);
                if (null != var2) {
                  LoginPanel.field_N[4] = GzipInflater.decodeCp1252Bytes(var2, (byte) 96);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin_alternate,5", (byte) -127);
                if (var2 != null) {
                  LoginPanel.field_N[5] = GzipInflater.decodeCp1252Bytes(var2, (byte) 79);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin_alternate,6", (byte) -127);
                if (var2 != null) {
                  LoginPanel.field_N[6] = GzipInflater.decodeCp1252Bytes(var2, (byte) 117);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("mustlogin_alternate,7", (byte) -127);
                if (var2 != null) {
                  LoginPanel.field_N[7] = GzipInflater.decodeCp1252Bytes(var2, (byte) 98);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("subscription_cost_monthly,0", (byte) -127);
                if (var2 != null) {
                  ContentTransitionDialog.field_ib[0] = GzipInflater.decodeCp1252Bytes(var2, (byte) 110);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("subscription_cost_monthly,1", (byte) -127);
                if (var2 != null) {
                  ContentTransitionDialog.field_ib[1] = GzipInflater.decodeCp1252Bytes(var2, (byte) 95);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("subscription_cost_monthly,2", (byte) -127);
                if (null != var2) {
                  ContentTransitionDialog.field_ib[2] = GzipInflater.decodeCp1252Bytes(var2, (byte) 93);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("subscription_cost_monthly,3", (byte) -127);
                if (var2 != null) {
                  ContentTransitionDialog.field_ib[3] = GzipInflater.decodeCp1252Bytes(var2, (byte) 80);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("subscription_cost_monthly,4", (byte) -127);
                if (var2 != null) {
                  ContentTransitionDialog.field_ib[4] = GzipInflater.decodeCp1252Bytes(var2, (byte) 85);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("subscription_cost_monthly,5", (byte) -127);
                if (var2 != null) {
                  ContentTransitionDialog.field_ib[5] = GzipInflater.decodeCp1252Bytes(var2, (byte) 125);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("subscription_cost_monthly,6", (byte) -127);
                if (null != var2) {
                  ContentTransitionDialog.field_ib[6] = GzipInflater.decodeCp1252Bytes(var2, (byte) 120);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("subscription_cost_monthly,7", (byte) -127);
                if (var2 != null) {
                  ContentTransitionDialog.field_ib[7] = GzipInflater.decodeCp1252Bytes(var2, (byte) 104);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("subscription_cost_monthly,8", (byte) -127);
                if (var2 != null) {
                  ContentTransitionDialog.field_ib[8] = GzipInflater.decodeCp1252Bytes(var2, (byte) 99);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("subscription_cost_monthly,9", (byte) -127);
                if (null != var2) {
                  ContentTransitionDialog.field_ib[9] = GzipInflater.decodeCp1252Bytes(var2, (byte) 123);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("subscription_cost_monthly,10", (byte) -127);
                if (var2 != null) {
                  ContentTransitionDialog.field_ib[10] = GzipInflater.decodeCp1252Bytes(var2, (byte) 106);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("subscription_cost_monthly,11", (byte) -127);
                if (var2 != null) {
                  ContentTransitionDialog.field_ib[11] = GzipInflater.decodeCp1252Bytes(var2, (byte) 127);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("subscription_cost_monthly,12", (byte) -127);
                if (null != var2) {
                  ContentTransitionDialog.field_ib[12] = GzipInflater.decodeCp1252Bytes(var2, (byte) 110);
                }
                var2 = SectorCacheStore.getNamedClientTextBytes("sentence_separator", (byte) -127);
                if (var2 != null) {
                  GzipInflater.decodeCp1252Bytes(var2, (byte) 109);
                }
                FrameTimer.field_d = null;
                finished = true; return;
            }
            void run() {
                try {
                  loadLoginLobbyAndChatText();
                  if (finished) return;
                  loadAccountFormsAndLoadingText();
                  if (finished) return;
                  loadMatchDisplayAndMembershipText();
                  if (finished) return;
                  loadRankingsLoginAndSubscriptionText();
                  if (finished) return;
                } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var2_ref = decompiledCaughtException;
                  stackIn_2608_0 = (RuntimeException) (var2_ref);
                  stackIn_2608_1 = new StringBuilder().append("c.U(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_2609_2 = "null";
                  } else {
                    stackIn_2609_2 = "{...}";
                  }
                  throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_2608_0), ((StringBuilder) (Object) stackIn_2608_1).append(stackIn_2609_2).append(')').toString());
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    final void configureOptionalPacketHandlers(boolean param0, int param1, boolean param2, boolean param3, boolean param4) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        try {
          this.enableDefaultPacketHandlers(param1 - 11472, false);
          if (param2) {
            this.enablePacketOne(108);
          }
          if (param3) {
            this.enablePacketTwo(param1 ^ 116);
          }
          if (param1 != 2) {
            this.field_t = (String) null;
          }
          if (param4) {
            this.enablePacketFour((byte) -58);
          }
          if (param0) {
            this.enablePacketFive((byte) 43);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var6), "c.C(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    private final void enablePacketFive(byte param0) {
        try {
          PointerAndMeshState.field_e[5] = true;
          if (param0 != 43) {
            this.field_r = true;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "c.H(" + param0 + ')');
        }
    }

    final void dispatchCommonPacket(byte param0) {
        int stackIn_82_0 = 0;
        boolean stackIn_83_1 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        ChatMessage var3 = null;
        int var4 = 0;
        var4 = Main.field_T;
        try {
          if (param0 <= 85) {
            this.field_v = true;
          }
          var2_int = WeightedCacheEntry.field_l;
          if (var2_int < 64 &&
            PointerAndMeshState.field_e[var2_int]) {
            if (var2_int != 0) {
              if (var2_int != 1) {
                if (var2_int != 2) {
                  if (var2_int == 3) {
                    ValidationStatusWidget.readAchievementProgressReply(0);
                    if (var4 == 0) {
                      return;
                    }
                  }
                  if (var2_int != 4) {
                    if (var2_int != 5) {
                      if (var2_int != 6) {
                        if (var2_int == 7) {
                          this.readSessionCookieUpdate((byte) -122);
                          if (var4 == 0) {
                            return;
                          }
                        }
                        if (var2_int == 8) {
                          DialogTransitionPhase.decodeAndQueueReflectionCheck(EmailFormatValidator.field_j, (byte) -121, IncomingPacketState.field_a, AccountRequestText.field_a);
                          if (var4 == 0) {
                            return;
                          }
                        }
                        if (var2_int == 16) {
                          ArchiveLoadStep.readLocalPlayerDisplayName((byte) 86);
                          if (var4 == 0) {
                            return;
                          }
                        }
                        if (var2_int != 11 &&
                          var2_int != 12) {
                          if (var2_int != 13) {
                            if (var2_int == 17) {
                              this.readOpenBrowserUrlPacket((byte) -47);
                              if (var4 == 0) {
                                return;
                              }
                            }
                            if (var2_int == 18) {
                              ScoreRowDecoder.clearLoginFlagAndConsumePacketByte(-464379825);
                              if (var4 == 0) {
                                return;
                              }
                            }
                            DebouncedFieldValidator.reportClientError((Throwable) null, (byte) -85, "MGS1: " + TooltipStyle.formatIncomingPacketDiagnostics((byte) 92));
                            GameConnectionCleanup.closeGameConnection((byte) -125);
                            if (var4 == 0) {
                              return;
                            }
                          }
                          PendingAchievementAcknowledgement.handleContactListUpdate(0);
                          if (var4 == 0) {
                            return;
                          }
                        }
                        stackIn_82_0 = 24881;
                        stackIn_83_1 = (var2_int == 12);
                        var3 = SocketConnector.readChatMessage(stackIn_82_0, stackIn_83_1);
                        NineSliceFrame.appendUniqueChatMessage(var3, -1);
                        if (var4 == 0) {
                          return;
                        }
                      }
                      ByteArrayStore.handlePlayerStatsResponse(-28037);
                      if (var4 == 0) {
                        return;
                      }
                    }
                    DiskCacheWorker.readAchievementSubmissionReplies(-124);
                    if (var4 == 0) {
                      return;
                    }
                  }
                  LeaderboardResponseHandler.handleLeaderboardResponse(-1);
                  if (var4 == 0) {
                    return;
                  }
                }
                SoftwareMeshGeometry.handleHighscoreResponsePacket((byte) -127);
                if (var4 == 0) {
                  return;
                }
              }
              DelegatingCanvas.readQueuedConnectionCloseReply(0);
              return;
            }
            return;
          }
          DebouncedFieldValidator.reportClientError((Throwable) null, (byte) -79, "MGS2: " + TooltipStyle.formatIncomingPacketDiagnostics((byte) 92));
          GameConnectionCleanup.closeGameConnection((byte) -126);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var2), "c.B(" + param0 + ')');
        }
    }

    private final void enablePacketOne(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (param0 <= 85) {
            this.field_v = false;
          }
          PointerAndMeshState.field_e[1] = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var2), "c.E(" + param0 + ')');
        }
    }

    final static boolean returnRequestedBoolean(boolean param0) {
        RuntimeException var1 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var1), "c.K(" + param0 + ')');
        }
    }

    final int attemptReconnect(boolean param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int stackIn_2_0 = 0;
        int stackIn_5_0 = 0;
        int stackIn_8_0 = 0;
        int stackIn_13_0 = 0;
        int stackIn_28_0 = 0;
        int stackIn_36_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_b) {
            stackIn_2_0 = -1;
            return stackIn_2_0;
          }
          if (!SpriteGeometry.shouldPromptForAccountLogin((byte) 34)) {
            stackIn_5_0 = -1;
            return stackIn_5_0;
          }
          if (StartupFlagsAndSoundState.field_a) {
            stackIn_8_0 = -1;
            return stackIn_8_0;
          }
          var2_int = MeshMaterial.advanceGameLoginHandshake(this.field_r, DialogTransitionPhase.getLoginPasswordText(-2), 94, true, this.field_p, AchievementQueueAndOverlayResources.getEffectiveLoginNameText((byte) 117));
          if (-1 == var2_int) {
            stackIn_13_0 = -1;
            return stackIn_13_0;
          }
          if (0 != var2_int &&
            var2_int != 1) {
            if (!StartupFlagsAndSoundState.field_e) {
              this.showErrorPage((byte) -60, "reconnect");
            }
            RankingAndAccountDialogSupport.refreshLoginScreenForReconnect(31668);
            if (param0) {
              field_u = (BitmapFont) null;
            }
            AccountServiceResult.showLoginResult(var2_int, -9, FaceNormal.field_a);
            StartupFlagsAndSoundState.field_a = true;
            PlayerStatsRequest.field_j = 15000L + ClientClockAndStartupResources.correctedCurrentTimeMillis(72);
            stackIn_36_0 = var2_int;
            return stackIn_36_0;
          }
          if (SecondaryLinkDeque.field_e == 11 &&
            BitPacketBuffer.field_n == 0) {
            IncomingPacketState.showUnreadMessagesNotice(-53);
          }
          stackIn_28_0 = var2_int;
          return stackIn_28_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var2), "c.G(" + param0 + ')');
        }
    }

    final int pollAccountUiAction(boolean param0, byte param1) {
        int stackIn_1_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        try {
          var3_int = 33 % ((-19 - param1) / 43);
          stackIn_1_0 = this.processAccountUiActions(param0, true, 10);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var3), "c.M(" + param0 + ',' + param1 + ')');
        }
    }

    final void serviceFramework(byte param0, boolean param1) {
        int stackIn_38_0 = 0;
        String stackIn_200_0 = null;
        int stackIn_200_1 = 0;
        boolean stackIn_201_2 = false;
        boolean stackIn_205_3;
        RuntimeException decompiledCaughtException = null;
        java.awt.Container var3 = null;
        int var3_int = 0;
        RuntimeException var3_ref = null;
        java.awt.Dimension var4_ref_java_awt_Dimension = null;
        int var4 = 0;
        int var5 = 0;
        int var3_intLifetime1;
        int var3_intLifetime2;
        var5 = Main.field_T;
        try {
          if (DropTargetWidgetContainer.field_A != null) {
            if (null == DiskCacheWorker.field_a) {
              var3 = ProgressMessageDialog.getAppletContainer(3);
              var4_ref_java_awt_Dimension = var3.getSize();
              DropTargetWidgetContainer.field_A.setRequestedSize(var4_ref_java_awt_Dimension.height, (byte) 115, var4_ref_java_awt_Dimension.width);
            }
            DropTargetWidgetContainer.field_A.updateViewport(5718);
          }
          LoginDialogState.consumeKeyboardQueue(-125);
          AsyncUrlDownload.snapshotInputForFrame(-54);
          if (!CardFaceAndAchievementSupport.shouldDrawStartupLoadingScreen(true) &&
            SecondaryLinkDeque.field_e != 11) {
            BoundedRandomAccessFile.processFullscreenNoticeDialog(false);
          }
          if (Main.field_V != null) {
            ButtonSpritesAndOverlayState.field_f = Main.field_V.pollRotation(-119);
          }
          if (DequeWidgetContainer.hasAuthenticatedGameConnection(7)) {
            var3_int = 1200 * SecondaryNodeDeque.getConfiguredTickRate(22018);
            if (this.field_v ||
              !(var3_int >= PasswordValidator.getKeyboardIdleTicks(-1)) &&
              !(VertexNormal.getMouseIdleTicks(0) <= var3_int)) {
              this.field_v = false;
              GameConnectionCleanup.closeGameConnection((byte) -128);
              RankingAndAccountDialogSupport.refreshLoginScreenForReconnect(31668);
              AccountServiceResult.showLoginResult(2, -9, ResizableModalDialog.field_S);
              DropTargetWidgetContainer.setFallbackTooltipAnchorIfRequested(-9636);
              StartupFlagsAndSoundState.field_a = true;
              PlayerStatsRequest.field_j = 15000L + ClientClockAndStartupResources.correctedCurrentTimeMillis(74);
            }
          }
          if (-1 == BitPacketBuffer.field_n ||
            BitPacketBuffer.field_n == 0) {
            stackIn_38_0 = (BitPacketBuffer.field_n != -1) ? 0 : 1;
            var3_intLifetime1 = stackIn_38_0;
            BitPacketBuffer.field_n = DirectByteArrayStore.pollArchiveNetwork(0);
            if (var3_intLifetime1 != 0 &&
              BitPacketBuffer.field_n == 0 &&
              SecondaryLinkDeque.field_e == 11 &&
              !SpriteGeometry.shouldPromptForAccountLogin((byte) 34)) {
              IncomingPacketState.showUnreadMessagesNotice(-76);
            }
            if (-1 != BitPacketBuffer.field_n &&
              0 != BitPacketBuffer.field_n) {
              PlayerStatsRequest.field_j = ClientClockAndStartupResources.correctedCurrentTimeMillis(54) + 15000L;
            }
          }
          boolean decompiledFrameRemainder1 = true;
          var3_intLifetime2 = 14 / ((param0 - 5) / 57);
          if (-1 != BitPacketBuffer.field_n &&
            BitPacketBuffer.field_n != 0) {
            if (10 > DequeWidgetContainer.field_A) {
              if (BitPacketBuffer.field_n == 3) {
                this.showErrorPage((byte) -115, "js5crc");
                decompiledFrameRemainder1 = (var5 != 0);
              }
              if (decompiledFrameRemainder1) {
                if (BitPacketBuffer.field_n != 4) {
                  if (BitPacketBuffer.field_n != 2) {
                    if (5 == BitPacketBuffer.field_n) {
                      this.showErrorPage((byte) -121, "outofdate");
                      decompiledFrameRemainder1 = (var5 != 0);
                    }
                    if (decompiledFrameRemainder1) {
                      this.showErrorPage((byte) -95, "js5connect");
                      decompiledFrameRemainder1 = (var5 != 0);
                    }
                  }
                  if (decompiledFrameRemainder1) {
                    this.showErrorPage((byte) -64, "js5connect_full");
                    decompiledFrameRemainder1 = (var5 != 0);
                  }
                }
                if (decompiledFrameRemainder1) {
                  this.showErrorPage((byte) -36, "js5io");
                  decompiledFrameRemainder1 = (var5 != 0);
                }
              }
            }
            if ((decompiledFrameRemainder1) &&
              (SecondaryLinkDeque.field_e >= 10)) {
              boolean decompiledFrameRemainder0 = true;
              RankingAndAccountDialogSupport.refreshLoginScreenForReconnect(31668);
              if (BitPacketBuffer.field_n == 3) {
                AccountServiceResult.showLoginResult(256, -9, LogoMeshResources.field_a);
                decompiledFrameRemainder0 = (var5 != 0);
              }
              if (decompiledFrameRemainder0) {
                if (4 != BitPacketBuffer.field_n) {
                  if (BitPacketBuffer.field_n != 2) {
                    if (BitPacketBuffer.field_n != 5) {
                      AccountServiceResult.showLoginResult(256, -9, ClientException.field_c);
                      if (var5 != 0) {
                        AccountServiceResult.showLoginResult(5, -9, StartupFlagsAndSoundState.field_b);
                        AccountServiceResult.showLoginResult(256, -9, PendingAchievementAcknowledgement.field_g);
                        AccountServiceResult.showLoginResult(256, -9, ClientExceptionFactory.field_b);
                      }
                    } else {
                      AccountServiceResult.showLoginResult(5, -9, StartupFlagsAndSoundState.field_b);
                      if (var5 != 0) {
                        AccountServiceResult.showLoginResult(256, -9, PendingAchievementAcknowledgement.field_g);
                        AccountServiceResult.showLoginResult(256, -9, ClientExceptionFactory.field_b);
                      }
                    }
                  } else {
                    AccountServiceResult.showLoginResult(256, -9, PendingAchievementAcknowledgement.field_g);
                    if (var5 != 0) {
                      AccountServiceResult.showLoginResult(256, -9, ClientExceptionFactory.field_b);
                    }
                  }
                } else {
                  AccountServiceResult.showLoginResult(256, -9, ClientExceptionFactory.field_b);
                }
              }
              StartupFlagsAndSoundState.field_a = true;
            }
          }
          if ((BitPacketBuffer.field_n != -1 &&
            BitPacketBuffer.field_n != 0 ||
            SpriteGeometry.shouldPromptForAccountLogin((byte) 34)) &&
            PlayerStatsRequest.field_j <= ClientClockAndStartupResources.correctedCurrentTimeMillis(59)) {
            StartupFlagsAndSoundState.field_a = false;
            if (BitPacketBuffer.field_n != -1 &&
              BitPacketBuffer.field_n != 0) {
              BitPacketBuffer.field_n = -1;
              ContentTransitionDialog.resetArchiveConnectionRetryCounters(true);
            }
          }
          if (BitPacketBuffer.field_n == 0 &&
            !SpriteGeometry.shouldPromptForAccountLogin((byte) 34)) {
            ValidationResultCode.field_b = false;
          }
          if (DequeWidgetContainer.field_A == 0 &&
            RasterStateSnapshot.isMasterIndexLoaded(37)) {
            DequeWidgetContainer.field_A = 1;
          }
          if (DequeWidgetContainer.field_A == 1) {
            if (EditableTextField.field_I != 0) {
              AccountNameValidationResult.field_a = TooltipStyle.openStartupArchive(1, AppletInstance.field_b);
            }
            AccountRequestText.field_c = DraggableWidgetContainer.createConfiguredResourceArchive(true, ArchiveSourceManager.field_f, 1, false, 2147483647);
            ContactListEntry.field_db = DraggableWidgetContainer.createConfiguredResourceArchive(true, LoginMessagesAndChatCount.field_b, 1, false, 2147483647);
            ValidationResultCode.field_a = DraggableWidgetContainer.createConfiguredResourceArchive(true, MenuAssetsAndLoginText.field_e, 1, false, 2147483647);
            DequeWidgetContainer.field_A = 2;
            EditableTextField.field_H = AccountRequestText.field_c;
          }
          if (DequeWidgetContainer.field_A == 2) {
            if (null != AccountNameValidationResult.field_a &&
              AccountNameValidationResult.field_a.ensureIndexLoaded(4)) {
              if (AccountNameValidationResult.field_a.hasGroupName(0, "")) {
                if (AccountNameValidationResult.field_a.tryLoadGroupByName(4, "")) {
                  NetworkGameClient.loadSharedInterfaceText(-106, AccountNameValidationResult.field_a);
                  AccountNameValidationResult.field_a = null;
                  AccountNameAvailabilityValidator.resetFrameTimingHistory((byte) -40);
                  if (var5 != 0) {
                    AccountNameValidationResult.field_a = null;
                  }
                }
              } else {
                AccountNameValidationResult.field_a = null;
              }
            }
            if (AccountNameValidationResult.field_a == null) {
              DequeWidgetContainer.field_A = 3;
            }
          }
          if (DequeWidgetContainer.field_A == 3 &&
            HighscoreRequest.areStartupUiAssetsReady(AccountRequestText.field_c, ValidationResultCode.field_a, ContactListEntry.field_db, 2) &&
            LogoMeshAndViewportState.tryLoadAllArchiveGroups((byte) 33, ValidationResultCode.field_a)) {
            ValidationResultCode.clearArchiveAndFontReferences((byte) -12);
            PendingScoreSubmission.clearStaticReferencesIfRequested(51);
            LabeledWidgetContainer.field_G = FrameTimer.field_c;
            GuestPlayConfirmationForm.field_K = false;
            AccountUiResourceNode.initializeAccountUiResources(ContactListEntry.field_db, RichTextWidget.field_F, ValidationResultCode.field_a, AccountRequestText.field_c, 126);
            if (PacketBuffer.field_h ||
              null != AccountUiResourceNode.field_k) {
              stackIn_200_0 = AccountUiResourceNode.field_k;
              stackIn_200_1 = 1024;
              stackIn_201_2 = !(PacketBuffer.field_h);
              stackIn_205_3 = !(PacketBuffer.field_h);
              LoginAndMenuTextResources.openLoginDialog(stackIn_200_0, stackIn_200_1, stackIn_201_2, stackIn_205_3);
            }
            if (IgnoreListState.field_a) {
              StartupMusicState.showLoadingProgressWithNoticeType(4);
            }
            if (ContentTransitionDialog.field_hb == null) {
              ContentTransitionDialog.field_hb = ProgressMessageDialog.getSharedPcmMixer(77);
              FullscreenFocusCanvas.field_a = ReflectionCheckRequest.getStartupLogoDelayMillis(-28506);
            }
            CommonUiResources.initializeStartupLogoResources(ValidationResultCode.field_a, ContentTransitionDialog.field_hb, FullscreenFocusCanvas.field_a, 0);
            ContactListEntry.field_db = null;
            AccountRequestText.field_c = null;
            ValidationResultCode.field_a = null;
            SingleChildWidgetContainer.checkAppletUsernameParameter((java.applet.Applet) (this), 18478);
            AccountNameAvailabilityValidator.resetFrameTimingHistory((byte) -77);
            DequeWidgetContainer.field_A = 10;
          }
          if (10 == DequeWidgetContainer.field_A) {
            if (0 != EditableTextField.field_I) {
              HuffmanDecoder.field_a = TooltipStyle.openStartupArchive(1, FullscreenAndLoginResources.field_a);
            }
            DequeWidgetContainer.field_A = 11;
          }
          if (DequeWidgetContainer.field_A == 11) {
            boolean decompiledSharedTail0 = (null != HuffmanDecoder.field_a &&
              (!(HuffmanDecoder.field_a.ensureIndexLoaded(4)) ||
              !(HuffmanDecoder.field_a.tryLoadAllGroups((byte) 56))));
            if (!decompiledSharedTail0) {
              DequeWidgetContainer.field_A = 12;
              InheritableRenderProperties.field_P = true;
              decompiledSharedTail0 = (var5 != 0);
            }
            if (decompiledSharedTail0) {
              DialRenderer.setLoadingProgress(0.0f, 106, PendingAchievementDataRequest.formatArchiveLoadingProgress(HuffmanDecoder.field_a, FullscreenFocusCanvas.field_d, MatchingFieldValidator.field_j, true));
            }
          }
          if (12 == DequeWidgetContainer.field_A &&
            !InheritableRenderProperties.field_P) {
            DequeWidgetContainer.field_A = 13;
          }
          if (DequeWidgetContainer.field_A == 13) {
            var4 = 1;
            if (null != PendingAchievementAcknowledgement.field_l) {
              var4 = PendingAchievementAcknowledgement.field_l.pollArchiveLoads(110) ? 1 : 0;
              DialRenderer.setLoadingProgress(PendingAchievementAcknowledgement.field_l.field_g, 115, PendingAchievementAcknowledgement.field_l.field_i);
            }
            if (var4 != 0) {
              DequeWidgetContainer.field_A = 20;
            }
          }
          if (!param1 &&
            QuickChatPhraseDefinition.field_w) {
            AccountCreationResultPanel.detachCanvasInputListeners(MarkerSliderRenderer.field_c, (byte) -108);
            this.recreateCanvas(-1775094552);
            BufferedRandomAccessFile.attachCanvasInputListeners(MarkerSliderRenderer.field_c, -1);
          }
          if (PointerAndMeshState.field_e[8]) {
            Main.writePendingReflectionCheckReplies((byte) 89);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var3_ref), "c.F(" + param0 + ',' + param1 + ')');
        }
    }

    private final void initializePacketLengths(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (param0 < 75) {
            this.field_n = true;
          }
          PendingScoreSubmission.field_t[4] = -1;
          PendingScoreSubmission.field_t[12] = -1;
          PendingScoreSubmission.field_t[3] = -1;
          PendingScoreSubmission.field_t[16] = -1;
          PendingScoreSubmission.field_t[13] = -1;
          PendingScoreSubmission.field_t[17] = -1;
          PendingScoreSubmission.field_t[1] = 16;
          PendingScoreSubmission.field_t[9] = -1;
          PendingScoreSubmission.field_t[18] = 1;
          PendingScoreSubmission.field_t[7] = -1;
          PendingScoreSubmission.field_t[2] = -2;
          PendingScoreSubmission.field_t[5] = -1;
          PendingScoreSubmission.field_t[8] = -2;
          PendingScoreSubmission.field_t[10] = -1;
          PendingScoreSubmission.field_t[6] = -2;
          PendingScoreSubmission.field_t[11] = -1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var2), "c.O(" + param0 + ')');
        }
    }

    private final void enableDefaultPacketHandlers(int param0, boolean param1) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          PointerAndMeshState.field_e[0] = true;
          PointerAndMeshState.field_e[8] = param1;
          PointerAndMeshState.field_e[16] = true;
          PointerAndMeshState.field_e[7] = true;
          PointerAndMeshState.field_e[17] = true;
          PointerAndMeshState.field_e[18] = true;
          if (param0 != -11470) {
            this.field_x = 86L;
          }
          PointerAndMeshState.field_e[3] = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var3), "c.P(" + param0 + ',' + param1 + ')');
        }
    }

    private final static boolean getPendingRegistrationOptIn(byte param0) {
        RuntimeException var1 = null;
        boolean stackIn_4_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == -58) {
            stackIn_4_0 = ArchiveFactoryAndRenderBuffers.field_b;
            return stackIn_4_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var1), "c.N(" + param0 + ')');
        }
    }

    private final void readAppletParameters(int param0, String param1, int param2, int param3, int param4) {
        boolean stackIn_10_1 = false;
        RuntimeException stackIn_32_0 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        Throwable decompiledCaughtException = null;
        String var6 = null;
        Exception var6_ref = null;
        RuntimeException var6_ref2 = null;
        String var7 = null;
        String var8 = null;
        String var9 = null;
        try {
          try {
            if (!this.allowAppletStartup((byte) -123)) {
              return;
            }
            this.field_t = this.getCodeBase().getHost();
            var6 = this.field_t.toLowerCase();
            stackIn_10_1 = (var6.equals("jagex.com")) || (var6.endsWith(".jagex.com"));
            this.field_r = stackIn_10_1;
            this.field_o = Integer.parseInt(this.getParameter("gameport1"));
            this.field_s = Integer.parseInt(this.getParameter("gameport2"));
            var7 = this.getParameter("servernum");
            if (null != var7) {
              this.field_q = Integer.parseInt(var7);
            }
            this.field_l = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_x = Long.parseLong(this.getParameter("instanceid"));
            this.field_n = this.getParameter("member").equals("yes");
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_m = Integer.parseInt(var8);
            }
            if (param0 >= ~this.field_m) {
              this.field_m = 0;
            }
            var9 = this.getParameter("affid");
            if (var9 != null) {
              this.field_p = Integer.parseInt(var9);
            }
            IgnoreListState.field_a = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet((byte) 106, param1, param4, this.field_l, param3, param2, 32);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6_ref = (Exception) (Object) decompiledCaughtException;
            DebouncedFieldValidator.reportClientError((Throwable) ((Object) var6_ref), (byte) -72, (String) null);
            this.showErrorPage((byte) -77, "crash");
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_32_0 = var6_ref2;
          stackIn_32_1 = new StringBuilder().append("c.J(").append(param0).append(',');
          if (param1 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_32_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final void readOpenBrowserUrlPacket(byte param0) {
        RuntimeException runtimeException = null;
        int var2_int = 0;
        int var3 = 0;
        int var4 = 0;
        byte[] var5 = null;
        int stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = EmailFormatValidator.field_j.readUnsignedByte(50);
          stackIn_4_0 = ((1 & var2_int) == 0) ? 0 : 1;
          var3 = stackIn_4_0;
          var4 = IncomingPacketState.field_a - 1;
          var5 = new byte[var4];
          if (param0 != -47) {
            this.attemptReconnect(false);
          }
          EmailFormatValidator.field_j.readCipheredBytes(0, var5, 28040, var4);
          IntrusiveDeque.openExternalUrl(PasswordValidator.getActiveApplet(-117), -25573, GzipInflater.decodeCp1252Bytes(var5, (byte) 89), var3 != 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "c.D(" + param0 + ')');
        }
    }

    final void initializeGameApplet(int param0, String param1, int param2) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.readAppletParameters(-6, param1, 640, param0, param2);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("c.Q(").append(param0).append(',');
          if (param1 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void readSessionCookieUpdate(byte param0) {
        String var2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        try {
          if (param0 > -75) {
            this.field_l = -59;
          }
          var2 = IncomingMessageAndDiscardPrompts.readIncomingString(-3871);
          MarkerSliderWidget.writeAppletSessionCookie(PasswordValidator.getActiveApplet(-121), (byte) 68, var2);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var2_ref), "c.T(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          field_u = null;
          field_k = null;
          if (param0 <= 60) {
            NetworkGameClient.clearStaticReferences((byte) 43);
          }
          field_w = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var1), "c.R(" + param0 + ')');
        }
    }

    final void initializeFramework(int param0, int param1, int param2, int param3, int param4, byte param5, boolean param6, int param7) {
        RuntimeException runtimeException = null;
        java.awt.Frame var9 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var9 = new java.awt.Frame("Jagex");
          var9.pack();
          var9.dispose();
          if (param5 <= 109) {
            field_u = (BitmapFont) null;
          }
          this.setBackground(java.awt.Color.black);
          EditableTextField.field_I = this.field_m;
          KeyboardInputHandler.selectStartupLoadingMessages(-115, EditableTextField.field_I);
          QuickChatPhraseDefinition.initializeGameConnectionState(this.field_l, EditableTextField.field_I, param6, this.field_x, this.field_q, 124, this.field_t, 5000, this.field_s, param2, this.field_o, 5000, AccountRequestText.field_a, this.field_n);
          ArchiveSourceManager.initializeArchiveNetwork(AccountRequestText.field_a, this.field_l, param2, this.field_t, this.field_q, (byte) -62, EditableTextField.field_I, this.field_s, this.field_o);
          NameSuggestionSupport.initializePunctuationKeyMappings(192);
          Main.field_V = PasswordValidator.createMouseWheelInput((byte) 100);
          BufferedRandomAccessFile.attachCanvasInputListeners(MarkerSliderRenderer.field_c, -1);
          LoginMessagesAndChatCount.field_b = param0;
          FullscreenAndLoginResources.field_a = param7;
          MenuAssetsAndLoginText.field_e = param3;
          AppletInstance.field_b = param4;
          ArchiveSourceManager.field_f = param1;
          this.initializePacketLengths(90);
          HighscoreRequest.clearStaticReferences((byte) -79);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "c.V(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    protected NetworkGameClient() {
    }

    private final void enablePacketFour(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (param0 >= -45) {
            this.field_r = true;
          }
          PointerAndMeshState.field_e[4] = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var2), "c.L(" + param0 + ')');
        }
    }

    private final int processAccountUiActions(boolean param0, boolean param1, int param2) {
        try {
          int stackIn_105_0 = 0;
          int stackIn_108_0 = 0;
          int stackIn_110_0 = 0;
          Throwable decompiledCaughtException = null;
          int var4_int = 0;
          RuntimeException var4 = null;
          int var5_int = 0;
          Exception var5 = null;
          Boolean var6 = null;
          PacketBuffer var6_ref = null;
          String var7 = null;
          int var8 = 0;
          var8 = Main.field_T;
          try {
            var4_int = TextLayout.pollAccountDialogActionWhenEnabled(EditableTextField.field_I, ButtonSpritesAndOverlayState.field_f, param0, true);
            if (var4_int == 0) {
              throw new IllegalStateException();
            }
            if (var4_int == 1) {
              var5_int = ScoreAndDisplayNameResources.advanceAccountNameLookup(GzipInflater.createCurrentLoginIdentity(-23339), SocketArchiveNetworkClient.getLoginNamePrefill(48), param2 ^ 10);
              if (-1 != var5_int) {
                ProxySocketConnector.applyAccountNameLookupResult(FullscreenAndAccountMessages.field_f, var5_int, -106, FaceNormal.field_a);
                FullscreenAndAccountMessages.field_f = null;
                FaceNormal.field_a = null;
              }
              var6 = DualLinkNode.takePendingAccountValidationResult(59);
              if (var6 != null) {
                TextHotspotBounds.setAccountNameValidationResult(param2 + 24978, var6.booleanValue());
              }
            }
            if (var4_int == 2) {
              var5_int = LoginMethodPreference.advanceAccountRegistrationRequest(NetworkGameClient.getPendingRegistrationOptIn((byte) -58), AchievementQueueAndOverlayResources.getEffectiveLoginNameText((byte) 120), QuickChatPhraseLoader.getRequestedAccountNameText(-7705), QuickChatDynamicCommand.getPendingRegistrationAge(565192680), DialogTransitionPhase.getLoginPasswordText(-2), true, this.field_p);
              if (var5_int != -1) {
                KeyboardAndLeaderboardState.setAccountCreationResponse(44, FaceNormal.field_a, FullscreenAndAccountMessages.field_f, var5_int);
                FaceNormal.field_a = null;
                FullscreenAndAccountMessages.field_f = null;
              }
            }
            if (var4_int == 3) {
              if (BitPacketBuffer.field_n != -1 &&
                BitPacketBuffer.field_n != 0) {
                BitPacketBuffer.field_n = -1;
                ContentTransitionDialog.resetArchiveConnectionRetryCounters(true);
              }
              if (param1) {
                StartupFlagsAndSoundState.field_a = false;
              }
              if (!param1 ||
                var8 != 0) {
                var5_int = MeshMaterial.advanceGameLoginHandshake(this.field_r, DialogTransitionPhase.getLoginPasswordText(-2), 29, false, this.field_p, AchievementQueueAndOverlayResources.getEffectiveLoginNameText((byte) 114));
                if (var5_int != -1) {
                  boolean decompiledSharedTail1 = (var5_int == 0);
                  if (!decompiledSharedTail1) {
                    AccountServiceResult.showLoginResult(var5_int, param2 ^ -3, FaceNormal.field_a);
                    FaceNormal.field_a = null;
                    decompiledSharedTail1 = (var8 != 0);
                  }
                  if (decompiledSharedTail1) {
                    DialogLayoutAndSpriteOffsets.field_f = SecondaryLinkDeque.field_a;
                    IncomingPacketState.showUnreadMessagesNotice(-19);
                    SecondaryLinkDeque.field_e = 10;
                    NineSliceFrame.field_d = false;
                  }
                }
              }}
            if (var4_int == 4) {
              if (!RichTextWidget.field_F) {
                SecondaryLinkDeque.field_e = 10;
                NineSliceFrame.field_d = true;
                if (var8 != 0) {
                  PacketBuffer.clearAppletSessionAndReload(PasswordValidator.getActiveApplet(-119), (byte) 104);
                }
              } else {
                PacketBuffer.clearAppletSessionAndReload(PasswordValidator.getActiveApplet(-119), (byte) 104);
              }
            }
            if (var4_int == 5) {
              PacketBuffer.openQuitPage((byte) -124, PasswordValidator.getActiveApplet(-126));
            }
            if (var4_int == 6 &&
              GuestPlayConfirmationForm.field_K) {
              SecondaryLinkDeque.field_e = 10;
            }
            if (7 == var4_int) {
              RasterRestoreAndMusicSupport.openServerListPage(PasswordValidator.getActiveApplet(-119), 7380);
            }
            if (8 == var4_int) {
              PacketBuffer.clearAppletSessionAndReload(PasswordValidator.getActiveApplet(-125), (byte) 76);
            }
            if (9 == var4_int) {
              ProgressDialog.openSupportPage(PasswordValidator.getActiveApplet(-127), (byte) -85);
            }
            if (param2 == var4_int) {
              NetworkArchiveRequest.field_r.writeCipheredByte(17, 0);
            }
            if (var4_int == 11) {
              NameSuggestionSupport.reloadAppletPage(PasswordValidator.getActiveApplet(-125), 63);
            }
            if (12 == var4_int) {
              ValidationStatusWidget.openAppletRelativePage(PasswordValidator.getActiveApplet(param2 - 130), RankingAndAccountDialogSupport.getPendingPolicyPagePath(-108), -31);
            }
            if (13 == var4_int) {
              try {
                if (TextLineMetrics.field_d == null) {
                  TextLineMetrics.field_d = new AsyncUrlDownload(AccountRequestText.field_a, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
                }
                var5_int = TextLineMetrics.field_d.pollDownloadCompletion(true) ? 1 : 0;
                if (var5_int != 0) {
                  var6_ref = TextLineMetrics.field_d.getDownloadedResponse(-55);
                  boolean decompiledSharedTail0 = (null != var6_ref);
                  if (!decompiledSharedTail0) {
                    AccountAgeAndContactCount.discardCountryListResponse(param2 ^ 574, (String) null);
                    decompiledSharedTail0 = (var8 != 0);
                  }
                  if (decompiledSharedTail0) {
                    var7 = NameSuggestionsPanel.decodeCp1252String(255, 0, var6_ref.payload, var6_ref.position);
                    AccountAgeAndContactCount.discardCountryListResponse(564, var7);
                  }
                  TextLineMetrics.field_d = null;
                }
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var5 = (Exception) (Object) decompiledCaughtException;
                DebouncedFieldValidator.reportClientError((Throwable) ((Object) var5), (byte) -104, "S1");
                AccountAgeAndContactCount.discardCountryListResponse(param2 + 554, (String) null);
                TextLineMetrics.field_d = null;
              }
            }
            if (var4_int == 15) {
              SecondaryLinkDeque.field_e = 10;
            }
            if (16 == var4_int) {
              stackIn_105_0 = 1;
              return stackIn_105_0;
            }
            if (var4_int != 17) {
              stackIn_110_0 = 0;
              return stackIn_110_0;
            }
            stackIn_108_0 = 2;
            return stackIn_108_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var4 = (RuntimeException) (Object) decompiledCaughtException;
            throw ClientExceptionFactory.wrapException((Throwable) ((Object) var4), "c.S(" + param0 + ',' + param1 + ',' + param2 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        int var0 = 0;
        field_w = new HighscorePlayerEntry[255];
        for (var0 = 0; var0 < field_w.length; var0++) {
          field_w[var0] = new HighscorePlayerEntry();
        }
        field_k = new QuickChatDynamicCommand(2, 4, 4, 0);
    }
}
