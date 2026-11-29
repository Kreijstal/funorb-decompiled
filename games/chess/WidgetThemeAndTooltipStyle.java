/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WidgetThemeAndTooltipStyle {
    int field_n;
    WidgetRenderer field_k;
    static RgbSprite field_u;
    int field_l;
    int field_m;
    WidgetRenderer field_f;
    int field_j;
    WidgetRenderer field_c;
    static boolean field_p;
    static IntrusiveDeque field_e;
    int field_q;
    int field_v;
    private boolean field_g;
    private int field_w;
    BitmapFont field_h;
    WidgetRenderer field_a;
    WidgetRenderer field_o;
    int field_s;
    static GameConnectionStage field_d;
    static RgbSprite[] field_r;
    static String field_i;
    static String field_b;
    static int field_t;

    final void fillRectangleWithOpacity(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        int var8 = -87 % ((73 - param0) / 50);
        SoftwareRasterizer.fillRectangleAlpha(param3, param1, param4, param5, param2, param6);
    }

    final void drawStyleLine(int param0, int param1, int param2, int param3, int param4, boolean param5) {
        if (param5) {
          field_r = (RgbSprite[]) null;
        }
        SoftwareRasterizer.drawLine(param0, param3, param2, param4, param1);
    }

    final void initializeWidgetThemeStyles(BitmapFont param0, int param1) {
        DefaultTextWidgetRenderer var17 = null;
        StatefulWidgetRenderer var4 = null;
        RgbSprite[] var5 = null;
        ArgbSprite var16 = null;
        ArgbSprite var18 = null;
        int var7_int = 0;
        StatefulWidgetRenderer var6 = null;
        StatefulWidgetRenderer var7 = null;
        FramedTextWidgetRenderer discarded$0 = null;
        MarkerSliderRenderer discarded$1 = null;
        StatefulWidgetRenderer var8 = null;
        RgbSprite[] var9 = null;
        RgbSprite[] var10 = null;
        RgbSprite dupTemp$2 = null;
        StatefulWidgetRenderer var11 = null;
        StatefulWidgetRenderer var12 = null;
        RgbSprite var13 = null;
        StatefulWidgetRenderer var14 = null;
        StatefulWidgetRenderer var19 = null;
        int var15 = Chess.field_G;
        StatefulWidgetRenderer var14Lifetime1;
        StatefulWidgetRenderer var14Lifetime2;
        try {
          var17 = new DefaultTextWidgetRenderer(param0, 2, 2, 2236962, 1, 1, 1, 2 + (param0.field_C + param0.field_t));
          this.field_f = (WidgetRenderer) ((Object) var17);
          var17.field_g = 16777215;
          var4 = new StatefulWidgetRenderer();
          var17.copyStyleTo(var4, param1 ^ -7828332);
          var4.field_p = 11711154;
          this.field_j = 15658734;
          this.field_s = -1;
          this.field_h = param0;
          this.field_m = 5592405;
          this.field_w = 15658734;
          this.field_v = 3;
          this.field_q = 3;
          this.field_l = 3;
          var4.field_i = 15658734;
          this.field_n = 3;
          var4.createStateAppearance(117, 0).setTextColor(15658734, false).setFrameSprites((byte) 125, PasswordFieldRenderer.createBorderedFrameSprites(8947848, 1, 7829367, 10066329));
          var4.createStateAppearance(param1 - 7829289, 1).setFrameSprites((byte) 108, PasswordFieldRenderer.createBorderedFrameSprites(11184810, param1 ^ 7829366, 13421772, 10066329));
          var4.createStateAppearance(113, 3).setFrameSprites((byte) 126, PasswordFieldRenderer.createBorderedFrameSprites(8947848, 1, 10066329, param1)).setHorizontalContentOffset(1, param1 ^ 7806832).setVerticalContentOffset((byte) -128, 1);
          var5 = new RgbSprite[9];
          var16 = new ArgbSprite(32, 32);
          var18 = var16;
          for (var7_int = 0; var7_int < var18.field_x.length; var7_int++) {
            var16.field_x[var7_int] = 1077952576;
          }
          var5[4] = (RgbSprite) ((Object) var18);
          var4.createStateAppearance(param1 - 7829249, 4).setBaseAppearancePassEnabled((byte) -84, true).setFrameSprites((byte) 108, var5);
          var4.createStateAppearance(87, 5).setFrameSprites((byte) 115, FrameAndChatAssets.createColoredNineSliceFrame(65793, false, 0, 0, 0)).setBaseAppearancePassEnabled((byte) -107, true).setTextColor(-1, false);
          this.field_a = (WidgetRenderer) ((Object) var4);
          var6 = new StatefulWidgetRenderer(var4, true);
          var6.field_l = 0;
          var7 = new StatefulWidgetRenderer(var4, true);
          var7.field_l = 0;
          var7.setFrameSpritesForAllStates((byte) -6, MidiNoteMask.createCenterFillFrame(-31056, 8947848));
          var7.createStateAppearance(81, 1).setFrameSprites((byte) 86, MidiNoteMask.createCenterFillFrame(-31056, 11184810)).setTextColor(2236962, false);
          this.field_k = (WidgetRenderer) ((Object) new CheckboxWidgetRenderer(param0, 2, 2, 16777215, -1, 5, 5, 15, 15, 4473924));
          discarded$0 = new FramedTextWidgetRenderer(param0, 2, 2, 16777215, -1, 16777215, 16729156, 4473924);
          discarded$1 = new MarkerSliderRenderer(param0, 16777215, -1, 125269879, 4473924, 3, 268435455);
          var8 = new StatefulWidgetRenderer();
          var17.copyStyleTo(var8, -1053);
          var8.createStateAppearance(110, 0).setFrameSprites((byte) 84, PasswordFieldRenderer.createBorderedFrameSprites(15658734, param1 ^ 7829366, 10066329, 7829367)).setTextColor(1118481, false).setTextShadowColor(-1, (byte) -82);
          var8.createStateAppearance(67, 4).setBaseAppearancePassEnabled((byte) -112, true).setFrameSprites((byte) 101, var5);
          this.field_o = (WidgetRenderer) ((Object) var8);
          var9 = new RgbSprite[9];
          var9[4] = new RgbSprite(2, 1);
          var10 = new RgbSprite[9];
          var10[4] = new RgbSprite(1, 2);
          dupTemp$2 = var9[4];
          dupTemp$2.field_x = new int[]{6710886, 7829367};
          var10[4].field_x = new int[]{6710886, 7829367};
          var11 = new StatefulWidgetRenderer();
          var12 = new StatefulWidgetRenderer();
          var11.setStateFrameSprites((byte) -32, 0, var9);
          var12.setStateFrameSprites((byte) -32, 0, var10);
          var13 = new RgbSprite(7, 4);
          var13.field_x = new int[]{8947848, 8947848, 8947848, 13421772, 8947848, 8947848, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772};
          var14 = new StatefulWidgetRenderer(var4, true);
          var14.setIconForAllStates(var13.copy(), -4755);
          var13.rotateClockwise();
          var14Lifetime1 = new StatefulWidgetRenderer(var4, true);
          var14Lifetime1.setIconForAllStates(var13.copy(), -4755);
          var13.rotateClockwise();
          var14Lifetime2 = new StatefulWidgetRenderer(var4, true);
          var14Lifetime2.setIconForAllStates(var13.copy(), -4755);
          var13.rotateClockwise();
          var19 = new StatefulWidgetRenderer(var4, true);
          var19.setIconForAllStates(var13, -4755);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "tg.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private final void drawSingleLineTooltip(int param0, String param1, int param2, int param3) {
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
          var5_int = this.field_h.stringWidth(param1);
          var6 = this.field_h.field_t + this.field_h.field_H;
          var7 = param0;
          if (6 + (var7 + var5_int) > SoftwareRasterizer.field_h) {
            var7 = -6 + (-var5_int + SoftwareRasterizer.field_h);
          }
          var8 = 32 + (-this.field_h.field_H + param2);
          if (var8 - (-var6 - 6) > SoftwareRasterizer.field_c) {
            var8 = -6 - var6 + SoftwareRasterizer.field_c;
          }
          SoftwareRasterizer.drawRectangleOutline(var7, var8, var5_int + 6, var6 + 6, this.field_w);
          SoftwareRasterizer.fillRectangle(var7 + 1, 1 + var8, var5_int + 4, var6 + 4, this.field_m);
          if (param3 != 22081) {
            field_t = -31;
          }
          this.field_h.drawString(param1, 3 + var7, 3 + var8 + this.field_h.field_H, this.field_w, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("tg.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        field_b = null;
        field_i = null;
        field_e = null;
        field_r = null;
        field_u = null;
        if (param0 != 93) {
          field_r = (RgbSprite[]) null;
        }
    }

    private final void drawWrappedTooltip(String param0, int param1, int param2, int param3) {
        RuntimeException stackIn_29_0 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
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
        var15 = Chess.field_G;
        try {
          var5_int = this.field_q + this.field_n;
          var6 = this.field_v + this.field_l;
          var7 = this.field_s;
          if (var7 == -1) {
            var7 = this.field_h.field_C + this.field_h.field_t;
          }
          if (param3 != 8947848) {
            return;
          }
          var8 = SoftwareRasterizer.field_h >> 2;
          var9 = this.field_h.stringWidth(param0);
          var10 = this.field_h.field_t + this.field_h.field_C;
          var11 = 1;
          if (var9 > var8 ||
            -1 != param0.indexOf("<br>")) {
            if (var9 <= var8) {
              var12 = var8;
            } else {
              var13 = var9 / var8;
              var12 = var8 + (var9 % var8 + var13 - 1) / var13 * 2;
            }
            if (null == MarkerSliderRenderer.field_e) {
              MarkerSliderRenderer.field_e = new String[16];
            }
            var11Lifetime1 = this.field_h.wrapText(param0, new int[]{var12}, MarkerSliderRenderer.field_e);
            var9 = 0;
            var10 = var10 + (-1 + var11Lifetime1) * var7;
            for (var13Lifetime2 = 0; var13Lifetime2 < var11Lifetime1; var13Lifetime2++) {
              var14 = this.field_h.stringWidth(MarkerSliderRenderer.field_e[var13Lifetime2]);
              if (var9 < var14) {
                var9 = var14;
              }
            }
          }
          var12 = param2;
          if (SoftwareRasterizer.field_h < var5_int + (var12 + var9)) {
            var12 = -var5_int + SoftwareRasterizer.field_h - var9;
          }
          var13Lifetime1 = 32 + (param1 - this.field_h.field_H);
          if (var13Lifetime1 + var10 + var6 > SoftwareRasterizer.field_c) {
            var13Lifetime1 = -var10 + (param1 - var6);
          }
          SoftwareRasterizer.drawRectangleOutline(var12, var13Lifetime1, var9 + var5_int, var6 + var10, this.field_j);
          SoftwareRasterizer.fillRectangle(var12 + 1, 1 + var13Lifetime1, -2 + (var5_int + var9), var6 + var10 - 2, this.field_m);
          this.field_h.drawParagraph(param0, var12 + this.field_n, this.field_l + var13Lifetime1, var9, var10, this.field_w, -1, 0, 0, var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_29_0 = var5;
          stackIn_29_1 = new StringBuilder().append("tg.F(");
          if (param0 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void drawTooltip(String param0, int param1, int param2, int param3) {
        try {
          if (!this.field_g) {
            this.drawSingleLineTooltip(param1, param0, param3, 22081);
          } else {
            this.drawWrappedTooltip(param0, param3, param1, 8947848);
          }
          int var5_int = -21 / ((param2 - 41) / 62);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "tg.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public WidgetThemeAndTooltipStyle() {
        this.field_g = true;
    }

    static {
        field_u = new RgbSprite(270, 70);
        field_e = new IntrusiveDeque();
        field_d = new GameConnectionStage();
        field_i = "You have resigned.";
        field_b = "(<%0> players want to join)";
    }
}
