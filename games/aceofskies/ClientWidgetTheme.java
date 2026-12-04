/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientWidgetTheme {
    private boolean field_m;
    int field_o;
    int field_f;
    int field_l;
    int field_d;
    private int field_a;
    WidgetRenderer field_g;
    int field_e;
    int field_j;
    WidgetRenderer field_n;
    BitmapFont field_b;
    WidgetRenderer field_c;
    WidgetRenderer field_k;
    int field_i;
    static int[] field_h;
    WidgetRenderer field_p;

    final void fillWidgetRectangleAlpha(int param0, int param1, int param2, int param3, int param4, byte param5, int param6) {
        if (param5 != -54) {
          String var9 = (String) null;
          this.drawSingleLineTooltip((String) null, 110, -89, 29);
        }
        SoftwareRasterizer.fillRectangleAlpha(param3, param1, param0, param6, param2, param4);
    }

    final void drawWidgetLine(int param0, int param1, int param2, int param3, int param4, int param5) {
        SoftwareRasterizer.drawLine(param3, param1, param2, param5, param0);
        if (param4 != 13053) {
          this.field_m = true;
        }
    }

    private final void drawSingleLineTooltip(String param0, int param1, int param2, int param3) {
        String stackIn_12_2 = null;
        try {
          int var5_int = this.field_b.measureTextWidth(param0);
          int var6 = this.field_b.capitalXAscent + this.field_b.maxDescent;
          int var7 = param3;
          if (SoftwareRasterizer.stride < 6 + (var7 + var5_int)) {
            var7 = SoftwareRasterizer.stride - var5_int - 6;
          }
          int var8 = param2 - (this.field_b.capitalXAscent - 32);
          if (SoftwareRasterizer.framebufferHeight < 6 + var6 + var8) {
            var8 = -6 + (-var6 + SoftwareRasterizer.framebufferHeight);
          }
          if (param1 != -22550) {
            this.field_f = -47;
          }
          SoftwareRasterizer.drawRectangle(var7, var8, 6 + var5_int, 6 + var6, this.field_a);
          SoftwareRasterizer.fillRectangle(1 + var7, 1 + var8, 4 + var5_int, 4 + var6, this.field_j);
          this.field_b.drawText(param0, 3 + var7, 3 + var8 + this.field_b.capitalXAscent, this.field_a, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_11_0 = var5;
          StringBuilder stackIn_11_1 = new StringBuilder().append("sa.C(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        int var1 = 63 % ((-74 - param0) / 49);
        field_h = null;
    }

    private final void drawWrappedTooltip(int param0, String param1, int param2, int param3) {
        String stackIn_31_2 = null;
        int var12 = 0;
        int var15 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          int var5_int = this.field_f + this.field_e;
          int var6 = this.field_o + this.field_l;
          int var7 = this.field_i;
          if (var7 == -1) {
            var7 = this.field_b.maxDescent + this.field_b.maxAscent;
          }
          int var8 = SoftwareRasterizer.stride >> 2;
          int var9 = this.field_b.measureTextWidth(param1);
          if (param3 != 27201) {
            ClientWidgetTheme.clearStaticReferences(51);
          }
          int var10 = this.field_b.maxDescent + this.field_b.maxAscent;
          int var11 = 1;
          if (var8 < var9 ||
            param1.indexOf("<br>") != -1) {
            if (var9 <= var8) {
              var12 = var8;
            } else {
              int var13 = var9 / var8;
              var12 = 2 * ((-1 + var13 + var9 % var8) / var13) + var8;
            }
            if (TextureProviderBase.field_b == null) {
              TextureProviderBase.field_b = new String[16];
            }
            int var11Lifetime1 = this.field_b.wrapText(param1, new int[]{var12}, TextureProviderBase.field_b);
            var9 = 0;
            var10 = var10 + var7 * (var11Lifetime1 - 1);
            for (int var13Lifetime2 = 0; var11Lifetime1 > var13Lifetime2; var13Lifetime2++) {
              int var14 = this.field_b.measureTextWidth(TextureProviderBase.field_b[var13Lifetime2]);
              if (var14 > var9) {
                var9 = var14;
              }
            }
          }
          var12 = param0;
          if (var9 + var12 + var5_int > SoftwareRasterizer.stride) {
            var12 = SoftwareRasterizer.stride - (var9 + var5_int);
          }
          int var13Lifetime1 = 32 + (param2 - this.field_b.capitalXAscent);
          if (var13Lifetime1 + (var10 + var6) > SoftwareRasterizer.framebufferHeight) {
            var13Lifetime1 = -var6 - var10 + param2;
          }
          SoftwareRasterizer.drawRectangle(var12, var13Lifetime1, var9 + var5_int, var6 + var10, this.field_d);
          SoftwareRasterizer.fillRectangle(1 + var12, 1 + var13Lifetime1, var9 + var5_int - 2, var6 + var10 - 2, this.field_j);
          this.field_b.drawParagraph(param1, var12 + this.field_f, var13Lifetime1 + this.field_o, var9, var10, this.field_a, -1, 0, 0, var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_30_0 = var5;
          StringBuilder stackIn_30_1 = new StringBuilder().append("sa.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void initializeWidgetTheme(BitmapFont param0, int param1) {
        int var15 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          DefaultTextWidgetRenderer var17 = new DefaultTextWidgetRenderer(param0, 2, 2, 2236962, 1, 1, 1, 2 + (param0.maxDescent + param0.maxAscent));
          var17.field_m = 16777215;
          this.field_k = (WidgetRenderer) ((Object) var17);
          LayeredWidgetStyle var4 = new LayeredWidgetStyle();
          var17.copyStyleTo(var4, 27529);
          this.field_a = 15658734;
          this.field_e = 3;
          this.field_f = 3;
          this.field_d = 15658734;
          this.field_o = 3;
          this.field_b = param0;
          var4.field_d = 15658734;
          var4.field_j = 11711154;
          this.field_l = 3;
          this.field_i = -1;
          this.field_j = 5592405;
          var4.replaceAppearanceLayer(-115, 0).setTextColor(15658734, param1 ^ -3).setFrameSprites(SpriteState.buildThinPartialFrame(-125, 7829367, 10066329, 8947848), false);
          var4.replaceAppearanceLayer(-78, 1).setFrameSprites(SpriteState.buildThinPartialFrame(param1 ^ 1, 13421772, 10066329, 11184810), false);
          var4.replaceAppearanceLayer(-42, 3).setFrameSprites(SpriteState.buildThinPartialFrame(-106, 10066329, 7829367, 8947848), false).setHorizontalContentOffset(1, (byte) 81).setVerticalContentOffset(1, (byte) -125);
          Sprite[] var5 = new Sprite[9];
          ArgbSprite var16 = new ArgbSprite(32, 32);
          ArgbSprite var18 = var16;
          for (int var7_int = 0; var7_int < var18.pixels.length; var7_int++) {
            var16.pixels[var7_int] = 1077952576;
          }
          var5[4] = (Sprite) ((Object) var18);
          var4.replaceAppearanceLayer(param1 ^ -63, 4).setDrawBaseLayerFirst((byte) -50, true).setFrameSprites(var5, false);
          var4.replaceAppearanceLayer(-99, 5).setFrameSprites(LoginPanel.buildThinBeveledFrame(0, 65793, -29003, 0, 0), false).setDrawBaseLayerFirst((byte) -50, true).setTextColor(-1, param1 - 5);
          this.field_c = (WidgetRenderer) ((Object) var4);
          LayeredWidgetStyle var6 = new LayeredWidgetStyle(var4, true);
          var6.field_e = 0;
          LayeredWidgetStyle var7 = new LayeredWidgetStyle(var4, true);
          var7.field_e = 0;
          var7.setSharedFrameSprites(-117, GameKeyHandler.createCenterOnlyFrameSprites(8947848, false));
          var7.replaceAppearanceLayer(-105, 1).setFrameSprites(GameKeyHandler.createCenterOnlyFrameSprites(11184810, false), false).setTextColor(2236962, -2);
          this.field_g = (WidgetRenderer) ((Object) new ToggleBoxPainter(param0, 2, 2, 16777215, -1, 5, 5, 15, 15, 4473924));
          RadialSelectorPainter discarded$0 = new RadialSelectorPainter(param0, 2, 2, 16777215, -1, 16777215, 16729156, 4473924);
          TickScalePainter discarded$1 = new TickScalePainter(param0, 16777215, -1, 125269879, 4473924, param1, 268435455);
          LayeredWidgetStyle var8 = new LayeredWidgetStyle();
          var17.copyStyleTo(var8, 27529);
          var8.replaceAppearanceLayer(param1 - 58, 0).setFrameSprites(SpriteState.buildThinPartialFrame(-80, 10066329, 7829367, 15658734), false).setTextColor(1118481, -2).setTextShadowColor(-1, (byte) -79);
          var8.replaceAppearanceLayer(-63, 4).setDrawBaseLayerFirst((byte) -50, true).setFrameSprites(var5, false);
          this.field_n = (WidgetRenderer) ((Object) var8);
          Sprite[] var9 = new Sprite[9];
          var9[4] = new Sprite(2, 1);
          Sprite[] var10 = new Sprite[9];
          var10[4] = new Sprite(1, 2);
          Sprite dupTemp$2 = var9[4];
          dupTemp$2.pixels = new int[]{6710886, 7829367};
          var10[4].pixels = new int[]{6710886, 7829367};
          LayeredWidgetStyle var11 = new LayeredWidgetStyle();
          LayeredWidgetStyle var12 = new LayeredWidgetStyle();
          var11.setLayerFrameSprites(0, 0, var9);
          var12.setLayerFrameSprites(0, 0, var10);
          Sprite var13 = new Sprite(7, 4);
          var13.pixels = new int[]{8947848, 8947848, 8947848, 13421772, 8947848, 8947848, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772};
          LayeredWidgetStyle var14 = new LayeredWidgetStyle(var4, true);
          var14.setSharedLayerSprite((byte) -90, var13.copy());
          var13.rotateClockwise();
          LayeredWidgetStyle var14Lifetime1 = new LayeredWidgetStyle(var4, true);
          var14Lifetime1.setSharedLayerSprite((byte) -90, var13.copy());
          var13.rotateClockwise();
          LayeredWidgetStyle var14Lifetime2 = new LayeredWidgetStyle(var4, true);
          var14Lifetime2.setSharedLayerSprite((byte) -90, var13.copy());
          var13.rotateClockwise();
          LayeredWidgetStyle var19 = new LayeredWidgetStyle(var4, true);
          var19.setSharedLayerSprite((byte) -90, var13);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "sa.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void drawTooltip(int param0, String param1, int param2, int param3) {
        String stackIn_9_2 = null;
        try {
          if (!this.field_m) {
            this.drawSingleLineTooltip(param1, param0 ^ -10076557, param2, param3);
          } else {
            this.drawWrappedTooltip(param3, param1, param2, 27201);
          }
          if (param0 != 10066329) {
            this.drawWidgetLine(1, -66, 80, 107, 71, -12);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_8_0 = var5;
          StringBuilder stackIn_8_1 = new StringBuilder().append("sa.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static boolean isFirstReflectionCheckReady(boolean param0) {
        int var3 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          ReflectionCheckRequest var4 = (ReflectionCheckRequest) (ReflectionCheckQueueAndPalette.field_c.first(268435455));
          ReflectionCheckRequest var1 = var4;
          if (var1 == null) {
            return false;
          }
          if (!param0) {
            field_h = (int[]) null;
          }
          for (int var2 = 0; var1.field_g > var2; var2++) {
            if (null != var4.field_f[var2] &&
              var4.field_f[var2].status == 0) {
              return false;
            }
            if (null != var4.field_h[var2] &&
              var4.field_h[var2].status == 0) {
              return false;
            }
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var1_ref = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var1_ref), "sa.I(" + param0 + ')');
        }
    }

    final static String getLoginPassword(int param0) {
        if (param0 != -25752) {
          field_h = (int[]) null;
        }
        if (AccountCreationResultPanel.field_fb == FullscreenUnavailableAndAccountState.field_k) {
          return AccountInputAndTooltipState.field_b;
        }
        return ImageProducerRasterBuffer.field_i;
    }

    public ClientWidgetTheme() {
        this.field_m = true;
    }

    static {
    }
}
