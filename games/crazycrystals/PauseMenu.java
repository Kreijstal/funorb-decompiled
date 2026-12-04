/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PauseMenu extends MenuOverlay {
    static TooltipRenderer field_i;
    static RgbSprite field_f;
    private int field_g;
    private MenuSelectionInput field_e;
    static RgbSprite field_k;
    static String field_h;
    static int field_j;

    public static void clearPauseMenuAssets(int param0) {
        try {
          field_k = null;
          field_i = null;
          field_f = null;
          field_h = null;
          if (param0 != -1) {
            PauseMenu.clearPauseMenuAssets(105);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "p.E(" + param0 + ')');
        }
    }

    final void updateOverlayPointer(boolean param0) {
        boolean discarded$0 = false;
        if (!param0) {
          return;
        }
        try {
          this.field_e.updatePointerSelectionFromBounds(157, ScoreTallyRevealPhase.field_n, 26, (byte) 76, 325);
          discarded$0 = this.applyPauseMenuSelection((byte) 69);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "p.C(" + param0 + ')');
        }
    }

    private final void drawPauseMenuRow(int param0, int param1, int param2, boolean param3) {
        int stackIn_5_0 = 0;
        int stackIn_11_0 = 0;
        PalettedBitmapFont stackIn_34_0 = null;
        String stackIn_35_1 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        var14 = CrazyCrystals.field_B;
        try {
          stackIn_5_0 = (!param3) ? 12640511 : 16777215;
          var5_int = stackIn_5_0;
          var6 = 157;
          var7 = 168;
          if (param0 != -17) {
            return;
          }
          var8 = 26;
          ScoreTransferStep.drawMenuButtonFrame(var8, param3, param1, var6, var7, false);
          stackIn_11_0 = (param3) ? 1 : 0;
          var9 = stackIn_11_0;
          if (param2 != 0) {
            if (1 != param2) {
              if (param2 != 2) {
                if (param2 == 3) {
                  ScoreTallyRevealPhase.field_m.drawRightAligned(MembershipOfferSupport.field_b, this.field_g, param1 + 17, var9, -1);
                  HighScoreTableRequest.drawVolumeTrack((byte) 61, this.field_g, param1, StrongCacheEntry.field_r, var5_int);
                } else {
                  if (ScoreModifierCountStep.field_k != param2) {
                    if (param2 == AccountDialogActions.field_g) {
                      var10 = ScoreTallyRevealPhase.field_m.stringWidth(PlayerResultState.field_d);
                      var11 = ScoreTallyRevealPhase.field_m.stringWidth(StyledWidgetRenderer.field_t);
                      var12 = ScoreTallyRevealPhase.field_m.stringWidth(LoginPanel.field_D);
                      if (var12 > var11) {
                        var11 = var12;
                      }
                      var13 = 240 + (var10 - var11) / 2;
                      ScoreTallyRevealPhase.field_m.drawRightAligned(PlayerResultState.field_d, var13, 17 + param1, var9, -1);
                      stackIn_34_0 = ScoreTallyRevealPhase.field_m;
                      if (MouseWheelInput.field_j) {
                        stackIn_35_1 = StyledWidgetRenderer.field_t;
                      } else {
                        stackIn_35_1 = LoginPanel.field_D;
                      }
                      ((PalettedBitmapFont) (Object) stackIn_34_0).drawString(stackIn_35_1, var13, param1 + 17, var9, -1);
                    } else {
                      if (QuickChatParameterType.field_c == param2) {
                        ScoreTallyRevealPhase.field_m.drawCentred(TooltipRenderer.field_k, 240, 17 + param1, var9, -1);
                      }
                    }
                  } else {
                    ScoreTallyRevealPhase.field_m.drawCentred(ArchiveProgressDisplay.field_e, 240, param1 + 17, var9, -1);
                  }
                }
              } else {
                ScoreTallyRevealPhase.field_m.drawRightAligned(EncodedNameLoginCredentials.field_m, this.field_g, param1 + 17, var9, -1);
                HighScoreTableRequest.drawVolumeTrack((byte) 61, this.field_g, param1, KeyTile.field_m, var5_int);
              }
            } else {
              ScoreTallyRevealPhase.field_m.drawCentred(DialogMessagePane.field_J, 240, 17 + param1, var9, -1);
            }
          } else {
            ScoreTallyRevealPhase.field_m.drawCentred(ResumeLoginMenu.field_k, 240, 17 + param1, var9, -1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var5), "p.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    private final boolean applyPauseMenuSelection(byte param0) {
        boolean stackIn_87_0 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var2_intLifetime1;
        var3 = CrazyCrystals.field_B;
        try {
          if (param0 != 69) {
            return true;
          }
          if (this.field_e.field_c == 0 &&
            this.field_e.isClickOrConfirmRequested(true)) {
            AlternateUsernameLoginCredentials.field_p = null;
            return true;
          }
          if (this.field_e.field_c == 1 &&
            this.field_e.isClickOrConfirmRequested(true)) {
            LevelRestartAndClientServices.restartCurrentLevel(true, false);
            AlternateUsernameLoginCredentials.field_p = null;
            return true;
          }
          if (this.field_e.field_c == 2) {
            if (this.field_e.isLeftPressed(96) &&
              KeyTile.field_m > 0) {
              KeyTile.field_m = KeyTile.field_m - 8;
              if (KeyTile.field_m < 0) {
                KeyTile.field_m = 0;
              }
              TextLayout.field_d.playSampleWithPan(StyledWidgetRenderer.field_x[0], 100, 96 * KeyTile.field_m, 8192);
            }
            if (this.field_e.isRightPressed(125) &&
              KeyTile.field_m < 64) {
              KeyTile.field_m = KeyTile.field_m + 8;
              if (64 < KeyTile.field_m) {
                KeyTile.field_m = 64;
              }
              TextLayout.field_d.playSampleWithPan(StyledWidgetRenderer.field_x[0], 100, KeyTile.field_m * 96, 8192);
            }
            if (this.field_e.isHomePressed(true) &&
              KeyTile.field_m > 0) {
              KeyTile.field_m = 0;
              TextLayout.field_d.playSampleWithPan(StyledWidgetRenderer.field_x[0], 100, 96 * KeyTile.field_m, 8192);
            }
            if (this.field_e.isEndPressed(-19741) &&
              KeyTile.field_m < 64) {
              KeyTile.field_m = 64;
              TextLayout.field_d.playSampleWithPan(StyledWidgetRenderer.field_x[0], 100, 96 * KeyTile.field_m, 8192);
            }
            if (this.field_e.isPointerHeld(param0 ^ -70)) {
              var2_int = -6 - this.field_g + ScoreModifierCountStep.field_i;
              if (var2_int >= 0) {
                if (var2_int > 64) {
                  var2_int = 64;
                }
              } else {
                var2_int = 0;
              }
              if (this.field_e.isClickOrConfirmRequested(true) ||
                var2_int != KeyTile.field_m) {
                KeyTile.field_m = var2_int;
                TextLayout.field_d.playSampleWithPan(StyledWidgetRenderer.field_x[0], 100, 96 * KeyTile.field_m, 8192);
              }
            } else {
              if (this.field_e.isClickOrConfirmRequested(true)) {
                TextLayout.field_d.playSampleWithPan(StyledWidgetRenderer.field_x[0], 100, 96 * KeyTile.field_m, 8192);
              }
            }
          }
          if (3 == this.field_e.field_c) {
            if (this.field_e.isLeftPressed(96) &&
              StrongCacheEntry.field_r > 0) {
              MostCrystalsBonus.setMusicVolume(-658435066, -8 + StrongCacheEntry.field_r);
            }
            if (this.field_e.isRightPressed(107) &&
              StrongCacheEntry.field_r < 64) {
              MostCrystalsBonus.setMusicVolume(-658435066, 8 + StrongCacheEntry.field_r);
            }
            if (this.field_e.isHomePressed(true) &&
              0 < StrongCacheEntry.field_r) {
              MostCrystalsBonus.setMusicVolume(-658435066, 0);
            }
            if (this.field_e.isEndPressed(-19741) &&
              StrongCacheEntry.field_r < 64) {
              MostCrystalsBonus.setMusicVolume(-658435066, 64);
            }
            if (this.field_e.isPointerHeld(-1)) {
              var2_intLifetime1 = ScoreModifierCountStep.field_i + (-6 - this.field_g);
              if (var2_intLifetime1 >= 0) {
                if (var2_intLifetime1 > 64) {
                  var2_intLifetime1 = 64;
                }
              } else {
                var2_intLifetime1 = 0;
              }
              if (StrongCacheEntry.field_r != var2_intLifetime1) {
                MostCrystalsBonus.setMusicVolume(-658435066, var2_intLifetime1);
              }
            }
          }
          if (ScoreModifierCountStep.field_k == this.field_e.field_c &&
            this.field_e.isClickOrConfirmRequested(true)) {
            BombTallyStep.toggleFullscreenMode(this.field_e.field_i, 0);
            this.field_e.resetPointerSelection(param0 ^ -70, true, -1);
            return true;
          }
          if (AccountDialogActions.field_g == this.field_e.field_c &&
            this.field_e.isClickOrConfirmRequested(true)) {
            stackIn_87_0 = !(MouseWheelInput.field_j);
            MouseWheelInput.field_j = stackIn_87_0;
          }
          if (QuickChatParameterType.field_c != this.field_e.field_c) {
            return false;
          }
          if (!this.field_e.isClickOrConfirmRequested(true)) {
            return false;
          }
          AlternateUsernameLoginCredentials.field_n = true;
          AlternateUsernameLoginCredentials.field_p = null;
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "p.B(" + param0 + ')');
        }
    }

    final boolean handleOverlayKeyEvent(byte param0) {
        RuntimeException var2 = null;
        boolean stackIn_5_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 29) {
            return true;
          }
          if (WallTile.field_q == 13) {
            AlternateUsernameLoginCredentials.field_p = null;
            return true;
          }
          this.field_e.handleVerticalNavigation(0);
          stackIn_5_0 = this.applyPauseMenuSelection((byte) 69);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "p.F(" + param0 + ')');
        }
    }

    PauseMenu(boolean param0) {
        int fieldTemp$5 = 0;
        int fieldTemp$6 = 0;
        int fieldTemp$7 = 0;
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          PasswordValidator.field_p = 4;
          if (0 < DelayedIncomingPacket.field_l) {
            fieldTemp$5 = PasswordValidator.field_p;
            PasswordValidator.field_p = PasswordValidator.field_p + 1;
            ScoreModifierCountStep.field_k = fieldTemp$5;
          } else {
            ScoreModifierCountStep.field_k = -2;
          }
          fieldTemp$6 = PasswordValidator.field_p;
          PasswordValidator.field_p = PasswordValidator.field_p + 1;
          AccountDialogActions.field_g = fieldTemp$6;
          fieldTemp$7 = PasswordValidator.field_p;
          PasswordValidator.field_p = PasswordValidator.field_p + 1;
          QuickChatParameterType.field_c = fieldTemp$7;
          ScoreTallyRevealPhase.field_n = -(PasswordValidator.field_p * 26 / 2) + 241;
          this.field_e = new MenuSelectionInput(PasswordValidator.field_p);
          this.field_e.resetPointerSelection(-1, param0, this.field_e.findOptionAt((byte) -24, 26, ScoreModifierCountStep.field_i, 325, ScoreTallyRevealPhase.field_n, 157, IsaacRandom.field_h));
          var2_int = FriendlyFirePenalty.field_l.stringWidth(EncodedNameLoginCredentials.field_m);
          var3 = FriendlyFirePenalty.field_l.stringWidth(MembershipOfferSupport.field_b);
          if (var3 > var2_int) {
            var2_int = var3;
          }
          this.field_g = (-79 + var2_int + 480) / 2;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "p.<init>(" + param0 + ')');
        }
    }

    final void drawOverlay(byte param0) {
        int var2_int = 0;
        int var3 = 0;
        Object stackIn_6_0;
        int stackIn_6_1;
        int stackIn_6_2;
        int stackIn_6_3;
        Object stackIn_7_0;
        boolean stackIn_7_4;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = CrazyCrystals.field_B;
        try {
          FriendlyFirePenalty.drawFramedBoardBackdrop(PasswordValidator.field_p + 2, 8, false);
          for (var2_int = 0; var2_int < PasswordValidator.field_p; var2_int++) {
            stackIn_6_0 = this;
            stackIn_6_1 = -17;
            stackIn_6_2 = ScoreTallyRevealPhase.field_n + 26 * var2_int;
            stackIn_6_3 = var2_int;
            if (var2_int != this.field_e.field_c) {
              stackIn_7_0 = this;
              stackIn_7_4 = false;
            } else {
              stackIn_7_0 = this;
              stackIn_7_4 = true;
            }
            this.drawPauseMenuRow(stackIn_6_1, stackIn_6_2, stackIn_6_3, stackIn_7_4);
          }
          if (param0 < 71) {
            PauseMenu.clearPauseMenuAssets(53);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "p.D(" + param0 + ')');
        }
    }

    static {
        field_h = "This is you.";
        field_j = 0;
    }
}
