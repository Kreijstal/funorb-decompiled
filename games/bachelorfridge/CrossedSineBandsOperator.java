/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CrossedSineBandsOperator extends TextureOperator {
    static int field_q;
    private int field_m;
    static UiComponent field_l;
    static Sprite field_u;
    static IndexedSprite field_s;
    private int field_p;
    private int field_n;
    private int field_v;
    private int field_t;
    private int field_k;
    private int field_r;
    static int field_o;

    public static void releaseStatics(byte param0) {
        field_s = null;
        field_l = null;
        if (param0 != -128) {
          return;
        }
        field_u = null;
    }

    private final boolean isNearNegativeDiagonalSineBand(int param0, int param1, int param2) {
        int var4;
        int var5;
        boolean stackIn_6_0 = false;
        var4 = this.field_n * (param1 - param2) >> 12;
        var5 = ResizableModalDialog.field_R[(1047373 & var4 * 255) >> 12];
        var5 = (var5 << 12) / this.field_n;
        if (param0 != 0) {
          return true;
        }
        var5 = (var5 << 12) / this.field_p;
        var5 = var5 * this.field_m >> 12;
        stackIn_6_0 = (var5 > param1 + param2) && (param2 + param1 > -var5);
        return stackIn_6_0;
    }

    final static boolean handleBattleStatePacket(int param0) {
        int var8_int = 0;
        int var12 = 0;
        int stackIn_45_0 = 0;
        int stackIn_51_0 = 0;
        RuntimeException decompiledCaughtException = null;
        Object var1 = null;
        int var1_int = 0;
        int var2 = 0;
        int var3_int = 0;
        BattleState var3 = null;
        int var4_int = 0;
        PlayerMatchStats[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        String[] var6_ref_String__ = null;
        int var7 = 0;
        BattleState var8 = null;
        int var9 = 0;
        Object var10 = null;
        int var11_int = 0;
        BattleScreen var11 = null;
        int var13 = 0;
        Sprite var14 = null;
        CreatureProfile[] var15 = null;
        int var2Lifetime1;
        int var3_intLifetime1;
        int var4_intLifetime1;
        int var5Lifetime1;
        int var7Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        int var5Lifetime2;
        var13 = BachelorFridge.field_y;
        try {
          if (IncomingGamePacketState.field_a != 57 &&
            IncomingGamePacketState.field_a != 58) {
            var1 = null;
            if (param0 > -30) {
              field_l = (UiComponent) null;
            }
            if (PasswordSubstringAndLoginState.field_d) {
              var1 = ActiveBattleScreenState.field_c;
            } else {
              if (DirectionalCreatureSpriteReveal.field_n) {
                var1 = UiComponent.field_fb;
              }
            }
            if (var1 == null) {
              return false;
            }
            if (IncomingGamePacketState.field_a == 73) {
              ((BattleScreen) (var1)).field_h.read(-2, BrickPatternOperator.field_m);
              ((BattleScreen) (var1)).initializeBoardAndRosterActors(-67);
              ((BattleScreen) (var1)).prepareBattleOrders((byte) 77);
              return true;
            }
            if (IncomingGamePacketState.field_a == 74) {
              ((BattleScreen) (var1)).field_h.readTurnUpdates(CartoonExplosionAnimation.field_f, true, BrickPatternOperator.field_m);
              if (!((BattleScreen) (var1)).field_h.field_U.isEmpty(12917)) {
                ((BattleScreen) (var1)).field_g = ((BattleUpdate) (((BattleScreen) (var1)).field_h.field_U.beginBackward(6))).field_j;
              }
              ((BattleScreen) (var1)).field_m = false;
              ((BattleScreen) (var1)).collectPendingBattleEvents((byte) -117);
              ((BattleScreen) (var1)).field_cb = false;
              ((BattleScreen) (var1)).field_e.resetBattleCompletionReport((byte) 75);
              return true;
            }
            if (IncomingGamePacketState.field_a == 60) {
              if (var1 != null) {
                var2 = BrickPatternOperator.field_m.readUnsignedShort((byte) 66);
                stackIn_45_0 = (BrickPatternOperator.field_m.readUnsignedByte(16711935) != 1) ? 0 : 1;
                var3_int = stackIn_45_0;
                var4_int = BrickPatternOperator.field_m.readByte(true);
                var5 = BrickPatternOperator.field_m.readUnsignedByte(16711935);
                var6 = BrickPatternOperator.field_m.readUnsignedShort((byte) 127);
                if (0 == ((BattleScreen) (var1)).field_h.field_A) {
                  stackIn_51_0 = (0 != var2) ? 1 : 0;
                } else {
                  stackIn_51_0 = 0;
                }
                var7 = stackIn_51_0;
                ((BattleScreen) (var1)).field_h.setTurnPhase(var2, -16292, var3_int != 0);
                ((BattleScreen) (var1)).field_h.field_Q = var5;
                ((BattleScreen) (var1)).field_h.field_M = var4_int;
                if (((BattleScreen) (var1)).field_h.field_o == 2) {
                  ((BattleScreen) (var1)).showControlVictoryWarning(640, var4_int, var5);
                }
                if (var7 != 0) {
                  ((BattleScreen) (var1)).initializeBoardAndRosterActors(-68);
                }
                ((BattleScreen) (var1)).field_M = 0;
                ((BattleScreen) (var1)).field_p = -500 + var6;
                ((BattleScreen) (var1)).field_k = var6;
                ((BattleScreen) (var1)).field_m = true;
                ((BattleScreen) (var1)).field_Y = new CreatureOrder[7];
                ((BattleScreen) (var1)).field_u = var6;
                if (!((BattleScreen) (var1)).field_h.field_N) {
                  ((BattleScreen) (var1)).resetBattleAnimationClock((byte) 50);
                }
                ((BattleScreen) (var1)).clearCreatureSelection(10);
              }
              return true;
            }
            if (IncomingGamePacketState.field_a == 61) {
              return true;
            }
            if (75 == IncomingGamePacketState.field_a) {
              var2Lifetime2 = BrickPatternOperator.field_m.readUnsignedShort((byte) 121);
              ((BattleScreen) (var1)).field_u = var2Lifetime2;
              ((BattleScreen) (var1)).field_p = var2Lifetime2 - 500;
              ((BattleScreen) (var1)).beginOrderEntryPhase(false);
              return true;
            }
            if (IncomingGamePacketState.field_a == 84) {
              return true;
            }
            if (IncomingGamePacketState.field_a == 62) {
              var2Lifetime3 = BrickPatternOperator.field_m.readByte(true);
              var3 = ((BattleScreen) (var1)).field_h;
              var4 = new PlayerMatchStats[var3.playerCount];
              for (var5Lifetime2 = 0; var3.playerCount > var5Lifetime2; var5Lifetime2++) {
                var4[var5Lifetime2] = FridgeLevelManifest.decodePlayerMatchStats((byte) 85, BrickPatternOperator.field_m);
              }
              var3.endMatch(true, var2Lifetime3);
              var3.field_H = var4;
              if (0 == var3.field_A) {
                var14 = (Sprite) null;
                AccountServiceResult.showActiveArenaBattle((Sprite) null, (BattleScreen) (var1), (byte) -111);
                OrbitingCreatureHighlight.field_h = false;
                FramedMessageDialog.switchClientScreenMode(true, 3, false);
              }
              return true;
            }
            if (IncomingGamePacketState.field_a == 63) {
              ((BattleScreen) (var1)).field_h.field_h = BrickPatternOperator.field_m.readUnsignedByte(16711935);
              if (PasswordSubstringAndLoginState.field_d) {
                CreatureReferenceAndRemovalState.updateBattleReadyLabel((byte) 120);
              }
              return true;
            }
            if (IncomingGamePacketState.field_a == 64) {
              ((BattleScreen) (var1)).field_h.field_v = BrickPatternOperator.field_m.readUnsignedByte(16711935);
              return true;
            }
            if (IncomingGamePacketState.field_a == 65) {
              ((BattleScreen) (var1)).field_h.field_s = BrickPatternOperator.field_m.readUnsignedByte(16711935);
              return true;
            }
            if (IncomingGamePacketState.field_a == 66) {
              ((BattleScreen) (var1)).field_h.field_f = BrickPatternOperator.field_m.readUnsignedByte(16711935);
              if (PasswordSubstringAndLoginState.field_d) {
                AttackOrder.updateBattleTurnControlLabel((byte) -109);
              }
              return true;
            }
            if (IncomingGamePacketState.field_a != 67) {
              return false;
            }
            ((BattleScreen) (var1)).field_V = BrickPatternOperator.field_m.readUnsignedByte(16711935);
            if (PasswordSubstringAndLoginState.field_d) {
              AttackOrder.updateBattleTurnControlLabel((byte) -122);
            }
            return true;
          }
          BananarangAnimation.releaseBattleSpriteBanks(17035);
          TargetedAttackEvent.loadSharedStatisticsPanelAssets(true, IterableNodeHashTable.field_a);
          LobbyChatEntry.field_f = null;
          var1_int = BrickPatternOperator.field_m.readUnsignedByte(16711935);
          var2Lifetime1 = BrickPatternOperator.field_m.readUnsignedByte(16711935);
          var3_intLifetime1 = BrickPatternOperator.field_m.readUnsignedByte(16711935);
          var4_intLifetime1 = BrickPatternOperator.field_m.readUnsignedByte(16711935);
          var5Lifetime1 = BrickPatternOperator.field_m.readUnsignedByte(16711935);
          var6_ref_String__ = new String[BrickPatternOperator.field_m.readUnsignedByte(16711935)];
          var7Lifetime1 = BrickPatternOperator.field_m.readByte(true);
          for (var8_int = 0; var6_ref_String__.length > var8_int; var8_int++) {
            var6_ref_String__[var8_int] = BrickPatternOperator.field_m.readPrefixedString(0);
          }
          var8 = new BattleState(var1_int, var2Lifetime1, var3_intLifetime1, var4_intLifetime1, var5Lifetime1, var6_ref_String__);
          var9 = BrickPatternOperator.field_m.readUnsignedShort((byte) 80);
          var8.read(-2, BrickPatternOperator.field_m);
          var10 = null;
          if (var8.field_A == 0 &&
            var7Lifetime1 >= 0) {
            var11_int = BrickPatternOperator.field_m.readUnsignedByte(16711935);
            var15 = new CreatureProfile[var11_int];
            var10 = var15;
            for (var12 = 0; var12 < var11_int; var12++) {
              var15[var12] = FlyCaptureAnimation.decodeGameOptionEntry(BrickPatternOperator.field_m, 255);
            }
          }
          var11 = new BattleScreen(var8, var7Lifetime1, (CreatureProfile[]) (var10), true);
          var11.field_g = BrickPatternOperator.field_m.readInt(51);
          if (var8.field_A != 0) {
            EmailUpdateMessages.playClientMusicTrack(26219, ArenaCombatTutorialLesson.field_m);
            var11.initializeBoardAndRosterActors(-60);
            var11.field_k = var9;
            var11.field_p = -500 + var9;
            var11.field_u = var9;
            var11.field_m = true;
          }
          var11.tallyControlTileOwners(-57);
          if (IncomingGamePacketState.field_a == 57) {
            PasswordSubstringAndLoginState.field_d = true;
            ActiveBattleScreenState.field_c = var11;
            AttackOrder.updateBattleTurnControlLabel((byte) -119);
            CreatureReferenceAndRemovalState.updateBattleReadyLabel((byte) 122);
            TabbedWidgetContainer.initializeChatComposer((byte) -12);
          } else {
            UiComponent.field_fb = var11;
            DirectionalCreatureSpriteReveal.field_n = true;
          }
          WeightedObjectCache.field_a = false;
          OrbitingCreatureHighlight.field_h = true;
          ClientModeAndKeyboardState.field_m = -1;
          ArmPetAttackEffect.playIndexedClientMusicTrack((byte) 58, var2Lifetime1);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) (var1), "lfa.D(" + param0 + ')');
        }
    }

    final static void initializeGameAudioForCanvas(int param0, PlatformTaskDispatcher param1, boolean param2, byte param3, MidiPcmStream param4, java.awt.Component param5) {
        try {
          if (param3 <= 25) {
            java.awt.Component var7 = (java.awt.Component) null;
            CrossedSineBandsOperator.initializeGameAudioForCanvas(93, (PlatformTaskDispatcher) null, true, (byte) 13, (MidiPcmStream) null, (java.awt.Component) null);
          }
          StickySpecial.initializeClientAudioOutputs(param0, param0, 1024, param2, param1, 19299, param5, param4);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "lfa.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    final void finishDecoding(byte param0) {
        QuickChatLobbyMessages.initializeTextureSineAndCosineTables(4231);
        if (param0 != -68) {
          PacketBuffer var3 = (PacketBuffer) null;
          this.decodeParameter((byte) -6, (PacketBuffer) null, -101);
        }
    }

    final int[] getMonochromeRow(int param0, int param1) {
        int var5 = 0;
        int stackIn_9_0 = 0;
        int stackIn_12_0 = 0;
        int stackIn_15_0 = 0;
        int stackIn_18_0 = 0;
        int stackIn_21_0 = 0;
        int stackIn_24_0 = 0;
        int stackIn_27_0 = 0;
        int stackIn_30_0 = 0;
        int[] stackIn_33_0 = null;
        int stackIn_33_1 = 0;
        int stackIn_34_2 = 0;
        int[] var3;
        int var4;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int[] var12;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime1;
        int var8Lifetime2;
        int var9Lifetime1;
        int var9Lifetime2;
        int var10Lifetime1;
        int var10Lifetime2;
        var11 = BachelorFridge.field_y;
        if (param1 != 0) {
          return (int[]) null;
        }
        var12 = this.field_j.getMonochromeRow(param0, -1);
        var3 = var12;
        if (this.field_j.field_m) {
          var4 = ShapeRasterState.field_f[param0] - 2048;
          for (var5 = 0; AccountRequestField.field_d > var5; var5++) {
            var6 = -2048 + MaskBlendOperator.field_k[var5];
            var7 = var6 + this.field_v;
            if (var7 >= -2048) {
              stackIn_9_0 = var7;
            } else {
              stackIn_9_0 = 4096 + var7;
            }
            var7Lifetime1 = stackIn_9_0;
            if (var7Lifetime1 <= 2048) {
              stackIn_12_0 = var7Lifetime1;
            } else {
              stackIn_12_0 = var7Lifetime1 - 4096;
            }
            var7Lifetime2 = stackIn_12_0;
            var8 = this.field_t + var4;
            if (var8 < -2048) {
              stackIn_15_0 = 4096 + var8;
            } else {
              stackIn_15_0 = var8;
            }
            var8Lifetime1 = stackIn_15_0;
            if (2048 < var8Lifetime1) {
              stackIn_18_0 = var8Lifetime1 - 4096;
            } else {
              stackIn_18_0 = var8Lifetime1;
            }
            var8Lifetime2 = stackIn_18_0;
            var9 = this.field_k + var6;
            if (-2048 > var9) {
              stackIn_21_0 = var9 + 4096;
            } else {
              stackIn_21_0 = var9;
            }
            var9Lifetime1 = stackIn_21_0;
            if (2048 >= var9Lifetime1) {
              stackIn_24_0 = var9Lifetime1;
            } else {
              stackIn_24_0 = -4096 + var9Lifetime1;
            }
            var9Lifetime2 = stackIn_24_0;
            var10 = this.field_r + var4;
            if (var10 >= -2048) {
              stackIn_27_0 = var10;
            } else {
              stackIn_27_0 = 4096 + var10;
            }
            var10Lifetime1 = stackIn_27_0;
            if (2048 >= var10Lifetime1) {
              stackIn_30_0 = var10Lifetime1;
            } else {
              stackIn_30_0 = var10Lifetime1 - 4096;
            }
            var10Lifetime2 = stackIn_30_0;
            stackIn_33_0 = var12;
            stackIn_33_1 = var5;
            if (!this.isNearNegativeDiagonalSineBand(0, var8Lifetime2, var7Lifetime2) &&
              !this.isNearPositiveDiagonalSineBand(var10Lifetime2, var9Lifetime2, -106)) {
              stackIn_34_2 = 0;
            } else {
              stackIn_34_2 = 4096;
            }
            stackIn_33_0[stackIn_33_1] = stackIn_34_2;
          }
        }
        return var12;
    }

    public CrossedSineBandsOperator() {
        super(0, true);
        this.field_m = 4096;
        this.field_t = 0;
        this.field_k = 0;
        this.field_r = 2048;
        this.field_p = 8192;
        this.field_v = 2048;
        this.field_n = 12288;
    }

    final void decodeParameter(byte param0, PacketBuffer param1, int param2) {
        int var4_int = 0;
        int var5 = 0;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var5 = BachelorFridge.field_y;
        try {
          if (param0 != -71) {
            this.field_v = -29;
          }
          var4_int = param2;
          if (var4_int == 0) {
            this.field_v = param1.readUnsignedShort((byte) 83);
          } else {
            if (var4_int == 1) {
              this.field_t = param1.readUnsignedShort((byte) 102);
            } else {
              if (var4_int == 2) {
                this.field_k = param1.readUnsignedShort((byte) 115);
              } else {
                if (var4_int == 3) {
                  this.field_r = param1.readUnsignedShort((byte) 67);
                } else {
                  if (var4_int == 4) {
                    this.field_n = param1.readUnsignedShort((byte) 45);
                  } else {
                    if (var4_int == 5) {
                      this.field_m = param1.readUnsignedShort((byte) 118);
                    } else {
                      if (6 == var4_int) {
                        this.field_p = param1.readUnsignedShort((byte) 70);
                      }
                    }
                  }
                }
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_21_0 = var4;
          stackIn_21_1 = new StringBuilder().append("lfa.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param2).append(')').toString());
        }
    }

    private final boolean isNearPositiveDiagonalSineBand(int param0, int param1, int param2) {
        int var4;
        int var5;
        PacketBuffer var6;
        boolean stackIn_6_0 = false;
        var4 = this.field_n * (param0 + param1) >> 12;
        var5 = ResizableModalDialog.field_R[255 & var4 * 255 >> 12];
        var5 = (var5 << 12) / this.field_n;
        if (param2 > -29) {
          var6 = (PacketBuffer) null;
          this.decodeParameter((byte) -2, (PacketBuffer) null, 90);
        }
        var5 = (var5 << 12) / this.field_p;
        var5 = this.field_m * var5 >> 12;
        stackIn_6_0 = (var5 > param0 - param1) && (-var5 < -param1 + param0);
        return stackIn_6_0;
    }

    static {
        field_o = 10;
    }
}
