/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidationStatusWidget extends RichTextWidget {
    private int field_L;
    private String field_I;
    private FieldValidator field_H;
    private RgbSprite field_K;

    final void drawWidget(int param0, int param1, int param2, int param3) {
        String var5;
        LoginPacketWriter var6;
        TextWidgetRenderer var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        RgbSprite var14;
        RgbSprite var15;
        RgbSprite var16;
        LoginPacketWriter var6Lifetime1;
        regionExit1: {
          regionExit2: {
            regionExit3: {
              var13 = Bounce.field_N;
              var6 = this.field_H.getValidationStatus((byte) 122);
              if (TextHotspotBounds.field_o != var6 &&
                MenuSelectionInput.field_c != var6) {
                var5 = this.field_H.getValidationMessage((byte) 66);
                if (var5 == null) {
                  var5 = this.field_I;
                  break regionExit3;
                }
                if (!var5.equals(this.field_h)) {
                  break regionExit2;
                }
                break regionExit1;
              }
              var5 = LeaderboardSubmission.field_l;
            }
            if (var5.equals(this.field_h)) {
              break regionExit1;
            }
          }
          this.field_h = var5;
          this.rebuildHotspotBounds(0);
        }
        super.drawWidget(param0, param1, 111, param3);
        var6Lifetime1 = this.field_H.getValidationStatus((byte) 124);
        var8 = (TextWidgetRenderer) ((Object) this.field_j);
        var9 = param3 + this.field_r;
        if (param2 <= 33) {
          this.drawWidget(-109, -117, 123, 87);
        }
        var10 = var8.getTextOriginY(param1, (UiWidget) (this), (byte) 51) + (var8.getTextLayout((UiWidget) (this), 0).getLayoutHeight((byte) 14) >> 1);
        if (var6Lifetime1 != TextHotspotBounds.field_o &&
          var6Lifetime1 != MenuSelectionInput.field_c) {
          if (MeshMaterial.field_e == var6Lifetime1) {
            var14 = ValidationStatusIcon.field_E[2];
            var14.drawAdditive(var9, var10 - (var14.field_q >> 1), 256);
          } else if (LoginScreenData.field_a == var6Lifetime1) {
            var15 = ValidationStatusIcon.field_E[1];
            var15.drawAdditive(var9, -(var15.field_q >> 1) + var10, 256);
          }
        } else {
          var16 = ValidationStatusIcon.field_E[0];
          var11 = var16.field_t << 1;
          var12 = var16.field_o << 1;
          if (null != this.field_K &&
            this.field_K.field_s >= var11 &&
            this.field_K.field_q >= var12) {
            QuickChatPhraseCache.setSpriteRasterTarget(this.field_K, 1);
            SoftwareRasterizer.clearRaster();
          } else {
            this.field_K = new RgbSprite(var11, var12);
            QuickChatPhraseCache.setSpriteRasterTarget(this.field_K, 1);
          }
          var16.drawRotatedAboutBilinear(112, 144, var16.field_t << 4, var16.field_o << 4, -this.field_L << 10, 4096);
          LoginNameValue.restoreRasterTarget(-125);
          this.field_K.drawAdditive(var9 - (var16.field_t >> 1), -var16.field_o + var10, 256);
        }
    }

    final static boolean readNextGamePacket(boolean param0, int[] param1) {
        int var5_int = 0;
        int var6 = 0;
        RuntimeException stackIn_39_0 = null;
        StringBuilder stackIn_39_1 = null;
        String stackIn_40_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var2_long = 0L;
        RuntimeException var2 = null;
        DelayedIncomingPacket var4_ref_j = null;
        int var4 = 0;
        DelayedIncomingPacket var5 = null;
        int var7 = 0;
        var7 = Bounce.field_N;
        try {
          if (CheckboxStyle.field_a != GameLoginHandshake.field_b) {
            return false;
          }
          var2_long = ClientClock.correctedCurrentTimeMillis(-94);
          if (0 != DiskCacheWorker.field_c &&
            TextLineMetrics.field_c < 0) {
            var4_ref_j = (DelayedIncomingPacket) (InheritableRenderProperties.field_w.beginForward((byte) -99));
            if (var4_ref_j != null &&
              var4_ref_j.field_h < var2_long) {
              var4_ref_j.unlink(2);
              LeaderboardQueries.field_d = var4_ref_j.field_i.length;
              TaggedServerDataRequest.field_g.position = 0;
              for (var5_int = 0; LeaderboardQueries.field_d > var5_int; var5_int++) {
                TaggedServerDataRequest.field_g.payload[var5_int] = var4_ref_j.field_i[var5_int];
              }
              SingleChildWidgetContainer.field_z = SoundCache.field_f;
              SoundCache.field_f = DebouncedFieldValidator.field_b;
              DebouncedFieldValidator.field_b = RasterStateStack.field_d;
              RasterStateStack.field_d = var4_ref_j.field_g;
              return true;
            }
          }
          if (!param0) {
            return false;
          }
          while (true) {
            if (TextLineMetrics.field_c < 0) {
              TaggedServerDataRequest.field_g.position = 0;
              if (!IsaacRandom.pollIncomingPacketBytes(1, 3)) {
                return false;
              }
              TextLineMetrics.field_c = TaggedServerDataRequest.field_g.readCipheredByte((byte) 43);
              TaggedServerDataRequest.field_g.position = 0;
              LeaderboardQueries.field_d = param1[TextLineMetrics.field_c];
            }
            if (!LobbyReconnectController.isPacketPayloadAvailable(1)) {
              return false;
            }
            if (DiskCacheWorker.field_c == 0) {
              SingleChildWidgetContainer.field_z = SoundCache.field_f;
              SoundCache.field_f = DebouncedFieldValidator.field_b;
              DebouncedFieldValidator.field_b = RasterStateStack.field_d;
              RasterStateStack.field_d = TextLineMetrics.field_c;
              TextLineMetrics.field_c = -1;
              return true;
            }
            var4 = DiskCacheWorker.field_c;
            if (ArchiveSourceManager.field_c != 0.0) {
              var4 = (int)((double)var4 + ValidationStatusIcon.field_C.nextGaussian() * ArchiveSourceManager.field_c);
              if (var4 < 0) {
                var4 = 0;
              }
            }
            var5 = new DelayedIncomingPacket((long)var4 + var2_long, TextLineMetrics.field_c, new byte[LeaderboardQueries.field_d]);
            for (var6 = 0; var6 < LeaderboardQueries.field_d; var6++) {
              var5.field_i[var6] = TaggedServerDataRequest.field_g.payload[var6];
            }
            InheritableRenderProperties.field_w.addLast(1, var5);
            TextLineMetrics.field_c = -1;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_39_0 = var2;
          stackIn_39_1 = new StringBuilder().append("s.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_40_2 = "null";
          } else {
            stackIn_40_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_39_0), ((StringBuilder) (Object) stackIn_39_1).append(stackIn_40_2).append(')').toString());
        }
    }

    final boolean takeFocus(UiWidget param0, boolean param1) {
        RuntimeException var3 = null;
        int[] var4 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param1) {
            return false;
          }
          var4 = (int[]) null;
          ValidationStatusWidget.readNextGamePacket(true, (int[]) null);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("s.PA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    ValidationStatusWidget(FieldValidator param0, String param1, int param2, int param3, int param4, int param5) {
        super(param1, ViewportControllerSupport.getValidationStatusTextRenderer(93));
        try {
          this.field_H = param0;
          this.field_I = param1;
          this.setBounds(param5, 80, param4, param2, param3);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "s.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final String getTooltipText(int param0) {
        if (param0 == 0) {
          return null;
        }
        this.field_H = (FieldValidator) null;
        return null;
    }

    final static IndexedSprite loadIndexedSpriteByName(ResourceArchive param0, String param1, int param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        String var6 = null;
        IndexedSprite stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 28576) {
            var6 = (String) null;
            ValidationStatusWidget.loadIndexedSpriteByName((ResourceArchive) null, (String) null, 64, (String) null);
          }
          var4_int = param0.getGroupIdByName(param3, false);
          var5 = param0.getFileIdByName(var4_int, param1, 102);
          stackIn_3_0 = DefaultTextWidgetRenderer.loadIndexedSprite(var4_int, param0, 8, var5);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("s.A(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final void updatePointer(int param0, int param1, int param2, UiWidget param3) {
        try {
          this.field_L = this.field_L + 1;
          super.updatePointer(param0, param1, param2, param3);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "s.P(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean isLocalPlayerName(String param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        CharSequence var3 = null;
        boolean stackIn_1_0 = false;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = 13 % ((param1 - 68) / 58);
          var3 = (CharSequence) ((Object) param0);
          stackIn_1_0 = EmailLoginCredentials.field_e.equals(CachedArchiveSource.normalizeDisplayName(var3, 0));
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("s.C(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
    }
}
