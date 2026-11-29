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
                ReflectionCheckPacketReader.field_b = param1;
                var2 = InvasionMissionScript.loadNamedMessageData("loginm3", 24);
                if (var2 != null) {
                  DropTargetWidgetContainer.field_H = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("loginm2", 24);
                if (var2 != null) {
                  IntrusiveDequeCursor.field_d = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("loginm1", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("idlemessage20min", 24);
                if (null != var2) {
                  CheckboxWidget.field_G = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("error_js5crc", 24);
                if (null != var2) {
                  ArchiveChecksumErrorResources.field_b = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("error_js5io", 24);
                if (null != var2) {
                  CrossfadingMidiPcmStream.field_A = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("error_js5connect_full", 24);
                if (null != var2) {
                  KeyboardInput.field_g = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("error_js5connect", 24);
                if (var2 != null) {
                  TrackedSoundNode.field_m = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("login_gameupdated", 24);
                if (null != var2) {
                  ConfirmedEmailAvailabilityValidator.field_q = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_unable", 24);
                if (var2 != null) {
                  ArchiveSourceManager.field_g = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_ineligible", 24);
                if (null != var2) {
                  ProgressMessageDialog.field_sb = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("usernameprompt", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("passwordprompt", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("andagainprompt", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("ticketing_read", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("ticketing_ignore", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("ticketing_oneunread", 24);
                if (var2 != null) {
                  InvasionMissionScript.field_u = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("ticketing_xunread", 24);
                if (var2 != null) {
                  AccountRegistrationPanel.field_Q = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("ticketing_gotowebsite", 24);
                if (null != var2) {
                  ShadedMeshRenderer.field_a = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("ticketing_waitingformessages", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_chat_on", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_chat_friends", 24);
                if (param0 >= -68) {
                  MusicPatchPcmStream.clearMusicPatchStreamStatics(102);
                }
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_chat_off", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_chat_lobby", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_chat_public", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_chat_ignore", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_chat_tips", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_chat_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_chat_private", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_x_entered_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_x_joined_your_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_x_entered_other_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_x_left_lobby", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_x_lost_con", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_x_cannot_join_full", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_x_cannot_join_inprogress", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_x_declined_invite", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_x_withdrew_request", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_x_removed", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_x_dropped_out", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_entered_other_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_game_is_full", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_game_has_started", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_you_declined_invite", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_invite_withdrawn", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_request_declined", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_request_withdrawn", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_all_players_have_left", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_lobby_name", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_lobby_rating", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_lobby_friend_add", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_lobby_friend_rm", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_lobby_name_add", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_lobby_name_rm", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_lobby_location", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_gamelist_all_games", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_gamelist_status", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_gamelist_owner", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_gamelist_players", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_gamelist_avg_rating", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_gamelist_options", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_gamelist_elapsed_time", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_play_rated", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_create_unrated", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_options", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_options_whocanjoin", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_options_players", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_options_dontmind", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_options_allow_spectate", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_options_ratedgametype", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("yes", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("no", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_invite_players", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("close", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("add_x_to_friends", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("add_x_to_ignore", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rm_x_from_friends", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rm_x_from_ignore", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("send_pm_to_x", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("send_qc_to_x", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("send_pm", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("invite_accept_xs_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("invite_decline_xs_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("join_xs_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("join_request_xs_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("join_withdraw_request_xs_game", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_gameopt_kick_x_from_this_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_gameopt_withdraw_invite_to_x", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_gameopt_accept_x_into_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_gameopt_reject_x_from_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_gameopt_invite_x_to_game", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("report_x_for_abuse", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unable_to_send_message_password_a", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unable_to_send_message_password_b", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_chat_lobby_show_all", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_chat_lobby_friends_only", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_chat_lobby_friends", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_chat_lobby_hide", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_chat_game_show_all", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_chat_game_friends_only", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_chat_game_friends", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_chat_game_hide", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_chat_pm_show_all", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_chat_pm_friends_only", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_chat_pm_friends", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mu_chat_invisible_and_silent_mode", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("you_have_been_removed_from_xs_game", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("your_rating_is_x", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("you_are_on_x_server", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rated_game", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unrated_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rated_game_tips", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("searching_for_opponent_singular", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("searching_for_opponents_plural", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("find_opponent_singular", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("find_opponents_plural", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rated_game_tips_setup_singular", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rated_game_tips_setup_plural", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("waiting_to_start_hint", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("your_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("game_full", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("join_requests_one", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("join_requests_many", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("xs_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("waiting_for_x_to_start_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("game_options_changed", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("players_x_of_y", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("message_lobby", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("quickchat_lobby", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("message_game", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("message_team", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("quickchat_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("kick", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("inviting_x", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("x_wants_to_join", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("accept", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("reject", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("invite", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("status_concluded", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("status_spectate", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("status_playing", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("status_join", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("status_private", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("status_full", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("players_in_game", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("you_are_invited_to_xs_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("asking_to_join_xs_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("who_can_join", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("you_can_join", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("you_can_ask_to_join", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("you_cannot_join_in_progress", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("you_can_spectate", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("you_can_not_spectate", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("spectate_xs_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("hide_players_in_xs_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("show_players_in_xs_game", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("connecting_to_friend_server_twoline", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("loading", 24);
                if (var2 != null) {
                  Base37AccountNames.field_e = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("offline", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("multiconst_invite_only", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("multiconst_clan", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("multiconst_friends", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("multiconst_similar_rating", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("multiconst_open", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("no_options_available", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("reportabuse", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("presstabtochat", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("pressf10toquickchat", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("dob_chatdisabled", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("dob_enterforchat", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("tab_hidechattemporarily", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("esc_cancelprivatemessage", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("esc_cancelthisline", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("privatequickchat_from_x", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("privatequickchat_to_x", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("privatechat_blankarea_explanation", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("publicchat_unavailable_ratedgame", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("privatechat_friend_offline", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("privatechat_friend_notlisted", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("chatviewscrolledup", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("thisisrunescapeclan", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("thisisrunescapeclan_notowner", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("runescapeclan", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rated_membersonly", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_membersonly", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_1moreratedgame", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_moreratedgames", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_needrating", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_unratedonly", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_notunlocked", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_cannotbecombined1", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_cannotbecombined2", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_playernotmember", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_younotmember", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_playerneedsrating", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_youneedrating", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_playerneedsratedgames", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_youneedratedgames", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_playerneeds1ratedgame", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_youneed1ratedgame", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_playerhasntunlocked", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_youhaventunlocked", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_trychanging1", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_trychanging2", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_needchanging1", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_needchanging2", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_mightchange", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_playersdontqualify", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_playersdontqualify_selectgametab", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_unselectedoptions", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_pleaseselectoption1", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_pleaseselectoption2", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_badnumplayers", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_inviteplayers_or_trychanging1", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_inviteplayers_or_trychanging2", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_novalidcombos", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameopt_pleasetrychanging", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("ra_title", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("ra_mutethisplayer", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("ra_suggestmute", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("ra_intro", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("ra_intro_no_name", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("ra_explanation", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rule_pillar_0", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rule_0_0", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rule_0_1", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rule_0_2", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rule_0_3", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rule_0_4", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rule_0_5", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rule_pillar_1", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rule_1_0", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rule_1_1", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rule_1_2", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rule_1_3", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rule_1_4", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rule_pillar_2", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rule_2_0", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rule_2_1", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rule_2_2", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("createafreeaccount", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("cancel", 24);
                if (var2 != null) {
                  SpriteGeometry.field_C = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("pleaselogintoplay", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("pleaselogin", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("pleaselogin_member", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("invaliduserorpass", 24);
                if (null != var2) {
                  PendingScoreLookup.field_m = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("pleasetryagain", 24);
                if (var2 != null) {
                  CursorNodeHashTable.field_h = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("pleasereenterpass", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("playfreeversion", 24);
                if (var2 != null) {
                  ProgressDialog.field_gb = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("reloadgame", 24);
                if (var2 != null) {
                  ModalDialogUiState.field_b = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("toserverlist", 24);
                if (var2 != null) {
                  LogoMesh.field_N = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("tocustomersupport", 24);
                if (var2 != null) {
                  ArchiveIndex.field_k = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("changedisplayname", 24);
                if (null != var2) {
                  DirectByteStorage.field_j = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("returntohomepage", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("justplay", 24);
                if (null != var2) {
                  ArchiveNetworkClient.field_n = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("justplay_excl", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("login", 24);
                if (var2 != null) {
                  DualLinkNodeHashTable.field_b = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("goback", 24);
                if (null != var2) {
                  DualLinkNode.field_l = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("otheroptions", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("proceed", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("connectingtoserver", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("pleasewait", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("logging_in", 24);
                if (var2 != null) {
                  AccountServiceResult.field_i = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("reconnect", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("backtoerror", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("pleasecheckinternet", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("attemptingtoreconnect", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("connectionlost_reconnecting", 24);
                if (var2 != null) {
                  PendingByteArrayRead.field_h = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("connectionlost_withreason", 24);
                if (var2 != null) {
                  Bzip2State.field_o = PcmResampler.decodeCp1252Bytes(124, var2);
                }
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                var2 = InvasionMissionScript.loadNamedMessageData("passwordverificationrequired", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("invalidpass", 24);
                if (var2 != null) {
                  LinkTextWidgetRenderer.field_i = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("retry", 24);
                if (var2 != null) {
                  ByteArrayPoolSupport.field_f = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("back", 24);
                if (null != var2) {
                  CredentialPayloadWriter.field_d = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("exitfullscreenmode", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("quittowebsite", 24);
                if (null != var2) {
                  AsyncUrlDownload.field_k = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("connectionrestored", 24);
                if (null != var2) {
                  MissionMap.field_l = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("warning_ifyouquit", 24);
                if (null != var2) {
                  PositionalAmbientSoundLoop.field_s = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("warning_ifyouquitorleavepage", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("resubscribe_withoutlosing_fs", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("resubscribe_withoutlosing", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("customersupport_withoutlosing_fs", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("customersupport_withoutlosing", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("js5help_withoutlosing_fs", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("js5help_withoutlosing", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("checkinternet_withoutlosing_fs", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("checkinternet_withoutlosing", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_intro", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_sameaccounttip_unnamed", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("dateofbirthprompt", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("fetchingcountrylist", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("countryprompt", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("countrylisterror", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("theonlypersonalquestions", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_submittingdata", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("check", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_pleasechooseausername", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_usernameblurb", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("checkingavailability", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("checking", 24);
                if (null != var2) {
                  SpriteSheetAndEffectSupport.field_d = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_namealreadytaken", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_sameaccounttip_named", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_nosuggestions", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_alternativelygoback", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_available", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_willnowshowtermsandconditions", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("fetchingterms", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("termserror", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_iagree", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_idisagree", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_pleasescrolldowntoaccept", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_linkaddress", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("openinpopupwindow", 24);
                if (null != var2) {
                  KeyboardInput.field_e = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create", 24);
                if (null != var2) {
                  PendingIntegerArrayRequest.field_i = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_pleasechooseapassword", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_passwordblurb", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_nevergivepassword", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("creatingyouraccount", 24);
                if (var2 != null) {
                  AccountCreationProgress.field_a = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_youmustaccept", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_passwordsdifferent", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_success", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("day", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("month", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("year", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("monthnames,0", 24);
                if (null != var2) {
                  WorldObject.field_g[0] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("monthnames,1", 24);
                if (var2 != null) {
                  WorldObject.field_g[1] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("monthnames,2", 24);
                if (null != var2) {
                  WorldObject.field_g[2] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("monthnames,3", 24);
                if (var2 != null) {
                  WorldObject.field_g[3] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("monthnames,4", 24);
                if (var2 != null) {
                  WorldObject.field_g[4] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("monthnames,5", 24);
                if (var2 != null) {
                  WorldObject.field_g[5] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("monthnames,6", 24);
                if (var2 != null) {
                  WorldObject.field_g[6] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("monthnames,7", 24);
                if (null != var2) {
                  WorldObject.field_g[7] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("monthnames,8", 24);
                if (null != var2) {
                  WorldObject.field_g[8] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("monthnames,9", 24);
                if (null != var2) {
                  WorldObject.field_g[9] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("monthnames,10", 24);
                if (null != var2) {
                  WorldObject.field_g[10] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("monthnames,11", 24);
                if (null != var2) {
                  WorldObject.field_g[11] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_welcome", 24);
                if (var2 != null) {
                  AlphaWidgetContainer.field_K = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_u13_welcome", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_createanaccount", 24);
                if (var2 != null) {
                  ClientContextException.field_f = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_username", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_displayname", 24);
                if (null != var2) {
                  PcmOutputWorker.field_a = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_password", 24);
                if (var2 != null) {
                  MissionMapEditor.field_x = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_password_confirm", 24);
                if (var2 != null) {
                  SectorCacheStore.field_h = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_email", 24);
                if (var2 != null) {
                  PendingHighscoreLookup.field_o = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_email_confirm", 24);
                if (null != var2) {
                  ValidationStatusIcon.field_K = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_age", 24);
                if (null != var2) {
                  ModalDialogHost.field_E = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_u13_email", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_u13_email_confirm", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_dob", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_country", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_alternatives_header", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_alternatives_select", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_suggestions", 24);
                if (null != var2) {
                  AccountRequestState.field_b = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_more_suggestions", 24);
                if (null != var2) {
                  HighscoreSubmissionAndContactSupport.field_h = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_select_alternative", 24);
                if (null != var2) {
                  ArchiveProvider.field_b = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_optin_news", 24);
                if (var2 != null) {
                  PendingAchievementScoreLookup.field_o = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_agreeterms", 24);
                if (var2 != null) {
                  DebouncedFieldValidator.field_e = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_u13terms", 24);
                if (null != var2) {
                  AccountRequestIdentifier.field_a = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("login_username_email", 24);
                if (var2 != null) {
                  KeyboardInput.field_b = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("login_username", 24);
                if (null != var2) {
                  ProgressMessageDialog.field_nb = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("login_email", 24);
                if (var2 != null) {
                  DualLinkNode.field_k = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("login_username_tooltip", 24);
                if (null != var2) {
                  EntityMovementAndScoreRequests.field_n = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("login_password_tooltip", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("login_login_tooltip", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("login_create_tooltip", 24);
                if (var2 != null) {
                  MembershipExpansionPanel.field_x = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("login_justplay_tooltip", 24);
                if (var2 != null) {
                  SavedRasterState.field_l = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("login_back_tooltip", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("login_no_displayname", 24);
                if (var2 != null) {
                  LoginCredentialKind.field_d = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_username_tooltip", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_username_hint", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_displayname_tooltip", 24);
                if (null != var2) {
                  LogoMeshMaterial.field_g = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_displayname_hint", 24);
                if (null != var2) {
                  AccountTextAndPasswordRules.field_f = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_password_tooltip", 24);
                if (var2 != null) {
                  EntityMovementAndScoreRequests.field_m = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_password_hint", 24);
                if (null != var2) {
                  MissionMusicFader.field_w = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_password_confirm_tooltip", 24);
                if (null != var2) {
                  ThemedButtonRenderer.field_x = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_email_tooltip", 24);
                if (null != var2) {
                  ModalDialog.field_M = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_email_confirm_tooltip", 24);
                if (null != var2) {
                  PasswordValidator.field_u = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_age_tooltip", 24);
                if (null != var2) {
                  AccountRequestIdentifier.field_h = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_optin_news_tooltip", 24);
                if (var2 != null) {
                  MissionScript.field_b = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_u13_email_tooltip", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_u13_email_confirm_tooltip", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_dob_tooltip", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_country_tooltip", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_optin_tooltip", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_continue", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_username_unavailable", 24);
                if (var2 != null) {
                  AccountNameNormalizationSupport.field_f = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_username_available", 24);
                if (null != var2) {
                  SecondaryNodeDequeIterator.field_a = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_alert_namelength", 24);
                if (null != var2) {
                  PendingAchievementScoreLookup.field_n = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_alert_namechars", 24);
                if (var2 != null) {
                  BinarySubmissionAndPickupResources.field_e = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_alert_nameleadingspace", 24);
                if (null != var2) {
                  DualLinkDeque.field_g = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_alert_doublespace", 24);
                if (null != var2) {
                  TextHotspotBounds.field_k = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_alert_passchars", 24);
                if (null != var2) {
                  RadialSelectorWidget.field_R = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_alert_passrepeated", 24);
                if (var2 != null) {
                  PendingByteArrayRead.field_i = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_alert_passlength", 24);
                if (null != var2) {
                  DelayedPacket.field_k = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_alert_passcontainsname", 24);
                if (null != var2) {
                  MeshFaceBucketsAndSoundEffects.field_e = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_alert_passcontainsemail", 24);
                if (var2 != null) {
                  CredentialPayloadWriter.field_c = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_alert_passcontainsname_partial", 24);
                if (null != var2) {
                  StartupLogoAndProgressDisplay.field_c = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_alert_checkname", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_alert_invalidemail", 24);
                if (var2 != null) {
                  CipherPacketBuffer.field_z = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_alert_email_unavailable", 24);
                if (var2 != null) {
                  AgeValidator.field_r = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_alert_invaliddate", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_alert_invalidage", 24);
                if (var2 != null) {
                  SpriteLoadingAndHighscoreSupport.field_a = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_alert_yearrange", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_alert_mismatch", 24);
                if (var2 != null) {
                  SceneryObject.field_Q = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_passwordvalid", 24);
                if (null != var2) {
                  Base37AccountNames.field_b = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_emailvalid", 24);
                if (var2 != null) {
                  DisplayMode.field_g = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("create_account_success", 24);
                if (null != var2) {
                  CheckboxWidget.field_J = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("invalid_name", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("cannot_add_yourself", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unable_to_add_friend", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unable_to_add_ignore", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unable_to_delete_friend", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unable_to_delete_ignore", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("friendlistfull", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("friendlistdupe", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("friendnotfound", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("ignorelistfull", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("ignorelistdupe", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("ignorenotfound", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("removeignorefirst", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("removefriendfirst", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("enterfriend_add", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("enterfriend_del", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("enterignore_add", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("enterignore_del", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("text_removed_from_game", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("text_lobby_pleaselogin_free", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("opengl", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("sse", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("purejava", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("waitingfor_graphics", 24);
                if (var2 != null) {
                  PendingServerRequest.field_h = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("waitingfor_models", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("waitingfor_fonts", 24);
                if (null != var2) {
                  MenuWidgetNode.field_r = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("waitingfor_soundeffects", 24);
                if (var2 != null) {
                  CorrectedClientClock.field_c = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("waitingfor_music", 24);
                if (var2 != null) {
                  SoundCache.field_g = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("waitingfor_instruments", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("waitingfor_levels", 24);
                if (null != var2) {
                  ProgressMessageDialog.field_rb = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("waitingfor_extradata", 24);
                if (null != var2) {
                  ProgressMessageDialog.field_qb = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("waitingfor_languages", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("waitingfor_textures", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("waitingfor_animations", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("loading_graphics", 24);
                if (null != var2) {
                  WeightedCacheEntry.field_r = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("loading_models", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("loading_fonts", 24);
                if (var2 != null) {
                  FrameTimer.field_a = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("loading_soundeffects", 24);
                if (null != var2) {
                  PanelTextWidgetRenderer.field_v = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("loading_music", 24);
                if (null != var2) {
                  GzipDecompressor.field_i = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("loading_instruments", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("loading_levels", 24);
                if (null != var2) {
                  MouseInput.field_f = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("loading_extradata", 24);
                if (var2 != null) {
                  PositionalAmbientSoundLoop.field_j = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("loading_languages", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("loading_textures", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("loading_animations", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unpacking_graphics", 24);
                if (var2 != null) {
                  EditableTextField.field_H = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unpacking_models", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unpacking_soundeffects", 24);
                if (var2 != null) {
                  QuickChatPhraseArchive.field_e = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unpacking_music", 24);
                if (var2 != null) {
                  DestructibleTileSupport.field_a = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unpacking_levels", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unpacking_languages", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unpacking_animations", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unpacking_toolkit", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("instructions", 24);
                if (var2 != null) {
                  AchievementNamesAndMissionText.field_d = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("tutorial", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("playtutorial", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("sound_colon", 24);
                if (null != var2) {
                  WidgetTheme.field_q = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("music_colon", 24);
                if (var2 != null) {
                  ArchiveIndex.field_s = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("fullscreen", 24);
                if (null != var2) {
                  GzipDecompressor.field_e = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("screensize", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("highscores", 24);
                if (null != var2) {
                  NanoFrameTimer.field_h = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rankings", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("achievements", 24);
                if (var2 != null) {
                  NightmareMissionScript.field_E = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("achievementsthisgame", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("achievementsthissession", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("watchintroduction", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("quit", 24);
                if (null != var2) {
                  TextHotspotBounds.field_h = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("login_createaccount", 24);
                if (var2 != null) {
                  IntrusiveNodeHashTable.field_d = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("tohighscores", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("returntomainmenu", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("returntopausemenu", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("returntooptionsmenu_notpaused", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mainmenu", 24);
                if (var2 != null) {
                  TileLightingAndMenuResources.field_d = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("pausemenu", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("optionsmenu_notpaused", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("menu", 24);
                if (null != var2) {
                  ArchiveNetworkClient.field_o = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("selectlevel", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("nextlevel", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("startgame", 24);
                if (var2 != null) {
                  NanoFrameTimer.field_l = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("newgame", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("resumegame", 24);
                if (null != var2) {
                  CorrectedClientClock.field_d = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("resumetutorial", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("skip", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("skiptutorial", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("skipending", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("restartlevel", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("endtest", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("endgame", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("endtutorial", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("ok", 24);
                if (null != var2) {
                  GzipDecompressor.field_h = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("on", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("off", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("previous", 24);
                if (var2 != null) {
                  DualLinkDeque.field_d = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("prev", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("next", 24);
                if (var2 != null) {
                  AsyncUrlDownload.field_p = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("graphics_colon", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("hotseatmultiplayer", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("entermultiplayerlobby", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("singleplayergame", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("returntogame", 24);
                if (null != var2) {
                  DualLinkDeque.field_h = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("endgameresign", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("offerdraw", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("canceldraw", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("acceptdraw", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("resign", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("returntolobby", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("cont", 24);
                if (null != var2) {
                  FullscreenNoticeType.field_e = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("continue_spectating", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("messages", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("graphics_fastest", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("graphics_medium", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("graphics_best", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("graphics_directx", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("graphics_opengl", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("graphics_java", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("graphics_quality_high", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("graphics_quality_low", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("graphics_mode", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("graphics_quality", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mode", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("quality", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("keys", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("objective", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("currentobjective", 24);
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("pressescforpausemenu", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("pressescforpausemenuortoskiptutorial", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("pressescforoptionsmenu_doesntpause", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("pressescforoptionsmenu_doesntpause_short", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("powerups", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("latestlevel_suffix", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unreachedlevel_name", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unreachedlevel_cannotplayreason", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unreachedlevel_cannotplayreason_shorter", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unreachedworld_cannotplayreason", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("memberslevel_name", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("memberslevel_cannotplayreason", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("membersworld_cannotplayreason", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unreachedlevel_createtip", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unreachedlevel_createtip_line1", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unreachedlevel_createtip_line2", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("unreachedlevel_logintip", 24);
                if (null != var2) {
                  TextIdentifierCredentials.field_i = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("memberslevel_logintip", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("displayname_none", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("levelxofy1", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("levelxofy2", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("levelxofy", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("ingame_level", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mouseoveranicon", 24);
                if (null != var2) {
                  PendingScoreSubmission.field_i = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("notyetachieved", 24);
                if (null != var2) {
                  GameCanvas.field_j = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("achieved", 24);
                if (null != var2) {
                  RadialSelectorWidget.field_N = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("orbpoints", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("orbcoins", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("orbpoints_colon", 24);
                if (var2 != null) {
                  AccountValidationAndPacketSupport.field_b = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("orbcoins_colon", 24);
                if (var2 != null) {
                  MatchingFieldValidator.field_v = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("achieved_colon_description", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("secretachievement", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("no_highscores", 24);
                if (var2 != null) {
                  VolumeRampingMidiPcmStream.field_X = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("hs_name", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("hs_level", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("hs_fromlevel", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("hs_tolevel", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("hs_score", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("hs_end", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("ingame_score", 24);
                if (null != var2) {
                  TormentMissionScript.field_j = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("score_colon", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_leavegame", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_offerrematch", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_offerrematch_unrated", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_acceptrematch", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_acceptrematch_unrated", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_cancelrematch", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_cancelrematch_unrated", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_rematchnewgame", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_rematchnewgame_unrated", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_x_wantstodraw", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_x_offersrematch", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_x_offersrematch_unrated", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_youofferrematch", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_youofferrematch_unrated", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_youofferdraw", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_youresigned", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_youresigned_rematch", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_x_hasresignedandleft", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_x_hasresigned_rematch", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_x_hasresigned", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_x_hasleft", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_x_haswon", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_youhavewon", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_gamedrawn", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_timeremaining", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_x_turn", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_yourturn", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("gameover", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_hidechat", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_showchat_nounread", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_showchat_unread1", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mp_showchat_unread2", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("click_to_quickchat", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("autorespond", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("quickchat_help", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("quickchat_help_title", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("quickchat_shortcut_help,0", 24);
                if (var2 != null) {
                  SpriteSheetAndEffectSupport.field_a[0] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("quickchat_shortcut_help,1", 24);
                if (null != var2) {
                  SpriteSheetAndEffectSupport.field_a[1] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("quickchat_shortcut_help,2", 24);
                if (null != var2) {
                  SpriteSheetAndEffectSupport.field_a[2] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("quickchat_shortcut_help,3", 24);
                if (null != var2) {
                  SpriteSheetAndEffectSupport.field_a[3] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("quickchat_shortcut_help,4", 24);
                if (var2 != null) {
                  SpriteSheetAndEffectSupport.field_a[4] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("quickchat_shortcut_help,5", 24);
                if (null != var2) {
                  SpriteSheetAndEffectSupport.field_a[5] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("quickchat_shortcut_keys,0", 24);
                if (var2 != null) {
                  InvasionMissionScript.field_j[0] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("quickchat_shortcut_keys,1", 24);
                if (null != var2) {
                  InvasionMissionScript.field_j[1] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("quickchat_shortcut_keys,2", 24);
                if (var2 != null) {
                  InvasionMissionScript.field_j[2] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("quickchat_shortcut_keys,3", 24);
                if (var2 != null) {
                  InvasionMissionScript.field_j[3] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("quickchat_shortcut_keys,4", 24);
                if (null != var2) {
                  InvasionMissionScript.field_j[4] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("quickchat_shortcut_keys,5", 24);
                if (null != var2) {
                  InvasionMissionScript.field_j[5] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("keychar_the_character_under_questionmark", 24);
                if (var2 != null) {
                  HostileSpawn.decodeCp1252Byte(3, var2[0]);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rating_noratings", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rating_rating", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rating_played", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rating_won", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rating_lost", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rating_drawn", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("benefits_fullscreen", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("benefits_noadverts", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("benefits_price", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("members_expansion_benefits,0", 24);
                if (var2 != null) {
                  TextHotspotBounds.field_n[0] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("members_expansion_benefits,1", 24);
                if (null != var2) {
                  TextHotspotBounds.field_n[1] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("members_expansion_benefits,2", 24);
                if (null != var2) {
                  TextHotspotBounds.field_n[2] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("members_expansion_price_top", 24);
                if (null != var2) {
                  FullscreenFocusCanvas.field_b = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("members_expansion_price_bottom", 24);
                if (null != var2) {
                  ArchiveSourceManager.field_m = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("reconnect_lost_seq,0", 24);
                if (var2 != null) {
                  AccountNameAvailabilityValidator.field_p[0] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("reconnect_lost_seq,1", 24);
                if (var2 != null) {
                  AccountNameAvailabilityValidator.field_p[1] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("reconnect_lost_seq,2", 24);
                if (null != var2) {
                  AccountNameAvailabilityValidator.field_p[2] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("reconnect_lost_seq,3", 24);
                if (null != var2) {
                  AccountNameAvailabilityValidator.field_p[3] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("reconnect_lost", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("reconnect_restored", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("reconnect_please_check", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("reconnect_wait", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("reconnect_retry", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("reconnect_resume", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("reconnect_or", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("reconnect_exitfs", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("reconnect_exitfs_quit", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("reconnect_quit", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("reconnect_check_fs", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("reconnect_check_nonfs", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("fs_accept_beforeaccept", 24);
                if (var2 != null) {
                  ArchiveSourceManager.field_e = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("fs_button_accept", 24);
                if (null != var2) {
                  ValidationStatusWidget.field_X = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("fs_accept_afteraccept", 24);
                if (null != var2) {
                  LeaderboardRankingState.field_d = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("fs_button_cancel", 24);
                if (null != var2) {
                  AsyncUrlDownload.field_i = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("fs_accept_aftercancel", 24);
                if (var2 != null) {
                  BreachMissionScript.field_f = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("fs_accept_countdown_sing", 24);
                if (null != var2) {
                  ImageProducerRasterBuffer.field_l = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("fs_accept_countdown_pl", 24);
                if (null != var2) {
                  MeshFaceBucketsAndSoundEffects.field_d = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("fs_nonmember", 24);
                if (var2 != null) {
                  PendingIntegerRecordUpdate.field_p = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("fs_button_close", 24);
                if (null != var2) {
                  IsaacGenerator.field_n = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("fs_button_members", 24);
                if (null != var2) {
                  AchievementPagesAndMeshScratch.field_c = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("fs_unavailable", 24);
                if (null != var2) {
                  ClientContextException.field_e = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("fs_unavailable_try_signed_applet", 24);
                if (null != var2) {
                  MissionMusicFader.field_z = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("fs_focus", 24);
                if (var2 != null) {
                  StatefulWidgetRenderer.field_y = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("fs_focus_or_resolution", 24);
                if (var2 != null) {
                  ByteStorage.field_b = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("fs_timeout", 24);
                if (null != var2) {
                  InteractiveWidget.field_y = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("fs_button_tryagain", 24);
                if (null != var2) {
                  OverlayMenuAndArchiveSetup.field_c = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("graphics_ui_fs_countdown", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mb_caption_title", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mb_including_gamename", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mb_full_access_1", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mb_full_access_2", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mb_achievement_count_1", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mb_achievement_count_2", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mb_exclusive_1", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mb_exclusive_2", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("me_extra_benefits", 24);
                if (var2 != null) {
                  ClientAwtAndPacketSupport.field_f = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("hs_friend_tip", 24);
                if (null != var2) {
                  MusicPatchEnvelope.field_a = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("hs_friend_tip_multi", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("hs_mode_name,0", 24);
                if (null != var2) {
                  PendingBinarySubmission.field_m[0] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("hs_mode_name,1", 24);
                if (var2 != null) {
                  PendingBinarySubmission.field_m[1] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("hs_mode_name,2", 24);
                if (null != var2) {
                  PendingBinarySubmission.field_m[2] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rating_mode_name,0", 24);
                if (null != var2) {
                  LoginPanelAndScoreState.field_b[0] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rating_mode_name,1", 24);
                if (null != var2) {
                  LoginPanelAndScoreState.field_b[1] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rating_mode_long_name,0", 24);
                if (null != var2) {
                  AlphaWidgetContainer.field_I[0] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("rating_mode_long_name,1", 24);
                if (null != var2) {
                  AlphaWidgetContainer.field_I[1] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("graphics_config_fixed_size", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("graphics_config_resizable", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("graphics_config_fullscreen", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("graphics_config_done", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("graphics_config_apply", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("graphics_config_title", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("graphics_config_instruction", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("graphics_config_need_memory", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("pleasewait_dotdotdot", 24);
                if (null != var2) {
                  FullscreenNoticeType.field_h = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("serviceunavailable", 24);
                if (var2 != null) {
                  MouseInput.field_c = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("createtouse", 24);
                if (var2 != null) {
                  LogoMeshMaterial.field_a = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("achievementsoffline", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("warning", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("DEFAULT_PLAYER_NAME", 24);
                if (var2 != null) {
                  AccountTextAndPasswordRules.field_g = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin1", 24);
                if (null != var2) {
                  PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin2,1", 24);
                if (var2 != null) {
                  MouseWheelInput.field_c[1] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin2,2", 24);
                if (null != var2) {
                  MouseWheelInput.field_c[2] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin2,3", 24);
                if (var2 != null) {
                  MouseWheelInput.field_c[3] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin2,4", 24);
                if (null != var2) {
                  MouseWheelInput.field_c[4] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin2,5", 24);
                if (null != var2) {
                  MouseWheelInput.field_c[5] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin2,6", 24);
                if (null != var2) {
                  MouseWheelInput.field_c[6] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin2,7", 24);
                if (null != var2) {
                  MouseWheelInput.field_c[7] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin3,1", 24);
                if (var2 != null) {
                  FieldValidationStatus.field_a[1] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin3,2", 24);
                if (var2 != null) {
                  FieldValidationStatus.field_a[2] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin3,3", 24);
                if (null != var2) {
                  FieldValidationStatus.field_a[3] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin3,4", 24);
                if (null != var2) {
                  FieldValidationStatus.field_a[4] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin3,5", 24);
                if (var2 != null) {
                  FieldValidationStatus.field_a[5] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin3,6", 24);
                if (null != var2) {
                  FieldValidationStatus.field_a[6] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin3,7", 24);
                if (var2 != null) {
                  FieldValidationStatus.field_a[7] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("discard", 24);
                if (var2 != null) {
                  AudioPresetFader.field_d = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin4,1", 24);
                if (null != var2) {
                  CredentialPayloadWriter.field_b[1] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin4,2", 24);
                if (var2 != null) {
                  CredentialPayloadWriter.field_b[2] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin4,3", 24);
                if (null != var2) {
                  CredentialPayloadWriter.field_b[3] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin4,4", 24);
                if (var2 != null) {
                  CredentialPayloadWriter.field_b[4] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin4,5", 24);
                if (var2 != null) {
                  CredentialPayloadWriter.field_b[5] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin4,6", 24);
                if (null != var2) {
                  CredentialPayloadWriter.field_b[6] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin4,7", 24);
                if (null != var2) {
                  CredentialPayloadWriter.field_b[7] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin_notloggedin", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin_alternate,1", 24);
                if (null != var2) {
                  LinkTextWidgetRenderer.field_a[1] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin_alternate,2", 24);
                if (null != var2) {
                  LinkTextWidgetRenderer.field_a[2] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin_alternate,3", 24);
                if (null != var2) {
                  LinkTextWidgetRenderer.field_a[3] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin_alternate,4", 24);
                if (null != var2) {
                  LinkTextWidgetRenderer.field_a[4] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin_alternate,5", 24);
                if (var2 != null) {
                  LinkTextWidgetRenderer.field_a[5] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin_alternate,6", 24);
                if (null != var2) {
                  LinkTextWidgetRenderer.field_a[6] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("mustlogin_alternate,7", 24);
                if (null != var2) {
                  LinkTextWidgetRenderer.field_a[7] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("subscription_cost_monthly,0", 24);
                if (var2 != null) {
                  LoginPanel.field_E[0] = PcmResampler.decodeCp1252Bytes(123, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("subscription_cost_monthly,1", 24);
                if (var2 != null) {
                  LoginPanel.field_E[1] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("subscription_cost_monthly,2", 24);
                if (null != var2) {
                  LoginPanel.field_E[2] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("subscription_cost_monthly,3", 24);
                if (var2 != null) {
                  LoginPanel.field_E[3] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("subscription_cost_monthly,4", 24);
                if (var2 != null) {
                  LoginPanel.field_E[4] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("subscription_cost_monthly,5", 24);
                if (var2 != null) {
                  LoginPanel.field_E[5] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("subscription_cost_monthly,6", 24);
                if (null != var2) {
                  LoginPanel.field_E[6] = PcmResampler.decodeCp1252Bytes(126, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("subscription_cost_monthly,7", 24);
                if (var2 != null) {
                  LoginPanel.field_E[7] = PcmResampler.decodeCp1252Bytes(122, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("subscription_cost_monthly,8", 24);
                if (var2 != null) {
                  LoginPanel.field_E[8] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("subscription_cost_monthly,9", 24);
                if (null != var2) {
                  LoginPanel.field_E[9] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("subscription_cost_monthly,10", 24);
                if (var2 != null) {
                  LoginPanel.field_E[10] = PcmResampler.decodeCp1252Bytes(127, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("subscription_cost_monthly,11", 24);
                if (var2 != null) {
                  LoginPanel.field_E[11] = PcmResampler.decodeCp1252Bytes(125, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("subscription_cost_monthly,12", 24);
                if (null != var2) {
                  LoginPanel.field_E[12] = PcmResampler.decodeCp1252Bytes(124, var2);
                }
                var2 = InvasionMissionScript.loadNamedMessageData("sentence_separator", 24);
                if (var2 != null) {
                  PcmResampler.decodeCp1252Bytes(126, var2);
                }
                ReflectionCheckPacketReader.field_b = null;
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

    public static void clearMusicPatchStreamStatics(int param0) {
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
