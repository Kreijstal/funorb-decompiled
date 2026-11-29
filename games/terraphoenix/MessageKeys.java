/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MessageKeys {
    static Sprite field_b;
    static String field_e;
    static String field_c;
    static String[] field_a;
    static int field_d;

    final static int sampleMenuSineTable(int param0, int param1) {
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
              if (!RasterBuffer.canParseDecimalInt((CharSequence) ((Object) var7_ref_String), true) &&
                var11 == 0) {
                continue scanLoop1;
              }
              if (var3_int > var5 &&
                param2.charAt(var5) == 62) {
                var5++;
                var8 = AccountLoginDialogSupport.parseDecimalInt((CharSequence) ((Object) var7_ref_String), 112);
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
              if (!RasterBuffer.canParseDecimalInt((CharSequence) ((Object) var9), true) &&
                var11 == 0) {
                continue scanLoop3;
              }
              if (var5Lifetime1 < var3_int &&
                param2.charAt(var5Lifetime1) == 62) {
                var5Lifetime1++;
                var10 = AccountLoginDialogSupport.parseDecimalInt((CharSequence) ((Object) var9), -103);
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
                var2 = IntHashTable.readLocalizedGameTextBytes("loginm3", false);
                if (var2 != null) {
                  WeightedObjectCache.field_f = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("loginm2", false);
                if (var2 != null) {
                  RegistrationAgreementPane.field_I = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("loginm1", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("idlemessage20min", false);
                if (null != var2) {
                  DisplayNameSelectionPanel.field_F = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("error_js5crc", false);
                if (null != var2) {
                  AccountCreationResultPanel.field_ub = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("error_js5io", false);
                if (var2 != null) {
                  EquipmentCategoryLabels.field_a = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("error_js5connect_full", false);
                if (null != var2) {
                  LabeledWidgetContainer.field_P = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("error_js5connect", false);
                if (null != var2) {
                  BufferedRandomAccessFile.field_f = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("login_gameupdated", false);
                if (null != var2) {
                  MusicPatchNode.field_x = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_unable", false);
                if (var2 != null) {
                  CheckboxHighlightRenderer.field_e = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_ineligible", false);
                if (var2 != null) {
                  ValidatedTextField.field_ab = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("usernameprompt", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("passwordprompt", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("andagainprompt", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("ticketing_read", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("ticketing_ignore", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("ticketing_oneunread", false);
                if (null != var2) {
                  VerticalScrollbar.field_Lb = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("ticketing_xunread", false);
                if (var2 != null) {
                  ProgressDialog.field_X = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("ticketing_gotowebsite", false);
                if (var2 != null) {
                  AccountFormLabels.field_h = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("ticketing_waitingformessages", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_chat_on", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_chat_friends", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_chat_off", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_chat_lobby", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_chat_public", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_chat_ignore", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_chat_tips", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_chat_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_chat_private", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_x_entered_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_x_joined_your_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_x_entered_other_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_x_left_lobby", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_x_lost_con", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_x_cannot_join_full", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_x_cannot_join_inprogress", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_x_declined_invite", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_x_withdrew_request", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_x_removed", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_x_dropped_out", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_entered_other_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_game_is_full", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_game_has_started", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_you_declined_invite", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_invite_withdrawn", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_request_declined", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_request_withdrawn", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_all_players_have_left", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_lobby_name", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_lobby_rating", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_lobby_friend_add", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_lobby_friend_rm", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_lobby_name_add", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_lobby_name_rm", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_lobby_location", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_gamelist_all_games", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_gamelist_status", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_gamelist_owner", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_gamelist_players", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_gamelist_avg_rating", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_gamelist_options", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_gamelist_elapsed_time", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_play_rated", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_create_unrated", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_options", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_options_whocanjoin", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_options_players", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_options_dontmind", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_options_allow_spectate", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_options_ratedgametype", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("yes", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("no", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_invite_players", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("close", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("add_x_to_friends", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("add_x_to_ignore", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rm_x_from_friends", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rm_x_from_ignore", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("send_pm_to_x", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("send_qc_to_x", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("send_pm", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("invite_accept_xs_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("invite_decline_xs_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("join_xs_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("join_request_xs_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("join_withdraw_request_xs_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_gameopt_kick_x_from_this_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_gameopt_withdraw_invite_to_x", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_gameopt_accept_x_into_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_gameopt_reject_x_from_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_gameopt_invite_x_to_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("report_x_for_abuse", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unable_to_send_message_password_a", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unable_to_send_message_password_b", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_chat_lobby_show_all", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_chat_lobby_friends_only", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_chat_lobby_friends", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_chat_lobby_hide", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_chat_game_show_all", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_chat_game_friends_only", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_chat_game_friends", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_chat_game_hide", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_chat_pm_show_all", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_chat_pm_friends_only", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_chat_pm_friends", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mu_chat_invisible_and_silent_mode", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("you_have_been_removed_from_xs_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("your_rating_is_x", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("you_are_on_x_server", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rated_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unrated_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rated_game_tips", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("searching_for_opponent_singular", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("searching_for_opponents_plural", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("find_opponent_singular", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("find_opponents_plural", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rated_game_tips_setup_singular", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rated_game_tips_setup_plural", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("waiting_to_start_hint", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("your_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("game_full", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("join_requests_one", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("join_requests_many", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("xs_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("waiting_for_x_to_start_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("game_options_changed", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("players_x_of_y", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("message_lobby", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("quickchat_lobby", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("message_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("message_team", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("quickchat_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("kick", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("inviting_x", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("x_wants_to_join", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("accept", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("reject", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("invite", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("status_concluded", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("status_spectate", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("status_playing", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("status_join", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("status_private", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("status_full", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("players_in_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("you_are_invited_to_xs_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("asking_to_join_xs_game", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("who_can_join", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("you_can_join", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("you_can_ask_to_join", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("you_cannot_join_in_progress", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("you_can_spectate", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("you_can_not_spectate", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("spectate_xs_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("hide_players_in_xs_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("show_players_in_xs_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("connecting_to_friend_server_twoline", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("loading", false);
                if (null != var2) {
                  TextHotspotBounds.field_k = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("offline", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("multiconst_invite_only", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("multiconst_clan", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("multiconst_friends", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("multiconst_similar_rating", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("multiconst_open", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("no_options_available", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("reportabuse", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("presstabtochat", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("pressf10toquickchat", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("dob_chatdisabled", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("dob_enterforchat", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("tab_hidechattemporarily", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("esc_cancelprivatemessage", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("esc_cancelthisline", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("privatequickchat_from_x", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("privatequickchat_to_x", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("privatechat_blankarea_explanation", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("publicchat_unavailable_ratedgame", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("privatechat_friend_offline", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("privatechat_friend_notlisted", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("chatviewscrolledup", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("thisisrunescapeclan", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("thisisrunescapeclan_notowner", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("runescapeclan", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rated_membersonly", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_membersonly", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_1moreratedgame", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_moreratedgames", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_needrating", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_unratedonly", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_notunlocked", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_cannotbecombined1", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_cannotbecombined2", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_playernotmember", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_younotmember", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_playerneedsrating", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_youneedrating", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_playerneedsratedgames", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_youneedratedgames", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_playerneeds1ratedgame", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_youneed1ratedgame", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_playerhasntunlocked", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_youhaventunlocked", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_trychanging1", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_trychanging2", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_needchanging1", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_needchanging2", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_mightchange", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_playersdontqualify", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_playersdontqualify_selectgametab", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_unselectedoptions", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_pleaseselectoption1", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_pleaseselectoption2", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_badnumplayers", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_inviteplayers_or_trychanging1", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_inviteplayers_or_trychanging2", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_novalidcombos", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameopt_pleasetrychanging", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("ra_title", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("ra_mutethisplayer", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("ra_suggestmute", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("ra_intro", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("ra_intro_no_name", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("ra_explanation", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rule_pillar_0", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rule_0_0", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rule_0_1", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rule_0_2", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rule_0_3", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rule_0_4", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rule_0_5", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rule_pillar_1", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rule_1_0", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rule_1_1", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rule_1_2", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rule_1_3", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rule_1_4", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rule_pillar_2", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rule_2_0", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rule_2_1", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rule_2_2", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("createafreeaccount", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("cancel", false);
                if (null != var2) {
                  KeyboardState.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("pleaselogintoplay", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("pleaselogin", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("pleaselogin_member", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("invaliduserorpass", false);
                if (var2 != null) {
                  AccountEmailAndRegistration.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("pleasetryagain", false);
                if (null != var2) {
                  TextLayout.field_g = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("pleasereenterpass", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("playfreeversion", false);
                if (var2 != null) {
                  AccountRegistrationPanel.field_V = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("reloadgame", false);
                if (null != var2) {
                  StatefulWidgetStyle.field_u = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("toserverlist", false);
                if (var2 != null) {
                  TextNameCredentials.field_i = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("tocustomersupport", false);
                if (null != var2) {
                  GrowableIntArray.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("changedisplayname", false);
                if (var2 != null) {
                  TextValidationResult.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("returntohomepage", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("justplay", false);
                if (null != var2) {
                  AccountErrorAndNoticeLayout.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("justplay_excl", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("login", false);
                if (var2 != null) {
                  StartupLogoResources.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("goback", false);
                if (var2 != null) {
                  StartupFrameRenderer.field_f = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("otheroptions", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("proceed", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("connectingtoserver", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("pleasewait", false);
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("logging_in", false);
                if (var2 != null) {
                  TooltipTheme.field_x = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("reconnect", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("backtoerror", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("pleasecheckinternet", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("attemptingtoreconnect", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("connectionlost_reconnecting", false);
                if (var2 != null) {
                  CampaignDataRequest.field_o = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("connectionlost_withreason", false);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_q = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("passwordverificationrequired", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("invalidpass", false);
                if (var2 != null) {
                  TextLineMetrics.field_b = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("retry", false);
                if (null != var2) {
                  HighscoreFilterAndRanking.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("back", false);
                if (var2 != null) {
                  AccountIdentifier.field_b = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("exitfullscreenmode", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("quittowebsite", false);
                if (var2 != null) {
                  LoadingProgressState.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("connectionrestored", false);
                if (var2 != null) {
                  ProgressMessageDialog.field_pb = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("warning_ifyouquit", false);
                if (var2 != null) {
                  CredentialBufferState.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("warning_ifyouquitorleavepage", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("resubscribe_withoutlosing_fs", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("resubscribe_withoutlosing", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("customersupport_withoutlosing_fs", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("customersupport_withoutlosing", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("js5help_withoutlosing_fs", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("js5help_withoutlosing", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("checkinternet_withoutlosing_fs", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("checkinternet_withoutlosing", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_intro", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_sameaccounttip_unnamed", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("dateofbirthprompt", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("fetchingcountrylist", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("countryprompt", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("countrylisterror", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("theonlypersonalquestions", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_submittingdata", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("check", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_pleasechooseausername", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_usernameblurb", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("checkingavailability", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("checking", false);
                if (var2 != null) {
                  AchievementUpdateRequest.field_k = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_namealreadytaken", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_sameaccounttip_named", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_nosuggestions", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_alternativelygoback", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_available", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_willnowshowtermsandconditions", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("fetchingterms", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("termserror", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_iagree", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_idisagree", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_pleasescrolldowntoaccept", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_linkaddress", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("openinpopupwindow", false);
                if (null != var2) {
                  AccountConnectionState.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create", false);
                if (var2 != null) {
                  AccountFormAndCountryList.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_pleasechooseapassword", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_passwordblurb", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                if (param0 != 3) {
                  finished = true; return;
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_nevergivepassword", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("creatingyouraccount", false);
                if (null != var2) {
                  AccountFormLabels.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_youmustaccept", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_passwordsdifferent", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_success", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("day", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("month", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("year", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("monthnames,0", false);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_i[0] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("monthnames,1", false);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_i[1] = BrowserCookieSupport.decodeCp1252Bytes(StartupFrameRenderer.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("monthnames,2", false);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_i[2] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("monthnames,3", false);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_i[3] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("monthnames,4", false);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_i[4] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("monthnames,5", false);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_i[5] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("monthnames,6", false);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_i[6] = BrowserCookieSupport.decodeCp1252Bytes(StartupFrameRenderer.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("monthnames,7", false);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_i[7] = BrowserCookieSupport.decodeCp1252Bytes(StartupFrameRenderer.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("monthnames,8", false);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_i[8] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("monthnames,9", false);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_i[9] = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("monthnames,10", false);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_i[10] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("monthnames,11", false);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_i[11] = BrowserCookieSupport.decodeCp1252Bytes(StartupFrameRenderer.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_welcome", false);
                if (null != var2) {
                  WidgetContainer.field_A = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_u13_welcome", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_createanaccount", false);
                if (var2 != null) {
                  IndexedSpriteState.field_j = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_username", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_displayname", false);
                if (null != var2) {
                  SavedAccountLogin.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_password", false);
                if (var2 != null) {
                  InteractiveWidget.field_E = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_password_confirm", false);
                if (null != var2) {
                  EditableTextField.field_N = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_email", false);
                if (var2 != null) {
                  WidgetNode.field_nb = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_email_confirm", false);
                if (null != var2) {
                  AsyncUrlDownload.field_h = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_age", false);
                if (null != var2) {
                  AccountConnectionState.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_u13_email", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_u13_email_confirm", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_dob", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_country", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_alternatives_header", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_alternatives_select", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_suggestions", false);
                if (var2 != null) {
                  CachedArchiveSource.field_l = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_more_suggestions", false);
                if (null != var2) {
                  EquipmentDefinition.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_select_alternative", false);
                if (null != var2) {
                  WidgetNode.field_ab = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_optin_news", false);
                if (var2 != null) {
                  BattleIndicatorBuffer.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_agreeterms", false);
                if (null != var2) {
                  ArchiveNetworkClient.field_d = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_u13terms", false);
                if (var2 != null) {
                  ArchiveRequest.field_y = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("login_username_email", false);
                if (var2 != null) {
                  WidgetContainer.field_D = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("login_username", false);
                if (var2 != null) {
                  AccountFormLabels.field_a = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("login_email", false);
                if (var2 != null) {
                  LoadingProgressState.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("login_username_tooltip", false);
                if (null != var2) {
                  FullscreenStatusDialog.field_Z = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("login_password_tooltip", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("login_login_tooltip", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("login_create_tooltip", false);
                if (var2 != null) {
                  LoginDialogAndParagraphLayout.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("login_justplay_tooltip", false);
                if (null != var2) {
                  FullscreenNoticeType.field_b = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("login_back_tooltip", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("login_no_displayname", false);
                if (var2 != null) {
                  GameLoginFlow.field_f = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_username_tooltip", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_username_hint", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_displayname_tooltip", false);
                if (var2 != null) {
                  BattleIndicatorBuffer.field_g = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_displayname_hint", false);
                if (null != var2) {
                  InputValidationStatus.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_password_tooltip", false);
                if (var2 != null) {
                  ValidationStatusWidget.field_Y = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_password_hint", false);
                if (null != var2) {
                  ContactListEntry.field_Kb = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_password_confirm_tooltip", false);
                if (null != var2) {
                  StrongCacheEntry.field_y = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_email_tooltip", false);
                if (null != var2) {
                  WhirlpoolHasher.field_h = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_email_confirm_tooltip", false);
                if (var2 != null) {
                  SquadMemberProfile.field_p = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_age_tooltip", false);
                if (var2 != null) {
                  GameTextArchiveLoader.field_c = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_optin_news_tooltip", false);
                if (null != var2) {
                  AchievementNotification.field_j = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_u13_email_tooltip", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_u13_email_confirm_tooltip", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_dob_tooltip", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_country_tooltip", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_optin_tooltip", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_continue", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_username_unavailable", false);
                if (var2 != null) {
                  MatchingFieldValidator.field_m = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_username_available", false);
                if (null != var2) {
                  LoginPrefillAndInputSupport.field_e = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_alert_namelength", false);
                if (var2 != null) {
                  ArchiveIndex.field_m = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_alert_namechars", false);
                if (var2 != null) {
                  AccountIdentifier.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_alert_nameleadingspace", false);
                if (var2 != null) {
                  ProgressSubmission.field_t = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_alert_doublespace", false);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_p = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_alert_passchars", false);
                if (null != var2) {
                  ClientSharedState.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_alert_passrepeated", false);
                if (var2 != null) {
                  BufferedRandomAccessFile.field_j = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_alert_passlength", false);
                if (null != var2) {
                  ModalDialog.field_M = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_alert_passcontainsname", false);
                if (null != var2) {
                  NanoFrameTimer.field_i = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_alert_passcontainsemail", false);
                if (null != var2) {
                  SocketConnector.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_alert_passcontainsname_partial", false);
                if (null != var2) {
                  SecondaryNodeDeque.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_alert_checkname", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_alert_invalidemail", false);
                if (null != var2) {
                  RasterSnapshotPool.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_alert_email_unavailable", false);
                if (var2 != null) {
                  AccountNameResponse.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_alert_invaliddate", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_alert_invalidage", false);
                if (var2 != null) {
                  AgeValidator.field_m = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_alert_yearrange", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_alert_mismatch", false);
                if (null != var2) {
                  SecondaryNodeQueue.field_e = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_passwordvalid", false);
                if (null != var2) {
                  LoginCredentials.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_emailvalid", false);
                if (var2 != null) {
                  MusicPatchPcmStream.field_p = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("create_account_success", false);
                if (null != var2) {
                  MusicPatchNode.field_q = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("invalid_name", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("cannot_add_yourself", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unable_to_add_friend", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unable_to_add_ignore", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unable_to_delete_friend", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unable_to_delete_ignore", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("friendlistfull", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("friendlistdupe", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("friendnotfound", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("ignorelistfull", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("ignorelistdupe", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("ignorenotfound", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("removeignorefirst", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("removefriendfirst", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("enterfriend_add", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("enterfriend_del", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("enterignore_add", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("enterignore_del", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("text_removed_from_game", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("text_lobby_pleaselogin_free", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("opengl", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("sse", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("purejava", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("waitingfor_graphics", false);
                if (var2 != null) {
                  StrongCacheEntry.field_w = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("waitingfor_models", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("waitingfor_fonts", false);
                if (var2 != null) {
                  SecondaryNodeHashTable.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("waitingfor_soundeffects", false);
                if (null != var2) {
                  IntegerRecordRequest.field_h = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("waitingfor_music", false);
                if (null != var2) {
                  EquipmentCatalog.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("waitingfor_instruments", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("waitingfor_levels", false);
                if (var2 != null) {
                  EditableTextField.field_R = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("waitingfor_extradata", false);
                if (null != var2) {
                  IntrusiveDeque.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("waitingfor_languages", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("waitingfor_textures", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("waitingfor_animations", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("loading_graphics", false);
                if (null != var2) {
                  GameTextArchiveLoader.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("loading_models", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("loading_fonts", false);
                if (null != var2) {
                  ValidationStatusWidget.field_S = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("loading_soundeffects", false);
                if (null != var2) {
                  SquadInventory.field_b = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("loading_music", false);
                if (var2 != null) {
                  ContactListEntry.field_Nb = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("loading_instruments", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("loading_levels", false);
                if (var2 != null) {
                  TutorialText.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("loading_extradata", false);
                if (var2 != null) {
                  MembershipOfferParameters.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("loading_languages", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("loading_textures", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("loading_animations", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unpacking_graphics", false);
                if (var2 != null) {
                  IsaacCipher.field_h = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unpacking_models", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unpacking_soundeffects", false);
                if (null != var2) {
                  AccountNameAvailabilityValidator.field_q = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unpacking_music", false);
                if (null != var2) {
                  IndexedSpriteState.field_e = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unpacking_levels", false);
                if (var2 != null) {
                  ClientErrorsAndLoadingText.field_f = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unpacking_languages", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unpacking_animations", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unpacking_toolkit", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("instructions", false);
                if (null != var2) {
                  ClientSharedState.field_e = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("tutorial", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("playtutorial", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("sound_colon", false);
                if (var2 != null) {
                  MarkerScaleStyle.field_d = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("music_colon", false);
                if (var2 != null) {
                  CampaignSaveQueue.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("fullscreen", false);
                if (null != var2) {
                  ArchiveProvider.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("screensize", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("highscores", false);
                if (null != var2) {
                  HighscoreAndMembershipAssets.field_h = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rankings", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("achievements", false);
                if (var2 != null) {
                  DelayedGamePacket.field_j = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("achievementsthisgame", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("achievementsthissession", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("watchintroduction", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("quit", false);
                if (var2 != null) {
                  ModalDialog.field_I = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("login_createaccount", false);
                if (null != var2) {
                  FullscreenFocusCanvas.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("tohighscores", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("returntomainmenu", false);
                if (var2 != null) {
                  WidgetNode.field_qb = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("returntopausemenu", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("returntooptionsmenu_notpaused", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mainmenu", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("pausemenu", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("optionsmenu_notpaused", false);
                if (null != var2) {
                  NodeHashTableIterator.field_d = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("menu", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("selectlevel", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("nextlevel", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("startgame", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("newgame", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("resumegame", false);
                if (null != var2) {
                  GameArchiveAndMembershipSupport.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("resumetutorial", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("skip", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("skiptutorial", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("skipending", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("restartlevel", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("endtest", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("endgame", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("endtutorial", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("ok", false);
                if (null != var2) {
                  BattleUnit.field_lb = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("on", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("off", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("previous", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("prev", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("next", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("graphics_colon", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("hotseatmultiplayer", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("entermultiplayerlobby", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("singleplayergame", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("returntogame", false);
                if (var2 != null) {
                  ValidatedTextField.field_bb = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("endgameresign", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("offerdraw", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("canceldraw", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("acceptdraw", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                var2 = IntHashTable.readLocalizedGameTextBytes("resign", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("returntolobby", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("cont", false);
                if (null != var2) {
                  DialogFadePhase.field_e = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("continue_spectating", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("messages", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("graphics_fastest", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("graphics_medium", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("graphics_best", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("graphics_directx", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("graphics_opengl", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("graphics_java", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("graphics_quality_high", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("graphics_quality_low", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("graphics_mode", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("graphics_quality", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mode", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("quality", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("keys", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("objective", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("currentobjective", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("pressescforpausemenu", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("pressescforpausemenuortoskiptutorial", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("pressescforoptionsmenu_doesntpause", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("pressescforoptionsmenu_doesntpause_short", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("powerups", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("latestlevel_suffix", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unreachedlevel_name", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unreachedlevel_cannotplayreason", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unreachedlevel_cannotplayreason_shorter", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unreachedworld_cannotplayreason", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("memberslevel_name", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("memberslevel_cannotplayreason", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("membersworld_cannotplayreason", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unreachedlevel_createtip", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unreachedlevel_createtip_line1", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unreachedlevel_createtip_line2", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("unreachedlevel_logintip", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("memberslevel_logintip", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("displayname_none", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("levelxofy1", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("levelxofy2", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("levelxofy", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("ingame_level", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mouseoveranicon", false);
                if (null != var2) {
                  MembershipMenuHelpers.field_a = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("notyetachieved", false);
                if (var2 != null) {
                  StatefulWidgetStyle.field_z = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("achieved", false);
                if (null != var2) {
                  GameKeyHandler.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("orbpoints", false);
                if (var2 != null) {
                  ClientArchiveResources.field_e = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("orbcoins", false);
                if (null != var2) {
                  RichTextWidget.field_L = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("orbpoints_colon", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("orbcoins_colon", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("achieved_colon_description", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("secretachievement", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("no_highscores", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("hs_name", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("hs_level", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("hs_fromlevel", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("hs_tolevel", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("hs_score", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("hs_end", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("ingame_score", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("score_colon", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_leavegame", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_offerrematch", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_offerrematch_unrated", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_acceptrematch", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_acceptrematch_unrated", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_cancelrematch", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_cancelrematch_unrated", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_rematchnewgame", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_rematchnewgame_unrated", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_x_wantstodraw", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_x_offersrematch", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_x_offersrematch_unrated", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_youofferrematch", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_youofferrematch_unrated", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_youofferdraw", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_youresigned", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_youresigned_rematch", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_x_hasresignedandleft", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_x_hasresigned_rematch", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_x_hasresigned", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_x_hasleft", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_x_haswon", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_youhavewon", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_gamedrawn", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_timeremaining", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_x_turn", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_yourturn", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("gameover", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_hidechat", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_showchat_nounread", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_showchat_unread1", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mp_showchat_unread2", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("click_to_quickchat", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("autorespond", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("quickchat_help", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("quickchat_help_title", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("quickchat_shortcut_help,0", false);
                if (var2 != null) {
                  QuickChatMenu.field_d[0] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("quickchat_shortcut_help,1", false);
                if (null != var2) {
                  QuickChatMenu.field_d[1] = BrowserCookieSupport.decodeCp1252Bytes(StartupFrameRenderer.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("quickchat_shortcut_help,2", false);
                if (var2 != null) {
                  QuickChatMenu.field_d[2] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("quickchat_shortcut_help,3", false);
                if (null != var2) {
                  QuickChatMenu.field_d[3] = BrowserCookieSupport.decodeCp1252Bytes(StartupFrameRenderer.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("quickchat_shortcut_help,4", false);
                if (null != var2) {
                  QuickChatMenu.field_d[4] = BrowserCookieSupport.decodeCp1252Bytes(StartupFrameRenderer.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("quickchat_shortcut_help,5", false);
                if (var2 != null) {
                  QuickChatMenu.field_d[5] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("quickchat_shortcut_keys,0", false);
                if (var2 != null) {
                  LoginPanel.field_J[0] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("quickchat_shortcut_keys,1", false);
                if (var2 != null) {
                  LoginPanel.field_J[1] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("quickchat_shortcut_keys,2", false);
                if (null != var2) {
                  LoginPanel.field_J[2] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("quickchat_shortcut_keys,3", false);
                if (var2 != null) {
                  LoginPanel.field_J[3] = BrowserCookieSupport.decodeCp1252Bytes(StartupFrameRenderer.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("quickchat_shortcut_keys,4", false);
                if (var2 != null) {
                  LoginPanel.field_J[4] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("quickchat_shortcut_keys,5", false);
                if (var2 != null) {
                  LoginPanel.field_J[5] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("keychar_the_character_under_questionmark", false);
                if (null != var2) {
                  InputValidationStatus.decodeCp1252Byte(var2[0], -24538);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rating_noratings", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rating_rating", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rating_played", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rating_won", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rating_lost", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rating_drawn", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("benefits_fullscreen", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("benefits_noadverts", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("benefits_price", false);
                if (null != var2) {
                  HighscoreAndMembershipAssets.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("members_expansion_benefits,0", false);
                if (var2 != null) {
                  SectorCacheStore.field_c[0] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("members_expansion_benefits,1", false);
                if (var2 != null) {
                  SectorCacheStore.field_c[1] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("members_expansion_benefits,2", false);
                if (null != var2) {
                  SectorCacheStore.field_c[2] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("members_expansion_price_top", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("members_expansion_price_bottom", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("reconnect_lost_seq,0", false);
                if (null != var2) {
                  ProgressDialog.field_db[0] = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("reconnect_lost_seq,1", false);
                if (null != var2) {
                  ProgressDialog.field_db[1] = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("reconnect_lost_seq,2", false);
                if (var2 != null) {
                  ProgressDialog.field_db[2] = BrowserCookieSupport.decodeCp1252Bytes(StartupFrameRenderer.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("reconnect_lost_seq,3", false);
                if (var2 != null) {
                  ProgressDialog.field_db[3] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("reconnect_lost", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("reconnect_restored", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("reconnect_please_check", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("reconnect_wait", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("reconnect_retry", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("reconnect_resume", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("reconnect_or", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("reconnect_exitfs", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("reconnect_exitfs_quit", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("reconnect_quit", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("reconnect_check_fs", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("reconnect_check_nonfs", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("fs_accept_beforeaccept", false);
                if (null != var2) {
                  BattleIndicatorBuffer.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("fs_button_accept", false);
                if (var2 != null) {
                  BattleUnit.field_o = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("fs_accept_afteraccept", false);
                if (var2 != null) {
                  SquadMemberProfile.field_l = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("fs_button_cancel", false);
                if (null != var2) {
                  ContactListEntry.field_Ob = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("fs_accept_aftercancel", false);
                if (null != var2) {
                  ProxySocketConnector.field_h = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("fs_accept_countdown_sing", false);
                if (var2 != null) {
                  DropTargetWidgetContainer.field_H = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("fs_accept_countdown_pl", false);
                if (var2 != null) {
                  GameLoginFlow.field_b = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("fs_nonmember", false);
                if (null != var2) {
                  DelegatingCanvas.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("fs_button_close", false);
                if (var2 != null) {
                  RasterBuffer.field_e = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("fs_button_members", false);
                if (null != var2) {
                  BufferedRandomAccessFile.field_g = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("fs_unavailable", false);
                if (null != var2) {
                  SecondaryNodeDeque.field_d = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("fs_unavailable_try_signed_applet", false);
                if (var2 != null) {
                  DelayedGamePacket.field_h = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("fs_focus", false);
                if (null != var2) {
                  CachedArchiveSource.field_i = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("fs_focus_or_resolution", false);
                if (var2 != null) {
                  PcmPlayerPump.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("fs_timeout", false);
                if (null != var2) {
                  GameArchiveAndMembershipSupport.field_a = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("fs_button_tryagain", false);
                if (null != var2) {
                  LevelEditor.field_h = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("graphics_ui_fs_countdown", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mb_caption_title", false);
                if (null != var2) {
                  MidiNoteMask.field_l = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mb_including_gamename", false);
                if (var2 != null) {
                  AccountNameAvailabilityValidator.field_p = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mb_full_access_1", false);
                if (null != var2) {
                  ModalDialogHost.field_J = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mb_full_access_2", false);
                if (null != var2) {
                  SquadMemberProfile.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mb_achievement_count_1", false);
                if (null != var2) {
                  ArchiveProvider.field_b = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mb_achievement_count_2", false);
                if (var2 != null) {
                  WidgetStyleLayer.field_j = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mb_exclusive_1", false);
                if (null != var2) {
                  StartupFrameRenderer.field_c = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mb_exclusive_2", false);
                if (null != var2) {
                  DirectByteStorage.field_k = BrowserCookieSupport.decodeCp1252Bytes(param0 ^ 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("me_extra_benefits", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("hs_friend_tip", false);
                if (var2 != null) {
                  StartupFrameRenderer.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("hs_friend_tip_multi", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("hs_mode_name,0", false);
                if (var2 != null) {
                  HighscoreFilterAndRanking.field_b[0] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("hs_mode_name,1", false);
                if (var2 != null) {
                  HighscoreFilterAndRanking.field_b[1] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("hs_mode_name,2", false);
                if (var2 != null) {
                  HighscoreFilterAndRanking.field_b[2] = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rating_mode_name,0", false);
                if (var2 != null) {
                  InputValidationStatus.field_d[0] = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rating_mode_name,1", false);
                if (null != var2) {
                  InputValidationStatus.field_d[1] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rating_mode_long_name,0", false);
                if (var2 != null) {
                  AgeValidator.field_o[0] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("rating_mode_long_name,1", false);
                if (null != var2) {
                  AgeValidator.field_o[1] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("graphics_config_fixed_size", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("graphics_config_resizable", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("graphics_config_fullscreen", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("graphics_config_done", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("graphics_config_apply", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("graphics_config_title", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("graphics_config_instruction", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("graphics_config_need_memory", false);
                if (var2 != null) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("pleasewait_dotdotdot", false);
                if (null != var2) {
                  MusicPatchPcmStream.field_o = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("serviceunavailable", false);
                if (var2 != null) {
                  BattleUnit.field_bb = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("createtouse", false);
                if (var2 != null) {
                  ValidationStatusIcon.field_N = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("achievementsoffline", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("warning", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("DEFAULT_PLAYER_NAME", false);
                if (var2 != null) {
                  AchievementNotification.field_k = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin1", false);
                if (var2 != null) {
                  FullscreenNoticeType.field_a = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin2,1", false);
                if (var2 != null) {
                  LoginMethodPreference.field_e[1] = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin2,2", false);
                if (null != var2) {
                  LoginMethodPreference.field_e[2] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin2,3", false);
                if (null != var2) {
                  LoginMethodPreference.field_e[3] = BrowserCookieSupport.decodeCp1252Bytes(StartupFrameRenderer.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin2,4", false);
                if (var2 != null) {
                  LoginMethodPreference.field_e[4] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin2,5", false);
                if (null != var2) {
                  LoginMethodPreference.field_e[5] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin2,6", false);
                if (null != var2) {
                  LoginMethodPreference.field_e[6] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin2,7", false);
                if (var2 != null) {
                  LoginMethodPreference.field_e[7] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin3,1", false);
                if (var2 != null) {
                  ClientNoticeSelectionState.field_d[1] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin3,2", false);
                if (var2 != null) {
                  ClientNoticeSelectionState.field_d[2] = BrowserCookieSupport.decodeCp1252Bytes(StartupFrameRenderer.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin3,3", false);
                if (null != var2) {
                  ClientNoticeSelectionState.field_d[3] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin3,4", false);
                if (null != var2) {
                  ClientNoticeSelectionState.field_d[4] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin3,5", false);
                if (null != var2) {
                  ClientNoticeSelectionState.field_d[5] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin3,6", false);
                if (null != var2) {
                  ClientNoticeSelectionState.field_d[6] = BrowserCookieSupport.decodeCp1252Bytes(StartupFrameRenderer.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin3,7", false);
                if (null != var2) {
                  ClientNoticeSelectionState.field_d[7] = BrowserCookieSupport.decodeCp1252Bytes(StartupFrameRenderer.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("discard", false);
                if (null != var2) {
                  AccountCreationAndTokenLogin.field_b = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin4,1", false);
                if (var2 != null) {
                  DebriefDiscardText.field_a[1] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin4,2", false);
                if (null != var2) {
                  DebriefDiscardText.field_a[2] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin4,3", false);
                if (var2 != null) {
                  DebriefDiscardText.field_a[3] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin4,4", false);
                if (null != var2) {
                  DebriefDiscardText.field_a[4] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin4,5", false);
                if (null != var2) {
                  DebriefDiscardText.field_a[5] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin4,6", false);
                if (null != var2) {
                  DebriefDiscardText.field_a[6] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin4,7", false);
                if (null != var2) {
                  DebriefDiscardText.field_a[7] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin_notloggedin", false);
                if (null != var2) {
                  BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin_alternate,1", false);
                if (null != var2) {
                  GrowableIntArray.field_k[1] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin_alternate,2", false);
                if (var2 != null) {
                  GrowableIntArray.field_k[2] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin_alternate,3", false);
                if (var2 != null) {
                  GrowableIntArray.field_k[3] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin_alternate,4", false);
                if (null != var2) {
                  GrowableIntArray.field_k[4] = BrowserCookieSupport.decodeCp1252Bytes(StartupFrameRenderer.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin_alternate,5", false);
                if (var2 != null) {
                  GrowableIntArray.field_k[5] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin_alternate,6", false);
                if (null != var2) {
                  GrowableIntArray.field_k[6] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("mustlogin_alternate,7", false);
                if (null != var2) {
                  GrowableIntArray.field_k[7] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("subscription_cost_monthly,0", false);
                if (null != var2) {
                  QuickChatPhraseRepository.field_b[0] = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("subscription_cost_monthly,1", false);
                if (null != var2) {
                  QuickChatPhraseRepository.field_b[1] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("subscription_cost_monthly,2", false);
                if (var2 != null) {
                  QuickChatPhraseRepository.field_b[2] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("subscription_cost_monthly,3", false);
                if (null != var2) {
                  QuickChatPhraseRepository.field_b[3] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("subscription_cost_monthly,4", false);
                if (var2 != null) {
                  QuickChatPhraseRepository.field_b[4] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("subscription_cost_monthly,5", false);
                if (var2 != null) {
                  QuickChatPhraseRepository.field_b[5] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("subscription_cost_monthly,6", false);
                if (var2 != null) {
                  QuickChatPhraseRepository.field_b[6] = BrowserCookieSupport.decodeCp1252Bytes(StartupFrameRenderer.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("subscription_cost_monthly,7", false);
                if (null != var2) {
                  QuickChatPhraseRepository.field_b[7] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("subscription_cost_monthly,8", false);
                if (null != var2) {
                  QuickChatPhraseRepository.field_b[8] = BrowserCookieSupport.decodeCp1252Bytes(param0 - 3, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("subscription_cost_monthly,9", false);
                if (var2 != null) {
                  QuickChatPhraseRepository.field_b[9] = BrowserCookieSupport.decodeCp1252Bytes(StartupFrameRenderer.bitwiseXor(param0, 3), var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("subscription_cost_monthly,10", false);
                if (null != var2) {
                  QuickChatPhraseRepository.field_b[10] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("subscription_cost_monthly,11", false);
                if (null != var2) {
                  QuickChatPhraseRepository.field_b[11] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("subscription_cost_monthly,12", false);
                if (var2 != null) {
                  QuickChatPhraseRepository.field_b[12] = BrowserCookieSupport.decodeCp1252Bytes(0, var2);
                }
                var2 = IntHashTable.readLocalizedGameTextBytes("sentence_separator", false);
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
          stackIn_15_0 = ClientNoticeSelectionState.field_d[var4_int];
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
          RasterSnapshotPool.field_a.addFirst(var1, -16611);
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
