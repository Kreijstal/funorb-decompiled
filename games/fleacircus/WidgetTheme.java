/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WidgetTheme {
    static int[] field_o;
    ComponentLayout field_d;
    static String[] field_g;
    int field_f;
    ComponentLayout field_l;
    int field_c;
    ComponentLayout field_i;
    static long field_n;
    ComponentLayout field_h;
    private int field_m;
    BitmapFont field_a;
    int field_e;
    private boolean field_s;
    int field_j;
    int field_k;
    static PcmSample field_q;
    int field_r;
    static int field_t;
    int field_b;
    ComponentLayout field_p;

    final static int lookupFixedPointSine(boolean param0, int param1) {
        if (param0) {
          field_o = (int[]) null;
        }
        return MeshRasterViewport.field_g[param1 & 2047];
    }

    final void fillTranslucentRectangle(int param0, int param1, boolean param2, int param3, int param4, int param5, int param6) {
        SoftwareRasterizer.fillRectangleAlpha(param6, param5, param1, param4, param3, param0);
        if (param2) {
          String var9 = (String) null;
          this.drawSingleLineTooltip((byte) 19, -104, (String) null, -15);
        }
    }

    private final void drawSingleLineTooltip(byte param0, int param1, String param2, int param3) {
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        try {
          var5_int = this.field_a.stringWidth(param2);
          var6 = this.field_a.field_y + this.field_a.field_K;
          if (param0 <= 116) {
            WidgetTheme.lookupFixedPointSine(true, 96);
          }
          var7 = param1;
          if (SoftwareRasterizer.field_d < var5_int + var7 + 6) {
            var7 = SoftwareRasterizer.field_d - var5_int - 6;
          }
          var8 = 32 + param3 - this.field_a.field_y;
          if (SoftwareRasterizer.field_k < 6 + var6 + var8) {
            var8 = -6 + SoftwareRasterizer.field_k - var6;
          }
          SoftwareRasterizer.drawRectangleOutline(var7, var8, var5_int + 6, var6 + 6, this.field_m);
          SoftwareRasterizer.fillRectangle(1 + var7, 1 + var8, 4 + var5_int, var6 + 4, this.field_f);
          this.field_a.drawString(param2, 3 + var7, this.field_a.field_y + (3 + var8), this.field_m, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_11_0 = var5;
          stackIn_11_1 = new StringBuilder().append("jd.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param3).append(')').toString());
        }
    }

    final void drawTooltip(int param0, int param1, String param2, int param3) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (param0 != 13421772) {
            return;
          }
          if (this.field_s) {
            this.drawWrappedTooltip(true, param1, param2, param3);
          } else {
            this.drawSingleLineTooltip((byte) 120, param1, param2, param3);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("jd.F(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    private final void drawWrappedTooltip(boolean param0, int param1, String param2, int param3) {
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
        var15 = fleas.field_A ? 1 : 0;
        try {
          var5_int = this.field_r + this.field_c;
          var6 = this.field_e + this.field_j;
          var7 = this.field_k;
          if (var7 == -1) {
            var7 = this.field_a.field_H + this.field_a.field_K;
          }
          var8 = SoftwareRasterizer.field_d >> 2;
          var9 = this.field_a.stringWidth(param2);
          var10 = this.field_a.field_K + this.field_a.field_H;
          var11 = 1;
          if (var8 < var9 ||
            -1 != param2.indexOf("<br>")) {
            if (var8 >= var9) {
              var12 = var8;
            } else {
              var13 = var9 / var8;
              var12 = var8 + 2 * ((var13 + var9 % var8 - 1) / var13);
            }
            if (null == IsaacRandom.field_f) {
              IsaacRandom.field_f = new String[16];
            }
            var11Lifetime1 = this.field_a.wrapText(param2, new int[]{var12}, IsaacRandom.field_f);
            var9 = 0;
            var10 = var10 + (var11Lifetime1 - 1) * var7;
            for (var13Lifetime2 = 0; var11Lifetime1 > var13Lifetime2; var13Lifetime2++) {
              var14 = this.field_a.stringWidth(IsaacRandom.field_f[var13Lifetime2]);
              if (var9 < var14) {
                var9 = var14;
              }
            }
          }
          var12 = param1;
          if (var5_int + (var12 + var9) > SoftwareRasterizer.field_d) {
            var12 = -var5_int + SoftwareRasterizer.field_d - var9;
          }
          var13Lifetime1 = 32 - this.field_a.field_y + param3;
          if (SoftwareRasterizer.field_k < var6 + (var13Lifetime1 + var10)) {
            var13Lifetime1 = param3 + (-var10 - var6);
          }
          SoftwareRasterizer.drawRectangleOutline(var12, var13Lifetime1, var9 + var5_int, var10 + var6, this.field_b);
          SoftwareRasterizer.fillRectangle(1 + var12, var13Lifetime1 + 1, -2 + var9 + var5_int, var10 + var6 - 2, this.field_f);
          this.field_a.drawParagraph(param2, var12 + this.field_c, this.field_e + var13Lifetime1, var9, var10, this.field_m, -1, 0, 0, var7);
          if (!param0) {
            this.field_i = (ComponentLayout) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_29_0 = var5;
          stackIn_29_1 = new StringBuilder().append("jd.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearWidgetThemeStaticReferences(byte param0) {
        field_q = null;
        field_g = null;
        field_o = null;
        if (param0 <= 25) {
          WidgetTheme.lookupFixedPointSine(true, 122);
        }
    }

    final void initializeWidgetStyles(BitmapFont param0, boolean param1) {
        DefaultTextWidgetRenderer var17 = null;
        StatefulWidgetPainter var4 = null;
        RgbSprite[] var5 = null;
        ArgbSprite var16 = null;
        ArgbSprite var18 = null;
        int var7_int = 0;
        StatefulWidgetPainter var6 = null;
        StatefulWidgetPainter var7 = null;
        DialControlPainter discarded$0 = null;
        MarkerSliderPainter discarded$1 = null;
        StatefulWidgetPainter var8 = null;
        RgbSprite[] var9 = null;
        RgbSprite[] var10 = null;
        RgbSprite dupTemp$2 = null;
        StatefulWidgetPainter var11 = null;
        StatefulWidgetPainter var12 = null;
        RgbSprite var13 = null;
        StatefulWidgetPainter var14 = null;
        StatefulWidgetPainter var19 = null;
        int var15 = fleas.field_A ? 1 : 0;
        StatefulWidgetPainter var14Lifetime1;
        StatefulWidgetPainter var14Lifetime2;
        try {
          var17 = new DefaultTextWidgetRenderer(param0, 2, 2, 2236962, 1, 1, 1, param0.field_K + param0.field_H + 2);
          var17.field_f = 16777215;
          this.field_i = (ComponentLayout) ((Object) var17);
          var4 = new StatefulWidgetPainter();
          var17.copyStyleTo(2, var4);
          this.field_r = 3;
          this.field_k = -1;
          this.field_c = 3;
          this.field_j = 3;
          this.field_f = 5592405;
          var4.field_p = 11711154;
          this.field_a = param0;
          this.field_e = 3;
          this.field_b = 15658734;
          var4.field_c = 15658734;
          this.field_m = 15658734;
          var4.createStateStyle(0, -17562).setTextColor(15658734, (byte) -75).setFrameSprites(true, IntrusiveNode.buildSolidWidgetFrame(7829367, 8947848, (byte) -90, 10066329));
          var4.createStateStyle(1, -17562).setFrameSprites(true, IntrusiveNode.buildSolidWidgetFrame(13421772, 11184810, (byte) 66, 10066329));
          var4.createStateStyle(3, -17562).setFrameSprites(param1, IntrusiveNode.buildSolidWidgetFrame(10066329, 8947848, (byte) -99, 7829367)).setHorizontalContentOffset(param1, 1).setVerticalContentOffset(124, 1);
          var5 = new RgbSprite[9];
          var16 = new ArgbSprite(32, 32);
          var18 = var16;
          for (var7_int = 0; var7_int < var18.field_B.length; var7_int++) {
            var16.field_B[var7_int] = 1077952576;
          }
          var5[4] = (RgbSprite) ((Object) var18);
          var4.createStateStyle(4, -17562).setDrawPreviousLayer(true, (byte) -121).setFrameSprites(true, var5);
          var4.createStateStyle(5, -17562).setFrameSprites(true, SpriteGeometry.buildStandardBeveledFrame(0, 65793, -2843, 0, 0)).setDrawPreviousLayer(true, (byte) -107).setTextColor(-1, (byte) -75);
          this.field_p = (ComponentLayout) ((Object) var4);
          var6 = new StatefulWidgetPainter(var4, true);
          var6.field_i = 0;
          var7 = new StatefulWidgetPainter(var4, true);
          var7.field_i = 0;
          var7.setFrameSpritesForAllStates((byte) 61, SecondaryNodeQueue.createSolidFrameCenter(2885, 8947848));
          var7.createStateStyle(1, -17562).setFrameSprites(true, SecondaryNodeQueue.createSolidFrameCenter(2885, 11184810)).setTextColor(2236962, (byte) -75);
          this.field_d = (ComponentLayout) ((Object) new CheckboxPainter(param0, 2, 2, 16777215, -1, 5, 5, 15, 15, 4473924));
          discarded$0 = new DialControlPainter(param0, 2, 2, 16777215, -1, 16777215, 16729156, 4473924);
          discarded$1 = new MarkerSliderPainter(param0, 16777215, -1, 125269879, 4473924, 3, 268435455);
          var8 = new StatefulWidgetPainter();
          var17.copyStyleTo(2, var8);
          var8.createStateStyle(0, -17562).setFrameSprites(param1, IntrusiveNode.buildSolidWidgetFrame(10066329, 15658734, (byte) -107, 7829367)).setTextColor(1118481, (byte) -75).setTextShadowColor(-1, 127);
          var8.createStateStyle(4, -17562).setDrawPreviousLayer(true, (byte) -115).setFrameSprites(true, var5);
          this.field_l = (ComponentLayout) ((Object) var8);
          var9 = new RgbSprite[9];
          var10 = new RgbSprite[9];
          var9[4] = new RgbSprite(2, 1);
          var10[4] = new RgbSprite(1, 2);
          dupTemp$2 = var9[4];
          dupTemp$2.field_B = new int[]{6710886, 7829367};
          var10[4].field_B = new int[]{6710886, 7829367};
          var11 = new StatefulWidgetPainter();
          var12 = new StatefulWidgetPainter();
          var11.setFrameSpritesForState(var9, -44, 0);
          var12.setFrameSpritesForState(var10, -82, 0);
          var13 = new RgbSprite(7, 4);
          var13.field_B = new int[]{8947848, 8947848, 8947848, 13421772, 8947848, 8947848, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772};
          var14 = new StatefulWidgetPainter(var4, param1);
          var14.setContentSpriteForStates(var13.copy(), 0);
          var13.rotateClockwise();
          var14Lifetime1 = new StatefulWidgetPainter(var4, true);
          var14Lifetime1.setContentSpriteForStates(var13.copy(), 0);
          var13.rotateClockwise();
          var14Lifetime2 = new StatefulWidgetPainter(var4, true);
          var14Lifetime2.setContentSpriteForStates(var13.copy(), 0);
          var13.rotateClockwise();
          var19 = new StatefulWidgetPainter(var4, true);
          var19.setContentSpriteForStates(var13, 0);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "jd.H(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void switchMusicTrack(boolean param0, int param1, byte param2, MusicTrack param3, int param4) {
        try {
          ClientShutdownSupport.field_b.switchTrack(param3, 1000000, -524289, !param0 ? true : false, param1, param4);
          int var5_int = -72 % ((param2 - 58) / 33);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "jd.B(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    final void drawRasterLine(int param0, int param1, int param2, int param3, int param4, int param5) {
        if (param0 != 4) {
          field_g = (String[]) null;
        }
        SoftwareRasterizer.drawLine(param5, param2, param1, param3, param4);
    }

    final static AccountServiceResult pollAccountNameCheck(String param0, int param1) {
        RuntimeException var2 = null;
        String var3 = null;
        Object stackIn_2_0 = null;
        Object stackIn_9_0 = null;
        AccountServiceResult stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (StandardContentDialog.field_kb == MenuControl.field_f) {
            stackIn_2_0 = null;
            return (AccountServiceResult) (stackIn_2_0);
          }
          if (param1 != 8947848) {
            var3 = (String) null;
            WidgetTheme.pollAccountNameCheck((String) null, -64);
          }
          if (StandardContentDialog.field_kb == StandardContentDialog.field_ob &&
            param0.equals(IterableNodeHashTable.field_d)) {
            StandardContentDialog.field_kb = LevelProgressUpdate.field_l;
            stackIn_11_0 = LevelDefinition.field_a;
            return stackIn_11_0;
          }
          StandardContentDialog.field_kb = MenuControl.field_f;
          IterableNodeHashTable.field_d = param0;
          LevelDefinition.field_a = null;
          stackIn_9_0 = null;
          return (AccountServiceResult) (stackIn_9_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("jd.J(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(')').toString());
        }
    }

    public WidgetTheme() {
        this.field_s = true;
    }

    static {
        field_g = new String[]{"Many more levels", "Extra achievements", "Fullscreen Mode", "No adverts"};
        field_o = new int[40];
    }
}
