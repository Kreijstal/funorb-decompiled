/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameLoginHandshake {
    static int field_a;
    static LoginHandshakeStage field_b;
    static String field_c;

    final static int pollGameLogin(byte param0, int param1, String param2, String param3, boolean param4, boolean param5) {
        try {
          int stackIn_4_0 = 0;
          int stackIn_29_0 = 0;
          boolean stackIn_43_0 = false;
          boolean stackIn_46_0 = false;
          int stackIn_74_0 = 0;
          int stackIn_81_0 = 0;
          int stackIn_86_0 = 0;
          int stackIn_96_0 = 0;
          int stackIn_99_0 = 0;
          RuntimeException stackIn_102_0 = null;
          StringBuilder stackIn_102_1 = null;
          String stackIn_103_2 = null;
          StringBuilder stackIn_105_1 = null;
          String stackIn_106_2 = null;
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
          var9 = Bounce.field_N;
          try {
            if (null == NodeHashTableIterator.field_a &&
              !BoundedRandomAccessFile.pollGameServerConnection(param5, 118)) {
              stackIn_4_0 = -1;
              return stackIn_4_0;
            }
            if (ClientException.field_c == CheckboxStyle.field_a) {
              if (param5) {
                var10 = (String) null;
                DraggableWidgetContainer.field_E = DebouncedFieldValidator.createLoginCredentials(param3, (String) null, ClientMenuSupport.field_b, 107, false);
              } else {
                DraggableWidgetContainer.field_E = LoginCredentialsFactory.createCredentials(param3, false, param0 + 7154, param2);
              }
              ReflectionCheck.field_p.position = 0;
              ReflectionCheck.field_p.writeByte(14, (byte) 121);
              ReflectionCheck.field_p.writeByte(DraggableWidgetContainer.field_E.getType((byte) -101).field_a, (byte) 64);
              ByteArrayPoolSupport.flushGamePackets(-1, true);
              CheckboxStyle.field_a = IsaacRandom.field_h;
            }
            if (IsaacRandom.field_h == CheckboxStyle.field_a &&
              IsaacRandom.pollIncomingPacketBytes(1, 3)) {
              var6_int = TaggedServerDataRequest.field_g.readUnsignedByte((byte) -103);
              if (var6_int == 0) {
                CheckboxStyle.field_a = DisplayNameSelectionFlow.field_a;
              } else {
                LeaderboardQueries.field_d = -1;
                RasterStateStack.field_d = var6_int;
                CheckboxStyle.field_a = WeightedCacheEntry.field_q;
              }
              TaggedServerDataRequest.field_g.position = 0;
            }
            if (CheckboxStyle.field_a == DisplayNameSelectionFlow.field_a &&
              IsaacRandom.pollIncomingPacketBytes(8, 3)) {
              AccountNameFormatter.field_i = TaggedServerDataRequest.field_g.readLong((byte) -121);
              TaggedServerDataRequest.field_g.position = 0;
              LoginPacketWriter.writeLoginPacket(param1, DraggableWidgetContainer.field_E, param5, param4, -93);
              CheckboxStyle.field_a = HuffmanDecoder.field_g;
            }
            boolean decompiledFrameRemainder0 = true;
            if (HuffmanDecoder.field_g == CheckboxStyle.field_a &&
              IsaacRandom.pollIncomingPacketBytes(1, 3)) {
              var6_intLifetime1 = TaggedServerDataRequest.field_g.readUnsignedByte((byte) -75);
              LoginScreenData.field_d = null;
              TaggedServerDataRequest.field_g.position = 0;
              RasterStateStack.field_d = var6_intLifetime1;
              if (var6_intLifetime1 != 0 &&
                1 != var6_intLifetime1) {
                if (var6_intLifetime1 != 8) {
                  LeaderboardQueries.field_d = -1;
                  CheckboxStyle.field_a = WeightedCacheEntry.field_q;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  ClientConnectionSupport.closeGameConnection((byte) 18);
                  ClientClock.field_a = false;
                  stackIn_29_0 = var6_intLifetime1;
                  return stackIn_29_0;
                }
              }
              if (decompiledFrameRemainder0) {
                CheckboxStyle.field_a = Platform.field_e;
                LeaderboardQueries.field_d = -1;
              }
            }
            if (Platform.field_e == CheckboxStyle.field_a &&
              LobbyReconnectController.isPacketPayloadAvailable(1)) {
              ClientMenuSupport.field_b = TaggedServerDataRequest.field_g.readLong((byte) -121);
              AccountMenuAvailability.field_c = TaggedServerDataRequest.field_g.readUnsignedByte((byte) -75);
              TaggedServerDataRequest.field_g.readUnsignedByte((byte) -118);
              TextHotspotBounds.field_m = TaggedServerDataRequest.field_g.readUnsignedShort(-1640531527);
              var11 = TaggedServerDataRequest.field_g.readNullableString((byte) -95);
              var7 = TaggedServerDataRequest.field_g.readUnsignedByte((byte) -110);
              if ((1 & var7) != 0) {
                ContentTransitionPhase.appendCachedClientSeed(-17184);
              }
              if (!param5) {
                stackIn_43_0 = ((var7 & 8) != 0);
                ArchiveConnectionHandshake.field_b = stackIn_43_0;
                stackIn_46_0 = ((4 & var7) != 0);
                LoginFormResources.field_a = stackIn_46_0;
                if (!ArchiveConnectionHandshake.field_b) {
                }
              }
              if (TextFieldStyle.field_t) {
                TaggedServerDataRequest.field_g.readUnsignedByte((byte) -122);
                TaggedServerDataRequest.field_g.readUnsignedByte((byte) -108);
                TaggedServerDataRequest.field_g.readInt(-3);
                BoundedRandomAccessFile.field_a = TaggedServerDataRequest.field_g.readUnsignedShort(-1640531527);
                ReflectionCheck.field_q = new byte[BoundedRandomAccessFile.field_a];
                for (var8 = 0; BoundedRandomAccessFile.field_a > var8; var8++) {
                  ReflectionCheck.field_q[var8] = TaggedServerDataRequest.field_g.readByte(96);
                }
              }
              SocialListPriority.field_b = TaggedServerDataRequest.field_g.readString(true);
              var12 = (CharSequence) ((Object) SocialListPriority.field_b);
              EmailLoginCredentials.field_e = CachedArchiveSource.normalizeDisplayName(var12, 0);
              UnreadMessageState.field_d = TaggedServerDataRequest.field_g.readUnsignedByte((byte) -94);
              CheckboxStyle.field_a = field_b;
              if (DraggableWidgetContainer.field_E.getType((byte) -124) != BufferedRandomAccessFile.field_h) {
                if (DraggableWidgetContainer.field_E.getType((byte) -113) == AccountCreationController.field_b) {
                  LeaderboardPlayerRecord.field_g.saveLoginMethodCookie(1, DiskCacheWorker.getActiveApplet(0));
                }
              } else {
                EmailFormatValidator.field_k.saveLoginMethodCookie(1, DiskCacheWorker.getActiveApplet(0));
              }
              ClientClock.field_a = false;
              if (var11 != null) {
                DefaultTextWidgetRenderer.persistSettingsCookie(0, DiskCacheWorker.getActiveApplet(0), var11);
              }
              if (0 >= TextHotspotBounds.field_m &&
                !LoginFormResources.field_a) {
                try {
                  JavaScriptBridge.callWithoutArguments(DiskCacheWorker.getActiveApplet(0), "unzap", -31185);
                } catch (java.lang.Throwable decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              } else {
                try {
                  JavaScriptBridge.callWithArguments(true, new Object[]{WhirlpoolHasher.decodeBase37DisplayName(ClientMenuSupport.field_b, 7)}, DiskCacheWorker.getActiveApplet(0), "zap");
                } catch (java.lang.Throwable decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              }
              if (TextHotspotBounds.field_m > 0) {
                EditableTextField.field_B = true;
              }
              ReflectionCheck.field_p.setCipherSeed(TextFieldStyle.field_r, 126);
              for (var8Lifetime1 = 0; var8Lifetime1 < 4; var8Lifetime1++) {
                TextFieldStyle.field_r[var8Lifetime1] = TextFieldStyle.field_r[var8Lifetime1] + 50;
              }
              TaggedServerDataRequest.field_g.setCipherSeed(TextFieldStyle.field_r, 98);
              stackIn_74_0 = RasterStateStack.field_d;
              return stackIn_74_0;
            }
            if (WeightedCacheEntry.field_q == CheckboxStyle.field_a &&
              LobbyReconnectController.isPacketPayloadAvailable(1)) {
              ClientConnectionSupport.closeGameConnection((byte) 18);
              if (RasterStateStack.field_d == 7 &&
                !ClientClock.field_a) {
                ClientClock.field_a = true;
                stackIn_81_0 = -1;
                return stackIn_81_0;
              }
              if (RasterStateStack.field_d == 7) {
                RasterStateStack.field_d = 3;
              }
              ImageProducerRasterBuffer.field_o = TaggedServerDataRequest.field_g.readString(true);
              ClientClock.field_a = false;
              stackIn_86_0 = RasterStateStack.field_d;
              return stackIn_86_0;
            }
            if (param0 != -37) {
              field_c = (String) null;
            }
            if (null == NodeHashTableIterator.field_a) {
              if (ClientClock.field_a) {
                if (LoginMethodPreference.getLoginRequestElapsedMillis((byte) -110) > 30000L) {
                  ImageProducerRasterBuffer.field_o = SpriteButtonStyle.field_t;
                } else {
                  ImageProducerRasterBuffer.field_o = Platform.field_k;
                }
                ClientClock.field_a = false;
                stackIn_96_0 = 3;
                return stackIn_96_0;
              }
              var6_intLifetime2 = ArchiveProvider.field_b;
              ArchiveProvider.field_b = RasterStateStack.field_b;
              RasterStateStack.field_b = var6_intLifetime2;
              ClientClock.field_a = true;
            }
            stackIn_99_0 = -1;
            return stackIn_99_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var6 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_102_0 = var6;
            stackIn_102_1 = new StringBuilder().append("b.A(").append(param0).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_103_2 = "null";
            } else {
              stackIn_103_2 = "{...}";
            }
            stackIn_105_1 = ((StringBuilder) (Object) stackIn_102_1).append(stackIn_103_2).append(',');
            if (param3 == null) {
              stackIn_106_2 = "null";
            } else {
              stackIn_106_2 = "{...}";
            }
            throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_102_0), ((StringBuilder) (Object) stackIn_105_1).append(stackIn_106_2).append(',').append(param4).append(',').append(param5).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void resetStaticState(int param0) {
        field_b = null;
        field_c = null;
        if (param0 < 17) {
          field_a = 12;
        }
    }

    static {
        field_b = new LoginHandshakeStage();
        field_c = "Not yet achieved";
    }
}
