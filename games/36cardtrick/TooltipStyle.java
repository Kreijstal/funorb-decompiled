/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TooltipStyle {
    int field_e;
    int field_f;
    WidgetRenderer field_i;
    int field_j;
    int field_c;
    WidgetRenderer field_n;
    int field_g;
    static IntrusiveDeque field_s;
    WidgetRenderer field_r;
    int field_d;
    private int field_k;
    static TooltipStyle field_a;
    WidgetRenderer field_h;
    int field_l;
    private boolean field_b;
    BitmapFont field_o;
    WidgetRenderer field_m;
    static java.awt.Color field_p;
    static DialogTransitionPhase field_q;

    private final void drawWrappedTooltip(int param0, String param1, int param2, byte param3) {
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
        int var16 = 0;
        int var11Lifetime1;
        int var14Lifetime1;
        int var14Lifetime2;
        var16 = Main.field_T;
        try {
          var5_int = this.field_j + this.field_l;
          var6 = this.field_e + this.field_f;
          var7 = this.field_c;
          if (-1 == var7) {
            var7 = this.field_o.field_x + this.field_o.field_s;
          }
          var8 = SoftwareRasterizer.field_l >> 2;
          var9 = this.field_o.stringWidth(param1);
          var10 = this.field_o.field_x + this.field_o.field_s;
          var12 = 53 % ((param3 - 76) / 36);
          var11 = 1;
          if (var9 > var8 ||
            param1.indexOf("<br>") != -1) {
            if (var9 > var8) {
              var14 = var9 / var8;
              var13 = (var9 % var8 + var14 - 1) / var14 * 2 + var8;
            } else {
              var13 = var8;
            }
            if (null == ClientExceptionFactory.field_d) {
              ClientExceptionFactory.field_d = new String[16];
            }
            var11Lifetime1 = this.field_o.wrapText(param1, new int[]{var13}, ClientExceptionFactory.field_d);
            var9 = 0;
            var10 = var10 + (var11Lifetime1 - 1) * var7;
            for (var14Lifetime2 = 0; var14Lifetime2 < var11Lifetime1; var14Lifetime2++) {
              var15 = this.field_o.stringWidth(ClientExceptionFactory.field_d[var14Lifetime2]);
              if (var15 > var9) {
                var9 = var15;
              }
            }
          }
          var13 = param2;
          if (var5_int + var13 + var9 > SoftwareRasterizer.field_l) {
            var13 = -var5_int - var9 + SoftwareRasterizer.field_l;
          }
          var14Lifetime1 = 32 + (param0 - this.field_o.field_q);
          if (var6 + (var10 + var14Lifetime1) > SoftwareRasterizer.field_g) {
            var14Lifetime1 = param0 - var10 - var6;
          }
          SoftwareRasterizer.drawRectangleOutline(var13, var14Lifetime1, var9 + var5_int, var10 + var6, this.field_g);
          SoftwareRasterizer.fillRectangle(1 + var13, var14Lifetime1 + 1, -2 + var5_int + var9, var10 + var6 - 2, this.field_d);
          this.field_o.drawParagraph(param1, this.field_l + var13, this.field_e + var14Lifetime1, var9, var10, this.field_k, -1, 0, 0, var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_28_0 = var5;
          stackIn_28_1 = new StringBuilder().append("aj.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void drawTooltipLine(int param0, int param1, int param2, int param3, int param4, int param5) {
        SoftwareRasterizer.drawLine(param2, param0, param1, param5, param3);
        if (param4 != 0) {
          BitmapFont var8 = (BitmapFont) null;
          this.initializeTooltipStyle(-29, (BitmapFont) null);
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 <= 43) {
          TooltipStyle.clearStaticReferences(42);
        }
        field_p = null;
        field_a = null;
        field_q = null;
        field_s = null;
    }

    final static ResourceArchive openStartupArchive(int param0, int param1) {
        if (param0 != 1) {
          TooltipStyle.openStartupArchive(38, 2);
        }
        return ArchiveFactoryAndRenderBuffers.createResourceArchive(true, false, 1, param1, (byte) -70, false);
    }

    private final void drawSingleLineTooltip(int param0, String param1, int param2, byte param3) {
        int var5_int = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        try {
          var5_int = this.field_o.stringWidth(param1);
          var6 = this.field_o.field_q + this.field_o.field_x;
          var7 = param2;
          if (!(SoftwareRasterizer.field_l >= var7 + var5_int + 6)) {
            var7 = SoftwareRasterizer.field_l - var5_int - 6;
          }
          var8 = param0 - this.field_o.field_q + 32;
          if (6 + (var6 + var8) > SoftwareRasterizer.field_g) {
            var8 = -6 + SoftwareRasterizer.field_g - var6;
          }
          int var9 = 32 / ((-25 - param3) / 44);
          SoftwareRasterizer.drawRectangleOutline(var7, var8, 6 + var5_int, var6 + 6, this.field_k);
          SoftwareRasterizer.fillRectangle(1 + var7, var8 + 1, var5_int + 4, var6 + 4, this.field_d);
          this.field_o.drawString(param1, 3 + var7, this.field_o.field_q + 3 + var8, this.field_k, -1);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "aj.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final void initializeTooltipStyle(int param0, BitmapFont param1) {
        DefaultTextWidgetRenderer var17 = null;
        LayeredWidgetRenderer var4 = null;
        RgbSprite[] var5 = null;
        ArgbSprite var16 = null;
        ArgbSprite var18 = null;
        int var7_int = 0;
        LayeredWidgetRenderer var6 = null;
        LayeredWidgetRenderer var7 = null;
        DialRenderer discarded$0 = null;
        MarkerSliderRenderer discarded$1 = null;
        LayeredWidgetRenderer var8 = null;
        RgbSprite[] var9 = null;
        RgbSprite[] var10 = null;
        RgbSprite dupTemp$2 = null;
        LayeredWidgetRenderer var11 = null;
        LayeredWidgetRenderer var12 = null;
        RgbSprite var13 = null;
        LayeredWidgetRenderer var14 = null;
        LayeredWidgetRenderer var19 = null;
        int var15 = Main.field_T;
        LayeredWidgetRenderer var14Lifetime1;
        LayeredWidgetRenderer var14Lifetime2;
        try {
          var17 = new DefaultTextWidgetRenderer(param1, 2, 2, 2236962, 1, 1, 1, param1.field_x + param1.field_s + 2);
          this.field_h = (WidgetRenderer) ((Object) var17);
          var17.field_h = 16777215;
          var4 = new LayeredWidgetRenderer();
          var17.copyStyleTo(var4, (byte) 113);
          this.field_e = 3;
          this.field_l = 3;
          this.field_k = 15658734;
          var4.field_l = 15658734;
          this.field_c = -1;
          this.field_g = 15658734;
          this.field_j = 3;
          this.field_d = 5592405;
          this.field_o = param1;
          this.field_f = 3;
          var4.field_o = 11711154;
          var4.createStyleAtIndex((byte) -1, 0).setTextColor(15658734, (byte) 52).setFrameSprites(LeaderboardModeAndSpriteResources.createBeveledFrameSprites(18457, 8947848, 10066329, 7829367), true);
          var4.createStyleAtIndex((byte) -1, 1).setFrameSprites(LeaderboardModeAndSpriteResources.createBeveledFrameSprites(18457, 11184810, 10066329, 13421772), true);
          var4.createStyleAtIndex((byte) -1, 3).setFrameSprites(LeaderboardModeAndSpriteResources.createBeveledFrameSprites(18457, 8947848, 7829367, 10066329), true).setHorizontalOffset(1, (byte) -51).setVerticalOffset(1, -99);
          var5 = new RgbSprite[9];
          var16 = new ArgbSprite(32, 32);
          var18 = var16;
          for (var7_int = 0; var18.field_r.length > var7_int; var7_int++) {
            var16.field_r[var7_int] = 1077952576;
          }
          var5[4] = (RgbSprite) ((Object) var18);
          var4.createStyleAtIndex((byte) -1, 4).setResolveInheritedStyleDefaults(true, (byte) -74).setFrameSprites(var5, true);
          var4.createStyleAtIndex((byte) -1, 5).setFrameSprites(MusicVolumeAndNamedTextResources.createColoredNineSliceFrame(0, 1, 0, 0, 65793), true).setResolveInheritedStyleDefaults(true, (byte) -104).setTextColor(-1, (byte) 73);
          this.field_i = (WidgetRenderer) ((Object) var4);
          var6 = new LayeredWidgetRenderer(var4, true);
          var6.field_i = 0;
          var7 = new LayeredWidgetRenderer(var4, true);
          var7.field_i = 0;
          var7.setBackgroundSlicesForAllStyles(AccountUiSupport.createSolidCenterNineSlice(102, 8947848), -120);
          var7.createStyleAtIndex((byte) -1, 1).setFrameSprites(AccountUiSupport.createSolidCenterNineSlice(param0 + 48, 11184810), true).setTextColor(2236962, (byte) 48);
          this.field_m = (WidgetRenderer) ((Object) new CheckboxRenderer(param1, 2, 2, 16777215, -1, 5, 5, 15, 15, 4473924));
          discarded$0 = new DialRenderer(param1, 2, 2, 16777215, -1, 16777215, 16729156, 4473924);
          discarded$1 = new MarkerSliderRenderer(param1, 16777215, param0, 125269879, 4473924, 3, 268435455);
          var8 = new LayeredWidgetRenderer();
          var17.copyStyleTo(var8, (byte) -101);
          var8.createStyleAtIndex((byte) -1, 0).setFrameSprites(LeaderboardModeAndSpriteResources.createBeveledFrameSprites(18457, 15658734, 7829367, 10066329), true).setTextColor(1118481, (byte) 68).setTextShadowColor(-1, (byte) -118);
          var8.createStyleAtIndex((byte) -1, 4).setResolveInheritedStyleDefaults(true, (byte) -93).setFrameSprites(var5, true);
          this.field_r = (WidgetRenderer) ((Object) var8);
          var9 = new RgbSprite[9];
          var9[4] = new RgbSprite(2, 1);
          var10 = new RgbSprite[9];
          var10[4] = new RgbSprite(1, 2);
          dupTemp$2 = var9[4];
          dupTemp$2.field_r = new int[]{6710886, 7829367};
          var10[4].field_r = new int[]{6710886, 7829367};
          var11 = new LayeredWidgetRenderer();
          var12 = new LayeredWidgetRenderer();
          var11.setStyleBackgroundSlices(true, 0, var9);
          var12.setStyleBackgroundSlices(true, 0, var10);
          var13 = new RgbSprite(7, 4);
          var13.field_r = new int[]{8947848, 8947848, 8947848, 13421772, 8947848, 8947848, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772};
          var14 = new LayeredWidgetRenderer(var4, true);
          var14.setOverlaySpriteForAllStyles(var13.copy(), (byte) -78);
          var13.rotateClockwise();
          var14Lifetime1 = new LayeredWidgetRenderer(var4, true);
          var14Lifetime1.setOverlaySpriteForAllStyles(var13.copy(), (byte) -103);
          var13.rotateClockwise();
          var14Lifetime2 = new LayeredWidgetRenderer(var4, true);
          var14Lifetime2.setOverlaySpriteForAllStyles(var13.copy(), (byte) -53);
          var13.rotateClockwise();
          var19 = new LayeredWidgetRenderer(var4, true);
          var19.setOverlaySpriteForAllStyles(var13, (byte) 109);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "aj.H(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void drawTooltipBackgroundAlpha(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        SoftwareRasterizer.fillRectangleAlpha(param2, param3, param5, param4, param0, param6);
        if (param1 != 10066329) {
          this.field_g = -24;
        }
    }

    final static String formatIncomingPacketDiagnostics(byte param0) {
        int var2 = 0;
        String var1;
        int var3;
        int var4;
        int var5;
        String var6;
        String var7;
        String var8;
        var5 = Main.field_T;
        if (param0 != 92) {
          return (String) null;
        }
        var6 = "(" + LoginStatusAndMusicResources.field_d + " " + SectorCacheStore.field_f + " " + IncomingMessageAndDiscardPrompts.field_a + ") " + WeightedCacheEntry.field_l;
        var1 = var6;
        if (IncomingPacketState.field_a > 0) {
          var1 = var6 + ":";
          for (var2 = 0; IncomingPacketState.field_a > var2; var2++) {
            var7 = var1 + ' ';
            var3 = 255 & EmailFormatValidator.field_j.payload[var2];
            var4 = var3 >> 4;
            if (var4 < 10) {
              var4 += 48;
            } else {
              var4 += 55;
            }
            var3 = var3 & 15;
            if (var3 >= 10) {
              var3 += 55;
            } else {
              var3 += 48;
            }
            var8 = var7 + (char)var4;
            var1 = var8 + (char)var3;
          }
        }
        return var1;
    }

    public TooltipStyle() {
        this.field_b = true;
    }

    final void drawTooltip(int param0, byte param1, String param2, int param3) {
        BitmapFont var6 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (param1 != -53) {
            var6 = (BitmapFont) null;
            this.initializeTooltipStyle(-126, (BitmapFont) null);
          }
          if (this.field_b) {
            this.drawWrappedTooltip(param3, param2, param0, (byte) 115);
          } else {
            this.drawSingleLineTooltip(param3, param2, param0, (byte) -115);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("aj.G(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_s = new IntrusiveDeque();
        field_p = new java.awt.Color(10040319);
        field_q = new DialogTransitionPhase();
    }
}
