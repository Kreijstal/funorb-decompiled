/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatPhraseArchive {
    private ResourceArchive field_h;
    private WeightedObjectCache field_d;
    private ResourceArchive field_b;
    static IntrusiveDeque field_i;
    static String field_f;
    static int field_a;
    static QuickChatParameterType field_c;
    static int[] field_j;
    static int field_g;
    static String field_e;

    final QuickChatPhraseDefinition getPhrase(int param0, int param1) {
        byte[] var4 = null;
        QuickChatPhraseDefinition var3 = (QuickChatPhraseDefinition) (this.field_d.get(0, (long)param0));
        if (var3 != null) {
          return var3;
        }
        if (param0 < 32768) {
          var4 = this.field_h.getFile(false, param0, 1);
        } else {
          var4 = this.field_b.getFile(false, param0 & 32767, 1);
        }
        if (param1 != 1) {
          field_g = 52;
        }
        var3 = new QuickChatPhraseDefinition();
        if (var4 != null) {
          var3.decode(new PacketBuffer(var4), 64);
        }
        if (param0 >= 32768) {
          var3.markResponsesAsGlobal((byte) 64);
        }
        this.field_d.put((long)param0, param1 ^ -110, var3);
        return var3;
    }

    final static RgbSprite loadFirstColorSprite(int param0, int param1, byte param2, ResourceArchive param3) {
        RuntimeException var4 = null;
        RgbSprite stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!MissionSelectionAndResourceAccess.decodeSpriteSheetFromArchive(2884, param3, param0, param1)) {
            return null;
          }
          if (param2 >= 0) {
            field_j = (int[]) null;
          }
          stackIn_6_0 = UiWidget.buildFirstDecodedColorSprite((byte) 51);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("ac.F(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static void collectNearbyPickups(int param0, double param1, int param2, int param3, double param4, int param5) {
        int stackIn_64_0 = 0;
        int stackIn_68_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        WorldObject var15 = null;
        WorldObject var16 = null;
        WorldObject var17 = null;
        WorldObject var18 = null;
        int var8_intLifetime1;
        var14 = HostileSpawn.field_I ? 1 : 0;
        try {
          for (var8_int = 0; var8_int < AccountValidationError.field_a; var8_int++) {
            var15 = DestructibleTileSupport.field_b[var8_int];
            var17 = var15;
            if (0 >= var17.field_e) {
              var10 = (int)(((double)(-var17.field_j.field_e) + ((double)param0 + param4) - var17.field_l.field_f) * 24.0);
              var11 = (int)(((double)param2 + param1 + (double)(-var17.field_j.field_g) - var17.field_l.field_a) * 24.0);
              if (-24 <= var10 &&
                var10 <= 48 &&
                var11 >= -24 &&
                var11 <= 48) {
                if (0 == var17.field_i) {
                  var17.field_i = -1;
                  var12 = 1;
                  var13 = var17.field_h + 1;
                  if (!VolumeRampingMidiPcmStream.field_Q[var13]) {
                    VolumeRampingMidiPcmStream.field_Q[var13] = true;
                  } else {
                    var12 = 0;
                  }
                  if (var12 != 0) {
                    if (VolumeRampingMidiPcmStream.field_U[0] == 0) {
                      stackIn_68_0 = (!AchievementNotification.selectWeaponForSlot(param3 ^ -5181, 0, var13)) ? 0 : 1;
                      var12 = stackIn_68_0;
                    } else {
                      if (VolumeRampingMidiPcmStream.field_U[1] == 0) {
                        stackIn_64_0 = (!AchievementNotification.selectWeaponForSlot(67, 1, var13)) ? 0 : 1;
                        var12 = stackIn_64_0;
                      } else {
                        var12 = 0;
                      }
                    }
                  }
                  if (PendingByteArrayRead.field_l == 1 &&
                    var12 == 0 &&
                    TextInputField.field_V[var13 + 15] != null) {
                    RasterAndMixerState.field_c.playSample(TextInputField.field_V[15 + var13], 100, EncodedNameCredentials.field_i);
                  }
                } else {
                  if (var17.field_i == 1) {
                    var17.field_i = -1;
                    VolumeRampingMidiPcmStream.field_ib[var15.field_h] = VolumeRampingMidiPcmStream.field_ib[var15.field_h] + RegistrationAgreementPane.field_F[var15.field_h];
                    if (PendingByteArrayRead.field_l == 1) {
                      RasterAndMixerState.field_c.playSample(TextInputField.field_V[40], 100, EncodedNameCredentials.field_i);
                    }
                  } else {
                    if (var17.field_i == 2) {
                      var12 = var17.field_h;
                      if (0 != var12) {
                        if (var12 != 1) {
                          if (var12 != 2) {
                            if (var12 == 4) {
                              if (AccountNameNormalizationSupport.field_b) {
                                DualLinkNodeDeque.field_g[18] = AccountTextAndPasswordRules.substituteIndexedPlaceholders(new String[]{AchievementNamesAndMissionText.field_b[18]}, 82, TextInputField.field_Y);
                                AccountTextAndPasswordRules.field_e = new MissionTextPrompt[1];
                                TextLineMetrics.field_h = true;
                                AccountTextAndPasswordRules.field_e[0] = new MissionTextPrompt(AudioPresetFader.field_k, 24 * var17.field_j.field_e, var17.field_j.field_g + 3);
                                AccountTextAndPasswordRules.field_e[0].field_a = 1;
                              }
                            } else {
                              if (5 == var12) {
                                if (null != ActiveMissionAndAudioState.field_g) {
                                  ActiveMissionAndAudioState.field_g.onMissionPickupCollected(-56, var17);
                                }
                              } else {
                                if (var12 != 6) {
                                  if (var12 != 7) {
                                    if (8 != var12) {
                                      if (var12 != 9) {
                                        if (var12 != 10) {
                                          if (var12 == 3) {
                                            RasterAndMixerState.field_c.playSample(SpriteLoadingAndHighscoreSupport.field_b[23], 100, EncodedNameCredentials.field_i);
                                            ActiveMissionAndAudioState.field_g.onMissionPickupCollected(127, var17);
                                          } else {
                                            if (var12 == 11) {
                                              MedicalMissionScript.field_h = true;
                                              RasterAndMixerState.field_c.playSample(SpriteLoadingAndHighscoreSupport.field_b[21], 100, EncodedNameCredentials.field_i);
                                              ActiveMissionAndAudioState.field_g.onMissionPickupCollected(112, var17);
                                              var17.field_i = -1;
                                            }
                                          }
                                        } else {
                                          DualLinkNodeDeque.field_d = DualLinkNodeDeque.field_d + 1000;
                                        }
                                      } else {
                                        MissionMapEditor.field_k = MissionMapEditor.field_k + 5;
                                      }
                                    } else {
                                      ResourceArchive.field_h = ResourceArchive.field_h + 10;
                                    }
                                  } else {
                                    GamePacketDiagnostics.field_j = GamePacketDiagnostics.field_j + 100;
                                  }
                                } else {
                                  FullscreenNoticeType.field_g = FullscreenNoticeType.field_g + 100;
                                }
                              }
                            }
                          } else {
                            MusicPatchEnvelope.field_l = true;
                          }
                        } else {
                          RasterAndMixerState.field_g = StripedProgressWidget.getRankPressureLimit((byte) 114);
                          RasterAndMixerState.field_c.playSample(SpriteLoadingAndHighscoreSupport.field_b[20], 100, EncodedNameCredentials.field_i);
                        }
                      } else {
                        RasterAndMixerState.field_g = RasterAndMixerState.field_g + StripedProgressWidget.getRankPressureLimit((byte) 109) / 4;
                        if (RasterAndMixerState.field_g > StripedProgressWidget.getRankPressureLimit((byte) 108)) {
                          RasterAndMixerState.field_g = StripedProgressWidget.getRankPressureLimit((byte) 100);
                        }
                        RasterAndMixerState.field_c.playSample(SpriteLoadingAndHighscoreSupport.field_b[19], 100, EncodedNameCredentials.field_i);
                      }
                      var17.field_i = -1;
                    }
                  }
                }
              }
            } else {
              var10 = AccountSessionSnapshot.field_a.field_c[param5];
              AccountSessionSnapshot.field_a.field_c[param5] = 0;
              var17.field_e = var17.field_e - 1;
              var17.moveWithObjectCollision(4, param3 ^ -5164, AccountSessionSnapshot.field_a);
              var17.turnTowardHeading(225, 1.0 + var17.field_c, 50);
              AccountSessionSnapshot.field_a.field_c[param5] = var10;
            }
          }
          if (param3 != -5161) {
            return;
          }
          for (var8_intLifetime1 = -1 + AccountValidationError.field_a; var8_intLifetime1 >= 0; var8_intLifetime1--) {
            var16 = DestructibleTileSupport.field_b[var8_intLifetime1];
            var18 = var16;
            if (var18.field_i == -1) {
              AccountValidationError.field_a = AccountValidationError.field_a - 1;
              var16.field_c = DestructibleTileSupport.field_b[AccountValidationError.field_a].field_c;
              var16.field_l.copyFrom(DestructibleTileSupport.field_b[AccountValidationError.field_a].field_l, -28860);
              var16.field_j.copyCoordinatesFrom((byte) 46, DestructibleTileSupport.field_b[AccountValidationError.field_a].field_j);
              var16.field_h = DestructibleTileSupport.field_b[AccountValidationError.field_a].field_h;
              var16.field_e = DestructibleTileSupport.field_b[AccountValidationError.field_a].field_e;
              var16.field_n = DestructibleTileSupport.field_b[AccountValidationError.field_a].field_n;
              var16.field_i = DestructibleTileSupport.field_b[AccountValidationError.field_a].field_i;
              var18.field_b = EntityTypeAndRenderSupport.isSolidEntityType(var18.field_i, (byte) -64);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var8), "ac.D(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final static void openAccountLoginPanel(boolean param0, boolean param1, int param2, String param3) {
        if (param2 != -1) {
          return;
        }
        try {
          PendingScoreLookup.resetAccountFlowState(param2 ^ 0);
          ModalDialogUiState.field_e.closeAllDialogs((byte) 32);
          LoginPanelAndScoreState.field_e = new LoginPanel(LabeledCheckboxRenderer.field_e, (String) null, MatchingFieldValidator.field_o, param1, param0);
          ThemedButtonRenderer.field_s = new StandardContentDialog(ModalDialogUiState.field_e, LoginPanelAndScoreState.field_e);
          ModalDialogUiState.field_e.showDialog(ThemedButtonRenderer.field_s, param2 ^ -116);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "ac.A(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    private QuickChatPhraseArchive() throws Throwable {
        throw new Error();
    }

    final static boolean isReflectionResponseReady(int param0) {
        int var2 = 0;
        ReflectionCheckRequest var1 = null;
        RuntimeException var1_ref = null;
        int var3 = 0;
        ReflectionCheckRequest var4 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = HostileSpawn.field_I ? 1 : 0;
        try {
          var4 = (ReflectionCheckRequest) (BufferedSocket.field_o.beginForward(-92));
          var1 = var4;
          if (var1 == null) {
            return false;
          }
          for (var2 = 0; var1.field_t > var2; var2++) {
            if (null != var4.field_r[var2] &&
              var4.field_r[var2].status == 0) {
              return false;
            }
            if (null != var4.field_j[var2] &&
              var4.field_j[var2].status == 0) {
              return false;
            }
          }
          if (param0 != 24501) {
            field_f = (String) null;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1_ref), "ac.B(" + param0 + ')');
        }
    }

    public static void resetStaticState(byte param0) {
        if (param0 != 44) {
          field_a = -66;
        }
        field_i = null;
        field_f = null;
        field_e = null;
        field_j = null;
        field_c = null;
    }

    static {
        field_i = new IntrusiveDeque();
        field_j = new int[8192];
        field_f = "This level is locked down. Activate the five security consoles to reactivate the lift.";
        field_c = new QuickChatParameterType(1, 2, 2, 0);
        field_e = "Unpacking sound effects";
    }
}
