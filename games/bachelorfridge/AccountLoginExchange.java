/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountLoginExchange {
    final static int pollGameLoginHandshake(boolean param0, String param1, int param2, boolean param3, String param4, int param5) {
        try {
          int stackIn_5_0 = 0;
          int stackIn_31_0 = 0;
          boolean stackIn_44_0 = false;
          boolean stackIn_49_0 = false;
          boolean stackIn_52_0 = false;
          boolean stackIn_55_0 = false;
          int stackIn_83_0 = 0;
          int stackIn_89_0 = 0;
          int stackIn_94_0 = 0;
          int stackIn_102_0 = 0;
          int stackIn_105_0 = 0;
          RuntimeException stackIn_108_0 = null;
          StringBuilder stackIn_108_1 = null;
          String stackIn_109_2 = null;
          StringBuilder stackIn_111_1 = null;
          String stackIn_112_2 = null;
          Throwable decompiledCaughtException = null;
          int var6_int = 0;
          RuntimeException var6 = null;
          int var7 = 0;
          int var8 = 0;
          Throwable var8_ref_Throwable = null;
          int var9 = 0;
          String var10 = null;
          String var11 = null;
          CharSequence var12 = null;
          int var6_intLifetime1;
          int var6_intLifetime2;
          int var8Lifetime1;
          var9 = BachelorFridge.field_y;
          try {
            if (GameSocketState.field_b == null &&
              !LabeledWidgetContainer.pollLoginSocketConnection(-29510, param3)) {
              stackIn_5_0 = -1;
              return stackIn_5_0;
            }
            if (ColorRowCache.field_a == EmailValidationError.field_c) {
              if (!param3) {
                TileDamageParticleCloud.field_f = FridgeFoodTutorialLesson.createCredentialsFromLoginText(26130, false, param4, param1);
              } else {
                var10 = (String) null;
                TileDamageParticleCloud.field_f = LoginCredentialsAndAppletState.createLoginCredentials(DefaultWidgetRenderer.field_a, false, (String) null, param1, (byte) 94);
              }
              StandardContentDialog.field_fb.position = 0;
              StandardContentDialog.field_fb.writeByte(14, 0);
              StandardContentDialog.field_fb.writeByte(TileDamageParticleCloud.field_f.getLoginPacketKind((byte) -106).field_b, 0);
              ConfirmedEmailAvailabilityValidator.flushOutgoingAccountPackets(-1, 71);
              ColorRowCache.field_a = ArchiveSourceManager.field_e;
            }
            if (ArchiveSourceManager.field_e == ColorRowCache.field_a &&
              CreatureEvent.pollIncomingBytes(1, 0)) {
              var6_int = BrickPatternOperator.field_m.readUnsignedByte(16711935);
              if (var6_int != 0) {
                CartoonExplosionAnimation.field_f = -1;
                IncomingGamePacketState.field_a = var6_int;
                ColorRowCache.field_a = FoodListSelectionState.field_a;
              } else {
                ColorRowCache.field_a = GameChatAndStarterMenuState.field_m;
              }
              BrickPatternOperator.field_m.position = 0;
            }
            if (ColorRowCache.field_a == GameChatAndStarterMenuState.field_m &&
              CreatureEvent.pollIncomingBytes(8, 0)) {
              IconButtonMenuScreen.field_j = BrickPatternOperator.field_m.readLong(-121);
              BrickPatternOperator.field_m.position = 0;
              TileEffectAnimation.writeLoginPacket(param5, 0, TileDamageParticleCloud.field_f, param0, param3);
              ColorRowCache.field_a = DisplayMode.field_c;
            }
            boolean decompiledFrameRemainder0 = true;
            if (ColorRowCache.field_a == DisplayMode.field_c &&
              CreatureEvent.pollIncomingBytes(1, 0)) {
              var6_intLifetime1 = BrickPatternOperator.field_m.readUnsignedByte(16711935);
              LoginExtraTextState.field_m = null;
              BrickPatternOperator.field_m.position = 0;
              IncomingGamePacketState.field_a = var6_intLifetime1;
              if (var6_intLifetime1 != 0 &&
                var6_intLifetime1 != 1) {
                if (var6_intLifetime1 != 8) {
                  CartoonExplosionAnimation.field_f = -1;
                  ColorRowCache.field_a = FoodListSelectionState.field_a;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  GameStartedAndIgnoreListState.closeAccountTransport((byte) -93);
                  DiskCacheRequest.field_x = false;
                  stackIn_31_0 = var6_intLifetime1;
                  return stackIn_31_0;
                }
              }
              if (decompiledFrameRemainder0) {
                CartoonExplosionAnimation.field_f = -1;
                ColorRowCache.field_a = CreatureStatusVisual.field_f;
              }
            }
            if (ColorRowCache.field_a == CreatureStatusVisual.field_f &&
              StickyEvent.pollLengthPrefixedAccountPacket((byte) -67)) {
              DefaultWidgetRenderer.field_a = BrickPatternOperator.field_m.readLong(-108);
              RetryMessageAndSearchFilterState.field_b = param1;
              BananarangSpecial.field_r = BrickPatternOperator.field_m.readUnsignedByte(16711935);
              AgeValidator.field_i = BrickPatternOperator.field_m.readUnsignedByte(16711935);
              ProxySocketConnector.field_f = BrickPatternOperator.field_m.readUnsignedShort((byte) 115);
              var11 = BrickPatternOperator.field_m.readNullableString((byte) 65);
              var7 = BrickPatternOperator.field_m.readUnsignedByte(16711935);
              if ((1 & var7) != 0) {
                ProceduralTextureMetadata.storeLoginRandomData(99);
              }
              stackIn_44_0 = ((16 & var7) != 0);
              LoginIdentifierType.field_d = stackIn_44_0;
              if (!param3) {
                stackIn_49_0 = ((4 & var7) != 0);
                FlirtAnimation.field_y = stackIn_49_0;
                stackIn_52_0 = ((var7 & 8) != 0);
                AlphaWidgetContainer.field_I = stackIn_52_0;
                stackIn_55_0 = ((2 & var7) != 0);
                ToggleBoxPainter.field_j = stackIn_55_0;
                if (AlphaWidgetContainer.field_I) {
                  ToggleBoxPainter.field_j = true;
                }
              }
              if (IntHashTable.field_b) {
                BrickPatternOperator.field_m.readUnsignedByte(16711935);
                BrickPatternOperator.field_m.readUnsignedByte(16711935);
                BrickPatternOperator.field_m.readInt(-64);
                SpriteTileOperator.field_t = BrickPatternOperator.field_m.readUnsignedShort((byte) 77);
                AirstrikeSpecial.field_q = new byte[SpriteTileOperator.field_t];
                for (var8 = 0; var8 < SpriteTileOperator.field_t; var8++) {
                  AirstrikeSpecial.field_q[var8] = BrickPatternOperator.field_m.readByte(true);
                }
              }
              CreatureViewerTutorialLesson.field_l = BrickPatternOperator.field_m.readString(-107);
              var12 = (CharSequence) ((Object) CreatureViewerTutorialLesson.field_l);
              JaggrabDownloader.field_a = HomingMissileSpecial.normalizePlayerName(0, var12);
              ChargeAttackAnimation.field_o = BrickPatternOperator.field_m.readUnsignedByte(16711935);
              ColorRowCache.field_a = Crc32Table.field_a;
              if (TileDamageParticleCloud.field_f.getLoginPacketKind((byte) -106) == DelayedGamePacket.field_g) {
                DiskCacheRequest.field_u.rememberLoginMethod(94, CreatureFeedingTutorialLesson.getActiveClientApplet(-31768));
              } else {
                if (TileDamageParticleCloud.field_f.getLoginPacketKind((byte) -106) == DisableAnimation.field_x) {
                  FlirtAnimation.field_x.rememberLoginMethod(103, CreatureFeedingTutorialLesson.getActiveClientApplet(-31768));
                }
              }
              DiskCacheRequest.field_x = false;
              if (var11 != null) {
                FridgeViewProgressState.writeAppletSettingsCookie(CreatureFeedingTutorialLesson.getActiveClientApplet(-31768), var11, 3);
              }
              if (ProxySocketConnector.field_f <= 0 &&
                !FlirtAnimation.field_y) {
                try {
                  JavaScriptBridge.callWithoutArguments(CreatureFeedingTutorialLesson.getActiveClientApplet(-31768), "unzap", (byte) 64);
                } catch (java.lang.Throwable decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              } else {
                try {
                  JavaScriptBridge.callWithArguments(CreatureFeedingTutorialLesson.getActiveClientApplet(-31768), "zap", new Object[]{FullHealAnimation.decodeBase37DisplayName(DefaultWidgetRenderer.field_a, 48)}, (byte) 73);
                } catch (java.lang.Throwable decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              }
              if (ProxySocketConnector.field_f > 0) {
                PasswordSubstringAndLoginState.field_c = true;
              }
              StandardContentDialog.field_fb.seedCipher(ImageProducerRasterBuffer.field_i, 8829);
              for (var8Lifetime1 = 0; var8Lifetime1 < 4; var8Lifetime1++) {
                ImageProducerRasterBuffer.field_i[var8Lifetime1] = ImageProducerRasterBuffer.field_i[var8Lifetime1] + 50;
              }
              BrickPatternOperator.field_m.seedCipher(ImageProducerRasterBuffer.field_i, 8829);
              stackIn_83_0 = IncomingGamePacketState.field_a;
              return stackIn_83_0;
            }
            if (FoodListSelectionState.field_a == ColorRowCache.field_a &&
              StickyEvent.pollLengthPrefixedAccountPacket((byte) -67)) {
              GameStartedAndIgnoreListState.closeAccountTransport((byte) -128);
              if (IncomingGamePacketState.field_a == 7 &&
                !DiskCacheRequest.field_x) {
                DiskCacheRequest.field_x = true;
                stackIn_89_0 = -1;
                return stackIn_89_0;
              }
              if (IncomingGamePacketState.field_a == 7) {
                IncomingGamePacketState.field_a = 3;
              }
              CreatureSpriteParticleEmitter.field_m = BrickPatternOperator.field_m.readString(81);
              DiskCacheRequest.field_x = false;
              stackIn_94_0 = IncomingGamePacketState.field_a;
              return stackIn_94_0;
            }
            var6_intLifetime2 = 52 / ((-58 - param2) / 58);
            if (null == GameSocketState.field_b) {
              if (DiskCacheRequest.field_x) {
                if (TileOperator.getConnectionElapsedMillis(-9109) <= 30000L) {
                  CreatureSpriteParticleEmitter.field_m = BacteriumVerticalSlideAnimation.field_n;
                } else {
                  CreatureSpriteParticleEmitter.field_m = BoardTileShadowSprites.field_b;
                }
                DiskCacheRequest.field_x = false;
                stackIn_102_0 = 3;
                return stackIn_102_0;
              }
              var7 = CurryArenaTheme.field_h;
              CurryArenaTheme.field_h = AccountNameSuggestionsAndClanText.field_c;
              AccountNameSuggestionsAndClanText.field_c = var7;
              DiskCacheRequest.field_x = true;
            }
            stackIn_105_0 = -1;
            return stackIn_105_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var6 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_108_0 = var6;
            stackIn_108_1 = new StringBuilder().append("mma.A(").append(param0).append(',');
            if (param1 == null) {
              stackIn_109_2 = "null";
            } else {
              stackIn_109_2 = "{...}";
            }
            stackIn_111_1 = ((StringBuilder) (Object) stackIn_108_1).append(stackIn_109_2).append(',').append(param2).append(',').append(param3).append(',');
            if (param4 == null) {
              stackIn_112_2 = "null";
            } else {
              stackIn_112_2 = "{...}";
            }
            throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_108_0), ((StringBuilder) (Object) stackIn_111_1).append(stackIn_112_2).append(',').append(param5).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
    }
}
