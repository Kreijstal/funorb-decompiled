/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DetonateTimedTileChange extends RestoreOriginalTileChange {
    static int[] field_q;
    static int field_r;

    DetonateTimedTileChange(PacketBuffer param0) {
        this(param0.readUnsignedByte(16711935), param0.readUnsignedByte(16711935));
    }

    DetonateTimedTileChange(int param0, int param1) {
        super(param0, param1);
        this.field_j = 3;
    }

    private final void applyDamageAtTile(BoardChangeAnimation param0, int param1, int param2, byte param3) {
        BattleScreen var8 = param0.field_o;
        if (param3 != 83) {
          field_r = -32;
        }
        BattleState var6 = var8.field_h;
        if (param2 < 0 ||
          var6.width <= param2) {
          return;
        }
        if (0 > param1 ||
          param1 >= var6.height) {
          return;
        }
        CreatureActor var7 = var8.getCreatureActorAtTile(param1, false, param2);
        if (var7 == null) {
          return;
        }
        try {
          var7.field_s.applyDamageOrHealing(48, 45);
          param0.addChild(27799, new DamagePopupAnimation(var8, var7, 45));
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "wp.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    private final void applyTileCreatureDamage(byte param0, int param1, int param2, BattleState param3) {
        BattleCreature var5 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        try {
          if (0 <= param2 &&
            param3.width > param2) {
            if (param1 >= 0 &&
              param3.height > param1) {
              var5 = param3.tiles[param2][param1].occupant;
              if (var5 != null) {
                var5.applyDamageOrHealing(-94, 45);
              }
              if (param0 != -116) {
                field_r = -38;
              }
              return;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_14_0 = var5_ref;
          stackIn_14_1 = new StringBuilder().append("wp.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    public static void releaseStatics(int param0) {
        field_q = null;
        if (param0 <= 58) {
          DetonateTimedTileChange.releaseStatics(44);
        }
    }

    final void applyToBattle(boolean param0, BattleState param1) {
        try {
          this.applyTileCreatureDamage((byte) -116, this.field_o, this.field_n, param1);
          this.applyTileCreatureDamage((byte) -116, this.field_o, -1 + this.field_n, param1);
          this.applyTileCreatureDamage((byte) -116, this.field_o, 1 + this.field_n, param1);
          this.applyTileCreatureDamage((byte) -116, this.field_o - 1, this.field_n, param1);
          this.applyTileCreatureDamage((byte) -116, this.field_o + 1, this.field_n, param1);
          super.applyToBattle(param0, param1);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "wp.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void updateLobbyGameOptionControls(boolean param0, LobbyGameRosterEntry param1, int param2, boolean param3) {
        LobbyOptionWidget dupTemp$0 = null;
        int var17_int = 0;
        int var24 = 0;
        int stackIn_8_0 = 0;
        int stackIn_12_0 = 0;
        int stackIn_22_0 = 0;
        LobbyOptionWidget stackIn_34_0 = null;
        boolean stackIn_35_1 = false;
        LobbyOptionWidget stackIn_41_0 = null;
        boolean stackIn_42_1 = false;
        int stackIn_55_0 = 0;
        int stackIn_63_0 = 0;
        int stackIn_71_0 = 0;
        LobbyOptionWidget stackIn_87_0 = null;
        boolean stackIn_88_1 = false;
        LobbyOptionWidget stackIn_94_0 = null;
        boolean stackIn_94_1 = false;
        boolean stackIn_95_2 = false;
        LobbyOptionWidget stackIn_97_0 = null;
        int stackIn_97_1 = 0;
        int stackIn_97_2 = 0;
        boolean stackIn_100_1 = false;
        LobbyOptionWidget stackIn_104_0 = null;
        boolean stackIn_105_1 = false;
        int stackIn_109_0 = 0;
        LobbyOptionWidget stackIn_123_0 = null;
        boolean stackIn_124_1 = false;
        LobbyOptionWidget stackIn_127_0 = null;
        boolean stackIn_128_1 = false;
        LobbyOptionWidget stackIn_132_0 = null;
        boolean stackIn_133_1 = false;
        LobbyOptionWidget stackIn_136_0 = null;
        boolean stackIn_137_1 = false;
        String stackIn_154_0 = null;
        LobbyOptionWidget stackIn_158_0 = null;
        boolean stackIn_159_1 = false;
        LobbyOptionWidget stackIn_161_0 = null;
        boolean stackIn_162_1 = false;
        int stackIn_168_0 = 0;
        int stackIn_212_0 = 0;
        int stackIn_225_0 = 0;
        LobbyOptionWidget stackIn_325_0 = null;
        boolean stackIn_326_1 = false;
        LobbyOptionWidget stackIn_331_0 = null;
        boolean stackIn_331_1 = false;
        boolean stackIn_332_2 = false;
        int stackIn_335_1 = 0;
        byte stackIn_335_2 = 0;
        int stackIn_335_3 = 0;
        LobbyOptionWidget stackIn_337_0 = null;
        boolean stackIn_338_1 = false;
        LobbyOptionWidget stackIn_342_0 = null;
        boolean stackIn_343_1 = false;
        RuntimeException stackIn_352_0 = null;
        StringBuilder stackIn_352_1 = null;
        String stackIn_353_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8_int = 0;
        String var8 = null;
        LobbyOptionWidget[] var8_array = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        LobbyOptionWidget var17 = null;
        int var18 = 0;
        Object var18_ref = null;
        Object var19 = null;
        Object var20 = null;
        Object var21 = null;
        int var22_int = 0;
        Object var22 = null;
        int var23 = 0;
        Object var25 = null;
        String var25_ref = null;
        int var26 = 0;
        int var27 = 0;
        LobbyOptionWidget var28 = null;
        LobbyOptionWidget var29 = null;
        LobbyOptionWidget[] var30 = null;
        Object var31 = null;
        String var31_ref = null;
        String var32 = null;
        String var33 = null;
        Object var25Lifetime1;
        Object var31Lifetime1;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        int var8_intLifetime1;
        int var16Lifetime1;
        int var18Lifetime1;
        int var16Lifetime2;
        var26 = BachelorFridge.field_y;
        try {
          if (param3) {
            stackIn_12_0 = (ChargeAttackEvent.field_y) ? 0 : 1;
            var4_int = stackIn_12_0;
          } else {
            if (ZombiesEvent.isLobbyGameSetupPanelOpen(-122)) {
              stackIn_8_0 = (!param1.field_Zb) ? 1 : 0;
            } else {
              stackIn_8_0 = 0;
            }
            var4_int = stackIn_8_0;
          }
          boolean decompiledFrameRemainder1 = true;
          boolean decompiledFrameRemainder0 = true;
          var5 = param0 ? 1 : 0;
          if (param3) {
            decompiledFrameRemainder1 = !(2 > ArchiveLoadingProgress.field_c.length);
            if (decompiledFrameRemainder1) {
              if (param3) {
                stackIn_22_0 = (TileParticleBurst.field_k != -1) ? 1 : 0;
              } else {
                stackIn_22_0 = 0;
              }
              var6 = stackIn_22_0;
              decompiledFrameRemainder0 = (var6 != 0);
              if (decompiledFrameRemainder0) {
                var7 = TileParticleBurst.field_k;
                for (var8_int = 0; LevitateEvent.field_r.length > var8_int; var8_int++) {
                  LevitateEvent.field_r[var8_int] = (byte) 0;
                }
              }
            }
          } else {
            for (var6 = 0; var6 < 5; var6++) {
              if (var4_int != 0 &&
                PointerYAndBoardTileState.field_n[0][1 + var6].field_R != 0 &&
                param1.field_Kb != var6) {
                param1.field_Kb = var6;
                var5 = 1;
              }
              stackIn_34_0 = PointerYAndBoardTileState.field_n[0][1 + var6];
              stackIn_35_1 = (var4_int != 0);
              stackIn_34_0.field_u = stackIn_35_1;
              if (!IntrusiveDeque.field_c &&
                var6 == 3) {
                PointerYAndBoardTileState.field_n[0][1 + var6].field_u = false;
              }
              stackIn_41_0 = PointerYAndBoardTileState.field_n[0][var6 + 1];
              stackIn_42_1 = (var6 == param1.field_Kb);
              stackIn_41_0.field_t = stackIn_42_1;
            }
            if (PointerYAndBoardTileState.field_n[0][2].field_E) {
              if (!ZombiesEvent.isLobbyGameSetupPanelOpen(-117)) {
                MusicPatchPcmStream.field_m = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{SnowAnimation.field_w.field_Jb}, WelcomeTutorialLesson.field_o);
              } else {
                MusicPatchPcmStream.field_m = BacteriumVerticalSlideAnimation.field_p;
              }
            }
            decompiledFrameRemainder1 = !(2 > ArchiveLoadingProgress.field_c.length);
            if (decompiledFrameRemainder1) {
              if (param3) {
                stackIn_55_0 = (TileParticleBurst.field_k != -1) ? 1 : 0;
              } else {
                stackIn_55_0 = 0;
              }
              var6 = stackIn_55_0;
              decompiledFrameRemainder0 = (var6 != 0);
              if (decompiledFrameRemainder0) {
                var7 = TileParticleBurst.field_k;
                for (var8_int = 0; LevitateEvent.field_r.length > var8_int; var8_int++) {
                  LevitateEvent.field_r[var8_int] = (byte) 0;
                }
              }
            }
          }
          if ((decompiledFrameRemainder1) &&
            (decompiledFrameRemainder0)) {
            LevitateEvent.field_r[var7 / 8] = (byte)MassPoisonSpecial.bitwiseOr((int) LevitateEvent.field_r[var7 / 8], 1 << var7 % 8);
          }
          if (decompiledFrameRemainder1) {
            stackIn_63_0 = (!param3) ? 0 : -1;
            for (var7 = stackIn_63_0; ArchiveLoadingProgress.field_c.length > var7; var7++) {
              if (var6 != 0) {
                stackIn_71_0 = (TileParticleBurst.field_k != var7) ? 1 : 0;
              } else {
                stackIn_71_0 = 0;
              }
              var8_intLifetime1 = stackIn_71_0;
              if (var4_int != 0 &&
                PointerYAndBoardTileState.field_n[1][1 + var7].field_R != 0) {
                if (!param3) {
                  var9 = ArchiveLoadingProgress.field_c[var7];
                  if (param1.field_Pb != var9) {
                    var5 = 1;
                    param1.field_Pb = var9;
                  }
                } else {
                  if (var6 == 0) {
                    if (var7 == -1) {
                      for (var9 = 0; var9 < LevitateEvent.field_r.length; var9++) {
                        LevitateEvent.field_r[var9] = (byte) 0;
                      }
                    } else {
                      LevitateEvent.field_r[var7 / 8] = (byte)ClanLabelAndArtworkState.bitwiseXor((int) LevitateEvent.field_r[var7 / 8], 1 << MissileLaunchTileReveal.bitwiseAnd(var7, 7));
                    }
                  }
                }
              }
              if (param3) {
                if (var7 == -1) {
                  PointerYAndBoardTileState.field_n[1][var7 + 1].field_t = true;
                  for (var9 = 0; ArchiveLoadingProgress.field_c.length > var9; var9++) {
                    dupTemp$0 = PointerYAndBoardTileState.field_n[1][var7 + 1];
                    stackIn_94_0 = dupTemp$0;
                    stackIn_94_1 = dupTemp$0.field_t;
                    stackIn_95_2 = ((LevitateEvent.field_r[var9 / 8] & 1 << (var9 & 7)) == 0);
                    stackIn_94_0.field_t = stackIn_94_1 & stackIn_95_2;
                  }
                } else {
                  stackIn_97_0 = PointerYAndBoardTileState.field_n[1][var7 + 1];
                  stackIn_97_1 = ~(LevitateEvent.field_r[var7 / 8] & 1 << (var7 & 7));
                  stackIn_97_2 = -1;
                  stackIn_100_1 = (stackIn_97_1 != stackIn_97_2);
                  stackIn_97_0.field_t = stackIn_100_1;
                }
              } else {
                var9 = ArchiveLoadingProgress.field_c[var7];
                stackIn_87_0 = PointerYAndBoardTileState.field_n[1][var7 + 1];
                stackIn_88_1 = (var9 == param1.field_Pb);
                stackIn_87_0.field_t = stackIn_88_1;
              }
              stackIn_104_0 = PointerYAndBoardTileState.field_n[1][var7 + 1];
              stackIn_105_1 = (var4_int != 0) && (var8_intLifetime1 == 0);
              stackIn_104_0.field_u = stackIn_105_1;
            }
          }
          stackIn_109_0 = (!param3) ? 1 : 0;
          for (var6Lifetime1 = stackIn_109_0; var6Lifetime1 < 3; var6Lifetime1++) {
            var28 = PointerYAndBoardTileState.field_n[2][var6Lifetime1];
            if (var4_int != 0 &&
              var28.field_R != 0) {
              if (param3) {
                if (var6Lifetime1 != 0) {
                  FreezerAssetLoader.field_n = FreezerAssetLoader.field_n ^ var6Lifetime1;
                } else {
                  FreezerAssetLoader.field_n = 0;
                }
              } else {
                if (var6Lifetime1 != param1.field_Lb) {
                  param1.field_Lb = var6Lifetime1;
                  var5 = 1;
                }
              }
            }
            stackIn_123_0 = var28;
            stackIn_124_1 = (var4_int != 0);
            stackIn_123_0.field_u = stackIn_124_1;
            if (param3) {
              if (0 == var6Lifetime1) {
                stackIn_136_0 = var28;
                stackIn_137_1 = (0 == FreezerAssetLoader.field_n);
                stackIn_136_0.field_t = stackIn_137_1;
              } else {
                stackIn_132_0 = var28;
                stackIn_133_1 = ((FreezerAssetLoader.field_n & var6Lifetime1) != 0);
                stackIn_132_0.field_t = stackIn_133_1;
              }
            } else {
              stackIn_127_0 = var28;
              stackIn_128_1 = ((var6Lifetime1 & param1.field_Lb) != 0);
              stackIn_127_0.field_t = stackIn_128_1;
            }
          }
          if (param3 &&
            BattleSpriteParticle.field_u > 1) {
            for (var6Lifetime2 = 0; var6Lifetime2 < BattleSpriteParticle.field_u + 1; var6Lifetime2++) {
              var29 = PointerYAndBoardTileState.field_n[3][var6Lifetime2];
              if (var4_int != 0 &&
                0 != var29.field_R) {
                RichTextLayout.field_h = var6Lifetime2;
              }
              if (var29.field_E &&
                var6Lifetime2 > 0) {
                if (null == FridgeFoodInstructionText.field_p) {
                  stackIn_154_0 = null;
                } else {
                  stackIn_154_0 = FridgeFoodInstructionText.field_p[var6Lifetime2 - 1];
                }
                var8 = stackIn_154_0;
                if (var8 != null) {
                  MusicPatchPcmStream.field_m = var8;
                }
              }
              stackIn_158_0 = var29;
              stackIn_159_1 = (RichTextLayout.field_h == var6Lifetime2);
              stackIn_158_0.field_t = stackIn_159_1;
              stackIn_161_0 = var29;
              stackIn_162_1 = (var4_int != 0);
              stackIn_161_0.field_u = stackIn_162_1;
            }
          }
          var6Lifetime3 = 0;
          for (var7 = 0; var7 < CreatureActionPanelState.field_q; var7++) {
            var30 = PointerYAndBoardTileState.field_n[var7 + 4];
            var8_array = var30;
            stackIn_168_0 = (param3) ? -1 : 0;
            for (var9 = stackIn_168_0; var9 < var30.length - 1; var9++) {
              var10 = 0;
              var11 = 0;
              var12 = 0;
              var13 = 0;
              var14 = 0;
              var15 = 0;
              if (var4_int != 0 &&
                var9 >= 0) {
                if (null != FridgeGridCell.field_c &&
                  FridgeGridCell.field_c[var7] != null &&
                  (FridgeGridCell.field_c[var7][var9] & ~ArenaTheme.field_d) > 0) {
                  var14 = 1;
                  var15 = CreatureFoodSlotEntry.highestSetBitMask(62, FridgeGridCell.field_c[var7][var9] & ~ArenaTheme.field_d);
                }
                if (DelegatingCanvas.field_b != null &&
                  DelegatingCanvas.field_b[var7] != null &&
                  ProxySocketConnector.field_f <= 0 &&
                  DelegatingCanvas.field_b[var7][var9]) {
                  var10 = 1;
                }
                if (null != DropTargetWidgetContainer.field_F &&
                  null != DropTargetWidgetContainer.field_F[var7]) {
                  var16 = DropTargetWidgetContainer.field_F[var7][var9];
                  if (var16 != 0 &&
                    !MembershipAccentColorState.field_l &&
                    ProxySocketConnector.field_f <= 0) {
                    var10 = 1;
                  }
                  if (var16 > 0 &&
                    QuickChatPhraseArchive.field_a < var16) {
                    var12 = 1;
                  }
                }
                if (ProceduralTextureMetadata.field_c != null &&
                  ProceduralTextureMetadata.field_c[var7] != null) {
                  var16Lifetime2 = ProceduralTextureMetadata.field_c[var7][var9];
                  if (0 < var16Lifetime2 &&
                    FullHealSpecial.field_q < var16Lifetime2) {
                    var11 = 1;
                  }
                  if (var16Lifetime2 != 0 &&
                    !MembershipAccentColorState.field_l &&
                    ProxySocketConnector.field_f <= 0) {
                    var10 = 1;
                  }
                }
                if (param3) {
                  if (null != MemberAccessMessages.field_c) {
                    if (null != MemberAccessMessages.field_c[var7]) {
                      stackIn_212_0 = (MemberAccessMessages.field_c[var7][var9]) ? 1 : 0;
                    } else {
                      stackIn_212_0 = 0;
                    }
                  } else {
                    stackIn_212_0 = 0;
                  }
                } else {
                  stackIn_212_0 = 0;
                }
                var13 = stackIn_212_0;
              }
              if (BananarangSpecial.field_r >= 2 &&
                InvincibleEvent.field_q[12]) {
                var12 = 0;
                var10 = 0;
                var14 = 0;
                var13 = 0;
                var11 = 0;
              }
              if (var10 == 0 &&
                var11 == 0 &&
                var12 == 0 &&
                var13 == 0 &&
                var14 == 0) {
                stackIn_225_0 = 0;
              } else {
                stackIn_225_0 = 1;
              }
              var16Lifetime1 = stackIn_225_0;
              ShieldSpecial.field_q = true;
              if (var16Lifetime1 == 0 &&
                var9 >= 0 &&
                WeightedObjectCache.field_h != null && (!param3 ||
                !ChargeAttackEvent.field_y)) {
                if (null == RestoreBaseTileFlags.field_o) {
                  EmailUpdateMessages.field_b = new boolean[CreatureActionPanelState.field_q];
                  RestoreBaseTileFlags.field_o = new byte[CreatureActionPanelState.field_q];
                }
                ShieldSpecial.field_q = false;
                FridgeFoodListTile.field_yb = false;
                for (var17_int = 0; var17_int < var7; var17_int++) {
                  EmailUpdateMessages.field_b[var17_int] = false;
                }
                BoardChangeAnimation.searchAllowedGameOptions(0, param3, -96, var9, -1, param1, -1, var7);
                if (2 <= BananarangSpecial.field_r &&
                  InvincibleEvent.field_q[12]) {
                  ShieldSpecial.field_q = true;
                }
                if (!ShieldSpecial.field_q) {
                  var16Lifetime1 = 1;
                }
              }
              var17 = var8_array[1 + var9];
              if (var4_int != 0 &&
                0 != var17.field_R) {
                if (param3) {
                  if (-1 == var9) {
                    for (var18 = var6Lifetime3; -1 + (var30.length + var6Lifetime3) > var18; var18++) {
                      MouseWheelInput.field_c[var18 / 8] = (byte)MissileLaunchTileReveal.bitwiseAnd((int) MouseWheelInput.field_c[var18 / 8], ~(1 << MissileLaunchTileReveal.bitwiseAnd(7, var18)));
                    }
                  } else {
                    MouseWheelInput.field_c[(var9 + var6Lifetime3) / 8] = (byte)ClanLabelAndArtworkState.bitwiseXor((int) MouseWheelInput.field_c[(var9 + var6Lifetime3) / 8], 1 << MissileLaunchTileReveal.bitwiseAnd(7, var6Lifetime3 + var9));
                  }
                } else {
                  if (var16Lifetime1 == 0 &&
                    (byte)var9 != param1.field_Eb[var7]) {
                    param1.field_Eb[var7] = (byte)var9;
                    var5 = 1;
                  }
                }
              }
              if (param3 &&
                var16Lifetime1 != 0) {
                MouseWheelInput.field_c[(var6Lifetime3 + var9) / 8] = (byte)MissileLaunchTileReveal.bitwiseAnd((int) MouseWheelInput.field_c[(var6Lifetime3 + var9) / 8], ~(1 << MissileLaunchTileReveal.bitwiseAnd(var9 + var6Lifetime3, 7)));
              }
              if (var9 >= 0 &&
                var17.field_E) {
                if (null != LobbyOptionAndEffectSprites.field_a) {
                  if (null != LobbyOptionAndEffectSprites.field_a[var7]) {
                    var18_ref = LobbyOptionAndEffectSprites.field_a[var7][var9];
                  } else {
                    var18_ref = null;
                  }
                } else {
                  var18_ref = null;
                }
                if (null != ChatComposerState.field_c) {
                  if (ChatComposerState.field_c[var7] != null) {
                    var19 = ChatComposerState.field_c[var7][var9];
                  } else {
                    var19 = null;
                  }
                } else {
                  var19 = null;
                }
                var20 = null;
                if (var19 != null &&
                  !((String) (var19)).equals(var18_ref)) {
                  var20 = var19;
                }
                var21 = null;
                if (var13 == 0) {
                  if (var10 == 0) {
                    if (var11 != 0) {
                      var22_int = -FullHealSpecial.field_q + ProceduralTextureMetadata.field_c[var7][var9];
                      if (1 != var22_int) {
                        var21 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{Integer.toString(var22_int)}, CreatureMovementDefinition.field_p);
                        var31 = var21;
                        var21 = var31;
                        var31Lifetime1 = var21;
                        var21 = var31Lifetime1;
                      } else {
                        var21 = CurveOperator.field_k;
                      }
                    }
                    if (var12 != 0) {
                      var31_ref = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{Integer.toString(QuickChatPhraseArchive.field_a), Integer.toString(DropTargetWidgetContainer.field_F[var7][var9])}, MarkBattleTileChange.field_o);
                      var21 = var31_ref;
                      var21 = var31_ref;
                      if (var21 != null) {
                        var21 = (String) (var21) + "<br>" + var31_ref;
                      } else {
                        var21 = var31_ref;
                      }
                    }
                    if (var14 != 0) {
                      var22 = MoveEvent.field_q;
                      if (0 < var15 &&
                        RatedMatchSetupPanel.field_j != null &&
                        var15 <= RatedMatchSetupPanel.field_j.length &&
                        null != RatedMatchSetupPanel.field_j[var15 - 1]) {
                        var22 = RatedMatchSetupPanel.field_j[var15 - 1][0];
                      }
                      if (var21 == null) {
                        var21 = var22;
                      } else {
                        var21 = (String) (var21) + "<br>" + (String) (var22);
                      }
                    }
                  } else {
                    var21 = LoginPanel.field_N;
                  }
                } else {
                  var21 = LoginIdentifierType.field_a;
                }
                if (var4_int != 0 &&
                  !ShieldSpecial.field_q) {
                  var22 = null;
                  var23 = 0;
                  if (FridgeFoodListTile.field_yb) {
                    var22 = "</col>" + QueuedByteAndShortPacket.field_j + "<col=A00000>";
                    var25 = var22;
                    var22 = var25;
                    var25Lifetime1 = var22;
                    var22 = var25Lifetime1;
                    var21 = var22;
                  }
                  for (var24 = 0; var7 > var24; var24++) {
                    if (EmailUpdateMessages.field_b[var24]) {
                      var25_ref = "</col>" + ClientSurfaceAndLobbyLabels.field_k[var24] + "<col=A00000>";
                      var22 = var25_ref;
                      var21 = var22;
                      var22 = var25_ref;
                      if (var22 == null) {
                        var22 = var25_ref;
                        var21 = var22;
                        var21 = var22;
                      } else {
                        var22 = (String) (var22) + ", " + var25_ref;
                        var23 = 1;
                      }
                    }
                  }
                  if (var23 == 0) {
                    var21 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{(String) (var22)}, SplitEvent.field_s);
                  } else {
                    var21 = TileSpriteParticleAnimation.field_i + (String) (var22);
                  }
                }
                if (var21 != null) {
                  var32 = "<col=A00000>" + (String) (var21);
                  var33 = RasterBuffer.replaceAllLiteral("<br><col=A00000>", "<br>", var32, -1);
                  if (var20 == null) {
                    var20 = var33;
                  } else {
                    var20 = (String) (var20) + "<br>" + var33;
                  }
                }
                if (var20 != null) {
                  MusicPatchPcmStream.field_m = (String) (var20);
                }
              }
              if (!param3) {
                boolean decompiledFrameRemainder2 = true;
                stackIn_337_0 = var17;
                if (ShieldSpecial.field_q) {
                  stackIn_335_1 = ~(byte)var9;
                  stackIn_335_2 = param1.field_Eb[var7];
                  stackIn_335_3 = -1;
                  if (stackIn_335_1 == (stackIn_335_2 ^ stackIn_335_3)) {
                    stackIn_338_1 = true;
                    decompiledFrameRemainder2 = false;
                  }
                }
                if (decompiledFrameRemainder2) {
                  stackIn_338_1 = false;
                }
                stackIn_337_0.field_t = stackIn_338_1;
              } else {
                if (var9 == -1) {
                  var17.field_t = true;
                  var27 = var6Lifetime3;
                  var18Lifetime1 = var27;
                  while (var27 < var6Lifetime3 + var30.length - 1) {
                    stackIn_331_0 = var17;
                    stackIn_331_1 = var17.field_t;
                    stackIn_332_2 = ((MouseWheelInput.field_c[var27 / 8] & 1 << (7 & var27)) == 0);
                    stackIn_331_0.field_t = stackIn_331_1 & stackIn_332_2;
                    var27++;
                  }
                } else {
                  stackIn_325_0 = var17;
                  stackIn_326_1 = ((MouseWheelInput.field_c[(var9 + var6Lifetime3) / 8] & 1 << (var9 + var6Lifetime3 & 7)) != 0);
                  stackIn_325_0.field_t = stackIn_326_1;
                }
              }
              stackIn_342_0 = var17;
              stackIn_343_1 = (var4_int != 0) && (var16Lifetime1 == 0);
              stackIn_342_0.field_u = stackIn_343_1;
            }
            var6Lifetime3 = var6Lifetime3 + (255 & StampedeSpecial.field_s[var7]);
          }
          if (var5 != 0) {
            if (param3) {
              return;
            }
            SliderTickRenderer.sendEditedGameOptions(-112, param2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_352_0 = var4;
          stackIn_352_1 = new StringBuilder().append("wp.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_353_2 = "null";
          } else {
            stackIn_353_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_352_0), ((StringBuilder) (Object) stackIn_352_1).append(stackIn_353_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void applyForAnimation(BoardChangeAnimation param0, int param1) {
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        BattleScreen var4 = null;
        BattleScreen var5 = null;
        try {
          if (param1 > -2) {
            return;
          }
          var4 = param0.field_o;
          var5 = var4;
          if (var4.field_h.tiles[this.field_n][this.field_o].terrain == 37) {
            param0.addChild(27799, new IndexedBattleSoundAction(8, 128));
          } else {
            param0.addChild(27799, new IndexedBattleSoundAction(60, 128));
          }
          param0.addChild(27799, new TileEffectAnimation(new CartoonExplosionAnimation(var5, this.field_n, this.field_o)));
          this.applyDamageAtTile(param0, this.field_o, this.field_n, (byte) 83);
          this.applyDamageAtTile(param0, this.field_o, -1 + this.field_n, (byte) 83);
          this.applyDamageAtTile(param0, this.field_o, this.field_n + 1, (byte) 83);
          this.applyDamageAtTile(param0, this.field_o - 1, this.field_n, (byte) 83);
          this.applyDamageAtTile(param0, 1 + this.field_o, this.field_n, (byte) 83);
          super.applyToBattle(false, var5.field_h);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("wp.B(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_q = new int[5];
    }
}
