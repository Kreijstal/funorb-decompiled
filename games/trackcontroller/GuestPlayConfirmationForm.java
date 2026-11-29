/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GuestPlayConfirmationForm extends DequeWidgetContainer implements ButtonListener {
    private ButtonWidget field_E;
    private ButtonWidget field_C;
    static GameServiceMode field_D;
    static int field_F;
    private ButtonWidget field_G;
    static java.awt.Frame field_H;

    final static Model decodePackedLogoMesh(BitPacketBuffer param0, boolean param1) {
        int stackIn_28_0 = 0;
        int stackIn_28_1 = 0;
        Model stackIn_35_0 = null;
        RuntimeException stackIn_39_0 = null;
        StringBuilder stackIn_39_1 = null;
        String stackIn_40_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        Model var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        var8 = TrackController.field_F ? 1 : 0;
        try {
          var2_int = param0.readBits(0, 8);
          if (var2_int > 0) {
            throw new IllegalStateException("" + var2_int);
          }
          var3 = ValidatedTextField.readBooleanBit((byte) -68, param0) ? 1 : 0;
          if (param1) {
            field_H = (java.awt.Frame) null;
          }
          var4 = ValidatedTextField.readBooleanBit((byte) -68, param0) ? 1 : 0;
          var5 = new Model();
          var5.field_q = (short)param0.readBits(0, 16);
          var5.field_y = DebouncedFieldValidator.readPackedShortArray(16, var5.field_y, param0, 115);
          var5.field_o = DebouncedFieldValidator.readPackedShortArray(16, var5.field_o, param0, 39);
          var5.field_S = DebouncedFieldValidator.readPackedShortArray(16, var5.field_S, param0, 97);
          var5.field_E = (short)param0.readBits(0, 16);
          var5.field_O = DebouncedFieldValidator.readPackedShortArray(16, var5.field_O, param0, 114);
          var5.field_g = DebouncedFieldValidator.readPackedShortArray(16, var5.field_g, param0, 99);
          var5.field_d = DebouncedFieldValidator.readPackedShortArray(16, var5.field_d, param0, 95);
          if (var3 != 0) {
            var5.field_l = (short)param0.readBits(0, 16);
            var5.field_j = DebouncedFieldValidator.readPackedShortArray(16, var5.field_j, param0, 30);
            var5.field_R = DebouncedFieldValidator.readPackedShortArray(16, var5.field_R, param0, 117);
            var5.field_b = DebouncedFieldValidator.readPackedShortArray(16, var5.field_b, param0, 126);
            var5.field_G = DebouncedFieldValidator.readPackedShortArray(16, var5.field_G, param0, 64);
            var5.field_r = DebouncedFieldValidator.readPackedShortArray(16, var5.field_r, param0, 67);
            var5.field_J = DebouncedFieldValidator.readPackedShortArray(16, var5.field_J, param0, 88);
          }
          if (var4 != 0) {
            param0.readBits(0, 16);
            var5.field_m = DebouncedFieldValidator.readPackedShortArray(16, var5.field_m, param0, 55);
            var5.field_H = DebouncedFieldValidator.readPackedShortArray(16, var5.field_H, param0, 51);
            var5.field_Q = DebouncedFieldValidator.readPackedShortArray(16, var5.field_Q, param0, 68);
            var5.field_I = DebouncedFieldValidator.readPackedShortArray(16, var5.field_I, param0, 103);
            var5.field_A = DebouncedFieldValidator.readPackedShortArray(16, var5.field_A, param0, 102);
          }
          if (ValidatedTextField.readBooleanBit((byte) -68, param0)) {
            var5.field_e = DebouncedFieldValidator.readPackedShortArray(16, var5.field_e, param0, 78);
          }
          if (ValidatedTextField.readBooleanBit((byte) -68, param0)) {
            var5.field_x = NineSliceFrame.readPackedByteArray(-26947, param0, var5.field_x, 16);
            var6 = 0;
            var7 = 0;
            while (true) {
              if (var7 < var5.field_x.length) {
                stackIn_28_0 = 255 & var5.field_x[var7];
                stackIn_28_1 = var6;
                if (var8 == 0) {
                  if (stackIn_28_0 > stackIn_28_1) {
                    var6 = var5.field_x[var7] & 255;
                  }
                  var7++;
                  continue;
                }
              } else {
                stackIn_28_0 = -1;
                stackIn_28_1 = ~var6;
              }
              if (stackIn_28_0 != stackIn_28_1) {
                var5.field_a = (byte)(1 + var6);
                if (var8 == 0) {
                  break;
                }
              }
              var5.field_x = null;
              break;
            }
          }
          stackIn_35_0 = var5;
          return stackIn_35_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_39_0 = var2;
          stackIn_39_1 = new StringBuilder().append("sf.F(");
          if (param0 == null) {
            stackIn_40_2 = "null";
          } else {
            stackIn_40_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_39_0), ((StringBuilder) (Object) stackIn_39_1).append(stackIn_40_2).append(',').append(param1).append(')').toString());
        }
    }

    final static boolean isAccountNameSeparator(char param0, int param1) {
        RuntimeException var2 = null;
        boolean stackIn_16_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -33) {
            GuestPlayConfirmationForm.decodePackedLogoMesh((BitPacketBuffer) null, true);
          }
          stackIn_16_0 = (param0 == 160) || (param0 == 32) || (param0 == 95) || (param0 == 45);
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var2), "sf.G(" + param0 + ',' + param1 + ')');
        }
    }

    final boolean handleKey(byte param0, char param1, UiWidget param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        boolean stackIn_5_0 = false;
        boolean stackIn_10_0 = false;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey((byte) 117, param1, param2, param3)) {
            return true;
          }
          if (98 == param3) {
            stackIn_5_0 = this.focusPreviousChild(param2, -125);
            return stackIn_5_0;
          }
          if (param3 == 99) {
            stackIn_10_0 = this.focusNextChild(param2, true);
            return stackIn_10_0;
          }
          var5_int = -53 % ((17 - param0) / 51);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_16_0 = var5;
          stackIn_16_1 = new StringBuilder().append("sf.GA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void loadSharedInterfaceText(byte param0, Archive param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2635_0;
            StringBuilder stackIn_2635_1;
            String stackIn_2636_2;
            RuntimeException decompiledCaughtException;
            byte[] var2;
            RuntimeException var2_ref;
            int var3;
            int var4;
            int var5;
            byte param0;
            Archive param1;
            boolean finished;
            ClientTextLoader(byte initialParam0, Archive initialParam1) {
                this.param0 = initialParam0;
                this.param1 = initialParam1;
                this.stackIn_2635_0 = null;
                this.stackIn_2635_1 = null;
                this.stackIn_2636_2 = null;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
                this.var4 = 0;
                this.var5 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                InterfaceFontAndSpriteResources.field_e = param1;
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "loginm3");
                if (var2 != null) {
                  PendingProgressQuery.field_j = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "loginm2");
                if (null != var2) {
                  PendingAchievementSubmission.field_m = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "loginm1");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "idlemessage20min");
                if (var2 != null) {
                  PackedTrackCellDirection.field_k = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "error_js5crc");
                if (null != var2) {
                  DisplayNameSelectionPanel.field_G = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "error_js5io");
                if (null != var2) {
                  ProxySocketConnector.field_f = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "error_js5connect_full");
                if (null != var2) {
                  ResizableModalDialog.field_I = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "error_js5connect");
                if (var2 != null) {
                  RichTextWidget.field_J = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "login_gameupdated");
                if (null != var2) {
                  CommonInterfaceAssets.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_unable");
                if (var2 != null) {
                  RotarySelectorRenderer.field_c = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_ineligible");
                if (var2 != null) {
                  DirectByteStorage.field_h = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "usernameprompt");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "passwordprompt");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "andagainprompt");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "ticketing_read");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "ticketing_ignore");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "ticketing_oneunread");
                if (var2 != null) {
                  QuickChatPhraseDefinition.field_x = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "ticketing_xunread");
                if (null != var2) {
                  PacketBuffer.field_l = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "ticketing_gotowebsite");
                if (null != var2) {
                  MouseInputHandler.field_e = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "ticketing_waitingformessages");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_chat_on");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_chat_friends");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_chat_off");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_chat_lobby");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_chat_public");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_chat_ignore");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_chat_tips");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_chat_game");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_chat_private");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_x_entered_game");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_x_joined_your_game");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_x_entered_other_game");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_x_left_lobby");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_x_lost_con");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_x_cannot_join_full");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_x_cannot_join_inprogress");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_x_declined_invite");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_x_withdrew_request");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_x_removed");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_x_dropped_out");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_entered_other_game");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_game_is_full");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_game_has_started");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_you_declined_invite");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_invite_withdrawn");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_request_declined");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_request_withdrawn");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_all_players_have_left");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_lobby_name");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_lobby_rating");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_lobby_friend_add");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_lobby_friend_rm");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_lobby_name_add");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_lobby_name_rm");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_lobby_location");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_gamelist_all_games");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_gamelist_status");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_gamelist_owner");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_gamelist_players");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_gamelist_avg_rating");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_gamelist_options");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_gamelist_elapsed_time");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_play_rated");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_create_unrated");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_options");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_options_whocanjoin");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_options_players");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_options_dontmind");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_options_allow_spectate");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_options_ratedgametype");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "yes");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "no");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_invite_players");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "close");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "add_x_to_friends");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "add_x_to_ignore");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rm_x_from_friends");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rm_x_from_ignore");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "send_pm_to_x");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "send_qc_to_x");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "send_pm");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "invite_accept_xs_game");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "invite_decline_xs_game");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "join_xs_game");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "join_request_xs_game");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "join_withdraw_request_xs_game");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_gameopt_kick_x_from_this_game");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_gameopt_withdraw_invite_to_x");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_gameopt_accept_x_into_game");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_gameopt_reject_x_from_game");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_gameopt_invite_x_to_game");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "report_x_for_abuse");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unable_to_send_message_password_a");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unable_to_send_message_password_b");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_chat_lobby_show_all");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_chat_lobby_friends_only");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_chat_lobby_friends");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_chat_lobby_hide");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_chat_game_show_all");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_chat_game_friends_only");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_chat_game_friends");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_chat_game_hide");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_chat_pm_show_all");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_chat_pm_friends_only");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_chat_pm_friends");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mu_chat_invisible_and_silent_mode");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "you_have_been_removed_from_xs_game");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "your_rating_is_x");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "you_are_on_x_server");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rated_game");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unrated_game");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rated_game_tips");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "searching_for_opponent_singular");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "searching_for_opponents_plural");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "find_opponent_singular");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "find_opponents_plural");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rated_game_tips_setup_singular");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rated_game_tips_setup_plural");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "waiting_to_start_hint");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "your_game");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "game_full");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "join_requests_one");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "join_requests_many");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "xs_game");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "waiting_for_x_to_start_game");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "game_options_changed");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "players_x_of_y");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "message_lobby");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "quickchat_lobby");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "message_game");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "message_team");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "quickchat_game");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "kick");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "inviting_x");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "x_wants_to_join");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "accept");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "reject");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "invite");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "status_concluded");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "status_spectate");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "status_playing");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "status_join");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "status_private");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "status_full");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "players_in_game");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "you_are_invited_to_xs_game");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "asking_to_join_xs_game");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "who_can_join");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "you_can_join");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "you_can_ask_to_join");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "you_cannot_join_in_progress");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "you_can_spectate");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "you_can_not_spectate");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "spectate_xs_game");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "hide_players_in_xs_game");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "show_players_in_xs_game");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "connecting_to_friend_server_twoline");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "loading");
                if (var2 != null) {
                  LevelCatalog.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "offline");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "multiconst_invite_only");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "multiconst_clan");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "multiconst_friends");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "multiconst_similar_rating");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "multiconst_open");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "no_options_available");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "reportabuse");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "presstabtochat");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "pressf10toquickchat");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "dob_chatdisabled");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "dob_enterforchat");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "tab_hidechattemporarily");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "esc_cancelprivatemessage");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "esc_cancelthisline");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "privatequickchat_from_x");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "privatequickchat_to_x");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "privatechat_blankarea_explanation");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "publicchat_unavailable_ratedgame");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "privatechat_friend_offline");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "privatechat_friend_notlisted");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "chatviewscrolledup");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "thisisrunescapeclan");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "thisisrunescapeclan_notowner");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "runescapeclan");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rated_membersonly");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_membersonly");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_1moreratedgame");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_moreratedgames");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_needrating");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_unratedonly");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_notunlocked");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_cannotbecombined1");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_cannotbecombined2");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_playernotmember");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_younotmember");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_playerneedsrating");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_youneedrating");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_playerneedsratedgames");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_youneedratedgames");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_playerneeds1ratedgame");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_youneed1ratedgame");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_playerhasntunlocked");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_youhaventunlocked");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_trychanging1");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_trychanging2");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_needchanging1");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_needchanging2");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_mightchange");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_playersdontqualify");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_playersdontqualify_selectgametab");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_unselectedoptions");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_pleaseselectoption1");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_pleaseselectoption2");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_badnumplayers");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_inviteplayers_or_trychanging1");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_inviteplayers_or_trychanging2");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_novalidcombos");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameopt_pleasetrychanging");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "ra_title");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "ra_mutethisplayer");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "ra_suggestmute");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "ra_intro");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "ra_intro_no_name");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "ra_explanation");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rule_pillar_0");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rule_0_0");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rule_0_1");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rule_0_2");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rule_0_3");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rule_0_4");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rule_0_5");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rule_pillar_1");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rule_1_0");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rule_1_1");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rule_1_2");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rule_1_3");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rule_1_4");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rule_pillar_2");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rule_2_0");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rule_2_1");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rule_2_2");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "createafreeaccount");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "cancel");
                if (null != var2) {
                  Cp1252AndAccountSupport.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "pleaselogintoplay");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "pleaselogin");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "pleaselogin_member");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "invaliduserorpass");
                if (var2 != null) {
                  GameServiceMode.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "pleasetryagain");
                if (var2 != null) {
                  MouseInputHandler.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "pleasereenterpass");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "playfreeversion");
                if (var2 != null) {
                  ArchiveSourceManager.field_h = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "reloadgame");
                if (null != var2) {
                  PendingProgressSubmission.field_r = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "toserverlist");
                if (null != var2) {
                  LevelData.field_y = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "tocustomersupport");
                if (var2 != null) {
                  LoginAndAchievementPackets.field_c = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "changedisplayname");
                if (var2 != null) {
                  ByteStorage.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "returntohomepage");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "justplay");
                if (null != var2) {
                  DebouncedFieldValidator.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "justplay_excl");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "login");
                if (null != var2) {
                  NameSuggestionsPanel.field_H = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "goback");
                if (null != var2) {
                  UiWidget.field_v = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "otheroptions");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "proceed");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "connectingtoserver");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "pleasewait");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "logging_in");
                if (null != var2) {
                  ProgressDialog.field_Z = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "reconnect");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "backtoerror");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "pleasecheckinternet");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "attemptingtoreconnect");
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "connectionlost_reconnecting");
                if (var2 != null) {
                  FullscreenAndProjectionSupport.field_c = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "connectionlost_withreason");
                if (var2 != null) {
                  CameraDepthAndAccountState.field_b = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "passwordverificationrequired");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "invalidpass");
                if (null != var2) {
                  GzipDecompressor.field_e = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "retry");
                if (var2 != null) {
                  GameScreenState.field_c = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "back");
                if (null != var2) {
                  LevelData.field_p = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "exitfullscreenmode");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "quittowebsite");
                if (null != var2) {
                  MeshMaterial.field_b = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "connectionrestored");
                if (null != var2) {
                  ViewportSizingController.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "warning_ifyouquit");
                if (null != var2) {
                  DialogMessagePane.field_E = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "warning_ifyouquitorleavepage");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "resubscribe_withoutlosing_fs");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "resubscribe_withoutlosing");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "customersupport_withoutlosing_fs");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "customersupport_withoutlosing");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "js5help_withoutlosing_fs");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "js5help_withoutlosing");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "checkinternet_withoutlosing_fs");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "checkinternet_withoutlosing");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_intro");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_sameaccounttip_unnamed");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "dateofbirthprompt");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "fetchingcountrylist");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "countryprompt");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "countrylisterror");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "theonlypersonalquestions");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_submittingdata");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "check");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_pleasechooseausername");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_usernameblurb");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "checkingavailability");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "checking");
                if (null != var2) {
                  WhirlpoolDigest.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_namealreadytaken");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_sameaccounttip_named");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_nosuggestions");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_alternativelygoback");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_available");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_willnowshowtermsandconditions");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "fetchingterms");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "termserror");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_iagree");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_idisagree");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_pleasescrolldowntoaccept");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_linkaddress");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "openinpopupwindow");
                if (var2 != null) {
                  AchievementIconResources.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create");
                if (var2 != null) {
                  PendingProgressSubmission.field_i = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_pleasechooseapassword");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_passwordblurb");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_nevergivepassword");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "creatingyouraccount");
                if (var2 != null) {
                  LabeledWidgetContainer.field_J = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_youmustaccept");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_passwordsdifferent");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_success");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "day");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "month");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "year");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "monthnames,0");
                if (var2 != null) {
                  PcmOutputWorker.field_c[0] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "monthnames,1");
                if (var2 != null) {
                  PcmOutputWorker.field_c[1] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "monthnames,2");
                if (var2 != null) {
                  PcmOutputWorker.field_c[2] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "monthnames,3");
                if (var2 != null) {
                  PcmOutputWorker.field_c[3] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "monthnames,4");
                if (null != var2) {
                  PcmOutputWorker.field_c[4] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "monthnames,5");
                if (null != var2) {
                  PcmOutputWorker.field_c[5] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "monthnames,6");
                if (var2 != null) {
                  PcmOutputWorker.field_c[6] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "monthnames,7");
                if (null != var2) {
                  PcmOutputWorker.field_c[7] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "monthnames,8");
                if (var2 != null) {
                  PcmOutputWorker.field_c[8] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "monthnames,9");
                if (null != var2) {
                  PcmOutputWorker.field_c[9] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "monthnames,10");
                if (null != var2) {
                  PcmOutputWorker.field_c[10] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "monthnames,11");
                if (null != var2) {
                  PcmOutputWorker.field_c[11] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_welcome");
                if (var2 != null) {
                  LeaderboardRequestAndAccountSupport.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_u13_welcome");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_createanaccount");
                if (null != var2) {
                  LoginAndAchievementPackets.field_f = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_username");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_displayname");
                if (var2 != null) {
                  KeyCodeAndFontSupport.field_b = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_password");
                if (var2 != null) {
                  DisplayModeAndClientState.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_password_confirm");
                if (null != var2) {
                  PendingRankingTableRequest.field_r = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_email");
                if (null != var2) {
                  LeaderboardRequestAndAccountSupport.field_b = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_email_confirm");
                if (null != var2) {
                  EmailConfirmationResources.field_b = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_age");
                if (null != var2) {
                  TextFieldValidator.field_j = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_u13_email");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_u13_email_confirm");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_dob");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_country");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_alternatives_header");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_alternatives_select");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_suggestions");
                if (null != var2) {
                  RichTextWidget.field_K = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_more_suggestions");
                if (var2 != null) {
                  AccountNameValidationResult.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_select_alternative");
                if (null != var2) {
                  ByteArrayPoolSupport.field_b = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_optin_news");
                if (var2 != null) {
                  GameKeyHandler.field_c = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_agreeterms");
                if (null != var2) {
                  EmailValidationResult.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_u13terms");
                if (var2 != null) {
                  CanvasAndMusicOutput.field_b = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "login_username_email");
                if (var2 != null) {
                  FrameTimingAndBoardControlState.field_i = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "login_username");
                if (null != var2) {
                  MidiPlayer.field_q = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "login_email");
                if (null != var2) {
                  GameApplet.field_m = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "login_username_tooltip");
                if (null != var2) {
                  AccountIdentifierAndResourceSupport.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "login_password_tooltip");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "login_login_tooltip");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "login_create_tooltip");
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_g = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "login_justplay_tooltip");
                if (var2 != null) {
                  LoginIdentifier.field_b = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "login_back_tooltip");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "login_no_displayname");
                if (var2 != null) {
                  CanvasAndMusicOutput.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_username_tooltip");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_username_hint");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_displayname_tooltip");
                if (null != var2) {
                  CommonInterfaceAssets.field_c = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_displayname_hint");
                if (null != var2) {
                  ClientPlatformState.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_password_tooltip");
                if (null != var2) {
                  SliderWidgetRenderer.field_f = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_password_hint");
                if (null != var2) {
                  SecondaryNodeHashTableWithCursor.field_c = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_password_confirm_tooltip");
                if (var2 != null) {
                  WeightedObjectCache.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_email_tooltip");
                if (var2 != null) {
                  AccountCreationResultPanel.field_nb = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_email_confirm_tooltip");
                if (var2 != null) {
                  GrowableIntArray.field_c = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_age_tooltip");
                if (var2 != null) {
                  PendingRankingTableRequest.field_p = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_optin_news_tooltip");
                if (var2 != null) {
                  LeaderboardAndDisplayNameSupport.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_u13_email_tooltip");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_u13_email_confirm_tooltip");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_dob_tooltip");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_country_tooltip");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_optin_tooltip");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_continue");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_username_unavailable");
                if (null != var2) {
                  IterableNodeHashTable.field_f = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_username_available");
                if (null != var2) {
                  SliderWidget.field_K = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_alert_namelength");
                if (var2 != null) {
                  PendingByteArrayWrite.field_j = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_alert_namechars");
                if (null != var2) {
                  LevelCatalog.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_alert_nameleadingspace");
                if (var2 != null) {
                  ResizableModalDialog.field_J = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_alert_doublespace");
                if (null != var2) {
                  TextLayout.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_alert_passchars");
                if (null != var2) {
                  LoginIdentifier.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_alert_passrepeated");
                if (var2 != null) {
                  RotatedTrackSpriteFrames.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_alert_passlength");
                if (var2 != null) {
                  ClientException.field_c = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_alert_passcontainsname");
                if (var2 != null) {
                  CanvasAndMusicOutput.field_c = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_alert_passcontainsemail");
                if (null != var2) {
                  MouseWheelInput.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_alert_passcontainsname_partial");
                if (null != var2) {
                  RotarySelectionButton.field_J = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_alert_checkname");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_alert_invalidemail");
                if (null != var2) {
                  QuickChatPhraseDefinition.field_v = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_alert_email_unavailable");
                if (var2 != null) {
                  ResizableModalDialog.field_H = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_alert_invaliddate");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_alert_invalidage");
                if (null != var2) {
                  MusicPatchPcmStream.field_m = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_alert_yearrange");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_alert_mismatch");
                if (null != var2) {
                  TextLayout.field_c = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_passwordvalid");
                if (var2 != null) {
                  Model.field_N = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_emailvalid");
                if (null != var2) {
                  DiskArchiveStore.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "create_account_success");
                if (null != var2) {
                  AsyncRequest.field_s = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "invalid_name");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "cannot_add_yourself");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unable_to_add_friend");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unable_to_add_ignore");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unable_to_delete_friend");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unable_to_delete_ignore");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "friendlistfull");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "friendlistdupe");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "friendnotfound");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "ignorelistfull");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "ignorelistdupe");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "ignorenotfound");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "removeignorefirst");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "removefriendfirst");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "enterfriend_add");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "enterfriend_del");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "enterignore_add");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "enterignore_del");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "text_removed_from_game");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "text_lobby_pleaselogin_free");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "opengl");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "sse");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "purejava");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "waitingfor_graphics");
                if (var2 != null) {
                  LabeledWidgetContainer.field_K = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "waitingfor_models");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "waitingfor_fonts");
                if (null != var2) {
                  IndexedSpriteState.field_f = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "waitingfor_soundeffects");
                if (null != var2) {
                  IntrusiveNode.field_f = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "waitingfor_music");
                if (var2 != null) {
                  QuickChatPhraseDefinition.field_w = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "waitingfor_instruments");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "waitingfor_levels");
                if (var2 != null) {
                  ValidatedTextField.field_W = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "waitingfor_extradata");
                if (var2 != null) {
                  LevelView.field_w = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "waitingfor_languages");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "waitingfor_textures");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "waitingfor_animations");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "loading_graphics");
                if (var2 != null) {
                  LevelCatalog.field_e = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "loading_models");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "loading_fonts");
                if (var2 != null) {
                  DebouncedFieldValidator.field_c = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "loading_soundeffects");
                if (null != var2) {
                  DefaultFontHighlightedTextRenderer.field_q = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "loading_music");
                if (null != var2) {
                  DelayedInboundPacket.field_j = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "loading_instruments");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "loading_levels");
                if (null != var2) {
                  PendingByteArrayWrite.field_k = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "loading_extradata");
                if (null != var2) {
                  InheritableWidgetStyle.field_t = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "loading_languages");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "loading_textures");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "loading_animations");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unpacking_graphics");
                if (var2 != null) {
                  MeshMaterial.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unpacking_models");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unpacking_soundeffects");
                if (var2 != null) {
                  HalfBlendRgbTriangleRasterizer.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unpacking_music");
                if (var2 != null) {
                  DisplayMode.field_e = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unpacking_levels");
                if (null != var2) {
                  SecondaryNodeDeque.field_f = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unpacking_languages");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unpacking_animations");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unpacking_toolkit");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "instructions");
                if (null != var2) {
                  ButtonWidget.field_H = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "tutorial");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "playtutorial");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "sound_colon");
                if (null != var2) {
                  ConfirmedEmailAvailabilityValidator.field_r = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "music_colon");
                if (var2 != null) {
                  AccountNameValidationFactory.field_b = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "fullscreen");
                if (null != var2) {
                  ValidationStatusIcon.field_K = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "screensize");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "highscores");
                if (null != var2) {
                  AccountNameAvailabilityValidator.field_n = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rankings");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "achievements");
                if (var2 != null) {
                  IntHashTable.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "achievementsthisgame");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "achievementsthissession");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "watchintroduction");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "quit");
                if (null != var2) {
                  EmailValidationResult.field_c = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "login_createaccount");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "tohighscores");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "returntomainmenu");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "returntopausemenu");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "returntooptionsmenu_notpaused");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mainmenu");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "pausemenu");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "optionsmenu_notpaused");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "menu");
                if (var2 != null) {
                  LoginCredentialKind.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "selectlevel");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "nextlevel");
                if (null != var2) {
                  ButtonWidget.field_E = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "startgame");
                if (var2 != null) {
                  SliderWidgetRenderer.field_h = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "newgame");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "resumegame");
                if (null != var2) {
                  DraggableWidgetContainer.field_R = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "resumetutorial");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "skip");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "skiptutorial");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "skipending");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "restartlevel");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "endtest");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "endgame");
                if (var2 != null) {
                  ChatMessageRecord.field_j = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "endtutorial");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "ok");
                if (null != var2) {
                  WeightedObjectCache.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "on");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "off");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "previous");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "prev");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "next");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "graphics_colon");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "hotseatmultiplayer");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "entermultiplayerlobby");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "singleplayergame");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "returntogame");
                if (var2 != null) {
                  ArchiveLoadingStage.field_e = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "endgameresign");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "offerdraw");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "canceldraw");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "acceptdraw");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "resign");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "returntolobby");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "cont");
                if (null != var2) {
                  ConfirmedEmailAvailabilityValidator.field_m = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "continue_spectating");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "messages");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "graphics_fastest");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "graphics_medium");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "graphics_best");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "graphics_directx");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "graphics_opengl");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "graphics_java");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "graphics_quality_high");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "graphics_quality_low");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "graphics_mode");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "graphics_quality");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mode");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "quality");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "keys");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "objective");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "currentobjective");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "pressescforpausemenu");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "pressescforpausemenuortoskiptutorial");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "pressescforoptionsmenu_doesntpause");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "pressescforoptionsmenu_doesntpause_short");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "powerups");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "latestlevel_suffix");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unreachedlevel_name");
                if (var2 != null) {
                  ChatHistoryUpdates.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unreachedlevel_cannotplayreason");
                if (var2 != null) {
                  Archive.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unreachedlevel_cannotplayreason_shorter");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unreachedworld_cannotplayreason");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "memberslevel_name");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "memberslevel_cannotplayreason");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "membersworld_cannotplayreason");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unreachedlevel_createtip");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unreachedlevel_createtip_line1");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unreachedlevel_createtip_line2");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "unreachedlevel_logintip");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "memberslevel_logintip");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "displayname_none");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "levelxofy1");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "levelxofy2");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "levelxofy");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "ingame_level");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mouseoveranicon");
                if (var2 != null) {
                  NodeHashTable.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "notyetachieved");
                if (null != var2) {
                  GamePacketAndLoginState.field_c = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "achieved");
                if (var2 != null) {
                  SecondaryNodeQueueWithCursor.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "orbpoints");
                if (null != var2) {
                  AchievementResponsesAndAudioSettings.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "orbcoins");
                if (var2 != null) {
                  TextFieldValidator.field_l = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "orbpoints_colon");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "orbcoins_colon");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "achieved_colon_description");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "secretachievement");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "no_highscores");
                if (null != var2) {
                  NameSuggestionsPanel.field_I = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "hs_name");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "hs_level");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "hs_fromlevel");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "hs_tolevel");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "hs_score");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "hs_end");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "ingame_score");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "score_colon");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_leavegame");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_offerrematch");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_offerrematch_unrated");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_acceptrematch");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_acceptrematch_unrated");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_cancelrematch");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_cancelrematch_unrated");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_rematchnewgame");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_rematchnewgame_unrated");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_x_wantstodraw");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_x_offersrematch");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_x_offersrematch_unrated");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_youofferrematch");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_youofferrematch_unrated");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_youofferdraw");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_youresigned");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_youresigned_rematch");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_x_hasresignedandleft");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_x_hasresigned_rematch");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_x_hasresigned");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_x_hasleft");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_x_haswon");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_youhavewon");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_gamedrawn");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_timeremaining");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_x_turn");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_yourturn");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "gameover");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_hidechat");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_showchat_nounread");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_showchat_unread1");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mp_showchat_unread2");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "click_to_quickchat");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "autorespond");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "quickchat_help");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "quickchat_help_title");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "quickchat_shortcut_help,0");
                if (var2 != null) {
                  QuickChatMenuResources.field_a[0] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "quickchat_shortcut_help,1");
                if (var2 != null) {
                  QuickChatMenuResources.field_a[1] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "quickchat_shortcut_help,2");
                if (null != var2) {
                  QuickChatMenuResources.field_a[2] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "quickchat_shortcut_help,3");
                if (null != var2) {
                  QuickChatMenuResources.field_a[3] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "quickchat_shortcut_help,4");
                if (var2 != null) {
                  QuickChatMenuResources.field_a[4] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "quickchat_shortcut_help,5");
                if (var2 != null) {
                  QuickChatMenuResources.field_a[5] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "quickchat_shortcut_keys,0");
                if (var2 != null) {
                  MouseWheelInput.field_b[0] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "quickchat_shortcut_keys,1");
                if (null != var2) {
                  MouseWheelInput.field_b[1] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "quickchat_shortcut_keys,2");
                if (var2 != null) {
                  MouseWheelInput.field_b[2] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "quickchat_shortcut_keys,3");
                if (null != var2) {
                  MouseWheelInput.field_b[3] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "quickchat_shortcut_keys,4");
                if (null != var2) {
                  MouseWheelInput.field_b[4] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "quickchat_shortcut_keys,5");
                if (var2 != null) {
                  MouseWheelInput.field_b[5] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "keychar_the_character_under_questionmark");
                if (null != var2) {
                  PendingReflectionCheck.decodeCp1252Byte((byte) -58, var2[0]);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rating_noratings");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rating_rating");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rating_played");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rating_won");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rating_lost");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rating_drawn");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "benefits_fullscreen");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "benefits_noadverts");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "benefits_price");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "members_expansion_benefits,0");
                if (null != var2) {
                  TextHotspotBounds.field_s[0] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "members_expansion_benefits,1");
                if (var2 != null) {
                  TextHotspotBounds.field_s[1] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "members_expansion_benefits,2");
                if (null != var2) {
                  TextHotspotBounds.field_s[2] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "members_expansion_price_top");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "members_expansion_price_bottom");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "reconnect_lost_seq,0");
                if (var2 != null) {
                  LevelView.field_t[0] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "reconnect_lost_seq,1");
                if (null != var2) {
                  LevelView.field_t[1] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var3 = -120 / ((-49 - param0) / 56);
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "reconnect_lost_seq,2");
                if (null != var2) {
                  LevelView.field_t[2] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "reconnect_lost_seq,3");
                if (null != var2) {
                  LevelView.field_t[3] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "reconnect_lost");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "reconnect_restored");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "reconnect_please_check");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "reconnect_wait");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "reconnect_retry");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "reconnect_resume");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "reconnect_or");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "reconnect_exitfs");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "reconnect_exitfs_quit");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "reconnect_quit");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "reconnect_check_fs");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "reconnect_check_nonfs");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "fs_accept_beforeaccept");
                if (var2 != null) {
                  LogoMaterialsAndBase37Alphabet.field_c = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "fs_button_accept");
                if (var2 != null) {
                  ValidatedTextField.field_U = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "fs_accept_afteraccept");
                if (null != var2) {
                  DisplayMode.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "fs_button_cancel");
                if (null != var2) {
                  InboundPacketAndTextSupport.field_e = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "fs_accept_aftercancel");
                if (null != var2) {
                  MidiInstrumentEnvelope.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "fs_accept_countdown_sing");
                if (null != var2) {
                  DropTargetWidgetContainer.field_J = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "fs_accept_countdown_pl");
                if (var2 != null) {
                  AccountRequestState.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "fs_nonmember");
                if (var2 != null) {
                  FullscreenSubscriptionMessage.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "fs_button_close");
                if (null != var2) {
                  MovingBlock.field_k = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "fs_button_members");
                if (var2 != null) {
                  CheckmarkCheckboxRenderer.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "fs_unavailable");
                if (null != var2) {
                  GameKeyHandler.field_b = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "fs_unavailable_try_signed_applet");
                if (null != var2) {
                  WhirlpoolDigest.field_c = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "fs_focus");
                if (null != var2) {
                  DraggableWidgetContainer.field_O = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "fs_focus_or_resolution");
                if (null != var2) {
                  MidiPlayer.field_A = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "fs_timeout");
                if (var2 != null) {
                  MeshMaterial.field_e = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "fs_button_tryagain");
                if (var2 != null) {
                  GameStringTable.field_i = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "graphics_ui_fs_countdown");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mb_caption_title");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mb_including_gamename");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mb_full_access_1");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mb_full_access_2");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mb_achievement_count_1");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mb_achievement_count_2");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mb_exclusive_1");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mb_exclusive_2");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "me_extra_benefits");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "hs_friend_tip");
                if (var2 != null) {
                  StrongObjectCacheEntry.field_s = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "hs_friend_tip_multi");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "hs_mode_name,0");
                if (var2 != null) {
                  MidiInstrumentPatch.field_k[0] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "hs_mode_name,1");
                if (null != var2) {
                  MidiInstrumentPatch.field_k[1] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "hs_mode_name,2");
                if (null != var2) {
                  MidiInstrumentPatch.field_k[2] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rating_mode_name,0");
                if (var2 != null) {
                  ChatMessageRecord.field_m[0] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rating_mode_name,1");
                if (var2 != null) {
                  ChatMessageRecord.field_m[1] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rating_mode_long_name,0");
                if (var2 != null) {
                  ResizableModalDialog.field_O[0] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "rating_mode_long_name,1");
                if (var2 != null) {
                  ResizableModalDialog.field_O[1] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "graphics_config_fixed_size");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "graphics_config_resizable");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "graphics_config_fullscreen");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "graphics_config_done");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "graphics_config_apply");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "graphics_config_title");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "graphics_config_instruction");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "graphics_config_need_memory");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "pleasewait_dotdotdot");
                if (var2 != null) {
                  AppletEventSupport.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "serviceunavailable");
                if (var2 != null) {
                  EmailValidationResult.field_e = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "createtouse");
                if (null != var2) {
                  SecondaryNodeDequeIterator.field_b = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "achievementsoffline");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "warning");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "DEFAULT_PLAYER_NAME");
                if (var2 != null) {
                  GameScreenState.field_b = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin1");
                if (var2 != null) {
                  ChatHistoryUpdates.field_b = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin2,1");
                if (var2 != null) {
                  QuickChatParameterLookup.field_b[1] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin2,2");
                if (var2 != null) {
                  QuickChatParameterLookup.field_b[2] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin2,3");
                if (null != var2) {
                  QuickChatParameterLookup.field_b[3] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin2,4");
                if (null != var2) {
                  QuickChatParameterLookup.field_b[4] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin2,5");
                if (null != var2) {
                  QuickChatParameterLookup.field_b[5] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin2,6");
                if (null != var2) {
                  QuickChatParameterLookup.field_b[6] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin2,7");
                if (var2 != null) {
                  QuickChatParameterLookup.field_b[7] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin3,1");
                if (var2 != null) {
                  IntrusiveNode.field_c[1] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin3,2");
                if (null != var2) {
                  IntrusiveNode.field_c[2] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin3,3");
                if (var2 != null) {
                  IntrusiveNode.field_c[3] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin3,4");
                if (null != var2) {
                  IntrusiveNode.field_c[4] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin3,5");
                if (var2 != null) {
                  IntrusiveNode.field_c[5] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin3,6");
                if (null != var2) {
                  IntrusiveNode.field_c[6] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin3,7");
                if (null != var2) {
                  IntrusiveNode.field_c[7] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "discard");
                if (null != var2) {
                  WidgetThemeAndTooltipStyle.field_i = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin4,1");
                if (var2 != null) {
                  UiWidget.field_i[1] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin4,2");
                if (var2 != null) {
                  UiWidget.field_i[2] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin4,3");
                if (null != var2) {
                  UiWidget.field_i[3] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin4,4");
                if (null != var2) {
                  UiWidget.field_i[4] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin4,5");
                if (null != var2) {
                  UiWidget.field_i[5] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin4,6");
                if (null != var2) {
                  UiWidget.field_i[6] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin4,7");
                if (null != var2) {
                  UiWidget.field_i[7] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin_notloggedin");
                if (null != var2) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin_alternate,1");
                if (var2 != null) {
                  AccountCreationAndLoadingSupport.field_a[1] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin_alternate,2");
                if (null != var2) {
                  AccountCreationAndLoadingSupport.field_a[2] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin_alternate,3");
                if (var2 != null) {
                  AccountCreationAndLoadingSupport.field_a[3] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin_alternate,4");
                if (null != var2) {
                  AccountCreationAndLoadingSupport.field_a[4] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin_alternate,5");
                if (null != var2) {
                  AccountCreationAndLoadingSupport.field_a[5] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin_alternate,6");
                if (null != var2) {
                  AccountCreationAndLoadingSupport.field_a[6] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "mustlogin_alternate,7");
                if (null != var2) {
                  AccountCreationAndLoadingSupport.field_a[7] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "subscription_cost_monthly,0");
                if (var2 != null) {
                  GameServiceMode.field_c[0] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "subscription_cost_monthly,1");
                if (null != var2) {
                  GameServiceMode.field_c[1] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "subscription_cost_monthly,2");
                if (null != var2) {
                  GameServiceMode.field_c[2] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "subscription_cost_monthly,3");
                if (null != var2) {
                  GameServiceMode.field_c[3] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "subscription_cost_monthly,4");
                if (var2 != null) {
                  GameServiceMode.field_c[4] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "subscription_cost_monthly,5");
                if (null != var2) {
                  GameServiceMode.field_c[5] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "subscription_cost_monthly,6");
                if (var2 != null) {
                  GameServiceMode.field_c[6] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "subscription_cost_monthly,7");
                if (var2 != null) {
                  GameServiceMode.field_c[7] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "subscription_cost_monthly,8");
                if (null != var2) {
                  GameServiceMode.field_c[8] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "subscription_cost_monthly,9");
                if (null != var2) {
                  GameServiceMode.field_c[9] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "subscription_cost_monthly,10");
                if (var2 != null) {
                  GameServiceMode.field_c[10] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "subscription_cost_monthly,11");
                if (var2 != null) {
                  GameServiceMode.field_c[11] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "subscription_cost_monthly,12");
                if (null != var2) {
                  GameServiceMode.field_c[12] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                var2 = TextLineMetrics.readLocalizedClientTextBytes(0, "sentence_separator");
                if (var2 != null) {
                  Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
                }
                InterfaceFontAndSpriteResources.field_e = null;
            }
            void run() {
                var4 = TrackController.field_F ? 1 : 0;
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
                  stackIn_2635_0 = (RuntimeException) (var2_ref);
                  stackIn_2635_1 = new StringBuilder().append("sf.H(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_2636_2 = "null";
                  } else {
                    stackIn_2636_2 = "{...}";
                  }
                  throw LevelGrid.toClientException((Throwable) ((Object) stackIn_2635_0), ((StringBuilder) (Object) stackIn_2635_1).append(stackIn_2636_2).append(')').toString());
                }
                if (var4 != 0) {
                  var5 = GameApplet.field_j;
                  var5++;
                  GameApplet.field_j = var5;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    public GuestPlayConfirmationForm() {
        super(0, 0, 476, 225, (WidgetRenderer) null);
        SpriteBackedButtonRenderer var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        try {
          this.field_G = new ButtonWidget(LoginAndAchievementPackets.field_f, (WidgetEventListener) null);
          this.field_E = new ButtonWidget(UiWidget.field_v, (WidgetEventListener) null);
          this.field_C = new ButtonWidget(DebouncedFieldValidator.field_d, (WidgetEventListener) null);
          var1 = new SpriteBackedButtonRenderer();
          this.field_G.field_y = (WidgetRenderer) ((Object) var1);
          this.field_E.field_y = (WidgetRenderer) ((Object) var1);
          this.field_C.field_y = (WidgetRenderer) ((Object) var1);
          var2 = 4;
          var3 = 326;
          var4 = var3 - var2 >> 1;
          this.field_E.setBounds(30, -3050, this.field_u - 48 - var2, var4, -var3 + this.field_x >> 1);
          this.field_C.setBounds(30, -3050, this.field_u - 48 - var2, var4, var2 + ((this.field_x - var3 >> 1) + var4));
          this.field_G.setBounds(30, -3050, -(2 * var2) + (-78 + this.field_u), var3, -var3 + this.field_x >> 1);
          this.field_E.field_l = (WidgetEventListener) (this);
          this.field_G.field_l = (WidgetEventListener) (this);
          this.field_G.field_n = DefaultTextWidgetRenderer.field_g;
          this.field_C.field_l = (WidgetEventListener) (this);
          this.field_C.field_n = LoginIdentifier.field_b;
          this.addChild(false, this.field_E);
          this.addChild(false, this.field_G);
          this.addChild(false, this.field_C);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "sf.<init>()");
        }
    }

    final static int countCharacterOccurrences(CharSequence param0, char param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int stackIn_15_0 = 0;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = TrackController.field_F ? 1 : 0;
        try {
          var3_int = 0;
          var4 = param0.length();
          if (param2 != 11109) {
            field_F = -91;
          }
          var5 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var5 >= var4))) {
            stackIn_15_0 = ~param0.charAt(var5);
            if (var6 == 0) {
              if (stackIn_15_0 == ~param1) {
                var3_int++;
              }
              var5++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_15_0 = var3_int;
          }
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_19_0 = var3;
          stackIn_19_1 = new StringBuilder().append("sf.D(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static boolean getPendingRegistrationOptIn(int param0) {
        RuntimeException var1 = null;
        boolean stackIn_4_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -4409) {
            field_H = (java.awt.Frame) null;
          }
          stackIn_4_0 = DebouncedFieldValidator.field_e;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var1), "sf.C(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        try {
          field_D = null;
          field_H = null;
          if (param0) {
            GuestPlayConfirmationForm.getPendingRegistrationOptIn(105);
          }
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "sf.B(" + param0 + ')');
        }
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        int var5_int = 0;
        int var6 = 0;
        if (param3 != 29221) {
          return;
        }
        try {
          var5_int = param1 + this.field_p;
          var6 = this.field_m + param2;
          RankingResponseHandler.field_c.drawParagraph(LeaderboardRequestAndAccountSupport.field_a, var5_int + 20, 20 + var6, this.field_x - 40, -50 + this.field_u, 16777215, -1, 1, 0, RankingResponseHandler.field_c.field_G);
          super.drawWidget(param0, param1, param2, param3 + 0);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "sf.E(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public final void onWidgetActivated(ButtonWidget param0, int param1, int param2, int param3, int param4) {
        int var7 = 0;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var7 = TrackController.field_F ? 1 : 0;
        try {
          if (param4 != -27322) {
            this.drawWidget(44, -32, -121, 106);
          }
          if (param0 != this.field_E) {
            if (param0 == this.field_G) {
              EditableTextField.showAccountCreationForm(-109);
              if (var7 == 0) {
                return;
              }
            }
            if (this.field_C != param0) {
              return;
            }
            MouseXAndInputSupport.showProgressDialogAndSetAction(4);
            if (var7 == 0) {
              return;
            }
          }
          ModalDialogHost.restoreLoginForm(1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_23_0 = var6;
          stackIn_23_1 = new StringBuilder().append("sf.A(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_D = new GameServiceMode();
    }
}
