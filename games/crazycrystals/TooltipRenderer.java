/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TooltipRenderer {
    static String field_k;
    static String field_o;
    WidgetRenderer field_n;
    WidgetRenderer field_e;
    int field_c;
    WidgetRenderer field_p;
    private boolean field_a;
    WidgetRenderer field_i;
    BitmapFont field_m;
    int field_d;
    int field_h;
    WidgetRenderer field_q;
    int field_l;
    int field_j;
    private int field_b;
    int field_f;
    int field_g;

    private final void drawSingleLineTooltip(int param0, int param1, String param2, int param3) {
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        try {
          var5_int = this.field_m.stringWidth(param2);
          var6 = this.field_m.field_A + this.field_m.field_u;
          var7 = param0;
          if (6 + var7 + var5_int > SoftwareRasterizer.field_l) {
            var7 = -6 + (SoftwareRasterizer.field_l - var5_int);
          }
          var8 = param1 + (-this.field_m.field_A + 32);
          if (6 + (var8 + var6) > SoftwareRasterizer.field_d) {
            var8 = -6 + (SoftwareRasterizer.field_d - var6);
          }
          if (param3 >= -82) {
            this.field_a = false;
          }
          SoftwareRasterizer.drawRectangleOutline(var7, var8, 6 + var5_int, 6 + var6, this.field_b);
          SoftwareRasterizer.fillRectangle(var7 + 1, var8 + 1, var5_int + 4, 4 + var6, this.field_h);
          this.field_m.drawString(param2, var7 + 3, this.field_m.field_A + 3 + var8, this.field_b, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("nd.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(')').toString());
        }
    }

    final void initializeTooltipAndWidgetStyles(BitmapFont param0, boolean param1) {
        DefaultTextWidgetRenderer var17 = null;
        StyledWidgetRenderer var4 = null;
        RgbSprite[] var5 = null;
        ArgbSprite var16 = null;
        ArgbSprite var18 = null;
        int var7_int = 0;
        StyledWidgetRenderer var6 = null;
        StyledWidgetRenderer var7 = null;
        RadialSelectorRenderer discarded$0 = null;
        MarkedValueWidgetRenderer discarded$1 = null;
        StyledWidgetRenderer var8 = null;
        RgbSprite[] var9 = null;
        RgbSprite[] var10 = null;
        RgbSprite dupTemp$2 = null;
        StyledWidgetRenderer var11 = null;
        StyledWidgetRenderer var12 = null;
        RgbSprite var13 = null;
        StyledWidgetRenderer var14 = null;
        StyledWidgetRenderer var19 = null;
        int var15 = CrazyCrystals.field_B;
        StyledWidgetRenderer var14Lifetime1;
        StyledWidgetRenderer var14Lifetime2;
        try {
          var17 = new DefaultTextWidgetRenderer(param0, 2, 2, 2236962, 1, 1, 1, 2 + (param0.field_o + param0.field_u));
          var17.field_c = 16777215;
          this.field_n = (WidgetRenderer) ((Object) var17);
          var4 = new StyledWidgetRenderer();
          var17.copyStyleTo((byte) 119, var4);
          this.field_m = param0;
          this.field_b = 15658734;
          this.field_l = 3;
          this.field_g = 3;
          this.field_j = 3;
          var4.field_b = 11711154;
          this.field_d = 3;
          this.field_h = 5592405;
          this.field_f = -1;
          var4.field_e = 15658734;
          this.field_c = 15658734;
          var4.createStateStyle((byte) -127, 0).setTextColor(15658734, -46).setFrameSprites(60, NanoFrameTimer.createSolidPanelFrame(10066329, 7829367, 8947848, (byte) 127));
          var4.createStateStyle((byte) 61, 1).setFrameSprites(33, NanoFrameTimer.createSolidPanelFrame(10066329, 13421772, 11184810, (byte) 127));
          var4.createStateStyle((byte) -13, 3).setFrameSprites(24, NanoFrameTimer.createSolidPanelFrame(7829367, 10066329, 8947848, (byte) 127)).setHorizontalContentOffset(-123, 1).setVerticalContentOffset(-64, 1);
          var5 = new RgbSprite[9];
          var16 = new ArgbSprite(32, 32);
          var18 = var16;
          for (var7_int = 0; var7_int < var18.field_w.length; var7_int++) {
            var16.field_w[var7_int] = 1077952576;
          }
          var5[4] = (RgbSprite) ((Object) var18);
          var4.createStateStyle((byte) -124, 4).setResetBeforeApplying(false, true).setFrameSprites(46, var5);
          var4.createStateStyle((byte) 43, 5).setFrameSprites(31, AgeValidator.createShadedFrameStyle(0, 0, (byte) -70, 65793, 0)).setResetBeforeApplying(param1, true).setTextColor(-1, -98);
          this.field_p = (WidgetRenderer) ((Object) var4);
          var6 = new StyledWidgetRenderer(var4, true);
          var6.field_i = 0;
          var7 = new StyledWidgetRenderer(var4, true);
          var7.field_i = 0;
          var7.setFrameSpritesForStates(Spider.createSolidPanelFrame(127, 8947848), 0);
          var7.createStateStyle((byte) 101, 1).setFrameSprites(44, Spider.createSolidPanelFrame(-90, 11184810)).setTextColor(2236962, -48);
          this.field_i = (WidgetRenderer) ((Object) new CheckboxRenderer(param0, 2, 2, 16777215, -1, 5, 5, 15, 15, 4473924));
          discarded$0 = new RadialSelectorRenderer(param0, 2, 2, 16777215, -1, 16777215, 16729156, 4473924);
          discarded$1 = new MarkedValueWidgetRenderer(param0, 16777215, -1, 125269879, 4473924, 3, 268435455);
          var8 = new StyledWidgetRenderer();
          var17.copyStyleTo((byte) 119, var8);
          var8.createStateStyle((byte) 8, 0).setFrameSprites(105, NanoFrameTimer.createSolidPanelFrame(7829367, 10066329, 15658734, (byte) 127)).setTextColor(1118481, -51).setTextShadowColor(-1, 0);
          var8.createStateStyle((byte) -3, 4).setResetBeforeApplying(false, true).setFrameSprites(69, var5);
          this.field_q = (WidgetRenderer) ((Object) var8);
          var9 = new RgbSprite[9];
          var10 = new RgbSprite[9];
          var9[4] = new RgbSprite(2, 1);
          var10[4] = new RgbSprite(1, 2);
          dupTemp$2 = var9[4];
          dupTemp$2.field_w = new int[]{6710886, 7829367};
          var10[4].field_w = new int[]{6710886, 7829367};
          var11 = new StyledWidgetRenderer();
          var12 = new StyledWidgetRenderer();
          var11.setStateFrameSprites(0, 0, var9);
          var12.setStateFrameSprites(0, 0, var10);
          var13 = new RgbSprite(7, 4);
          var13.field_w = new int[]{8947848, 8947848, 8947848, 13421772, 8947848, 8947848, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772};
          var14 = new StyledWidgetRenderer(var4, true);
          var14.setContentSpriteForStates(var13.copy(), -13869);
          var13.rotateClockwise();
          var14Lifetime1 = new StyledWidgetRenderer(var4, true);
          var14Lifetime1.setContentSpriteForStates(var13.copy(), -13869);
          var13.rotateClockwise();
          var14Lifetime2 = new StyledWidgetRenderer(var4, true);
          var14Lifetime2.setContentSpriteForStates(var13.copy(), -13869);
          var13.rotateClockwise();
          var19 = new StyledWidgetRenderer(var4, true);
          var19.setContentSpriteForStates(var13, -13869);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "nd.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void drawLine(int param0, boolean param1, int param2, int param3, int param4, int param5) {
        SoftwareRasterizer.drawLine(param3, param0, param4, param5, param2);
        if (param1) {
          this.field_j = -43;
        }
    }

    final void drawTooltip(String param0, int param1, int param2, int param3) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (param1 != 3370) {
            return;
          }
          if (this.field_a) {
            this.drawWrappedTooltip(param0, param2, -32, param3);
          } else {
            this.drawSingleLineTooltip(param2, param3, param0, -105);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("nd.G(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final void drawWrappedTooltip(String param0, int param1, int param2, int param3) {
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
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
        var15 = CrazyCrystals.field_B;
        try {
          var5_int = this.field_g + this.field_l;
          var6 = this.field_d + this.field_j;
          var7 = this.field_f;
          if (var7 == -1) {
            var7 = this.field_m.field_o + this.field_m.field_u;
          }
          var8 = SoftwareRasterizer.field_l >> 2;
          var9 = this.field_m.stringWidth(param0);
          var10 = this.field_m.field_o + this.field_m.field_u;
          var11 = 1;
          if (var8 < var9 ||
            param0.indexOf("<br>") != -1) {
            if (TextMenuLabel.field_h == null) {
              TextMenuLabel.field_h = new String[16];
            }
            if (var8 >= var9) {
              var12 = var8;
            } else {
              var13 = var9 / var8;
              var12 = (var13 + var9 % var8 - 1) / var13 * 2 + var8;
            }
            var11Lifetime1 = this.field_m.wrapText(param0, new int[]{var12}, TextMenuLabel.field_h);
            var9 = 0;
            var10 = var10 + var7 * (var11Lifetime1 - 1);
            for (var13Lifetime2 = 0; var11Lifetime1 > var13Lifetime2; var13Lifetime2++) {
              var14 = this.field_m.stringWidth(TextMenuLabel.field_h[var13Lifetime2]);
              if (var14 > var9) {
                var9 = var14;
              }
            }
          }
          var12 = param1;
          if (var9 + var12 + var5_int > SoftwareRasterizer.field_l) {
            var12 = SoftwareRasterizer.field_l - var9 - var5_int;
          }
          var13Lifetime1 = -this.field_m.field_A + param3 - param2;
          if (SoftwareRasterizer.field_d < var6 + (var10 + var13Lifetime1)) {
            var13Lifetime1 = param3 - (var10 + var6);
          }
          SoftwareRasterizer.drawRectangleOutline(var12, var13Lifetime1, var9 + var5_int, var6 + var10, this.field_c);
          SoftwareRasterizer.fillRectangle(1 + var12, 1 + var13Lifetime1, var5_int + var9 - 2, -2 + (var6 + var10), this.field_h);
          this.field_m.drawParagraph(param0, var12 + this.field_l, this.field_d + var13Lifetime1, var9, var10, this.field_b, -1, 0, 0, var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_27_0 = var5;
          stackIn_27_1 = new StringBuilder().append("nd.F(");
          if (param0 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_o = null;
        if (param0 < 1) {
          TooltipRenderer.clearStaticReferences(-15);
        }
        field_k = null;
    }

    final void fillAlphaRectangle(int param0, int param1, int param2, int param3, int param4, int param5, byte param6) {
        SoftwareRasterizer.fillRectangleAlpha(param0, param2, param5, param1, param3, param4);
        if (param6 != 11) {
          this.field_q = (WidgetRenderer) null;
        }
    }

    public TooltipRenderer() {
        this.field_a = true;
    }

    static {
        field_o = null;
        field_k = "End Game";
    }
}
