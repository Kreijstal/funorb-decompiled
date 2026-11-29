/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WidgetThemeAndTooltipStyle {
    static boolean field_i;
    BitmapFont field_p;
    static long field_g;
    int field_n;
    private int field_o;
    WidgetRenderer field_b;
    int field_d;
    int field_l;
    private boolean field_q;
    int field_h;
    int field_e;
    int field_c;
    WidgetRenderer field_a;
    WidgetRenderer field_f;
    WidgetRenderer field_j;
    int field_k;
    WidgetRenderer field_m;

    final void initializeDefaultWidgetTheme(BitmapFont param0, int param1) {
        DefaultTextWidgetRenderer var18 = null;
        StatefulSpriteWidgetStyle var4 = null;
        RgbSprite[] var5 = null;
        ArgbSprite var17 = null;
        ArgbSprite var19 = null;
        int var7_int = 0;
        StatefulSpriteWidgetStyle var6 = null;
        StatefulSpriteWidgetStyle var7 = null;
        DialWidgetPainter discarded$0 = null;
        SliderWidgetPainter discarded$1 = null;
        StatefulSpriteWidgetStyle var8 = null;
        RgbSprite[] var9 = null;
        RgbSprite[] var10 = null;
        RgbSprite dupTemp$2 = null;
        StatefulSpriteWidgetStyle var12 = null;
        StatefulSpriteWidgetStyle var13 = null;
        RgbSprite var14 = null;
        StatefulSpriteWidgetStyle var15 = null;
        StatefulSpriteWidgetStyle var20 = null;
        int var16 = Lexicominos.field_L ? 1 : 0;
        StatefulSpriteWidgetStyle var15Lifetime1;
        StatefulSpriteWidgetStyle var15Lifetime2;
        try {
          var18 = new DefaultTextWidgetRenderer(param0, 2, 2, 2236962, 1, 1, 1, 2 + (param0.field_G + param0.field_E));
          this.field_m = (WidgetRenderer) ((Object) var18);
          var18.field_e = 16777215;
          var4 = new StatefulSpriteWidgetStyle();
          var18.copyStyleTo(var4, false);
          this.field_h = 5592405;
          this.field_n = 3;
          var4.field_l = 11711154;
          this.field_c = 15658734;
          this.field_p = param0;
          this.field_l = -1;
          var4.field_c = 15658734;
          this.field_o = 15658734;
          this.field_d = 3;
          this.field_e = 3;
          this.field_k = 3;
          var4.createStateStyle(false, 0).setTextColor(15658734, (byte) -81).setFrameSprites((byte) -114, StrongCacheEntry.buildWidgetFrameSprites(10066329, 8947848, false, 7829367));
          var4.createStateStyle(false, 1).setFrameSprites((byte) -123, StrongCacheEntry.buildWidgetFrameSprites(10066329, 11184810, false, 13421772));
          var4.createStateStyle(false, 3).setFrameSprites((byte) -126, StrongCacheEntry.buildWidgetFrameSprites(7829367, 8947848, false, 10066329)).setHorizontalContentOffset(1, -94).setVerticalContentOffset((byte) 68, 1);
          var5 = new RgbSprite[9];
          var17 = new ArgbSprite(32, 32);
          var19 = var17;
          for (var7_int = 0; var19.field_y.length > var7_int; var7_int++) {
            var17.field_y[var7_int] = 1077952576;
          }
          var5[4] = (RgbSprite) ((Object) var19);
          var4.createStateStyle(false, 4).setFlushPreviousLayer(true, 124).setFrameSprites((byte) -105, var5);
          var4.createStateStyle(false, 5).setFrameSprites((byte) -105, DelayedGamePacket.buildThinBorderFrameSprites(0, 65793, 0, 0, 84)).setFlushPreviousLayer(true, 116).setTextColor(-1, (byte) -116);
          this.field_f = (WidgetRenderer) ((Object) var4);
          var6 = new StatefulSpriteWidgetStyle(var4, true);
          var6.field_p = 0;
          var7 = new StatefulSpriteWidgetStyle(var4, true);
          var7.field_p = 0;
          var7.setFrameSpritesForAllStates(ConfirmedEmailAvailabilityValidator.createSingleTileFrame(8947848, 4), (byte) -112);
          var7.createStateStyle(false, 1).setFrameSprites((byte) -119, ConfirmedEmailAvailabilityValidator.createSingleTileFrame(11184810, 4)).setTextColor(2236962, (byte) -86);
          this.field_b = (WidgetRenderer) ((Object) new CheckboxLabelPainter(param0, 2, 2, 16777215, -1, 5, 5, 15, 15, 4473924));
          discarded$0 = new DialWidgetPainter(param0, 2, 2, 16777215, -1, 16777215, 16729156, 4473924);
          discarded$1 = new SliderWidgetPainter(param0, 16777215, -1, 125269879, 4473924, 3, 268435455);
          var8 = new StatefulSpriteWidgetStyle();
          var18.copyStyleTo(var8, false);
          var8.createStateStyle(false, 0).setFrameSprites((byte) -114, StrongCacheEntry.buildWidgetFrameSprites(7829367, 15658734, false, 10066329)).setTextColor(1118481, (byte) -127).setTextShadowColor((byte) 101, -1);
          var8.createStateStyle(false, 4).setFlushPreviousLayer(true, 115).setFrameSprites((byte) -115, var5);
          this.field_a = (WidgetRenderer) ((Object) var8);
          int var11 = 103 % ((param1 - 10) / 32);
          var9 = new RgbSprite[9];
          var10 = new RgbSprite[9];
          var9[4] = new RgbSprite(2, 1);
          var10[4] = new RgbSprite(1, 2);
          dupTemp$2 = var9[4];
          dupTemp$2.field_y = new int[]{6710886, 7829367};
          var10[4].field_y = new int[]{6710886, 7829367};
          var12 = new StatefulSpriteWidgetStyle();
          var13 = new StatefulSpriteWidgetStyle();
          var12.setFrameSpritesForState(var9, false, 0);
          var13.setFrameSpritesForState(var10, false, 0);
          var14 = new RgbSprite(7, 4);
          var14.field_y = new int[]{8947848, 8947848, 8947848, 13421772, 8947848, 8947848, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772};
          var15 = new StatefulSpriteWidgetStyle(var4, true);
          var15.setBackgroundSpriteForAllStates(-10, var14.copy());
          var14.rotateClockwise();
          var15Lifetime1 = new StatefulSpriteWidgetStyle(var4, true);
          var15Lifetime1.setBackgroundSpriteForAllStates(30, var14.copy());
          var14.rotateClockwise();
          var15Lifetime2 = new StatefulSpriteWidgetStyle(var4, true);
          var15Lifetime2.setBackgroundSpriteForAllStates(-118, var14.copy());
          var14.rotateClockwise();
          var20 = new StatefulSpriteWidgetStyle(var4, true);
          var20.setBackgroundSpriteForAllStates(-102, var14);
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "fh.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void drawTranslucentWidgetRectangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        SoftwareRasterizer.fillRectangleAlpha(param4, param2, param1, param3, param6, param0);
        if (param5 != 5092) {
          this.drawTranslucentWidgetRectangle(73, -8, 37, -27, 112, 75, -68);
        }
    }

    private final void drawWrappedTooltip(byte param0, int param1, int param2, String param3) {
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var11Lifetime1;
        int var13Lifetime1;
        int var13Lifetime2;
        var15 = Lexicominos.field_L ? 1 : 0;
        try {
          var5_int = this.field_d + this.field_e;
          var6 = this.field_k + this.field_n;
          var7 = this.field_l;
          if (var7 == -1) {
            var7 = this.field_p.field_G + this.field_p.field_E;
          }
          var8 = SoftwareRasterizer.field_f >> 2;
          var9 = this.field_p.stringWidth(param3);
          var10 = this.field_p.field_E + this.field_p.field_G;
          var11 = 1;
          if (var8 < var9 ||
            param3.indexOf("<br>") != -1) {
            if (var9 > var8) {
              var13 = var9 / var8;
              var12 = (-1 + var9 % var8 + var13) / var13 * 2 + var8;
            } else {
              var12 = var8;
            }
            if (OrbCoinArtwork.field_f == null) {
              OrbCoinArtwork.field_f = new String[16];
            }
            var11Lifetime1 = this.field_p.wrapText(param3, new int[]{var12}, OrbCoinArtwork.field_f);
            var10 = var10 + var7 * (-1 + var11Lifetime1);
            var9 = 0;
            for (var13Lifetime2 = 0; var13Lifetime2 < var11Lifetime1; var13Lifetime2++) {
              var14 = this.field_p.stringWidth(OrbCoinArtwork.field_f[var13Lifetime2]);
              if (var14 > var9) {
                var9 = var14;
              }
            }
          }
          var12 = param1;
          if (SoftwareRasterizer.field_f < var5_int + var12 + var9) {
            var12 = -var5_int + SoftwareRasterizer.field_f - var9;
          }
          var13Lifetime1 = param2 + (-this.field_p.field_t + 32);
          if (SoftwareRasterizer.field_a < var10 + var13Lifetime1 + var6) {
            var13Lifetime1 = param2 - var10 - var6;
          }
          SoftwareRasterizer.drawRectangleOutline(var12, var13Lifetime1, var5_int + var9, var10 + var6, this.field_c);
          SoftwareRasterizer.fillRectangle(1 + var12, 1 + var13Lifetime1, var5_int + var9 - 2, var6 + (var10 - 2), this.field_h);
          if (param0 != -37) {
            this.field_e = 36;
          }
          this.field_p.drawParagraph(param3, var12 + this.field_d, var13Lifetime1 + this.field_k, var9, var10, this.field_o, -1, 0, 0, var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_28_0 = var5;
          stackIn_28_1 = new StringBuilder().append("fh.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(')').toString());
        }
    }

    final void drawWidgetLine(byte param0, int param1, int param2, int param3, int param4, int param5) {
        if (param0 != 10) {
          String var8 = (String) null;
          this.drawSingleLineTooltip(-18, 5, -60, (String) null);
        }
        SoftwareRasterizer.drawLine(param4, param5, param3, param1, param2);
    }

    private final void drawSingleLineTooltip(int param0, int param1, int param2, String param3) {
        int var5_int = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        String var9 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          var5_int = this.field_p.stringWidth(param3);
          var6 = this.field_p.field_G + this.field_p.field_t;
          var7 = param2;
          if (6 + var7 + var5_int > SoftwareRasterizer.field_f) {
            var7 = -var5_int + (SoftwareRasterizer.field_f - 6);
          }
          var8 = -this.field_p.field_t + param1 + 32;
          if (SoftwareRasterizer.field_a < 6 + (var8 + var6)) {
            var8 = -6 + (SoftwareRasterizer.field_a - var6);
          }
          SoftwareRasterizer.drawRectangleOutline(var7, var8, var5_int + 6, 6 + var6, this.field_o);
          SoftwareRasterizer.fillRectangle(1 + var7, var8 + 1, var5_int + 4, 4 + var6, this.field_h);
          this.field_p.drawString(param3, var7 + 3, this.field_p.field_t + var8 + 3, this.field_o, -1);
          if (param0 > -8) {
            var9 = (String) null;
            this.drawWrappedTooltip((byte) -8, 96, -90, (String) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("fh.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final void drawTooltip(int param0, int param1, String param2, int param3) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (param0 != 7829367) {
            this.field_b = (WidgetRenderer) null;
          }
          if (this.field_q) {
            this.drawWrappedTooltip((byte) -37, param3, param1, param2);
          } else {
            this.drawSingleLineTooltip(-41, param1, param3, param2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("fh.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    public WidgetThemeAndTooltipStyle() {
        this.field_q = true;
    }

    static {
    }
}
