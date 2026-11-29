/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WidgetTheme {
    int field_a;
    int field_f;
    WidgetRenderer field_j;
    WidgetRenderer field_n;
    int field_p;
    WidgetRenderer field_e;
    private boolean field_m;
    WidgetRenderer field_h;
    WidgetRenderer field_d;
    int field_l;
    private int field_k;
    static boolean field_b;
    static String field_q;
    int field_g;
    int field_o;
    static BitmapFont field_c;
    BitmapFont field_i;
    int field_r;

    private final void drawWrappedTooltip(int param0, int param1, int param2, String param3) {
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
        var15 = HostileSpawn.field_I ? 1 : 0;
        try {
          var5_int = this.field_p + this.field_g;
          var6 = this.field_l + this.field_r;
          var7 = this.field_o;
          if (var7 == -1) {
            var7 = this.field_i.field_F + this.field_i.field_y;
          }
          var8 = SoftwareRasterizer.field_e >> 2;
          var9 = this.field_i.stringWidth(param3);
          var10 = this.field_i.field_F + this.field_i.field_y;
          var11 = 1;
          if (var8 < var9 ||
            param3.indexOf("<br>") != -1) {
            if (var8 >= var9) {
              var12 = var8;
            } else {
              var13 = var9 / var8;
              var12 = var8 + 2 * ((var13 + var9 % var8 - 1) / var13);
            }
            if (null == PendingScoreSubmission.field_v) {
              PendingScoreSubmission.field_v = new String[16];
            }
            var11Lifetime1 = this.field_i.wrapText(param3, new int[]{var12}, PendingScoreSubmission.field_v);
            var9 = 0;
            var10 = var10 + (-1 + var11Lifetime1) * var7;
            for (var13Lifetime2 = 0; var11Lifetime1 > var13Lifetime2; var13Lifetime2++) {
              var14 = this.field_i.stringWidth(PendingScoreSubmission.field_v[var13Lifetime2]);
              if (var14 > var9) {
                var9 = var14;
              }
            }
          }
          var12 = param1;
          if (var9 + (var12 + var5_int) > SoftwareRasterizer.field_e) {
            var12 = -var9 + SoftwareRasterizer.field_e - var5_int;
          }
          var13Lifetime1 = 32 + (param2 - this.field_i.field_N);
          if (var6 + var13Lifetime1 + var10 > SoftwareRasterizer.field_k) {
            var13Lifetime1 = -var6 + param2 - var10;
          }
          SoftwareRasterizer.drawRectangleOutline(var12, var13Lifetime1, var5_int + var9, var10 + var6, this.field_f);
          SoftwareRasterizer.fillRectangle(1 + var12, 1 + var13Lifetime1, var5_int + (var9 - 2), -2 + var10 + var6, this.field_a);
          this.field_i.drawParagraph(param3, this.field_p + var12, var13Lifetime1 + this.field_r, var9, var10, this.field_k, -1, param0, 0, var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_27_0 = var5;
          stackIn_27_1 = new StringBuilder().append("na.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    final void initializeDefaultStyles(BitmapFont param0, byte param1) {
        DefaultTextWidgetRenderer var17 = null;
        StatefulWidgetRenderer var4 = null;
        RgbSprite[] var5 = null;
        ArgbSprite var16 = null;
        ArgbSprite var18 = null;
        int var7_int = 0;
        StatefulWidgetRenderer var6 = null;
        StatefulWidgetRenderer var7 = null;
        RadialSelectorRenderer discarded$0 = null;
        TickedSliderRenderer discarded$1 = null;
        StatefulWidgetRenderer var8 = null;
        RgbSprite[] var9 = null;
        RgbSprite[] var10 = null;
        RgbSprite dupTemp$2 = null;
        StatefulWidgetRenderer var11 = null;
        StatefulWidgetRenderer var12 = null;
        RgbSprite var13 = null;
        StatefulWidgetRenderer var14 = null;
        StatefulWidgetRenderer var19 = null;
        int var15 = HostileSpawn.field_I ? 1 : 0;
        StatefulWidgetRenderer var14Lifetime1;
        StatefulWidgetRenderer var14Lifetime2;
        try {
          var17 = new DefaultTextWidgetRenderer(param0, 2, 2, 2236962, 1, 1, 1, param0.field_F + param0.field_y + 2);
          var17.field_j = 16777215;
          this.field_h = (WidgetRenderer) ((Object) var17);
          var4 = new StatefulWidgetRenderer();
          var17.copyStyleTo(-33, var4);
          this.field_o = -1;
          this.field_a = 5592405;
          this.field_r = 3;
          this.field_l = 3;
          var4.field_d = 11711154;
          this.field_i = param0;
          this.field_p = 3;
          this.field_g = 3;
          this.field_k = 15658734;
          var4.field_o = 15658734;
          this.field_f = 15658734;
          var4.createStateStyle(0, true).setTextColor(15658734, true).setFrameSprites(false, TextLineMetrics.createUnitTileNineSliceFrame(7829367, 8947848, (byte) -117, 10066329));
          var4.createStateStyle(1, true).setFrameSprites(false, TextLineMetrics.createUnitTileNineSliceFrame(13421772, 11184810, (byte) -117, 10066329));
          var4.createStateStyle(3, true).setFrameSprites(false, TextLineMetrics.createUnitTileNineSliceFrame(10066329, 8947848, (byte) -117, 7829367)).setHorizontalOffset(1, 16802).setVerticalOffset((byte) 92, 1);
          var5 = new RgbSprite[9];
          var16 = new ArgbSprite(32, 32);
          var18 = var16;
          for (var7_int = 0; var7_int < var18.field_D.length; var7_int++) {
            var16.field_D[var7_int] = 1077952576;
          }
          var5[4] = (RgbSprite) ((Object) var18);
          var4.createStateStyle(4, true).setDrawUnderlyingLayer((byte) -37, true).setFrameSprites(false, var5);
          var4.createStateStyle(5, true).setFrameSprites(false, ArchiveProvider.createBeveledButtonFrameSprites(65793, 0, (byte) 127, 0, 0)).setDrawUnderlyingLayer((byte) -128, true).setTextColor(-1, true);
          this.field_e = (WidgetRenderer) ((Object) var4);
          var6 = new StatefulWidgetRenderer(var4, true);
          var6.field_k = 0;
          var7 = new StatefulWidgetRenderer(var4, true);
          var7.field_k = 0;
          var7.setFrameSpritesForAllStates(false, CipherPacketBuffer.createCenterOnlyFrameSprites(-71, 8947848));
          var7.createStateStyle(1, true).setFrameSprites(false, CipherPacketBuffer.createCenterOnlyFrameSprites(-96, 11184810)).setTextColor(2236962, true);
          this.field_n = (WidgetRenderer) ((Object) new LabeledCheckboxRenderer(param0, 2, 2, 16777215, -1, 5, 5, 15, 15, 4473924));
          discarded$0 = new RadialSelectorRenderer(param0, 2, 2, 16777215, -1, 16777215, 16729156, 4473924);
          discarded$1 = new TickedSliderRenderer(param0, 16777215, -1, 125269879, 4473924, 3, 268435455);
          var8 = new StatefulWidgetRenderer();
          var17.copyStyleTo(-80, var8);
          var8.createStateStyle(0, true).setFrameSprites(false, TextLineMetrics.createUnitTileNineSliceFrame(10066329, 15658734, (byte) -117, 7829367)).setTextColor(1118481, true).setTextShadowColor(-2147483648, -1);
          var8.createStateStyle(4, true).setDrawUnderlyingLayer((byte) -52, true).setFrameSprites(false, var5);
          this.field_j = (WidgetRenderer) ((Object) var8);
          var9 = new RgbSprite[9];
          var9[4] = new RgbSprite(2, 1);
          if (param1 <= 50) {
            this.field_i = (BitmapFont) null;
          }
          var10 = new RgbSprite[9];
          var10[4] = new RgbSprite(1, 2);
          dupTemp$2 = var9[4];
          dupTemp$2.field_D = new int[]{6710886, 7829367};
          var10[4].field_D = new int[]{6710886, 7829367};
          var11 = new StatefulWidgetRenderer();
          var12 = new StatefulWidgetRenderer();
          var11.setFrameSpritesForState(0, var9, (byte) -26);
          var12.setFrameSpritesForState(0, var10, (byte) -48);
          var13 = new RgbSprite(7, 4);
          var13.field_D = new int[]{8947848, 8947848, 8947848, 13421772, 8947848, 8947848, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772};
          var14 = new StatefulWidgetRenderer(var4, true);
          var14.setOverlaySpriteForAllStates(true, var13.copy());
          var13.rotateClockwise();
          var14Lifetime1 = new StatefulWidgetRenderer(var4, true);
          var14Lifetime1.setOverlaySpriteForAllStates(true, var13.copy());
          var13.rotateClockwise();
          var14Lifetime2 = new StatefulWidgetRenderer(var4, true);
          var14Lifetime2.setOverlaySpriteForAllStates(true, var13.copy());
          var13.rotateClockwise();
          var19 = new StatefulWidgetRenderer(var4, true);
          var19.setOverlaySpriteForAllStates(true, var13);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "na.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private final void drawSingleLineTooltip(int param0, int param1, String param2, byte param3) {
        int var5_int = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        try {
          var5_int = this.field_i.stringWidth(param2);
          var6 = this.field_i.field_F + this.field_i.field_N;
          var7 = param1;
          if (SoftwareRasterizer.field_e < var7 + var5_int + 6) {
            var7 = -var5_int + (SoftwareRasterizer.field_e - 6);
          }
          var8 = param0 - (this.field_i.field_N - 32);
          if (6 + var6 + var8 > SoftwareRasterizer.field_k) {
            var8 = -var6 + SoftwareRasterizer.field_k - 6;
          }
          int var9 = 75 / ((2 - param3) / 35);
          SoftwareRasterizer.drawRectangleOutline(var7, var8, 6 + var5_int, var6 + 6, this.field_k);
          SoftwareRasterizer.fillRectangle(1 + var7, 1 + var8, var5_int + 4, 4 + var6, this.field_a);
          this.field_i.drawString(param2, var7 + 3, var8 + 3 + this.field_i.field_N, this.field_k, -1);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "na.G(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final void fillRectangleWithAlpha(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        if (param6 != 11776) {
          return;
        }
        SoftwareRasterizer.fillRectangleAlpha(param0, param5, param1, param4, param3, param2);
    }

    final void drawLine(int param0, int param1, int param2, int param3, int param4, int param5) {
        if (param0 != 1077952576) {
          return;
        }
        SoftwareRasterizer.drawLine(param3, param5, param1, param2, param4);
    }

    final void drawTooltip(int param0, String param1, int param2, int param3) {
        try {
          if (this.field_m) {
            this.drawWrappedTooltip(0, param2, param0, param1);
          } else {
            this.drawSingleLineTooltip(param0, param2, param1, (byte) -54);
          }
          int var5_int = 125 / ((-59 - param3) / 39);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "na.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        if (param0 < 80) {
          field_q = (String) null;
        }
        field_q = null;
    }

    public WidgetTheme() {
        this.field_m = true;
    }

    static {
        field_q = "Sound: ";
    }
}
