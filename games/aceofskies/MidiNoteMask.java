/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MidiNoteMask extends IntrusiveNode {
    static int field_g;
    static ResourceArchive vorbisSoundArchive;
    static AircraftDefinition basePlayerDefinition;
    byte[] field_e;

    final static void replaceLoginPanel(String param0, String param1, int param2) {
        String stackIn_12_2 = null;
        String stackIn_16_2 = null;
        try {
          if (null != InstrumentPatch.field_m) {
            InstrumentPatch.field_m.closeDialog((byte) -31);
          }
          OpenGlMaterialEffectManager.field_b = new LoginPanel(param0, param1, false, true, true);
          if (param2 >= -82) {
            basePlayerDefinition = (AircraftDefinition) null;
          }
          ClientException.field_d.replaceContent(OpenGlMaterialEffectManager.field_b, -30244);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_11_0 = var3;
          StringBuilder stackIn_11_1 = new StringBuilder().append("ub.A(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          StringBuilder stackIn_15_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void loadSharedInterfaceText(byte param0, ResourceArchive param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2597_0;
            StringBuilder stackIn_2597_1;
            String stackIn_2598_2;
            RuntimeException decompiledCaughtException;
            byte[] var2;
            RuntimeException var2_ref;
            int var3;
            int var4;
            byte param0;
            ResourceArchive param1;
            boolean finished;
            ClientTextLoader(byte initialParam0, ResourceArchive initialParam1) {
                this.param0 = initialParam0;
                this.param1 = initialParam1;
                this.stackIn_2597_0 = null;
                this.stackIn_2597_1 = null;
                this.stackIn_2598_2 = null;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
                this.var4 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                ClientTimingAndSocketCleanupState.field_f = param1;
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "loginm3");
                if (null != var2) {
                  DisplayMode.field_c = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "loginm2");
                if (var2 != null) {
                  CheckboxPainter.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "loginm1");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "idlemessage20min");
                if (null != var2) {
                  CommonUiArchiveAndFontState.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "error_js5crc");
                if (null != var2) {
                  PasswordValidator.field_f = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "error_js5io");
                if (var2 != null) {
                  LayeredWidgetStyle.field_n = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "error_js5connect_full");
                if (null != var2) {
                  Bullet.field_k = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "error_js5connect");
                if (null != var2) {
                  FixedFunctionOpenGlTexture.field_g = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "login_gameupdated");
                if (null != var2) {
                  ClientUpdateNoticeState.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_unable");
                if (null != var2) {
                  RasterStateSnapshot.field_h = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_ineligible");
                if (var2 != null) {
                  VertexAttributeFormat.field_i = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "usernameprompt");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "passwordprompt");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "andagainprompt");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "ticketing_read");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "ticketing_ignore");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "ticketing_oneunread");
                if (var2 != null) {
                  FixedCapacityNodeCache.field_f = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "ticketing_xunread");
                if (var2 != null) {
                  MusicPatchPcmStream.field_n = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "ticketing_gotowebsite");
                if (null != var2) {
                  OpenGlReflectionCubeMapEffect.field_f = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "ticketing_waitingformessages");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_chat_on");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_chat_friends");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_chat_off");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_chat_lobby");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_chat_public");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_chat_ignore");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_chat_tips");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_chat_game");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_chat_private");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_x_entered_game");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_x_joined_your_game");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_x_entered_other_game");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_x_left_lobby");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_x_lost_con");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_x_cannot_join_full");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_x_cannot_join_inprogress");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_x_declined_invite");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_x_withdrew_request");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_x_removed");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_x_dropped_out");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_entered_other_game");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_game_is_full");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_game_has_started");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_you_declined_invite");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_invite_withdrawn");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_request_declined");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_request_withdrawn");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_all_players_have_left");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_lobby_name");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_lobby_rating");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_lobby_friend_add");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_lobby_friend_rm");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_lobby_name_add");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_lobby_name_rm");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_lobby_location");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_gamelist_all_games");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_gamelist_status");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_gamelist_owner");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_gamelist_players");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_gamelist_avg_rating");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_gamelist_options");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_gamelist_elapsed_time");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_play_rated");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_create_unrated");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_options");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_options_whocanjoin");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_options_players");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_options_dontmind");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_options_allow_spectate");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_options_ratedgametype");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "yes");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "no");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_invite_players");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "close");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "add_x_to_friends");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "add_x_to_ignore");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rm_x_from_friends");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rm_x_from_ignore");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "send_pm_to_x");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "send_qc_to_x");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "send_pm");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "invite_accept_xs_game");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "invite_decline_xs_game");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "join_xs_game");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "join_request_xs_game");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "join_withdraw_request_xs_game");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_gameopt_kick_x_from_this_game");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_gameopt_withdraw_invite_to_x");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_gameopt_accept_x_into_game");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_gameopt_reject_x_from_game");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_gameopt_invite_x_to_game");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "report_x_for_abuse");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unable_to_send_message_password_a");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unable_to_send_message_password_b");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_chat_lobby_show_all");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_chat_lobby_friends_only");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_chat_lobby_friends");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_chat_lobby_hide");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_chat_game_show_all");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_chat_game_friends_only");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_chat_game_friends");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_chat_game_hide");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_chat_pm_show_all");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_chat_pm_friends_only");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_chat_pm_friends");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mu_chat_invisible_and_silent_mode");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "you_have_been_removed_from_xs_game");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "your_rating_is_x");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "you_are_on_x_server");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rated_game");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unrated_game");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rated_game_tips");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "searching_for_opponent_singular");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "searching_for_opponents_plural");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "find_opponent_singular");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "find_opponents_plural");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rated_game_tips_setup_singular");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rated_game_tips_setup_plural");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "waiting_to_start_hint");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "your_game");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "game_full");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "join_requests_one");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "join_requests_many");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "xs_game");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "waiting_for_x_to_start_game");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "game_options_changed");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "players_x_of_y");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "message_lobby");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "quickchat_lobby");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "message_game");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "message_team");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "quickchat_game");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "kick");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "inviting_x");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "x_wants_to_join");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "accept");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "reject");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "invite");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "status_concluded");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "status_spectate");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "status_playing");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "status_join");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "status_private");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "status_full");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "players_in_game");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "you_are_invited_to_xs_game");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "asking_to_join_xs_game");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "who_can_join");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "you_can_join");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "you_can_ask_to_join");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "you_cannot_join_in_progress");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "you_can_spectate");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "you_can_not_spectate");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "spectate_xs_game");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "hide_players_in_xs_game");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "show_players_in_xs_game");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "connecting_to_friend_server_twoline");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "loading");
                if (var2 != null) {
                  AccountNameAvailabilityValidator.field_e = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "offline");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "multiconst_invite_only");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "multiconst_clan");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "multiconst_friends");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "multiconst_similar_rating");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "multiconst_open");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "no_options_available");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "reportabuse");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "presstabtochat");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "pressf10toquickchat");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "dob_chatdisabled");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "dob_enterforchat");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "tab_hidechattemporarily");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "esc_cancelprivatemessage");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "esc_cancelthisline");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "privatequickchat_from_x");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "privatequickchat_to_x");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "privatechat_blankarea_explanation");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "publicchat_unavailable_ratedgame");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "privatechat_friend_offline");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "privatechat_friend_notlisted");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "chatviewscrolledup");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "thisisrunescapeclan");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "thisisrunescapeclan_notowner");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "runescapeclan");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rated_membersonly");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_membersonly");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_1moreratedgame");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_moreratedgames");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_needrating");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_unratedonly");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_notunlocked");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_cannotbecombined1");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_cannotbecombined2");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_playernotmember");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_younotmember");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_playerneedsrating");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_youneedrating");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_playerneedsratedgames");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_youneedratedgames");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_playerneeds1ratedgame");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_youneed1ratedgame");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_playerhasntunlocked");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_youhaventunlocked");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_trychanging1");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_trychanging2");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_needchanging1");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_needchanging2");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_mightchange");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_playersdontqualify");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_playersdontqualify_selectgametab");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_unselectedoptions");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_pleaseselectoption1");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_pleaseselectoption2");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_badnumplayers");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_inviteplayers_or_trychanging1");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_inviteplayers_or_trychanging2");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_novalidcombos");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameopt_pleasetrychanging");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "ra_title");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "ra_mutethisplayer");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "ra_suggestmute");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "ra_intro");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "ra_intro_no_name");
                if (param0 > -7) {
                  basePlayerDefinition = (AircraftDefinition) null;
                }
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "ra_explanation");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rule_pillar_0");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rule_0_0");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rule_0_1");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rule_0_2");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rule_0_3");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rule_0_4");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rule_0_5");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rule_pillar_1");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rule_1_0");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rule_1_1");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rule_1_2");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rule_1_3");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rule_1_4");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rule_pillar_2");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rule_2_0");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rule_2_1");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rule_2_2");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "createafreeaccount");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "cancel");
                if (null != var2) {
                  AgeAndCancelLabels.field_d = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "pleaselogintoplay");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "pleaselogin");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "pleaselogin_member");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "invaliduserorpass");
                if (var2 != null) {
                  EmailAvailabilityRequest.field_e = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "pleasetryagain");
                if (null != var2) {
                  FramedTextFieldPainter.field_n = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "pleasereenterpass");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "playfreeversion");
                if (var2 != null) {
                  OpenGlVolumeTexture.field_n = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "reloadgame");
                if (var2 != null) {
                  PasswordInstructionsAndReloadLabels.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "toserverlist");
                if (var2 != null) {
                  OpenGlFramebufferEffectManager.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "tocustomersupport");
                if (null != var2) {
                  RendererTransform.field_d = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "changedisplayname");
                if (var2 != null) {
                  AgeValidator.field_g = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "returntohomepage");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "justplay");
                if (null != var2) {
                  PowerIconSpriteDataState.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "justplay_excl");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "login");
                if (var2 != null) {
                  IndexBufferBinding.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "goback");
                if (var2 != null) {
                  Aircraft.field_s = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "otheroptions");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "proceed");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "connectingtoserver");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "pleasewait");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "logging_in");
                if (var2 != null) {
                  AffineTransform3D.field_o = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "reconnect");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "backtoerror");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "pleasecheckinternet");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "attemptingtoreconnect");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "connectionlost_reconnecting");
                if (null != var2) {
                  RasterStateSnapshot.field_e = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "connectionlost_withreason");
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                if (null != var2) {
                  LabeledWidgetContainer.field_v = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "passwordverificationrequired");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "invalidpass");
                if (null != var2) {
                  QuickChatPhraseDefinition.field_p = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "retry");
                if (var2 != null) {
                  DraggableWidgetContainer.field_z = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "back");
                if (var2 != null) {
                  Bullet.field_j = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "exitfullscreenmode");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "quittowebsite");
                if (var2 != null) {
                  SoftCacheReference.field_s = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "connectionrestored");
                if (null != var2) {
                  NameSuggestionsPanel.field_x = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "warning_ifyouquit");
                if (var2 != null) {
                  WeightedObjectCache.field_d = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "warning_ifyouquitorleavepage");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "resubscribe_withoutlosing_fs");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "resubscribe_withoutlosing");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "customersupport_withoutlosing_fs");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "customersupport_withoutlosing");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "js5help_withoutlosing_fs");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "js5help_withoutlosing");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "checkinternet_withoutlosing_fs");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "checkinternet_withoutlosing");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_intro");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_sameaccounttip_unnamed");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "dateofbirthprompt");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "fetchingcountrylist");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "countryprompt");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "countrylisterror");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "theonlypersonalquestions");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_submittingdata");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "check");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_pleasechooseausername");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_usernameblurb");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "checkingavailability");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "checking");
                if (null != var2) {
                  MatchingFieldValidator.field_g = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_namealreadytaken");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_sameaccounttip_named");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_nosuggestions");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_alternativelygoback");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_available");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_willnowshowtermsandconditions");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "fetchingterms");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "termserror");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_iagree");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_idisagree");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_pleasescrolldowntoaccept");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_linkaddress");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "openinpopupwindow");
                if (null != var2) {
                  QueuedArchivePayload.field_g = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create");
                if (null != var2) {
                  SoftwareViewportPanel.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_pleasechooseapassword");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_passwordblurb");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_nevergivepassword");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "creatingyouraccount");
                if (null != var2) {
                  CanvasListenerRegistration.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_youmustaccept");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_passwordsdifferent");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_success");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "day");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "month");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "year");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "monthnames,0");
                if (var2 != null) {
                  CachedArchiveProvider.field_f[0] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "monthnames,1");
                if (var2 != null) {
                  CachedArchiveProvider.field_f[1] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "monthnames,2");
                if (var2 != null) {
                  CachedArchiveProvider.field_f[2] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "monthnames,3");
                if (null != var2) {
                  CachedArchiveProvider.field_f[3] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "monthnames,4");
                if (null != var2) {
                  CachedArchiveProvider.field_f[4] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "monthnames,5");
                if (null != var2) {
                  CachedArchiveProvider.field_f[5] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "monthnames,6");
                if (var2 != null) {
                  CachedArchiveProvider.field_f[6] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "monthnames,7");
                if (null != var2) {
                  CachedArchiveProvider.field_f[7] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "monthnames,8");
                if (var2 != null) {
                  CachedArchiveProvider.field_f[8] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "monthnames,9");
                if (var2 != null) {
                  CachedArchiveProvider.field_f[9] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "monthnames,10");
                if (var2 != null) {
                  CachedArchiveProvider.field_f[10] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "monthnames,11");
                if (null != var2) {
                  CachedArchiveProvider.field_f[11] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_welcome");
                if (null != var2) {
                  HardwareOpenGlRenderer.field_Mc = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_u13_welcome");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_createanaccount");
                if (var2 != null) {
                  SteeringMode.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_username");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_displayname");
                if (var2 != null) {
                  SecondaryKeyHashTable.field_g = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_password");
                if (var2 != null) {
                  OpenGlShaderObject.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_password_confirm");
                if (var2 != null) {
                  ConfirmPasswordLabelState.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_email");
                if (null != var2) {
                  HardwareTurbulenceVolume.field_r = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_email_confirm");
                if (var2 != null) {
                  ToggleBoxPainter.field_e = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_age");
                if (null != var2) {
                  AgeAndCancelLabels.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_u13_email");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_u13_email_confirm");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_dob");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_country");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_alternatives_header");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_alternatives_select");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_suggestions");
                if (null != var2) {
                  NativeResourceNodeBase.field_o = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_more_suggestions");
                if (null != var2) {
                  InteractiveWidget.field_r = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_select_alternative");
                if (null != var2) {
                  HardwareOpenGlRenderer.field_wc = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_optin_news");
                if (null != var2) {
                  OpenGlTextureCombineMode.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_agreeterms");
                if (null != var2) {
                  AccountTermsNoticeState.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_u13terms");
                if (null != var2) {
                  LoginIdentifierInput.field_c = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "login_username_email");
                if (null != var2) {
                  ValidatedTextField.field_J = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "login_username");
                if (var2 != null) {
                  OpenGlShaderProgram.field_e = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "login_email");
                if (var2 != null) {
                  CurrentAppletReference.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "login_username_tooltip");
                if (var2 != null) {
                  HardwareTextureFallbackEffect.field_g = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "login_password_tooltip");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "login_login_tooltip");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "login_create_tooltip");
                if (var2 != null) {
                  ContactListEntry.field_db = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "login_justplay_tooltip");
                if (var2 != null) {
                  GuestPlayPromptState.field_c = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "login_back_tooltip");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "login_no_displayname");
                if (var2 != null) {
                  HardwareReflectionCubeMapEffect.field_f = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_username_tooltip");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_username_hint");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_displayname_tooltip");
                if (var2 != null) {
                  FullscreenUnavailableAndAccountState.field_e = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_displayname_hint");
                if (null != var2) {
                  WidgetAppearanceLayer.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_password_tooltip");
                if (null != var2) {
                  PasswordInstructionsAndReloadLabels.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_password_hint");
                if (var2 != null) {
                  OpenGlAffineTransform.field_n = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_password_confirm_tooltip");
                if (var2 != null) {
                  TitleFontSpriteDataState.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_email_tooltip");
                if (null != var2) {
                  AgeValidator.field_e = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_email_confirm_tooltip");
                if (var2 != null) {
                  SeededGradientNoiseSampler.field_f = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_age_tooltip");
                if (null != var2) {
                  MatchingFieldValidator.field_h = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_optin_news_tooltip");
                if (null != var2) {
                  NoisePlaneSampler.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_u13_email_tooltip");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_u13_email_confirm_tooltip");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_dob_tooltip");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_country_tooltip");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_optin_tooltip");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_continue");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_username_unavailable");
                if (null != var2) {
                  HudMessage.field_e = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_username_available");
                if (var2 != null) {
                  DiskCacheWorker.field_k = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_alert_namelength");
                if (var2 != null) {
                  PlayerNameLengthWarningState.field_c = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_alert_namechars");
                if (var2 != null) {
                  PlayerNameCharacterWarningState.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_alert_nameleadingspace");
                if (null != var2) {
                  TextureComponentLayout.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_alert_doublespace");
                if (null != var2) {
                  DialogMessagePane.field_u = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_alert_passchars");
                if (var2 != null) {
                  ConfirmedEmailAvailabilityValidator.field_g = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_alert_passrepeated");
                if (var2 != null) {
                  OpenGlVolumeTexture.field_j = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_alert_passlength");
                if (var2 != null) {
                  TextLineMetrics.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_alert_passcontainsname");
                if (null != var2) {
                  PasswordPlayerNameWarningState.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_alert_passcontainsemail");
                if (null != var2) {
                  PasswordEmailWarningState.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_alert_passcontainsname_partial");
                if (var2 != null) {
                  KeyboardIconAndPasswordTextState.field_c = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_alert_checkname");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_alert_invalidemail");
                if (null != var2) {
                  OpenGlVolumeTextureData.field_e = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_alert_email_unavailable");
                if (null != var2) {
                  DiskCacheWorker.field_i = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_alert_invaliddate");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_alert_invalidage");
                if (null != var2) {
                  ContentTransitionDialog.field_L = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_alert_yearrange");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_alert_mismatch");
                if (null != var2) {
                  HardwareRenderSprite.field_c = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_passwordvalid");
                if (null != var2) {
                  OpenGlVertexArrayBuffer.field_g = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_emailvalid");
                if (null != var2) {
                  BufferedRandomAccessFile.field_o = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "create_account_success");
                if (null != var2) {
                  GlyphMask.field_d = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "invalid_name");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "cannot_add_yourself");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unable_to_add_friend");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unable_to_add_ignore");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unable_to_delete_friend");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unable_to_delete_ignore");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "friendlistfull");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "friendlistdupe");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "friendnotfound");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "ignorelistfull");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "ignorelistdupe");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "ignorenotfound");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "removeignorefirst");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "removefriendfirst");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "enterfriend_add");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "enterfriend_del");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "enterignore_add");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "enterignore_del");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "text_removed_from_game");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "text_lobby_pleaselogin_free");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "opengl");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "sse");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "purejava");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "waitingfor_graphics");
                if (null != var2) {
                  TextLineMetrics.field_j = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "waitingfor_models");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "waitingfor_fonts");
                if (var2 != null) {
                  OpenGlAnimatedTextureProgramEffect.field_g = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "waitingfor_soundeffects");
                if (var2 != null) {
                  MenuInputAndCaptionState.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "waitingfor_music");
                if (null != var2) {
                  MouseInputHandler.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "waitingfor_instruments");
                if (var2 != null) {
                  LoginCredentials.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "waitingfor_levels");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "waitingfor_extradata");
                if (null != var2) {
                  Bzip2State.field_I = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "waitingfor_languages");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "waitingfor_textures");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "waitingfor_animations");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "loading_graphics");
                if (null != var2) {
                  HardwareQuadBuffers.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "loading_models");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "loading_fonts");
                if (var2 != null) {
                  QuickChatParameterTypes.field_c = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "loading_soundeffects");
                if (null != var2) {
                  ResourceArchive.field_c = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "loading_music");
                if (var2 != null) {
                  GzipInflater.field_c = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "loading_instruments");
                if (var2 != null) {
                  BalancedNoticeTextWrapper.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "loading_levels");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "loading_extradata");
                if (null != var2) {
                  RenderStateStack.field_g = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "loading_languages");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "loading_textures");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "loading_animations");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unpacking_graphics");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unpacking_models");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unpacking_soundeffects");
                if (var2 != null) {
                  SecondaryNodeDeque.field_c = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unpacking_music");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unpacking_levels");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unpacking_languages");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unpacking_animations");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unpacking_toolkit");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "instructions");
                if (var2 != null) {
                  InstructionsCaptionAndCounter.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "tutorial");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "playtutorial");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "sound_colon");
                if (var2 != null) {
                  ByteStorage.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "music_colon");
                if (null != var2) {
                  NetworkGameClient.field_C = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "fullscreen");
                if (var2 != null) {
                  DiskCacheWorker.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "screensize");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "highscores");
                if (null != var2) {
                  OpenGlRidgedNoiseVolume.field_v = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rankings");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "achievements");
                if (var2 != null) {
                  AchievementsAndPreviousLabels.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "achievementsthisgame");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "achievementsthissession");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "watchintroduction");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "quit");
                if (var2 != null) {
                  OpenGlReflectionCubeMapEffect.field_h = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "login_createaccount");
                if (var2 != null) {
                  LoginCaptionsAndSpriteLoader.field_e = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "tohighscores");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "returntomainmenu");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "returntopausemenu");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "returntooptionsmenu_notpaused");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mainmenu");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "pausemenu");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "optionsmenu_notpaused");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "menu");
                if (var2 != null) {
                  ViewportSizingController.field_i = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "selectlevel");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "nextlevel");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "startgame");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "newgame");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "resumegame");
                if (null != var2) {
                  SavedGameEntry.field_h = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "resumetutorial");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "skip");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "skiptutorial");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "skipending");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "restartlevel");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "endtest");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "endgame");
                if (var2 != null) {
                  EndGameCaptionState.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "endtutorial");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "ok");
                if (null != var2) {
                  SmokeParticle.field_k = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "on");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "off");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "previous");
                if (null != var2) {
                  AchievementsAndPreviousLabels.field_c = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "prev");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "next");
                if (null != var2) {
                  LoginIdentifierAndAudioState.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "graphics_colon");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "hotseatmultiplayer");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "entermultiplayerlobby");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "singleplayergame");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "returntogame");
                if (null != var2) {
                  ArchiveRequest.field_o = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "endgameresign");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "offerdraw");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "canceldraw");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "acceptdraw");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "resign");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "returntolobby");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "cont");
                if (null != var2) {
                  RendererAuxiliaryCacheEntry.field_i = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "continue_spectating");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "messages");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "graphics_fastest");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "graphics_medium");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "graphics_best");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "graphics_directx");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "graphics_opengl");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "graphics_java");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "graphics_quality_high");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "graphics_quality_low");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "graphics_mode");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "graphics_quality");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mode");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "quality");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "keys");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "objective");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "currentobjective");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "pressescforpausemenu");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "pressescforpausemenuortoskiptutorial");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "pressescforoptionsmenu_doesntpause");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "pressescforoptionsmenu_doesntpause_short");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "powerups");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "latestlevel_suffix");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unreachedlevel_name");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unreachedlevel_cannotplayreason");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unreachedlevel_cannotplayreason_shorter");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unreachedworld_cannotplayreason");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "memberslevel_name");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "memberslevel_cannotplayreason");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "membersworld_cannotplayreason");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unreachedlevel_createtip");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unreachedlevel_createtip_line1");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unreachedlevel_createtip_line2");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "unreachedlevel_logintip");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "memberslevel_logintip");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "displayname_none");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "levelxofy1");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "levelxofy2");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "levelxofy");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "ingame_level");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mouseoveranicon");
                if (null != var2) {
                  FramedTextFieldPainter.field_q = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "notyetachieved");
                if (var2 != null) {
                  SocketConnector.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "achieved");
                if (var2 != null) {
                  RenderEffect.field_d = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "orbpoints");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "orbcoins");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "orbpoints_colon");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "orbcoins_colon");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "achieved_colon_description");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "secretachievement");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "no_highscores");
                if (var2 != null) {
                  IndexedSpriteState.field_g = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "hs_name");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "hs_level");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "hs_fromlevel");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "hs_tolevel");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "hs_score");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "hs_end");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "ingame_score");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "score_colon");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_leavegame");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_offerrematch");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_offerrematch_unrated");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_acceptrematch");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_acceptrematch_unrated");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_cancelrematch");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_cancelrematch_unrated");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_rematchnewgame");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_rematchnewgame_unrated");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_x_wantstodraw");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_x_offersrematch");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_x_offersrematch_unrated");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_youofferrematch");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_youofferrematch_unrated");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_youofferdraw");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_youresigned");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_youresigned_rematch");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_x_hasresignedandleft");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_x_hasresigned_rematch");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_x_hasresigned");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_x_hasleft");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_x_haswon");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_youhavewon");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_gamedrawn");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_timeremaining");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_x_turn");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_yourturn");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "gameover");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_hidechat");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_showchat_nounread");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_showchat_unread1");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mp_showchat_unread2");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "click_to_quickchat");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "autorespond");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "quickchat_help");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "quickchat_help_title");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "quickchat_shortcut_help,0");
                if (var2 != null) {
                  HardwareWaterTextureResources.field_c[0] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "quickchat_shortcut_help,1");
                if (null != var2) {
                  HardwareWaterTextureResources.field_c[1] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "quickchat_shortcut_help,2");
                if (var2 != null) {
                  HardwareWaterTextureResources.field_c[2] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "quickchat_shortcut_help,3");
                if (var2 != null) {
                  HardwareWaterTextureResources.field_c[3] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "quickchat_shortcut_help,4");
                if (null != var2) {
                  HardwareWaterTextureResources.field_c[4] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "quickchat_shortcut_help,5");
                if (var2 != null) {
                  HardwareWaterTextureResources.field_c[5] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "quickchat_shortcut_keys,0");
                if (null != var2) {
                  ByteStorage.field_b[0] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "quickchat_shortcut_keys,1");
                if (var2 != null) {
                  ByteStorage.field_b[1] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "quickchat_shortcut_keys,2");
                if (null != var2) {
                  ByteStorage.field_b[2] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "quickchat_shortcut_keys,3");
                if (var2 != null) {
                  ByteStorage.field_b[3] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "quickchat_shortcut_keys,4");
                if (var2 != null) {
                  ByteStorage.field_b[4] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "quickchat_shortcut_keys,5");
                if (null != var2) {
                  ByteStorage.field_b[5] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "keychar_the_character_under_questionmark");
                if (var2 != null) {
                  IntKeyLookup.decodeCp1252Byte(var2[0], 29337);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rating_noratings");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rating_rating");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rating_played");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rating_won");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rating_lost");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rating_drawn");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "benefits_fullscreen");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "benefits_noadverts");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "benefits_price");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "members_expansion_benefits,0");
                if (null != var2) {
                  OpenGlMaterialEffectManager.field_c[0] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "members_expansion_benefits,1");
                if (var2 != null) {
                  OpenGlMaterialEffectManager.field_c[1] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "members_expansion_benefits,2");
                if (null != var2) {
                  OpenGlMaterialEffectManager.field_c[2] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "members_expansion_price_top");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "members_expansion_price_bottom");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "reconnect_lost_seq,0");
                if (null != var2) {
                  WidgetMenuEntryAndDisplayState.field_b[0] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "reconnect_lost_seq,1");
                if (var2 != null) {
                  WidgetMenuEntryAndDisplayState.field_b[1] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "reconnect_lost_seq,2");
                if (null != var2) {
                  WidgetMenuEntryAndDisplayState.field_b[2] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "reconnect_lost_seq,3");
                if (null != var2) {
                  WidgetMenuEntryAndDisplayState.field_b[3] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "reconnect_lost");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "reconnect_restored");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "reconnect_please_check");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "reconnect_wait");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "reconnect_retry");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "reconnect_resume");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "reconnect_or");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "reconnect_exitfs");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "reconnect_exitfs_quit");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "reconnect_quit");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "reconnect_check_fs");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "reconnect_check_nonfs");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "fs_accept_beforeaccept");
                if (var2 != null) {
                  MouseWheelInput.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "fs_button_accept");
                if (var2 != null) {
                  VertexDataBuffer.field_n = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "fs_accept_afteraccept");
                if (var2 != null) {
                  DiskCacheWorker.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "fs_button_cancel");
                if (null != var2) {
                  CancelCaptionAndSpriteAssets.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "fs_accept_aftercancel");
                if (var2 != null) {
                  DebouncedFieldValidator.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "fs_accept_countdown_sing");
                if (null != var2) {
                  OpenGlAnimatedDepthTextureEffect.field_i = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "fs_accept_countdown_pl");
                if (null != var2) {
                  InstrumentEnvelope.field_d = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "fs_nonmember");
                if (null != var2) {
                  StandardContentDialog.field_V = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "fs_button_close");
                if (var2 != null) {
                  OpenGlReflectionCubeMapEffect.field_e = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "fs_button_members");
                if (null != var2) {
                  NativeLibraryArchiveAndMembershipState.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "fs_unavailable");
                if (null != var2) {
                  SocketConnector.field_c = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "fs_unavailable_try_signed_applet");
                if (null != var2) {
                  FullscreenUnavailableAndAccountState.field_h = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "fs_focus");
                if (null != var2) {
                  FullscreenFocusNoticeAndAudioState.field_b = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "fs_focus_or_resolution");
                if (null != var2) {
                  CachedArchiveBytes.field_o = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "fs_timeout");
                if (null != var2) {
                  FullscreenTimeoutNoticeState.field_c = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "fs_button_tryagain");
                if (null != var2) {
                  ToggleBoxPainter.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "graphics_ui_fs_countdown");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mb_caption_title");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mb_including_gamename");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mb_full_access_1");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mb_full_access_2");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mb_achievement_count_1");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mb_achievement_count_2");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mb_exclusive_1");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mb_exclusive_2");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "me_extra_benefits");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "hs_friend_tip");
                if (var2 != null) {
                  BoundedRandomAccessFile.field_f = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "hs_friend_tip_multi");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "hs_mode_name,0");
                if (var2 != null) {
                  OpenGlVertexLayout.field_e[0] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "hs_mode_name,1");
                if (null != var2) {
                  OpenGlVertexLayout.field_e[1] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "hs_mode_name,2");
                if (var2 != null) {
                  OpenGlVertexLayout.field_e[2] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rating_mode_name,0");
                if (null != var2) {
                  HardwareRendererNativeHeap.field_f[0] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rating_mode_name,1");
                if (var2 != null) {
                  HardwareRendererNativeHeap.field_f[1] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rating_mode_long_name,0");
                if (var2 != null) {
                  MenuScreen.field_f[0] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "rating_mode_long_name,1");
                if (var2 != null) {
                  MenuScreen.field_f[1] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "graphics_config_fixed_size");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "graphics_config_resizable");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "graphics_config_fullscreen");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "graphics_config_done");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "graphics_config_apply");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "graphics_config_title");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "graphics_config_instruction");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "graphics_config_need_memory");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "pleasewait_dotdotdot");
                if (null != var2) {
                  QuickChatPhraseDefinition.field_r = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "serviceunavailable");
                if (var2 != null) {
                  MaskedPasswordFieldPainter.field_t = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "createtouse");
                if (var2 != null) {
                  InstructionsAndAccountPromptText.field_c = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "achievementsoffline");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "warning");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "DEFAULT_PLAYER_NAME");
                if (var2 != null) {
                  OpenGlShaderObject.field_a = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin1");
                if (null != var2) {
                  FixedPointNoiseVolumeGenerator.field_i = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin2,1");
                if (var2 != null) {
                  AccountRegistrationPanel.field_G[1] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin2,2");
                if (var2 != null) {
                  AccountRegistrationPanel.field_G[2] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin2,3");
                if (null != var2) {
                  AccountRegistrationPanel.field_G[3] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin2,4");
                if (var2 != null) {
                  AccountRegistrationPanel.field_G[4] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin2,5");
                if (null != var2) {
                  AccountRegistrationPanel.field_G[5] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin2,6");
                if (var2 != null) {
                  AccountRegistrationPanel.field_G[6] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin2,7");
                if (var2 != null) {
                  AccountRegistrationPanel.field_G[7] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin3,1");
                if (null != var2) {
                  PacketBuffer.field_i[1] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin3,2");
                if (null != var2) {
                  PacketBuffer.field_i[2] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin3,3");
                if (null != var2) {
                  PacketBuffer.field_i[3] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin3,4");
                if (var2 != null) {
                  PacketBuffer.field_i[4] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin3,5");
                if (var2 != null) {
                  PacketBuffer.field_i[5] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin3,6");
                if (var2 != null) {
                  PacketBuffer.field_i[6] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin3,7");
                if (var2 != null) {
                  PacketBuffer.field_i[7] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "discard");
                if (var2 != null) {
                  LegacyOpenGlCubeTexture.field_l = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin4,1");
                if (null != var2) {
                  NoiseOctavesAndDiscardPrompts.field_a[1] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin4,2");
                if (var2 != null) {
                  NoiseOctavesAndDiscardPrompts.field_a[2] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin4,3");
                if (var2 != null) {
                  NoiseOctavesAndDiscardPrompts.field_a[3] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin4,4");
                if (null != var2) {
                  NoiseOctavesAndDiscardPrompts.field_a[4] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin4,5");
                if (null != var2) {
                  NoiseOctavesAndDiscardPrompts.field_a[5] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin4,6");
                if (null != var2) {
                  NoiseOctavesAndDiscardPrompts.field_a[6] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin4,7");
                if (var2 != null) {
                  NoiseOctavesAndDiscardPrompts.field_a[7] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin_notloggedin");
                if (null != var2) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin_alternate,1");
                if (null != var2) {
                  DropTargetWidgetContainer.field_v[1] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin_alternate,2");
                if (var2 != null) {
                  DropTargetWidgetContainer.field_v[2] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin_alternate,3");
                if (null != var2) {
                  DropTargetWidgetContainer.field_v[3] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin_alternate,4");
                if (var2 != null) {
                  DropTargetWidgetContainer.field_v[4] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin_alternate,5");
                if (null != var2) {
                  DropTargetWidgetContainer.field_v[5] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin_alternate,6");
                if (null != var2) {
                  DropTargetWidgetContainer.field_v[6] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "mustlogin_alternate,7");
                if (var2 != null) {
                  DropTargetWidgetContainer.field_v[7] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "subscription_cost_monthly,0");
                if (var2 != null) {
                  BufferedSocket.field_l[0] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "subscription_cost_monthly,1");
                if (null != var2) {
                  BufferedSocket.field_l[1] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "subscription_cost_monthly,2");
                if (null != var2) {
                  BufferedSocket.field_l[2] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "subscription_cost_monthly,3");
                if (var2 != null) {
                  BufferedSocket.field_l[3] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "subscription_cost_monthly,4");
                if (var2 != null) {
                  BufferedSocket.field_l[4] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "subscription_cost_monthly,5");
                if (var2 != null) {
                  BufferedSocket.field_l[5] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "subscription_cost_monthly,6");
                if (var2 != null) {
                  BufferedSocket.field_l[6] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "subscription_cost_monthly,7");
                if (null != var2) {
                  BufferedSocket.field_l[7] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "subscription_cost_monthly,8");
                if (var2 != null) {
                  BufferedSocket.field_l[8] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "subscription_cost_monthly,9");
                if (null != var2) {
                  BufferedSocket.field_l[9] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "subscription_cost_monthly,10");
                if (var2 != null) {
                  BufferedSocket.field_l[10] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "subscription_cost_monthly,11");
                if (var2 != null) {
                  BufferedSocket.field_l[11] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "subscription_cost_monthly,12");
                if (null != var2) {
                  BufferedSocket.field_l[12] = UiWidget.decodeCp1252Bytes(0, var2);
                }
                var2 = OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(4688, "sentence_separator");
                if (var2 != null) {
                  UiWidget.decodeCp1252Bytes(0, var2);
                }
                ClientTimingAndSocketCleanupState.field_f = null;
            }
            void run() {
                var3 = AceOfSkies.obfuscationControl ? 1 : 0;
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
                  stackIn_2597_0 = (RuntimeException) (var2_ref);
                  stackIn_2597_1 = new StringBuilder().append("ub.C(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_2598_2 = "null";
                  } else {
                    stackIn_2598_2 = "{...}";
                  }
                  throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_2597_0), ((StringBuilder) (Object) stackIn_2597_1).append(stackIn_2598_2).append(')').toString());
                }
                if (var3 != 0) {
                  var4 = GameAppletShell.field_a;
                  var4++;
                  GameAppletShell.field_a = var4;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    MidiNoteMask(byte[] param0) {
        String stackIn_7_2 = null;
        try {
          this.field_e = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException runtimeException = decompiledCaughtException;
          RuntimeException stackIn_6_0 = runtimeException;
          StringBuilder stackIn_6_1 = new StringBuilder().append("ub.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public static void clearMidiNoteMaskSharedReferences(boolean param0) {
        try {
          vorbisSoundArchive = null;
          basePlayerDefinition = null;
          if (param0) {
            MidiNoteMask.clearMidiNoteMaskSharedReferences(true);
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ub.B(" + param0 + ')');
        }
    }

    static {
        basePlayerDefinition = new AircraftDefinition(2.0, 15, 0, 100, 2, 6.0, 12.0, 16, 0);
    }
}
