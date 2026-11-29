/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SharedInterfaceResources {
    static GameConnectionPhase field_e;
    static int field_a;
    static String field_b;
    static BitmapFont field_f;
    static int field_d;
    static long field_c;

    final static int sampleFixedPointSine(int param0, byte param1) {
        RuntimeException var2 = null;
        int stackIn_10_0 = 0;
        int stackIn_15_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          param0 = param0 & 8191;
          if (param1 >= -117) {
            field_f = (BitmapFont) null;
          }
          if (4096 <= param0) {
            if (6144 <= param0) {
              stackIn_15_0 = -GameSocketAndNoticeTextSupport.field_c[8192 - param0];
            } else {
              stackIn_15_0 = -GameSocketAndNoticeTextSupport.field_c[param0 - 4096];
            }
            return stackIn_15_0;
          }
          if (param0 >= 2048) {
            stackIn_10_0 = GameSocketAndNoticeTextSupport.field_c[-param0 + 4096];
          } else {
            stackIn_10_0 = GameSocketAndNoticeTextSupport.field_c[param0];
          }
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var2), "lm.A(" + param0 + ',' + param1 + ')');
        }
    }

    final static void loadSharedInterfaceText(byte param0, ResourceArchive param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2616_0;
            StringBuilder stackIn_2616_1;
            String stackIn_2617_2;
            boolean stackIn_2625_0;
            RuntimeException decompiledCaughtException;
            byte[] var2;
            RuntimeException var2_ref;
            int var3;
            byte param0;
            ResourceArchive param1;
            boolean finished;
            ClientTextLoader(byte initialParam0, ResourceArchive initialParam1) {
                this.param0 = initialParam0;
                this.param1 = initialParam1;
                this.stackIn_2616_0 = null;
                this.stackIn_2616_1 = null;
                this.stackIn_2617_2 = null;
                this.stackIn_2625_0 = false;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                CachedArchiveSource.field_y = param1;
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "loginm3");
                if (var2 != null) {
                  AccountLookupText.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "loginm2");
                if (null != var2) {
                  BufferedRandomAccessFile.field_j = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "loginm1");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "idlemessage20min");
                if (null != var2) {
                  QuickChatPhrase.field_m = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "error_js5crc");
                if (null != var2) {
                  DualLinkNode.field_i = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "error_js5io");
                if (var2 != null) {
                  TilePathMinHeap.field_h = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "error_js5connect_full");
                if (null != var2) {
                  FrameClockAndArchiveSupport.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "error_js5connect");
                if (null != var2) {
                  NodeHashTableIterator.field_h = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "login_gameupdated");
                if (null != var2) {
                  WeightedCacheEntry.field_k = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_unable");
                if (var2 != null) {
                  RegistrationAgreementPane.field_C = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_ineligible");
                if (null != var2) {
                  ActiveCanvasSupport.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "usernameprompt");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "passwordprompt");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "andagainprompt");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "ticketing_read");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "ticketing_ignore");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "ticketing_oneunread");
                if (var2 != null) {
                  ChatAndAccountNameSupport.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "ticketing_xunread");
                if (null != var2) {
                  NetworkArchiveRequest.field_x = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "ticketing_gotowebsite");
                if (null != var2) {
                  CrossCheckboxPainter.field_p = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "ticketing_waitingformessages");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_chat_on");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_chat_friends");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_chat_off");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_chat_lobby");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_chat_public");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_chat_ignore");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_chat_tips");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_chat_game");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "mu_chat_private");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_x_entered_game");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_x_joined_your_game");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_x_entered_other_game");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "mu_x_left_lobby");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_x_lost_con");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_x_cannot_join_full");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_x_cannot_join_inprogress");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_x_declined_invite");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_x_withdrew_request");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_x_removed");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_x_dropped_out");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_entered_other_game");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_game_is_full");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "mu_game_has_started");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_you_declined_invite");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_invite_withdrawn");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_request_declined");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_request_withdrawn");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_all_players_have_left");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_lobby_name");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_lobby_rating");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_lobby_friend_add");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "mu_lobby_friend_rm");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_lobby_name_add");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_lobby_name_rm");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_lobby_location");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "mu_gamelist_all_games");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "mu_gamelist_status");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_gamelist_owner");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_gamelist_players");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_gamelist_avg_rating");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_gamelist_options");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_gamelist_elapsed_time");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_play_rated");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_create_unrated");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_options");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "mu_options_whocanjoin");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_options_players");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_options_dontmind");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_options_allow_spectate");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_options_ratedgametype");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "yes");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "no");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_invite_players");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "close");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "add_x_to_friends");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "add_x_to_ignore");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rm_x_from_friends");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rm_x_from_ignore");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "send_pm_to_x");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "send_qc_to_x");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "send_pm");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "invite_accept_xs_game");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "invite_decline_xs_game");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "join_xs_game");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "join_request_xs_game");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "join_withdraw_request_xs_game");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "mu_gameopt_kick_x_from_this_game");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_gameopt_withdraw_invite_to_x");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_gameopt_accept_x_into_game");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "mu_gameopt_reject_x_from_game");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_gameopt_invite_x_to_game");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "report_x_for_abuse");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "unable_to_send_message_password_a");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "unable_to_send_message_password_b");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_chat_lobby_show_all");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_chat_lobby_friends_only");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "mu_chat_lobby_friends");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "mu_chat_lobby_hide");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "mu_chat_game_show_all");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_chat_game_friends_only");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "mu_chat_game_friends");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_chat_game_hide");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_chat_pm_show_all");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "mu_chat_pm_friends_only");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_chat_pm_friends");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mu_chat_invisible_and_silent_mode");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "you_have_been_removed_from_xs_game");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "your_rating_is_x");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "you_are_on_x_server");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rated_game");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "unrated_game");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "rated_game_tips");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "searching_for_opponent_singular");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "searching_for_opponents_plural");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "find_opponent_singular");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "find_opponents_plural");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rated_game_tips_setup_singular");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "rated_game_tips_setup_plural");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "waiting_to_start_hint");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "your_game");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "game_full");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "join_requests_one");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "join_requests_many");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "xs_game");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "waiting_for_x_to_start_game");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "game_options_changed");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "players_x_of_y");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "message_lobby");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "quickchat_lobby");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "message_game");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "message_team");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "quickchat_game");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "kick");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "inviting_x");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "x_wants_to_join");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "accept");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "reject");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "invite");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "status_concluded");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "status_spectate");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "status_playing");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "status_join");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "status_private");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "status_full");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "players_in_game");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "you_are_invited_to_xs_game");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "asking_to_join_xs_game");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "who_can_join");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "you_can_join");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "you_can_ask_to_join");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "you_cannot_join_in_progress");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "you_can_spectate");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "you_can_not_spectate");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "spectate_xs_game");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "hide_players_in_xs_game");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "show_players_in_xs_game");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "connecting_to_friend_server_twoline");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "loading");
                if (var2 != null) {
                  AccountNameAndLevelPreviewSupport.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "offline");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "multiconst_invite_only");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "multiconst_clan");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "multiconst_friends");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "multiconst_similar_rating");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "multiconst_open");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "no_options_available");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "reportabuse");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "presstabtochat");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "pressf10toquickchat");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "dob_chatdisabled");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "dob_enterforchat");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "tab_hidechattemporarily");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "esc_cancelprivatemessage");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "esc_cancelthisline");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "privatequickchat_from_x");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "privatequickchat_to_x");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "privatechat_blankarea_explanation");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "publicchat_unavailable_ratedgame");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "privatechat_friend_offline");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "privatechat_friend_notlisted");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "chatviewscrolledup");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "thisisrunescapeclan");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "thisisrunescapeclan_notowner");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "runescapeclan");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rated_membersonly");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_membersonly");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_1moreratedgame");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "gameopt_moreratedgames");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_needrating");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_unratedonly");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_notunlocked");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_cannotbecombined1");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_cannotbecombined2");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_playernotmember");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "gameopt_younotmember");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "gameopt_playerneedsrating");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_youneedrating");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_playerneedsratedgames");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_youneedratedgames");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_playerneeds1ratedgame");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "gameopt_youneed1ratedgame");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_playerhasntunlocked");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_youhaventunlocked");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "gameopt_trychanging1");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_trychanging2");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "gameopt_needchanging1");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "gameopt_needchanging2");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_mightchange");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_playersdontqualify");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_playersdontqualify_selectgametab");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_unselectedoptions");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_pleaseselectoption1");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_pleaseselectoption2");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "gameopt_badnumplayers");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_inviteplayers_or_trychanging1");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_inviteplayers_or_trychanging2");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_novalidcombos");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameopt_pleasetrychanging");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "ra_title");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "ra_mutethisplayer");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "ra_suggestmute");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "ra_intro");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "ra_intro_no_name");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "ra_explanation");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rule_pillar_0");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "rule_0_0");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rule_0_1");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rule_0_2");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "rule_0_3");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rule_0_4");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "rule_0_5");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rule_pillar_1");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rule_1_0");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rule_1_1");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rule_1_2");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rule_1_3");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rule_1_4");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rule_pillar_2");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rule_2_0");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "rule_2_1");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rule_2_2");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "createafreeaccount");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "cancel");
                if (var2 != null) {
                  RegistrationAgreementPane.field_D = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "pleaselogintoplay");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "pleaselogin");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "pleaselogin_member");
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "invaliduserorpass");
                if (null != var2) {
                  UsernameLoginCredentials.field_e = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "pleasetryagain");
                if (null != var2) {
                  IntrusiveNodeHashTable.field_f = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "pleasereenterpass");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "playfreeversion");
                if (null != var2) {
                  StagedArchiveLoader.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "reloadgame");
                if (var2 != null) {
                  WhirlpoolHasher.field_n = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "toserverlist");
                if (null != var2) {
                  ThreeSliceButtonPainter.field_y = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "tocustomersupport");
                if (var2 != null) {
                  PendingLookupUpdate.field_k = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "changedisplayname");
                if (var2 != null) {
                  LoginCredentialKind.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "returntohomepage");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "justplay");
                if (var2 != null) {
                  BoundedRandomAccessFile.field_k = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "justplay_excl");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "login");
                if (null != var2) {
                  ByteArrayPoolSupport.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "goback");
                if (null != var2) {
                  SpritePaletteDecodeState.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "otheroptions");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "proceed");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "connectingtoserver");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "pleasewait");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "logging_in");
                if (var2 != null) {
                  ResourceArchive.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "reconnect");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "backtoerror");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "pleasecheckinternet");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "attemptingtoreconnect");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "connectionlost_reconnecting");
                if (var2 != null) {
                  TextFieldValidator.field_f = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "connectionlost_withreason");
                if (null != var2) {
                  AchievementNotification.field_g = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "passwordverificationrequired");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "invalidpass");
                if (var2 != null) {
                  IntrusiveDequeCursor.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "retry");
                if (null != var2) {
                  SpriteGeometry.field_l = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "back");
                if (var2 != null) {
                  WhirlpoolHasher.field_i = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "exitfullscreenmode");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "quittowebsite");
                if (var2 != null) {
                  RasterColorAndConnectionSupport.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "connectionrestored");
                if (null != var2) {
                  PcmOutputWorker.field_e = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "warning_ifyouquit");
                if (var2 != null) {
                  FrameClockAndArchiveSupport.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "warning_ifyouquitorleavepage");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "resubscribe_withoutlosing_fs");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "resubscribe_withoutlosing");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "customersupport_withoutlosing_fs");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "customersupport_withoutlosing");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "js5help_withoutlosing_fs");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "js5help_withoutlosing");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "checkinternet_withoutlosing_fs");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "checkinternet_withoutlosing");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_intro");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_sameaccounttip_unnamed");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "dateofbirthprompt");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "fetchingcountrylist");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "countryprompt");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "countrylisterror");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "theonlypersonalquestions");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "create_submittingdata");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "check");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_pleasechooseausername");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "create_usernameblurb");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "checkingavailability");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "checking");
                if (var2 != null) {
                  ArchiveSourceManager.field_g = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_namealreadytaken");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_sameaccounttip_named");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "create_nosuggestions");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_alternativelygoback");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_available");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "create_willnowshowtermsandconditions");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "fetchingterms");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "termserror");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_iagree");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_idisagree");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_pleasescrolldowntoaccept");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_linkaddress");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "openinpopupwindow");
                if (var2 != null) {
                  ConfirmedEmailAvailabilityValidator.field_p = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create");
                if (var2 != null) {
                  SoundCache.field_f = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_pleasechooseapassword");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_passwordblurb");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_nevergivepassword");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "creatingyouraccount");
                if (null != var2) {
                  ClientNetworkPump.field_f = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_youmustaccept");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_passwordsdifferent");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_success");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "day");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "month");
                if (param0 != 116) {
                  field_e = (GameConnectionPhase) null;
                }
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "year");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "monthnames,0");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.field_f[0] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "monthnames,1");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.field_f[1] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "monthnames,2");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_f[2] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "monthnames,3");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.field_f[3] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "monthnames,4");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_f[4] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "monthnames,5");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.field_f[5] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "monthnames,6");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.field_f[6] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, ChatAndAccountNameSupport.bitwiseXor((int) param0, -12485));
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "monthnames,7");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_f[7] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "monthnames,8");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_f[8] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "monthnames,9");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_f[9] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, ChatAndAccountNameSupport.bitwiseXor((int) param0, -12485));
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "monthnames,10");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_f[10] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "monthnames,11");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_f[11] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_welcome");
                if (var2 != null) {
                  AccountModalState.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_u13_welcome");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_createanaccount");
                if (var2 != null) {
                  ResourceArchive.field_h = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_username");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_displayname");
                if (var2 != null) {
                  ClientNetworkPump.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_password");
                if (var2 != null) {
                  TextFieldValidator.field_h = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "create_password_confirm");
                if (var2 != null) {
                  NineSliceFrame.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_email");
                if (null != var2) {
                  PendingServiceRequest.field_h = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_email_confirm");
                if (null != var2) {
                  SocketArchiveNetworkClient.field_u = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "create_age");
                if (var2 != null) {
                  ArchiveSourceManager.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_u13_email");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_u13_email_confirm");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "create_dob");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "create_country");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "create_alternatives_header");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_alternatives_select");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "create_suggestions");
                if (var2 != null) {
                  MouseWheelInput.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_more_suggestions");
                if (var2 != null) {
                  DropTargetWidgetContainer.field_B = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_select_alternative");
                if (null != var2) {
                  PcmOutputWorker.field_f = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_optin_news");
                if (null != var2) {
                  MenuPageTransitionSupport.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "create_agreeterms");
                if (var2 != null) {
                  AgeValidator.field_n = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "create_u13terms");
                if (var2 != null) {
                  DefencePlayerState.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "login_username_email");
                if (var2 != null) {
                  GzipDecompressor.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "login_username");
                if (var2 != null) {
                  StartupMesh.field_k = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "login_email");
                if (null != var2) {
                  BoundedRandomAccessFile.field_h = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "login_username_tooltip");
                if (var2 != null) {
                  MembershipArtworkSupport.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "login_password_tooltip");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "login_login_tooltip");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "login_create_tooltip");
                if (var2 != null) {
                  DialogMessagePane.field_J = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "login_justplay_tooltip");
                if (null != var2) {
                  ChatMessage.field_j = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "login_back_tooltip");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "login_no_displayname");
                if (var2 != null) {
                  AccountRegistrationPanel.field_A = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_username_tooltip");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_username_hint");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "create_displayname_tooltip");
                if (null != var2) {
                  MeshProjectionSupport.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_displayname_hint");
                if (var2 != null) {
                  GameMenuPage.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_password_tooltip");
                if (var2 != null) {
                  QuickChatParameterType.field_g = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_password_hint");
                if (var2 != null) {
                  field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_password_confirm_tooltip");
                if (var2 != null) {
                  LoginCredentialKind.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_email_tooltip");
                if (null != var2) {
                  GamePacketAndEffectsSupport.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_email_confirm_tooltip");
                if (var2 != null) {
                  AccountNameAvailabilityValidator.field_s = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_age_tooltip");
                if (null != var2) {
                  RememberedLoginMethod.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "create_optin_news_tooltip");
                if (var2 != null) {
                  OrbDefence.field_C = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_u13_email_tooltip");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_u13_email_confirm_tooltip");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_dob_tooltip");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "create_country_tooltip");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_optin_tooltip");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_continue");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_username_unavailable");
                if (var2 != null) {
                  TilePathCandidate.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "create_username_available");
                if (var2 != null) {
                  MenuPageState.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_alert_namelength");
                if (var2 != null) {
                  MembershipScreenshotPreview.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "create_alert_namechars");
                if (null != var2) {
                  NodeHashTableIterator.field_i = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_alert_nameleadingspace");
                if (null != var2) {
                  MembershipArtworkSupport.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "create_alert_doublespace");
                if (null != var2) {
                  IntrusiveDeque.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "create_alert_passchars");
                if (null != var2) {
                  DialogMessagePane.field_H = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_alert_passrepeated");
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_n = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_alert_passlength");
                if (null != var2) {
                  ModalDialog.field_F = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_alert_passcontainsname");
                if (null != var2) {
                  FixedPointCosineSupport.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_alert_passcontainsemail");
                if (null != var2) {
                  NodeHashTableIterator.field_f = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_alert_passcontainsname_partial");
                if (null != var2) {
                  ClientResourceSupport.field_f = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "create_alert_checkname");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_alert_invalidemail");
                if (var2 != null) {
                  HighscoreSubmission.field_j = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_alert_email_unavailable");
                if (var2 != null) {
                  LoginPanel.field_G = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_alert_invaliddate");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_alert_invalidage");
                if (var2 != null) {
                  RichTextWidget.field_L = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "create_alert_yearrange");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_alert_mismatch");
                if (var2 != null) {
                  TextHotspotBounds.field_i = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_passwordvalid");
                if (var2 != null) {
                  WhirlpoolHasher.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "create_emailvalid");
                if (null != var2) {
                  DebouncedFieldValidator.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "create_account_success");
                if (null != var2) {
                  RichTextLayout.field_m = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "invalid_name");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "cannot_add_yourself");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "unable_to_add_friend");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "unable_to_add_ignore");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "unable_to_delete_friend");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "unable_to_delete_ignore");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "friendlistfull");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "friendlistdupe");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "friendnotfound");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "ignorelistfull");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "ignorelistdupe");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "ignorenotfound");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "removeignorefirst");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "removefriendfirst");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "enterfriend_add");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "enterfriend_del");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "enterignore_add");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "enterignore_del");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "text_removed_from_game");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "text_lobby_pleaselogin_free");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "opengl");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "sse");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "purejava");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "waitingfor_graphics");
                if (null != var2) {
                  AlphaWidgetContainer.field_B = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "waitingfor_models");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "waitingfor_fonts");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "waitingfor_soundeffects");
                if (null != var2) {
                  HighscoreSubmission.field_u = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "waitingfor_music");
                if (null != var2) {
                  LoginDialogSupport.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "waitingfor_instruments");
                if (var2 != null) {
                  RasterColorAndConnectionSupport.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "waitingfor_levels");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "waitingfor_extradata");
                if (null != var2) {
                  ArchiveNetworkClient.field_i = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "waitingfor_languages");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "waitingfor_textures");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "waitingfor_animations");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "loading_graphics");
                if (var2 != null) {
                  SingleChildWidgetContainer.field_z = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "loading_models");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "loading_fonts");
                if (null != var2) {
                  TextFieldValidator.field_e = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "loading_soundeffects");
                if (null != var2) {
                  LookupResponseEntry.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "loading_music");
                if (null != var2) {
                  AchievementSubmission.field_l = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "loading_instruments");
                if (null != var2) {
                  UsernameLoginCredentials.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "loading_levels");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "loading_extradata");
                if (var2 != null) {
                  MeshMaterial.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "loading_languages");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "loading_textures");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "loading_animations");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "unpacking_graphics");
                if (var2 != null) {
                  IterableNodeHashTable.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "unpacking_models");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "unpacking_soundeffects");
                if (null != var2) {
                  WorldParticle.field_i = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "unpacking_music");
                if (var2 != null) {
                  FullscreenAndDialogSupport.field_e = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "unpacking_levels");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "unpacking_languages");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "unpacking_animations");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "unpacking_toolkit");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "instructions");
                if (var2 != null) {
                  RasterStateSnapshot.field_i = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "tutorial");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "playtutorial");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "sound_colon");
                if (var2 != null) {
                  StagedArchiveLoader.field_j = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "music_colon");
                if (null != var2) {
                  BoundedRandomAccessFile.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "fullscreen");
                if (null != var2) {
                  MusicPatchEnvelope.field_i = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "screensize");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "highscores");
                if (var2 != null) {
                  BoundedRandomAccessFile.field_f = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rankings");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "achievements");
                if (null != var2) {
                  WeightedCacheEntry.field_l = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "achievementsthisgame");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "achievementsthissession");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "watchintroduction");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "quit");
                if (var2 != null) {
                  PendingLookupUpdate.field_h = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "login_createaccount");
                if (null != var2) {
                  AchievementSubmission.field_j = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "tohighscores");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "returntomainmenu");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "returntopausemenu");
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "returntooptionsmenu_notpaused");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mainmenu");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "pausemenu");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "optionsmenu_notpaused");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "menu");
                if (null != var2) {
                  ArchiveProvider.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "selectlevel");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "nextlevel");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "startgame");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "newgame");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "resumegame");
                if (null != var2) {
                  HighscoreSubmission.field_s = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "resumetutorial");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "skip");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "skiptutorial");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "skipending");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "restartlevel");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "endtest");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "endgame");
                if (var2 != null) {
                  LogoRotationSupport.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "endtutorial");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "ok");
                if (null != var2) {
                  GameArchiveAndDisplayNameSupport.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "on");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "off");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "previous");
                if (var2 != null) {
                  AccountNameValidationResult.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "prev");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "next");
                if (var2 != null) {
                  AccountServiceResult.field_g = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "graphics_colon");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "hotseatmultiplayer");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "entermultiplayerlobby");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "singleplayergame");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "returntogame");
                if (var2 != null) {
                  SecondaryNodeDeque.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "endgameresign");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "offerdraw");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "canceldraw");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "acceptdraw");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "resign");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "returntolobby");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "cont");
                if (var2 != null) {
                  ModalDialogHost.field_C = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "continue_spectating");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "messages");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "graphics_fastest");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "graphics_medium");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "graphics_best");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "graphics_directx");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "graphics_opengl");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "graphics_java");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "graphics_quality_high");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "graphics_quality_low");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "graphics_mode");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "graphics_quality");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mode");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "quality");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "keys");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "objective");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "currentobjective");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "pressescforpausemenu");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "pressescforpausemenuortoskiptutorial");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "pressescforoptionsmenu_doesntpause");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "pressescforoptionsmenu_doesntpause_short");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "powerups");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "latestlevel_suffix");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "unreachedlevel_name");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "unreachedlevel_cannotplayreason");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "unreachedlevel_cannotplayreason_shorter");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "unreachedworld_cannotplayreason");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "memberslevel_name");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "memberslevel_cannotplayreason");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "membersworld_cannotplayreason");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "unreachedlevel_createtip");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "unreachedlevel_createtip_line1");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "unreachedlevel_createtip_line2");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "unreachedlevel_logintip");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "memberslevel_logintip");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "displayname_none");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "levelxofy1");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "levelxofy2");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "levelxofy");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "ingame_level");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mouseoveranicon");
                if (var2 != null) {
                  DefenceTileMap.field_f = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "notyetachieved");
                if (var2 != null) {
                  TimedIncomingPacket.field_k = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "achieved");
                if (var2 != null) {
                  BufferedSocket.field_g = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "orbpoints");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "orbcoins");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "orbpoints_colon");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "orbcoins_colon");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "achieved_colon_description");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "secretachievement");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "no_highscores");
                if (var2 != null) {
                  PcmOutputWorker.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "hs_name");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "hs_level");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "hs_fromlevel");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "hs_tolevel");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "hs_score");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "hs_end");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "ingame_score");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "score_colon");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "mp_leavegame");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_offerrematch");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "mp_offerrematch_unrated");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_acceptrematch");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_acceptrematch_unrated");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_cancelrematch");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_cancelrematch_unrated");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_rematchnewgame");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "mp_rematchnewgame_unrated");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_x_wantstodraw");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_x_offersrematch");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_x_offersrematch_unrated");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_youofferrematch");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_youofferrematch_unrated");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_youofferdraw");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_youresigned");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_youresigned_rematch");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_x_hasresignedandleft");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_x_hasresigned_rematch");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_x_hasresigned");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_x_hasleft");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_x_haswon");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_youhavewon");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_gamedrawn");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_timeremaining");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_x_turn");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_yourturn");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "gameover");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_hidechat");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_showchat_nounread");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_showchat_unread1");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mp_showchat_unread2");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "click_to_quickchat");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "autorespond");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "quickchat_help");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "quickchat_help_title");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "quickchat_shortcut_help,0");
                if (var2 != null) {
                  LoginPanel.field_B[0] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "quickchat_shortcut_help,1");
                if (null != var2) {
                  LoginPanel.field_B[1] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "quickchat_shortcut_help,2");
                if (var2 != null) {
                  LoginPanel.field_B[2] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "quickchat_shortcut_help,3");
                if (null != var2) {
                  LoginPanel.field_B[3] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "quickchat_shortcut_help,4");
                if (var2 != null) {
                  LoginPanel.field_B[4] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "quickchat_shortcut_help,5");
                if (null != var2) {
                  LoginPanel.field_B[5] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, ChatAndAccountNameSupport.bitwiseXor((int) param0, -12485));
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "quickchat_shortcut_keys,0");
                if (var2 != null) {
                  CheckboxWidget.field_N[0] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "quickchat_shortcut_keys,1");
                if (var2 != null) {
                  CheckboxWidget.field_N[1] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "quickchat_shortcut_keys,2");
                if (var2 != null) {
                  CheckboxWidget.field_N[2] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "quickchat_shortcut_keys,3");
                if (null != var2) {
                  CheckboxWidget.field_N[3] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "quickchat_shortcut_keys,4");
                if (var2 != null) {
                  CheckboxWidget.field_N[4] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "quickchat_shortcut_keys,5");
                if (var2 != null) {
                  CheckboxWidget.field_N[5] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "keychar_the_character_under_questionmark");
                if (null != var2) {
                  StagedArchiveLoader.decodeCp1252Byte(91, var2[0]);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rating_noratings");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rating_rating");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rating_played");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rating_won");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "rating_lost");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rating_drawn");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "benefits_fullscreen");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "benefits_noadverts");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "benefits_price");
                if (var2 != null) {
                  BitPacketBuffer.field_n = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "members_expansion_benefits,0");
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_v[0] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "members_expansion_benefits,1");
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_v[1] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "members_expansion_benefits,2");
                if (null != var2) {
                  SocketArchiveNetworkClient.field_v[2] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "members_expansion_price_top");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "members_expansion_price_bottom");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "reconnect_lost_seq,0");
                if (null != var2) {
                  LoginFormAndWidgetSupport.field_b[0] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "reconnect_lost_seq,1");
                if (var2 != null) {
                  LoginFormAndWidgetSupport.field_b[1] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "reconnect_lost_seq,2");
                if (var2 != null) {
                  LoginFormAndWidgetSupport.field_b[2] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "reconnect_lost_seq,3");
                if (var2 != null) {
                  LoginFormAndWidgetSupport.field_b[3] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "reconnect_lost");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "reconnect_restored");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "reconnect_please_check");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "reconnect_wait");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "reconnect_retry");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "reconnect_resume");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "reconnect_or");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "reconnect_exitfs");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "reconnect_exitfs_quit");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "reconnect_quit");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "reconnect_check_fs");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "reconnect_check_nonfs");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "fs_accept_beforeaccept");
                if (null != var2) {
                  WidgetStyleLayer.field_g = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "fs_button_accept");
                if (null != var2) {
                  StrongCacheEntry.field_s = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "fs_accept_afteraccept");
                if (var2 != null) {
                  UsernameLoginCredentials.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "fs_button_cancel");
                if (null != var2) {
                  PendingValueRequest.field_k = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "fs_accept_aftercancel");
                if (var2 != null) {
                  RichTextWidget.field_J = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "fs_accept_countdown_sing");
                if (null != var2) {
                  MidiNoteMask.field_f = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "fs_accept_countdown_pl");
                if (var2 != null) {
                  GameArchiveAndDisplayNameSupport.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "fs_nonmember");
                if (var2 != null) {
                  DequeWidgetContainer.field_y = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "fs_button_close");
                if (null != var2) {
                  GameSocketAndNoticeTextSupport.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "fs_button_members");
                if (null != var2) {
                  GameSocketState.field_f = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "fs_unavailable");
                if (var2 != null) {
                  ClientResourceSupport.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "fs_unavailable_try_signed_applet");
                if (var2 != null) {
                  StripedProgressWidget.field_C = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "fs_focus");
                if (var2 != null) {
                  FocusedCheckboxPainter.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "fs_focus_or_resolution");
                if (var2 != null) {
                  AccountRequestState.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "fs_timeout");
                if (null != var2) {
                  AppletSessionCookieSupport.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "fs_button_tryagain");
                if (null != var2) {
                  ArchiveNetworkClient.field_o = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "graphics_ui_fs_countdown");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mb_caption_title");
                if (var2 != null) {
                  FrameTimer.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mb_including_gamename");
                if (null != var2) {
                  ValidatedTextField.field_U = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mb_full_access_1");
                if (var2 != null) {
                  AccountServiceResult.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mb_full_access_2");
                if (var2 != null) {
                  ReflectionCheckRequest.field_p = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "mb_achievement_count_1");
                if (null != var2) {
                  FullscreenFocusCanvas.field_g = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "mb_achievement_count_2");
                if (null != var2) {
                  FriendListAndLoginState.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mb_exclusive_1");
                if (null != var2) {
                  FriendLookupAndAwardSupport.field_d = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mb_exclusive_2");
                if (var2 != null) {
                  DropTargetWidgetContainer.field_E = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "me_extra_benefits");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "hs_friend_tip");
                if (var2 != null) {
                  LabeledWidgetContainer.field_L = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "hs_friend_tip_multi");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "hs_mode_name,0");
                if (null != var2) {
                  PasswordTextPainter.field_w[0] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "hs_mode_name,1");
                if (var2 != null) {
                  PasswordTextPainter.field_w[1] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "hs_mode_name,2");
                if (var2 != null) {
                  PasswordTextPainter.field_w[2] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rating_mode_name,0");
                if (null != var2) {
                  ClientFontResources.field_e[0] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "rating_mode_name,1");
                if (var2 != null) {
                  ClientFontResources.field_e[1] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "rating_mode_long_name,0");
                if (var2 != null) {
                  ResizableModalDialog.field_J[0] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "rating_mode_long_name,1");
                if (var2 != null) {
                  ResizableModalDialog.field_J[1] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "graphics_config_fixed_size");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 ^ -12485);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "graphics_config_resizable");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "graphics_config_fullscreen");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "graphics_config_done");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "graphics_config_apply");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "graphics_config_title");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "graphics_config_instruction");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "graphics_config_need_memory");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "pleasewait_dotdotdot");
                if (null != var2) {
                  FrameClockAndArchiveSupport.field_f = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "serviceunavailable");
                if (null != var2) {
                  CredentialPacketBuffer.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "createtouse");
                if (var2 != null) {
                  GameArchiveAndDisplayNameSupport.field_a = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "achievementsoffline");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "warning");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "DEFAULT_PLAYER_NAME");
                if (var2 != null) {
                  DialogMessagePane.field_F = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin1");
                if (null != var2) {
                  RasterBuffer.field_b = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin2,1");
                if (var2 != null) {
                  NineSliceFrame.field_a[1] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, ChatAndAccountNameSupport.bitwiseXor((int) param0, -12485));
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin2,2");
                if (null != var2) {
                  NineSliceFrame.field_a[2] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin2,3");
                if (null != var2) {
                  NineSliceFrame.field_a[3] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin2,4");
                if (null != var2) {
                  NineSliceFrame.field_a[4] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin2,5");
                if (var2 != null) {
                  NineSliceFrame.field_a[5] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin2,6");
                if (null != var2) {
                  NineSliceFrame.field_a[6] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "mustlogin2,7");
                if (var2 != null) {
                  NineSliceFrame.field_a[7] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin3,1");
                if (var2 != null) {
                  InteractiveWidget.field_E[1] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "mustlogin3,2");
                if (null != var2) {
                  InteractiveWidget.field_E[2] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, ChatAndAccountNameSupport.bitwiseXor((int) param0, -12485));
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin3,3");
                if (null != var2) {
                  InteractiveWidget.field_E[3] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin3,4");
                if (var2 != null) {
                  InteractiveWidget.field_E[4] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, ChatAndAccountNameSupport.bitwiseXor((int) param0, -12485));
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin3,5");
                if (var2 != null) {
                  InteractiveWidget.field_E[5] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, ChatAndAccountNameSupport.bitwiseXor((int) param0, -12485));
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "mustlogin3,6");
                if (null != var2) {
                  InteractiveWidget.field_E[6] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin3,7");
                if (null != var2) {
                  InteractiveWidget.field_E[7] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
            }
            void loadLoginPromptsAndSubscriptionText() throws java.lang.RuntimeException {
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "discard");
                if (var2 != null) {
                  AccountModalState.field_c = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin4,1");
                if (null != var2) {
                  AccountLookupText.field_d[1] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin4,2");
                if (null != var2) {
                  AccountLookupText.field_d[2] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin4,3");
                if (var2 != null) {
                  AccountLookupText.field_d[3] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "mustlogin4,4");
                if (var2 != null) {
                  AccountLookupText.field_d[4] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin4,5");
                if (null != var2) {
                  AccountLookupText.field_d[5] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, ChatAndAccountNameSupport.bitwiseXor((int) param0, -12485));
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin4,6");
                if (var2 != null) {
                  AccountLookupText.field_d[6] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "mustlogin4,7");
                if (null != var2) {
                  AccountLookupText.field_d[7] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin_notloggedin");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin_alternate,1");
                if (null != var2) {
                  RasterStateSnapshot.field_r[1] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin_alternate,2");
                if (null != var2) {
                  RasterStateSnapshot.field_r[2] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "mustlogin_alternate,3");
                if (null != var2) {
                  RasterStateSnapshot.field_r[3] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin_alternate,4");
                if (var2 != null) {
                  RasterStateSnapshot.field_r[4] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 + 15020, "mustlogin_alternate,5");
                if (var2 != null) {
                  RasterStateSnapshot.field_r[5] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin_alternate,6");
                if (var2 != null) {
                  RasterStateSnapshot.field_r[6] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "mustlogin_alternate,7");
                if (var2 != null) {
                  RasterStateSnapshot.field_r[7] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "subscription_cost_monthly,0");
                if (var2 != null) {
                  ClientNoticeText.field_b[0] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "subscription_cost_monthly,1");
                if (null != var2) {
                  ClientNoticeText.field_b[1] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "subscription_cost_monthly,2");
                if (null != var2) {
                  ClientNoticeText.field_b[2] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "subscription_cost_monthly,3");
                if (var2 != null) {
                  ClientNoticeText.field_b[3] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, param0 - 12581);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "subscription_cost_monthly,4");
                if (var2 != null) {
                  ClientNoticeText.field_b[4] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "subscription_cost_monthly,5");
                if (null != var2) {
                  ClientNoticeText.field_b[5] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "subscription_cost_monthly,6");
                if (null != var2) {
                  ClientNoticeText.field_b[6] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "subscription_cost_monthly,7");
                if (var2 != null) {
                  ClientNoticeText.field_b[7] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "subscription_cost_monthly,8");
                if (var2 != null) {
                  ClientNoticeText.field_b[8] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "subscription_cost_monthly,9");
                if (null != var2) {
                  ClientNoticeText.field_b[9] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "subscription_cost_monthly,10");
                if (null != var2) {
                  ClientNoticeText.field_b[10] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "subscription_cost_monthly,11");
                if (null != var2) {
                  ClientNoticeText.field_b[11] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, ChatAndAccountNameSupport.bitwiseXor((int) param0, -12485));
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(param0 ^ 15188, "subscription_cost_monthly,12");
                if (null != var2) {
                  ClientNoticeText.field_b[12] = ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                var2 = CrossfadingMidiPcmStream.readNamedLoginTextResource(15136, "sentence_separator");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.decodeCp1252Bytes(var2, -12465);
                }
                CachedArchiveSource.field_y = null;
            }
            void run() {
                var3 = OrbDefence.field_D ? 1 : 0;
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
                  stackIn_2616_0 = (RuntimeException) (var2_ref);
                  stackIn_2616_1 = new StringBuilder().append("lm.D(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_2617_2 = "null";
                  } else {
                    stackIn_2617_2 = "{...}";
                  }
                  throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_2616_0), ((StringBuilder) (Object) stackIn_2616_1).append(stackIn_2617_2).append(')').toString());
                }
                if (var3 != 0) {
                  stackIn_2625_0 = (!GameAppletShell.field_e);
                  GameAppletShell.field_e = stackIn_2625_0;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    final static RgbSprite[] buildDecodedBitmapSprites(int param0) {
        RgbSprite[] var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        byte[] var4 = null;
        int[] var5 = null;
        int var6 = 0;
        int var7 = 0;
        int stackIn_15_0 = 0;
        RgbSprite[] stackIn_16_0 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = OrbDefence.field_D ? 1 : 0;
        try {
          var1 = new RgbSprite[DialogMessagePane.field_K];
          var2 = 0;
          if (param0 >= -97) {
            field_f = (BitmapFont) null;
          }
          scanLoop1: while (true) {
            if (DialogMessagePane.field_K > var2) {
              var3 = SpriteFrameWidths.field_b[var2] * FullscreenAndDialogSupport.field_a[var2];
              var4 = IndexedSpritePixelPlanes.field_a[var2];
              var5 = new int[var3];
              stackIn_15_0 = 0;
              if (var7 != 0) {
                break scanLoop1;
              }
              var6 = stackIn_15_0;
              while (var3 > var6) {
                var5[var6] = WhirlpoolHasher.field_g[EditableTextField.bitwiseAnd(255, (int) var4[var6])];
                var6++;
              }
              var1[var2] = new RgbSprite(ModalDialog.field_B, MusicPatchNode.field_r, ClientFontResources.field_g[var2], SpriteDecodeOffsetsAndPlatformState.field_a[var2], SpriteFrameWidths.field_b[var2], FullscreenAndDialogSupport.field_a[var2], var5);
              var2++;
              continue scanLoop1;
            }
            stackIn_15_0 = -125;
            break;
          }
          ProxySocketConnector.clearIndexedSpriteDecodeBuffersWithIntGuard(stackIn_15_0);
          stackIn_16_0 = var1;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var1_ref), "lm.C(" + param0 + ')');
        }
    }

    final static AccountLookupText createAccountNameLookupText(int param0) {
        RuntimeException var1 = null;
        AccountLookupText stackIn_4_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 32018) {
            field_e = (GameConnectionPhase) null;
          }
          stackIn_4_0 = new AccountLookupText(KeyboardListener.getAccountLookupIdentifier(-60), TextFieldValidator.isAccountNameCheckPending(2));
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var1), "lm.B(" + param0 + ')');
        }
    }

    public static void clearGameResourceReferences(int param0) {
        if (param0 != 5) {
          return;
        }
        try {
          field_b = null;
          field_f = null;
          field_e = null;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "lm.E(" + param0 + ')');
        }
    }

    static {
        field_a = -1;
        field_b = "Passwords must be between 5 and 20 letters and numbers";
        field_e = new GameConnectionPhase();
    }
}
