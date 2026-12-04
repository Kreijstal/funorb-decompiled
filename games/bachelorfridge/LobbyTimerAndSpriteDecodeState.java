/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyTimerAndSpriteDecodeState {
    static int field_a;

    final static void advanceLobbyTransitions(boolean param0, byte param1) {
        int var3;
        var3 = BachelorFridge.field_y;
        if (param0) {
          ArchiveProceduralTextureProvider.field_e = false;
        } else {
          if (null == SnowAnimation.field_w) {
            ArchiveProceduralTextureProvider.field_e = false;
          }
        }
        if (param1 != 81) {
          return;
        }
        if (param0) {
          if (0 >= CrossedSineBandsOperator.field_q) {
            if (CreatureActionPanelState.field_p <= 0) {
              if (FridgeFontState.field_m > 0) {
                FridgeFontState.field_m = FridgeFontState.field_m - 1;
              }
            } else {
              CreatureActionPanelState.field_p = CreatureActionPanelState.field_p - 1;
            }
          } else {
            CrossedSineBandsOperator.field_q = CrossedSineBandsOperator.field_q - 1;
          }
        } else {
          if (SnowAnimation.field_w == null) {
            if (EffectBatch.field_n != null) {
              if (CrossedSineBandsOperator.field_q <= 0) {
                if (FridgeFontState.field_m > 0) {
                  FridgeFontState.field_m = FridgeFontState.field_m - 1;
                } else {
                  if (FridgeInterface.field_b > CreatureActionPanelState.field_p) {
                    if (CreatureActionPanelState.field_p == 0) {
                      ActiveBattleScreenState.assembleLobbyChatWidgets(0, true);
                    }
                    CreatureActionPanelState.field_p = CreatureActionPanelState.field_p + 1;
                  }
                }
              } else {
                CrossedSineBandsOperator.field_q = CrossedSineBandsOperator.field_q - 1;
              }
            } else {
              ArchiveProceduralTextureProvider.field_e = false;
              if (0 >= CreatureActionPanelState.field_p) {
                if (0 < FridgeFontState.field_m) {
                  FridgeFontState.field_m = FridgeFontState.field_m - 1;
                } else {
                  if (CrossedSineBandsOperator.field_q < FridgeInterface.field_b) {
                    if (CrossedSineBandsOperator.field_q == 0) {
                      ManifestFileEntry.initializeLobbyTabContents(2048);
                    }
                    CrossedSineBandsOperator.field_q = CrossedSineBandsOperator.field_q + 1;
                  }
                }
              } else {
                CreatureActionPanelState.field_p = CreatureActionPanelState.field_p - 1;
              }
            }
          } else {
            if (CrossedSineBandsOperator.field_q > 0) {
              CrossedSineBandsOperator.field_q = CrossedSineBandsOperator.field_q - 1;
            } else {
              if (CreatureActionPanelState.field_p <= 0) {
                if (FridgeFontState.field_m < FridgeInterface.field_b) {
                  if (FridgeFontState.field_m == 0) {
                    ActiveBattleScreenState.assembleLobbyChatWidgets(param1 - 81, false);
                  }
                  FridgeFontState.field_m = FridgeFontState.field_m + 1;
                }
              } else {
                CreatureActionPanelState.field_p = CreatureActionPanelState.field_p - 1;
              }
            }
          }
        }
    }

    final static Sprite buildFirstDecodedColorSprite(boolean param0) {
        int var5_int = 0;
        int var6 = 0;
        int var1;
        Object var3;
        int[] var5;
        int var7;
        int[] var8;
        int[] var11;
        int[] var13;
        byte[] var16;
        byte[] var17;
        var7 = BachelorFridge.field_y;
        var1 = InsanoSauceSpecial.field_s[0] * ArrayWidgetContainer.field_A[0];
        var16 = BananarangAnimation.field_P[0];
        if (!UnratedGameLabelState.field_b[0]) {
          var8 = new int[var1];
          for (var5_int = 0; var1 > var5_int; var5_int++) {
            var8[var5_int] = LoginIdentifierType.field_f[MissileLaunchTileReveal.bitwiseAnd((int) var16[var5_int], 255)];
          }
          var3 = new Sprite(LobbyRosterPanel.field_Bb, MassPoisonEvent.field_r, MartyrDefeatAnimation.field_j[0], AirstrikeAnimation.field_D[0], ArrayWidgetContainer.field_A[0], InsanoSauceSpecial.field_s[0], var8);
        } else {
          var17 = WrappedAngleInterpolator.field_d[0];
          var13 = new int[var1];
          var11 = var13;
          var5 = var11;
          for (var6 = 0; var6 < var1; var6++) {
            var5[var6] = MassPoisonSpecial.bitwiseOr(MissileLaunchTileReveal.bitwiseAnd(255, (int) var17[var6]) << 24, LoginIdentifierType.field_f[MissileLaunchTileReveal.bitwiseAnd(255, (int) var16[var6])]);
          }
          var3 = new ArgbSprite(LobbyRosterPanel.field_Bb, MassPoisonEvent.field_r, MartyrDefeatAnimation.field_j[0], AirstrikeAnimation.field_D[0], ArrayWidgetContainer.field_A[0], InsanoSauceSpecial.field_s[0], var13);
        }
        CreaturePartAnimationReference.releaseStatics(-18073);
        if (!param0) {
          LobbyTimerAndSpriteDecodeState.readChatAvailabilityFlags(28);
        }
        return (Sprite) (var3);
    }

    final static void readChatAvailabilityFlags(int param0) {
        if (param0 < 70) {
          return;
        }
        AlphaWidgetContainer.field_I = false;
        ToggleBoxPainter.field_j = BrickPatternOperator.field_m.readUnsignedByte(16711935) == 0 ? true : false;
    }

    static {
    }
}
