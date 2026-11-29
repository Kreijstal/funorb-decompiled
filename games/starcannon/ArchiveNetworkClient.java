/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

abstract class ArchiveNetworkClient {
    SecondaryNodeQueueWithCursor field_m;
    static WidgetThemeAndAccountAlphabet field_j;
    static int field_n;
    static int field_h;
    static String field_c;
    SecondaryNodeQueueWithCursor field_i;
    SecondaryNodeQueueWithCursor field_o;
    SecondaryNodeQueueWithCursor field_k;
    PacketBuffer field_g;
    long field_e;
    int field_l;
    byte field_b;
    PacketBuffer field_f;
    volatile int field_d;
    volatile int field_p;
    NetworkArchiveRequest field_a;

    final int getPrefetchRequestCount(byte param0) {
        RuntimeException var2 = null;
        int stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -79) {
            this.field_o = (SecondaryNodeQueueWithCursor) null;
          }
          stackIn_4_0 = this.field_o.size((byte) 122) + this.field_k.size((byte) 126);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "eh.M(" + param0 + ')');
        }
    }

    abstract void resetAfterValidationFailure(byte param0);

    final static boolean isAsciiLetter(char param0, boolean param1) {
        RuntimeException var2 = null;
        boolean stackIn_16_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            ArchiveNetworkClient.isAsciiLetter('￣', true);
          }
          stackIn_16_0 = ((!(param0 < 65) &&
            !(param0 > 90)) ||
            (!(97 > param0) &&
            !(param0 > 122)));
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "eh.K(" + param0 + ',' + param1 + ')');
        }
    }

    final boolean isPriorityQueueFull(byte param0) {
        RuntimeException var2 = null;
        boolean stackIn_7_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 > -35) {
            this.isPrefetchQueueFull((byte) -32);
          }
          stackIn_7_0 = !(20 > this.getPriorityRequestCount((byte) -116));
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "eh.A(" + param0 + ')');
        }
    }

    final NetworkArchiveRequest enqueueRequest(int param0, int param1, int param2, boolean param3, byte param4) {
        long var6_long = 0L;
        NetworkArchiveRequest var8 = null;
        NetworkArchiveRequest stackIn_17_0 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        try {
          var6_long = ((long)param0 << 32) + (long)param1;
          var8 = new NetworkArchiveRequest();
          var8.field_w = param4;
          var8.field_o = param3;
          if (param2 != -28612) {
            ArchiveNetworkClient.clearArchiveClientReferences((byte) -10);
          }
          var8.field_j = var6_long;
          if (param3) {
            if (20 <= this.getPriorityRequestCount((byte) -127)) {
              throw new RuntimeException();
            }
            this.field_m.addLast(param2 + 50809, var8);
          } else {
            if (this.getPrefetchRequestCount((byte) -79) >= 20) {
              throw new RuntimeException();
            }
            this.field_o.addLast(param2 + 50809, var8);
          }
          stackIn_17_0 = var8;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var6), "eh.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    abstract void close(int param0);

    final static void loadSharedInterfaceText(byte param0, ResourceArchive param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2625_0;
            StringBuilder stackIn_2625_1;
            String stackIn_2626_2;
            boolean stackIn_2634_0;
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
                CheckMarkBoxRenderer.field_a = param1;
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("loginm3", param0 - 167);
                if (var2 != null) {
                  ArchiveProvider.field_g = DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("loginm2", 86);
                if (var2 != null) {
                  ReflectionCheckRequest.field_o = DualLinkNode.decodeCp1252Bytes(param0 + 52, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("loginm1", param0 + 54);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("idlemessage20min", -78);
                if (null != var2) {
                  AccountSessionAndAchievementIconState.field_e = DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                if (param0 != 63) {
                  field_h = 25;
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("error_js5crc", param0 ^ 73);
                if (var2 != null) {
                  SecondaryNodeDequeIterator.field_g = DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("error_js5io", -78);
                if (null != var2) {
                  PlayfieldEffect.field_m = DualLinkNode.decodeCp1252Bytes(param0 ^ 71, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("error_js5connect_full", 97);
                if (var2 != null) {
                  RegistrationAndArchiveErrorText.field_d = DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("error_js5connect", -112);
                if (var2 != null) {
                  ReflectionReplyAndUiResources.field_g = DualLinkNode.decodeCp1252Bytes(param0 + 51, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("login_gameupdated", 88);
                if (null != var2) {
                  WeightedCacheEntry.field_n = DualLinkNode.decodeCp1252Bytes(param0 + 60, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_unable", param0 ^ 73);
                if (null != var2) {
                  DequeWidgetContainer.field_x = DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_ineligible", 97);
                if (var2 != null) {
                  KeyboardInput.field_d = DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("usernameprompt", -107);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("passwordprompt", -56);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("andagainprompt", -91);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("ticketing_read", param0 + 6);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("ticketing_ignore", param0 - 185);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("ticketing_oneunread", -108);
                if (null != var2) {
                  ArchiveDataAndUnreadMessageState.field_j = DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("ticketing_xunread", 90);
                if (var2 != null) {
                  InteractiveWidget.field_x = DualLinkNode.decodeCp1252Bytes(param0 + 56, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("ticketing_gotowebsite", -106);
                if (null != var2) {
                  BufferedSocket.field_f = DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("ticketing_waitingformessages", -33);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_chat_on", param0 ^ 97);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_chat_friends", -121);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_chat_off", 85);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_chat_lobby", 74);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_chat_public", param0 - 103);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_chat_ignore", -62);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_chat_tips", param0 + 10);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_chat_game", param0 + 19);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_chat_private", 123);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_x_entered_game", 60);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_x_joined_your_game", param0 - 145);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_x_entered_other_game", 124);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_x_left_lobby", -98);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 53, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_x_lost_con", param0 ^ -93);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 61, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_x_cannot_join_full", 64);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_x_cannot_join_inprogress", 109);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(125, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_x_declined_invite", param0 - 135);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_x_withdrew_request", param0 ^ -3);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 77, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_x_removed", param0 ^ 7);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 61, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_x_dropped_out", -122);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_entered_other_game", 92);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 58, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_game_is_full", -35);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_game_has_started", 77);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_you_declined_invite", -74);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_invite_withdrawn", -109);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_request_declined", 62);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 54, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_request_withdrawn", 73);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_all_players_have_left", param0 ^ 0);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_lobby_name", -114);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 52, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_lobby_rating", 92);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 67, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_lobby_friend_add", -117);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_lobby_friend_rm", 75);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_lobby_name_add", 63);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 56, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_lobby_name_rm", param0 ^ -122);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_lobby_location", -101);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_gamelist_all_games", param0 - 7);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_gamelist_status", param0 ^ 124);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_gamelist_owner", 108);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_gamelist_players", 57);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_gamelist_avg_rating", param0 ^ -97);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_gamelist_options", 121);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_gamelist_elapsed_time", 64);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 77, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_play_rated", 88);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 72, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_create_unrated", -43);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 57, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_options", -97);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 53, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_options_whocanjoin", 125);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_options_players", param0 + 19);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_options_dontmind", 79);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_options_allow_spectate", -38);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_options_ratedgametype", param0 ^ -32);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("yes", 71);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("no", 75);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 65, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_invite_players", param0 ^ 118);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("close", 68);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("add_x_to_friends", param0 + 50);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 67, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("add_x_to_ignore", 62);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rm_x_from_friends", -115);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rm_x_from_ignore", -58);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 78, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("send_pm_to_x", param0 - 160);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 67, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("send_qc_to_x", -115);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("send_pm", -52);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("invite_accept_xs_game", -63);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("invite_decline_xs_game", param0 + 53);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("join_xs_game", param0 - 166);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("join_request_xs_game", -38);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 51, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("join_withdraw_request_xs_game", 58);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 72, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_gameopt_kick_x_from_this_game", 127);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_gameopt_withdraw_invite_to_x", 100);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_gameopt_accept_x_into_game", param0 - 134);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 73, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_gameopt_reject_x_from_game", -53);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 51, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_gameopt_invite_x_to_game", -96);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 61, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("report_x_for_abuse", param0 - 124);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 71, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unable_to_send_message_password_a", -35);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unable_to_send_message_password_b", -89);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_chat_lobby_show_all", -58);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_chat_lobby_friends_only", -87);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_chat_lobby_friends", 111);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_chat_lobby_hide", 76);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 52, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_chat_game_show_all", -38);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_chat_game_friends_only", -124);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_chat_game_friends", -45);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_chat_game_hide", param0 - 149);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_chat_pm_show_all", 112);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 63, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_chat_pm_friends_only", 82);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 49, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_chat_pm_friends", -72);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mu_chat_invisible_and_silent_mode", 91);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("you_have_been_removed_from_xs_game", 92);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("your_rating_is_x", -82);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("you_are_on_x_server", 66);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rated_game", 65);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unrated_game", param0 ^ 112);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rated_game_tips", param0 ^ 73);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("searching_for_opponent_singular", -127);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 57, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("searching_for_opponents_plural", param0 ^ 101);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("find_opponent_singular", -89);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("find_opponents_plural", param0 ^ 0);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rated_game_tips_setup_singular", -94);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rated_game_tips_setup_plural", 74);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("waiting_to_start_hint", 58);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("your_game", -103);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("game_full", -118);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("join_requests_one", -125);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("join_requests_many", param0 ^ 71);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 79, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("xs_game", 80);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("waiting_for_x_to_start_game", -85);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 73, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("game_options_changed", -122);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("players_x_of_y", 84);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("message_lobby", 57);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("quickchat_lobby", -60);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 51, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("message_game", -58);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("message_team", param0 + 39);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("quickchat_game", -34);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("kick", -107);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("inviting_x", param0 ^ -23);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("x_wants_to_join", 111);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("accept", -101);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("reject", param0 - 101);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("invite", param0 + 47);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("status_concluded", 93);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("status_spectate", -81);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("status_playing", 62);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("status_join", param0 ^ 87);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("status_private", 71);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("status_full", -86);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 67, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("players_in_game", -123);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("you_are_invited_to_xs_game", -111);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 61, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("asking_to_join_xs_game", 106);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("who_can_join", 88);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 64, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("you_can_join", 91);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("you_can_ask_to_join", -111);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("you_cannot_join_in_progress", -84);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("you_can_spectate", param0 ^ 92);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 55, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("you_can_not_spectate", -48);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("spectate_xs_game", 106);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("hide_players_in_xs_game", 110);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("show_players_in_xs_game", param0 ^ 114);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("connecting_to_friend_server_twoline", param0 - 144);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("loading", 75);
                if (null != var2) {
                  ValidationStatusWidget.field_J = DualLinkNode.decodeCp1252Bytes(param0 + 53, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("offline", -65);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("multiconst_invite_only", 116);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("multiconst_clan", 105);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("multiconst_friends", -108);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("multiconst_similar_rating", -56);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 53, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("multiconst_open", -54);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 69, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("no_options_available", 58);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("reportabuse", param0 - 95);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("presstabtochat", -105);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("pressf10toquickchat", param0 ^ 74);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("dob_chatdisabled", 125);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 59, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("dob_enterforchat", 77);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("tab_hidechattemporarily", param0 ^ -70);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("esc_cancelprivatemessage", 103);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 75, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("esc_cancelthisline", -123);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 56, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("privatequickchat_from_x", 59);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("privatequickchat_to_x", -113);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("privatechat_blankarea_explanation", -46);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 57, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("publicchat_unavailable_ratedgame", 123);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("privatechat_friend_offline", -96);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("privatechat_friend_notlisted", -43);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("chatviewscrolledup", param0 ^ 68);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("thisisrunescapeclan", -127);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 56, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("thisisrunescapeclan_notowner", -92);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("runescapeclan", -82);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 58, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rated_membersonly", param0 ^ -102);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_membersonly", 57);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_1moreratedgame", param0 ^ 118);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 73, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_moreratedgames", 111);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_needrating", 87);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_unratedonly", 120);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_notunlocked", -124);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 64, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_cannotbecombined1", param0 ^ -76);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 69, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_cannotbecombined2", 119);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_playernotmember", -63);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 56, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_younotmember", 65);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 73, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_playerneedsrating", 90);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_youneedrating", param0 + 21);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_playerneedsratedgames", 71);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_youneedratedgames", -42);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 49, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_playerneeds1ratedgame", -114);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 61, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_youneed1ratedgame", -123);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_playerhasntunlocked", -61);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_youhaventunlocked", 104);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 56, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_trychanging1", param0 + 49);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_trychanging2", -128);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_needchanging1", 124);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_needchanging2", 72);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_mightchange", param0 ^ 73);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_playersdontqualify", 97);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(125, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_playersdontqualify_selectgametab", -50);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_unselectedoptions", 104);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_pleaseselectoption1", 121);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_pleaseselectoption2", -102);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_badnumplayers", 125);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_inviteplayers_or_trychanging1", -117);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 71, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_inviteplayers_or_trychanging2", 67);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(125, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_novalidcombos", param0 ^ -3);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameopt_pleasetrychanging", 119);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("ra_title", 123);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 75, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("ra_mutethisplayer", param0 ^ 71);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("ra_suggestmute", 90);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 67, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("ra_intro", 118);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("ra_intro_no_name", 66);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("ra_explanation", -97);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rule_pillar_0", -113);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rule_0_0", -32);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rule_0_1", 75);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(125, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rule_0_2", 120);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rule_0_3", param0 ^ 112);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rule_0_4", -95);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 60, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rule_0_5", 71);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rule_pillar_1", -121);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rule_1_0", param0 - 4);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 54, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rule_1_1", -68);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(125, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rule_1_2", 71);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rule_1_3", param0 - 95);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 72, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rule_1_4", -91);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 75, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rule_pillar_2", -39);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rule_2_0", -86);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rule_2_1", 75);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(125, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rule_2_2", -125);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 62, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("createafreeaccount", 104);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 74, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("cancel", 106);
                if (var2 != null) {
                  QuickChatDefinitionCache.field_d = DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("pleaselogintoplay", 59);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("pleaselogin", 98);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("pleaselogin_member", -111);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("invaliduserorpass", 79);
                if (var2 != null) {
                  NetworkGameClient.field_k = DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("pleasetryagain", 68);
                if (null != var2) {
                  MenuScreen.field_k = DualLinkNode.decodeCp1252Bytes(param0 + 54, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("pleasereenterpass", param0 - 107);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("playfreeversion", -70);
                if (null != var2) {
                  LoginCredentialType.field_d = DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("reloadgame", -97);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_i = DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("toserverlist", 99);
                if (null != var2) {
                  SingleChildWidgetContainer.field_u = DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("tocustomersupport", 122);
                if (var2 != null) {
                  InteractiveWidget.field_w = DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("changedisplayname", param0 - 123);
                if (null != var2) {
                  GuestPlayConfirmationForm.field_B = DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("returntohomepage", param0 ^ -111);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("justplay", 72);
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                if (null != var2) {
                  LoginPanel.field_E = DualLinkNode.decodeCp1252Bytes(param0 ^ 64, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("justplay_excl", param0 - 103);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("login", -126);
                if (null != var2) {
                  LoginCredentialType.field_l = DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("goback", -124);
                if (null != var2) {
                  Bzip2State.field_v = DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("otheroptions", param0 + 1);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("proceed", -32);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("connectingtoserver", 112);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("pleasewait", 111);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("logging_in", -107);
                if (var2 != null) {
                  LoginScreenState.field_c = DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("reconnect", param0 ^ 118);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 65, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("backtoerror", -109);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("pleasecheckinternet", -73);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("attemptingtoreconnect", 98);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("connectionlost_reconnecting", -42);
                if (null != var2) {
                  SpriteState.field_n = DualLinkNode.decodeCp1252Bytes(param0 ^ 67, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("connectionlost_withreason", -104);
                if (null != var2) {
                  RankedRowsAndReconnectState.field_b = DualLinkNode.decodeCp1252Bytes(param0 ^ 77, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("passwordverificationrequired", -104);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("invalidpass", -101);
                if (null != var2) {
                  PasswordErrorAndFrameResources.field_b = DualLinkNode.decodeCp1252Bytes(param0 ^ 79, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("retry", param0 ^ -124);
                if (var2 != null) {
                  LoginIdentifier.field_g = DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("back", -53);
                if (null != var2) {
                  InteractiveWidget.field_t = DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("exitfullscreenmode", 126);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("quittowebsite", -73);
                if (var2 != null) {
                  KeyboardInput.field_b = DualLinkNode.decodeCp1252Bytes(param0 ^ 69, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("connectionrestored", 71);
                if (null != var2) {
                  ConfirmedEmailAvailabilityValidator.field_p = DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("warning_ifyouquit", -71);
                if (null != var2) {
                  ModalDialog.field_B = DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("warning_ifyouquitorleavepage", -123);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 64, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("resubscribe_withoutlosing_fs", 86);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("resubscribe_withoutlosing", param0 ^ -78);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 71, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("customersupport_withoutlosing_fs", 95);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 67, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("customersupport_withoutlosing", 70);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(125, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("js5help_withoutlosing_fs", param0 ^ -24);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("js5help_withoutlosing", -90);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 56, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("checkinternet_withoutlosing_fs", 115);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("checkinternet_withoutlosing", -91);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_intro", 87);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 61, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_sameaccounttip_unnamed", 113);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("dateofbirthprompt", 125);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("fetchingcountrylist", -126);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 64, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("countryprompt", -92);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("countrylisterror", param0 ^ 127);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("theonlypersonalquestions", 111);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_submittingdata", 96);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("check", -53);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_pleasechooseausername", -33);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_usernameblurb", param0 + 24);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("checkingavailability", param0 - 186);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 64, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("checking", -76);
                if (null != var2) {
                  ArchiveConnectionAndLogoAudioSupport.field_b = DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_namealreadytaken", param0 - 180);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_sameaccounttip_named", 68);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_nosuggestions", -68);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_alternativelygoback", param0 ^ -77);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_available", 100);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 78, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_willnowshowtermsandconditions", param0 ^ 102);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 73, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("fetchingterms", -38);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 52, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("termserror", -125);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(125, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_iagree", -119);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_idisagree", param0 ^ 101);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_pleasescrolldowntoaccept", 109);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_linkaddress", 58);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("openinpopupwindow", param0 - 151);
                if (null != var2) {
                  PasswordHintAndPopupResources.field_b = DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create", 74);
                if (var2 != null) {
                  MouseInput.field_a = DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_pleasechooseapassword", -57);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_passwordblurb", -38);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 72, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_nevergivepassword", -78);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(125, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("creatingyouraccount", param0 ^ 73);
                if (null != var2) {
                  AccountCreationPhaseAndText.field_a = DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_youmustaccept", 100);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_passwordsdifferent", -61);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(125, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_success", -104);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("day", param0 + 33);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("month", param0 ^ -110);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("year", 110);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("monthnames,0", -89);
                if (var2 != null) {
                  CalendarAndArchiveResources.field_b[0] = DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("monthnames,1", 89);
                if (null != var2) {
                  CalendarAndArchiveResources.field_b[1] = DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("monthnames,2", 97);
                if (null != var2) {
                  CalendarAndArchiveResources.field_b[2] = DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("monthnames,3", -41);
                if (null != var2) {
                  CalendarAndArchiveResources.field_b[3] = DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("monthnames,4", -32);
                if (null != var2) {
                  CalendarAndArchiveResources.field_b[4] = DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("monthnames,5", -82);
                if (var2 != null) {
                  CalendarAndArchiveResources.field_b[5] = DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("monthnames,6", -126);
                if (null != var2) {
                  CalendarAndArchiveResources.field_b[6] = DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("monthnames,7", -125);
                if (null != var2) {
                  CalendarAndArchiveResources.field_b[7] = DualLinkNode.decodeCp1252Bytes(FullscreenCountdownAndTooltipState.bitwiseXor((int) param0, 74), var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("monthnames,8", 98);
                if (var2 != null) {
                  CalendarAndArchiveResources.field_b[8] = DualLinkNode.decodeCp1252Bytes(FullscreenCountdownAndTooltipState.bitwiseXor((int) param0, 64), var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("monthnames,9", param0 - 130);
                if (var2 != null) {
                  CalendarAndArchiveResources.field_b[9] = DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("monthnames,10", param0 + 22);
                if (var2 != null) {
                  CalendarAndArchiveResources.field_b[10] = DualLinkNode.decodeCp1252Bytes(param0 + 54, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("monthnames,11", 77);
                if (null != var2) {
                  CalendarAndArchiveResources.field_b[11] = DualLinkNode.decodeCp1252Bytes(FullscreenCountdownAndTooltipState.bitwiseXor((int) param0, 69), var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_welcome", -102);
                if (null != var2) {
                  SignupAndLowGraphicsResources.field_c = DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_u13_welcome", 109);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_createanaccount", param0 - 105);
                if (var2 != null) {
                  ContentTransitionDialog.field_V = DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_username", -33);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_displayname", param0 + 0);
                if (var2 != null) {
                  PlayfieldEffect.field_c = DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_password", -105);
                if (var2 != null) {
                  DraggableWidgetContainer.field_y = DualLinkNode.decodeCp1252Bytes(param0 ^ 72, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_password_confirm", param0 ^ 123);
                if (var2 != null) {
                  ByteArrayPoolSupport.field_d = DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_email", -61);
                if (null != var2) {
                  QuickChatPhraseDefinition.field_q = DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_email_confirm", -56);
                if (var2 != null) {
                  ProgressMessageDialog.field_mb = DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_age", 65);
                if (var2 != null) {
                  RegistrationAndArchiveErrorText.field_f = DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_u13_email", 88);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 50, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_u13_email_confirm", -53);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 78, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_dob", 80);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 64, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_country", -37);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_alternatives_header", param0 + 48);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_alternatives_select", param0 ^ 71);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 73, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_suggestions", 111);
                if (var2 != null) {
                  InheritableWidgetStyle.field_X = DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_more_suggestions", 77);
                if (null != var2) {
                  SliderTrackRenderer.field_d = DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_select_alternative", -64);
                if (null != var2) {
                  ChatRecordAndNameSuggestionText.field_d = DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_optin_news", -40);
                if (var2 != null) {
                  ClientErrorReportingAndSignupText.field_d = DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_agreeterms", param0 + 23);
                if (var2 != null) {
                  AccountNameAvailabilityValidator.field_l = DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_u13terms", param0 - 158);
                if (var2 != null) {
                  RegistrationAgreementPane.field_C = DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("login_username_email", -67);
                if (var2 != null) {
                  AccountRequestState.field_b = DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("login_username", param0 ^ -103);
                if (var2 != null) {
                  UsernameAndConfirmationResources.field_c = DualLinkNode.decodeCp1252Bytes(param0 ^ 65, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("login_email", -40);
                if (null != var2) {
                  BossSpritesAndAccountHints.field_a = DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("login_username_tooltip", -52);
                if (var2 != null) {
                  IndexedSpriteState.field_a = DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("login_password_tooltip", param0 ^ 3);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 57, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("login_login_tooltip", 89);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("login_create_tooltip", 66);
                if (null != var2) {
                  LoginAccountCreationResources.field_f = DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("login_justplay_tooltip", -109);
                if (null != var2) {
                  StrongCacheEntry.field_t = DualLinkNode.decodeCp1252Bytes(param0 ^ 77, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("login_back_tooltip", 122);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 62, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("login_no_displayname", 110);
                if (null != var2) {
                  IntrusiveNodeHashTable.field_f = DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_username_tooltip", -82);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_username_hint", 92);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_displayname_tooltip", param0 ^ 100);
                if (var2 != null) {
                  ContactListEntry.field_jb = DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_displayname_hint", -77);
                if (null != var2) {
                  DiskArchiveRequest.field_w = DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_password_tooltip", 103);
                if (var2 != null) {
                  CanvasAndAudioSetup.field_e = DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_password_hint", -85);
                if (var2 != null) {
                  PasswordRuleResultAndLinePainter.field_a = DualLinkNode.decodeCp1252Bytes(param0 ^ 69, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_password_confirm_tooltip", param0 ^ -84);
                if (var2 != null) {
                  MusicTrackData.field_n = DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_email_tooltip", -109);
                if (var2 != null) {
                  DelayedIncomingPacket.field_h = DualLinkNode.decodeCp1252Bytes(125, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_email_confirm_tooltip", 114);
                if (var2 != null) {
                  InheritableWidgetStyle.field_M = DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_age_tooltip", -33);
                if (null != var2) {
                  SecondaryNodeDequeIterator.field_a = DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_optin_news_tooltip", -75);
                if (var2 != null) {
                  StrongCacheEntry.field_q = DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_u13_email_tooltip", 85);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_u13_email_confirm_tooltip", 126);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 74, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_dob_tooltip", param0 + 8);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 71, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_country_tooltip", -118);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 62, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_optin_tooltip", 88);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 79, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_continue", -101);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 78, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_username_unavailable", param0 ^ 97);
                if (var2 != null) {
                  ConfirmedEmailAvailabilityValidator.field_s = DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_username_available", -46);
                if (null != var2) {
                  DelayedPacketAndLoginHelpers.field_a = DualLinkNode.decodeCp1252Bytes(param0 + 50, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_alert_namelength", param0 - 100);
                if (null != var2) {
                  FullscreenStatusDialog.field_W = DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_alert_namechars", -87);
                if (var2 != null) {
                  AccountCreationResultPanel.field_qb = DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_alert_nameleadingspace", -71);
                if (var2 != null) {
                  BossSpritesAndAccountHints.field_c = DualLinkNode.decodeCp1252Bytes(param0 + 63, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_alert_doublespace", 86);
                if (var2 != null) {
                  NameValidationAndMenuSelection.field_c = DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_alert_passchars", param0 - 180);
                if (null != var2) {
                  GameTitleAndFullscreenText.field_e = DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_alert_passrepeated", -77);
                if (null != var2) {
                  LoginPanel.field_K = DualLinkNode.decodeCp1252Bytes(param0 + 54, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_alert_passlength", -83);
                if (var2 != null) {
                  BenefitsScreenResources.field_g = DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_alert_passcontainsname", 66);
                if (null != var2) {
                  StripedProgressWidget.field_t = DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_alert_passcontainsemail", 88);
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_s = DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_alert_passcontainsname_partial", 67);
                if (null != var2) {
                  PasswordHintAndPopupResources.field_c = DualLinkNode.decodeCp1252Bytes(param0 + 57, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_alert_checkname", 68);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_alert_invalidemail", -96);
                if (var2 != null) {
                  SpriteBackedWidgetStyle.field_f = DualLinkNode.decodeCp1252Bytes(param0 + 56, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_alert_email_unavailable", -67);
                if (null != var2) {
                  DelegatingCanvas.field_e = DualLinkNode.decodeCp1252Bytes(param0 ^ 70, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_alert_invaliddate", -64);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 66, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_alert_invalidage", -84);
                if (var2 != null) {
                  AgeAndAchievementMenuResources.field_f = DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_alert_yearrange", -33);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_alert_mismatch", 59);
                if (var2 != null) {
                  AccountValidationResult.field_d = DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_passwordvalid", -37);
                if (null != var2) {
                  GzipDecompressor.field_a = DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_emailvalid", -107);
                if (var2 != null) {
                  EmailValidationAndDialogState.field_a = DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("create_account_success", 126);
                if (null != var2) {
                  ModalDialog.field_C = DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("invalid_name", -39);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("cannot_add_yourself", -77);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unable_to_add_friend", param0 ^ 122);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unable_to_add_ignore", param0 + 13);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unable_to_delete_friend", -50);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unable_to_delete_ignore", param0 ^ 4);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("friendlistfull", -35);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("friendlistdupe", 74);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("friendnotfound", -114);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(125, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("ignorelistfull", 72);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("ignorelistdupe", -53);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("ignorenotfound", 72);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 64, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("removeignorefirst", 105);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("removefriendfirst", 67);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("enterfriend_add", 66);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("enterfriend_del", 104);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("enterignore_add", 122);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("enterignore_del", -90);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("text_removed_from_game", -76);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("text_lobby_pleaselogin_free", 60);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("opengl", param0 ^ -118);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 66, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("sse", 108);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("purejava", -119);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("waitingfor_graphics", param0 ^ -65);
                if (null != var2) {
                  MenuSelectionInput.field_f = DualLinkNode.decodeCp1252Bytes(param0 ^ 66, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("waitingfor_models", 87);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("waitingfor_fonts", 72);
                if (var2 != null) {
                  LoginCredentialType.field_g = DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("waitingfor_soundeffects", 67);
                if (null != var2) {
                  StandardContentDialog.field_ib = DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("waitingfor_music", 108);
                if (null != var2) {
                  ResizableModalDialog.field_U = DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("waitingfor_instruments", 88);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("waitingfor_levels", 83);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 63, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("waitingfor_extradata", -121);
                if (null != var2) {
                  DelayedIncomingPacket.field_i = DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("waitingfor_languages", -60);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 74, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("waitingfor_textures", 56);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("waitingfor_animations", 104);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 67, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("loading_graphics", -110);
                if (var2 != null) {
                  FullscreenNoticeType.field_a = DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("loading_models", 98);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("loading_fonts", -127);
                if (var2 != null) {
                  SliderWidget.field_D = DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("loading_soundeffects", param0 - 6);
                if (var2 != null) {
                  TextLayout.field_g = DualLinkNode.decodeCp1252Bytes(param0 + 49, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("loading_music", -101);
                if (null != var2) {
                  BitPacketBuffer.field_l = DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("loading_instruments", param0 ^ 72);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("loading_levels", 91);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("loading_extradata", -32);
                if (null != var2) {
                  MouseWheelSource.field_b = DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("loading_languages", param0 + 0);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 59, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("loading_textures", 56);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("loading_animations", 76);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 54, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unpacking_graphics", param0 - 172);
                if (null != var2) {
                  SliderWidget.field_C = DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unpacking_models", -106);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unpacking_soundeffects", -56);
                if (var2 != null) {
                  StripedProgressWidget.field_z = DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unpacking_music", -115);
                if (var2 != null) {
                  GzipDecompressor.field_d = DualLinkNode.decodeCp1252Bytes(param0 ^ 74, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unpacking_levels", 122);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unpacking_languages", -116);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unpacking_animations", 57);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unpacking_toolkit", -54);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 78, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("instructions", 101);
                if (null != var2) {
                  InstructionsAndAchievementResources.field_c = DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("tutorial", param0 ^ -110);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("playtutorial", param0 - 96);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 68, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("sound_colon", param0 ^ 110);
                if (var2 != null) {
                  PendingRankingTableRequest.field_f = DualLinkNode.decodeCp1252Bytes(param0 + 62, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("music_colon", param0 ^ 119);
                if (null != var2) {
                  QuickChatDefinitionCache.field_g = DualLinkNode.decodeCp1252Bytes(param0 ^ 70, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("fullscreen", param0 - 183);
                if (var2 != null) {
                  GzipDecompressor.field_e = DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("screensize", 77);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 51, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("highscores", -66);
                if (null != var2) {
                  HighscoreAndBackdropResources.field_c = DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rankings", param0 - 162);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 75, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("achievements", -49);
                if (null != var2) {
                  AgeAndAchievementMenuResources.field_b = DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("achievementsthisgame", -102);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 49, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("achievementsthissession", 86);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("watchintroduction", 76);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("quit", 116);
                if (var2 != null) {
                  ConfirmedEmailAvailabilityValidator.field_j = DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("login_createaccount", param0 + 63);
                if (var2 != null) {
                  TextHotspotBounds.field_n = DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("tohighscores", param0 + 46);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 60, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("returntomainmenu", 66);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("returntopausemenu", -77);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("returntooptionsmenu_notpaused", param0 ^ 126);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 55, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mainmenu", -81);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("pausemenu", param0 ^ 3);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("optionsmenu_notpaused", param0 - 155);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("menu", 94);
                if (var2 != null) {
                  StarCannon.field_C = DualLinkNode.decodeCp1252Bytes(param0 + 64, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("selectlevel", 66);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("nextlevel", param0 - 159);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 66, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("startgame", -92);
                if (var2 != null) {
                  ProxySocketConnector.field_i = DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("newgame", -73);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("resumegame", 117);
                if (null != var2) {
                  BaseMenuWidgetStyle.field_n = DualLinkNode.decodeCp1252Bytes(param0 + 49, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("resumetutorial", 125);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("skip", 63);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 61, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("skiptutorial", param0 + 32);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("skipending", 109);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 51, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("restartlevel", -125);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 60, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("endtest", param0 + 20);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("endgame", -101);
                if (null != var2) {
                  CanvasAndAudioSetup.field_b = DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("endtutorial", param0 ^ -5);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("ok", -58);
                if (var2 != null) {
                  UsernameAndConfirmationResources.field_b = DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("on", 114);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("off", 103);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("previous", -43);
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 55, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("prev", -127);
                if (null != var2) {
                  MatchingFieldValidator.field_j = DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("next", 107);
                if (null != var2) {
                  PcmOutputWorker.field_b = DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("graphics_colon", -76);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("hotseatmultiplayer", param0 ^ -98);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 59, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("entermultiplayerlobby", 117);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("singleplayergame", 77);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("returntogame", 99);
                if (var2 != null) {
                  GraphicsAndResumeMenuLabels.field_b = DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("endgameresign", param0 ^ -72);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("offerdraw", -80);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("canceldraw", param0 - 181);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("acceptdraw", -54);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("resign", 109);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("returntolobby", 103);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("cont", 94);
                if (null != var2) {
                  SpriteState.field_s = DualLinkNode.decodeCp1252Bytes(param0 + 51, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("continue_spectating", 66);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("messages", -85);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 64, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("graphics_fastest", 114);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("graphics_medium", 107);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(125, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("graphics_best", -44);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("graphics_directx", -95);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(125, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("graphics_opengl", param0 ^ -14);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("graphics_java", -126);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 71, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("graphics_quality_high", -106);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("graphics_quality_low", 71);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 62, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("graphics_mode", -40);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("graphics_quality", 109);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 64, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mode", param0 ^ 114);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 57, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("quality", param0 + 6);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("keys", 102);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 68, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("objective", 61);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 54, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("currentobjective", -128);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("pressescforpausemenu", 74);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 76, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("pressescforpausemenuortoskiptutorial", -48);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 65, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("pressescforoptionsmenu_doesntpause", param0 ^ 103);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("pressescforoptionsmenu_doesntpause_short", param0 ^ 118);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 70, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("powerups", param0 - 167);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("latestlevel_suffix", param0 ^ 74);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 77, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unreachedlevel_name", 106);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unreachedlevel_cannotplayreason", param0 - 185);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unreachedlevel_cannotplayreason_shorter", 90);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 53, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unreachedworld_cannotplayreason", 126);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("memberslevel_name", 57);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("memberslevel_cannotplayreason", -35);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("membersworld_cannotplayreason", param0 ^ 4);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unreachedlevel_createtip", -100);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(125, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unreachedlevel_createtip_line1", -56);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unreachedlevel_createtip_line2", 84);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(125, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("unreachedlevel_logintip", param0 ^ -85);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("memberslevel_logintip", 85);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("displayname_none", param0 ^ -109);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("levelxofy1", -60);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("levelxofy2", param0 ^ -115);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 78, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("levelxofy", param0 - 158);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("ingame_level", 76);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mouseoveranicon", 73);
                if (var2 != null) {
                  DisplayMode.field_a = DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("notyetachieved", -111);
                if (null != var2) {
                  AccountValidationResult.field_c = DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("achieved", 78);
                if (null != var2) {
                  PendingAchievementStatusRequest.field_f = DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("orbpoints", 74);
                if (var2 != null) {
                  LoginIdentifier.field_f = DualLinkNode.decodeCp1252Bytes(param0 + 55, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("orbcoins", -42);
                if (null != var2) {
                  SoundCache.field_g = DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("orbpoints_colon", -70);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 52, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("orbcoins_colon", 100);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("achieved_colon_description", param0 ^ 68);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 73, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("secretachievement", 100);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 57, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("no_highscores", -93);
                if (null != var2) {
                  HuffmanDecoder.field_a = DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("hs_name", param0 ^ 102);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 64, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("hs_level", 122);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("hs_fromlevel", -46);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("hs_tolevel", param0 ^ -93);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("hs_score", 117);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("hs_end", 80);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(125, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("ingame_score", param0 ^ -32);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 78, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("score_colon", 87);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_leavegame", 84);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_offerrematch", -83);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_offerrematch_unrated", 58);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_acceptrematch", param0 + 41);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_acceptrematch_unrated", 120);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_cancelrematch", param0 ^ -80);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_cancelrematch_unrated", 102);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 50, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_rematchnewgame", 126);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_rematchnewgame_unrated", 100);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 61, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_x_wantstodraw", -44);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 49, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_x_offersrematch", -34);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_x_offersrematch_unrated", 74);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 66, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_youofferrematch", 103);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_youofferrematch_unrated", -100);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_youofferdraw", 92);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_youresigned", 122);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_youresigned_rematch", 85);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 75, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_x_hasresignedandleft", 91);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_x_hasresigned_rematch", 98);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_x_hasresigned", -76);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_x_hasleft", param0 ^ 86);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_x_haswon", 112);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_youhavewon", -51);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_gamedrawn", -55);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_timeremaining", 108);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_x_turn", -113);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_yourturn", param0 ^ -81);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("gameover", -113);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_hidechat", 85);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 64, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_showchat_nounread", -44);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 79, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_showchat_unread1", -102);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mp_showchat_unread2", -57);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("click_to_quickchat", 119);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("autorespond", param0 ^ 103);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 55, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("quickchat_help", 113);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("quickchat_help_title", param0 ^ -33);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 63, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("quickchat_shortcut_help,0", -102);
                if (var2 != null) {
                  QuickChatHelpAndProjection.field_f[0] = DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("quickchat_shortcut_help,1", 84);
                if (null != var2) {
                  QuickChatHelpAndProjection.field_f[1] = DualLinkNode.decodeCp1252Bytes(param0 + 63, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("quickchat_shortcut_help,2", param0 + 51);
                if (var2 != null) {
                  QuickChatHelpAndProjection.field_f[2] = DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("quickchat_shortcut_help,3", 57);
                if (null != var2) {
                  QuickChatHelpAndProjection.field_f[3] = DualLinkNode.decodeCp1252Bytes(param0 + 54, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("quickchat_shortcut_help,4", 91);
                if (var2 != null) {
                  QuickChatHelpAndProjection.field_f[4] = DualLinkNode.decodeCp1252Bytes(param0 + 62, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("quickchat_shortcut_help,5", 103);
                if (null != var2) {
                  QuickChatHelpAndProjection.field_f[5] = DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("quickchat_shortcut_keys,0", 117);
                if (null != var2) {
                  AccountIdentifierAndBytePoolState.field_f[0] = DualLinkNode.decodeCp1252Bytes(FullscreenCountdownAndTooltipState.bitwiseXor((int) param0, 67), var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("quickchat_shortcut_keys,1", 69);
                if (var2 != null) {
                  AccountIdentifierAndBytePoolState.field_f[1] = DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("quickchat_shortcut_keys,2", -117);
                if (var2 != null) {
                  AccountIdentifierAndBytePoolState.field_f[2] = DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("quickchat_shortcut_keys,3", 103);
                if (var2 != null) {
                  AccountIdentifierAndBytePoolState.field_f[3] = DualLinkNode.decodeCp1252Bytes(param0 + 56, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("quickchat_shortcut_keys,4", param0 ^ -17);
                if (var2 != null) {
                  AccountIdentifierAndBytePoolState.field_f[4] = DualLinkNode.decodeCp1252Bytes(param0 + 50, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("quickchat_shortcut_keys,5", param0 - 3);
                if (null != var2) {
                  AccountIdentifierAndBytePoolState.field_f[5] = DualLinkNode.decodeCp1252Bytes(FullscreenCountdownAndTooltipState.bitwiseXor((int) param0, 70), var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("keychar_the_character_under_questionmark", param0 - 137);
                if (var2 != null) {
                  CommonUiAndMeshRenderingSupport.decodeCp1252Byte(-55, var2[0]);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rating_noratings", param0 ^ -125);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rating_rating", -115);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rating_played", 68);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rating_won", 64);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rating_lost", -52);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 69, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rating_drawn", 124);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 63, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("benefits_fullscreen", 63);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 51, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("benefits_noadverts", -89);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 75, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("benefits_price", -64);
                if (var2 != null) {
                  AccountMenuAndOfferState.field_a = DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("members_expansion_benefits,0", param0 + 4);
                if (null != var2) {
                  PowerOrbAndMembershipResources.field_b[0] = DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("members_expansion_benefits,1", -83);
                if (null != var2) {
                  PowerOrbAndMembershipResources.field_b[1] = DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("members_expansion_benefits,2", param0 + 11);
                if (null != var2) {
                  PowerOrbAndMembershipResources.field_b[2] = DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("members_expansion_price_top", -106);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 65, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("members_expansion_price_bottom", -39);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("reconnect_lost_seq,0", -34);
                if (var2 != null) {
                  ProgressDialog.field_gb[0] = DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("reconnect_lost_seq,1", param0 ^ -109);
                if (var2 != null) {
                  ProgressDialog.field_gb[1] = DualLinkNode.decodeCp1252Bytes(FullscreenCountdownAndTooltipState.bitwiseXor((int) param0, 77), var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("reconnect_lost_seq,2", 99);
                if (var2 != null) {
                  ProgressDialog.field_gb[2] = DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("reconnect_lost_seq,3", 100);
                if (var2 != null) {
                  ProgressDialog.field_gb[3] = DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("reconnect_lost", param0 - 3);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("reconnect_restored", 58);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("reconnect_please_check", -36);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 68, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("reconnect_wait", 71);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("reconnect_retry", param0 - 100);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("reconnect_resume", 101);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("reconnect_or", 119);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("reconnect_exitfs", param0 ^ -6);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 64, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("reconnect_exitfs_quit", param0 - 103);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("reconnect_quit", -107);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("reconnect_check_fs", param0 ^ 95);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 68, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("reconnect_check_nonfs", param0 - 190);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("fs_accept_beforeaccept", -128);
                if (var2 != null) {
                  ChatRecordAndNameSuggestionText.field_f = DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("fs_button_accept", 61);
                if (null != var2) {
                  PowerOrbAndMembershipResources.field_g = DualLinkNode.decodeCp1252Bytes(param0 + 50, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("fs_accept_afteraccept", 70);
                if (null != var2) {
                  FullscreenAndMenuSpriteState.field_e = DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("fs_button_cancel", param0 ^ -124);
                if (var2 != null) {
                  PendingAchievementStatusRequest.field_m = DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("fs_accept_aftercancel", 74);
                if (null != var2) {
                  FullscreenNoticeResources.field_s = DualLinkNode.decodeCp1252Bytes(param0 + 63, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("fs_accept_countdown_sing", -80);
                if (var2 != null) {
                  ProgressMessageDialog.field_gb = DualLinkNode.decodeCp1252Bytes(param0 + 64, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("fs_accept_countdown_pl", -76);
                if (var2 != null) {
                  FullscreenCountdownAndTooltipState.field_j = DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("fs_nonmember", param0 + 49);
                if (null != var2) {
                  ImageProducerRasterBuffer.field_m = DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("fs_button_close", 102);
                if (null != var2) {
                  ByteArrayPoolSupport.field_e = DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("fs_button_members", param0 ^ 91);
                if (var2 != null) {
                  TextHotspotBounds.field_j = DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("fs_unavailable", 117);
                if (var2 != null) {
                  StandardContentDialog.field_fb = DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("fs_unavailable_try_signed_applet", -45);
                if (null != var2) {
                  GameTitleAndFullscreenText.field_h = DualLinkNode.decodeCp1252Bytes(param0 ^ 77, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("fs_focus", 111);
                if (null != var2) {
                  NameSuggestionsPanel.field_D = DualLinkNode.decodeCp1252Bytes(param0 + 51, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("fs_focus_or_resolution", 116);
                if (null != var2) {
                  ConfirmedEmailAvailabilityValidator.field_m = DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("fs_timeout", 73);
                if (var2 != null) {
                  ByteArrayPoolSupport.field_a = DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("fs_button_tryagain", -128);
                if (null != var2) {
                  PowerupType.field_c = DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("graphics_ui_fs_countdown", param0 + 64);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mb_caption_title", -64);
                if (null != var2) {
                  RichTextLayout.field_t = DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mb_including_gamename", 117);
                if (var2 != null) {
                  SecondaryNodeQueueWithCursor.field_f = DualLinkNode.decodeCp1252Bytes(param0 ^ 72, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mb_full_access_1", -114);
                if (var2 != null) {
                  NetworkArchiveRequest.field_x = DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mb_full_access_2", param0 - 100);
                if (null != var2) {
                  AppletWindowAndBenefitsState.field_c = DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mb_achievement_count_1", 126);
                if (null != var2) {
                  DequeWidgetContainer.field_t = DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mb_achievement_count_2", -62);
                if (var2 != null) {
                  InstructionsAndAchievementResources.field_a = DualLinkNode.decodeCp1252Bytes(param0 + 53, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mb_exclusive_1", -110);
                if (var2 != null) {
                  PulsePowerAndExclusiveText.field_a = DualLinkNode.decodeCp1252Bytes(param0 ^ 79, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mb_exclusive_2", -63);
                if (null != var2) {
                  RegistrationAndArchiveErrorText.field_a = DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("me_extra_benefits", 104);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 76, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("hs_friend_tip", -43);
                if (null != var2) {
                  ReflectionCheckRequest.field_u = DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("hs_friend_tip_multi", -36);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("hs_mode_name,0", 125);
                if (null != var2) {
                  LeaderboardFilterAndInputState.field_b[0] = DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("hs_mode_name,1", -106);
                if (var2 != null) {
                  LeaderboardFilterAndInputState.field_b[1] = DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("hs_mode_name,2", 83);
                if (null != var2) {
                  LeaderboardFilterAndInputState.field_b[2] = DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rating_mode_name,0", 108);
                if (var2 != null) {
                  ScoreSubmissionAndVictoryText.field_h[0] = DualLinkNode.decodeCp1252Bytes(param0 + 63, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rating_mode_name,1", -94);
                if (null != var2) {
                  ScoreSubmissionAndVictoryText.field_h[1] = DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rating_mode_long_name,0", param0 - 102);
                if (var2 != null) {
                  CheckBoxRenderer.field_f[0] = DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("rating_mode_long_name,1", param0 ^ -75);
                if (var2 != null) {
                  CheckBoxRenderer.field_f[1] = DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("graphics_config_fixed_size", param0 ^ -5);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("graphics_config_resizable", param0 - 99);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("graphics_config_fullscreen", -102);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("graphics_config_done", -61);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("graphics_config_apply", -88);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("graphics_config_title", param0 - 131);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("graphics_config_instruction", param0 ^ 65);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 67, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("graphics_config_need_memory", 114);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("pleasewait_dotdotdot", 97);
                if (null != var2) {
                  IntrusiveDequeIterator.field_a = DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("serviceunavailable", param0 ^ 103);
                if (var2 != null) {
                  StatefulWidgetTheme.field_q = DualLinkNode.decodeCp1252Bytes(param0 + 55, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("createtouse", -107);
                if (var2 != null) {
                  MenuSelectionInput.field_g = DualLinkNode.decodeCp1252Bytes(param0 + 63, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("achievementsoffline", -114);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("warning", 125);
                if (null != var2) {
                  DualLinkNode.decodeCp1252Bytes(param0 + 57, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("DEFAULT_PLAYER_NAME", 96);
                if (null != var2) {
                  QuickChatDefinitionCache.field_c = DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin1", param0 - 134);
                if (var2 != null) {
                  SecondaryNodeQueueWithCursor.field_e = DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin2,1", -79);
                if (null != var2) {
                  RadialSelectorWidget.field_A[1] = DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin2,2", -124);
                if (var2 != null) {
                  RadialSelectorWidget.field_A[2] = DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin2,3", -91);
                if (var2 != null) {
                  RadialSelectorWidget.field_A[3] = DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin2,4", -82);
                if (var2 != null) {
                  RadialSelectorWidget.field_A[4] = DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin2,5", 97);
                if (var2 != null) {
                  RadialSelectorWidget.field_A[5] = DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin2,6", -100);
                if (null != var2) {
                  RadialSelectorWidget.field_A[6] = DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin2,7", -68);
                if (null != var2) {
                  RadialSelectorWidget.field_A[7] = DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin3,1", -40);
                if (var2 != null) {
                  MeshVertexData.field_d[1] = DualLinkNode.decodeCp1252Bytes(FullscreenCountdownAndTooltipState.bitwiseXor((int) param0, 68), var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin3,2", param0 - 180);
                if (var2 != null) {
                  MeshVertexData.field_d[2] = DualLinkNode.decodeCp1252Bytes(120, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin3,3", 81);
                if (null != var2) {
                  MeshVertexData.field_d[3] = DualLinkNode.decodeCp1252Bytes(FullscreenCountdownAndTooltipState.bitwiseXor((int) param0, 69), var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin3,4", -74);
                if (var2 != null) {
                  MeshVertexData.field_d[4] = DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin3,5", -50);
                if (null != var2) {
                  MeshVertexData.field_d[5] = DualLinkNode.decodeCp1252Bytes(param0 + 59, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin3,6", param0 - 111);
                if (var2 != null) {
                  MeshVertexData.field_d[6] = DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin3,7", -73);
                if (null != var2) {
                  MeshVertexData.field_d[7] = DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("discard", -91);
                if (var2 != null) {
                  AccountValidationResult.field_l = DualLinkNode.decodeCp1252Bytes(param0 ^ 75, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin4,1", 125);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_g[1] = DualLinkNode.decodeCp1252Bytes(125, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin4,2", param0 ^ -67);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_g[2] = DualLinkNode.decodeCp1252Bytes(param0 + 62, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin4,3", 125);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_g[3] = DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin4,4", 95);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_g[4] = DualLinkNode.decodeCp1252Bytes(param0 + 60, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin4,5", -83);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_g[5] = DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin4,6", 56);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_g[6] = DualLinkNode.decodeCp1252Bytes(param0 + 54, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin4,7", -91);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_g[7] = DualLinkNode.decodeCp1252Bytes(126, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin_notloggedin", 61);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(param0 ^ 74, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin_alternate,1", -66);
                if (var2 != null) {
                  BufferedRandomAccessFile.field_f[1] = DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin_alternate,2", param0 ^ -9);
                if (null != var2) {
                  BufferedRandomAccessFile.field_f[2] = DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin_alternate,3", 85);
                if (null != var2) {
                  BufferedRandomAccessFile.field_f[3] = DualLinkNode.decodeCp1252Bytes(113, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin_alternate,4", 102);
                if (null != var2) {
                  BufferedRandomAccessFile.field_f[4] = DualLinkNode.decodeCp1252Bytes(122, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin_alternate,5", 60);
                if (null != var2) {
                  BufferedRandomAccessFile.field_f[5] = DualLinkNode.decodeCp1252Bytes(FullscreenCountdownAndTooltipState.bitwiseXor((int) param0, 75), var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin_alternate,6", -58);
                if (null != var2) {
                  BufferedRandomAccessFile.field_f[6] = DualLinkNode.decodeCp1252Bytes(119, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("mustlogin_alternate,7", 109);
                if (null != var2) {
                  BufferedRandomAccessFile.field_f[7] = DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("subscription_cost_monthly,0", 99);
                if (var2 != null) {
                  ResizableModalDialog.field_N[0] = DualLinkNode.decodeCp1252Bytes(124, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("subscription_cost_monthly,1", 90);
                if (var2 != null) {
                  ResizableModalDialog.field_N[1] = DualLinkNode.decodeCp1252Bytes(123, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("subscription_cost_monthly,2", param0 ^ -71);
                if (null != var2) {
                  ResizableModalDialog.field_N[2] = DualLinkNode.decodeCp1252Bytes(127, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("subscription_cost_monthly,3", 97);
                if (var2 != null) {
                  ResizableModalDialog.field_N[3] = DualLinkNode.decodeCp1252Bytes(FullscreenCountdownAndTooltipState.bitwiseXor((int) param0, 64), var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("subscription_cost_monthly,4", 115);
                if (null != var2) {
                  ResizableModalDialog.field_N[4] = DualLinkNode.decodeCp1252Bytes(FullscreenCountdownAndTooltipState.bitwiseXor((int) param0, 76), var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("subscription_cost_monthly,5", param0 ^ 99);
                if (null != var2) {
                  ResizableModalDialog.field_N[5] = DualLinkNode.decodeCp1252Bytes(115, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("subscription_cost_monthly,6", -49);
                if (null != var2) {
                  ResizableModalDialog.field_N[6] = DualLinkNode.decodeCp1252Bytes(114, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("subscription_cost_monthly,7", param0 ^ -73);
                if (null != var2) {
                  ResizableModalDialog.field_N[7] = DualLinkNode.decodeCp1252Bytes(121, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("subscription_cost_monthly,8", param0 - 157);
            }
            void loadSubscriptionText() throws java.lang.RuntimeException {
                if (null != var2) {
                  ResizableModalDialog.field_N[8] = DualLinkNode.decodeCp1252Bytes(FullscreenCountdownAndTooltipState.bitwiseXor((int) param0, 64), var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("subscription_cost_monthly,9", -91);
                if (var2 != null) {
                  ResizableModalDialog.field_N[9] = DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("subscription_cost_monthly,10", -90);
                if (var2 != null) {
                  ResizableModalDialog.field_N[10] = DualLinkNode.decodeCp1252Bytes(118, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("subscription_cost_monthly,11", -59);
                if (null != var2) {
                  ResizableModalDialog.field_N[11] = DualLinkNode.decodeCp1252Bytes(117, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("subscription_cost_monthly,12", -81);
                if (null != var2) {
                  ResizableModalDialog.field_N[12] = DualLinkNode.decodeCp1252Bytes(112, var2);
                }
                var2 = BaseMenuWidgetStyle.loadNamedTextResourceBytes("sentence_separator", -102);
                if (var2 != null) {
                  DualLinkNode.decodeCp1252Bytes(116, var2);
                }
                CheckMarkBoxRenderer.field_a = null;
            }
            void run() {
                var3 = StarCannon.field_A;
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
                  stackIn_2625_0 = (RuntimeException) (var2_ref);
                  stackIn_2625_1 = new StringBuilder().append("eh.L(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_2626_2 = "null";
                  } else {
                    stackIn_2626_2 = "{...}";
                  }
                  throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_2625_0), ((StringBuilder) (Object) stackIn_2625_1).append(stackIn_2626_2).append(')').toString());
                }
                if (var3 != 0) {
                  stackIn_2634_0 = (!GameApplet.field_i);
                  GameApplet.field_i = stackIn_2634_0;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    public static void clearArchiveClientReferences(byte param0) {
        try {
          int var1_int = 106 / ((param0 + 35) / 51);
          field_j = null;
          field_c = null;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "eh.G(" + param0 + ')');
        }
    }

    final boolean isPrefetchQueueFull(byte param0) {
        RuntimeException var2 = null;
        boolean stackIn_7_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -49) {
            this.field_d = 20;
          }
          stackIn_7_0 = !(this.getPrefetchRequestCount((byte) -79) < 20);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "eh.I(" + param0 + ')');
        }
    }

    abstract boolean pollNetwork(byte param0);

    abstract void attachSocket(Object param0, int param1, boolean param2);

    final int getPriorityRequestCount(byte param0) {
        RuntimeException var2 = null;
        int stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 > -15) {
            this.close(-89);
          }
          stackIn_4_0 = this.field_m.size((byte) 116) + this.field_i.size((byte) 112);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "eh.E(" + param0 + ')');
        }
    }

    final static int nextBoundedRandomInt(int param0, Random param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int stackIn_10_0 = 0;
        int stackIn_17_0 = 0;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = StarCannon.field_A;
        try {
          if (param2 <= 0) {
            throw new IllegalArgumentException();
          }
          if (param0 != 2) {
            field_j = (WidgetThemeAndAccountAlphabet) null;
          }
          if (LabeledWidgetContainer.hasAtMostOneSetBit(param2, 111)) {
            stackIn_10_0 = (int)((4294967295L & (long)param1.nextInt()) * (long)param2 >> 32);
            return stackIn_10_0;
          }
          var3_int = -2147483648 - (int)(4294967296L % (long)param2);
          scanLoop1: while (true) {
            var4 = param1.nextInt();
            do {
              if (var4 >= var3_int) {
                continue scanLoop1;
              }
            } while (var5 != 0);
            break;
          }
          stackIn_17_0 = PowerupGuideAndOverlaySupport.positiveModulo(param0 + 62, param2, var4);
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_21_0 = var3;
          stackIn_21_1 = new StringBuilder().append("eh.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param2).append(')').toString());
        }
    }

    ArchiveNetworkClient() {
        this.field_m = new SecondaryNodeQueueWithCursor();
        this.field_i = new SecondaryNodeQueueWithCursor();
        this.field_o = new SecondaryNodeQueueWithCursor();
        this.field_k = new SecondaryNodeQueueWithCursor();
        this.field_g = new PacketBuffer(6);
        this.field_b = (byte) 0;
        this.field_p = 0;
        this.field_d = 0;
        this.field_f = new PacketBuffer(10);
    }

    static {
        field_c = "<br><br><br>Play on Hard to complete humanity's<br>fight against the Paragulans";
    }
}
