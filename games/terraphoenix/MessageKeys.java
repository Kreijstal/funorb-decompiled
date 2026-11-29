/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MessageKeys {
    static Sprite field_b;
    static String field_e;
    static String field_c;
    static String[] field_a;
    static int field_d;

    final static int a(int param0, int param1) {
        RuntimeException var2 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 2) {
            stackIn_4_0 = RasterViewport.field_a[2047 & param1];
            return stackIn_4_0;
          }
          stackIn_2_0 = 77;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "ij.E(" + param0 + ',' + param1 + ')');
        }
    }

    final static String substituteIndexedPlaceholders(String[] args, int param1, String param2) {
        StringBuilder discarded$0 = null;
        StringBuilder discarded$1 = null;
        StringBuilder discarded$2 = null;
        int stackIn_6_0 = 0;
        boolean stackIn_14_0 = false;
        int stackIn_34_0 = 0;
        boolean stackIn_42_0 = false;
        String stackIn_61_0 = null;
        RuntimeException stackIn_65_0 = null;
        StringBuilder stackIn_65_1 = null;
        String stackIn_66_2 = null;
        StringBuilder stackIn_69_1 = null;
        String stackIn_70_2 = null;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_13_0;
        boolean stackOut_41_0;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6_int = 0;
        StringBuilder var6 = null;
        String var7_ref_String = null;
        int var7 = 0;
        int var8 = 0;
        String var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var5Lifetime1;
        int var8Lifetime1;
        var11 = Terraphoenix.field_V;
        try {
          var3_int = param2.length();
          if (param1 != -1) {
            field_e = (String) null;
          }
          var4 = var3_int;
          var5 = 0;
          scanLoop1: while (true) {
            var6_int = param2.indexOf("<%", var5);
            stackIn_6_0 = ~var6_int;
            scanLoop2: while (true) {
              if (stackIn_6_0 > -1) {
                if (var11 == 0) {
                  break scanLoop2;
                }
              } else {
                var5 = 2 + var6_int;
              }
              while (var3_int > var5) {
                stackOut_13_0 = WidgetContainer.isAsciiDigit((byte) 41, param2.charAt(var5));
                stackIn_6_0 = stackOut_13_0 ? 1 : 0;
                stackIn_14_0 = stackOut_13_0;
                if (var11 != 0) {
                  continue scanLoop2;
                }
                if (stackIn_14_0) {
                  var5++;
                  continue;
                }
                break;
              }
              var7_ref_String = param2.substring(var6_int + 2, var5);
              if (!RasterBuffer.a((CharSequence) ((Object) var7_ref_String), true) &&
                var11 == 0) {
                continue scanLoop1;
              }
              if (var3_int > var5 &&
                param2.charAt(var5) == 62) {
                var5++;
                var8 = ta.parseDecimalInt((CharSequence) ((Object) var7_ref_String), 112);
                var4 = var4 + (var6_int - var5 + args[var8].length());
              }
              if (var11 == 0) {
                continue scanLoop1;
              }
              break;
            }
            break;
          }
          var6 = new StringBuilder(var4);
          var5Lifetime1 = 0;
          var7 = 0;
          scanLoop3: while (true) {
            var8Lifetime1 = param2.indexOf("<%", var5Lifetime1);
            stackIn_34_0 = -1;
            scanLoop4: while (true) {
              if (stackIn_34_0 < ~var8Lifetime1) {
                if (var11 == 0) {
                  break scanLoop4;
                }
              } else {
                var5Lifetime1 = var8Lifetime1 + 2;
              }
              while (var3_int > var5Lifetime1) {
                stackOut_41_0 = WidgetContainer.isAsciiDigit((byte) 41, param2.charAt(var5Lifetime1));
                stackIn_34_0 = stackOut_41_0 ? 1 : 0;
                stackIn_42_0 = stackOut_41_0;
                if (var11 != 0) {
                  continue scanLoop4;
                }
                if (stackIn_42_0) {
                  var5Lifetime1++;
                  continue;
                }
                break;
              }
              var9 = param2.substring(var8Lifetime1 + 2, var5Lifetime1);
              if (!RasterBuffer.a((CharSequence) ((Object) var9), true) &&
                var11 == 0) {
                continue scanLoop3;
              }
              if (var5Lifetime1 < var3_int &&
                param2.charAt(var5Lifetime1) == 62) {
                var5Lifetime1++;
                var10 = ta.parseDecimalInt((CharSequence) ((Object) var9), -103);
                discarded$0 = var6.append(param2.substring(var7, var8Lifetime1));
                discarded$1 = var6.append(args[var10]);
                var7 = var5Lifetime1;
              }
              if (var11 == 0) {
                continue scanLoop3;
              }
              break;
            }
            break;
          }
          discarded$2 = var6.append(param2.substring(var7));
          stackIn_61_0 = var6.toString();
          return stackIn_61_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_65_0 = var3;
          stackIn_65_1 = new StringBuilder().append("ij.C(");
          if (args == null) {
            stackIn_66_2 = "null";
          } else {
            stackIn_66_2 = "{...}";
          }
          stackIn_69_1 = ((StringBuilder) (Object) stackIn_65_1).append(stackIn_66_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_70_2 = "null";
          } else {
            stackIn_70_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_65_0), ((StringBuilder) (Object) stackIn_69_1).append(stackIn_70_2).append(')').toString());
        }
    }

    final static void loadSharedInterfaceText(int param0, Archive param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2604_0;
            StringBuilder stackIn_2604_1;
            String stackIn_2605_2;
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
                this.stackIn_2604_0 = null;
                this.stackIn_2604_1 = null;
                this.stackIn_2605_2 = null;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                TooltipTheme.field_d = param1;
                var2 = IntHashTable.a("loginm3", false);
                if (var2 != null) {
                  WeightedObjectCache.field_f = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("loginm2", false);
                if (var2 != null) {
                  RegistrationAgreementPane.field_I = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("loginm1", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("idlemessage20min", false);
                if (null != var2) {
                  DisplayNameSelectionPanel.field_F = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("error_js5crc", false);
                if (null != var2) {
                  AccountCreationResultPanel.field_ub = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("error_js5io", false);
                if (var2 != null) {
                  lb.field_a = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("error_js5connect_full", false);
                if (null != var2) {
                  LabeledWidgetContainer.field_P = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("error_js5connect", false);
                if (null != var2) {
                  BufferedRandomAccessFile.field_f = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("login_gameupdated", false);
                if (null != var2) {
                  MusicPatchNode.field_x = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("create_unable", false);
                if (var2 != null) {
                  kj.field_e = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_ineligible", false);
                if (var2 != null) {
                  ValidatedTextField.field_ab = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("usernameprompt", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("passwordprompt", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("andagainprompt", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("ticketing_read", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("ticketing_ignore", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("ticketing_oneunread", false);
                if (null != var2) {
                  VerticalScrollbar.field_Lb = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("ticketing_xunread", false);
                if (var2 != null) {
                  ProgressDialog.field_X = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("ticketing_gotowebsite", false);
                if (var2 != null) {
                  mm.field_h = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("ticketing_waitingformessages", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("mu_chat_on", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_chat_friends", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_chat_off", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_chat_lobby", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("mu_chat_public", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("mu_chat_ignore", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_chat_tips", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("mu_chat_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_chat_private", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_x_entered_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_x_joined_your_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_x_entered_other_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_x_left_lobby", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_x_lost_con", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_x_cannot_join_full", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_x_cannot_join_inprogress", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_x_declined_invite", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("mu_x_withdrew_request", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_x_removed", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_x_dropped_out", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_entered_other_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_game_is_full", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_game_has_started", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_you_declined_invite", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_invite_withdrawn", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_request_declined", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_request_withdrawn", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_all_players_have_left", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("mu_lobby_name", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_lobby_rating", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_lobby_friend_add", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_lobby_friend_rm", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_lobby_name_add", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("mu_lobby_name_rm", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("mu_lobby_location", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_gamelist_all_games", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_gamelist_status", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_gamelist_owner", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_gamelist_players", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_gamelist_avg_rating", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_gamelist_options", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("mu_gamelist_elapsed_time", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("mu_play_rated", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("mu_create_unrated", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_options", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_options_whocanjoin", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("mu_options_players", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_options_dontmind", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("mu_options_allow_spectate", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_options_ratedgametype", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("yes", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("no", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_invite_players", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("close", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("add_x_to_friends", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("add_x_to_ignore", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rm_x_from_friends", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("rm_x_from_ignore", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("send_pm_to_x", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("send_qc_to_x", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("send_pm", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("invite_accept_xs_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("invite_decline_xs_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("join_xs_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("join_request_xs_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("join_withdraw_request_xs_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("mu_gameopt_kick_x_from_this_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_gameopt_withdraw_invite_to_x", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_gameopt_accept_x_into_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_gameopt_reject_x_from_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_gameopt_invite_x_to_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("report_x_for_abuse", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("unable_to_send_message_password_a", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("unable_to_send_message_password_b", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_chat_lobby_show_all", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_chat_lobby_friends_only", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_chat_lobby_friends", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_chat_lobby_hide", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_chat_game_show_all", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_chat_game_friends_only", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_chat_game_friends", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_chat_game_hide", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("mu_chat_pm_show_all", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_chat_pm_friends_only", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_chat_pm_friends", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mu_chat_invisible_and_silent_mode", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("you_have_been_removed_from_xs_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("your_rating_is_x", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("you_are_on_x_server", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rated_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("unrated_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rated_game_tips", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("searching_for_opponent_singular", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("searching_for_opponents_plural", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("find_opponent_singular", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("find_opponents_plural", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rated_game_tips_setup_singular", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rated_game_tips_setup_plural", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("waiting_to_start_hint", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("your_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("game_full", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("join_requests_one", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("join_requests_many", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("xs_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("waiting_for_x_to_start_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("game_options_changed", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("players_x_of_y", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("message_lobby", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("quickchat_lobby", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("message_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("message_team", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("quickchat_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("kick", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("inviting_x", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("x_wants_to_join", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("accept", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("reject", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("invite", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("status_concluded", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("status_spectate", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("status_playing", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("status_join", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("status_private", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("status_full", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("players_in_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("you_are_invited_to_xs_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("asking_to_join_xs_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("who_can_join", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("you_can_join", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("you_can_ask_to_join", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("you_cannot_join_in_progress", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("you_can_spectate", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("you_can_not_spectate", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("spectate_xs_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("hide_players_in_xs_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("show_players_in_xs_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("connecting_to_friend_server_twoline", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("loading", false);
                if (null != var2) {
                  TextHotspotBounds.field_k = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("offline", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("multiconst_invite_only", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("multiconst_clan", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("multiconst_friends", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("multiconst_similar_rating", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("multiconst_open", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("no_options_available", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("reportabuse", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("presstabtochat", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("pressf10toquickchat", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("dob_chatdisabled", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("dob_enterforchat", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("tab_hidechattemporarily", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("esc_cancelprivatemessage", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("esc_cancelthisline", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("privatequickchat_from_x", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("privatequickchat_to_x", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("privatechat_blankarea_explanation", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("publicchat_unavailable_ratedgame", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("privatechat_friend_offline", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("privatechat_friend_notlisted", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("chatviewscrolledup", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("thisisrunescapeclan", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("thisisrunescapeclan_notowner", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("runescapeclan", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rated_membersonly", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_membersonly", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_1moreratedgame", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_moreratedgames", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("gameopt_needrating", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_unratedonly", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_notunlocked", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_cannotbecombined1", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_cannotbecombined2", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_playernotmember", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_younotmember", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_playerneedsrating", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_youneedrating", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_playerneedsratedgames", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_youneedratedgames", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_playerneeds1ratedgame", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_youneed1ratedgame", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_playerhasntunlocked", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_youhaventunlocked", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_trychanging1", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_trychanging2", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_needchanging1", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_needchanging2", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_mightchange", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_playersdontqualify", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_playersdontqualify_selectgametab", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_unselectedoptions", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_pleaseselectoption1", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_pleaseselectoption2", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_badnumplayers", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_inviteplayers_or_trychanging1", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("gameopt_inviteplayers_or_trychanging2", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("gameopt_novalidcombos", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameopt_pleasetrychanging", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("ra_title", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("ra_mutethisplayer", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("ra_suggestmute", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("ra_intro", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("ra_intro_no_name", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("ra_explanation", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("rule_pillar_0", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rule_0_0", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rule_0_1", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rule_0_2", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("rule_0_3", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rule_0_4", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("rule_0_5", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rule_pillar_1", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rule_1_0", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rule_1_1", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("rule_1_2", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("rule_1_3", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("rule_1_4", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rule_pillar_2", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rule_2_0", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rule_2_1", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rule_2_2", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("createafreeaccount", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("cancel", false);
                if (null != var2) {
                  KeyboardState.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("pleaselogintoplay", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("pleaselogin", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("pleaselogin_member", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("invaliduserorpass", false);
                if (var2 != null) {
                  bi.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("pleasetryagain", false);
                if (null != var2) {
                  TextLayout.field_g = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("pleasereenterpass", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("playfreeversion", false);
                if (var2 != null) {
                  AccountRegistrationPanel.field_V = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("reloadgame", false);
                if (null != var2) {
                  StatefulWidgetStyle.field_u = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("toserverlist", false);
                if (var2 != null) {
                  TextNameCredentials.field_i = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("tocustomersupport", false);
                if (null != var2) {
                  GrowableIntArray.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("changedisplayname", false);
                if (var2 != null) {
                  TextValidationResult.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("returntohomepage", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("justplay", false);
                if (null != var2) {
                  aj.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("justplay_excl", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("login", false);
                if (var2 != null) {
                  ik.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("goback", false);
                if (var2 != null) {
                  sl.field_f = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("otheroptions", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("proceed", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("connectingtoserver", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("pleasewait", false);
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("logging_in", false);
                if (var2 != null) {
                  TooltipTheme.field_x = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("reconnect", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("backtoerror", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("pleasecheckinternet", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("attemptingtoreconnect", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("connectionlost_reconnecting", false);
                if (var2 != null) {
                  CampaignDataRequest.field_o = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("connectionlost_withreason", false);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_q = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("passwordverificationrequired", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("invalidpass", false);
                if (var2 != null) {
                  TextLineMetrics.field_b = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("retry", false);
                if (null != var2) {
                  rb.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("back", false);
                if (var2 != null) {
                  AccountIdentifier.field_b = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("exitfullscreenmode", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("quittowebsite", false);
                if (var2 != null) {
                  ed.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("connectionrestored", false);
                if (var2 != null) {
                  ProgressMessageDialog.field_pb = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("warning_ifyouquit", false);
                if (var2 != null) {
                  ie.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("warning_ifyouquitorleavepage", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("resubscribe_withoutlosing_fs", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("resubscribe_withoutlosing", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("customersupport_withoutlosing_fs", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("customersupport_withoutlosing", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("js5help_withoutlosing_fs", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("js5help_withoutlosing", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("checkinternet_withoutlosing_fs", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("checkinternet_withoutlosing", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_intro", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_sameaccounttip_unnamed", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("dateofbirthprompt", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("fetchingcountrylist", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("countryprompt", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("countrylisterror", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("theonlypersonalquestions", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("create_submittingdata", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("check", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_pleasechooseausername", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("create_usernameblurb", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("checkingavailability", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("checking", false);
                if (var2 != null) {
                  AchievementUpdateRequest.field_k = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_namealreadytaken", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_sameaccounttip_named", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_nosuggestions", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_alternativelygoback", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("create_available", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_willnowshowtermsandconditions", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("fetchingterms", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("termserror", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_iagree", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_idisagree", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_pleasescrolldowntoaccept", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_linkaddress", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("openinpopupwindow", false);
                if (null != var2) {
                  AccountConnectionState.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create", false);
                if (var2 != null) {
                  fm.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_pleasechooseapassword", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_passwordblurb", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                if (param0 != 3) {
                  finished = true; return;
                }
                var2 = IntHashTable.a("create_nevergivepassword", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("creatingyouraccount", false);
                if (null != var2) {
                  mm.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_youmustaccept", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_passwordsdifferent", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("create_success", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("day", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("month", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("year", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("monthnames,0", false);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_i[0] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("monthnames,1", false);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_i[1] = BrowserCookieSupport.decodeCp1252Bytes(sl.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.a("monthnames,2", false);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_i[2] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("monthnames,3", false);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_i[3] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("monthnames,4", false);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_i[4] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("monthnames,5", false);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_i[5] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("monthnames,6", false);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_i[6] = BrowserCookieSupport.decodeCp1252Bytes(sl.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.a("monthnames,7", false);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_i[7] = BrowserCookieSupport.decodeCp1252Bytes(sl.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.a("monthnames,8", false);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_i[8] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("monthnames,9", false);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_i[9] = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("monthnames,10", false);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_i[10] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("monthnames,11", false);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_i[11] = BrowserCookieSupport.decodeCp1252Bytes(sl.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.a("create_welcome", false);
                if (null != var2) {
                  WidgetContainer.field_A = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_u13_welcome", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_createanaccount", false);
                if (var2 != null) {
                  IndexedSpriteState.field_j = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_username", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("create_displayname", false);
                if (null != var2) {
                  ag.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_password", false);
                if (var2 != null) {
                  InteractiveWidget.field_E = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_password_confirm", false);
                if (null != var2) {
                  EditableTextField.field_N = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_email", false);
                if (var2 != null) {
                  WidgetNode.field_nb = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_email_confirm", false);
                if (null != var2) {
                  AsyncUrlDownload.field_h = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_age", false);
                if (null != var2) {
                  AccountConnectionState.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_u13_email", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("create_u13_email_confirm", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("create_dob", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_country", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("create_alternatives_header", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("create_alternatives_select", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_suggestions", false);
                if (var2 != null) {
                  CachedArchiveSource.field_l = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_more_suggestions", false);
                if (null != var2) {
                  EquipmentDefinition.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_select_alternative", false);
                if (null != var2) {
                  WidgetNode.field_ab = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_optin_news", false);
                if (var2 != null) {
                  BattleIndicatorBuffer.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_agreeterms", false);
                if (null != var2) {
                  ArchiveNetworkClient.field_d = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("create_u13terms", false);
                if (var2 != null) {
                  ArchiveRequest.field_y = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("login_username_email", false);
                if (var2 != null) {
                  WidgetContainer.field_D = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("login_username", false);
                if (var2 != null) {
                  mm.field_a = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("login_email", false);
                if (var2 != null) {
                  ed.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("login_username_tooltip", false);
                if (null != var2) {
                  FullscreenStatusDialog.field_Z = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("login_password_tooltip", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("login_login_tooltip", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("login_create_tooltip", false);
                if (var2 != null) {
                  sj.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("login_justplay_tooltip", false);
                if (null != var2) {
                  FullscreenNoticeType.field_b = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("login_back_tooltip", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("login_no_displayname", false);
                if (var2 != null) {
                  GameLoginFlow.field_f = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_username_tooltip", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_username_hint", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("create_displayname_tooltip", false);
                if (var2 != null) {
                  BattleIndicatorBuffer.field_g = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_displayname_hint", false);
                if (null != var2) {
                  im.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_password_tooltip", false);
                if (var2 != null) {
                  ValidationStatusWidget.field_Y = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_password_hint", false);
                if (null != var2) {
                  ContactListEntry.field_Kb = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_password_confirm_tooltip", false);
                if (null != var2) {
                  StrongCacheEntry.field_y = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_email_tooltip", false);
                if (null != var2) {
                  WhirlpoolHasher.field_h = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_email_confirm_tooltip", false);
                if (var2 != null) {
                  SquadMemberProfile.field_p = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_age_tooltip", false);
                if (var2 != null) {
                  bl.field_c = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("create_optin_news_tooltip", false);
                if (null != var2) {
                  AchievementNotification.field_j = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_u13_email_tooltip", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_u13_email_confirm_tooltip", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_dob_tooltip", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_country_tooltip", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_optin_tooltip", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_continue", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("create_username_unavailable", false);
                if (var2 != null) {
                  MatchingFieldValidator.field_m = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_username_available", false);
                if (null != var2) {
                  lk.field_e = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("create_alert_namelength", false);
                if (var2 != null) {
                  ArchiveIndex.field_m = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_alert_namechars", false);
                if (var2 != null) {
                  AccountIdentifier.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_alert_nameleadingspace", false);
                if (var2 != null) {
                  vi.field_t = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_alert_doublespace", false);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_p = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_alert_passchars", false);
                if (null != var2) {
                  ClientSharedState.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_alert_passrepeated", false);
                if (var2 != null) {
                  BufferedRandomAccessFile.field_j = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("create_alert_passlength", false);
                if (null != var2) {
                  ModalDialog.field_M = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("create_alert_passcontainsname", false);
                if (null != var2) {
                  NanoFrameTimer.field_i = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("create_alert_passcontainsemail", false);
                if (null != var2) {
                  SocketConnector.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_alert_passcontainsname_partial", false);
                if (null != var2) {
                  SecondaryNodeDeque.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_alert_checkname", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("create_alert_invalidemail", false);
                if (null != var2) {
                  pb.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_alert_email_unavailable", false);
                if (var2 != null) {
                  fl.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_alert_invaliddate", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_alert_invalidage", false);
                if (var2 != null) {
                  AgeValidator.field_m = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("create_alert_yearrange", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_alert_mismatch", false);
                if (null != var2) {
                  SecondaryNodeQueue.field_e = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_passwordvalid", false);
                if (null != var2) {
                  LoginCredentials.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("create_emailvalid", false);
                if (var2 != null) {
                  MusicPatchPcmStream.field_p = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("create_account_success", false);
                if (null != var2) {
                  MusicPatchNode.field_q = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("invalid_name", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("cannot_add_yourself", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("unable_to_add_friend", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("unable_to_add_ignore", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("unable_to_delete_friend", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("unable_to_delete_ignore", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("friendlistfull", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("friendlistdupe", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("friendnotfound", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("ignorelistfull", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("ignorelistdupe", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("ignorenotfound", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("removeignorefirst", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("removefriendfirst", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("enterfriend_add", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("enterfriend_del", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("enterignore_add", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("enterignore_del", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("text_removed_from_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("text_lobby_pleaselogin_free", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("opengl", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("sse", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("purejava", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("waitingfor_graphics", false);
                if (var2 != null) {
                  StrongCacheEntry.field_w = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("waitingfor_models", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("waitingfor_fonts", false);
                if (var2 != null) {
                  SecondaryNodeHashTable.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("waitingfor_soundeffects", false);
                if (null != var2) {
                  me.field_h = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("waitingfor_music", false);
                if (null != var2) {
                  EquipmentCatalog.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("waitingfor_instruments", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("waitingfor_levels", false);
                if (var2 != null) {
                  EditableTextField.field_R = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("waitingfor_extradata", false);
                if (null != var2) {
                  IntrusiveDeque.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("waitingfor_languages", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("waitingfor_textures", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("waitingfor_animations", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("loading_graphics", false);
                if (null != var2) {
                  bl.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("loading_models", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("loading_fonts", false);
                if (null != var2) {
                  ValidationStatusWidget.field_S = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("loading_soundeffects", false);
                if (null != var2) {
                  SquadInventory.field_b = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("loading_music", false);
                if (var2 != null) {
                  ContactListEntry.field_Nb = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("loading_instruments", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("loading_levels", false);
                if (var2 != null) {
                  TutorialText.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("loading_extradata", false);
                if (var2 != null) {
                  li.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("loading_languages", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("loading_textures", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("loading_animations", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("unpacking_graphics", false);
                if (var2 != null) {
                  IsaacCipher.field_h = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("unpacking_models", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("unpacking_soundeffects", false);
                if (null != var2) {
                  AccountNameAvailabilityValidator.field_q = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("unpacking_music", false);
                if (null != var2) {
                  IndexedSpriteState.field_e = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("unpacking_levels", false);
                if (var2 != null) {
                  u.field_f = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("unpacking_languages", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("unpacking_animations", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("unpacking_toolkit", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("instructions", false);
                if (null != var2) {
                  ClientSharedState.field_e = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("tutorial", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("playtutorial", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("sound_colon", false);
                if (var2 != null) {
                  MarkerScaleStyle.field_d = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("music_colon", false);
                if (var2 != null) {
                  CampaignSaveQueue.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("fullscreen", false);
                if (null != var2) {
                  ArchiveProvider.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("screensize", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("highscores", false);
                if (null != var2) {
                  bj.field_h = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rankings", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("achievements", false);
                if (var2 != null) {
                  DelayedGamePacket.field_j = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("achievementsthisgame", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("achievementsthissession", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("watchintroduction", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("quit", false);
                if (var2 != null) {
                  ModalDialog.field_I = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("login_createaccount", false);
                if (null != var2) {
                  FullscreenFocusCanvas.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("tohighscores", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("returntomainmenu", false);
                if (var2 != null) {
                  WidgetNode.field_qb = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("returntopausemenu", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("returntooptionsmenu_notpaused", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mainmenu", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("pausemenu", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("optionsmenu_notpaused", false);
                if (null != var2) {
                  NodeHashTableIterator.field_d = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("menu", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("selectlevel", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("nextlevel", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("startgame", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("newgame", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("resumegame", false);
                if (null != var2) {
                  va.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("resumetutorial", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("skip", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("skiptutorial", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("skipending", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("restartlevel", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("endtest", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("endgame", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("endtutorial", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("ok", false);
                if (null != var2) {
                  BattleUnit.field_lb = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("on", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("off", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("previous", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("prev", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("next", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("graphics_colon", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("hotseatmultiplayer", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("entermultiplayerlobby", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("singleplayergame", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("returntogame", false);
                if (var2 != null) {
                  ValidatedTextField.field_bb = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("endgameresign", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("offerdraw", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("canceldraw", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("acceptdraw", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                var2 = IntHashTable.a("resign", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("returntolobby", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("cont", false);
                if (null != var2) {
                  rj.field_e = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("continue_spectating", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("messages", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("graphics_fastest", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("graphics_medium", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("graphics_best", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("graphics_directx", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("graphics_opengl", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("graphics_java", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("graphics_quality_high", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("graphics_quality_low", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("graphics_mode", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("graphics_quality", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mode", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("quality", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("keys", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("objective", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("currentobjective", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("pressescforpausemenu", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("pressescforpausemenuortoskiptutorial", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("pressescforoptionsmenu_doesntpause", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("pressescforoptionsmenu_doesntpause_short", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("powerups", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("latestlevel_suffix", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("unreachedlevel_name", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("unreachedlevel_cannotplayreason", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("unreachedlevel_cannotplayreason_shorter", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("unreachedworld_cannotplayreason", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("memberslevel_name", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("memberslevel_cannotplayreason", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("membersworld_cannotplayreason", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("unreachedlevel_createtip", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("unreachedlevel_createtip_line1", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("unreachedlevel_createtip_line2", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("unreachedlevel_logintip", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("memberslevel_logintip", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("displayname_none", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("levelxofy1", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("levelxofy2", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("levelxofy", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("ingame_level", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("mouseoveranicon", false);
                if (null != var2) {
                  kk.field_a = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("notyetachieved", false);
                if (var2 != null) {
                  StatefulWidgetStyle.field_z = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("achieved", false);
                if (null != var2) {
                  GameKeyHandler.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("orbpoints", false);
                if (var2 != null) {
                  i.field_e = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("orbcoins", false);
                if (null != var2) {
                  RichTextWidget.field_L = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("orbpoints_colon", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("orbcoins_colon", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("achieved_colon_description", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("secretachievement", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("no_highscores", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("hs_name", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("hs_level", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("hs_fromlevel", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("hs_tolevel", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("hs_score", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("hs_end", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("ingame_score", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("score_colon", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("mp_leavegame", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_offerrematch", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_offerrematch_unrated", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_acceptrematch", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("mp_acceptrematch_unrated", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_cancelrematch", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_cancelrematch_unrated", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_rematchnewgame", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_rematchnewgame_unrated", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_x_wantstodraw", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("mp_x_offersrematch", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_x_offersrematch_unrated", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("mp_youofferrematch", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("mp_youofferrematch_unrated", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_youofferdraw", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_youresigned", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_youresigned_rematch", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_x_hasresignedandleft", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_x_hasresigned_rematch", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("mp_x_hasresigned", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_x_hasleft", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_x_haswon", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_youhavewon", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("mp_gamedrawn", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_timeremaining", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_x_turn", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_yourturn", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("gameover", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_hidechat", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_showchat_nounread", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_showchat_unread1", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mp_showchat_unread2", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("click_to_quickchat", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("autorespond", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("quickchat_help", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("quickchat_help_title", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("quickchat_shortcut_help,0", false);
                if (var2 != null) {
                  QuickChatMenu.field_d[0] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("quickchat_shortcut_help,1", false);
                if (null != var2) {
                  QuickChatMenu.field_d[1] = BrowserCookieSupport.decodeCp1252Bytes(sl.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.a("quickchat_shortcut_help,2", false);
                if (var2 != null) {
                  QuickChatMenu.field_d[2] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("quickchat_shortcut_help,3", false);
                if (null != var2) {
                  QuickChatMenu.field_d[3] = BrowserCookieSupport.decodeCp1252Bytes(sl.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.a("quickchat_shortcut_help,4", false);
                if (null != var2) {
                  QuickChatMenu.field_d[4] = BrowserCookieSupport.decodeCp1252Bytes(sl.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.a("quickchat_shortcut_help,5", false);
                if (var2 != null) {
                  QuickChatMenu.field_d[5] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("quickchat_shortcut_keys,0", false);
                if (var2 != null) {
                  LoginPanel.field_J[0] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("quickchat_shortcut_keys,1", false);
                if (var2 != null) {
                  LoginPanel.field_J[1] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("quickchat_shortcut_keys,2", false);
                if (null != var2) {
                  LoginPanel.field_J[2] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("quickchat_shortcut_keys,3", false);
                if (var2 != null) {
                  LoginPanel.field_J[3] = BrowserCookieSupport.decodeCp1252Bytes(sl.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.a("quickchat_shortcut_keys,4", false);
                if (var2 != null) {
                  LoginPanel.field_J[4] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("quickchat_shortcut_keys,5", false);
                if (var2 != null) {
                  LoginPanel.field_J[5] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("keychar_the_character_under_questionmark", false);
                if (null != var2) {
                  im.decodeCp1252Byte(var2[0], -24538);
                }
                var2 = IntHashTable.a("rating_noratings", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rating_rating", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rating_played", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rating_won", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rating_lost", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rating_drawn", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("benefits_fullscreen", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("benefits_noadverts", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("benefits_price", false);
                if (null != var2) {
                  bj.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("members_expansion_benefits,0", false);
                if (var2 != null) {
                  SectorCacheStore.field_c[0] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("members_expansion_benefits,1", false);
                if (var2 != null) {
                  SectorCacheStore.field_c[1] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("members_expansion_benefits,2", false);
                if (null != var2) {
                  SectorCacheStore.field_c[2] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("members_expansion_price_top", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("members_expansion_price_bottom", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("reconnect_lost_seq,0", false);
                if (null != var2) {
                  ProgressDialog.field_db[0] = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("reconnect_lost_seq,1", false);
                if (null != var2) {
                  ProgressDialog.field_db[1] = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("reconnect_lost_seq,2", false);
                if (var2 != null) {
                  ProgressDialog.field_db[2] = BrowserCookieSupport.decodeCp1252Bytes(sl.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.a("reconnect_lost_seq,3", false);
                if (var2 != null) {
                  ProgressDialog.field_db[3] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("reconnect_lost", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("reconnect_restored", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("reconnect_please_check", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("reconnect_wait", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("reconnect_retry", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("reconnect_resume", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("reconnect_or", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("reconnect_exitfs", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("reconnect_exitfs_quit", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("reconnect_quit", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("reconnect_check_fs", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("reconnect_check_nonfs", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("fs_accept_beforeaccept", false);
                if (null != var2) {
                  BattleIndicatorBuffer.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("fs_button_accept", false);
                if (var2 != null) {
                  BattleUnit.field_o = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("fs_accept_afteraccept", false);
                if (var2 != null) {
                  SquadMemberProfile.field_l = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("fs_button_cancel", false);
                if (null != var2) {
                  ContactListEntry.field_Ob = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("fs_accept_aftercancel", false);
                if (null != var2) {
                  ProxySocketConnector.field_h = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("fs_accept_countdown_sing", false);
                if (var2 != null) {
                  DropTargetWidgetContainer.field_H = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("fs_accept_countdown_pl", false);
                if (var2 != null) {
                  GameLoginFlow.field_b = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("fs_nonmember", false);
                if (null != var2) {
                  DelegatingCanvas.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("fs_button_close", false);
                if (var2 != null) {
                  RasterBuffer.field_e = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("fs_button_members", false);
                if (null != var2) {
                  BufferedRandomAccessFile.field_g = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("fs_unavailable", false);
                if (null != var2) {
                  SecondaryNodeDeque.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("fs_unavailable_try_signed_applet", false);
                if (var2 != null) {
                  DelayedGamePacket.field_h = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("fs_focus", false);
                if (null != var2) {
                  CachedArchiveSource.field_i = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("fs_focus_or_resolution", false);
                if (var2 != null) {
                  PcmPlayerPump.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("fs_timeout", false);
                if (null != var2) {
                  va.field_a = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("fs_button_tryagain", false);
                if (null != var2) {
                  LevelEditor.field_h = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("graphics_ui_fs_countdown", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("mb_caption_title", false);
                if (null != var2) {
                  MidiNoteMask.field_l = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mb_including_gamename", false);
                if (var2 != null) {
                  AccountNameAvailabilityValidator.field_p = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mb_full_access_1", false);
                if (null != var2) {
                  ModalDialogHost.field_J = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("mb_full_access_2", false);
                if (null != var2) {
                  SquadMemberProfile.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mb_achievement_count_1", false);
                if (null != var2) {
                  ArchiveProvider.field_b = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("mb_achievement_count_2", false);
                if (var2 != null) {
                  WidgetStyleLayer.field_j = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mb_exclusive_1", false);
                if (null != var2) {
                  sl.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mb_exclusive_2", false);
                if (null != var2) {
                  DirectByteStorage.field_k = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.a("me_extra_benefits", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("hs_friend_tip", false);
                if (var2 != null) {
                  sl.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("hs_friend_tip_multi", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("hs_mode_name,0", false);
                if (var2 != null) {
                  rb.field_b[0] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("hs_mode_name,1", false);
                if (var2 != null) {
                  rb.field_b[1] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("hs_mode_name,2", false);
                if (var2 != null) {
                  rb.field_b[2] = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("rating_mode_name,0", false);
                if (var2 != null) {
                  im.field_d[0] = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("rating_mode_name,1", false);
                if (null != var2) {
                  im.field_d[1] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rating_mode_long_name,0", false);
                if (var2 != null) {
                  AgeValidator.field_o[0] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("rating_mode_long_name,1", false);
                if (null != var2) {
                  AgeValidator.field_o[1] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("graphics_config_fixed_size", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("graphics_config_resizable", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("graphics_config_fullscreen", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("graphics_config_done", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("graphics_config_apply", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("graphics_config_title", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("graphics_config_instruction", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("graphics_config_need_memory", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("pleasewait_dotdotdot", false);
                if (null != var2) {
                  MusicPatchPcmStream.field_o = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("serviceunavailable", false);
                if (var2 != null) {
                  BattleUnit.field_bb = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("createtouse", false);
                if (var2 != null) {
                  ValidationStatusIcon.field_N = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("achievementsoffline", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("warning", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("DEFAULT_PLAYER_NAME", false);
                if (var2 != null) {
                  AchievementNotification.field_k = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("mustlogin1", false);
                if (var2 != null) {
                  FullscreenNoticeType.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin2,1", false);
                if (var2 != null) {
                  LoginMethodPreference.field_e[1] = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("mustlogin2,2", false);
                if (null != var2) {
                  LoginMethodPreference.field_e[2] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin2,3", false);
                if (null != var2) {
                  LoginMethodPreference.field_e[3] = BrowserCookieSupport.decodeCp1252Bytes(sl.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.a("mustlogin2,4", false);
                if (var2 != null) {
                  LoginMethodPreference.field_e[4] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin2,5", false);
                if (null != var2) {
                  LoginMethodPreference.field_e[5] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin2,6", false);
                if (null != var2) {
                  LoginMethodPreference.field_e[6] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin2,7", false);
                if (var2 != null) {
                  LoginMethodPreference.field_e[7] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin3,1", false);
                if (var2 != null) {
                  ai.field_d[1] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin3,2", false);
                if (var2 != null) {
                  ai.field_d[2] = BrowserCookieSupport.decodeCp1252Bytes(sl.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.a("mustlogin3,3", false);
                if (null != var2) {
                  ai.field_d[3] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin3,4", false);
                if (null != var2) {
                  ai.field_d[4] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin3,5", false);
                if (null != var2) {
                  ai.field_d[5] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin3,6", false);
                if (null != var2) {
                  ai.field_d[6] = BrowserCookieSupport.decodeCp1252Bytes(sl.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.a("mustlogin3,7", false);
                if (null != var2) {
                  ai.field_d[7] = BrowserCookieSupport.decodeCp1252Bytes(sl.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.a("discard", false);
                if (null != var2) {
                  vf.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin4,1", false);
                if (var2 != null) {
                  ug.field_a[1] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin4,2", false);
                if (null != var2) {
                  ug.field_a[2] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin4,3", false);
                if (var2 != null) {
                  ug.field_a[3] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin4,4", false);
                if (null != var2) {
                  ug.field_a[4] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin4,5", false);
                if (null != var2) {
                  ug.field_a[5] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin4,6", false);
                if (null != var2) {
                  ug.field_a[6] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin4,7", false);
                if (null != var2) {
                  ug.field_a[7] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin_notloggedin", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin_alternate,1", false);
                if (null != var2) {
                  GrowableIntArray.field_k[1] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin_alternate,2", false);
                if (var2 != null) {
                  GrowableIntArray.field_k[2] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin_alternate,3", false);
                if (var2 != null) {
                  GrowableIntArray.field_k[3] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin_alternate,4", false);
                if (null != var2) {
                  GrowableIntArray.field_k[4] = BrowserCookieSupport.decodeCp1252Bytes(sl.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.a("mustlogin_alternate,5", false);
                if (var2 != null) {
                  GrowableIntArray.field_k[5] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin_alternate,6", false);
                if (null != var2) {
                  GrowableIntArray.field_k[6] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("mustlogin_alternate,7", false);
                if (null != var2) {
                  GrowableIntArray.field_k[7] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("subscription_cost_monthly,0", false);
                if (null != var2) {
                  QuickChatPhraseRepository.field_b[0] = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("subscription_cost_monthly,1", false);
                if (null != var2) {
                  QuickChatPhraseRepository.field_b[1] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("subscription_cost_monthly,2", false);
                if (var2 != null) {
                  QuickChatPhraseRepository.field_b[2] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("subscription_cost_monthly,3", false);
                if (null != var2) {
                  QuickChatPhraseRepository.field_b[3] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("subscription_cost_monthly,4", false);
                if (var2 != null) {
                  QuickChatPhraseRepository.field_b[4] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("subscription_cost_monthly,5", false);
                if (var2 != null) {
                  QuickChatPhraseRepository.field_b[5] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("subscription_cost_monthly,6", false);
                if (var2 != null) {
                  QuickChatPhraseRepository.field_b[6] = BrowserCookieSupport.decodeCp1252Bytes(sl.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.a("subscription_cost_monthly,7", false);
                if (null != var2) {
                  QuickChatPhraseRepository.field_b[7] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("subscription_cost_monthly,8", false);
                if (null != var2) {
                  QuickChatPhraseRepository.field_b[8] = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.a("subscription_cost_monthly,9", false);
                if (var2 != null) {
                  QuickChatPhraseRepository.field_b[9] = BrowserCookieSupport.decodeCp1252Bytes(sl.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.a("subscription_cost_monthly,10", false);
                if (null != var2) {
                  QuickChatPhraseRepository.field_b[10] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("subscription_cost_monthly,11", false);
                if (null != var2) {
                  QuickChatPhraseRepository.field_b[11] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("subscription_cost_monthly,12", false);
                if (var2 != null) {
                  QuickChatPhraseRepository.field_b[12] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.a("sentence_separator", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                TooltipTheme.field_d = null;
            }
            void run() {
                var3 = Terraphoenix.field_V;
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
                  stackIn_2604_0 = (RuntimeException) (var2_ref);
                  stackIn_2604_1 = new StringBuilder().append("ij.A(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_2605_2 = "null";
                  } else {
                    stackIn_2605_2 = "{...}";
                  }
                  throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_2604_0), ((StringBuilder) (Object) stackIn_2604_1).append(stackIn_2605_2).append(')').toString());
                }
                if (GameApplet.field_j) {
                  var3++;
                  Terraphoenix.field_V = var3;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    final static String getDiscardResultsSuffix(boolean param0, boolean param1, boolean param2, int param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        String stackIn_15_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = 0;
          if (param3 != 2) {
            MessageKeys.loadSharedInterfaceText(82, (Archive) null);
          }
          if (param2) {
            var4_int += 4;
          }
          if (param1) {
            var4_int += 2;
          }
          if (param0) {
            var4_int++;
          }
          stackIn_15_0 = ai.field_d[var4_int];
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var4), "ij.D(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void popRasterState(boolean param0) {
        RuntimeException runtimeException = null;
        RasterStateSnapshot var1 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var1 = (RasterStateSnapshot) (SquadEquipmentScreen.field_i.removeFirst((byte) -79));
          if (var1 == null) {
            throw new IllegalStateException();
          }
          SoftwareRasterizer.setRasterBuffer(var1.field_p, var1.field_h, var1.field_q);
          SoftwareRasterizer.setClip(var1.field_o, var1.field_i, var1.field_l, var1.field_n);
          if (param0) {
            field_a = (String[]) null;
          }
          var1.field_p = null;
          pb.field_a.addFirst(var1, -16611);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "ij.F(" + param0 + ')');
        }
    }

    public static void clearClientTextReferences(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          field_b = null;
          field_a = null;
          field_e = null;
          if (param0 <= 62) {
            MessageKeys.substituteIndexedPlaceholders((String[]) null, -80, (String) null);
          }
          field_c = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var1), "ij.B(" + param0 + ')');
        }
    }

    static {
        field_c = "AW-2 PG";
        field_e = "Start new game";
        field_a = new String[]{"In-game icons", "<col=fcfe7f>OBJECTIVES<br></col>Your objectives will be shown next to this icon above the game console.", "<col=fcfe7f>SOLDIER<br></col>All your soldiers have this icon above their heads.", "<col=fcfe7f>ENEMY<br></col>If an enemy can be seen by the currently selected soldier, their icon will have a red ring around it.", "<col=fcfe7f>HIDDEN TARGET<br></col>This icon shows where you have previously seen an enemy but can no longer pinpoint their position.", "<col=fcfe7f>ALLIED SOLDIER<br></col>These icons denote uncontrollable allies. They will attempt to help you in your objectives.", "<col=fcfe7f>LEVEL ICONS<br></col>Icons with these markers around them are either above or below the current level."};
    }
}
