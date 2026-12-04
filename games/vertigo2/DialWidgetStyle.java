/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialWidgetStyle implements WidgetListener {
    private int field_f;
    static UiPanel field_c;
    private int field_e;
    private int field_h;
    private int field_k;
    private int field_j;
    private BitmapFont field_d;
    static int field_g;
    private int field_b;
    private int field_i;
    static NineSliceFrame field_a;
    static String[] field_l;

    public final void paintWidget(boolean param0, int param1, boolean param2, UiWidget param3, int param4) {
        int var7 = 0;
        int var8 = 0;
        double var9 = 0.0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        RadialSelectorWidget var14 = null;
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        double var9Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        try {
          if (param3 instanceof RadialSelectorWidget) {
            stackIn_3_0 = (UiWidget) (param3);
          } else {
            stackIn_3_0 = null;
          }
          var14 = (RadialSelectorWidget) (stackIn_3_0);
          if (var14 != null) {
          }
          SoftwareRasterizer.fillRectangle(param1 + param3.x, param4 + param3.y, param3.width, param3.height, this.field_h);
          var7 = var14.field_J + param3.x + param1;
          var8 = param3.y + param4 + var14.field_M;
          SoftwareRasterizer.fillCircle(var7, var8, var14.field_L, this.field_e);
          if (var14.field_I != -1) {
            var9 = 2.0 * ((double)var14.field_I * 3.141592653589793) / (double)var14.field_S;
            var11 = (int)(-Math.sin(var9) * (double)var14.field_L);
            var12 = (int)(Math.cos(var9) * (double)var14.field_L);
            SoftwareRasterizer.fillCircle(var11 + var7, var12 + var8, 1, this.field_i);
          }
          SoftwareRasterizer.fillCircle(var7, var8, 2, 1);
          var9Lifetime1 = 2.0 * (3.141592653589793 * (double)var14.field_T) / (double)var14.field_S;
          var11Lifetime1 = (int)(-Math.sin(var9Lifetime1) * (double)var14.field_L);
          var12Lifetime1 = (int)(Math.cos(var9Lifetime1) * (double)var14.field_L);
          SoftwareRasterizer.drawLine(var7, var8, var7 + var11Lifetime1, var8 + var12Lifetime1, 1);
          if (!param2) {
            return;
          }
          if (null != this.field_d) {
            var13 = this.field_f + (var14.field_J + var14.field_L);
            this.field_d.drawParagraph(param3.text, var13 + (param1 + param3.x), param3.y + param4 + this.field_b, -var13 - this.field_f + param3.width, -(this.field_f << 1) + param3.height, this.field_k, this.field_j, 1, 1, 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_15_0 = var6;
          stackIn_15_1 = new StringBuilder().append("td.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param4).append(')').toString());
        }
    }

    final static RectangleTexturePrimitive decodeRectanglePrimitive(boolean param0, PacketBuffer param1) {
        RuntimeException var2 = null;
        RectangleTexturePrimitive stackIn_2_0 = null;
        RectangleTexturePrimitive stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            stackIn_4_0 = new RectangleTexturePrimitive(param1.readSignedShort(2), param1.readSignedShort(2), param1.readSignedShort(2), param1.readSignedShort(2), param1.readUnsignedMedium(0), param1.readUnsignedMedium(0), param1.readUnsignedByte(-11));
            return stackIn_4_0;
          }
          stackIn_2_0 = (RectangleTexturePrimitive) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("td.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_l = null;
        if (param0 < 22) {
          return;
        }
        field_c = null;
    }

    final static Sprite createFirstDecodedRgbOrArgbSprite(int param0) {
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
        var7 = Vertigo2.field_L ? 1 : 0;
        if (param0 != 4205) {
          field_g = -98;
        }
        var1 = CampaignScoreSubmission.field_w[0] * SpriteWidthsAndLobbySetup.field_c[0];
        var16 = SlopeMagnitudeTextureFilter.field_y[0];
        if (!HighscoreSummaryRow.field_j[0]) {
          var8 = new int[var1];
          for (var5_int = 0; var5_int < var1; var5_int++) {
            var8[var5_int] = ChatHistoryAndClientUi.field_c[PlayerContextMenu.bitwiseAnd((int) var16[var5_int], 255)];
          }
          var3 = new Sprite(BirthDateChatEnableForm.field_M, DisplayNameSuggestionSupport.field_c, LobbyLayoutAndPacketState.field_a[0], SpriteOffsetsAndLobbyNotice.field_a[0], SpriteWidthsAndLobbySetup.field_c[0], CampaignScoreSubmission.field_w[0], var8);
        } else {
          var17 = SavedLoginMethod.field_c[0];
          var13 = new int[var1];
          var11 = var13;
          var5 = var11;
          for (var6 = 0; var1 > var6; var6++) {
            var5[var6] = PasswordFieldStyle.bitwiseOr(PlayerContextMenu.bitwiseAnd((int) var17[var6], 255) << 24, ChatHistoryAndClientUi.field_c[PlayerContextMenu.bitwiseAnd(255, (int) var16[var6])]);
          }
          var3 = new ArgbSprite(BirthDateChatEnableForm.field_M, DisplayNameSuggestionSupport.field_c, LobbyLayoutAndPacketState.field_a[0], SpriteOffsetsAndLobbyNotice.field_a[0], SpriteWidthsAndLobbySetup.field_c[0], CampaignScoreSubmission.field_w[0], var13);
        }
        FixedCapacityNodeCache.clearDecodedSpriteScratch((byte) 37);
        return (Sprite) (var3);
    }

    final static void drawAccountOverlayBackdrop(boolean param0, boolean param1, byte param2) {
        if (param1) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_e, SoftwareRasterizer.field_j, 0, 192);
        } else {
          SoftwareRasterizer.clearRaster();
        }
        if (param2 != -77) {
          DialWidgetStyle.clearStaticReferences((byte) -93);
        }
        SpriteWidthsAndLobbySetup.resetLoginPanelInputBounds(param1, false);
    }

    DialWidgetStyle(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        try {
          this.field_f = param1;
          this.field_e = param5;
          this.field_j = param4;
          this.field_k = param3;
          this.field_i = param6;
          this.field_b = param2;
          this.field_d = param0;
          this.field_h = param7;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "td.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    static {
        field_g = 10;
    }
}
