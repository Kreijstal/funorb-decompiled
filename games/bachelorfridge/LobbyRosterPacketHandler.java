/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyRosterPacketHandler extends LobbySpectateAndArchiveState {
    static String field_l;

    final static PackedCreatureMesh decodePackedCreatureMesh(boolean param0, BitPacketBuffer param1) {
        int var7 = 0;
        PackedCreatureMesh stackIn_23_0 = null;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        PackedCreatureMesh var5 = null;
        int var6 = 0;
        int var8 = 0;
        BitPacketBuffer var9 = null;
        var8 = BachelorFridge.field_y;
        try {
          var2_int = param1.readBits(8, (byte) -80);
          if (var2_int > 0) {
            throw new IllegalStateException("" + var2_int);
          }
          var3 = CreatureHitFlashAnimation.readBooleanBit((byte) -75, param1) ? 1 : 0;
          var4 = CreatureHitFlashAnimation.readBooleanBit((byte) -75, param1) ? 1 : 0;
          var5 = new PackedCreatureMesh();
          if (param0) {
            var9 = (BitPacketBuffer) null;
            LobbyRosterPacketHandler.decodePackedCreatureMesh(true, (BitPacketBuffer) null);
          }
          var5.field_g = (short)param1.readBits(16, (byte) 121);
          var5.field_x = BoxShadowSpriteState.readPackedShortArray(var5.field_x, 127, param1, 16);
          var5.field_O = BoxShadowSpriteState.readPackedShortArray(var5.field_O, 99, param1, 16);
          var5.field_r = BoxShadowSpriteState.readPackedShortArray(var5.field_r, 102, param1, 16);
          var5.field_K = (short)param1.readBits(16, (byte) -64);
          var5.field_C = BoxShadowSpriteState.readPackedShortArray(var5.field_C, 82, param1, 16);
          var5.field_h = BoxShadowSpriteState.readPackedShortArray(var5.field_h, 123, param1, 16);
          var5.field_t = BoxShadowSpriteState.readPackedShortArray(var5.field_t, 88, param1, 16);
          if (var3 != 0) {
            var5.field_i = (short)param1.readBits(16, (byte) 51);
            var5.field_f = BoxShadowSpriteState.readPackedShortArray(var5.field_f, 122, param1, 16);
            var5.field_N = BoxShadowSpriteState.readPackedShortArray(var5.field_N, 75, param1, 16);
            var5.field_b = BoxShadowSpriteState.readPackedShortArray(var5.field_b, 93, param1, 16);
            var5.field_F = BoxShadowSpriteState.readPackedShortArray(var5.field_F, 96, param1, 16);
            var5.field_c = BoxShadowSpriteState.readPackedShortArray(var5.field_c, 60, param1, 16);
            var5.field_e = BoxShadowSpriteState.readPackedShortArray(var5.field_e, 83, param1, 16);
          }
          if (var4 != 0) {
            param1.readBits(16, (byte) -85);
            var5.field_y = BoxShadowSpriteState.readPackedShortArray(var5.field_y, 90, param1, 16);
            var5.field_m = BoxShadowSpriteState.readPackedShortArray(var5.field_m, 59, param1, 16);
            var5.field_l = BoxShadowSpriteState.readPackedShortArray(var5.field_l, 97, param1, 16);
            var5.field_H = BoxShadowSpriteState.readPackedShortArray(var5.field_H, 96, param1, 16);
            var5.field_v = BoxShadowSpriteState.readPackedShortArray(var5.field_v, 75, param1, 16);
          }
          if (CreatureHitFlashAnimation.readBooleanBit((byte) -75, param1)) {
            var5.field_w = BoxShadowSpriteState.readPackedShortArray(var5.field_w, 81, param1, 16);
          }
          if (CreatureHitFlashAnimation.readBooleanBit((byte) -75, param1)) {
            var5.field_d = SpecialMoveDefinition.readPackedByteArray(var5.field_d, param1, (byte) 103, 16);
            var6 = 0;
            for (var7 = 0; var7 < var5.field_d.length; var7++) {
              if (var6 < (var5.field_d[var7] & 255)) {
                var6 = var5.field_d[var7] & 255;
              }
            }
            if (var6 != 0) {
              var5.field_n = (byte)(1 + var6);
            } else {
              var5.field_d = null;
            }
          }
          stackIn_23_0 = var5;
          return stackIn_23_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_26_0 = var2;
          stackIn_26_1 = new StringBuilder().append("sa.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(')').toString());
        }
    }

    public static void clearEntryMismatchMessage(int param0) {
        field_l = null;
        if (param0 != 0) {
          BitPacketBuffer var2 = (BitPacketBuffer) null;
          LobbyRosterPacketHandler.decodePackedCreatureMesh(true, (BitPacketBuffer) null);
        }
    }

    final static void markAppletStartupComplete(int param0) {
        SauceOfFlameSpecial.setAppletStartupMarker(CreatureFeedingTutorialLesson.getActiveClientApplet(-31768), (byte) 95);
        if (param0 >= -82) {
          LobbyRosterPacketHandler.clearEntryMismatchMessage(116);
        }
    }

    final static void readLobbyRosterPacket(int param0) {
        int stackIn_12_0 = 0;
        LobbyPlayerEntry stackIn_19_0 = null;
        boolean stackIn_20_1 = false;
        LobbyPlayerEntry stackIn_99_0 = null;
        boolean stackIn_100_1 = false;
        RuntimeException decompiledCaughtException = null;
        BitPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        Object var3_ref = null;
        LobbyPlayerEntry var3_ref_ema = null;
        int var3 = 0;
        long var3_long = 0L;
        int var4 = 0;
        LobbyGameRosterEntry var4_ref_uha = null;
        int var5 = 0;
        LobbyPlayerEntry var7 = null;
        int var8 = 0;
        LobbyPlayerEntry var8_ref_ema = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        LobbyGameRosterEntry var13 = null;
        LobbyGameRosterEntry var14 = null;
        LobbyGameRosterEntry var15 = null;
        String var16 = null;
        LobbyPlayerEntry var17 = null;
        String var18 = null;
        String var19 = null;
        LobbyPlayerEntry var20 = null;
        Object var21 = null;
        LobbyPlayerEntry var22 = null;
        LobbyPlayerEntry var23 = null;
        LobbyPlayerEntry var24 = null;
        String var25 = null;
        String var26 = null;
        Object var27 = null;
        LobbyGameRosterEntry var27_ref = null;
        LobbyGameRosterEntry var28 = null;
        LobbyGameRosterEntry var29 = null;
        LobbyPlayerEntry var3_ref_emaLifetime1;
        LobbyPlayerEntry var3_ref_emaLifetime2;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        long var3_longLifetime1;
        long var3_longLifetime2;
        int var4Lifetime1;
        int var5Lifetime1;
        int var3Lifetime4;
        int var3Lifetime5;
        int var3Lifetime6;
        long var3_longLifetime2Lifetime1;
        int var5Lifetime1Lifetime1;
        var21 = null;
        var27 = null;
        var3_ref = null;
        var11 = BachelorFridge.field_y;
        try {
          var1 = BrickPatternOperator.field_m;
          if (param0 != -7) {
            LobbyRosterPacketHandler.markAppletStartupComplete(41);
          }
          var2 = ((PacketBuffer) ((Object) var1)).readUnsignedByte(16711935);
          if (var2 != 0 &&
            var2 != 1 &&
            2 != var2 &&
            var2 != 3 &&
            var2 != 4) {
            if (var2 == 5) {
              var3_long = ((PacketBuffer) ((Object) var1)).readLong(-124);
              var18 = ((PacketBuffer) ((Object) var1)).readString(113);
              var16 = ((PacketBuffer) ((Object) var1)).readString(65);
              var19 = ((PacketBuffer) ((Object) var1)).readString(-70);
              var17 = TileSpriteParticleAnimation.lookupLobbyProfileById(var3_long, false);
              var8_ref_ema = var17;
              stackIn_12_0 = (var16.equals("")) ? 0 : 1;
              var9 = stackIn_12_0;
              if (var17 == null) {
                var8_ref_ema = new LobbyPlayerEntry(var18, var19, var3_long);
                LoginCredentials.field_c.put(var8_ref_ema, param0 + 98, var3_long);
              } else {
                if (var9 != 0) {
                  var17.setNames(var18, param0 + 7, var19);
                }
              }
              var8_ref_ema.field_Cb = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73) - (long)((PacketBuffer) ((Object) var1)).readInt(-59);
              var8_ref_ema.field_Jb = ((PacketBuffer) ((Object) var1)).readUnsignedShort((byte) 68);
              var10 = ((PacketBuffer) ((Object) var1)).readVarInt(-1);
              stackIn_19_0 = var8_ref_ema;
              stackIn_20_1 = ((var10 & 1) != 0);
              stackIn_19_0.field_zb = stackIn_20_1;
              var8_ref_ema.field_Gb = var10 >> 1;
              var8_ref_ema.field_Kb = ((PacketBuffer) ((Object) var1)).readUnsignedByte(param0 ^ -16711930);
              var8_ref_ema.field_xb = ((PacketBuffer) ((Object) var1)).readUnsignedByte(16711935);
              BattleScreen.insertSortedSocialEntry((byte) 101, var8_ref_ema);
              return;
            }
            if (var2 == 6) {
              var3_longLifetime1 = ((PacketBuffer) ((Object) var1)).readLong(param0 ^ 106);
              var5 = ((PacketBuffer) ((Object) var1)).readUnsignedByte(param0 ^ -16711930);
              var20 = TileSpriteParticleAnimation.lookupLobbyProfileById(var3_longLifetime1, false);
              if (var20 == null) {
                return;
              }
              if (var20.field_Ob) {
                var20.field_Ob = false;
                DialogMessagePane.field_J = DialogMessagePane.field_J - 1;
              }
              if (var5 == 0) {
                var20.unlink(false);
              } else {
                var20.field_Mb = DiveBomberAnimation.field_x;
                var20.field_yb = var5;
              }
              var20.unlinkSecondary(param0 ^ -7);
              return;
            }
            if (var2 == 7) {
              var3_ref_ema = (LobbyPlayerEntry) (SpectatorListState.field_l.beginForward((byte) 90));
              while (var3_ref_ema != null) {
                var3_ref_ema.unlink(false);
                var3_ref_ema.unlinkSecondary(0);
                var3_ref_ema = (LobbyPlayerEntry) (SpectatorListState.field_l.nextForward(param0 + 7));
              }
              DialogMessagePane.field_J = 0;
              return;
            }
            if (var2 == 8) {
              var3 = ((PacketBuffer) ((Object) var1)).readUnsignedShort((byte) 97);
              var4_ref_uha = (LobbyGameRosterEntry) (FridgeScreen.field_g.findFirstByKey((long)var3, (byte) -87));
              if (var4_ref_uha == null) {
                var4_ref_uha = new LobbyGameRosterEntry(CreatureActionPanelState.field_q);
                FridgeScreen.field_g.put(var4_ref_uha, 91, (long)var3);
              }
              FlyEvent.readLobbyRoomDetails(var4_ref_uha, var1, 80, true);
              SpiltMilkSpecial.insertSortedLobbyRoom(var4_ref_uha, 0);
              return;
            }
            if (var2 == 9) {
              var3Lifetime4 = ((PacketBuffer) ((Object) var1)).readUnsignedShort((byte) 54);
              var4 = ((PacketBuffer) ((Object) var1)).readUnsignedByte(16711935);
              var29 = (LobbyGameRosterEntry) (FridgeScreen.field_g.findFirstByKey((long)var3Lifetime4, (byte) -87));
              if (var29 != null) {
                if (var4 != 0) {
                  var29.field_Mb = DiveBomberAnimation.field_x;
                  var29.field_ec = var4;
                } else {
                  var29.unlink(false);
                }
                var29.unlinkSecondary(0);
              }
              return;
            }
            if (var2 == 10) {
              var15 = (LobbyGameRosterEntry) (NumericDateInputWidget.field_M.beginForward((byte) 90));
              while (var15 != null) {
                var15.unlink(false);
                var15.unlinkSecondary(0);
                var15 = (LobbyGameRosterEntry) (NumericDateInputWidget.field_M.nextForward(0));
              }
              return;
            }
            if (var2 != 11 &&
              var2 != 12) {
              if (var2 == 13) {
                var3Lifetime5 = ((PacketBuffer) ((Object) var1)).readUnsignedShort((byte) 100);
                var4Lifetime1 = ((PacketBuffer) ((Object) var1)).readUnsignedByte(16711935);
                var27_ref = (LobbyGameRosterEntry) (FridgeScreen.field_g.findFirstByKey((long)var3Lifetime5, (byte) -87));
                if (var27_ref == null) {
                  return;
                }
                var27_ref.field_gc = false;
                var13 = var27_ref;
                var13.field_Wb = false;
                if (var4Lifetime1 != 0) {
                  var27_ref.field_Mb = DiveBomberAnimation.field_x;
                  var27_ref.field_ec = var4Lifetime1;
                }
                SpiltMilkSpecial.insertSortedLobbyRoom(var27_ref, 0);
                return;
              }
              if (var2 != 14 &&
                var2 != 16) {
                if (var2 != 15 &&
                  var2 != 17) {
                  if (var2 == 18) {
                    var3_longLifetime2 = ((PacketBuffer) ((Object) var1)).readLong(param0 - 112);
                    var25 = ((PacketBuffer) ((Object) var1)).readString(param0 ^ -55);
                    var26 = ((PacketBuffer) ((Object) var1)).readString(param0 - 26);
                    var7 = ImageProducerRasterBuffer.findLobbyPlayerById(var3_longLifetime2, 28791);
                    if (var7 == null) {
                      var7 = new LobbyPlayerEntry(var25, var26, var3_longLifetime2);
                      CachedRasterTextureProvider.field_i.put(var7, param0 + 98, var3_longLifetime2);
                      SnowAnimation.field_w.field_Rb = SnowAnimation.field_w.field_Rb + 1;
                    }
                    var7.field_Jb = ((PacketBuffer) ((Object) var1)).readUnsignedShort((byte) 106);
                    var8 = ((PacketBuffer) ((Object) var1)).readVarInt(param0 + 6);
                    var7.field_Gb = var8 >> 1;
                    stackIn_99_0 = var7;
                    stackIn_100_1 = (0 != (var8 & 1));
                    stackIn_99_0.field_zb = stackIn_100_1;
                    var7.field_Kb = ((PacketBuffer) ((Object) var1)).readUnsignedByte(16711935);
                    var7.field_xb = ((PacketBuffer) ((Object) var1)).readUnsignedByte(param0 + 16711942);
                    LobbyListAndActionState.field_g.addLast(var7, true);
                    return;
                  }
                  if (19 == var2) {
                    var3_longLifetime2 = ((PacketBuffer) ((Object) var1)).readLong(-111);
                    var5Lifetime1 = ((PacketBuffer) ((Object) var1)).readUnsignedByte(16711935);
                    var24 = ImageProducerRasterBuffer.findLobbyPlayerById(var3_longLifetime2, param0 ^ -28786);
                    if (var24 != null) {
                      if (var5Lifetime1 != 0) {
                        var24.field_yb = var5Lifetime1;
                        var24.field_Mb = DiveBomberAnimation.field_x;
                      } else {
                        var24.unlink(false);
                      }
                      var24.unlinkSecondary(0);
                      SnowAnimation.field_w.field_Rb = SnowAnimation.field_w.field_Rb - 1;
                    }
                    return;
                  }
                  if (var2 == 20) {
                    FlyEvent.readLobbyRoomDetails(SnowAnimation.field_w, var1, 125, false);
                    return;
                  }
                  if (var2 == 21) {
                    var3Lifetime5 = ((PacketBuffer) ((Object) var1)).readUnsignedShort((byte) 51);
                    if (var3Lifetime5 != 0) {
                      FridgeGridCell.field_a = (long)var3Lifetime5 + MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
                      return;
                    }
                    FridgeGridCell.field_a = 0L;
                    return;
                  }
                  if (var2 == 22) {
                    QuickChatPhraseArchive.field_a = ((PacketBuffer) ((Object) var1)).readUnsignedShort((byte) 48);
                    FullHealSpecial.field_q = ((PacketBuffer) ((Object) var1)).readVarInt(-1);
                    return;
                  }
                  if (var2 == 23) {
                    LabeledWidgetContainer.field_F = ((PacketBuffer) ((Object) var1)).readLong(param0 ^ 108);
                    return;
                  }
                  SpiltMilkEvent.reportClientError(1, "L1: " + CreatureFeedingTutorialLesson.formatIncomingPacketDiagnostics((byte) -106), (Throwable) null);
                  GameStartedAndIgnoreListState.closeAccountTransport((byte) -78);
                  return;
                }
                var3_longLifetime2 = ((PacketBuffer) ((Object) var1)).readLong(param0 - 103);
                var5Lifetime1Lifetime1 = ((PacketBuffer) ((Object) var1)).readUnsignedByte(16711935);
                var23 = TileSpriteParticleAnimation.lookupLobbyProfileById(var3_longLifetime2, false);
                if (var23 != null) {
                  if (15 == var2) {
                    var23.field_wb = false;
                  } else {
                    if (var23.field_Ob) {
                      DialogMessagePane.field_J = DialogMessagePane.field_J - 1;
                      var23.field_Ob = false;
                    }
                  }
                  if (0 != var5Lifetime1Lifetime1) {
                    var23.field_Mb = DiveBomberAnimation.field_x;
                    var23.field_yb = var5Lifetime1Lifetime1;
                  }
                  BattleScreen.insertSortedSocialEntry((byte) 63, var23);
                }
                return;
              }
              var3_longLifetime2Lifetime1 = ((PacketBuffer) ((Object) var1)).readLong(param0 - 95);
              var22 = TileSpriteParticleAnimation.lookupLobbyProfileById(var3_longLifetime2Lifetime1, false);
              if (var22 != null) {
                if (var2 != 14) {
                  if (!var22.field_Ob) {
                    var22.field_Ob = true;
                    DialogMessagePane.field_J = DialogMessagePane.field_J + 1;
                  }
                } else {
                  var22.field_wb = true;
                }
                BattleScreen.insertSortedSocialEntry((byte) 56, var22);
              }
              return;
            }
            var3Lifetime6 = ((PacketBuffer) ((Object) var1)).readUnsignedShort((byte) 72);
            var14 = (LobbyGameRosterEntry) (FridgeScreen.field_g.findFirstByKey((long)var3Lifetime6, (byte) -87));
            var28 = var14;
            if (var14 == null) {
              return;
            }
            if (11 != var2) {
              var28.field_gc = true;
            } else {
              var14.field_Wb = true;
            }
            SpiltMilkSpecial.insertSortedLobbyRoom(var28, 0);
            return;
          }
          var3_ref_emaLifetime1 = (LobbyPlayerEntry) (LobbyListAndActionState.field_g.beginForward((byte) 90));
          while (var3_ref_emaLifetime1 != null) {
            var3_ref_emaLifetime1.unlink(false);
            var3_ref_emaLifetime1.unlinkSecondary(0);
            var3_ref_emaLifetime1 = (LobbyPlayerEntry) (LobbyListAndActionState.field_g.nextForward(0));
          }
          var3_ref_emaLifetime2 = (LobbyPlayerEntry) (LoginCredentials.field_c.beginIteration((byte) -73));
          while (var3_ref_emaLifetime2 != null) {
            if (var3_ref_emaLifetime2.field_wb ||
              var3_ref_emaLifetime2.field_Ob) {
              if (var3_ref_emaLifetime2.field_Ob) {
                var3_ref_emaLifetime2.field_Ob = false;
                DialogMessagePane.field_J = DialogMessagePane.field_J - 1;
              }
              var3_ref_emaLifetime2.field_wb = false;
              BattleScreen.insertSortedSocialEntry((byte) 38, var3_ref_emaLifetime2);
            }
            var3_ref_emaLifetime2 = (LobbyPlayerEntry) (LoginCredentials.field_c.next(param0 - 25170));
          }
          if (var2 == 1 &&
            null != SnowAnimation.field_w) {
            WhirlpoolDigest.field_b = SnowAnimation.field_w.field_Jb;
          }
          if (var2 == 4) {
            var3Lifetime1 = ((PacketBuffer) ((Object) var1)).readUnsignedShort((byte) 45);
            SnowAnimation.field_w = new LobbyGameRosterEntry(CreatureActionPanelState.field_q);
            SnowAnimation.field_w.setSecondaryKey(true, (long)var3Lifetime1);
            FlyEvent.readLobbyRoomDetails(SnowAnimation.field_w, var1, 54, false);
            FridgeGridCell.field_a = 0L;
          } else {
            SnowAnimation.field_w = null;
          }
          if (var2 != 2 &&
            var2 != 3) {
            EffectBatch.field_n = null;
          } else {
            if (null == EffectBatch.field_n) {
              EffectBatch.field_n = new LobbyGameRosterEntry(CreatureActionPanelState.field_q);
            }
          }
          if (var2 != 3) {
            ChargeAttackEvent.field_y = false;
            return;
          }
          ChargeAttackEvent.field_y = true;
          for (var3Lifetime2 = 0; LevitateEvent.field_r.length > var3Lifetime2; var3Lifetime2++) {
            LevitateEvent.field_r[var3Lifetime2] = ((PacketBuffer) ((Object) var1)).readByte(true);
          }
          RichTextLayout.field_h = ((PacketBuffer) ((Object) var1)).readUnsignedByte(16711935);
          FreezerAssetLoader.field_n = ((PacketBuffer) ((Object) var1)).readUnsignedByte(16711935);
          for (var3Lifetime3 = 0; var3Lifetime3 < MouseWheelInput.field_c.length; var3Lifetime3++) {
            MouseWheelInput.field_c[var3Lifetime3] = ((PacketBuffer) ((Object) var1)).readByte(true);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1_ref), "sa.B(" + param0 + ')');
        }
    }

    static {
        field_l = "This entry doesn't match";
    }
}
