/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DamageEffect extends EventEffect {
    private int field_l;
    boolean field_j;
    private int field_k;
    static String field_i;

    final void apply(BattleCreature param0, BattleState param1, int param2) {
        try {
          if (param2 != 12) {
            this.field_l = -27;
          }
          this.applyDamageAndStatusToCreature((byte) -27, param0, param1, 0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "iv.C(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final void write(PacketBuffer param0, byte param1) {
        int var3_int = 0;
        try {
          super.write(param0, (byte) -28);
          FlirtAnimation.writePackedCreatureReference(this.target, 107, param0);
          var3_int = 32767 & this.field_f;
          if (this.field_j) {
            var3_int = var3_int | 32768;
          }
          param0.writeShort(var3_int, -111);
          var3_int = var3_int | this.field_l << 5 & 224;
          param0.writeByte(var3_int, 0);
          param0.writeByte(this.field_k, 0);
          int var4 = -49 / ((param1 - 34) / 58);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "iv.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final AnimationNode applyDamageToCreatureView(CreatureActor param0, BattleScreen param1, boolean param2, int param3) {
        AnimationNode discarded$0 = null;
        Object stackIn_48_0 = null;
        RuntimeException stackIn_51_0 = null;
        StringBuilder stackIn_51_1 = null;
        String stackIn_52_2 = null;
        StringBuilder stackIn_54_1 = null;
        String stackIn_55_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        BattleCreature var6 = null;
        BattleCreature var7 = null;
        Object var8 = null;
        BattleScreen var9 = null;
        BattleState var10 = null;
        BattleState var11 = null;
        try {
          var10 = param1.field_h;
          var11 = var10;
          var6 = param0.field_s;
          var7 = this.target.resolveCreature(120, var11);
          if (param2) {
            var9 = (BattleScreen) null;
            discarded$0 = this.createDamageKnockbackAnimation(-99, (byte) -20, (CreatureActor) null, -42, (BattleScreen) null);
          }
          var8 = null;
          if (var7.hasStatus(13, (byte) -91)) {
            var6.applyDamageAndRecordSource(5, var7, (byte) 2);
          }
          if (var7.applyDamageAndRecordSource(this.field_f, var6, (byte) 2)) {
            return null;
          }
          if (this.field_k != 23 &&
            this.field_k != 15 &&
            this.field_k != 21 &&
            this.field_k != 22 &&
            45 != this.field_k &&
            this.field_k != 46 &&
            this.field_k != 48 &&
            this.field_k != 49 &&
            50 != this.field_k &&
            this.field_k != 0) {
            var7.applyStatusAndRefreshTile((byte) 116, this.field_k);
            var7.recalculateCreatureStats(15);
            var11.field_T.field_t[var6.ownerIndex] = MusicVolumeAndLocalizedStartupState.bitwiseOr(var10.field_T.field_t[var6.ownerIndex], 1L << IntPoint.findTrackedStatusBitIndex((byte) -20, this.field_k));
          }
          if (!var7.hasStatus(32, (byte) -117)) {
            if (this.field_k == 15) {
              var8 = this.createDamageKnockbackAnimation(1, (byte) -13, param0, param3, param1);
            }
            if (this.field_k == 45) {
              var8 = this.createDamageKnockbackAnimation(2, (byte) -13, param0, param3, param1);
            }
            if (this.field_k == 46) {
              var8 = this.createDamageKnockbackAnimation(3, (byte) -13, param0, param3, param1);
            }
            if (23 == this.field_k) {
              var8 = this.createDamageKnockbackAnimation(-1, (byte) -13, param0, param3, param1);
            }
          }
          if (this.field_k == 48) {
            param1.swapCreatureTiles(param0, this.target.resolveCreatureView(-27449, param1), false);
          }
          if (this.field_k == 49) {
            var11.setTerrainInDirection(1, var6, 15, param3, -113);
          }
          if (this.field_k == 50) {
            var11.setTerrainInDirection(1, var6, 14, param3, -74);
          }
          if (this.field_k == 21) {
            var7.statusTurns = var7.statusTurns << 1;
          }
          if (39 == this.field_k) {
            var7.shield = 50;
          }
          if (this.field_k == 22) {
            var7.statusTurns = var7.statusTurns * 3;
          }
          stackIn_48_0 = var8;
          return (AnimationNode) (stackIn_48_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_51_0 = var5;
          stackIn_51_1 = new StringBuilder().append("iv.G(");
          if (param0 == null) {
            stackIn_52_2 = "null";
          } else {
            stackIn_52_2 = "{...}";
          }
          stackIn_54_1 = ((StringBuilder) (Object) stackIn_51_1).append(stackIn_52_2).append(',');
          if (param1 == null) {
            stackIn_55_2 = "null";
          } else {
            stackIn_55_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_51_0), ((StringBuilder) (Object) stackIn_54_1).append(stackIn_55_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static int pollAccountServiceRequest(int param0, int param1, int param2, AccountRequestField param3, String param4, boolean param5, AccountRequestField param6) {
        int var12 = 0;
        int stackIn_3_0 = 0;
        int stackIn_8_0 = 0;
        PacketBuffer stackIn_14_0 = null;
        String stackIn_15_1 = null;
        PacketBuffer stackIn_17_0 = null;
        String stackIn_18_1 = null;
        int stackIn_33_0 = 0;
        int stackIn_45_0 = 0;
        int stackIn_55_0 = 0;
        int stackIn_63_0 = 0;
        int stackIn_65_0 = 0;
        RuntimeException stackIn_68_0 = null;
        StringBuilder stackIn_68_1 = null;
        String stackIn_69_2 = null;
        StringBuilder stackIn_71_1 = null;
        String stackIn_72_2 = null;
        StringBuilder stackIn_74_1 = null;
        String stackIn_75_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        String var8 = null;
        int var9 = 0;
        String var9_ref_String = null;
        int var10 = 0;
        String var11_ref_String = null;
        int var11 = 0;
        int var13 = 0;
        String var14 = null;
        CharSequence var15 = null;
        int var10Lifetime1;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        var13 = BachelorFridge.field_y;
        try {
          var14 = param3.getFieldText(param0 + 14);
          var8 = param6.getFieldText(-1);
          if (param0 != -15) {
            stackIn_3_0 = -75;
            return stackIn_3_0;
          }
          if (null == GameSocketState.field_b &&
            !LabeledWidgetContainer.pollLoginSocketConnection(-29510, false)) {
            stackIn_8_0 = -1;
            return stackIn_8_0;
          }
          if (ColorRowCache.field_a == EmailValidationError.field_c) {
            MatchResultBattleUpdate.field_l = null;
            StandardContentDialog.field_fb.position = 0;
            if (param4 != null) {
              var9 = 0;
              ProxySocketConnector.field_g.position = 0;
              if (param5) {
                var9 = var9 | 1;
              }
              ProxySocketConnector.field_g.writeInt(TimedCreatureActionAnimation.field_k.nextInt(), -1615464796);
              ProxySocketConnector.field_g.writeInt(TimedCreatureActionAnimation.field_k.nextInt(), -1615464796);
              ProxySocketConnector.field_g.writePrefixedString(var14, param0 ^ -73);
              ProxySocketConnector.field_g.writePrefixedString(var8, 104);
              var15 = (CharSequence) ((Object) param4);
              ProxySocketConnector.field_g.writePrefixedString(NetworkArchiveRequest.normalizeRegistrationPassword(20, var15), 117);
              ProxySocketConnector.field_g.writeShort(param1, -119);
              ProxySocketConnector.field_g.writeByte(param2, param0 + 15);
              ProxySocketConnector.field_g.writeByte(var9, 0);
              StandardContentDialog.field_fb.writeByte(18, 0);
              StandardContentDialog.field_fb.position = StandardContentDialog.field_fb.position + 2;
              var10 = StandardContentDialog.field_fb.position;
              var11_ref_String = ArenaTileAndRatedAccessState.readSavedAppletSettings(11713, CreatureFeedingTutorialLesson.getActiveClientApplet(-31768));
              if (var11_ref_String == null) {
                var11_ref_String = "";
              }
              StandardContentDialog.field_fb.writeString((byte) -50, var11_ref_String);
              WidgetStyle.writeEncryptedAccountRequest(SlowAllEvent.field_q, (byte) -67, StandardContentDialog.field_fb, ProxySocketConnector.field_g, SuperSpeedSpecial.field_p);
              StandardContentDialog.field_fb.writeLengthShort((byte) -88, StandardContentDialog.field_fb.position - var10);
            } else {
              ProxySocketConnector.field_g.position = 0;
              ProxySocketConnector.field_g.writeInt(TimedCreatureActionAnimation.field_k.nextInt(), -1615464796);
              ProxySocketConnector.field_g.writeInt(TimedCreatureActionAnimation.field_k.nextInt(), -1615464796);
              stackIn_14_0 = ProxySocketConnector.field_g;
              if (param3.isIncludedInAccountRequest(true)) {
                stackIn_15_1 = var14;
              } else {
                stackIn_15_1 = "";
              }
              ((PacketBuffer) (Object) stackIn_14_0).writePrefixedString(stackIn_15_1, 90);
              stackIn_17_0 = ProxySocketConnector.field_g;
              if (param6.isIncludedInAccountRequest(true)) {
                stackIn_18_1 = var8;
              } else {
                stackIn_18_1 = "";
              }
              ((PacketBuffer) (Object) stackIn_17_0).writePrefixedString(stackIn_18_1, 74);
              StandardContentDialog.field_fb.writeByte(16, param0 + 15);
              StandardContentDialog.field_fb.position = StandardContentDialog.field_fb.position + 1;
              var9 = StandardContentDialog.field_fb.position;
              WidgetStyle.writeEncryptedAccountRequest(SlowAllEvent.field_q, (byte) -89, StandardContentDialog.field_fb, ProxySocketConnector.field_g, SuperSpeedSpecial.field_p);
              StandardContentDialog.field_fb.writeLengthByte((byte) -97, StandardContentDialog.field_fb.position - var9);
            }
            ConfirmedEmailAvailabilityValidator.flushOutgoingAccountPackets(-1, 116);
            ColorRowCache.field_a = PerlinNoiseOperator.field_k;
          }
          if (ColorRowCache.field_a == PerlinNoiseOperator.field_k &&
            CreatureEvent.pollIncomingBytes(1, param0 ^ -15)) {
            var9Lifetime1 = BrickPatternOperator.field_m.readUnsignedByte(16711935);
            BrickPatternOperator.field_m.position = 0;
            if (var9Lifetime1 >= 100 &&
              var9Lifetime1 <= 105) {
              ColorRowCache.field_a = RasterBuffer.field_g;
              WidgetContainer.field_B = new String[var9Lifetime1 - 100];
            } else {
              if (var9Lifetime1 == 248) {
                SauceOfFlameSpecial.setAppletStartupMarker(CreatureFeedingTutorialLesson.getActiveClientApplet(-31768), (byte) 87);
                CreatureSpriteParticleEmitter.field_m = AccountNameSuggestionsAndClanText.field_e;
                GameStartedAndIgnoreListState.closeAccountTransport((byte) -77);
                DiskCacheRequest.field_x = false;
                stackIn_33_0 = var9Lifetime1;
                return stackIn_33_0;
              }
              if (var9Lifetime1 == 99) {
                CreatureEvent.pollIncomingBytes(FridgeFoodInstructionText.getValidationFlagLength((byte) -125), param0 ^ -15);
                MatchResultBattleUpdate.field_l = new Boolean(RisingStatusIconEffect.readBooleanByte((byte) 112, BrickPatternOperator.field_m));
                BrickPatternOperator.field_m.position = 0;
              } else {
                ColorRowCache.field_a = CartoonExplosionSprites.field_b;
                IncomingGamePacketState.field_a = var9Lifetime1;
                CartoonExplosionAnimation.field_f = -1;
              }
            }
          }
          if (ColorRowCache.field_a == RasterBuffer.field_g) {
            var9Lifetime2 = 2;
            if (CreatureEvent.pollIncomingBytes(var9Lifetime2, 0)) {
              var10Lifetime1 = BrickPatternOperator.field_m.readUnsignedShort((byte) 118);
              BrickPatternOperator.field_m.position = 0;
              if (CreatureEvent.pollIncomingBytes(var10Lifetime1, 0)) {
                var11 = WidgetContainer.field_B.length;
                for (var12 = 0; var12 < var11; var12++) {
                  WidgetContainer.field_B[var12] = BrickPatternOperator.field_m.readPrefixedString(0);
                }
                GameStartedAndIgnoreListState.closeAccountTransport((byte) -91);
                DiskCacheRequest.field_x = false;
                stackIn_45_0 = var11 + 100;
                return stackIn_45_0;
              }
            }
          }
          if (CartoonExplosionSprites.field_b == ColorRowCache.field_a &&
            StickyEvent.pollLengthPrefixedAccountPacket((byte) -67)) {
            if (IncomingGamePacketState.field_a != 255) {
              CreatureSpriteParticleEmitter.field_m = BrickPatternOperator.field_m.readString(125);
            } else {
              var9_ref_String = BrickPatternOperator.field_m.readNullableString((byte) 56);
              if (var9_ref_String != null) {
                FridgeViewProgressState.writeAppletSettingsCookie(CreatureFeedingTutorialLesson.getActiveClientApplet(param0 - 31753), var9_ref_String, 3);
              }
            }
            GameStartedAndIgnoreListState.closeAccountTransport((byte) -121);
            DiskCacheRequest.field_x = false;
            stackIn_55_0 = IncomingGamePacketState.field_a;
            return stackIn_55_0;
          }
          if (GameSocketState.field_b == null) {
            if (DiskCacheRequest.field_x) {
              if (TileOperator.getConnectionElapsedMillis(-9109) <= 30000L) {
                CreatureSpriteParticleEmitter.field_m = BacteriumVerticalSlideAnimation.field_n;
              } else {
                CreatureSpriteParticleEmitter.field_m = BoardTileShadowSprites.field_b;
              }
              DiskCacheRequest.field_x = false;
              stackIn_63_0 = 249;
              return stackIn_63_0;
            }
            var9Lifetime3 = CurryArenaTheme.field_h;
            CurryArenaTheme.field_h = AccountNameSuggestionsAndClanText.field_c;
            DiskCacheRequest.field_x = true;
            AccountNameSuggestionsAndClanText.field_c = var9Lifetime3;
          }
          stackIn_65_0 = -1;
          return stackIn_65_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_68_0 = var7;
          stackIn_68_1 = new StringBuilder().append("iv.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_69_2 = "null";
          } else {
            stackIn_69_2 = "{...}";
          }
          stackIn_71_1 = ((StringBuilder) (Object) stackIn_68_1).append(stackIn_69_2).append(',');
          if (param4 == null) {
            stackIn_72_2 = "null";
          } else {
            stackIn_72_2 = "{...}";
          }
          stackIn_74_1 = ((StringBuilder) (Object) stackIn_71_1).append(stackIn_72_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_75_2 = "null";
          } else {
            stackIn_75_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_68_0), ((StringBuilder) (Object) stackIn_74_1).append(stackIn_75_2).append(')').toString());
        }
    }

    public static void releaseStatics(int param0) {
        field_i = null;
        if (param0 >= -30) {
          field_i = (String) null;
        }
    }

    final void applyDamageAndStatusToCreature(byte param0, BattleCreature param1, BattleState param2, int param3) {
        RuntimeException stackIn_93_0 = null;
        StringBuilder stackIn_93_1 = null;
        String stackIn_94_2 = null;
        StringBuilder stackIn_96_1 = null;
        String stackIn_97_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        BattleCreature var8 = null;
        var7 = BachelorFridge.field_y;
        try {
          var8 = this.target.resolveCreature(91, param2);
          if (var8.hasStatus(13, (byte) -69)) {
            param1.applyDamageAndRecordSource(5, var8, (byte) 2);
          }
          if (var8.applyDamageAndRecordSource(this.field_f, param1, (byte) 2)) {
            return;
          }
          if (this.field_k != 23 &&
            this.field_k != 15 &&
            this.field_k != 21 &&
            22 != this.field_k &&
            this.field_k != 45 &&
            this.field_k != 46 &&
            this.field_k != 48 &&
            49 != this.field_k &&
            this.field_k != 50 &&
            this.field_k != 0) {
            if (this.field_k == 2) {
              param2.field_T.field_p[param1.ownerIndex] = param2.field_T.field_p[param1.ownerIndex] + 1;
            }
            if (this.field_k == 3 ||
              13 == this.field_k ||
              this.field_k == 14 ||
              this.field_k == 16 ||
              17 == this.field_k ||
              this.field_k == 18 ||
              this.field_k == 19 ||
              this.field_k == 32 ||
              this.field_k == 33) {
              param2.field_T.field_I[param1.ownerIndex] = param2.field_T.field_I[param1.ownerIndex] + 1;
            }
            if (this.field_k == 1 ||
              this.field_k == 4 ||
              5 == this.field_k ||
              this.field_k == 6 ||
              this.field_k == 7 ||
              8 == this.field_k ||
              9 == this.field_k ||
              this.field_k == 10 ||
              11 == this.field_k ||
              12 == this.field_k ||
              28 == this.field_k ||
              29 == this.field_k ||
              this.field_k == 30 ||
              this.field_k == 34 ||
              this.field_k == 36 ||
              this.field_k == 37 ||
              this.field_k == 38 ||
              this.field_k == 39 ||
              this.field_k == 40 ||
              this.field_k == 41 ||
              this.field_k == 51 ||
              this.field_k == 52 ||
              53 == this.field_k) {
              param2.field_T.field_D[param1.ownerIndex] = param2.field_T.field_D[param1.ownerIndex] + 1;
            }
            var8.applyStatusAndRefreshTile((byte) 115, this.field_k);
            var8.recalculateCreatureStats(67);
            param2.field_T.field_t[param1.ownerIndex] = MusicVolumeAndLocalizedStartupState.bitwiseOr(param2.field_T.field_t[param1.ownerIndex], 1L << IntPoint.findTrackedStatusBitIndex((byte) -20, this.field_k));
          }
          if (var8.statusId != 32) {
            if (15 == this.field_k) {
              if (!param2.applyKnockback(param3, var8, 1, param1, -1)) {
                var8.applyStatusAndRefreshTile((byte) 116, 8);
              } else {
                param2.field_T.field_c[param1.ownerIndex] = param2.field_T.field_c[param1.ownerIndex] + 1;
              }
            }
            if (this.field_k == 45) {
              if (param2.applyKnockback(param3, var8, 2, param1, -1)) {
                param2.field_T.field_c[param1.ownerIndex] = param2.field_T.field_c[param1.ownerIndex] + 1;
              } else {
                var8.applyStatusAndRefreshTile((byte) 112, 8);
              }
            }
            if (this.field_k == 46) {
              if (!param2.applyKnockback(param3, var8, 3, param1, -1)) {
                var8.applyStatusAndRefreshTile((byte) 122, 8);
              } else {
                param2.field_T.field_c[param1.ownerIndex] = param2.field_T.field_c[param1.ownerIndex] + 1;
              }
            }
            if (this.field_k == 23) {
              param2.applyKnockback(param3, var8, -1, param1, -1);
            }
          }
          if (this.field_k == 48) {
            param2.checkOrSwapCreatureTiles(var8, param1, 4);
          }
          if (this.field_k == 49) {
            param2.setTerrainInDirection(1, param1, 15, param3, -92);
          }
          if (this.field_k == 50) {
            param2.setTerrainInDirection(1, param1, 14, param3, -82);
          }
          if (this.field_k == 21) {
            var8.statusTurns = var8.statusTurns << 1;
          }
          if (this.field_k == 22) {
            var8.statusTurns = var8.statusTurns * 3;
          }
          var6 = 79 / ((param0 - 21) / 42);
          if (this.field_k == 39) {
            var8.shield = 50;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_93_0 = var5;
          stackIn_93_1 = new StringBuilder().append("iv.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_94_2 = "null";
          } else {
            stackIn_94_2 = "{...}";
          }
          stackIn_96_1 = ((StringBuilder) (Object) stackIn_93_1).append(stackIn_94_2).append(',');
          if (param2 == null) {
            stackIn_97_2 = "null";
          } else {
            stackIn_97_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_93_0), ((StringBuilder) (Object) stackIn_96_1).append(stackIn_97_2).append(',').append(param3).append(')').toString());
        }
    }

    DamageEffect(CreatureRef param0, boolean param1, int param2, int param3, int param4) {
        try {
          this.target = param0;
          this.field_l = param2;
          this.field_j = param1 ? true : false;
          this.field_k = param4;
          this.field_f = param3;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "iv.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static void layoutChatPanelTransition(boolean param0) {
        if (param0) {
          DamageEffect.layoutChatPanelTransition(true);
        }
        int var1 = FridgeInterface.field_b * FridgeInterface.field_b;
        int var2 = -(FishRainSpecial.field_t * FishRainSpecial.field_t) + var1;
        int var3 = BattleSessionController.field_f + (QuickChatPhraseDefinition.field_p - BattleSessionController.field_f) * var2 / var1;
        SoundCache.field_a.setBounds(120, 31407, 640, ChargeAttackEvent.field_t, var3);
        ActorAnimation.layoutQuickChatOverlay(5, AxisScrollbar.field_Bb, 91, -24 + QuickChatPhraseDefinition.field_p, LobbyTabPanel.field_d, 0, 640);
    }

    private final AnimationNode createDamageKnockbackAnimation(int param0, byte param1, CreatureActor param2, int param3, BattleScreen param4) {
        RuntimeException var6 = null;
        int var7 = 0;
        BattleState var8 = null;
        BattleCreature var9 = null;
        Object stackIn_6_0 = null;
        CreatureKnockbackAnimation stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var9 = this.target.resolveCreature(param1 ^ -90, param4.field_h);
          if (param1 != -13) {
            var8 = (BattleState) null;
            this.apply((BattleCreature) null, (BattleState) null, 127);
          }
          var7 = param4.field_h.getSignedKnockbackDistance(var9, 126, param3, param0);
          if (var7 < param0) {
            param4.applyCreatureStatusWithNotice(-16007, this.target.resolveCreatureView(-27449, param4), 8);
          }
          if (var7 > 0) {
            stackIn_8_0 = new CreatureKnockbackAnimation(param4, this.target, new CreatureRef(param2.field_s), param3, var7);
            return (AnimationNode) ((Object) stackIn_8_0);
          }
          stackIn_6_0 = null;
          return (AnimationNode) (stackIn_6_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_11_0 = var6;
          stackIn_11_1 = new StringBuilder().append("iv.K(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    static {
        field_i = "You must have an account to enter the arena.";
    }
}
