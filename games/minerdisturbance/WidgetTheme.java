/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WidgetTheme {
    int field_k;
    int field_g;
    BitmapFont field_p;
    static String[][] field_c;
    private int field_f;
    int field_i;
    WidgetRenderer field_m;
    WidgetRenderer field_e;
    static int field_q;
    int field_l;
    private boolean field_j;
    int field_n;
    static boolean field_h;
    WidgetRenderer field_a;
    WidgetRenderer field_b;
    int field_d;
    int field_r;
    WidgetRenderer field_o;

    final void fillWidgetRectangleAlpha(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        if (param1 != 0) {
          WidgetTheme.clearStaticReferences(69);
        }
        SoftwareRasterizer.fillRectangleAlpha(param5, param6, param4, param2, param3, param0);
    }

    final void initializeDefaultWidgetTheme(int param0, BitmapFont param1) {
        DefaultTextWidgetRenderer var17 = null;
        StatefulWidgetRenderer var4 = null;
        Sprite[] var5 = null;
        ArgbSprite var16 = null;
        ArgbSprite var18 = null;
        int var7_int = 0;
        StatefulWidgetRenderer var6 = null;
        StatefulWidgetRenderer var7 = null;
        DialWidgetRenderer discarded$0 = null;
        MarkerSliderRenderer discarded$1 = null;
        StatefulWidgetRenderer var8 = null;
        Sprite[] var9 = null;
        Sprite[] var10 = null;
        Sprite dupTemp$2 = null;
        StatefulWidgetRenderer var11 = null;
        StatefulWidgetRenderer var12 = null;
        Sprite var13 = null;
        StatefulWidgetRenderer var14 = null;
        StatefulWidgetRenderer var19 = null;
        int var15 = MinerDisturbance.field_ab;
        StatefulWidgetRenderer var14Lifetime1;
        StatefulWidgetRenderer var14Lifetime2;
        try {
          var17 = new DefaultTextWidgetRenderer(param1, 2, 2, 2236962, 1, 1, 1, 2 + (param1.field_E + param1.field_I));
          this.field_b = (WidgetRenderer) ((Object) var17);
          var17.field_q = 16777215;
          var4 = new StatefulWidgetRenderer();
          var17.copyStyleTo(102, var4);
          this.field_g = 15658734;
          this.field_k = 5592405;
          this.field_f = 15658734;
          this.field_d = 3;
          this.field_p = param1;
          this.field_i = 3;
          var4.field_a = 15658734;
          var4.field_r = 11711154;
          this.field_l = 3;
          this.field_n = -1;
          this.field_r = 3;
          var4.createStateAppearance((byte) -123, 0).setTextColor(101, 15658734).setFrameSprites(StartupMediaSupport.createSinglePixelBorderNineSlice(7829367, 10066329, 8947848, false), 7392);
          var4.createStateAppearance((byte) -98, 1).setFrameSprites(StartupMediaSupport.createSinglePixelBorderNineSlice(13421772, 10066329, 11184810, false), 7392);
          var4.createStateAppearance((byte) -114, 3).setFrameSprites(StartupMediaSupport.createSinglePixelBorderNineSlice(10066329, 7829367, 8947848, false), 7392).setContentOffsetX(1, (byte) -93).setContentOffsetY(1, (byte) -58);
          var5 = new Sprite[9];
          var16 = new ArgbSprite(32, 32);
          var18 = var16;
          for (var7_int = 0; var18.field_D.length > var7_int; var7_int++) {
            var16.field_D[var7_int] = 1077952576;
          }
          var5[4] = (Sprite) ((Object) var18);
          var4.createStateAppearance((byte) -103, 4).setDrawBeforeMerge(-13903, true).setFrameSprites(var5, 7392);
          var4.createStateAppearance((byte) -119, 5).setFrameSprites(FullscreenNoticeType.createWidgetBeveledFrame((byte) 93, 0, 0, param0, 0), 7392).setDrawBeforeMerge(-13903, true).setTextColor(116, -1);
          this.field_m = (WidgetRenderer) ((Object) var4);
          var6 = new StatefulWidgetRenderer(var4, true);
          var6.field_j = 0;
          var7 = new StatefulWidgetRenderer(var4, true);
          var7.field_j = 0;
          var7.setFrameSpritesForAllStates(SpriteFrameLoader.createSolidCenterNineSlice((byte) 126, 8947848), true);
          var7.createStateAppearance((byte) -99, 1).setFrameSprites(SpriteFrameLoader.createSolidCenterNineSlice((byte) 126, 11184810), 7392).setTextColor(param0 ^ 65917, 2236962);
          this.field_e = (WidgetRenderer) ((Object) new LabeledCheckboxRenderer(param1, 2, 2, 16777215, -1, 5, 5, 15, 15, 4473924));
          discarded$0 = new DialWidgetRenderer(param1, 2, 2, 16777215, -1, 16777215, 16729156, 4473924);
          discarded$1 = new MarkerSliderRenderer(param1, 16777215, -1, 125269879, 4473924, 3, 268435455);
          var8 = new StatefulWidgetRenderer();
          var17.copyStyleTo(28, var8);
          var8.createStateAppearance((byte) -120, 0).setFrameSprites(StartupMediaSupport.createSinglePixelBorderNineSlice(10066329, 7829367, 15658734, false), 7392).setTextColor(101, 1118481).setTextShadowColor(-1, true);
          var8.createStateAppearance((byte) -112, 4).setDrawBeforeMerge(-13903, true).setFrameSprites(var5, 7392);
          this.field_a = (WidgetRenderer) ((Object) var8);
          var9 = new Sprite[9];
          var9[4] = new Sprite(2, 1);
          var10 = new Sprite[9];
          var10[4] = new Sprite(1, 2);
          dupTemp$2 = var9[4];
          dupTemp$2.field_D = new int[]{6710886, 7829367};
          var10[4].field_D = new int[]{6710886, 7829367};
          var11 = new StatefulWidgetRenderer();
          var12 = new StatefulWidgetRenderer();
          var11.setFrameSpritesForState(0, var9, (byte) 24);
          var12.setFrameSpritesForState(0, var10, (byte) 24);
          var13 = new Sprite(7, 4);
          var13.field_D = new int[]{8947848, 8947848, 8947848, 13421772, 8947848, 8947848, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772};
          var14 = new StatefulWidgetRenderer(var4, true);
          var14.setContentSpriteForAllStates((byte) 87, var13.copy());
          var13.rotateClockwise();
          var14Lifetime1 = new StatefulWidgetRenderer(var4, true);
          var14Lifetime1.setContentSpriteForAllStates((byte) 75, var13.copy());
          var13.rotateClockwise();
          var14Lifetime2 = new StatefulWidgetRenderer(var4, true);
          var14Lifetime2.setContentSpriteForAllStates((byte) 86, var13.copy());
          var13.rotateClockwise();
          var19 = new StatefulWidgetRenderer(var4, true);
          var19.setContentSpriteForAllStates((byte) 96, var13);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "vi.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void drawTooltip(int param0, int param1, String param2, byte param3) {
        String var6 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (!this.field_j) {
            this.drawSingleLineTooltip(4, param2, param1, param0);
          } else {
            this.drawWrappedTooltip(param0, param1, param3 + 2444, param2);
          }
          if (param3 != 49) {
            var6 = (String) null;
            this.drawWrappedTooltip(116, 2, -74, (String) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("vi.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -1) {
          field_c = (String[][]) null;
        }
        field_c = (String[][]) null;
    }

    private final void drawSingleLineTooltip(int param0, String param1, int param2, int param3) {
        int var5_int = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        try {
          var5_int = this.field_p.stringWidth(param1);
          var6 = this.field_p.field_N + this.field_p.field_E;
          var7 = param3;
          if (!(var7 + var5_int + 6 <= SoftwareRasterizer.field_g)) {
            var7 = -var5_int + (SoftwareRasterizer.field_g - 6);
          }
          var8 = param2 - this.field_p.field_N + 32;
          if (var6 + var8 + 6 > SoftwareRasterizer.field_c) {
            var8 = -var6 + (SoftwareRasterizer.field_c - 6);
          }
          SoftwareRasterizer.drawRectangleOutline(var7, var8, 6 + var5_int, var6 + 6, this.field_f);
          SoftwareRasterizer.fillRectangle(1 + var7, var8 + 1, param0 + var5_int, var6 + 4, this.field_k);
          this.field_p.drawString(param1, var7 + 3, this.field_p.field_N + var8 + 3, this.field_f, -1);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "vi.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    private final void drawWrappedTooltip(int param0, int param1, int param2, String param3) {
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
        String var16 = null;
        int var11Lifetime1;
        int var13Lifetime1;
        int var13Lifetime2;
        var15 = MinerDisturbance.field_ab;
        try {
          var5_int = this.field_r + this.field_d;
          var6 = this.field_i + this.field_l;
          var7 = this.field_n;
          if (var7 == -1) {
            var7 = this.field_p.field_I + this.field_p.field_E;
          }
          var8 = SoftwareRasterizer.field_g >> 2;
          var9 = this.field_p.stringWidth(param3);
          var10 = this.field_p.field_E + this.field_p.field_I;
          var11 = 1;
          if (var9 > var8 ||
            param3.indexOf("<br>") != -1) {
            if (null == FrameTimer.field_b) {
              FrameTimer.field_b = new String[16];
            }
            if (var9 <= var8) {
              var12 = var8;
            } else {
              var13 = var9 / var8;
              var12 = (var9 % var8 + var13 - 1) / var13 * 2 + var8;
            }
            var11Lifetime1 = this.field_p.wrapText(param3, new int[]{var12}, FrameTimer.field_b);
            var10 = var10 + (-1 + var11Lifetime1) * var7;
            var9 = 0;
            for (var13Lifetime2 = 0; var13Lifetime2 < var11Lifetime1; var13Lifetime2++) {
              var14 = this.field_p.stringWidth(FrameTimer.field_b[var13Lifetime2]);
              if (var9 < var14) {
                var9 = var14;
              }
            }
          }
          if (param2 != 2493) {
            var16 = (String) null;
            this.drawWrappedTooltip(-39, -84, -19, (String) null);
          }
          var12 = param0;
          if (var9 + (var12 + var5_int) > SoftwareRasterizer.field_g) {
            var12 = SoftwareRasterizer.field_g - var9 - var5_int;
          }
          var13Lifetime1 = 32 + (param1 - this.field_p.field_N);
          if (var6 + var13Lifetime1 + var10 > SoftwareRasterizer.field_c) {
            var13Lifetime1 = -var10 + param1 - var6;
          }
          SoftwareRasterizer.drawRectangleOutline(var12, var13Lifetime1, var9 + var5_int, var10 + var6, this.field_g);
          SoftwareRasterizer.fillRectangle(1 + var12, var13Lifetime1 + 1, -2 + (var9 + var5_int), -2 + (var6 + var10), this.field_k);
          this.field_p.drawParagraph(param3, var12 + this.field_r, var13Lifetime1 + this.field_i, var9, var10, this.field_f, -1, 0, 0, var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_29_0 = var5;
          stackIn_29_1 = new StringBuilder().append("vi.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(')').toString());
        }
    }

    public WidgetTheme() {
        this.field_j = true;
    }

    final void drawWidgetLine(int param0, int param1, int param2, byte param3, int param4, int param5) {
        if (param3 < 92) {
          return;
        }
        SoftwareRasterizer.drawLine(param4, param2, param0, param1, param5);
    }

    static {
        field_q = 0;
        field_c = new String[][]{new String[]{"Ahh, see those brightly coloured specks in the rock? That's what you are down here for: precious minerals.", "<br>", "Red Ore: Likely iron, that's worth 100 points.", "White Ore: Probably silver, worth 250 points.", "Yellow Ore: Gold! No mistaking it, worth 500 points.", "", "It's likely there are other more exotic ores further down."}};
    }
}
