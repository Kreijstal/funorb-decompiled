/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FlatCheckboxStyle implements WidgetRenderer {
    private int field_c;
    static String field_o;
    private int field_l;
    static String[] field_k;
    private int field_j;
    private BitmapFont field_n;
    private int field_a;
    private int field_b;
    static RgbSprite[] field_m;
    private int field_h;
    private int field_i;
    static ContentTransitionPhase field_g;
    private int field_f;
    private int field_p;
    private int field_e;
    private int field_d;

    public static void clearStaticReferences(int param0) {
        field_o = null;
        field_k = null;
        field_g = null;
        if (param0 <= 65) {
          field_o = (String) null;
        }
        field_m = null;
    }

    final static int pollAccountServiceRequest(boolean param0, String param1, int param2, int param3, LoginNameValue param4, int param5, LoginNameValue param6) {
        int var13 = 0;
        int stackIn_4_0 = 0;
        PacketBuffer stackIn_14_0 = null;
        String stackIn_15_1 = null;
        PacketBuffer stackIn_17_0 = null;
        String stackIn_18_1 = null;
        int stackIn_28_0 = 0;
        int stackIn_43_0 = 0;
        int stackIn_52_0 = 0;
        int stackIn_60_0 = 0;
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
        int var10 = 0;
        String var10_ref_String = null;
        String var11_ref_String = null;
        int var11 = 0;
        int var12 = 0;
        int var14 = 0;
        String var15 = null;
        Object var16 = null;
        CharSequence var17 = null;
        String var11_ref_StringLifetime1;
        String var11_ref_StringLifetime2;
        String var11_ref_StringLifetime3;
        String var11_ref_StringLifetime4;
        int var10Lifetime1;
        int var10Lifetime2;
        int var9Lifetime1;
        int var9Lifetime2;
        var16 = null;
        var14 = Bounce.field_N;
        try {
          var15 = param4.getName((byte) -56);
          var11_ref_String = var15;
          var11_ref_StringLifetime1 = var15;
          var8 = param6.getName((byte) -106);
          var11_ref_StringLifetime2 = var8;
          var11_ref_StringLifetime3 = var8;
          if (NodeHashTableIterator.field_a == null &&
            !BoundedRandomAccessFile.pollGameServerConnection(false, 122)) {
            stackIn_4_0 = -1;
            return stackIn_4_0;
          }
          if (ClientException.field_c == CheckboxStyle.field_a) {
            UiWidget.field_p = null;
            ReflectionCheck.field_p.position = 0;
            if (param1 == null) {
              FullscreenDisplayMode.field_g.position = 0;
              FullscreenDisplayMode.field_g.writeInt(ValidationStatusIcon.field_C.nextInt(), (byte) 124);
              FullscreenDisplayMode.field_g.writeInt(ValidationStatusIcon.field_C.nextInt(), (byte) 67);
              stackIn_14_0 = FullscreenDisplayMode.field_g;
              if (!param4.shouldSendName((byte) 56)) {
                stackIn_15_1 = "";
              } else {
                stackIn_15_1 = var15;
              }
              ((PacketBuffer) (Object) stackIn_14_0).writePrefixedString(stackIn_15_1, (byte) -67);
              stackIn_17_0 = FullscreenDisplayMode.field_g;
              if (!param6.shouldSendName((byte) 56)) {
                stackIn_18_1 = "";
              } else {
                stackIn_18_1 = var8;
              }
              ((PacketBuffer) (Object) stackIn_17_0).writePrefixedString(stackIn_18_1, (byte) -67);
              ReflectionCheck.field_p.writeByte(16, (byte) 94);
              ReflectionCheck.field_p.position = ReflectionCheck.field_p.position + 1;
              var9 = ReflectionCheck.field_p.position;
              AccountNameRequests.writeEncryptedCredentialPayload(NodeHashTableIterator.field_b, false, ReflectionCheck.field_p, FullscreenDisplayMode.field_g, SocialListPriority.field_a);
              ReflectionCheck.field_p.backpatchByteLength(-var9 + ReflectionCheck.field_p.position, true);
            } else {
              var9 = 0;
              FullscreenDisplayMode.field_g.position = 0;
              if (param0) {
                var9 = var9 | 1;
              }
              FullscreenDisplayMode.field_g.writeInt(ValidationStatusIcon.field_C.nextInt(), (byte) -97);
              FullscreenDisplayMode.field_g.writeInt(ValidationStatusIcon.field_C.nextInt(), (byte) -64);
              FullscreenDisplayMode.field_g.writePrefixedString(var15, (byte) -67);
              FullscreenDisplayMode.field_g.writePrefixedString(var8, (byte) -67);
              var17 = (CharSequence) ((Object) param1);
              FullscreenDisplayMode.field_g.writePrefixedString(DebouncedFieldValidator.sanitizeAsciiAccountName(-109, var17), (byte) -67);
              FullscreenDisplayMode.field_g.writeShort(-750655096, param3);
              FullscreenDisplayMode.field_g.writeByte(param5, (byte) 106);
              FullscreenDisplayMode.field_g.writeByte(var9, (byte) 100);
              ReflectionCheck.field_p.writeByte(18, (byte) 105);
              ReflectionCheck.field_p.position = ReflectionCheck.field_p.position + 2;
              var10 = ReflectionCheck.field_p.position;
              var11_ref_StringLifetime4 = Bzip2State.readSavedAppletSettings(true, DiskCacheWorker.getActiveApplet(0));
              if (var11_ref_StringLifetime4 == null) {
                var11_ref_StringLifetime4 = "";
              }
              ReflectionCheck.field_p.writeString(-256, var11_ref_StringLifetime4);
              AccountNameRequests.writeEncryptedCredentialPayload(NodeHashTableIterator.field_b, false, ReflectionCheck.field_p, FullscreenDisplayMode.field_g, SocialListPriority.field_a);
              ReflectionCheck.field_p.backpatchShortLength(-124, ReflectionCheck.field_p.position - var10);
            }
            ByteArrayPoolSupport.flushGamePackets(-1, true);
            CheckboxStyle.field_a = MusicPatch.field_q;
          }
          if (CheckboxStyle.field_a == MusicPatch.field_q &&
            IsaacRandom.pollIncomingPacketBytes(1, 3)) {
            var9Lifetime1 = TaggedServerDataRequest.field_g.readUnsignedByte((byte) -84);
            TaggedServerDataRequest.field_g.position = 0;
            if (var9Lifetime1 >= 100 &&
              var9Lifetime1 <= 105) {
              LoginMenuResources.field_l = new String[-100 + var9Lifetime1];
              CheckboxStyle.field_a = PostLoginMessageDialog.field_b;
            } else {
              if (var9Lifetime1 == 248) {
                StartupLogoRenderer.setAppletStartupMarker((byte) -118, DiskCacheWorker.getActiveApplet(0));
                ImageProducerRasterBuffer.field_o = LoginPacketWriter.field_a;
                ClientConnectionSupport.closeGameConnection((byte) 18);
                ClientClock.field_a = false;
                stackIn_28_0 = var9Lifetime1;
                return stackIn_28_0;
              }
              if (var9Lifetime1 != 99) {
                CheckboxStyle.field_a = PackedServerDataRequest.field_i;
                LeaderboardQueries.field_d = -1;
                RasterStateStack.field_d = var9Lifetime1;
              } else {
                IsaacRandom.pollIncomingPacketBytes(BufferedRandomAccessFile.getAccountFlagResponseLength(false), 3);
                UiWidget.field_p = new Boolean(ViewportSizingController.readAccountResponseFlag(TaggedServerDataRequest.field_g, (byte) 87));
                TaggedServerDataRequest.field_g.position = 0;
              }
            }
          }
          var9Lifetime2 = 71 / ((param2 + 45) / 32);
          if (CheckboxStyle.field_a == PostLoginMessageDialog.field_b) {
            var10Lifetime1 = 2;
            if (IsaacRandom.pollIncomingPacketBytes(var10Lifetime1, 3)) {
              var11 = TaggedServerDataRequest.field_g.readUnsignedShort(-1640531527);
              TaggedServerDataRequest.field_g.position = 0;
              if (IsaacRandom.pollIncomingPacketBytes(var11, 3)) {
                var12 = LoginMenuResources.field_l.length;
                for (var13 = 0; var12 > var13; var13++) {
                  LoginMenuResources.field_l[var13] = TaggedServerDataRequest.field_g.readPrefixedString(true);
                }
                ClientConnectionSupport.closeGameConnection((byte) 18);
                ClientClock.field_a = false;
                stackIn_43_0 = 100 + var12;
                return stackIn_43_0;
              }
            }
          }
          if (PackedServerDataRequest.field_i == CheckboxStyle.field_a &&
            LobbyReconnectController.isPacketPayloadAvailable(1)) {
            if (255 != RasterStateStack.field_d) {
              ImageProducerRasterBuffer.field_o = TaggedServerDataRequest.field_g.readString(true);
            } else {
              var10_ref_String = TaggedServerDataRequest.field_g.readNullableString((byte) 57);
              if (var10_ref_String != null) {
                DefaultTextWidgetRenderer.persistSettingsCookie(0, DiskCacheWorker.getActiveApplet(0), var10_ref_String);
              }
            }
            ClientConnectionSupport.closeGameConnection((byte) 18);
            ClientClock.field_a = false;
            stackIn_52_0 = RasterStateStack.field_d;
            return stackIn_52_0;
          }
          if (NodeHashTableIterator.field_a == null) {
            if (ClientClock.field_a) {
              if (LoginMethodPreference.getLoginRequestElapsedMillis((byte) 76) > 30000L) {
                ImageProducerRasterBuffer.field_o = SpriteButtonStyle.field_t;
              } else {
                ImageProducerRasterBuffer.field_o = Platform.field_k;
              }
              ClientClock.field_a = false;
              stackIn_60_0 = 249;
              return stackIn_60_0;
            }
            var10Lifetime2 = ArchiveProvider.field_b;
            ArchiveProvider.field_b = RasterStateStack.field_b;
            ClientClock.field_a = true;
            RasterStateStack.field_b = var10Lifetime2;
          }
          stackIn_63_0 = -1;
          return stackIn_63_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_66_0 = var7;
          stackIn_66_1 = new StringBuilder().append("vb.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_67_2 = "null";
          } else {
            stackIn_67_2 = "{...}";
          }
          stackIn_69_1 = ((StringBuilder) (Object) stackIn_66_1).append(stackIn_67_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_70_2 = "null";
          } else {
            stackIn_70_2 = "{...}";
          }
          stackIn_72_1 = ((StringBuilder) (Object) stackIn_69_1).append(stackIn_70_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_73_2 = "null";
          } else {
            stackIn_73_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_66_0), ((StringBuilder) (Object) stackIn_72_1).append(stackIn_73_2).append(')').toString());
        }
    }

    public final void paintWidget(int param0, UiWidget param1, byte param2, boolean param3, int param4) {
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        ToggleButton var12 = null;
        try {
          if (!(param1 instanceof ToggleButton)) {
            stackIn_3_0 = null;
          } else {
            stackIn_3_0 = (UiWidget) (param1);
          }
          var12 = (ToggleButton) (stackIn_3_0);
          var8 = -100 / ((-60 - param2) / 56);
          if (var12 != null) {
            param3 = param3 & var12.field_y;
          }
          var7 = 5592405;
          SoftwareRasterizer.fillRectangle(param1.field_r + param4, param1.field_i + param0, param1.field_k, param1.field_m, this.field_h);
          if (param3) {
            var7 = 16777215;
          }
          var9 = this.field_a + param4 + param1.field_r;
          var10 = param0 + param1.field_i + this.field_p;
          SoftwareRasterizer.drawRectangleShadow(var9, var10, this.field_d, this.field_l, 5592405);
          SoftwareRasterizer.fillRectangle(var9, var10, this.field_d, this.field_l, var7);
          if (var12.field_z) {
            SoftwareRasterizer.drawLine(var9, var10, this.field_d + var9, var10 + this.field_l, 1);
            SoftwareRasterizer.drawLine(this.field_d + var9, var10, var9, var10 + this.field_l, 1);
          }
          if (null != this.field_n) {
            var11 = this.field_i + this.field_a + this.field_d;
            this.field_n.drawParagraph(param1.field_h, var11 + (param4 + param1.field_r), this.field_f + param1.field_i + param0, param1.field_k - (var11 + this.field_i), param1.field_m - (this.field_i << 1), this.field_c, this.field_b, this.field_e, this.field_j, 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_16_0 = var6;
          stackIn_16_1 = new StringBuilder().append("vb.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static void clearDecodedSpriteSheet(byte param0) {
        InheritableRenderProperties.field_V = null;
        LoginMethodPreference.field_c = (byte[][]) null;
        ConfirmedEmailAvailabilityValidator.field_n = null;
        if (param0 != 122) {
          FlatCheckboxStyle.clearStaticReferences(75);
        }
        LeaderboardSubmission.field_k = null;
        HuffmanDecoder.field_c = null;
        NameCheckRequest.field_i = null;
    }

    FlatCheckboxStyle(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        this.field_j = 1;
        this.field_e = 1;
        try {
          this.field_n = param0;
          this.field_p = param6;
          this.field_d = param8;
          this.field_a = param5;
          this.field_c = param3;
          this.field_b = param4;
          this.field_l = param7;
          this.field_f = param2;
          this.field_i = param1;
          this.field_h = param9;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "vb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ')');
        }
    }

    static {
        field_o = "Connection lost - attempting to reconnect";
        field_g = new ContentTransitionPhase();
    }
}
