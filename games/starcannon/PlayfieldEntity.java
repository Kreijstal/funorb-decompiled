/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlayfieldEntity extends IntrusiveNode {
    int field_j;
    PlayfieldEntity field_h;
    int field_k;
    int field_o;
    int field_l;
    boolean field_p;
    private int field_g;
    static int field_w;
    int field_u;
    int field_r;
    int field_n;
    int field_z;
    static WeaponInstructionsAndLoginMethod field_x;
    private int field_t;
    int field_i;
    private int field_v;
    int field_q;
    private int field_m;
    static int field_s;
    static ResourceArchive field_y;
    int field_f;

    private final boolean applyPlayerProjectileHits(int param0, byte param1, int param2, int param3, int param4, int param5, PlayfieldEffect[] param6) {
        int var11 = 0;
        int fieldTemp$0 = 0;
        int stackIn_55_0 = 0;
        RuntimeException stackIn_58_0 = null;
        StringBuilder stackIn_58_1 = null;
        String stackIn_59_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        int var9 = 0;
        PlayfieldEffect var10 = null;
        int var12 = 0;
        var12 = StarCannon.field_A;
        try {
          var8_int = 0;
          if (param1 < 102) {
            field_x = (WeaponInstructionsAndLoginMethod) null;
          }
          if (this.field_k > 0) {
            for (var9 = 0; var9 < 4000; var9++) {
              var10 = param6[var9];
              if (var10 != null && (var10.field_h == 1 ||
                var10.field_h == 10 ||
                var10.field_h == 11 ||
                var10.field_h == 12) && (this.field_k > 0 &&
                param3 > Math.abs(this.field_f - var10.field_d) &&
                param2 > Math.abs(-var10.field_q + this.field_u))) {
                if (var10.field_i == 3) {
                  for (var11 = 0; var11 < 20; var11++) {
                    BossSpritesAndAccountHints.insertPlayfieldEffect(new PlayfieldEffect(var10.field_d, var10.field_q, HighscoreAndAccountCharacterSupport.field_a[var11], HighscoreAndAccountCharacterSupport.field_a[(var11 + 5) % 20], 65535, 1), -4001);
                  }
                }
                if (var10.field_h == 1 &&
                  var10.field_o == 65280) {
                  var10.field_i = this.field_k;
                }
                ScoreAndInputEventState.field_d = ScoreAndInputEventState.field_d + 1;
                DialogFrameAndLogoTiming.field_e = DialogFrameAndLogoTiming.field_e + ((param4 << 1) - MenuScreen.field_d);
                var10.field_o = 0;
                this.field_k = this.field_k - var10.field_i;
                BitPacketBuffer.field_k = BitPacketBuffer.field_k + param4;
                var10.field_h = 5;
                var10.field_i = 16;
                var10.field_p = 0;
                if (this.field_k <= 0) {
                  if (2 == this.field_q) {
                    BrowserCookieAndGameResources.field_e = BrowserCookieAndGameResources.field_e + 1;
                    if (BrowserCookieAndGameResources.field_e == 50) {
                      ProgressMessageDialog.unlockAchievement(246, false, 9);
                    }
                    if (BrowserCookieAndGameResources.field_e == 150) {
                      ProgressMessageDialog.unlockAchievement(245, false, 10);
                    }
                  }
                  if (this.field_q == 12) {
                    TextFieldValidator.field_h = TextFieldValidator.field_h + 1;
                    if (TextFieldValidator.field_h == 10) {
                      ProgressMessageDialog.unlockAchievement(248, false, 7);
                    }
                    if (TextFieldValidator.field_h != 30) {
                      return true;
                    }
                    ProgressMessageDialog.unlockAchievement(247, false, 8);
                  }
                  return true;
                }
                var8_int = 1;
              }
            }
          } else {
            fieldTemp$0 = this.field_r;
            this.field_r = this.field_r + 1;
            if (param5 > fieldTemp$0 &&
              this.field_r % (-FullscreenFocusCanvas.field_d + 3) == 0) {
              for (var9 = 0; param0 > var9; var9++) {
                BossSpritesAndAccountHints.insertPlayfieldEffect(new PlayfieldEffect(-16 + this.field_f + FullscreenNoticeResources.nextGameplayRandomInt(-126, 32), this.field_u + FullscreenNoticeResources.nextGameplayRandomInt(64, 32) - 16, FullscreenNoticeResources.nextGameplayRandomInt(-126, 64) + 64, 6), -4001);
              }
            }
          }
          stackIn_55_0 = var8_int;
          return stackIn_55_0 != 0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_58_0 = var8;
          stackIn_58_1 = new StringBuilder().append("bf.T(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_59_2 = "null";
          } else {
            stackIn_59_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_58_0), ((StringBuilder) (Object) stackIn_58_1).append(stackIn_59_2).append(')').toString());
        }
    }

    private final void advancePositionWithVelocity(byte param0) {
        int var3;
        var3 = StarCannon.field_A;
        this.field_g = this.field_g + Math.abs(this.field_n);
        this.field_t = this.field_t + Math.abs(this.field_z);
        if (32 < this.field_g) {
          if (this.field_n < 0) {
            this.field_f = this.field_f - (this.field_g >> 5);
          }
          if (0 < this.field_n) {
            this.field_f = this.field_f + (this.field_g >> 5);
          }
          this.field_g = this.field_g & 31;
        }
        if (this.field_t > 32) {
          if (this.field_z < 0) {
            this.field_u = this.field_u - (this.field_t >> 5);
          }
          if (0 < this.field_z) {
            this.field_u = this.field_u + (this.field_t >> 5);
          }
          this.field_t = 31 & this.field_t;
        }
        if (param0 != -24) {
          return;
        }
        if (this.field_n < 0) {
          this.field_n = this.field_n + 1;
        }
        if (this.field_z < 0) {
          this.field_z = this.field_z + 1;
        }
        if (0 < this.field_n) {
          this.field_n = this.field_n - 1;
        }
        if (0 != this.field_q) {
          this.field_v = 2;
          if (this.field_n < -32) {
            this.field_v = this.field_v - 1;
          }
          if (this.field_n < -16) {
            this.field_v = this.field_v - 1;
          }
          if (this.field_n > 16) {
            this.field_v = this.field_v + 1;
          }
          if (this.field_n > 32) {
            this.field_v = this.field_v + 1;
          }
        } else {
          this.field_v = 4;
          if (this.field_n >= -160) {
            if (-100 > this.field_n) {
              this.field_v = 1;
            } else {
              if (this.field_n >= -40) {
                if (this.field_n < -16) {
                  this.field_v = 3;
                } else {
                  if (this.field_n > 160) {
                    this.field_v = 8;
                  } else {
                    if (this.field_n > 100) {
                      this.field_v = 7;
                    } else {
                      if (this.field_n > 40) {
                        this.field_v = 6;
                      } else {
                        if (16 < this.field_n) {
                          this.field_v = 5;
                        }
                      }
                    }
                  }
                }
              } else {
                this.field_v = 2;
              }
            }
          } else {
            this.field_v = 0;
          }
        }
        if (this.field_z > 0) {
          this.field_z = this.field_z - 1;
        }
    }

    private final void applyCollisionDamageOrStartHitCooldown(int param0) {
        if (param0 == SpriteState.field_p &&
          UtcCalendarAndPacketHelpers.field_d > 0) {
          FrameTimer.field_e.field_k = FrameTimer.field_e.field_k - 1;
        } else {
          UtcCalendarAndPacketHelpers.field_d = 512;
          if (0 == SpriteState.field_p) {
            SpriteState.field_p = 16;
          }
          LoginMethodCookie.playSoundEffect(96, 12, 0, 27, 100);
        }
    }

    final static int pollArchiveDownloadState(int param0) {
        LoginScreenState.field_b.pollArchiveSources((byte) -71);
        if (!SecondaryNodeQueueWithCursor.field_b.pollNetwork((byte) -62)) {
          return PcmOutputWorker.pollArchiveSocketConnection((byte) 125);
        }
        if (param0 != 0) {
          return -127;
        }
        return 0;
    }

    private final void updatePlayerShip(PcmStreamMixer param0, PlayfieldEffect[] param1, boolean param2, StarCannon param3) {
        int stackIn_28_0 = 0;
        int stackIn_30_1 = 0;
        RuntimeException stackIn_63_0 = null;
        StringBuilder stackIn_63_1 = null;
        String stackIn_64_2 = null;
        StringBuilder stackIn_66_1 = null;
        String stackIn_67_2 = null;
        StringBuilder stackIn_69_1 = null;
        String stackIn_70_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        PlayfieldEffect var7 = null;
        int var8 = 0;
        int var6Lifetime1;
        var8 = StarCannon.field_A;
        try {
          if (!param2) {
            return;
          }
          var5_int = 0;
          if (0 == this.field_v) {
            var5_int = 2;
          }
          if (this.field_v == 1) {
            var5_int = 1;
          }
          if (this.field_v == 3) {
            var5_int = 1;
          }
          if (4 == this.field_v) {
            var5_int = 2;
          }
          DraggableWidgetContainer.field_w = this.field_f;
          if (this.field_k > 0) {
            for (var6 = 0; var6 < 4000; var6++) {
              var7 = param1[var6];
              if (var7 != null &&
                var7.field_h == 2 &&
                16 > Math.abs(-var7.field_d + this.field_f) &&
                16 > Math.abs(-var7.field_q + this.field_u)) {
                param1[var6].field_h = 0;
                param1[var6].field_p = 256;
                if (UtcCalendarAndPacketHelpers.field_d > 0 &&
                  SpriteState.field_p == 0) {
                  this.field_k = this.field_k - param1[var6].field_i;
                } else {
                  param1[var6].field_p = 16;
                  SpriteState.field_p = 16;
                  UtcCalendarAndPacketHelpers.field_d = 512;
                  LoginMethodCookie.playSoundEffect(96, 12, 0, 27, 100);
                }
              }
            }
            this.field_m = (this.field_m + 1) % 8;
            if (this.field_j > 0) {
              this.field_j = this.field_j + 1;
              var6Lifetime1 = AccountValidationResult.field_e;
              if (var6Lifetime1 != 0) {
                if (var6Lifetime1 == 1) {
                  this.fireSecondWeaponModePattern(param1, -70, param3, var5_int, param0);
                } else {
                  if (var6Lifetime1 == 2) {
                    this.fireThirdWeaponModePattern(-76, param1, param0, param3);
                  }
                }
              } else {
                this.fireStandardWeaponPattern(param3, var5_int, param1, (byte) -52, param0);
              }
            }
            this.field_r = 0;
          } else {
            this.field_j = 0;
            if (this.field_r == 1) {
              LoginMethodCookie.playSoundEffect(128, 12, 0, 19, 100);
            }
            this.field_r = this.field_r + 1;
            if (this.field_r < 128) {
              BossSpritesAndAccountHints.insertPlayfieldEffect(new PlayfieldEffect(-16 + this.field_f + FullscreenNoticeResources.nextGameplayRandomInt(65, 32), -16 + this.field_u + FullscreenNoticeResources.nextGameplayRandomInt(50, 32), FullscreenNoticeResources.nextGameplayRandomInt(-127, 64) + 64), -4001);
              BossSpritesAndAccountHints.insertPlayfieldEffect(new PlayfieldEffect(-24 + this.field_f + FullscreenNoticeResources.nextGameplayRandomInt(-126, 48), this.field_u + FullscreenNoticeResources.nextGameplayRandomInt(29, 48) - 24, FullscreenNoticeResources.nextGameplayRandomInt(47, 64) + 64), -4001);
              BossSpritesAndAccountHints.insertPlayfieldEffect(new PlayfieldEffect(this.field_f + FullscreenNoticeResources.nextGameplayRandomInt(117, 64) - 32, this.field_u + FullscreenNoticeResources.nextGameplayRandomInt(29, 64) - 32, FullscreenNoticeResources.nextGameplayRandomInt(-30, 64) + 64), -4001);
              BossSpritesAndAccountHints.insertPlayfieldEffect(new PlayfieldEffect(-16 + this.field_f + FullscreenNoticeResources.nextGameplayRandomInt(91, 32), 16 + this.field_u + FullscreenNoticeResources.nextGameplayRandomInt(17, 32), 64 + FullscreenNoticeResources.nextGameplayRandomInt(25, 64)), -4001);
              BossSpritesAndAccountHints.insertPlayfieldEffect(new PlayfieldEffect(-24 + (this.field_f + FullscreenNoticeResources.nextGameplayRandomInt(-128, 48)), -40 + this.field_u + FullscreenNoticeResources.nextGameplayRandomInt(-127, 48), 64 + FullscreenNoticeResources.nextGameplayRandomInt(96, 64)), -4001);
              BossSpritesAndAccountHints.insertPlayfieldEffect(new PlayfieldEffect(-16 + (this.field_f + FullscreenNoticeResources.nextGameplayRandomInt(119, 32)), this.field_u + FullscreenNoticeResources.nextGameplayRandomInt(-126, 32) + 32, FullscreenNoticeResources.nextGameplayRandomInt(19, 64) + 64), -4001);
            }
            if (this.field_r > 192) {
              this.field_u = 480;
              this.field_f = 256;
              if (MouseWheelSource.field_c >= 0) {
                MouseWheelSource.field_c = MouseWheelSource.field_c - 1;
                if (MouseWheelSource.field_c < 0) {
                  LoginCredentials.field_c = 0;
                  FullscreenCountdownAndTooltipState.field_l = 0;
                  field_w = 0;
                  UtcCalendarAndPacketHelpers.field_c = 0;
                  LoginMethodCookie.playSoundEffect(255, 12, 0, 32, 100);
                  MenuScreen.field_j = 5;
                  MatchingFieldValidator.field_m = 2;
                  this.field_r = 256;
                  if (!MouseInput.isOfflineMode(119)) {
                    ScoreMilestoneState.unlockScoreMilestoneAchievements(true, (byte) -98);
                    HighscoreAndAccountCharacterSupport.submitHighscoreForRun(WhirlpoolHasher.field_l + 3 * ScoreAndInputEventState.field_a, 23820);
                    DialogFrameAndLogoTiming.field_e = DialogFrameAndLogoTiming.field_e - (BitPacketBuffer.field_k << 1);
                    BitPacketBuffer.field_k = 0;
                  } else {
                    stackIn_28_0 = -104;
                    if (0 >= BitPacketBuffer.field_k &&
                      0 == ValidationStatusIcon.field_H) {
                      stackIn_30_1 = 0;
                    } else {
                      stackIn_30_1 = 6;
                    }
                    UsernameLoginCredentials.transitionToMenu(stackIn_28_0, stackIn_30_1, false);
                  }
                } else {
                  FullscreenCountdownAndTooltipState.field_l = 0;
                  LoginMethodCookie.playSoundEffect(96, 12, 0, 22, 100);
                  LoginMethodCookie.playSoundEffect(255, 12, 0, 44, 100);
                  this.field_f = 320;
                  DraggableWidgetContainer.field_G = 150;
                  this.field_r = 0;
                  this.field_u = 580;
                  UtcCalendarAndPacketHelpers.field_d = 512;
                  this.field_k = 1;
                  SpriteState.field_p = 16;
                }
              }
            }
            if (QuickChatHelpAndProjection.field_a != null) {
              QuickChatHelpAndProjection.field_a.fadeOutAndUnlink(6000);
              QuickChatHelpAndProjection.field_a = null;
            }
            if (null != AccountCreationResultPanel.field_tb) {
              param0.removeChildStream(AccountCreationResultPanel.field_tb);
              AccountCreationResultPanel.field_tb = null;
            }
            this.field_z = this.field_z + 10;
          }
          this.advancePositionWithVelocity((byte) -24);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_63_0 = var5;
          stackIn_63_1 = new StringBuilder().append("bf.P(");
          if (param0 == null) {
            stackIn_64_2 = "null";
          } else {
            stackIn_64_2 = "{...}";
          }
          stackIn_66_1 = ((StringBuilder) (Object) stackIn_63_1).append(stackIn_64_2).append(',');
          if (param1 == null) {
            stackIn_67_2 = "null";
          } else {
            stackIn_67_2 = "{...}";
          }
          stackIn_69_1 = ((StringBuilder) (Object) stackIn_66_1).append(stackIn_67_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_70_2 = "null";
          } else {
            stackIn_70_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_63_0), ((StringBuilder) (Object) stackIn_69_1).append(stackIn_70_2).append(')').toString());
        }
    }

    final boolean updatePlayfieldEntity(PlayfieldEffect[] param0, StarCannon param1, int param2) {
        int stackIn_13_0 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_17_2 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_20_2 = null;
        int statePc = 0;
        Throwable caughtException = null;
        RuntimeException var4 = null;
        int var9 = 0;
        int var14 = 0;
        PcmStreamMixer var16 = null;
        scanLoop1: while (true) {
            switch (statePc) {
                case 0: {
                    var14 = StarCannon.field_A;
                    statePc = 1;
                    continue scanLoop1;
                }
                case 1: {
                    try {
                        var16 = DisplayMode.field_k;
                        if (param2 > 60) {
                            statePc = 3;
                        } else {
                            statePc = 2;
                        }
                        continue scanLoop1;
                    } catch (Throwable stateCaught_1) {
                        statePc = ((Object) stateCaught_1 instanceof RuntimeException ? 14 : -1);
                        if (statePc == -1) {
                            throw PlayfieldEntity.<RuntimeException>throwUnchecked(stateCaught_1);
                        }
                        caughtException = stateCaught_1;
                        continue scanLoop1;
                    }
                }
                case 2: {
                    try {
                        this.advancePositionWithVelocity((byte) 102);
                        statePc = 3;
                        continue scanLoop1;
                    } catch (Throwable stateCaught_2) {
                        statePc = ((Object) stateCaught_2 instanceof RuntimeException ? 14 : -1);
                        if (statePc == -1) {
                            throw PlayfieldEntity.<RuntimeException>throwUnchecked(stateCaught_2);
                        }
                        caughtException = stateCaught_2;
                        continue scanLoop1;
                    }
                }
                case 3: {
                    try {
                        var9 = this.field_q;
                        if (0 != var9) {
                            statePc = 5;
                        } else {
                            statePc = 4;
                        }
                        continue scanLoop1;
                    } catch (Throwable stateCaught_3) {
                        statePc = ((Object) stateCaught_3 instanceof RuntimeException ? 14 : -1);
                        if (statePc == -1) {
                            throw PlayfieldEntity.<RuntimeException>throwUnchecked(stateCaught_3);
                        }
                        caughtException = stateCaught_3;
                        continue scanLoop1;
                    }
                }
                case 4: {
                    try {
                        throw new IllegalStateException("control fell off non-void method");
                    } catch (Throwable stateCaught_4) {
                        statePc = ((Object) stateCaught_4 instanceof RuntimeException ? 14 : -1);
                        if (statePc == -1) {
                            throw PlayfieldEntity.<RuntimeException>throwUnchecked(stateCaught_4);
                        }
                        caughtException = stateCaught_4;
                        continue scanLoop1;
                    }
                }
                case 5: {
                    try {
                        if (var9 != 22) {
                            /* Inlined CFG state: 7. */
                            {
                                if (var9 == 17) {
                                    statePc = -1;
                                    continue scanLoop1;
                                } else {
                                    /* Inlined CFG state: 8. */
                                    {
                                        if (var9 == 18) {
                                            statePc = -1;
                                            continue scanLoop1;
                                        } else {
                                            /* Inlined CFG state: 9. */
                                            {
                                                if (var9 != 19) {
                                                    /* Inlined CFG state: 11. */
                                                    {
                                                        switch (var9) {
                                                            case 1: statePc = -1; break;
                                                            case 2: statePc = -1; break;
                                                            case 3: statePc = -1; break;
                                                            case 4: statePc = -1; break;
                                                            case 5: statePc = -1; break;
                                                            case 6: statePc = -1; break;
                                                            case 7: statePc = -1; break;
                                                            case 8: statePc = -1; break;
                                                            case 9: statePc = -1; break;
                                                            case 10: statePc = -1; break;
                                                            case 11: statePc = -1; break;
                                                            case 12: statePc = -1; break;
                                                            case 21: statePc = -1; break;
                                                            case 13: statePc = -1; break;
                                                            case 14: statePc = -1; break;
                                                            case 15: statePc = -1; break;
                                                            case 16: statePc = -1; break;
                                                            default: statePc = 12; break;
                                                        }
                                                        continue scanLoop1;
                                                    }
                                                } else {
                                                    /* Inlined CFG state: 10. */
                                                    {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            /* Inlined CFG state: 6. */
                            {
                                throw new IllegalStateException("control fell off non-void method");
                            }
                        }
                    } catch (Throwable stateCaught_5) {
                        statePc = ((Object) stateCaught_5 instanceof RuntimeException ? 14 : -1);
                        if (statePc == -1) {
                            throw PlayfieldEntity.<RuntimeException>throwUnchecked(stateCaught_5);
                        }
                        caughtException = stateCaught_5;
                        continue scanLoop1;
                    }
                }
                case 12: {
                    try {
                        stackIn_13_0 = 1;
                        statePc = 13;
                        continue scanLoop1;
                    } catch (Throwable stateCaught_12) {
                        statePc = ((Object) stateCaught_12 instanceof RuntimeException ? 14 : -1);
                        if (statePc == -1) {
                            throw PlayfieldEntity.<RuntimeException>throwUnchecked(stateCaught_12);
                        }
                        caughtException = stateCaught_12;
                        continue scanLoop1;
                    }
                }
                case 13: {
                    return stackIn_13_0 != 0;
                }
                case 14: {
                    var4 = (RuntimeException) ((Object) caughtException);
                    stackIn_16_0 = (RuntimeException) (var4);
                    stackIn_15_0 = stackIn_16_0;
                    stackIn_16_1 = new StringBuilder().append("bf.J(");
                    stackIn_15_1 = stackIn_16_1;
                    if (param0 == null) {
                        statePc = 16;
                    } else {
                        statePc = 15;
                    }
                    continue scanLoop1;
                }
                case 15: {
                    stackIn_17_0 = stackIn_15_0;
                    stackIn_17_1 = stackIn_15_1;
                    stackIn_17_2 = "{...}";
                    statePc = 17;
                    continue scanLoop1;
                }
                case 16: {
                    stackIn_17_0 = stackIn_16_0;
                    stackIn_17_1 = stackIn_16_1;
                    stackIn_17_2 = "null";
                    statePc = 17;
                    continue scanLoop1;
                }
                case 17: {
                    stackIn_19_0 = stackIn_17_0;
                    stackIn_18_0 = stackIn_19_0;
                    stackIn_19_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_17_2).append(',');
                    stackIn_18_1 = stackIn_19_1;
                    if (param1 == null) {
                        /* Inlined CFG state: 19. */
                        {
                            stackIn_20_0 = stackIn_19_0;
                            stackIn_20_1 = stackIn_19_1;
                            stackIn_20_2 = "null";
                            statePc = 20;
                            continue scanLoop1;
                        }
                    } else {
                        /* Inlined CFG state: 18. */
                        {
                            stackIn_20_0 = stackIn_18_0;
                            stackIn_20_1 = stackIn_18_1;
                            stackIn_20_2 = "{...}";
                            statePc = 20;
                            continue scanLoop1;
                        }
                    }
                }
                case 20: {
                    throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_20_2).append(',').append(param2).append(')').toString());
                }
                default: throw new IllegalStateException("invalid CFG state " + statePc);
            }
        }
    }

    private final void fireStandardWeaponPattern(StarCannon param0, int param1, PlayfieldEffect[] param2, byte param3, PcmStreamMixer param4) {
        RuntimeException stackIn_108_0 = null;
        StringBuilder stackIn_108_1 = null;
        String stackIn_109_2 = null;
        StringBuilder stackIn_111_1 = null;
        String stackIn_112_2 = null;
        StringBuilder stackIn_114_1 = null;
        String stackIn_115_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        PcmStreamMixer var8 = null;
        var7 = StarCannon.field_A;
        try {
          var6_int = ClientExceptionSupport.field_c;
          if (0 != var6_int) {
            if (var6_int != 1) {
              if (var6_int != 2) {
                if (var6_int != 3) {
                  if (4 == var6_int) {
                    if (this.field_j >= 5) {
                      this.spawnStandardProjectile(65535, -13, -256, -16 + param1, -48, 1, param2, -116);
                      this.spawnStandardProjectile(65535, -13, -256, 8 - param1, 48, 1, param2, -120);
                      this.spawnStandardProjectile(65535, -18, -256, param1 - 11, 8, 1, param2, -59);
                      this.spawnStandardProjectile(65535, -18, -256, -param1 + 3, -8, 1, param2, param3 - 15);
                      LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l * 3 / 5, 12, 0, 12, 67);
                      this.field_j = 0;
                    }
                  } else {
                    if (var6_int == 5) {
                      if (this.field_j >= 5) {
                        this.spawnStandardProjectile(65535, -7, -256, -16 + param1, -48, 1, param2, -62);
                        this.spawnProjectileFromShip(-26, 65535, param2, -107, 8, -384, 2, 1, -12 + param1);
                        this.spawnProjectileFromShip(-26, 65535, param2, -119, -8, -384, 2, 1, 3 - param1);
                        this.spawnStandardProjectile(65535, -7, -256, -param1 + 8, 48, 1, param2, param3 - 38);
                        LoginMethodCookie.playSoundEffect(7 * FullscreenCountdownAndTooltipState.field_l / 10, param3 ^ -64, 0, 11, 67);
                        this.field_j = 0;
                      }
                    } else {
                      if (6 == var6_int) {
                        if (5 <= this.field_j) {
                          this.spawnStandardProjectile(65535, -7, -256, param1 - 20, -48, 1, param2, -123);
                          this.spawnProjectileFromShip(-26, 65535, param2, param3 - 65, 8, -384, 2, 1, -12 + param1);
                          this.spawnStandardProjectile(65535, -22, -256, -6, -24, 1, param2, -108);
                          this.spawnStandardProjectile(65535, -22, -256, -2, 24, 1, param2, -118);
                          this.spawnProjectileFromShip(-26, 65535, param2, param3 ^ 74, -8, -384, 2, 1, -param1 + 3);
                          this.spawnStandardProjectile(65535, -7, -256, -param1 + 12, 48, 1, param2, param3 - 30);
                          LoginMethodCookie.playSoundEffect(7 * FullscreenCountdownAndTooltipState.field_l / 10, 12, 0, 12, 67);
                          this.field_j = 0;
                        }
                      } else {
                        if (var6_int != 7) {
                          if (var6_int != 8) {
                            if (var6_int != 9) {
                              if (var6_int != 10) {
                                if (11 != var6_int) {
                                  if (var6_int != 12) {
                                    if (var6_int == 13) {
                                      if (3 == this.field_j) {
                                        this.spawnProjectileFromShip(-22, 65535, param2, -119, -16, -384, 2, 1, -7);
                                        this.spawnProjectileFromShip(-22, 65535, param2, -105, 16, -384, 2, 1, -2);
                                      }
                                      if (this.field_j >= 5) {
                                        this.field_j = 0;
                                        this.spawnProjectileFromShip(-6, 65535, param2, -108, -80, -384, 2, 1, param1 - 22);
                                        this.spawnProjectileFromShip(-7, 65535, param2, -114, -64, -384, 2, 1, -20 + param1);
                                        this.spawnProjectileFromShip(-18, 65535, param2, -119, 8, -384, 2, 1, -12 + param1);
                                        this.spawnProjectileFromShip(-22, 16776960, param2, -104, -32, -384, 4, 1, -7);
                                        this.spawnProjectileFromShip(-22, 16776960, param2, -117, 32, -384, 4, 1, -2);
                                        this.spawnProjectileFromShip(-18, 65535, param2, -112, -8, -384, 2, 1, 3 - param1);
                                        this.spawnProjectileFromShip(-7, 65535, param2, -124, 64, -384, 2, 1, 12 - param1);
                                        this.spawnProjectileFromShip(-6, 65535, param2, -113, 80, -384, 2, 1, -param1 + 14);
                                        LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l, 12, 0, 11, 50);
                                      }
                                    } else {
                                      if (var6_int != 14) {
                                        if (var6_int != 15) {
                                          if (16 == var6_int) {
                                            if (3 == this.field_j) {
                                              this.spawnProjectileFromShip(-18, 16776960, param2, -115, 4, -384, 1, 1, -12 + param1);
                                              this.spawnProjectileFromShip(-22, 16776960, param2, -126, -16, -384, 4, 1, -7);
                                              this.spawnProjectileFromShip(-22, 16776960, param2, -122, 16, -384, 4, 1, -2);
                                              this.spawnProjectileFromShip(-18, 16776960, param2, -122, -4, -384, 1, 1, -param1 + 3);
                                              LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l >> 1, param3 + 64, 0, 12, 50);
                                            }
                                            if (this.field_j >= 5) {
                                              this.field_j = 0;
                                              this.spawnProjectileFromShip(-6, 65535, param2, param3 - 69, -80, -384, 2, 1, param1 - 22);
                                              this.spawnProjectileFromShip(-7, 16776960, param2, param3 - 71, -64, -384, 4, 1, -20 + param1);
                                              this.spawnProjectileFromShip(-18, 16776960, param2, -122, 8, -384, 4, 1, -12 + param1);
                                              this.spawnProjectileFromShip(-22, 16776960, param2, param3 ^ 75, -32, -384, 4, 1, -7);
                                              this.spawnProjectileFromShip(-22, 16776960, param2, -113, 32, -384, 4, 1, -2);
                                              this.spawnProjectileFromShip(-18, 16776960, param2, param3 ^ 64, -8, -384, 4, 1, 3 - param1);
                                              this.spawnProjectileFromShip(-7, 16776960, param2, -116, 64, -384, 4, 1, 12 - param1);
                                              this.spawnProjectileFromShip(-6, 65535, param2, -126, 80, -384, 2, 1, 14 - param1);
                                              LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l, 12, 0, 11, 50);
                                            }
                                          } else {
                                            if (var6_int == 17) {
                                              if (this.field_j == 3) {
                                                this.spawnProjectileFromShip(-22, 16777215, param2, -121, -16, -384, 8, 1, -7);
                                                this.spawnProjectileFromShip(-22, 16777215, param2, -110, 16, -384, 8, 1, -2);
                                                LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l >> 1, param3 ^ -64, 0, 12, 50);
                                              }
                                              if (this.field_j >= 5) {
                                                this.field_j = 0;
                                                this.spawnProjectileFromShip(-6, 65535, param2, -123, -80, -384, 2, 1, param1 - 22);
                                                this.spawnProjectileFromShip(-7, 16776960, param2, param3 ^ 76, -64, -384, 4, 1, param1 - 20);
                                                this.spawnProjectileFromShip(-18, 16777215, param2, -126, 8, -384, 8, 1, param1 - 12);
                                                this.spawnProjectileFromShip(-22, 16777215, param2, -126, -32, -384, 8, 1, -7);
                                                this.spawnProjectileFromShip(-22, 16777215, param2, param3 - 72, 32, -384, 8, 1, -2);
                                                this.spawnProjectileFromShip(-18, 16777215, param2, -113, -8, -384, 8, 1, 3 - param1);
                                                this.spawnProjectileFromShip(-7, 16776960, param2, -120, 64, -384, 4, 1, 12 - param1);
                                                this.spawnProjectileFromShip(-6, 65535, param2, -104, 80, -384, 2, 1, 14 - param1);
                                                LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l, 12, 0, 11, 50);
                                              }
                                            }
                                          }
                                        } else {
                                          if (3 == this.field_j) {
                                            this.spawnProjectileFromShip(-22, 65535, param2, -114, -16, -384, 2, 1, -7);
                                            this.spawnProjectileFromShip(-22, 65535, param2, -122, 16, -384, 2, 1, -2);
                                            LoginMethodCookie.playSoundEffect(2 * FullscreenCountdownAndTooltipState.field_l / 5, 12, 0, 11, 50);
                                          }
                                          if (this.field_j >= 5) {
                                            this.field_j = 0;
                                            this.spawnProjectileFromShip(-6, 65535, param2, -121, -80, -384, 1, 1, -22 + param1);
                                            this.spawnProjectileFromShip(-7, 16776960, param2, -124, -64, -384, 4, 1, -20 + param1);
                                            this.spawnProjectileFromShip(-18, 16776960, param2, -112, 8, -384, 4, 1, param1 - 12);
                                            this.spawnProjectileFromShip(-22, 16776960, param2, -109, -32, -384, 4, 1, -7);
                                            this.spawnProjectileFromShip(-22, 16776960, param2, -123, 32, -384, 4, 1, -2);
                                            this.spawnProjectileFromShip(-18, 16776960, param2, -121, -8, -384, 4, 1, 3 - param1);
                                            this.spawnProjectileFromShip(-7, 16776960, param2, param3 ^ 88, 64, -384, 4, 1, -param1 + 12);
                                            this.spawnProjectileFromShip(-6, 65535, param2, -105, 80, -384, 1, 1, -param1 + 14);
                                            LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l * 4 / 5, 12, 0, 12, 50);
                                          }
                                        }
                                      } else {
                                        if (this.field_j == 3) {
                                          this.spawnProjectileFromShip(-22, 65535, param2, -122, -16, -384, 2, 1, -7);
                                          this.spawnProjectileFromShip(-22, 65535, param2, -107, 16, -384, 2, 1, -2);
                                          LoginMethodCookie.playSoundEffect(2 * FullscreenCountdownAndTooltipState.field_l / 5, 12, 0, 12, 50);
                                        }
                                        if (this.field_j >= 5) {
                                          this.field_j = 0;
                                          this.spawnProjectileFromShip(-6, 65535, param2, param3 ^ 75, -80, -384, 1, 1, param1 - 22);
                                          this.spawnProjectileFromShip(-7, 65535, param2, -106, -64, -384, 2, 1, -20 + param1);
                                          this.spawnProjectileFromShip(-18, 16776960, param2, param3 - 65, 8, -384, 4, 1, -12 + param1);
                                          this.spawnProjectileFromShip(-22, 16776960, param2, param3 ^ 68, -32, -384, 4, 1, -7);
                                          this.spawnProjectileFromShip(-22, 16776960, param2, -122, 32, -384, 4, 1, -2);
                                          this.spawnProjectileFromShip(-18, 16776960, param2, param3 - 55, -8, -384, 4, 1, 3 - param1);
                                          this.spawnProjectileFromShip(-7, 65535, param2, -109, 64, -384, 2, 1, -param1 + 12);
                                          this.spawnProjectileFromShip(-6, 65535, param2, -119, 80, -384, 1, 1, 14 - param1);
                                          LoginMethodCookie.playSoundEffect(4 * FullscreenCountdownAndTooltipState.field_l / 5, param3 + 64, 0, 11, 50);
                                        }
                                      }
                                    }
                                  } else {
                                    if (this.field_j == 3) {
                                      this.spawnProjectileFromShip(-22, 65535, param2, -125, -16, -384, 2, 1, -7);
                                      this.spawnProjectileFromShip(-22, 65535, param2, -109, 16, -384, 2, 1, -2);
                                    }
                                    if (this.field_j >= 5) {
                                      this.spawnProjectileFromShip(-6, 65535, param2, param3 - 54, -80, -384, 2, 1, param1 - 22);
                                      this.spawnProjectileFromShip(-7, 65535, param2, -111, -64, -384, 2, 1, param1 - 20);
                                      this.spawnProjectileFromShip(-18, 65535, param2, param3 - 63, 8, -384, 2, 1, param1 - 12);
                                      this.spawnProjectileFromShip(-22, 65535, param2, -104, -32, -384, 2, 1, -7);
                                      this.spawnProjectileFromShip(-22, 65535, param2, param3 ^ 91, 32, -384, 2, 1, -2);
                                      this.spawnProjectileFromShip(-18, 65535, param2, -121, -8, -384, 2, 1, 3 - param1);
                                      this.spawnProjectileFromShip(-7, 65535, param2, -126, 64, -384, 2, 1, -param1 + 12);
                                      this.spawnProjectileFromShip(-6, 65535, param2, param3 ^ 67, 80, -384, 2, 1, -param1 + 14);
                                      LoginMethodCookie.playSoundEffect(9 * FullscreenCountdownAndTooltipState.field_l / 10, param3 ^ -64, 0, 12, 50);
                                      this.field_j = 0;
                                    }
                                  }
                                } else {
                                  if (5 <= this.field_j) {
                                    this.spawnProjectileFromShip(-6, 65535, param2, -128, -80, -384, 2, 1, -22 + param1);
                                    this.spawnProjectileFromShip(-7, 65535, param2, param3 - 76, -64, -384, 2, 1, param1 - 20);
                                    this.spawnProjectileFromShip(-18, 65535, param2, -125, 8, -384, 2, 1, -12 + param1);
                                    this.spawnProjectileFromShip(-22, 65535, param2, -118, -32, -384, 2, 1, -7);
                                    this.spawnProjectileFromShip(-22, 65535, param2, -105, 32, -384, 2, 1, -2);
                                    this.spawnProjectileFromShip(-18, 65535, param2, -123, -8, -384, 2, 1, -param1 + 3);
                                    this.spawnProjectileFromShip(-7, 65535, param2, -124, 64, -384, 2, 1, -param1 + 12);
                                    this.spawnProjectileFromShip(-6, 65535, param2, param3 - 56, 80, -384, 2, 1, -param1 + 14);
                                    LoginMethodCookie.playSoundEffect(9 * FullscreenCountdownAndTooltipState.field_l / 10, 12, 0, 11, 50);
                                    this.field_j = 0;
                                  }
                                }
                              } else {
                                if (5 <= this.field_j) {
                                  this.spawnProjectileFromShip(-6, 65535, param2, -109, -80, -384, 1, 1, -22 + param1);
                                  this.spawnProjectileFromShip(-7, 65535, param2, param3 - 60, -64, -384, 2, 1, param1 - 20);
                                  this.spawnProjectileFromShip(-18, 65535, param2, -116, 8, -384, 2, 1, param1 - 12);
                                  this.spawnProjectileFromShip(-22, 65535, param2, -122, -32, -384, 2, 1, -7);
                                  this.spawnProjectileFromShip(-22, 65535, param2, -113, 32, -384, 2, 1, -2);
                                  this.spawnProjectileFromShip(-18, 65535, param2, -104, -8, -384, 2, 1, 3 - param1);
                                  this.spawnProjectileFromShip(-7, 65535, param2, -119, 64, -384, 2, 1, -param1 + 12);
                                  this.spawnProjectileFromShip(-6, 65535, param2, -106, 80, -384, 1, 1, 14 - param1);
                                  LoginMethodCookie.playSoundEffect(4 * FullscreenCountdownAndTooltipState.field_l / 5, 12, 0, 12, 50);
                                  this.field_j = 0;
                                }
                              }
                            } else {
                              if (5 <= this.field_j) {
                                this.spawnProjectileFromShip(-6, 65535, param2, -125, -80, -384, 1, 1, -22 + param1);
                                this.spawnProjectileFromShip(-7, 65535, param2, -124, -64, -384, 1, 1, -20 + param1);
                                this.spawnProjectileFromShip(-18, 65535, param2, -112, 8, -384, 2, 1, param1 - 12);
                                this.spawnProjectileFromShip(-22, 65535, param2, param3 - 53, -32, -384, 2, 1, -7);
                                this.spawnProjectileFromShip(-22, 65535, param2, -120, 32, -384, 2, 1, -2);
                                this.spawnProjectileFromShip(-18, 65535, param2, -124, -8, -384, 2, 1, 3 - param1);
                                this.spawnProjectileFromShip(-7, 65535, param2, -128, 64, -384, 1, 1, -param1 + 12);
                                this.spawnProjectileFromShip(-6, 65535, param2, param3 - 54, 80, -384, 1, 1, -param1 + 14);
                                LoginMethodCookie.playSoundEffect(4 * FullscreenCountdownAndTooltipState.field_l / 5, 12, 0, 11, 50);
                                this.field_j = 0;
                              }
                            }
                          } else {
                            if (5 <= this.field_j) {
                              this.spawnProjectileFromShip(-7, 65535, param2, -115, -64, -384, 2, 1, -20 + param1);
                              this.spawnProjectileFromShip(-18, 65535, param2, -110, 8, -384, 2, 1, param1 - 12);
                              this.spawnProjectileFromShip(-22, 65535, param2, param3 - 58, -32, -384, 2, 1, -7);
                              this.spawnProjectileFromShip(-22, 65535, param2, -121, 32, -384, 2, 1, -2);
                              this.spawnProjectileFromShip(-18, 65535, param2, -127, -8, -384, 2, 1, -param1 + 3);
                              this.spawnProjectileFromShip(-7, 65535, param2, -110, 64, -384, 2, 1, 12 - param1);
                              LoginMethodCookie.playSoundEffect(7 * FullscreenCountdownAndTooltipState.field_l / 10, 12, 0, 12, 50);
                              this.field_j = 0;
                            }
                          }
                        } else {
                          if (this.field_j >= 5) {
                            this.spawnStandardProjectile(65535, -7, -256, -20 + param1, -64, 1, param2, param3 ^ 72);
                            this.spawnProjectileFromShip(-18, 65535, param2, -109, 8, -384, 2, 1, param1 - 12);
                            this.spawnProjectileFromShip(-22, 65535, param2, -125, -32, -384, 2, 1, -7);
                            this.spawnProjectileFromShip(-22, 65535, param2, -114, 32, -384, 2, 1, -2);
                            this.spawnProjectileFromShip(-18, 65535, param2, -125, -8, -384, 2, 1, -param1 + 3);
                            this.spawnStandardProjectile(65535, -7, -256, 12 - param1, 64, 1, param2, -66);
                            LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l * 7 / 10, param3 ^ -64, 0, 11, 50);
                            this.field_j = 0;
                          }
                        }
                      }
                    }
                  }
                } else {
                  if (5 <= this.field_j) {
                    this.spawnStandardProjectile(65535, -13, -256, -16 + param1, -32, 1, param2, -66);
                    this.spawnStandardProjectile(65535, -13, -256, -param1 + 8, 32, 1, param2, -113);
                    this.spawnStandardProjectile(65535, -22, -256, -4, 0, 1, param2, param3 - 22);
                    LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l * 3 / 5, 12, 0, 11, 67);
                    this.field_j = 0;
                  }
                }
              } else {
                if (5 <= this.field_j) {
                  this.spawnStandardProjectile(65535, -13, -256, param1 - 16, -16, 1, param2, -84);
                  this.spawnStandardProjectile(65535, -13, -256, -param1 + 8, 16, 1, param2, -109);
                  LoginMethodCookie.playSoundEffect(3 * FullscreenCountdownAndTooltipState.field_l / 5, 12, 0, 12, 75);
                  this.field_j = 0;
                }
              }
            } else {
              if (this.field_j == 5) {
                this.spawnStandardProjectile(65535, -13, -256, -16 + param1, -32, 1, param2, -122);
                this.spawnStandardProjectile(65535, -13, -256, -param1 + 8, 32, 1, param2, -112);
              }
              if (this.field_j == 10) {
                this.spawnStandardProjectile(65535, -22, -256, -4, 0, 1, param2, -106);
              }
              if (this.field_j % 5 == 0) {
                LoginMethodCookie.playSoundEffect(3 * FullscreenCountdownAndTooltipState.field_l / 5, param3 + 64, 0, 11, 75);
              }
              if (this.field_j >= 10) {
                this.field_j = 0;
              }
            }
          } else {
            if (this.field_j == 4) {
              this.spawnStandardProjectile(65535, -13, -256, param1 - 16, -16, 1, param2, -99);
            }
            if (this.field_j == 8) {
              this.spawnStandardProjectile(65535, -13, -256, -param1 + 8, 16, 1, param2, -118);
            }
            if ((3 & this.field_j) == 0) {
              LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l >> 1, 12, 0, 12, 75);
            }
            if (8 <= this.field_j) {
              this.field_j = 0;
            }
          }
          if (param3 != -52) {
            var8 = (PcmStreamMixer) null;
            this.fireSecondWeaponModePattern((PlayfieldEffect[]) null, -4, (StarCannon) null, -30, (PcmStreamMixer) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_108_0 = var6;
          stackIn_108_1 = new StringBuilder().append("bf.C(");
          if (param0 == null) {
            stackIn_109_2 = "null";
          } else {
            stackIn_109_2 = "{...}";
          }
          stackIn_111_1 = ((StringBuilder) (Object) stackIn_108_1).append(stackIn_109_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_112_2 = "null";
          } else {
            stackIn_112_2 = "{...}";
          }
          stackIn_114_1 = ((StringBuilder) (Object) stackIn_111_1).append(stackIn_112_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_115_2 = "null";
          } else {
            stackIn_115_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_108_0), ((StringBuilder) (Object) stackIn_114_1).append(stackIn_115_2).append(')').toString());
        }
    }

    private final void spawnProjectileFromShip(int param0, int param1, PlayfieldEffect[] param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        PlayfieldEffect var10 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var10_ref = null;
        try {
          if (param3 > -103) {
            this.field_g = -91;
          }
          var10 = new PlayfieldEffect(this.field_f + param8, param0 + this.field_u, param4, param5, param1, param7, param6, 0);
          if (BossSpritesAndAccountHints.insertPlayfieldEffect(var10, -4001)) {
            var10.field_a = this.field_f;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10_ref = decompiledCaughtException;
          stackIn_8_0 = var10_ref;
          stackIn_8_1 = new StringBuilder().append("bf.O(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(')').toString());
        }
    }

    final static void submitIdentifierAndStartLogin(byte param0, String param1) {
        try {
          MeshMaterial.setRequestedDisplayName(param1, 8192);
          int var2_int = -81 / ((-14 - param0) / 60);
          AccountSessionAndAchievementIconState.showLoginProgressDialog(false, (byte) 106, LoginScreenState.field_c);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "bf.G(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final void spawnProjectileAtHorizontalOffset(int param0, int param1, int param2, int param3, int param4, PlayfieldEffect[] param5, int param6, int param7, int param8, int param9) {
        PlayfieldEffect[] var12 = null;
        PlayfieldEffect var13 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var11 = null;
        try {
          var13 = new PlayfieldEffect(param9 + param4, param1 + this.field_u, param3, param0, param6, param2, param8, 0);
          if (BossSpritesAndAccountHints.insertPlayfieldEffect(var13, -4001)) {
            var13.field_a = param9;
          }
          if (param7 != -11) {
            var12 = (PlayfieldEffect[]) null;
            this.spawnStandardProjectile(-54, 82, -43, 39, 0, -17, (PlayfieldEffect[]) null, 10);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var11 = decompiledCaughtException;
          stackIn_7_0 = var11;
          stackIn_7_1 = new StringBuilder().append("bf.F(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(')').toString());
        }
    }

    private final void fireThirdWeaponModePattern(int param0, PlayfieldEffect[] param1, PcmStreamMixer param2, StarCannon param3) {
        RuntimeException stackIn_176_0 = null;
        StringBuilder stackIn_176_1 = null;
        String stackIn_177_2 = null;
        StringBuilder stackIn_179_1 = null;
        String stackIn_180_2 = null;
        StringBuilder stackIn_182_1 = null;
        String stackIn_183_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        var7 = StarCannon.field_A;
        try {
          var5_int = this.field_f;
          if (param0 >= -1) {
            return;
          }
          var6 = ClientExceptionSupport.field_c;
          if (0 != var6) {
            if (var6 != 1) {
              if (var6 == 2) {
                if (this.field_j == 4 ||
                  this.field_j == 8) {
                  this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, 0);
                }
                if (this.field_j == 4) {
                  LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l * 4 / 7, 12, 0, 18, 80);
                }
                if (this.field_j >= 8) {
                  this.field_j = 0;
                }
              } else {
                if (var6 != 3) {
                  if (var6 != 4) {
                    if (var6 == 5) {
                      if (3 == this.field_j ||
                        this.field_j == 6) {
                        this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, -4);
                        this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, 4);
                      }
                      if (3 == this.field_j) {
                        LoginMethodCookie.playSoundEffect(4 * FullscreenCountdownAndTooltipState.field_l / 7, 12, 0, 18, 80);
                      }
                      if (this.field_j >= 6) {
                        this.field_j = 0;
                      }
                    } else {
                      if (var6 != 6) {
                        if (var6 != 7) {
                          if (var6 == 8) {
                            if (this.field_j == 2) {
                              this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16711680, -11, 1, -4);
                              this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 0);
                              this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16711680, -11, 1, 4);
                              LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l * 4 / 7, 12, 0, 18, 50);
                            }
                            if (5 == this.field_j) {
                              this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, -4);
                              this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, 4);
                            }
                            if (this.field_j >= 5) {
                              this.field_j = 0;
                            }
                          } else {
                            if (var6 == 9) {
                              if (2 == this.field_j) {
                                this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, 0);
                                LoginMethodCookie.playSoundEffect(4 * FullscreenCountdownAndTooltipState.field_l / 7, 12, 0, 16, 50);
                              }
                              if (this.field_j == 4) {
                                this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, -4);
                                this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 4);
                              }
                              if (this.field_j >= 4) {
                                this.field_j = 0;
                              }
                            } else {
                              if (var6 != 10) {
                                if (11 == var6) {
                                  if (this.field_j == 2) {
                                    this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16711680, -11, 1, -8);
                                    this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 0);
                                    this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16711680, -11, 1, 8);
                                    LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l, 12, 0, 18, 100);
                                  }
                                  if (this.field_j == 4) {
                                    this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, -4);
                                    this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 4);
                                  }
                                  if (this.field_j >= 4) {
                                    this.field_j = 0;
                                  }
                                } else {
                                  if (var6 == 12) {
                                    if (this.field_j == 2) {
                                      this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, -8);
                                      this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 0);
                                      this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, 8);
                                      LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l * 4 / 7, 12, 0, 16, 50);
                                    }
                                    if (4 == this.field_j) {
                                      this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, -4);
                                      this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 4);
                                    }
                                    if (this.field_j >= 4) {
                                      this.field_j = 0;
                                    }
                                  } else {
                                    if (var6 == 13) {
                                      if (this.field_j == 2) {
                                        this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, -8);
                                        this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 0);
                                        this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 8);
                                        LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l * 4 / 7, 12, 0, 17, 50);
                                      }
                                      if (4 == this.field_j) {
                                        this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, -4);
                                        this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 4);
                                      }
                                      if (this.field_j >= 4) {
                                        this.field_j = 0;
                                      }
                                    } else {
                                      if (var6 != 14) {
                                        if (var6 != 15) {
                                          if (var6 == 16) {
                                            if (this.field_j == 2) {
                                              this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 65535, -11, 2, -12);
                                              this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, -8);
                                              this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 0);
                                              this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 8);
                                              this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 65535, -11, 2, 12);
                                              LoginMethodCookie.playSoundEffect(4 * FullscreenCountdownAndTooltipState.field_l / 7, 12, 0, 17, 50);
                                            }
                                            if (this.field_j == 4) {
                                              this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, -12);
                                              this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, -4);
                                              this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 4);
                                              this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 12);
                                            }
                                            if (this.field_j >= 4) {
                                              this.field_j = 0;
                                            }
                                          } else {
                                            if (17 == var6) {
                                              if (2 == this.field_j) {
                                                this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 65535, -11, 2, -12);
                                                this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, -8);
                                                this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 0);
                                                this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 8);
                                                this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 65535, -11, 2, 12);
                                                LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l * 3 / 7, 12, 0, 16, 100);
                                              }
                                              if (this.field_j == 4) {
                                                this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, -12);
                                                this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 8454143, -11, 4, -10);
                                                this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 8454143, -11, 4, -6);
                                                this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, -4);
                                                this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 8454143, -11, 4, -2);
                                                this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 8454143, -11, 4, 2);
                                                this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 4);
                                                this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 8454143, -11, 4, 6);
                                                this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 8454143, -11, 4, 10);
                                                this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 12);
                                                LoginMethodCookie.playSoundEffect(3 * FullscreenCountdownAndTooltipState.field_l / 7, 12, 0, 16, 50);
                                              }
                                              if (this.field_j >= 4) {
                                                this.field_j = 0;
                                              }
                                            }
                                          }
                                        } else {
                                          if (this.field_j == 2) {
                                            this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, -12);
                                            this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, -8);
                                            this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 0);
                                            this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 8);
                                            this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, 12);
                                            LoginMethodCookie.playSoundEffect(4 * FullscreenCountdownAndTooltipState.field_l / 7, 12, 0, 16, 50);
                                          }
                                          if (this.field_j == 4) {
                                            this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, -12);
                                            this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, -4);
                                            this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 4);
                                            this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, 12);
                                          }
                                          if (this.field_j >= 4) {
                                            this.field_j = 0;
                                          }
                                        }
                                      } else {
                                        if (2 == this.field_j) {
                                          this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16711680, -11, 1, -12);
                                          this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, -8);
                                          this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 0);
                                          this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 8);
                                          this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16711680, -11, 1, 12);
                                          LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l * 4 / 7, 12, 0, 18, 50);
                                        }
                                        if (4 == this.field_j) {
                                          this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16711680, -11, 1, -12);
                                          this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, -4);
                                          this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 4);
                                          this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16711680, -11, 1, 12);
                                        }
                                        if (4 <= this.field_j) {
                                          this.field_j = 0;
                                        }
                                      }
                                    }
                                  }
                                }
                              } else {
                                if (this.field_j == 2) {
                                  this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 0);
                                  LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l * 4 / 7, 12, 0, 17, 50);
                                }
                                if (4 == this.field_j) {
                                  this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, -4);
                                  this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16777215, -11, 4, 4);
                                }
                                if (4 <= this.field_j) {
                                  this.field_j = 0;
                                }
                              }
                            }
                          }
                        } else {
                          if (2 == this.field_j) {
                            this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, -4);
                            this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, 4);
                            LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l * 4 / 7, 12, 0, 17, 80);
                          }
                          if (this.field_j == 4) {
                            this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, -4);
                            this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, 4);
                          }
                          if (this.field_j >= 4) {
                            this.field_j = 0;
                          }
                        }
                      } else {
                        if (this.field_j == 2) {
                          this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, -4);
                          this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, 4);
                          LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l * 4 / 7, 12, 0, 16, 75);
                        }
                        if (this.field_j == 5) {
                          this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, -4);
                          this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, 4);
                        }
                        if (this.field_j >= 5) {
                          this.field_j = 0;
                        }
                      }
                    }
                  } else {
                    if (this.field_j == 2) {
                      this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, 4);
                      LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l * 3 / 7, 12, 0, 17, 80);
                    }
                    if (4 == this.field_j) {
                      this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16776960, -11, 2, -4);
                    }
                    if (this.field_j >= 4) {
                      this.field_j = 0;
                    }
                  }
                } else {
                  if (2 == this.field_j) {
                    LoginMethodCookie.playSoundEffect(4 * FullscreenCountdownAndTooltipState.field_l / 7, 12, 0, 16, 80);
                  }
                  if (3 == this.field_j ||
                    this.field_j == 6) {
                    this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16711680, -11, 1, -4);
                    this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16711680, -11, 1, 4);
                  }
                  if (this.field_j >= 6) {
                    this.field_j = 0;
                  }
                }
              }
            } else {
              if (this.field_j == 3 ||
                this.field_j == 6) {
                this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16711680, -11, 1, 0);
              }
              if (this.field_j == 3) {
                LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l * 4 / 7, 12, 0, 17, 80);
              }
              if (this.field_j >= 6) {
                this.field_j = 0;
              }
            }
          } else {
            if (this.field_j == 4 ||
              this.field_j == 8) {
              this.spawnProjectileAtHorizontalOffset(-512, -22, 12, 0, 0, param1, 16711680, -11, 1, 0);
            }
            if (this.field_j == 4) {
              LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l * 4 / 7, 12, 0, 16, 50);
            }
            if (this.field_j >= 8) {
              this.field_j = 0;
            }
          }
          this.field_f = var5_int;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_176_0 = var5;
          stackIn_176_1 = new StringBuilder().append("bf.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_177_2 = "null";
          } else {
            stackIn_177_2 = "{...}";
          }
          stackIn_179_1 = ((StringBuilder) (Object) stackIn_176_1).append(stackIn_177_2).append(',');
          if (param2 == null) {
            stackIn_180_2 = "null";
          } else {
            stackIn_180_2 = "{...}";
          }
          stackIn_182_1 = ((StringBuilder) (Object) stackIn_179_1).append(stackIn_180_2).append(',');
          if (param3 == null) {
            stackIn_183_2 = "null";
          } else {
            stackIn_183_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_176_0), ((StringBuilder) (Object) stackIn_182_1).append(stackIn_183_2).append(')').toString());
        }
    }

    private final void spawnStandardProjectile(int param0, int param1, int param2, int param3, int param4, int param5, PlayfieldEffect[] param6, int param7) {
        try {
          this.spawnProjectileFromShip(param1, param0, param6, -108, param4, param2, 1, param5, param3);
          if (param7 > -54) {
            this.field_t = -2;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "bf.Q(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ',' + param7 + ')');
        }
    }

    final static int pollAccountCreationOrLookupRequest(int param0, boolean param1, String param2, byte param3, LoginIdentifier param4, LoginIdentifier param5, int param6) {
        int var12 = 0;
        int stackIn_4_0 = 0;
        PacketBuffer stackIn_9_0 = null;
        boolean stackIn_9_1 = false;
        String stackIn_10_2 = null;
        PacketBuffer stackIn_12_0 = null;
        boolean stackIn_12_1 = false;
        String stackIn_13_2 = null;
        int stackIn_31_0 = 0;
        int stackIn_41_0 = 0;
        int stackIn_52_0 = 0;
        int stackIn_61_0 = 0;
        int stackIn_63_0 = 0;
        RuntimeException stackIn_66_0 = null;
        StringBuilder stackIn_66_1 = null;
        String stackIn_67_2 = null;
        StringBuilder stackIn_69_1 = null;
        String stackIn_70_2 = null;
        StringBuilder stackIn_72_1 = null;
        String stackIn_73_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        String var8 = null;
        int var9 = 0;
        String var9_ref_String = null;
        int var10 = 0;
        String var11_ref_String = null;
        int var11 = 0;
        String var13 = null;
        CharSequence var14 = null;
        int var10Lifetime1;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        try {
          var13 = param5.getIdentifier(123);
          var8 = param4.getIdentifier(123);
          if (StartupAndTriangleRenderingSupport.field_b == null &&
            !SecondaryNodeQueueWithCursor.pollAccountSocketConnection((byte) -68, false)) {
            stackIn_4_0 = -1;
            return stackIn_4_0;
          }
          if (BossMusicAndConnectionState.field_c == Windows1252AndPowerupState.field_b) {
            PlayfieldEffect.field_b.position = 0;
            SolidSpriteFactoryAndAppletState.field_g = null;
            if (param2 != null) {
              var9 = 0;
              if (param1) {
                var9 = var9 | 1;
              }
              PcmOutputWorker.field_g.position = 0;
              PcmOutputWorker.field_g.writeInt((byte) -113, AgeValidator.field_l.nextInt());
              PcmOutputWorker.field_g.writeInt((byte) -125, AgeValidator.field_l.nextInt());
              PcmOutputWorker.field_g.writePrefixedString(false, var13);
              PcmOutputWorker.field_g.writePrefixedString(false, var8);
              var14 = (CharSequence) ((Object) param2);
              PcmOutputWorker.field_g.writePrefixedString(false, PasswordValidator.normalizeAsciiAccountIdentifier(20755, var14));
              PcmOutputWorker.field_g.writeShort(param6, -306);
              PcmOutputWorker.field_g.writeByte(param0, param3 - 133);
              PcmOutputWorker.field_g.writeByte(var9, -107);
              PlayfieldEffect.field_b.writeByte(18, -116);
              PlayfieldEffect.field_b.position = PlayfieldEffect.field_b.position + 2;
              var10 = PlayfieldEffect.field_b.position;
              var11_ref_String = UiWidget.readSavedAppletSettings(DelayedPacketAndLoginHelpers.getActiveApplet(112), 61);
              if (var11_ref_String == null) {
                var11_ref_String = "";
              }
              PlayfieldEffect.field_b.writeString(false, var11_ref_String);
              DialogFrameAndLogoTiming.writeEncryptedPayload(PcmOutputWorker.field_g, PlayfieldEffect.field_b, DelayedPcmStream.field_j, AsyncUrlDownload.field_e, 0);
              PlayfieldEffect.field_b.backpatchShortLength((byte) 88, -var10 + PlayfieldEffect.field_b.position);
            } else {
              PcmOutputWorker.field_g.position = 0;
              PcmOutputWorker.field_g.writeInt((byte) -86, AgeValidator.field_l.nextInt());
              PcmOutputWorker.field_g.writeInt((byte) -95, AgeValidator.field_l.nextInt());
              stackIn_9_0 = PcmOutputWorker.field_g;
              stackIn_9_1 = false;
              if (param5.shouldIncludeIdentifierInRequest(param3 ^ 6)) {
                stackIn_10_2 = var13;
              } else {
                stackIn_10_2 = "";
              }
              ((PacketBuffer) (Object) stackIn_9_0).writePrefixedString(stackIn_9_1, stackIn_10_2);
              stackIn_12_0 = PcmOutputWorker.field_g;
              stackIn_12_1 = false;
              if (param4.shouldIncludeIdentifierInRequest(0)) {
                stackIn_13_2 = var8;
              } else {
                stackIn_13_2 = "";
              }
              ((PacketBuffer) (Object) stackIn_12_0).writePrefixedString(stackIn_12_1, stackIn_13_2);
              PlayfieldEffect.field_b.writeByte(16, param3 ^ -64);
              PlayfieldEffect.field_b.position = PlayfieldEffect.field_b.position + 1;
              var9 = PlayfieldEffect.field_b.position;
              DialogFrameAndLogoTiming.writeEncryptedPayload(PcmOutputWorker.field_g, PlayfieldEffect.field_b, DelayedPcmStream.field_j, AsyncUrlDownload.field_e, 0);
              PlayfieldEffect.field_b.backpatchByteLength(PlayfieldEffect.field_b.position - var9, 31700);
            }
            WhirlpoolHasher.flushPendingGamePackets(-1, (byte) 95);
            BossMusicAndConnectionState.field_c = BenefitsScreenResources.field_a;
          }
          if (BenefitsScreenResources.field_a == BossMusicAndConnectionState.field_c &&
            NetworkGameClient.pollIncomingPacketBytes(param3 ^ 122, 1)) {
            var9Lifetime1 = RichTextLayout.field_p.readUnsignedByte(param3 ^ 7907);
            RichTextLayout.field_p.position = 0;
            if (var9Lifetime1 >= 100 &&
              var9Lifetime1 <= 105) {
              BossMusicAndConnectionState.field_c = ArchiveConnectionAndLogoAudioSupport.field_a;
              ProgressMessageDialog.field_nb = new String[var9Lifetime1 - 100];
            } else {
              if (var9Lifetime1 == 248) {
                WeightedCacheEntry.setAppletStartupMarker(param3 ^ 1048582, DelayedPacketAndLoginHelpers.getActiveApplet(param3 ^ 109));
                UiWidget.field_r = DequeWidgetContainer.field_x;
                SignupAndLowGraphicsResources.closeGameSocket((byte) 27);
                BenefitsScreenResources.field_f = false;
                stackIn_31_0 = var9Lifetime1;
                return stackIn_31_0;
              }
              if (var9Lifetime1 != 99) {
                BossMusicAndConnectionState.field_c = RichTextWidget.field_F;
                SpriteBackedWidgetStyle.field_g = -1;
                SocketArchiveNetworkClient.field_t = var9Lifetime1;
              } else {
                NetworkGameClient.pollIncomingPacketBytes(124, WeightedObjectCache.getValidationReplyLength(true));
                SolidSpriteFactoryAndAppletState.field_g = new Boolean(LevelFourAndEmailValidation.readByteEqualsOne(RichTextLayout.field_p, param3 - 6));
                RichTextLayout.field_p.position = 0;
              }
            }
          }
          if (ArchiveConnectionAndLogoAudioSupport.field_a == BossMusicAndConnectionState.field_c) {
            var9Lifetime2 = 2;
            if (NetworkGameClient.pollIncomingPacketBytes(125, var9Lifetime2)) {
              var10Lifetime1 = RichTextLayout.field_p.readUnsignedShort(param3 ^ -1174051986);
              RichTextLayout.field_p.position = 0;
              if (NetworkGameClient.pollIncomingPacketBytes(126, var10Lifetime1)) {
                var11 = ProgressMessageDialog.field_nb.length;
                for (var12 = 0; var12 < var11; var12++) {
                  ProgressMessageDialog.field_nb[var12] = RichTextLayout.field_p.readPrefixedString(-12287);
                }
                SignupAndLowGraphicsResources.closeGameSocket((byte) 27);
                BenefitsScreenResources.field_f = false;
                stackIn_41_0 = var11 + 100;
                return stackIn_41_0;
              }
            }
          }
          if (param3 != 6) {
            PlayfieldEntity.resetStaticState(-76);
          }
          if (BossMusicAndConnectionState.field_c == RichTextWidget.field_F &&
            Bzip2State.pollLengthPrefixedPacket(false)) {
            if (255 == SocketArchiveNetworkClient.field_t) {
              var9_ref_String = RichTextLayout.field_p.readNullableString((byte) -86);
              if (var9_ref_String != null) {
                RegistrationAndArchiveErrorText.writeAppletSettingsCookie(var9_ref_String, param3 ^ 121, DelayedPacketAndLoginHelpers.getActiveApplet(111));
              }
            } else {
              UiWidget.field_r = RichTextLayout.field_p.readString(-125);
            }
            SignupAndLowGraphicsResources.closeGameSocket((byte) 27);
            BenefitsScreenResources.field_f = false;
            stackIn_52_0 = SocketArchiveNetworkClient.field_t;
            return stackIn_52_0;
          }
          if (null == StartupAndTriangleRenderingSupport.field_b) {
            if (BenefitsScreenResources.field_f) {
              if (30000L >= LoginDialogAndElapsedTime.getElapsedStartupMillis((byte) -71)) {
                UiWidget.field_r = ReflectionCheckRequest.field_o;
              } else {
                UiWidget.field_r = ArchiveProvider.field_g;
              }
              BenefitsScreenResources.field_f = false;
              stackIn_61_0 = 249;
              return stackIn_61_0;
            }
            var9Lifetime3 = SliderWidget.field_I;
            SliderWidget.field_I = AgeAndAchievementMenuResources.field_c;
            BenefitsScreenResources.field_f = true;
            AgeAndAchievementMenuResources.field_c = var9Lifetime3;
          }
          stackIn_63_0 = -1;
          return stackIn_63_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_66_0 = var7;
          stackIn_66_1 = new StringBuilder().append("bf.H(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_67_2 = "null";
          } else {
            stackIn_67_2 = "{...}";
          }
          stackIn_69_1 = ((StringBuilder) (Object) stackIn_66_1).append(stackIn_67_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_70_2 = "null";
          } else {
            stackIn_70_2 = "{...}";
          }
          stackIn_72_1 = ((StringBuilder) (Object) stackIn_69_1).append(stackIn_70_2).append(',');
          if (param5 == null) {
            stackIn_73_2 = "null";
          } else {
            stackIn_73_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_66_0), ((StringBuilder) (Object) stackIn_72_1).append(stackIn_73_2).append(',').append(param6).append(')').toString());
        }
    }

    public static void resetStaticState(int param0) {
        field_x = null;
        if (param0 != 15415) {
          field_w = 4;
        }
        field_y = null;
    }

    final static String joinTextRange(int param0, int param1, int param2, CharSequence[] param3) {
        int var6_int = 0;
        int var7 = 0;
        StringBuilder discarded$0 = null;
        StringBuilder discarded$1 = null;
        String stackIn_2_0 = null;
        String stackIn_7_0 = null;
        String stackIn_9_0 = null;
        String stackIn_25_0 = null;
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        CharSequence var4 = null;
        int var4_int = 0;
        RuntimeException var4_ref = null;
        int var5 = 0;
        StringBuilder var6 = null;
        CharSequence var7_ref_CharSequence = null;
        CharSequence var8 = null;
        LoginIdentifier var9 = null;
        CharSequence var10 = null;
        try {
          if (0 == param0) {
            stackIn_2_0 = "";
            return stackIn_2_0;
          }
          if (1 == param0) {
            var10 = param3[param1];
            var4 = var10;
            if (var4 != null) {
              stackIn_9_0 = var10.toString();
              return stackIn_9_0;
            }
            stackIn_7_0 = "null";
            return stackIn_7_0;
          }
          if (param2 != 4) {
            var9 = (LoginIdentifier) null;
            PlayfieldEntity.pollAccountCreationOrLookupRequest(62, false, (String) null, (byte) 43, (LoginIdentifier) null, (LoginIdentifier) null, -127);
          }
          var4_int = param1 + param0;
          var5 = 0;
          for (var6_int = param1; var6_int < var4_int; var6_int++) {
            var7_ref_CharSequence = param3[var6_int];
            if (var7_ref_CharSequence == null) {
              var5 += 4;
            } else {
              var5 = var5 + var7_ref_CharSequence.length();
            }
          }
          var6 = new StringBuilder(var5);
          for (var7 = param1; var4_int > var7; var7++) {
            var8 = param3[var7];
            if (var8 != null) {
              discarded$0 = var6.append(var8);
            } else {
              discarded$1 = var6.append("null");
            }
          }
          stackIn_25_0 = var6.toString();
          return stackIn_25_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_28_0 = var4_ref;
          stackIn_28_1 = new StringBuilder().append("bf.I(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(')').toString());
        }
    }

    private final void fireSecondWeaponModePattern(PlayfieldEffect[] param0, int param1, StarCannon param2, int param3, PcmStreamMixer param4) {
        RuntimeException stackIn_374_0 = null;
        StringBuilder stackIn_374_1 = null;
        String stackIn_375_2 = null;
        StringBuilder stackIn_377_1 = null;
        String stackIn_378_2 = null;
        StringBuilder stackIn_380_1 = null;
        String stackIn_381_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        var7 = StarCannon.field_A;
        try {
          var6_int = ClientExceptionSupport.field_c;
          if (var6_int != 0) {
            if (var6_int != 1) {
              if (var6_int == 2) {
                if (this.field_j == 4) {
                  this.spawnProjectileFromShip(-11, 65280, param0, -128, -32, -64, 2, 11, -param3 - 12);
                }
                if (6 == this.field_j) {
                  this.spawnProjectileFromShip(-11, 65280, param0, -113, 32, -64, 2, 11, 4 - param3);
                }
                if (this.field_j == 4 ||
                  6 == this.field_j) {
                  LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l * 3 / 10, 12, 0, 13, 40);
                }
                if (this.field_j >= 10) {
                  this.field_j = 0;
                }
              } else {
                if (var6_int == 3) {
                  if (this.field_j == 8) {
                    this.spawnProjectileFromShip(-11, 65280, param0, -104, -32, -64, 2, 11, -12 - param3);
                  }
                  if (this.field_j == 12) {
                    this.spawnProjectileFromShip(-11, 65280, param0, -106, 32, -64, 2, 11, -param3 + 4);
                  }
                  if (10 == this.field_j) {
                    this.spawnProjectileFromShip(-9, 65280, param0, -109, -128, -16, 2, 11, -param3 - 16);
                  }
                  if (this.field_j == 14) {
                    this.spawnProjectileFromShip(-9, 65280, param0, -112, 128, -16, 2, 11, -param3 + 8);
                  }
                  if (this.field_j == 16) {
                    this.spawnProjectileFromShip(-10, 65280, param0, -128, -96, -32, 2, 11, -14 - param3);
                  }
                  if (20 == this.field_j) {
                    this.spawnProjectileFromShip(-10, 65280, param0, -107, 96, -32, 2, 11, -param3 + 6);
                  }
                  if (0 == (3 & this.field_j) &&
                    this.field_j > 4) {
                    LoginMethodCookie.playSoundEffect(2 * FullscreenCountdownAndTooltipState.field_l / 5, 12, 0, 14, 50);
                  }
                  if (this.field_j >= 20) {
                    this.field_j = 0;
                  }
                } else {
                  if (var6_int != 4) {
                    if (var6_int == 5) {
                      if (this.field_j == 4) {
                        this.spawnProjectileFromShip(-11, 65280, param0, -120, -32, -64, 2, 11, -param3 - 12);
                      }
                      if (this.field_j == 5) {
                        this.spawnProjectileFromShip(-9, 65280, param0, -112, -128, -16, 2, 11, -16 - param3);
                      }
                      if (this.field_j == 6) {
                        this.spawnProjectileFromShip(-11, 65280, param0, -118, 32, -64, 2, 11, -param3 + 4);
                      }
                      if (this.field_j == 7) {
                        this.spawnProjectileFromShip(-9, 65280, param0, -104, 128, -16, 2, 11, 8 - param3);
                      }
                      if (this.field_j == 8) {
                        this.spawnProjectileFromShip(-10, 65280, param0, -122, -96, -32, 2, 11, -param3 - 14);
                      }
                      if (10 == this.field_j) {
                        this.spawnProjectileFromShip(-10, 65280, param0, -127, 96, -32, 2, 11, 6 - param3);
                      }
                      if (this.field_j == 5 ||
                        10 == this.field_j) {
                        LoginMethodCookie.playSoundEffect(2 * FullscreenCountdownAndTooltipState.field_l / 5, 12, 0, 13, 40);
                      }
                      if (this.field_j >= 10) {
                        this.field_j = 0;
                      }
                    } else {
                      if (var6_int != 6) {
                        if (var6_int == 7) {
                          if (this.field_j == 4) {
                            this.spawnProjectileFromShip(-11, 16776960, param0, -114, -32, -64, 4, 11, -param3 - 12);
                          }
                          if (6 == this.field_j) {
                            this.spawnProjectileFromShip(-11, 16776960, param0, -107, 32, -64, 4, 11, 4 - param3);
                          }
                          if (this.field_j == 8) {
                            this.spawnProjectileFromShip(-10, 16776960, param0, -115, -96, -32, 4, 11, -14 - param3);
                          }
                          if (this.field_j == 10) {
                            this.spawnProjectileFromShip(-10, 16776960, param0, -108, 96, -32, 4, 11, 6 - param3);
                          }
                          if (5 == this.field_j) {
                            this.spawnProjectileFromShip(-9, 65280, param0, -121, -128, -16, 2, 11, -param3 - 16);
                          }
                          if (this.field_j == 7) {
                            this.spawnProjectileFromShip(-9, 65280, param0, -117, 128, -16, 2, 11, 8 - param3);
                          }
                          if (this.field_j == 5 ||
                            this.field_j == 10) {
                            LoginMethodCookie.playSoundEffect(2 * FullscreenCountdownAndTooltipState.field_l / 5, 12, 0, 15, 60);
                          }
                          if (this.field_j >= 10) {
                            this.field_j = 0;
                          }
                        } else {
                          if (var6_int != 8) {
                            if (var6_int != 9) {
                              if (10 != var6_int) {
                                if (var6_int == 11) {
                                  if (this.field_j == 4) {
                                    this.spawnProjectileFromShip(-11, 16776960, param0, -125, -32, -64, 4, 11, -param3 - 12);
                                    this.spawnProjectileFromShip(-9, 16776960, param0, -116, -128, -16, 4, 11, -16 - param3);
                                    this.spawnProjectileFromShip(-7, 65280, param0, -115, -256, 0, 2, 11, -20 - param3);
                                  }
                                  if (this.field_j == 6) {
                                    this.spawnProjectileFromShip(-11, 16776960, param0, -106, 32, -64, 4, 11, 4 - param3);
                                    this.spawnProjectileFromShip(-9, 16776960, param0, -105, 128, -16, 4, 11, -param3 + 8);
                                    this.spawnProjectileFromShip(-7, 65280, param0, -120, 256, 0, 2, 11, -param3 + 12);
                                  }
                                  if (this.field_j == 8) {
                                    this.spawnProjectileFromShip(-10, 16776960, param0, -111, -96, -32, 4, 11, -14 - param3);
                                    this.spawnProjectileFromShip(-8, 16776960, param0, -124, -192, -8, 4, 11, -param3 - 18);
                                  }
                                  if (10 == this.field_j) {
                                    this.spawnProjectileFromShip(-10, 16776960, param0, -127, 96, -32, 4, 11, 6 - param3);
                                    this.spawnProjectileFromShip(-8, 16776960, param0, -123, 192, -8, 4, 11, -param3 + 10);
                                  }
                                  if (this.field_j == 5 ||
                                    this.field_j == 10) {
                                    LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l >> 1, 12, 0, 13, 30);
                                  }
                                  if (this.field_j >= 10) {
                                    this.field_j = 0;
                                  }
                                } else {
                                  if (var6_int != 12) {
                                    if (var6_int != 13) {
                                      if (var6_int != 14) {
                                        if (var6_int == 15) {
                                          if (2 == this.field_j) {
                                            this.spawnProjectileFromShip(-11, 16776960, param0, -127, -32, -64, 4, 11, -12 - param3);
                                            this.spawnProjectileFromShip(-11, 16776960, param0, -116, 32, -64, 4, 11, -param3 + 4);
                                            this.spawnProjectileFromShip(-9, 65280, param0, -119, -128, -16, 2, 11, -param3 - 16);
                                            this.spawnProjectileFromShip(-9, 65280, param0, -110, 128, -16, 2, 11, 8 - param3);
                                          }
                                          if (3 == this.field_j) {
                                            this.spawnProjectileFromShip(-10, 65280, param0, -108, -96, -32, 2, 11, -param3 - 14);
                                            this.spawnProjectileFromShip(-10, 65280, param0, -104, 96, -32, 2, 11, 6 - param3);
                                            this.spawnProjectileFromShip(-11, 65280, param0, -123, -32, -64, 2, 11, -12 - param3);
                                            this.spawnProjectileFromShip(-9, 65280, param0, -125, -256, 0, 2, 11, -param3 - 16);
                                          }
                                          if (4 == this.field_j) {
                                            this.spawnProjectileFromShip(-11, 65280, param0, -104, 32, -64, 2, 11, -param3 + 4);
                                            this.spawnProjectileFromShip(-10, 65280, param0, -106, -192, -8, 2, 11, -14 - param3);
                                            this.spawnProjectileFromShip(-9, 65280, param0, -118, 256, 0, 2, 11, 8 - param3);
                                          }
                                          if (this.field_j == 5) {
                                            this.spawnProjectileFromShip(-10, 65280, param0, -104, 192, -8, 2, 11, -param3 + 6);
                                            this.spawnProjectileFromShip(-11, 65280, param0, -105, -64, -48, 1, 11, -param3 - 13);
                                            this.spawnProjectileFromShip(-11, 65280, param0, -112, 64, -48, 1, 11, 5 - param3);
                                          }
                                          if (this.field_j == 5) {
                                            LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l >> 1, 12, 0, 14, 40);
                                          }
                                          if (5 <= this.field_j) {
                                            this.field_j = 0;
                                          }
                                        } else {
                                          if (var6_int == 16) {
                                            if (this.field_j == 2) {
                                              this.spawnProjectileFromShip(-11, 16776960, param0, -104, -32, -64, 4, 11, -param3 - 12);
                                              this.spawnProjectileFromShip(-11, 16776960, param0, -116, 32, -64, 4, 11, -param3 + 4);
                                              this.spawnProjectileFromShip(-9, 65280, param0, -110, -128, -16, 2, 11, -param3 - 16);
                                              this.spawnProjectileFromShip(-9, 65280, param0, -122, 128, -16, 2, 11, 8 - param3);
                                            }
                                            if (3 == this.field_j) {
                                              this.spawnProjectileFromShip(-10, 16776960, param0, -109, -96, -32, 4, 11, -param3 - 14);
                                              this.spawnProjectileFromShip(-10, 16776960, param0, -104, 96, -32, 4, 11, 6 - param3);
                                              this.spawnProjectileFromShip(-11, 65280, param0, -124, -32, -64, 2, 11, -param3 - 12);
                                              this.spawnProjectileFromShip(-9, 65280, param0, -115, -256, 0, 2, 11, -16 - param3);
                                            }
                                            if (this.field_j == 4) {
                                              this.spawnProjectileFromShip(-11, 65280, param0, -114, 32, -64, 2, 11, 4 - param3);
                                              this.spawnProjectileFromShip(-10, 65280, param0, -115, -192, -8, 2, 11, -14 - param3);
                                              this.spawnProjectileFromShip(-9, 65280, param0, -119, 256, 0, 2, 11, -param3 + 8);
                                            }
                                            if (this.field_j == 5) {
                                              this.spawnProjectileFromShip(-10, 65280, param0, -104, 192, -8, 2, 11, 6 - param3);
                                              this.spawnProjectileFromShip(-11, 65280, param0, -114, -64, -48, 1, 11, -13 - param3);
                                              this.spawnProjectileFromShip(-11, 65280, param0, -105, 64, -48, 1, 11, 5 - param3);
                                            }
                                            if (5 == this.field_j) {
                                              LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l >> 1, 12, 0, 15, 60);
                                            }
                                            if (this.field_j >= 5) {
                                              this.field_j = 0;
                                            }
                                          } else {
                                            if (var6_int == 17) {
                                              if (this.field_j == 2) {
                                                this.spawnProjectileFromShip(-11, 16777215, param0, -106, -32, -64, 8, 11, -param3 - 12);
                                              }
                                              if (this.field_j == 2) {
                                                this.spawnProjectileFromShip(-11, 16777215, param0, -108, 32, -64, 8, 11, 4 - param3);
                                              }
                                              if (this.field_j == 3) {
                                                this.spawnProjectileFromShip(-10, 16777215, param0, -110, -96, -32, 8, 11, -param3 - 14);
                                              }
                                              if (this.field_j == 3) {
                                                this.spawnProjectileFromShip(-10, 16777215, param0, -123, 96, -32, 8, 11, -param3 + 6);
                                              }
                                              if (this.field_j == 2) {
                                                this.spawnProjectileFromShip(-9, 16776960, param0, -124, -128, -16, 4, 11, -16 - param3);
                                              }
                                              if (this.field_j == 2) {
                                                this.spawnProjectileFromShip(-9, 16776960, param0, -113, 128, -16, 4, 11, 8 - param3);
                                              }
                                              if (3 == this.field_j) {
                                                this.spawnProjectileFromShip(-11, 16776960, param0, -109, -32, -64, 4, 11, -param3 - 12);
                                              }
                                              if (this.field_j == 4) {
                                                this.spawnProjectileFromShip(-11, 16776960, param0, -107, 32, -64, 4, 11, 4 - param3);
                                              }
                                              if (this.field_j == 4) {
                                                this.spawnProjectileFromShip(-10, 65280, param0, -113, -192, -8, 2, 11, -param3 - 14);
                                              }
                                              if (this.field_j == 5) {
                                                this.spawnProjectileFromShip(-10, 65280, param0, -117, 192, -8, 2, 11, -param3 + 6);
                                              }
                                              if (this.field_j == 3) {
                                                this.spawnProjectileFromShip(-9, 65280, param0, -110, -256, 0, 2, 11, -param3 - 16);
                                              }
                                              if (4 == this.field_j) {
                                                this.spawnProjectileFromShip(-9, 65280, param0, -121, 256, 0, 2, 11, 8 - param3);
                                              }
                                              if (5 == this.field_j) {
                                                LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l >> 1, 12, 0, 13, 30);
                                              }
                                              if (this.field_j >= 5) {
                                                this.field_j = 0;
                                              }
                                            }
                                          }
                                        }
                                      } else {
                                        if (this.field_j == 2) {
                                          this.spawnProjectileFromShip(-11, 65280, param0, -115, -32, -64, 2, 11, -param3 - 12);
                                          this.spawnProjectileFromShip(-11, 65280, param0, -119, 32, -64, 2, 11, -param3 + 4);
                                          this.spawnProjectileFromShip(-9, 65280, param0, -108, -128, -16, 2, 11, -param3 - 16);
                                          this.spawnProjectileFromShip(-9, 65280, param0, -110, 128, -16, 2, 11, 8 - param3);
                                        }
                                        if (this.field_j == 3) {
                                          this.spawnProjectileFromShip(-10, 65280, param0, -127, -96, -32, 2, 11, -param3 - 14);
                                          this.spawnProjectileFromShip(-10, 65280, param0, -119, 96, -32, 2, 11, 6 - param3);
                                          this.spawnProjectileFromShip(-11, 65280, param0, -105, -32, -64, 2, 11, -param3 - 12);
                                          this.spawnProjectileFromShip(-9, 65280, param0, -122, -256, 0, 2, 11, -param3 - 16);
                                        }
                                        if (this.field_j == 4) {
                                          this.spawnProjectileFromShip(-11, 65280, param0, -125, 32, -64, 2, 11, -param3 + 4);
                                          this.spawnProjectileFromShip(-10, 65280, param0, -108, -192, -8, 2, 11, -14 - param3);
                                          this.spawnProjectileFromShip(-9, 65280, param0, -118, 256, 0, 2, 11, 8 - param3);
                                        }
                                        if (this.field_j == 5) {
                                          this.spawnProjectileFromShip(-10, 65280, param0, -127, 192, -8, 2, 11, -param3 + 6);
                                          this.spawnProjectileFromShip(-11, 65280, param0, -120, -64, -48, 1, 11, -param3 - 13);
                                          this.spawnProjectileFromShip(-11, 65280, param0, -106, 64, -48, 1, 11, 5 - param3);
                                        }
                                        if (this.field_j == 5) {
                                          LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l >> 1, 12, 0, 13, 30);
                                        }
                                        if (this.field_j >= 5) {
                                          this.field_j = 0;
                                        }
                                      }
                                    } else {
                                      if (this.field_j == 2) {
                                        this.spawnProjectileFromShip(-11, 16776960, param0, -113, -32, -64, 4, 11, -param3 - 12);
                                        this.spawnProjectileFromShip(-9, 16776960, param0, -108, -128, -16, 4, 11, -param3 - 16);
                                      }
                                      if (3 == this.field_j) {
                                        this.spawnProjectileFromShip(-11, 16776960, param0, -116, 32, -64, 4, 11, 4 - param3);
                                        this.spawnProjectileFromShip(-9, 16776960, param0, -123, 128, -16, 4, 11, 8 - param3);
                                      }
                                      if (4 == this.field_j) {
                                        this.spawnProjectileFromShip(-10, 16776960, param0, -109, -96, -32, 4, 11, -14 - param3);
                                      }
                                      if (5 == this.field_j) {
                                        this.spawnProjectileFromShip(-10, 16776960, param0, -119, 96, -32, 4, 11, 6 - param3);
                                      }
                                      if (this.field_j == 7) {
                                        this.spawnProjectileFromShip(-11, 16776960, param0, -120, -32, -64, 4, 11, -12 - param3);
                                        this.spawnProjectileFromShip(-9, 16776960, param0, -119, -256, 0, 4, 11, -param3 - 16);
                                      }
                                      if (this.field_j == 8) {
                                        this.spawnProjectileFromShip(-11, 16776960, param0, -128, 32, -64, 4, 11, 4 - param3);
                                        this.spawnProjectileFromShip(-9, 16776960, param0, -122, 256, 0, 4, 11, -param3 + 8);
                                      }
                                      if (9 == this.field_j) {
                                        this.spawnProjectileFromShip(-10, 16776960, param0, -109, -192, -8, 4, 11, -param3 - 14);
                                      }
                                      if (this.field_j == 10) {
                                        this.spawnProjectileFromShip(-10, 16776960, param0, -122, 192, -8, 4, 11, -param3 + 6);
                                      }
                                      if (this.field_j == 5 ||
                                        this.field_j == 10) {
                                        LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l >> 1, 12, 0, 15, 60);
                                      }
                                      if (this.field_j >= 10) {
                                        this.field_j = 0;
                                      }
                                    }
                                  } else {
                                    if (this.field_j == 2) {
                                      this.spawnProjectileFromShip(-11, 16776960, param0, -115, -32, -64, 4, 11, -12 - param3);
                                      this.spawnProjectileFromShip(-9, 65280, param0, -118, -128, -16, 2, 11, -param3 - 16);
                                    }
                                    if (this.field_j == 3) {
                                      this.spawnProjectileFromShip(-11, 16776960, param0, -107, 32, -64, 4, 11, -param3 + 4);
                                      this.spawnProjectileFromShip(-9, 65280, param0, -110, 128, -16, 2, 11, -param3 + 8);
                                    }
                                    if (this.field_j == 4) {
                                      this.spawnProjectileFromShip(-10, 16776960, param0, -112, -96, -32, 4, 11, -14 - param3);
                                    }
                                    if (this.field_j == 5) {
                                      this.spawnProjectileFromShip(-10, 16776960, param0, -125, 96, -32, 4, 11, 6 - param3);
                                    }
                                    if (this.field_j == 7) {
                                      this.spawnProjectileFromShip(-11, 16776960, param0, -124, -32, -64, 4, 11, -param3 - 12);
                                      this.spawnProjectileFromShip(-9, 65280, param0, -125, -256, 0, 2, 11, -param3 - 16);
                                    }
                                    if (this.field_j == 8) {
                                      this.spawnProjectileFromShip(-11, 16776960, param0, -118, 32, -64, 4, 11, -param3 + 4);
                                      this.spawnProjectileFromShip(-9, 65280, param0, -120, 256, 0, 2, 11, -param3 + 8);
                                    }
                                    if (this.field_j == 9) {
                                      this.spawnProjectileFromShip(-10, 16776960, param0, -123, -192, -8, 4, 11, -param3 - 14);
                                    }
                                    if (this.field_j == 10) {
                                      this.spawnProjectileFromShip(-10, 16776960, param0, -104, 192, -8, 4, 11, 6 - param3);
                                    }
                                    if (this.field_j == 5 ||
                                      this.field_j == 10) {
                                      LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l >> 1, 12, 0, 14, 40);
                                    }
                                    if (this.field_j >= 10) {
                                      this.field_j = 0;
                                    }
                                  }
                                }
                              } else {
                                if (this.field_j == 4) {
                                  this.spawnProjectileFromShip(-11, 16776960, param0, -124, -32, -64, 4, 11, -param3 - 12);
                                  this.spawnProjectileFromShip(-9, 16776960, param0, -115, -128, -16, 4, 11, -param3 - 16);
                                }
                                if (6 == this.field_j) {
                                  this.spawnProjectileFromShip(-11, 16776960, param0, -125, 32, -64, 4, 11, -param3 + 4);
                                  this.spawnProjectileFromShip(-9, 16776960, param0, -109, 128, -16, 4, 11, -param3 + 8);
                                }
                                if (this.field_j == 8) {
                                  this.spawnProjectileFromShip(-10, 16776960, param0, -109, -96, -32, 4, 11, -14 - param3);
                                  this.spawnProjectileFromShip(-8, 65280, param0, -108, -192, -8, 2, 11, -18 - param3);
                                }
                                if (this.field_j == 10) {
                                  this.spawnProjectileFromShip(-10, 16776960, param0, -111, 96, -32, 4, 11, -param3 + 6);
                                  this.spawnProjectileFromShip(-8, 65280, param0, -128, 192, -8, 2, 11, -param3 + 10);
                                }
                                if (this.field_j == 5 ||
                                  this.field_j == 10) {
                                  LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l >> 1, 12, 0, 15, 60);
                                }
                                if (10 <= this.field_j) {
                                  this.field_j = 0;
                                }
                              }
                            } else {
                              if (this.field_j == 4) {
                                this.spawnProjectileFromShip(-11, 16776960, param0, -112, -32, -64, 4, 11, -12 - param3);
                                this.spawnProjectileFromShip(-9, 65280, param0, -108, -128, -16, 2, 11, -16 - param3);
                              }
                              if (6 == this.field_j) {
                                this.spawnProjectileFromShip(-11, 16776960, param0, -110, 32, -64, 4, 11, 4 - param3);
                                this.spawnProjectileFromShip(-9, 65280, param0, -108, 128, -16, 2, 11, -param3 + 8);
                              }
                              if (this.field_j == 8) {
                                this.spawnProjectileFromShip(-10, 16776960, param0, -122, -96, -32, 4, 11, -14 - param3);
                                this.spawnProjectileFromShip(-8, 65280, param0, -105, -192, -8, 2, 11, -18 - param3);
                              }
                              if (this.field_j == 10) {
                                this.spawnProjectileFromShip(-10, 16776960, param0, -108, 96, -32, 4, 11, 6 - param3);
                                this.spawnProjectileFromShip(-8, 65280, param0, -123, 192, -8, 2, 11, -param3 + 10);
                              }
                              if (this.field_j == 5 ||
                                this.field_j == 10) {
                                LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l >> 1, 12, 0, 14, 40);
                              }
                              if (this.field_j >= 10) {
                                this.field_j = 0;
                              }
                            }
                          } else {
                            if (this.field_j == 2) {
                              this.spawnProjectileFromShip(-11, 65280, param0, -126, -32, -64, 2, 11, -12 - param3);
                              this.spawnProjectileFromShip(-9, 65280, param0, -114, -128, -16, 2, 11, -param3 - 16);
                            }
                            if (this.field_j == 3) {
                              this.spawnProjectileFromShip(-11, 65280, param0, -126, 32, -64, 2, 11, 4 - param3);
                              this.spawnProjectileFromShip(-9, 65280, param0, -105, 128, -16, 2, 11, 8 - param3);
                            }
                            if (4 == this.field_j) {
                              this.spawnProjectileFromShip(-10, 65280, param0, -110, -96, -32, 2, 11, -param3 - 14);
                            }
                            if (this.field_j == 5) {
                              this.spawnProjectileFromShip(-10, 65280, param0, -111, 96, -32, 2, 11, -param3 + 6);
                            }
                            if (5 == this.field_j) {
                              LoginMethodCookie.playSoundEffect(2 * FullscreenCountdownAndTooltipState.field_l / 5, 12, 0, 13, 30);
                            }
                            if (this.field_j >= 5) {
                              this.field_j = 0;
                            }
                          }
                        }
                      } else {
                        if (this.field_j == 4) {
                          this.spawnProjectileFromShip(-11, 16776960, param0, -113, -32, -64, 4, 11, -12 - param3);
                        }
                        if (this.field_j == 6) {
                          this.spawnProjectileFromShip(-11, 16776960, param0, -113, 32, -64, 4, 11, -param3 + 4);
                        }
                        if (8 == this.field_j) {
                          this.spawnProjectileFromShip(-10, 65280, param0, -119, -96, -32, 2, 11, -14 - param3);
                        }
                        if (10 == this.field_j) {
                          this.spawnProjectileFromShip(-10, 65280, param0, -109, 96, -32, 2, 11, -param3 + 6);
                        }
                        if (this.field_j == 5) {
                          this.spawnProjectileFromShip(-9, 65280, param0, -120, -128, -16, 2, 11, -16 - param3);
                        }
                        if (this.field_j == 7) {
                          this.spawnProjectileFromShip(-9, 65280, param0, -127, 128, -16, 2, 11, 8 - param3);
                        }
                        if (5 == this.field_j ||
                          this.field_j == 10) {
                          LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l * 2 / 5, 12, 0, 14, 40);
                        }
                        if (this.field_j >= 10) {
                          this.field_j = 0;
                        }
                      }
                    }
                  } else {
                    if (this.field_j == 4) {
                      this.spawnProjectileFromShip(-11, 65280, param0, -115, -32, -64, 2, 11, -param3 - 12);
                    }
                    if (this.field_j == 6) {
                      this.spawnProjectileFromShip(-11, 65280, param0, -125, 32, -64, 2, 11, -param3 + 4);
                    }
                    if (this.field_j == 8) {
                      this.spawnProjectileFromShip(-10, 65280, param0, -113, -96, -32, 2, 11, -param3 - 14);
                    }
                    if (this.field_j == 10) {
                      this.spawnProjectileFromShip(-10, 65280, param0, -111, 96, -32, 2, 11, 6 - param3);
                    }
                    if (this.field_j == 5 ||
                      this.field_j == 10) {
                      LoginMethodCookie.playSoundEffect(2 * FullscreenCountdownAndTooltipState.field_l / 5, 12, 0, 15, 75);
                    }
                    if (10 <= this.field_j) {
                      this.field_j = 0;
                    }
                  }
                }
              }
            } else {
              if (this.field_j == 5) {
                this.spawnProjectileFromShip(-13, 16776960, param0, -119, -64, -64, 4, 11, -16 + param3);
              }
              if (this.field_j == 15) {
                this.spawnProjectileFromShip(-13, 65280, param0, -112, 64, -64, 2, 11, -param3 + 8);
              }
              if (this.field_j == 25) {
                this.spawnProjectileFromShip(-13, 65280, param0, -106, -64, -64, 2, 11, param3 - 16);
              }
              if (this.field_j == 35) {
                this.spawnProjectileFromShip(-13, 16776960, param0, -109, 64, -64, 4, 11, -param3 + 8);
              }
              if (this.field_j % 6 == 0) {
                LoginMethodCookie.playSoundEffect(3 * FullscreenCountdownAndTooltipState.field_l / 10, 12, 0, 15, 75);
              }
              if (this.field_j >= 40) {
                this.field_j = 0;
              }
            }
          } else {
            if (this.field_j == 4) {
              this.spawnProjectileFromShip(-13, 65280, param0, -125, -64, -64, 2, 11, param3 - 16);
            }
            if (this.field_j == 12) {
              this.spawnProjectileFromShip(-13, 65280, param0, -128, 64, -64, 2, 11, 8 - param3);
            }
            if (this.field_j == 4 ||
              this.field_j == 12) {
              LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l * 3 / 10, 12, 0, 14, 50);
            }
            if (this.field_j >= 16) {
              this.field_j = 0;
            }
          }
          if (param1 > -33) {
            this.field_m = -64;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_374_0 = var6;
          stackIn_374_1 = new StringBuilder().append("bf.E(");
          if (param0 == null) {
            stackIn_375_2 = "null";
          } else {
            stackIn_375_2 = "{...}";
          }
          stackIn_377_1 = ((StringBuilder) (Object) stackIn_374_1).append(stackIn_375_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_378_2 = "null";
          } else {
            stackIn_378_2 = "{...}";
          }
          stackIn_380_1 = ((StringBuilder) (Object) stackIn_377_1).append(stackIn_378_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_381_2 = "null";
          } else {
            stackIn_381_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_374_0), ((StringBuilder) (Object) stackIn_380_1).append(stackIn_381_2).append(')').toString());
        }
    }

    final void drawPlayfieldEntity(int param0, int param1) {
        int stackIn_107_0 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        var12 = StarCannon.field_A;
        var3 = 512;
        if (param0 != 65535) {
          this.field_l = 44;
        }
        regionExit1: {
          if (0 < this.field_k) {
            var4 = (param1 >> 4) + this.field_f;
            var9 = this.field_q;
            if (0 != var9) {
              if (1 == var9) {
                if (PendingAchievementStatusRequest.field_h == 1) {
                  AsyncUrlDownload.field_f[5 + this.field_v].drawWithIntensity(-16 + var4, this.field_u - 16, 256);
                } else {
                  AsyncUrlDownload.field_f[this.field_v].drawWithIntensity(-16 + var4, this.field_u - 16, var3);
                }
              } else {
                if (var9 != 2) {
                  if (3 != var9) {
                    if (var9 == 4) {
                      AsyncUrlDownload.field_f[this.field_v + 25].drawWithIntensity(var4 - 16, -16 + this.field_u, var3);
                    } else {
                      if (var9 == 5) {
                        AsyncUrlDownload.field_f[this.field_v + 20].drawWithIntensity(var4 - 16, this.field_u - 16, var3);
                      } else {
                        if (var9 != 6 &&
                          var9 != 14) {
                          if (var9 == 7) {
                            if (!(FrameTimer.field_e.field_k <= 0)) {
                              PendingRankingTableRequest.field_m[1].draw(var4 - 16, this.field_u - 16);
                            }
                          } else {
                            if (var9 != 8 &&
                              var9 != 9) {
                              if (var9 == 10) {
                                if ((DropTargetWidgetContainer.field_w != null)) {
                                  if (3 > this.field_l) {
                                    if (this.field_l == 0) {
                                      var9 = 257;
                                    } else {
                                      var9 = (this.field_l != 1) ? 256 : 256;
                                    }
                                    stackIn_107_0 = (2 != this.field_l) ? 0 : 16711680;
                                    var10 = stackIn_107_0;
                                    var11 = ~var10 & 65793 - var9;
                                    SoftwareRasterizer.fillCircleAlpha(var4, this.field_u, 20 + this.field_o, var10 | var9 * 96, 32);
                                    SoftwareRasterizer.fillCircleAlpha(var4, this.field_u, this.field_o + 19, var9 * 160 | var10, 32);
                                    var10 = 255 * var9 | var10;
                                    SoftwareRasterizer.fillCircleAlpha(var4, this.field_u, 18 + this.field_o, var10, 32);
                                    SoftwareRasterizer.fillCircleAlpha(var4, this.field_u, this.field_o + 17, var10 | var11 * 32, 32);
                                    SoftwareRasterizer.fillCircleAlpha(var4, this.field_u, 16 + this.field_o, var11 * 96 | var10, 32);
                                    SoftwareRasterizer.fillCircleAlpha(var4, this.field_u, 14 + this.field_o, 160 * var11 | var10, 32);
                                    SoftwareRasterizer.fillCircleAlpha(var4, this.field_u, 12 + this.field_o, var10 | var11 * 240, 32);
                                  }
                                  DropTargetWidgetContainer.field_w[this.field_v * 8 + this.field_l].draw(var4 - 16, -16 + this.field_u);
                                }
                                break regionExit1;
                              }
                              switch (var9) {
                                case 11:
                                  SliderWidget.field_E[this.field_v].drawWithIntensity(-64 + var4, this.field_u - 64, 256);
                                  break regionExit1;
                                case 12:
                                  AccountNameAvailabilityValidator.field_j[this.field_v].drawWithIntensity(var4 - 16, -16 + (this.field_u - 32), var3);
                                  break regionExit1;
                                case 21:
                                  FullscreenFocusCanvas.field_e[this.field_v].drawWithIntensity(-48 + var4, -32 + this.field_u, 256);
                                  break regionExit1;
                                case 13:
                                  if (0 >= FrameTimer.field_e.field_k) {
                                    break regionExit1;
                                  }
                                  PendingRankingTableRequest.field_m[2].draw(var4 - 16, -16 + this.field_u);
                                  AlphaWidgetContainer.field_A[this.field_o % 14].drawAdditive(-8 + var4, this.field_u - 16, 3 * this.field_o);
                                  if (StarCannon.field_z != -1) {
                                    break regionExit1;
                                  }
                                  if (-1 != ValidationStatusWidget.field_L) {
                                    break regionExit1;
                                  }
                                  AlphaWidgetContainer.field_A[this.field_o % 14].drawAdditive(-12 + var4 + FullscreenNoticeResources.nextGameplayRandomInt(-128, 8), this.field_u - (20 - FullscreenNoticeResources.nextGameplayRandomInt(-2, 8)), 2 * this.field_o);
                                  AlphaWidgetContainer.field_A[this.field_o % 14].drawAdditive(-14 + (var4 + FullscreenNoticeResources.nextGameplayRandomInt(param0 - 65437, 12)), -22 + (this.field_u + FullscreenNoticeResources.nextGameplayRandomInt(34, 12)), this.field_o);
                                  break regionExit1;
                                case 15:
                                  if (this.field_v > 4) {
                                    this.field_v = 4;
                                  }
                                  IndexedSpriteLoadingAndMenuGraphics.field_c[this.field_v].drawWithIntensity(var4 - 128, -128 + this.field_u, 256);
                                  break regionExit1;
                                case 16:
                                  if (this.field_v > 4) {
                                    this.field_v = 4;
                                  }
                                  BossSpritesAndAccountHints.field_d[this.field_v].drawWithIntensity(var4 - 128, -128 + this.field_u, 256);
                                  break regionExit1;
                                case 17:
                                  RadialSelectorWidget.field_H[this.field_v].drawWithIntensity(-16 + var4, this.field_u - 16, var3);
                                  break regionExit1;
                                case 18:
                                  var7 = (int)(16.0 * Math.sin(0.1 * (double)this.field_u));
                                  var8 = (int)(Math.cos(0.1 * (double)this.field_u) * 16.0);
                                  AsyncUrlDownload.field_f[25 + this.field_v].drawWithIntensity(-var7 + (-16 + var4), -16 + (this.field_u - var8), var3);
                                  AsyncUrlDownload.field_f[25 + this.field_v].drawWithIntensity(var7 + (var4 - 16), var8 - 16 + this.field_u, var3);
                                  AsyncUrlDownload.field_f[25 + this.field_v].drawWithIntensity(-16 + (var4 - var8), -16 + this.field_u + var7, var3);
                                  AsyncUrlDownload.field_f[this.field_v + 25].drawWithIntensity(var8 + (-16 + var4), this.field_u - 16 - var7, var3);
                                  break regionExit1;
                                case 19:
                                  AsyncUrlDownload.field_f[this.field_v + 25].drawWithIntensity(-16 + var4, -16 + this.field_u, var3);
                                  break regionExit1;
                                default:
                                  break regionExit1;
                                case 22:
                                  ProxySocketConnector.field_f[this.field_l].draw(-64 + var4, -64 + this.field_u);
                                  break regionExit1;
                              }
                            }
                            if (!(0 >= FrameTimer.field_e.field_k)) {
                              PendingRankingTableRequest.field_m[3 + this.field_v].draw(-16 + var4, this.field_u - 16);
                            }
                          }
                          break regionExit1;
                        }
                        if (FrameTimer.field_e.field_k > 0) {
                          PendingRankingTableRequest.field_m[0].draw(var4 - 16, -16 + this.field_u);
                        }
                      }
                    }
                  } else {
                    PulseLaserAndInputState.field_a[this.field_v].drawWithIntensity(var4 - 32, this.field_u - 16, var3);
                  }
                } else {
                  if (1 != PendingAchievementStatusRequest.field_h) {
                    AsyncUrlDownload.field_f[10 + this.field_v].drawWithIntensity(-16 + var4, this.field_u - 16, var3);
                  } else {
                    AsyncUrlDownload.field_f[this.field_v + 15].drawWithIntensity(var4 - 16, this.field_u - 16, 256);
                  }
                }
              }
            } else {
              var5 = this.field_m >> 2;
              var6 = Math.abs(-this.field_v + 2);
              if (this.field_z == 0) {
                var5++;
              }
              if (0 > this.field_z) {
                var5 += 2;
              }
              if (0 < SpriteState.field_p &&
                !ArchiveProvider.field_d) {
                SoftwareRasterizer.fillCircleAlpha(var4, this.field_u, SpriteState.field_p, 65535, -(SpriteState.field_p * 255 / RotarySelectorRenderer.field_l) + 256);
              } else if (0 < UtcCalendarAndPacketHelpers.field_d &&
                !ArchiveProvider.field_d) {
                for (var9 = 0; 314 > var9; var9 += 16) {
                  var10 = var4 + (int)(Math.cos((double)(var9 + UtcCalendarAndPacketHelpers.field_d) / 50.1) * (double)UtcCalendarAndPacketHelpers.field_d);
                  var11 = (int)(Math.sin((double)(var9 + UtcCalendarAndPacketHelpers.field_d) / 50.1) * (double)UtcCalendarAndPacketHelpers.field_d) + this.field_u;
                  SoftwareRasterizer.fillCircleAlpha(var10, var11, 3, 65535, 128);
                }
              } else {
                SoftwareRasterizer.fillCircleAlpha(4 + (var4 - this.field_v), this.field_u, 20, 24831, 32);
                SoftwareRasterizer.fillCircleAlpha(var4 + (4 - this.field_v), this.field_u, 19, 41215, 32);
                SoftwareRasterizer.fillCircleAlpha(var4 + 4 - this.field_v, this.field_u, 18, 65535, 32);
                SoftwareRasterizer.fillCircleAlpha(var4 - (-4 + this.field_v), this.field_u, 17, 2162687, 32);
                SoftwareRasterizer.fillCircleAlpha(-this.field_v + var4 + 4, this.field_u, 16, 6356991, 32);
                SoftwareRasterizer.fillCircleAlpha(var4 + (4 - this.field_v), this.field_u, 14, 10551295, 32);
                SoftwareRasterizer.fillCircleAlpha(-this.field_v + (var4 + 4), this.field_u, 12, 15794175, 32);
              }
              var9 = MenuScreen.field_j;
              switch (var9) {
                case 5:
                  if (DraggableWidgetContainer.field_G % 2 == 0 ||
                    ArchiveProvider.field_d) {
                    IntHashTable.field_c[this.field_v].draw(-16 + var4, this.field_u - 16);
                  }
                  ValidationStatusIcon.field_C[var5].drawTintedGray(-4 + var4, 7 + this.field_u, 16711680);
                  break;
                case 20:
                  if (DraggableWidgetContainer.field_G % 2 == 0 ||
                    ArchiveProvider.field_d) {
                    IntHashTable.field_c[this.field_v].draw(var4 - 16, -16 + this.field_u);
                  }
                  ValidationStatusIcon.field_C[var5].drawTintedGray(var4 - var6, 3 + this.field_u, 16711680);
                  ValidationStatusIcon.field_C[var5].drawTintedGray(var4 - (-4 + var6), this.field_u + 3, 16711680);
                  ValidationStatusIcon.field_C[var5].drawTintedGray(var6 + (var4 - 8), 3 + this.field_u, 16711680);
                  ValidationStatusIcon.field_C[var5].drawTintedGray(-12 + (var4 + var6), this.field_u + 3, 16711680);
                  break;
                case 15:
                  ValidationStatusIcon.field_C[var5].drawTintedGray(-var6 + 2 + var4, this.field_u + 3, 16711680);
                  ValidationStatusIcon.field_C[var5].drawTintedGray(var6 + (var4 - 10), this.field_u + 3, 16711680);
                  if (0 == DraggableWidgetContainer.field_G % 2 ||
                    ArchiveProvider.field_d) {
                    IntHashTable.field_c[this.field_v].draw(-16 + var4, -16 + this.field_u);
                  }
                  ValidationStatusIcon.field_C[var5].drawTintedGray(var4 - 4, 7 + this.field_u, 16711680);
                  break;
                case 10:
                  ValidationStatusIcon.field_C[var5].drawTintedGray(-var6 + (2 + var4), 3 + this.field_u, 16711680);
                  ValidationStatusIcon.field_C[var5].drawTintedGray(var6 + (-10 + var4), 3 + this.field_u, 16711680);
                  if (DraggableWidgetContainer.field_G % 2 != 0 &&
                    !ArchiveProvider.field_d) {
                    break;
                  }
                  IntHashTable.field_c[this.field_v].draw(-16 + var4, this.field_u - 16);
                  break;
                default:
                  break;
              }
            }
          }
        }
    }

    PlayfieldEntity(int param0, int param1, int param2, int param3) {
        int stackIn_3_1 = 0;
        if (param3 != 0) {
          stackIn_3_1 = 2;
        } else {
          stackIn_3_1 = 4;
        }
        this.field_v = stackIn_3_1;
        this.field_g = 0;
        this.field_u = param1;
        this.field_t = 0;
        this.field_j = 0;
        this.field_p = false;
        this.field_m = 0;
        this.field_l = 0;
        this.field_k = 1;
        this.field_h = null;
        this.field_q = param3;
        this.field_f = param0;
        this.field_i = param2;
        this.field_z = 0;
        this.field_n = 0;
        this.field_o = 0;
        this.field_r = 0;
        if (this.field_q == 0) {
          this.field_k = 1;
        }
        if (this.field_q == 1) {
          this.field_k = AccountRequestState.field_d * 2 / 3 + 1;
        }
        if (this.field_q == 2) {
          this.field_k = AccountRequestState.field_d + 1;
        }
        if (this.field_q == 3) {
          this.field_k = 51 + 4 * AccountRequestState.field_d;
        }
        if (this.field_q == 4) {
          this.field_k = 2 * AccountRequestState.field_d + 2;
        }
        if (this.field_q == 5) {
          this.field_k = 3 + AccountRequestState.field_d;
        }
        if (this.field_q == 10) {
          if (FullscreenNoticeResources.nextGameplayRandomInt(-2, 2) == 0) {
            this.field_l = FullscreenNoticeResources.nextGameplayRandomInt(-128, 3);
            if (0 == PendingAchievementStatusRequest.field_h &&
              ClientExceptionSupport.field_c >= 6) {
              this.field_l = FullscreenNoticeResources.nextGameplayRandomInt(-127, 7);
            }
            if (PendingAchievementStatusRequest.field_h == 1 &&
              10 <= ClientExceptionSupport.field_c) {
              this.field_l = FullscreenNoticeResources.nextGameplayRandomInt(53, 7);
            }
            if (PendingAchievementStatusRequest.field_h == 2 &&
              ClientExceptionSupport.field_c >= 16) {
              this.field_l = FullscreenNoticeResources.nextGameplayRandomInt(7, 7);
            }
            if (PendingAchievementStatusRequest.field_h == 3 &&
              ClientExceptionSupport.field_c >= 17) {
              this.field_l = FullscreenNoticeResources.nextGameplayRandomInt(99, 7);
            }
          } else {
            this.field_l = FullscreenNoticeResources.nextGameplayRandomInt(-127, 4) + 3;
          }
          if (this.field_l == 5) {
            this.field_l = 7;
          }
        }
        if (this.field_q == 12) {
          this.field_k = 100 + AccountRequestState.field_d * 3;
        }
        if (this.field_q == 21) {
          this.field_k = 100 + 20 * AccountRequestState.field_d;
        }
        if (11 == this.field_q) {
          this.field_k = 50 * AccountRequestState.field_d + 200 << 2;
          if (PendingAchievementStatusRequest.field_h == 3) {
            this.field_k = this.field_k >> 2;
          }
        }
        if (this.field_q == 15) {
          this.field_k = 50 * AccountRequestState.field_d + 500 << 2;
          if (WhirlpoolHasher.field_l == 2) {
            this.field_k = AccountRequestState.field_d * 50 + 750 << 2;
          }
          if (PendingAchievementStatusRequest.field_h == 3) {
            this.field_k = this.field_k >> 2;
          }
        }
        if (this.field_q == 16) {
          this.field_k = 50 * AccountRequestState.field_d + 2000 << 2;
          if (PendingAchievementStatusRequest.field_h == 3) {
            this.field_k = this.field_k >> 2;
          }
        }
        if (this.field_q == 17) {
          this.field_k = 2 * AccountRequestState.field_d + 1;
        }
        if (this.field_q == 18) {
          this.field_k = 30 + AccountRequestState.field_d * 5;
        }
        if (this.field_q == 19) {
          this.field_k = 20 + 4 * AccountRequestState.field_d;
        }
        if (this.field_q == 22) {
          this.field_k = 1;
        }
    }

    static {
        field_x = new WeaponInstructionsAndLoginMethod();
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
