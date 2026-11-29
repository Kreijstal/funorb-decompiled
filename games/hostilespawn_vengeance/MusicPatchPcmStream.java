/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicPatchPcmStream extends PcmStream {
    private MidiPcmStream field_s;
    static boolean field_l;
    static String field_p;
    static int[] field_o;
    static RgbSprite field_r;
    IntrusiveDeque field_t;
    static RgbSprite field_n;
    static String field_m;
    PcmStreamMixer field_q;

    final PcmStream firstChildStream() {
        MusicPatchNode var1 = null;
        RuntimeException var1_ref = null;
        Object stackIn_2_0 = null;
        RawPcmStream stackIn_7_0 = null;
        PcmStream stackIn_9_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var1 = (MusicPatchNode) (this.field_t.beginForward(-56));
          if (var1 == null) {
            stackIn_2_0 = null;
            return (PcmStream) (stackIn_2_0);
          }
          if (null != var1.field_A) {
            stackIn_7_0 = var1.field_A;
            return (PcmStream) ((Object) stackIn_7_0);
          }
          stackIn_9_0 = this.nextChildStream();
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1_ref), "dl.C()");
        }
    }

    final int getSchedulingCost() {
        int stackIn_1_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          stackIn_1_0 = 0;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1), "dl.E()");
        }
    }

    private final void skipVoiceFrames(int param0, MusicPatchNode param1, int param2) {
        MidiPcmStream stackIn_15_0 = null;
        boolean stackIn_16_1 = false;
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        try {
          if ((this.field_s.field_C[param1.field_E] & 4) != 0 &&
            param1.field_h < 0) {
            var4_int = this.field_s.field_l[param1.field_E] / AudioOutput.field_g;
            var5 = (-param1.field_i + var4_int + 1048575) / var4_int;
            param1.field_i = 1048575 & param1.field_i + param0 * var4_int;
            if (var5 <= param0) {
              boolean decompiledSharedTail0 = (this.field_s.field_H[param1.field_E] == 0);
              if (!decompiledSharedTail0) {
                param1.field_A = RawPcmStream.createForSampleStep(param1.field_r, param1.field_A.getSampleStepMagnitude(), 0, param1.field_A.getPan());
                stackIn_15_0 = this.field_s;
                stackIn_16_1 = !(param1.field_p.field_r[param1.field_z] >= 0);
                ((MidiPcmStream) (Object) stackIn_15_0).applySampleOffset(stackIn_16_1, param1, -107);
                decompiledSharedTail0 = (HostileSpawn.field_I);
              }
              if (decompiledSharedTail0) {
                param1.field_A = RawPcmStream.createForSampleStep(param1.field_r, param1.field_A.getSampleStepMagnitude(), param1.field_A.getTargetVolume(), param1.field_A.getPan());
              }
              if (param1.field_p.field_r[param1.field_z] < 0) {
                param1.field_A.setLoopCount(-1);
              }
              param0 = param1.field_i / var4_int;
            }
          }
          if (param2 != 20891) {
            this.getSchedulingCost();
          }
          param1.field_A.skipFrames(param0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_31_0 = var4;
          stackIn_31_1 = new StringBuilder().append("dl.O(").append(param0).append(',');
          if (param1 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param2).append(')').toString());
        }
    }

    final PcmStream nextChildStream() {
        MusicPatchNode var1 = null;
        int var2 = 0;
        Object stackIn_3_0 = null;
        Object stackIn_4_0 = null;
        Object stackIn_6_0 = null;
        RawPcmStream stackIn_10_0 = null;
        int statePc = 0;
        Throwable caughtException = null;
        RuntimeException var1_ref = null;
        scanLoop1: while (true) {
            switch (statePc) {
                case 0: {
                    var2 = HostileSpawn.field_I ? 1 : 0;
                    statePc = 1;
                    continue scanLoop1;
                }
                case 1: {
                    try {
                        var1 = (MusicPatchNode) (this.field_t.nextForward(12684));
                        if (null != var1) {
                            /* Inlined CFG state: 5. */
                            {
                                stackIn_6_0 = null;
                                statePc = 6;
                                continue scanLoop1;
                            }
                        } else {
                            /* Inlined CFG state: 2. */
                            {
                                stackIn_3_0 = null;
                                statePc = 3;
                                continue scanLoop1;
                            }
                        }
                    } catch (Throwable stateCaught_1) {
                        statePc = ((Object) stateCaught_1 instanceof RuntimeException ? 12 : -1);
                        if (statePc == -1) {
                            throw MusicPatchPcmStream.<RuntimeException>throwUnchecked(stateCaught_1);
                        }
                        caughtException = stateCaught_1;
                        continue scanLoop1;
                    }
                }
                case 3: {
                    stackIn_6_0 = stackIn_3_0;
                    stackIn_4_0 = stackIn_6_0;
                    if (var2 != 0) {
                        statePc = 6;
                        continue scanLoop1;
                    } else {
                        /* Inlined CFG state: 4. */
                        {
                            return (PcmStream) (stackIn_4_0);
                        }
                    }
                }
                case 6: {
                    try {
                        if (stackIn_6_0 != var1.field_A) {
                            /* Inlined CFG state: 9. */
                            {
                                stackIn_10_0 = var1.field_A;
                                statePc = 10;
                                continue scanLoop1;
                            }
                        } else {
                            /* Inlined CFG state: 7. */
                            {
                                /* Sequential CFG blocks: 7, 11. */
                                {
                                }
                                {
                                    statePc = 1;
                                    continue scanLoop1;
                                }
                            }
                        }
                    } catch (Throwable stateCaught_6) {
                        statePc = ((Object) stateCaught_6 instanceof RuntimeException ? 12 : -1);
                        if (statePc == -1) {
                            throw MusicPatchPcmStream.<RuntimeException>throwUnchecked(stateCaught_6);
                        }
                        caughtException = stateCaught_6;
                        continue scanLoop1;
                    }
                }
                case 10: {
                    return (PcmStream) ((Object) stackIn_10_0);
                }
                case 12: {
                    var1_ref = (RuntimeException) ((Object) caughtException);
                    throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1_ref), "dl.B()");
                }
                default: throw new IllegalStateException("invalid CFG state " + statePc);
            }
        }
    }

    final static void loadSharedInterfaceText(int param0, ResourceArchive param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2619_0;
            StringBuilder stackIn_2619_1;
            String stackIn_2620_2;
            boolean stackIn_2628_0;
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
                this.stackIn_2619_0 = null;
                this.stackIn_2619_1 = null;
                this.stackIn_2620_2 = null;
                this.stackIn_2628_0 = false;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                i.field_b = param1;
                var2 = vj.a("loginm3", 24);
                if (var2 != null) {
                  DropTargetWidgetContainer.field_H = PcmResampler.a(124, var2);
                }
                var2 = vj.a("loginm2", 24);
                if (var2 != null) {
                  IntrusiveDequeCursor.field_d = PcmResampler.a(127, var2);
                }
                var2 = vj.a("loginm1", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("idlemessage20min", 24);
                if (null != var2) {
                  vf.field_G = PcmResampler.a(122, var2);
                }
                var2 = vj.a("error_js5crc", 24);
                if (null != var2) {
                  oh.field_b = PcmResampler.a(122, var2);
                }
                var2 = vj.a("error_js5io", 24);
                if (null != var2) {
                  CrossfadingMidiPcmStream.field_A = PcmResampler.a(123, var2);
                }
                var2 = vj.a("error_js5connect_full", 24);
                if (null != var2) {
                  KeyboardInput.field_g = PcmResampler.a(124, var2);
                }
                var2 = vj.a("error_js5connect", 24);
                if (var2 != null) {
                  qb.field_m = PcmResampler.a(123, var2);
                }
                var2 = vj.a("login_gameupdated", 24);
                if (null != var2) {
                  ConfirmedEmailAvailabilityValidator.field_q = PcmResampler.a(124, var2);
                }
                var2 = vj.a("create_unable", 24);
                if (var2 != null) {
                  ArchiveSourceManager.field_g = PcmResampler.a(127, var2);
                }
                var2 = vj.a("create_ineligible", 24);
                if (null != var2) {
                  ProgressMessageDialog.field_sb = PcmResampler.a(122, var2);
                }
                var2 = vj.a("usernameprompt", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("passwordprompt", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("andagainprompt", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("ticketing_read", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("ticketing_ignore", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("ticketing_oneunread", 24);
                if (var2 != null) {
                  vj.field_u = PcmResampler.a(122, var2);
                }
                var2 = vj.a("ticketing_xunread", 24);
                if (var2 != null) {
                  AccountRegistrationPanel.field_Q = PcmResampler.a(122, var2);
                }
                var2 = vj.a("ticketing_gotowebsite", 24);
                if (null != var2) {
                  di.field_a = PcmResampler.a(127, var2);
                }
                var2 = vj.a("ticketing_waitingformessages", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("mu_chat_on", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mu_chat_friends", 24);
                if (param0 >= -68) {
                  MusicPatchPcmStream.d(102);
                }
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mu_chat_off", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mu_chat_lobby", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mu_chat_public", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("mu_chat_ignore", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("mu_chat_tips", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mu_chat_game", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mu_chat_private", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mu_x_entered_game", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("mu_x_joined_your_game", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mu_x_entered_other_game", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("mu_x_left_lobby", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mu_x_lost_con", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mu_x_cannot_join_full", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mu_x_cannot_join_inprogress", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("mu_x_declined_invite", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mu_x_withdrew_request", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("mu_x_removed", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("mu_x_dropped_out", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("mu_entered_other_game", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mu_game_is_full", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mu_game_has_started", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("mu_you_declined_invite", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("mu_invite_withdrawn", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mu_request_declined", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("mu_request_withdrawn", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("mu_all_players_have_left", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mu_lobby_name", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("mu_lobby_rating", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("mu_lobby_friend_add", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mu_lobby_friend_rm", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mu_lobby_name_add", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mu_lobby_name_rm", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("mu_lobby_location", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mu_gamelist_all_games", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mu_gamelist_status", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mu_gamelist_owner", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mu_gamelist_players", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mu_gamelist_avg_rating", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("mu_gamelist_options", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("mu_gamelist_elapsed_time", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mu_play_rated", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("mu_create_unrated", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mu_options", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("mu_options_whocanjoin", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mu_options_players", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("mu_options_dontmind", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mu_options_allow_spectate", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("mu_options_ratedgametype", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("yes", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("no", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mu_invite_players", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("close", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("add_x_to_friends", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("add_x_to_ignore", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("rm_x_from_friends", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("rm_x_from_ignore", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("send_pm_to_x", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("send_qc_to_x", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("send_pm", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("invite_accept_xs_game", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("invite_decline_xs_game", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("join_xs_game", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("join_request_xs_game", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("join_withdraw_request_xs_game", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mu_gameopt_kick_x_from_this_game", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("mu_gameopt_withdraw_invite_to_x", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("mu_gameopt_accept_x_into_game", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("mu_gameopt_reject_x_from_game", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mu_gameopt_invite_x_to_game", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("report_x_for_abuse", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("unable_to_send_message_password_a", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("unable_to_send_message_password_b", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("mu_chat_lobby_show_all", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("mu_chat_lobby_friends_only", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mu_chat_lobby_friends", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mu_chat_lobby_hide", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mu_chat_game_show_all", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mu_chat_game_friends_only", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mu_chat_game_friends", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mu_chat_game_hide", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mu_chat_pm_show_all", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mu_chat_pm_friends_only", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mu_chat_pm_friends", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("mu_chat_invisible_and_silent_mode", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("you_have_been_removed_from_xs_game", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("your_rating_is_x", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("you_are_on_x_server", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("rated_game", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("unrated_game", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("rated_game_tips", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("searching_for_opponent_singular", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("searching_for_opponents_plural", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("find_opponent_singular", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("find_opponents_plural", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("rated_game_tips_setup_singular", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("rated_game_tips_setup_plural", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("waiting_to_start_hint", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("your_game", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("game_full", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("join_requests_one", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("join_requests_many", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("xs_game", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("waiting_for_x_to_start_game", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("game_options_changed", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("players_x_of_y", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("message_lobby", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("quickchat_lobby", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("message_game", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("message_team", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("quickchat_game", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("kick", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("inviting_x", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("x_wants_to_join", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("accept", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("reject", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("invite", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("status_concluded", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("status_spectate", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("status_playing", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("status_join", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("status_private", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("status_full", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("players_in_game", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("you_are_invited_to_xs_game", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("asking_to_join_xs_game", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("who_can_join", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("you_can_join", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("you_can_ask_to_join", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("you_cannot_join_in_progress", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("you_can_spectate", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("you_can_not_spectate", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("spectate_xs_game", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("hide_players_in_xs_game", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("show_players_in_xs_game", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("connecting_to_friend_server_twoline", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("loading", 24);
                if (var2 != null) {
                  l.field_e = PcmResampler.a(125, var2);
                }
                var2 = vj.a("offline", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("multiconst_invite_only", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("multiconst_clan", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("multiconst_friends", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("multiconst_similar_rating", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("multiconst_open", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("no_options_available", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("reportabuse", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("presstabtochat", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("pressf10toquickchat", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("dob_chatdisabled", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("dob_enterforchat", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("tab_hidechattemporarily", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("esc_cancelprivatemessage", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("esc_cancelthisline", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("privatequickchat_from_x", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("privatequickchat_to_x", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("privatechat_blankarea_explanation", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("publicchat_unavailable_ratedgame", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("privatechat_friend_offline", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("privatechat_friend_notlisted", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("chatviewscrolledup", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("thisisrunescapeclan", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("thisisrunescapeclan_notowner", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("runescapeclan", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("rated_membersonly", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("gameopt_membersonly", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("gameopt_1moreratedgame", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("gameopt_moreratedgames", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("gameopt_needrating", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("gameopt_unratedonly", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("gameopt_notunlocked", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("gameopt_cannotbecombined1", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("gameopt_cannotbecombined2", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("gameopt_playernotmember", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("gameopt_younotmember", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("gameopt_playerneedsrating", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("gameopt_youneedrating", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("gameopt_playerneedsratedgames", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("gameopt_youneedratedgames", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("gameopt_playerneeds1ratedgame", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("gameopt_youneed1ratedgame", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("gameopt_playerhasntunlocked", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("gameopt_youhaventunlocked", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("gameopt_trychanging1", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("gameopt_trychanging2", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("gameopt_needchanging1", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("gameopt_needchanging2", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("gameopt_mightchange", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("gameopt_playersdontqualify", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("gameopt_playersdontqualify_selectgametab", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("gameopt_unselectedoptions", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("gameopt_pleaseselectoption1", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("gameopt_pleaseselectoption2", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("gameopt_badnumplayers", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("gameopt_inviteplayers_or_trychanging1", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("gameopt_inviteplayers_or_trychanging2", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("gameopt_novalidcombos", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("gameopt_pleasetrychanging", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("ra_title", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("ra_mutethisplayer", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("ra_suggestmute", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("ra_intro", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("ra_intro_no_name", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("ra_explanation", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("rule_pillar_0", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("rule_0_0", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("rule_0_1", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("rule_0_2", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("rule_0_3", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("rule_0_4", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("rule_0_5", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("rule_pillar_1", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("rule_1_0", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("rule_1_1", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("rule_1_2", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("rule_1_3", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("rule_1_4", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("rule_pillar_2", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("rule_2_0", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("rule_2_1", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("rule_2_2", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("createafreeaccount", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("cancel", 24);
                if (var2 != null) {
                  SpriteGeometry.field_C = PcmResampler.a(123, var2);
                }
                var2 = vj.a("pleaselogintoplay", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("pleaselogin", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("pleaselogin_member", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("invaliduserorpass", 24);
                if (null != var2) {
                  PendingScoreLookup.field_m = PcmResampler.a(123, var2);
                }
                var2 = vj.a("pleasetryagain", 24);
                if (var2 != null) {
                  CursorNodeHashTable.field_h = PcmResampler.a(126, var2);
                }
                var2 = vj.a("pleasereenterpass", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("playfreeversion", 24);
                if (var2 != null) {
                  ProgressDialog.field_gb = PcmResampler.a(124, var2);
                }
                var2 = vj.a("reloadgame", 24);
                if (var2 != null) {
                  im.field_b = PcmResampler.a(123, var2);
                }
                var2 = vj.a("toserverlist", 24);
                if (var2 != null) {
                  pf.field_N = PcmResampler.a(123, var2);
                }
                var2 = vj.a("tocustomersupport", 24);
                if (var2 != null) {
                  ArchiveIndex.field_k = PcmResampler.a(124, var2);
                }
                var2 = vj.a("changedisplayname", 24);
                if (null != var2) {
                  DirectByteStorage.field_j = PcmResampler.a(126, var2);
                }
                var2 = vj.a("returntohomepage", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("justplay", 24);
                if (null != var2) {
                  ArchiveNetworkClient.field_n = PcmResampler.a(123, var2);
                }
                var2 = vj.a("justplay_excl", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("login", 24);
                if (var2 != null) {
                  DualLinkNodeHashTable.field_b = PcmResampler.a(126, var2);
                }
                var2 = vj.a("goback", 24);
                if (null != var2) {
                  DualLinkNode.field_l = PcmResampler.a(125, var2);
                }
                var2 = vj.a("otheroptions", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("proceed", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("connectingtoserver", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("pleasewait", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("logging_in", 24);
                if (var2 != null) {
                  AccountServiceResult.field_i = PcmResampler.a(123, var2);
                }
                var2 = vj.a("reconnect", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("backtoerror", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("pleasecheckinternet", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("attemptingtoreconnect", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("connectionlost_reconnecting", 24);
                if (var2 != null) {
                  uj.field_h = PcmResampler.a(127, var2);
                }
                var2 = vj.a("connectionlost_withreason", 24);
                if (var2 != null) {
                  Bzip2State.field_o = PcmResampler.a(124, var2);
                }
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                var2 = vj.a("passwordverificationrequired", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("invalidpass", 24);
                if (var2 != null) {
                  ti.field_i = PcmResampler.a(125, var2);
                }
                var2 = vj.a("retry", 24);
                if (var2 != null) {
                  ByteArrayPoolSupport.field_f = PcmResampler.a(127, var2);
                }
                var2 = vj.a("back", 24);
                if (null != var2) {
                  hg.field_d = PcmResampler.a(126, var2);
                }
                var2 = vj.a("exitfullscreenmode", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("quittowebsite", 24);
                if (null != var2) {
                  AsyncUrlDownload.field_k = PcmResampler.a(123, var2);
                }
                var2 = vj.a("connectionrestored", 24);
                if (null != var2) {
                  id.field_l = PcmResampler.a(124, var2);
                }
                var2 = vj.a("warning_ifyouquit", 24);
                if (null != var2) {
                  qg.field_s = PcmResampler.a(126, var2);
                }
                var2 = vj.a("warning_ifyouquitorleavepage", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("resubscribe_withoutlosing_fs", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("resubscribe_withoutlosing", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("customersupport_withoutlosing_fs", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("customersupport_withoutlosing", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("js5help_withoutlosing_fs", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("js5help_withoutlosing", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("checkinternet_withoutlosing_fs", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("checkinternet_withoutlosing", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("create_intro", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("create_sameaccounttip_unnamed", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("dateofbirthprompt", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("fetchingcountrylist", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("countryprompt", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("countrylisterror", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("theonlypersonalquestions", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("create_submittingdata", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("check", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("create_pleasechooseausername", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("create_usernameblurb", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("checkingavailability", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("checking", 24);
                if (null != var2) {
                  mg.field_d = PcmResampler.a(123, var2);
                }
                var2 = vj.a("create_namealreadytaken", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("create_sameaccounttip_named", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("create_nosuggestions", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("create_alternativelygoback", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("create_available", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("create_willnowshowtermsandconditions", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("fetchingterms", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("termserror", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("create_iagree", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("create_idisagree", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("create_pleasescrolldowntoaccept", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("create_linkaddress", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("openinpopupwindow", 24);
                if (null != var2) {
                  KeyboardInput.field_e = PcmResampler.a(125, var2);
                }
                var2 = vj.a("create", 24);
                if (null != var2) {
                  ri.field_i = PcmResampler.a(124, var2);
                }
                var2 = vj.a("create_pleasechooseapassword", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("create_passwordblurb", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("create_nevergivepassword", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("creatingyouraccount", 24);
                if (var2 != null) {
                  ud.field_a = PcmResampler.a(126, var2);
                }
                var2 = vj.a("create_youmustaccept", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("create_passwordsdifferent", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("create_success", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("day", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("month", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("year", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("monthnames,0", 24);
                if (null != var2) {
                  p.field_g[0] = PcmResampler.a(124, var2);
                }
                var2 = vj.a("monthnames,1", 24);
                if (var2 != null) {
                  p.field_g[1] = PcmResampler.a(123, var2);
                }
                var2 = vj.a("monthnames,2", 24);
                if (null != var2) {
                  p.field_g[2] = PcmResampler.a(126, var2);
                }
                var2 = vj.a("monthnames,3", 24);
                if (var2 != null) {
                  p.field_g[3] = PcmResampler.a(124, var2);
                }
                var2 = vj.a("monthnames,4", 24);
                if (var2 != null) {
                  p.field_g[4] = PcmResampler.a(122, var2);
                }
                var2 = vj.a("monthnames,5", 24);
                if (var2 != null) {
                  p.field_g[5] = PcmResampler.a(124, var2);
                }
                var2 = vj.a("monthnames,6", 24);
                if (var2 != null) {
                  p.field_g[6] = PcmResampler.a(123, var2);
                }
                var2 = vj.a("monthnames,7", 24);
                if (null != var2) {
                  p.field_g[7] = PcmResampler.a(125, var2);
                }
                var2 = vj.a("monthnames,8", 24);
                if (null != var2) {
                  p.field_g[8] = PcmResampler.a(127, var2);
                }
                var2 = vj.a("monthnames,9", 24);
                if (null != var2) {
                  p.field_g[9] = PcmResampler.a(125, var2);
                }
                var2 = vj.a("monthnames,10", 24);
                if (null != var2) {
                  p.field_g[10] = PcmResampler.a(125, var2);
                }
                var2 = vj.a("monthnames,11", 24);
                if (null != var2) {
                  p.field_g[11] = PcmResampler.a(122, var2);
                }
                var2 = vj.a("create_welcome", 24);
                if (var2 != null) {
                  AlphaWidgetContainer.field_K = PcmResampler.a(126, var2);
                }
                var2 = vj.a("create_u13_welcome", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("create_createanaccount", 24);
                if (var2 != null) {
                  kc.field_f = PcmResampler.a(125, var2);
                }
                var2 = vj.a("create_username", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("create_displayname", 24);
                if (null != var2) {
                  PcmOutputWorker.field_a = PcmResampler.a(123, var2);
                }
                var2 = vj.a("create_password", 24);
                if (var2 != null) {
                  qh.field_x = PcmResampler.a(124, var2);
                }
                var2 = vj.a("create_password_confirm", 24);
                if (var2 != null) {
                  SectorCacheStore.field_h = PcmResampler.a(124, var2);
                }
                var2 = vj.a("create_email", 24);
                if (var2 != null) {
                  ic.field_o = PcmResampler.a(126, var2);
                }
                var2 = vj.a("create_email_confirm", 24);
                if (null != var2) {
                  ValidationStatusIcon.field_K = PcmResampler.a(127, var2);
                }
                var2 = vj.a("create_age", 24);
                if (null != var2) {
                  ModalDialogHost.field_E = PcmResampler.a(124, var2);
                }
                var2 = vj.a("create_u13_email", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("create_u13_email_confirm", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("create_dob", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("create_country", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("create_alternatives_header", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("create_alternatives_select", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("create_suggestions", 24);
                if (null != var2) {
                  AccountRequestState.field_b = PcmResampler.a(125, var2);
                }
                var2 = vj.a("create_more_suggestions", 24);
                if (null != var2) {
                  oa.field_h = PcmResampler.a(122, var2);
                }
                var2 = vj.a("create_select_alternative", 24);
                if (null != var2) {
                  ArchiveProvider.field_b = PcmResampler.a(124, var2);
                }
                var2 = vj.a("create_optin_news", 24);
                if (var2 != null) {
                  hm.field_o = PcmResampler.a(123, var2);
                }
                var2 = vj.a("create_agreeterms", 24);
                if (var2 != null) {
                  DebouncedFieldValidator.field_e = PcmResampler.a(122, var2);
                }
                var2 = vj.a("create_u13terms", 24);
                if (null != var2) {
                  s.field_a = PcmResampler.a(123, var2);
                }
                var2 = vj.a("login_username_email", 24);
                if (var2 != null) {
                  KeyboardInput.field_b = PcmResampler.a(122, var2);
                }
                var2 = vj.a("login_username", 24);
                if (null != var2) {
                  ProgressMessageDialog.field_nb = PcmResampler.a(127, var2);
                }
                var2 = vj.a("login_email", 24);
                if (var2 != null) {
                  DualLinkNode.field_k = PcmResampler.a(122, var2);
                }
                var2 = vj.a("login_username_tooltip", 24);
                if (null != var2) {
                  qj.field_n = PcmResampler.a(127, var2);
                }
                var2 = vj.a("login_password_tooltip", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("login_login_tooltip", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("login_create_tooltip", 24);
                if (var2 != null) {
                  MembershipExpansionPanel.field_x = PcmResampler.a(124, var2);
                }
                var2 = vj.a("login_justplay_tooltip", 24);
                if (var2 != null) {
                  hk.field_l = PcmResampler.a(127, var2);
                }
                var2 = vj.a("login_back_tooltip", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("login_no_displayname", 24);
                if (var2 != null) {
                  bl.field_d = PcmResampler.a(124, var2);
                }
                var2 = vj.a("create_username_tooltip", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("create_username_hint", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("create_displayname_tooltip", 24);
                if (null != var2) {
                  u.field_g = PcmResampler.a(123, var2);
                }
                var2 = vj.a("create_displayname_hint", 24);
                if (null != var2) {
                  vg.field_f = PcmResampler.a(122, var2);
                }
                var2 = vj.a("create_password_tooltip", 24);
                if (var2 != null) {
                  qj.field_m = PcmResampler.a(124, var2);
                }
                var2 = vj.a("create_password_hint", 24);
                if (null != var2) {
                  he.field_w = PcmResampler.a(124, var2);
                }
                var2 = vj.a("create_password_confirm_tooltip", 24);
                if (null != var2) {
                  ke.field_x = PcmResampler.a(122, var2);
                }
                var2 = vj.a("create_email_tooltip", 24);
                if (null != var2) {
                  ModalDialog.field_M = PcmResampler.a(125, var2);
                }
                var2 = vj.a("create_email_confirm_tooltip", 24);
                if (null != var2) {
                  PasswordValidator.field_u = PcmResampler.a(127, var2);
                }
                var2 = vj.a("create_age_tooltip", 24);
                if (null != var2) {
                  s.field_h = PcmResampler.a(124, var2);
                }
                var2 = vj.a("create_optin_news_tooltip", 24);
                if (var2 != null) {
                  ql.field_b = PcmResampler.a(126, var2);
                }
                var2 = vj.a("create_u13_email_tooltip", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("create_u13_email_confirm_tooltip", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("create_dob_tooltip", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("create_country_tooltip", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("create_optin_tooltip", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("create_continue", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("create_username_unavailable", 24);
                if (var2 != null) {
                  om.field_f = PcmResampler.a(126, var2);
                }
                var2 = vj.a("create_username_available", 24);
                if (null != var2) {
                  SecondaryNodeDequeIterator.field_a = PcmResampler.a(127, var2);
                }
                var2 = vj.a("create_alert_namelength", 24);
                if (null != var2) {
                  hm.field_n = PcmResampler.a(125, var2);
                }
                var2 = vj.a("create_alert_namechars", 24);
                if (var2 != null) {
                  wk.field_e = PcmResampler.a(125, var2);
                }
                var2 = vj.a("create_alert_nameleadingspace", 24);
                if (null != var2) {
                  DualLinkDeque.field_g = PcmResampler.a(127, var2);
                }
                var2 = vj.a("create_alert_doublespace", 24);
                if (null != var2) {
                  TextHotspotBounds.field_k = PcmResampler.a(122, var2);
                }
                var2 = vj.a("create_alert_passchars", 24);
                if (null != var2) {
                  RadialSelectorWidget.field_R = PcmResampler.a(124, var2);
                }
                var2 = vj.a("create_alert_passrepeated", 24);
                if (var2 != null) {
                  uj.field_i = PcmResampler.a(122, var2);
                }
                var2 = vj.a("create_alert_passlength", 24);
                if (null != var2) {
                  DelayedPacket.field_k = PcmResampler.a(126, var2);
                }
                var2 = vj.a("create_alert_passcontainsname", 24);
                if (null != var2) {
                  jc.field_e = PcmResampler.a(127, var2);
                }
                var2 = vj.a("create_alert_passcontainsemail", 24);
                if (var2 != null) {
                  hg.field_c = PcmResampler.a(123, var2);
                }
                var2 = vj.a("create_alert_passcontainsname_partial", 24);
                if (null != var2) {
                  dc.field_c = PcmResampler.a(127, var2);
                }
                var2 = vj.a("create_alert_checkname", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("create_alert_invalidemail", 24);
                if (var2 != null) {
                  CipherPacketBuffer.field_z = PcmResampler.a(127, var2);
                }
                var2 = vj.a("create_alert_email_unavailable", 24);
                if (var2 != null) {
                  AgeValidator.field_r = PcmResampler.a(127, var2);
                }
                var2 = vj.a("create_alert_invaliddate", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("create_alert_invalidage", 24);
                if (var2 != null) {
                  fg.field_a = PcmResampler.a(123, var2);
                }
                var2 = vj.a("create_alert_yearrange", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("create_alert_mismatch", 24);
                if (var2 != null) {
                  qm.field_Q = PcmResampler.a(123, var2);
                }
                var2 = vj.a("create_passwordvalid", 24);
                if (null != var2) {
                  l.field_b = PcmResampler.a(123, var2);
                }
                var2 = vj.a("create_emailvalid", 24);
                if (var2 != null) {
                  DisplayMode.field_g = PcmResampler.a(127, var2);
                }
                var2 = vj.a("create_account_success", 24);
                if (null != var2) {
                  vf.field_J = PcmResampler.a(127, var2);
                }
                var2 = vj.a("invalid_name", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("cannot_add_yourself", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("unable_to_add_friend", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("unable_to_add_ignore", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("unable_to_delete_friend", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("unable_to_delete_ignore", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("friendlistfull", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("friendlistdupe", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("friendnotfound", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("ignorelistfull", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("ignorelistdupe", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("ignorenotfound", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("removeignorefirst", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("removefriendfirst", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("enterfriend_add", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("enterfriend_del", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("enterignore_add", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("enterignore_del", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("text_removed_from_game", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("text_lobby_pleaselogin_free", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("opengl", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("sse", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("purejava", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("waitingfor_graphics", 24);
                if (var2 != null) {
                  cl.field_h = PcmResampler.a(122, var2);
                }
                var2 = vj.a("waitingfor_models", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("waitingfor_fonts", 24);
                if (null != var2) {
                  cf.field_r = PcmResampler.a(122, var2);
                }
                var2 = vj.a("waitingfor_soundeffects", 24);
                if (var2 != null) {
                  hn.field_c = PcmResampler.a(123, var2);
                }
                var2 = vj.a("waitingfor_music", 24);
                if (var2 != null) {
                  SoundCache.field_g = PcmResampler.a(123, var2);
                }
                var2 = vj.a("waitingfor_instruments", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("waitingfor_levels", 24);
                if (null != var2) {
                  ProgressMessageDialog.field_rb = PcmResampler.a(123, var2);
                }
                var2 = vj.a("waitingfor_extradata", 24);
                if (null != var2) {
                  ProgressMessageDialog.field_qb = PcmResampler.a(125, var2);
                }
                var2 = vj.a("waitingfor_languages", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("waitingfor_textures", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("waitingfor_animations", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("loading_graphics", 24);
                if (null != var2) {
                  lj.field_r = PcmResampler.a(126, var2);
                }
                var2 = vj.a("loading_models", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("loading_fonts", 24);
                if (var2 != null) {
                  FrameTimer.field_a = PcmResampler.a(124, var2);
                }
                var2 = vj.a("loading_soundeffects", 24);
                if (null != var2) {
                  sd.field_v = PcmResampler.a(125, var2);
                }
                var2 = vj.a("loading_music", 24);
                if (null != var2) {
                  GzipDecompressor.field_i = PcmResampler.a(126, var2);
                }
                var2 = vj.a("loading_instruments", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("loading_levels", 24);
                if (null != var2) {
                  MouseInput.field_f = PcmResampler.a(127, var2);
                }
                var2 = vj.a("loading_extradata", 24);
                if (var2 != null) {
                  qg.field_j = PcmResampler.a(122, var2);
                }
                var2 = vj.a("loading_languages", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("loading_textures", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("loading_animations", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("unpacking_graphics", 24);
                if (var2 != null) {
                  EditableTextField.field_H = PcmResampler.a(126, var2);
                }
                var2 = vj.a("unpacking_models", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("unpacking_soundeffects", 24);
                if (var2 != null) {
                  ac.field_e = PcmResampler.a(124, var2);
                }
                var2 = vj.a("unpacking_music", 24);
                if (var2 != null) {
                  wh.field_a = PcmResampler.a(125, var2);
                }
                var2 = vj.a("unpacking_levels", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("unpacking_languages", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("unpacking_animations", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("unpacking_toolkit", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("instructions", 24);
                if (var2 != null) {
                  il.field_d = PcmResampler.a(126, var2);
                }
                var2 = vj.a("tutorial", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("playtutorial", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("sound_colon", 24);
                if (null != var2) {
                  na.field_q = PcmResampler.a(123, var2);
                }
                var2 = vj.a("music_colon", 24);
                if (var2 != null) {
                  ArchiveIndex.field_s = PcmResampler.a(122, var2);
                }
                var2 = vj.a("fullscreen", 24);
                if (null != var2) {
                  GzipDecompressor.field_e = PcmResampler.a(126, var2);
                }
                var2 = vj.a("screensize", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("highscores", 24);
                if (null != var2) {
                  NanoFrameTimer.field_h = PcmResampler.a(123, var2);
                }
                var2 = vj.a("rankings", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("achievements", 24);
                if (var2 != null) {
                  ob.field_E = PcmResampler.a(127, var2);
                }
                var2 = vj.a("achievementsthisgame", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("achievementsthissession", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("watchintroduction", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("quit", 24);
                if (null != var2) {
                  TextHotspotBounds.field_h = PcmResampler.a(125, var2);
                }
                var2 = vj.a("login_createaccount", 24);
                if (var2 != null) {
                  IntrusiveNodeHashTable.field_d = PcmResampler.a(126, var2);
                }
                var2 = vj.a("tohighscores", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("returntomainmenu", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("returntopausemenu", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("returntooptionsmenu_notpaused", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mainmenu", 24);
                if (var2 != null) {
                  sa.field_d = PcmResampler.a(126, var2);
                }
                var2 = vj.a("pausemenu", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("optionsmenu_notpaused", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("menu", 24);
                if (null != var2) {
                  ArchiveNetworkClient.field_o = PcmResampler.a(122, var2);
                }
                var2 = vj.a("selectlevel", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("nextlevel", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("startgame", 24);
                if (var2 != null) {
                  NanoFrameTimer.field_l = PcmResampler.a(124, var2);
                }
                var2 = vj.a("newgame", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("resumegame", 24);
                if (null != var2) {
                  hn.field_d = PcmResampler.a(123, var2);
                }
                var2 = vj.a("resumetutorial", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("skip", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("skiptutorial", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("skipending", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("restartlevel", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("endtest", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("endgame", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("endtutorial", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("ok", 24);
                if (null != var2) {
                  GzipDecompressor.field_h = PcmResampler.a(127, var2);
                }
                var2 = vj.a("on", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("off", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("previous", 24);
                if (var2 != null) {
                  DualLinkDeque.field_d = PcmResampler.a(126, var2);
                }
                var2 = vj.a("prev", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("next", 24);
                if (var2 != null) {
                  AsyncUrlDownload.field_p = PcmResampler.a(124, var2);
                }
                var2 = vj.a("graphics_colon", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("hotseatmultiplayer", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("entermultiplayerlobby", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("singleplayergame", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("returntogame", 24);
                if (null != var2) {
                  DualLinkDeque.field_h = PcmResampler.a(122, var2);
                }
                var2 = vj.a("endgameresign", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("offerdraw", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("canceldraw", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("acceptdraw", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("resign", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("returntolobby", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("cont", 24);
                if (null != var2) {
                  FullscreenNoticeType.field_e = PcmResampler.a(125, var2);
                }
                var2 = vj.a("continue_spectating", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("messages", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("graphics_fastest", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("graphics_medium", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("graphics_best", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("graphics_directx", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("graphics_opengl", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("graphics_java", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("graphics_quality_high", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("graphics_quality_low", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("graphics_mode", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("graphics_quality", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("mode", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("quality", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("keys", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("objective", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("currentobjective", 24);
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("pressescforpausemenu", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("pressescforpausemenuortoskiptutorial", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("pressescforoptionsmenu_doesntpause", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("pressescforoptionsmenu_doesntpause_short", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("powerups", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("latestlevel_suffix", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("unreachedlevel_name", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("unreachedlevel_cannotplayreason", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("unreachedlevel_cannotplayreason_shorter", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("unreachedworld_cannotplayreason", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("memberslevel_name", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("memberslevel_cannotplayreason", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("membersworld_cannotplayreason", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("unreachedlevel_createtip", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("unreachedlevel_createtip_line1", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("unreachedlevel_createtip_line2", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("unreachedlevel_logintip", 24);
                if (null != var2) {
                  la.field_i = PcmResampler.a(122, var2);
                }
                var2 = vj.a("memberslevel_logintip", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("displayname_none", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("levelxofy1", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("levelxofy2", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("levelxofy", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("ingame_level", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("mouseoveranicon", 24);
                if (null != var2) {
                  jd.field_i = PcmResampler.a(125, var2);
                }
                var2 = vj.a("notyetachieved", 24);
                if (null != var2) {
                  GameCanvas.field_j = PcmResampler.a(127, var2);
                }
                var2 = vj.a("achieved", 24);
                if (null != var2) {
                  RadialSelectorWidget.field_N = PcmResampler.a(124, var2);
                }
                var2 = vj.a("orbpoints", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("orbcoins", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("orbpoints_colon", 24);
                if (var2 != null) {
                  ml.field_b = PcmResampler.a(122, var2);
                }
                var2 = vj.a("orbcoins_colon", 24);
                if (var2 != null) {
                  MatchingFieldValidator.field_v = PcmResampler.a(126, var2);
                }
                var2 = vj.a("achieved_colon_description", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("secretachievement", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("no_highscores", 24);
                if (var2 != null) {
                  VolumeRampingMidiPcmStream.field_X = PcmResampler.a(125, var2);
                }
                var2 = vj.a("hs_name", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("hs_level", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("hs_fromlevel", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("hs_tolevel", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("hs_score", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("hs_end", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("ingame_score", 24);
                if (null != var2) {
                  o.field_j = PcmResampler.a(125, var2);
                }
                var2 = vj.a("score_colon", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mp_leavegame", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("mp_offerrematch", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("mp_offerrematch_unrated", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mp_acceptrematch", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mp_acceptrematch_unrated", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mp_cancelrematch", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mp_cancelrematch_unrated", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mp_rematchnewgame", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("mp_rematchnewgame_unrated", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("mp_x_wantstodraw", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("mp_x_offersrematch", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mp_x_offersrematch_unrated", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mp_youofferrematch", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mp_youofferrematch_unrated", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mp_youofferdraw", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("mp_youresigned", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mp_youresigned_rematch", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("mp_x_hasresignedandleft", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mp_x_hasresigned_rematch", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mp_x_hasresigned", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("mp_x_hasleft", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mp_x_haswon", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mp_youhavewon", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("mp_gamedrawn", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("mp_timeremaining", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mp_x_turn", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mp_yourturn", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("gameover", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("mp_hidechat", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("mp_showchat_nounread", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("mp_showchat_unread1", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mp_showchat_unread2", 24);
                if (var2 != null) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("click_to_quickchat", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("autorespond", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("quickchat_help", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("quickchat_help_title", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("quickchat_shortcut_help,0", 24);
                if (var2 != null) {
                  mg.field_a[0] = PcmResampler.a(123, var2);
                }
                var2 = vj.a("quickchat_shortcut_help,1", 24);
                if (null != var2) {
                  mg.field_a[1] = PcmResampler.a(125, var2);
                }
                var2 = vj.a("quickchat_shortcut_help,2", 24);
                if (null != var2) {
                  mg.field_a[2] = PcmResampler.a(126, var2);
                }
                var2 = vj.a("quickchat_shortcut_help,3", 24);
                if (null != var2) {
                  mg.field_a[3] = PcmResampler.a(126, var2);
                }
                var2 = vj.a("quickchat_shortcut_help,4", 24);
                if (var2 != null) {
                  mg.field_a[4] = PcmResampler.a(122, var2);
                }
                var2 = vj.a("quickchat_shortcut_help,5", 24);
                if (null != var2) {
                  mg.field_a[5] = PcmResampler.a(126, var2);
                }
                var2 = vj.a("quickchat_shortcut_keys,0", 24);
                if (var2 != null) {
                  vj.field_j[0] = PcmResampler.a(123, var2);
                }
                var2 = vj.a("quickchat_shortcut_keys,1", 24);
                if (null != var2) {
                  vj.field_j[1] = PcmResampler.a(122, var2);
                }
                var2 = vj.a("quickchat_shortcut_keys,2", 24);
                if (var2 != null) {
                  vj.field_j[2] = PcmResampler.a(125, var2);
                }
                var2 = vj.a("quickchat_shortcut_keys,3", 24);
                if (var2 != null) {
                  vj.field_j[3] = PcmResampler.a(125, var2);
                }
                var2 = vj.a("quickchat_shortcut_keys,4", 24);
                if (null != var2) {
                  vj.field_j[4] = PcmResampler.a(122, var2);
                }
                var2 = vj.a("quickchat_shortcut_keys,5", 24);
                if (null != var2) {
                  vj.field_j[5] = PcmResampler.a(125, var2);
                }
                var2 = vj.a("keychar_the_character_under_questionmark", 24);
                if (var2 != null) {
                  HostileSpawn.decodeCp1252Byte(3, var2[0]);
                }
                var2 = vj.a("rating_noratings", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("rating_rating", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("rating_played", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("rating_won", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("rating_lost", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("rating_drawn", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("benefits_fullscreen", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("benefits_noadverts", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("benefits_price", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("members_expansion_benefits,0", 24);
                if (var2 != null) {
                  TextHotspotBounds.field_n[0] = PcmResampler.a(125, var2);
                }
                var2 = vj.a("members_expansion_benefits,1", 24);
                if (null != var2) {
                  TextHotspotBounds.field_n[1] = PcmResampler.a(127, var2);
                }
                var2 = vj.a("members_expansion_benefits,2", 24);
                if (null != var2) {
                  TextHotspotBounds.field_n[2] = PcmResampler.a(122, var2);
                }
                var2 = vj.a("members_expansion_price_top", 24);
                if (null != var2) {
                  FullscreenFocusCanvas.field_b = PcmResampler.a(123, var2);
                }
                var2 = vj.a("members_expansion_price_bottom", 24);
                if (null != var2) {
                  ArchiveSourceManager.field_m = PcmResampler.a(123, var2);
                }
                var2 = vj.a("reconnect_lost_seq,0", 24);
                if (var2 != null) {
                  AccountNameAvailabilityValidator.field_p[0] = PcmResampler.a(127, var2);
                }
                var2 = vj.a("reconnect_lost_seq,1", 24);
                if (var2 != null) {
                  AccountNameAvailabilityValidator.field_p[1] = PcmResampler.a(124, var2);
                }
                var2 = vj.a("reconnect_lost_seq,2", 24);
                if (null != var2) {
                  AccountNameAvailabilityValidator.field_p[2] = PcmResampler.a(124, var2);
                }
                var2 = vj.a("reconnect_lost_seq,3", 24);
                if (null != var2) {
                  AccountNameAvailabilityValidator.field_p[3] = PcmResampler.a(124, var2);
                }
                var2 = vj.a("reconnect_lost", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("reconnect_restored", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("reconnect_please_check", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("reconnect_wait", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("reconnect_retry", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("reconnect_resume", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("reconnect_or", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("reconnect_exitfs", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("reconnect_exitfs_quit", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("reconnect_quit", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("reconnect_check_fs", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("reconnect_check_nonfs", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("fs_accept_beforeaccept", 24);
                if (var2 != null) {
                  ArchiveSourceManager.field_e = PcmResampler.a(124, var2);
                }
                var2 = vj.a("fs_button_accept", 24);
                if (null != var2) {
                  ValidationStatusWidget.field_X = PcmResampler.a(125, var2);
                }
                var2 = vj.a("fs_accept_afteraccept", 24);
                if (null != var2) {
                  ve.field_d = PcmResampler.a(124, var2);
                }
                var2 = vj.a("fs_button_cancel", 24);
                if (null != var2) {
                  AsyncUrlDownload.field_i = PcmResampler.a(125, var2);
                }
                var2 = vj.a("fs_accept_aftercancel", 24);
                if (var2 != null) {
                  an.field_f = PcmResampler.a(123, var2);
                }
                var2 = vj.a("fs_accept_countdown_sing", 24);
                if (null != var2) {
                  ImageProducerRasterBuffer.field_l = PcmResampler.a(125, var2);
                }
                var2 = vj.a("fs_accept_countdown_pl", 24);
                if (null != var2) {
                  jc.field_d = PcmResampler.a(123, var2);
                }
                var2 = vj.a("fs_nonmember", 24);
                if (var2 != null) {
                  ne.field_p = PcmResampler.a(123, var2);
                }
                var2 = vj.a("fs_button_close", 24);
                if (null != var2) {
                  IsaacGenerator.field_n = PcmResampler.a(125, var2);
                }
                var2 = vj.a("fs_button_members", 24);
                if (null != var2) {
                  lh.field_c = PcmResampler.a(124, var2);
                }
                var2 = vj.a("fs_unavailable", 24);
                if (null != var2) {
                  kc.field_e = PcmResampler.a(127, var2);
                }
                var2 = vj.a("fs_unavailable_try_signed_applet", 24);
                if (null != var2) {
                  he.field_z = PcmResampler.a(127, var2);
                }
                var2 = vj.a("fs_focus", 24);
                if (var2 != null) {
                  ha.field_y = PcmResampler.a(124, var2);
                }
                var2 = vj.a("fs_focus_or_resolution", 24);
                if (var2 != null) {
                  ByteStorage.field_b = PcmResampler.a(125, var2);
                }
                var2 = vj.a("fs_timeout", 24);
                if (null != var2) {
                  InteractiveWidget.field_y = PcmResampler.a(123, var2);
                }
                var2 = vj.a("fs_button_tryagain", 24);
                if (null != var2) {
                  hh.field_c = PcmResampler.a(123, var2);
                }
                var2 = vj.a("graphics_ui_fs_countdown", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mb_caption_title", 24);
                if (null != var2) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mb_including_gamename", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mb_full_access_1", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("mb_full_access_2", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mb_achievement_count_1", 24);
                if (var2 != null) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("mb_achievement_count_2", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mb_exclusive_1", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("mb_exclusive_2", 24);
                if (var2 != null) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("me_extra_benefits", 24);
                if (var2 != null) {
                  eb.field_f = PcmResampler.a(126, var2);
                }
                var2 = vj.a("hs_friend_tip", 24);
                if (null != var2) {
                  MusicPatchEnvelope.field_a = PcmResampler.a(125, var2);
                }
                var2 = vj.a("hs_friend_tip_multi", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("hs_mode_name,0", 24);
                if (null != var2) {
                  m.field_m[0] = PcmResampler.a(127, var2);
                }
                var2 = vj.a("hs_mode_name,1", 24);
                if (var2 != null) {
                  m.field_m[1] = PcmResampler.a(124, var2);
                }
                var2 = vj.a("hs_mode_name,2", 24);
                if (null != var2) {
                  m.field_m[2] = PcmResampler.a(124, var2);
                }
                var2 = vj.a("rating_mode_name,0", 24);
                if (null != var2) {
                  ib.field_b[0] = PcmResampler.a(124, var2);
                }
                var2 = vj.a("rating_mode_name,1", 24);
                if (null != var2) {
                  ib.field_b[1] = PcmResampler.a(122, var2);
                }
                var2 = vj.a("rating_mode_long_name,0", 24);
                if (null != var2) {
                  AlphaWidgetContainer.field_I[0] = PcmResampler.a(125, var2);
                }
                var2 = vj.a("rating_mode_long_name,1", 24);
                if (null != var2) {
                  AlphaWidgetContainer.field_I[1] = PcmResampler.a(127, var2);
                }
                var2 = vj.a("graphics_config_fixed_size", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("graphics_config_resizable", 24);
                if (null != var2) {
                  PcmResampler.a(125, var2);
                }
                var2 = vj.a("graphics_config_fullscreen", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("graphics_config_done", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("graphics_config_apply", 24);
                if (null != var2) {
                  PcmResampler.a(122, var2);
                }
                var2 = vj.a("graphics_config_title", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("graphics_config_instruction", 24);
                if (null != var2) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("graphics_config_need_memory", 24);
                if (null != var2) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("pleasewait_dotdotdot", 24);
                if (null != var2) {
                  FullscreenNoticeType.field_h = PcmResampler.a(124, var2);
                }
                var2 = vj.a("serviceunavailable", 24);
                if (var2 != null) {
                  MouseInput.field_c = PcmResampler.a(125, var2);
                }
                var2 = vj.a("createtouse", 24);
                if (var2 != null) {
                  u.field_a = PcmResampler.a(127, var2);
                }
                var2 = vj.a("achievementsoffline", 24);
                if (var2 != null) {
                  PcmResampler.a(127, var2);
                }
                var2 = vj.a("warning", 24);
                if (var2 != null) {
                  PcmResampler.a(124, var2);
                }
                var2 = vj.a("DEFAULT_PLAYER_NAME", 24);
                if (var2 != null) {
                  vg.field_g = PcmResampler.a(123, var2);
                }
                var2 = vj.a("mustlogin1", 24);
                if (null != var2) {
                  PcmResampler.a(123, var2);
                }
                var2 = vj.a("mustlogin2,1", 24);
                if (var2 != null) {
                  MouseWheelInput.field_c[1] = PcmResampler.a(124, var2);
                }
                var2 = vj.a("mustlogin2,2", 24);
                if (null != var2) {
                  MouseWheelInput.field_c[2] = PcmResampler.a(125, var2);
                }
                var2 = vj.a("mustlogin2,3", 24);
                if (var2 != null) {
                  MouseWheelInput.field_c[3] = PcmResampler.a(127, var2);
                }
                var2 = vj.a("mustlogin2,4", 24);
                if (null != var2) {
                  MouseWheelInput.field_c[4] = PcmResampler.a(125, var2);
                }
                var2 = vj.a("mustlogin2,5", 24);
                if (null != var2) {
                  MouseWheelInput.field_c[5] = PcmResampler.a(123, var2);
                }
                var2 = vj.a("mustlogin2,6", 24);
                if (null != var2) {
                  MouseWheelInput.field_c[6] = PcmResampler.a(127, var2);
                }
                var2 = vj.a("mustlogin2,7", 24);
                if (null != var2) {
                  MouseWheelInput.field_c[7] = PcmResampler.a(122, var2);
                }
                var2 = vj.a("mustlogin3,1", 24);
                if (var2 != null) {
                  bm.field_a[1] = PcmResampler.a(123, var2);
                }
                var2 = vj.a("mustlogin3,2", 24);
                if (var2 != null) {
                  bm.field_a[2] = PcmResampler.a(126, var2);
                }
                var2 = vj.a("mustlogin3,3", 24);
                if (null != var2) {
                  bm.field_a[3] = PcmResampler.a(126, var2);
                }
                var2 = vj.a("mustlogin3,4", 24);
                if (null != var2) {
                  bm.field_a[4] = PcmResampler.a(127, var2);
                }
                var2 = vj.a("mustlogin3,5", 24);
                if (var2 != null) {
                  bm.field_a[5] = PcmResampler.a(127, var2);
                }
                var2 = vj.a("mustlogin3,6", 24);
                if (null != var2) {
                  bm.field_a[6] = PcmResampler.a(122, var2);
                }
                var2 = vj.a("mustlogin3,7", 24);
                if (var2 != null) {
                  bm.field_a[7] = PcmResampler.a(124, var2);
                }
                var2 = vj.a("discard", 24);
                if (var2 != null) {
                  ch.field_d = PcmResampler.a(123, var2);
                }
                var2 = vj.a("mustlogin4,1", 24);
                if (null != var2) {
                  hg.field_b[1] = PcmResampler.a(125, var2);
                }
                var2 = vj.a("mustlogin4,2", 24);
                if (var2 != null) {
                  hg.field_b[2] = PcmResampler.a(122, var2);
                }
                var2 = vj.a("mustlogin4,3", 24);
                if (null != var2) {
                  hg.field_b[3] = PcmResampler.a(125, var2);
                }
                var2 = vj.a("mustlogin4,4", 24);
                if (var2 != null) {
                  hg.field_b[4] = PcmResampler.a(127, var2);
                }
                var2 = vj.a("mustlogin4,5", 24);
                if (var2 != null) {
                  hg.field_b[5] = PcmResampler.a(123, var2);
                }
                var2 = vj.a("mustlogin4,6", 24);
                if (null != var2) {
                  hg.field_b[6] = PcmResampler.a(122, var2);
                }
                var2 = vj.a("mustlogin4,7", 24);
                if (null != var2) {
                  hg.field_b[7] = PcmResampler.a(127, var2);
                }
                var2 = vj.a("mustlogin_notloggedin", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                var2 = vj.a("mustlogin_alternate,1", 24);
                if (null != var2) {
                  ti.field_a[1] = PcmResampler.a(127, var2);
                }
                var2 = vj.a("mustlogin_alternate,2", 24);
                if (null != var2) {
                  ti.field_a[2] = PcmResampler.a(124, var2);
                }
                var2 = vj.a("mustlogin_alternate,3", 24);
                if (null != var2) {
                  ti.field_a[3] = PcmResampler.a(126, var2);
                }
                var2 = vj.a("mustlogin_alternate,4", 24);
                if (null != var2) {
                  ti.field_a[4] = PcmResampler.a(123, var2);
                }
                var2 = vj.a("mustlogin_alternate,5", 24);
                if (var2 != null) {
                  ti.field_a[5] = PcmResampler.a(125, var2);
                }
                var2 = vj.a("mustlogin_alternate,6", 24);
                if (null != var2) {
                  ti.field_a[6] = PcmResampler.a(126, var2);
                }
                var2 = vj.a("mustlogin_alternate,7", 24);
                if (null != var2) {
                  ti.field_a[7] = PcmResampler.a(122, var2);
                }
                var2 = vj.a("subscription_cost_monthly,0", 24);
                if (var2 != null) {
                  LoginPanel.field_E[0] = PcmResampler.a(123, var2);
                }
                var2 = vj.a("subscription_cost_monthly,1", 24);
                if (var2 != null) {
                  LoginPanel.field_E[1] = PcmResampler.a(125, var2);
                }
                var2 = vj.a("subscription_cost_monthly,2", 24);
                if (null != var2) {
                  LoginPanel.field_E[2] = PcmResampler.a(124, var2);
                }
                var2 = vj.a("subscription_cost_monthly,3", 24);
                if (var2 != null) {
                  LoginPanel.field_E[3] = PcmResampler.a(125, var2);
                }
                var2 = vj.a("subscription_cost_monthly,4", 24);
                if (var2 != null) {
                  LoginPanel.field_E[4] = PcmResampler.a(127, var2);
                }
                var2 = vj.a("subscription_cost_monthly,5", 24);
                if (var2 != null) {
                  LoginPanel.field_E[5] = PcmResampler.a(125, var2);
                }
                var2 = vj.a("subscription_cost_monthly,6", 24);
                if (null != var2) {
                  LoginPanel.field_E[6] = PcmResampler.a(126, var2);
                }
                var2 = vj.a("subscription_cost_monthly,7", 24);
                if (var2 != null) {
                  LoginPanel.field_E[7] = PcmResampler.a(122, var2);
                }
                var2 = vj.a("subscription_cost_monthly,8", 24);
                if (var2 != null) {
                  LoginPanel.field_E[8] = PcmResampler.a(127, var2);
                }
                var2 = vj.a("subscription_cost_monthly,9", 24);
                if (null != var2) {
                  LoginPanel.field_E[9] = PcmResampler.a(124, var2);
                }
                var2 = vj.a("subscription_cost_monthly,10", 24);
                if (var2 != null) {
                  LoginPanel.field_E[10] = PcmResampler.a(127, var2);
                }
                var2 = vj.a("subscription_cost_monthly,11", 24);
                if (var2 != null) {
                  LoginPanel.field_E[11] = PcmResampler.a(125, var2);
                }
                var2 = vj.a("subscription_cost_monthly,12", 24);
                if (null != var2) {
                  LoginPanel.field_E[12] = PcmResampler.a(124, var2);
                }
                var2 = vj.a("sentence_separator", 24);
                if (var2 != null) {
                  PcmResampler.a(126, var2);
                }
                i.field_b = null;
            }
            void run() {
                var3 = HostileSpawn.field_I ? 1 : 0;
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
                  stackIn_2619_0 = (RuntimeException) (var2_ref);
                  stackIn_2619_1 = new StringBuilder().append("dl.Q(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_2620_2 = "null";
                  } else {
                    stackIn_2620_2 = "{...}";
                  }
                  throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_2619_0), ((StringBuilder) (Object) stackIn_2619_1).append(stackIn_2620_2).append(')').toString());
                }
                if (var3 != 0) {
                  stackIn_2628_0 = (!GameAppletShell.field_f);
                  GameAppletShell.field_f = stackIn_2628_0;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    private final void renderVoiceFrames(int param0, int[] param1, MusicPatchNode param2, int param3, int param4, int param5) {
        MidiPcmStream stackIn_24_0 = null;
        boolean stackIn_25_1 = false;
        RuntimeException stackIn_46_0 = null;
        StringBuilder stackIn_46_1 = null;
        String stackIn_47_2 = null;
        StringBuilder stackIn_50_1 = null;
        String stackIn_51_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        RawPcmStream var11 = null;
        int var12 = 0;
        var12 = HostileSpawn.field_I ? 1 : 0;
        try {
          if ((this.field_s.field_C[param2.field_E] & 4) != 0 &&
            param2.field_h < 0) {
            var7_int = this.field_s.field_l[param2.field_E] / AudioOutput.field_g;
            scanLoop1: while (true) {
              var8 = (1048575 + var7_int - param2.field_i) / var7_int;
              if (param5 < var8) {
                if (var12 == 0) {
                  break scanLoop1;
                }
              } else {
                param2.field_A.mixInto(param1, param4, var8);
                param5 = param5 - var8;
                param4 = param4 + var8;
                param2.field_i = param2.field_i + (-1048576 + var8 * var7_int);
              }
              var9 = AudioOutput.field_g / 100;
              var10 = 262144 / var7_int;
              if (var9 > var10) {
                var9 = var10;
              }
              var11 = param2.field_A;
              boolean decompiledSharedTail0 = (0 == this.field_s.field_H[param2.field_E]);
              if (!decompiledSharedTail0) {
                param2.field_A = RawPcmStream.createForSampleStep(param2.field_r, var11.getSampleStepMagnitude(), 0, var11.getPan());
                stackIn_24_0 = this.field_s;
                stackIn_25_1 = !(param2.field_p.field_r[param2.field_z] >= 0);
                ((MidiPcmStream) (Object) stackIn_24_0).applySampleOffset(stackIn_25_1, param2, -115);
                param2.field_A.rampVolume(var9, var11.getTargetVolume());
                decompiledSharedTail0 = (var12 != 0);
              }
              if (decompiledSharedTail0) {
                param2.field_A = RawPcmStream.createForSampleStep(param2.field_r, var11.getSampleStepMagnitude(), var11.getTargetVolume(), var11.getPan());
              }
              if (param2.field_p.field_r[param2.field_z] < 0) {
                param2.field_A.setLoopCount(-1);
              }
              var11.fadeOutAndUnlink(var9);
              var11.mixInto(param1, param4, param0 - param4);
              if (var11.hasRemainingRampFrames()) {
                this.field_q.addChildStream(var11);
              }
              if (var12 == 0) {
                continue;
              }
              break;
            }
            param2.field_i = param2.field_i + param5 * var7_int;
          }
          if (param3 != -1) {
            this.nextChildStream();
          }
          param2.field_A.mixInto(param1, param4, param5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_46_0 = var7;
          stackIn_46_1 = new StringBuilder().append("dl.N(").append(param0).append(',');
          if (param1 == null) {
            stackIn_47_2 = "null";
          } else {
            stackIn_47_2 = "{...}";
          }
          stackIn_50_1 = ((StringBuilder) (Object) stackIn_46_1).append(stackIn_47_2).append(',');
          if (param2 == null) {
            stackIn_51_2 = "null";
          } else {
            stackIn_51_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_46_0), ((StringBuilder) (Object) stackIn_50_1).append(stackIn_51_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final void skipFrames(int param0) {
        int var2_int = 0;
        MusicPatchNode var3 = null;
        int var4 = 0;
        boolean stackIn_6_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var4 = HostileSpawn.field_I ? 1 : 0;
        try {
          this.field_q.skipFrames(param0);
          var3 = (MusicPatchNode) (this.field_t.beginForward(-91));
          while (var3 != null) {
            if (var4 != 0) {
              return;
            }
            stackIn_6_0 = this.field_s.isVoiceInactive((byte) 79, var3);
            boolean decompiledFrameCompleted0 = true;
            if (!stackIn_6_0) {
              var2_int = param0;
              while (var2_int > var3.field_u) {
                this.skipVoiceFrames(var3.field_u, var3, 20891);
                var2_int = var2_int - var3.field_u;
                stackIn_6_0 = this.field_s.updateVoice(var3, var2_int, 0, 31458, (int[]) null);
                if (stackIn_6_0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
              }
              if (decompiledFrameCompleted0) {
                this.skipVoiceFrames(var2_int, var3, 20891);
                var3.field_u = var3.field_u - var2_int;
              }
            }
            var3 = (MusicPatchNode) (this.field_t.nextForward(12684));
            continue;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var2), "dl.D(" + param0 + ')');
        }
    }

    public static void d(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          field_r = null;
          field_o = null;
          field_p = null;
          if (param0 != -1) {
            field_m = (String) null;
          }
          field_m = null;
          field_n = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1), "dl.P(" + param0 + ')');
        }
    }

    final void mixInto(int[] param0, int param1, int param2) {
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        MusicPatchNode var6 = null;
        int var7 = 0;
        var7 = HostileSpawn.field_I ? 1 : 0;
        try {
          this.field_q.mixInto(param0, param1, param2);
          var6 = (MusicPatchNode) (this.field_t.beginForward(-62));
          while (null != var6) {
            if (var7 != 0) {
              return;
            }
            if (!this.field_s.isVoiceInactive((byte) 22, var6) ||
              var7 != 0) {
              var4_int = param1;
              var5 = param2;
              while (true) {
                if (var5 > var6.field_u) {
                  this.renderVoiceFrames(var5 + var4_int, param0, var6, -1, var4_int, var6.field_u);
                  var5 = var5 - var6.field_u;
                  var4_int = var4_int + var6.field_u;
                  if (!this.field_s.updateVoice(var6, var5, var4_int, 31458, param0)) {
                    continue;
                  }
                  break;
                }
                this.renderVoiceFrames(var5 + var4_int, param0, var6, -1, var4_int, var5);
                var6.field_u = var6.field_u - var5;
                break;
              }
            }
            var6 = (MusicPatchNode) (this.field_t.nextForward(12684));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_25_0 = var4;
          stackIn_25_1 = new StringBuilder().append("dl.A(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    MusicPatchPcmStream(MidiPcmStream param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        this.field_t = new IntrusiveDeque();
        this.field_q = new PcmStreamMixer();
        try {
          this.field_s = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("dl.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
        field_p = "GAME COMPLETE";
        field_o = new int[8192];
        field_m = "Return to the lift so you can find a way off the station.";
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
