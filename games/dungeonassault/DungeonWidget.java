/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class DungeonWidget extends IntrusiveNode {
    static String[] field_j;
    int field_v;
    boolean field_w;
    DungeonWidget field_r;
    int field_m;
    DungeonTooltip field_n;
    int field_t;
    static boolean field_o;
    int field_p;
    static String field_y;
    static int field_l;
    int field_x;
    static RgbSprite field_s;
    int field_q;
    static RgbSprite field_k;
    Object field_u;
    int field_i;

    final static byte[] readPackedByteArray(CipherPacketBuffer param0, boolean param1, int param2, byte[] param3) {
        int var4_int = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        byte[] stackIn_18_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var8 = DungeonAssault.field_K;
        try {
          var4_int = param0.readBits(-106, param2);
          if (var4_int == 0) {
            return null;
          }
          if (param3 == null ||
            param3.length != var4_int) {
            param3 = new byte[var4_int];
          }
          var5 = param0.readBits(-122, 3);
          var6 = (byte)param0.readBits(119, 8);
          if (param1) {
            field_j = (String[]) null;
          }
          if (var5 <= 0) {
            for (var7 = 0; var4_int > var7; var7++) {
              param3[var7] = (byte)var6;
            }
          } else {
            for (var7 = 0; var7 < var4_int; var7++) {
              param3[var7] = (byte)(var6 + param0.readBits(-73, var5));
            }
          }
          stackIn_18_0 = (byte[]) (param3);
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_21_0 = var4;
          stackIn_21_1 = new StringBuilder().append("rj.V(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    final boolean containsPointer(byte param0, int param1, int param2) {
        boolean stackIn_10_0 = false;
        if (!this.field_w) {
          return false;
        }
        param2 = param2 - this.field_t;
        param1 = param1 - this.field_i;
        if (param0 < 32) {
          return true;
        }
        stackIn_10_0 = (0 <= param2) && (param1 >= 0) && (this.field_q > param2) && (this.field_x > param1);
        return stackIn_10_0;
    }

    void detachWidget(byte param0) {
        if (param0 != 30) {
          this.handleWidgetDrag(-28, 91, -122);
        }
        this.unlink(false);
    }

    final void drawWidgetAtHorizontalOffset(int param0) {
        this.drawWidget(param0, param0 ^ 8187, 0);
    }

    final void drawWidgetBackgroundAtOrigin(int param0) {
        if (param0 < 60) {
          this.field_v = -29;
        }
        this.drawWidgetBackground(0, 0, (byte) 124);
    }

    void resizeWidget(boolean param0, int param1, int param2) {
        this.setAnchoredWidgetSize(2, param2, param1);
        if (param0) {
          this.drawWidget(-54, -3, 63);
        }
    }

    final void moveWidgetTo(int param0, int param1, byte param2) {
        if (param0 == this.field_t &&
          param1 == this.field_i) {
          return;
        }
        if ((2 & this.field_v) != 0) {
          this.field_i = this.field_i + this.field_x;
        }
        if (0 != (1 & this.field_v)) {
          this.field_t = this.field_t + this.field_q;
        }
        this.translateWidget(-this.field_i + param1, param0 - this.field_t, 108);
        if (0 != (this.field_v & 2)) {
          this.field_i = this.field_i - this.field_x;
        }
        if ((this.field_v & 1) != 0) {
          this.field_t = this.field_t - this.field_q;
        }
        if (param2 != 4) {
          this.field_p = 44;
        }
    }

    void drawWidget(int param0, int param1, int param2) {
        if (param1 != 8187) {
          this.field_p = 99;
        }
    }

    final static CoverageBitmapFont createBitmapFontFromDecodedSheet(byte[] param0, int param1) {
        CoverageBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        Object stackIn_2_0 = null;
        CoverageBitmapFont stackIn_5_0 = null;
        CoverageBitmapFont stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == null) {
            stackIn_2_0 = null;
            return (CoverageBitmapFont) (stackIn_2_0);
          }
          var2 = new CoverageBitmapFont(param0, MusicPatchPcmStream.field_t, RichTextLayout.field_g, DecodedSpriteMetrics.field_f, DialControlRenderer.field_k, CachedResourceArchiveFactory.field_b, DecodedSpritePixelBuffers.field_q);
          if (param1 != 18118) {
            stackIn_5_0 = (CoverageBitmapFont) null;
            return stackIn_5_0;
          }
          SpriteDecodeBufferCleanup.clearDecodedSpriteBuffers(500);
          stackIn_7_0 = var2;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_10_0 = var2_ref;
          stackIn_10_1 = new StringBuilder().append("rj.HA(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    void handleWidgetDrag(int param0, int param1, int param2) {
        if (param1 != 128) {
          this.field_q = 96;
        }
    }

    void drawWidgetBackground(int param0, int param1, byte param2) {
        int var4 = -24 % ((41 - param2) / 61);
    }

    void handleWidgetMouseWheel(int param0, int param1) {
        if (param0 != 1) {
          DungeonWidget.pollLoginSocketConnection((byte) -122, true);
        }
        if (null != this.field_r) {
          this.field_r.handleWidgetMouseWheel(1, param1);
        }
    }

    void handleWidgetClick(int param0, byte param1, int param2) {
        if (param1 > -59) {
          this.field_p = -18;
        }
    }

    void translateWidget(int param0, int param1, int param2) {
        this.field_i = this.field_i + param0;
        if (param2 <= 69) {
          this.field_p = -102;
        }
        this.field_t = this.field_t + param1;
    }

    private final void setAnchoredWidgetSize(int param0, int param1, int param2) {
        if ((param0 & this.field_v) != 0) {
          this.field_i = this.field_i + (-param1 + this.field_x);
        }
        if (0 != (1 & this.field_v)) {
          this.field_t = this.field_t + (-param2 + this.field_q);
        }
        this.field_x = param1;
        this.field_q = param2;
    }

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          field_j = (String[]) null;
        }
        field_y = null;
        field_j = null;
        field_k = null;
        field_s = null;
    }

    final static RgbSprite createDownArrowSprite(byte param0) {
        int var2 = 0;
        int var3 = DungeonAssault.field_K;
        RgbSprite var1 = new RgbSprite(11, 11);
        NormalMappedRenderTargetStack.pushColorRenderTarget(var1);
        if (param0 <= 105) {
          return (RgbSprite) null;
        }
        for (var2 = 0; var2 < 5; var2++) {
          SoftwareRasterizer.drawHorizontalLine(var2, 3 + var2, 11 - 2 * var2, 65793);
        }
        NormalMappedRenderTargetStack.restoreRenderTarget();
        return var1;
    }

    final static boolean pollLoginSocketConnection(byte param0, boolean param1) {
        try {
          CipherPacketBuffer var5 = null;
          CipherPacketBuffer var6 = null;
          if (ImageProducerRasterBuffer.field_m == null) {
            ImageProducerRasterBuffer.field_m = AlternateUsernameLoginCredentials.field_q.requestDirectSocket(-74, StateStyledWidget.field_E, DequeWidgetContainer.field_D);
          }
          if (param0 <= 23) {
            byte[] var3 = (byte[]) null;
            DungeonWidget.readPackedByteArray((CipherPacketBuffer) null, false, -48, (byte[]) null);
          }
          if (0 == ImageProducerRasterBuffer.field_m.status) {
            return false;
          }
          long dupTemp$0 = DungeonAssetInitialization.correctedCurrentTimeMillis(-2456);
          VolumeAdjustedMusicTrack.field_e = dupTemp$0;
          EmailFormatValidator.field_o = dupTemp$0;
          if (ImageProducerRasterBuffer.field_m.status != 1) {
            VerticalScrollbar.field_A = SocketArchiveNetworkClient.field_B;
          } else {
            try {
              GameSocketState.field_c = new BufferedSocket((java.net.Socket) (ImageProducerRasterBuffer.field_m.result), AlternateUsernameLoginCredentials.field_q);
              DungeonRoomType.field_B.position = 0;
              var5 = IntHashTable.field_c;
              var6 = var5;
              var6.position = 0;
              VerticalScrollbar.field_A = ClientTooltipState.field_c;
              ProxyAuthenticationRequiredException.field_f = !param1 ? -1 : -2;
              RaidEncounterDialog.field_E = !param1 ? -1 : -2;
              SpriteGeometry.field_C = !param1 ? -1 : -2;
              AccountRegistrationPanel.writeClientVersionHeader(MouseInput.field_g, DungeonRoomType.field_B, ByteArrayPoolSupport.field_b, 119, SpriteGeometry.field_D);
              AccountCreationService.flushOutgoingGamePackets(0, -1);
            } catch (IOException iOException) {
              VerticalScrollbar.field_A = SocketArchiveNetworkClient.field_B;
            }
          }
          ImageProducerRasterBuffer.field_m = null;
          return true;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    DungeonWidget findWidgetAt(int param0, int param1, int param2) {
        if (this.containsPointer((byte) 114, param1, param2)) {
          return this;
        }
        if (param0 <= -10) {
          return null;
        }
        return (DungeonWidget) null;
    }

    DungeonWidget(int param0, int param1, int param2, int param3, int param4) {
        this(param0, param1, param4);
        this.setAnchoredWidgetSize(2, param3, param2);
    }

    private DungeonWidget(int param0, int param1, int param2) {
        this.field_q = 0;
        this.field_i = param1;
        this.field_w = true;
        this.field_x = 0;
        this.field_t = param0;
        this.field_u = null;
        this.field_v = param2;
        StableScreenAssets.field_h.addLast((IntrusiveNode) (this), false);
    }

    static {
        field_j = new String[]{"Armoured", "Ignores first failed roll in each combat."};
        field_y = "The account name you use to access RuneScape and other Jagex.com games";
        field_l = 128;
    }
}
