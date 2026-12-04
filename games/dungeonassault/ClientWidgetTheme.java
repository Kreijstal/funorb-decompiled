/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientWidgetTheme {
    private boolean field_s;
    int field_j;
    int field_h;
    private int field_a;
    WidgetRenderer field_o;
    WidgetRenderer field_d;
    int field_k;
    static int field_t;
    WidgetRenderer field_q;
    WidgetRenderer field_m;
    static DualLinkHashTable field_p;
    WidgetRenderer field_c;
    int field_l;
    static String field_b;
    int field_e;
    static String field_r;
    BitmapFont field_f;
    int field_g;
    static String[] field_n;
    int field_i;

    private final void drawWrappedTooltip(int param0, byte param1, String param2, int param3) {
        RuntimeException stackIn_30_0 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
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
        var15 = DungeonAssault.field_K;
        try {
          var5_int = this.field_e + this.field_g;
          var6 = this.field_h + this.field_l;
          var7 = this.field_i;
          if (var7 == -1) {
            var7 = this.field_f.field_E + this.field_f.field_H;
          }
          var8 = SoftwareRasterizer.field_i >> 2;
          var9 = this.field_f.stringWidth(param2);
          var10 = this.field_f.field_E + this.field_f.field_H;
          var11 = 1;
          if (var9 > var8 ||
            param2.indexOf("<br>") != -1) {
            if (var8 >= var9) {
              var12 = var8;
            } else {
              var13 = var9 / var8;
              var12 = var8 + (-1 + (var9 % var8 + var13)) / var13 * 2;
            }
            if (null == QueuedAchievementQuery.field_m) {
              QueuedAchievementQuery.field_m = new String[16];
            }
            var11Lifetime1 = this.field_f.wrapText(param2, new int[]{var12}, QueuedAchievementQuery.field_m);
            var10 = var10 + (-1 + var11Lifetime1) * var7;
            var9 = 0;
            for (var13Lifetime2 = 0; var11Lifetime1 > var13Lifetime2; var13Lifetime2++) {
              var14 = this.field_f.stringWidth(QueuedAchievementQuery.field_m[var13Lifetime2]);
              if (var14 > var9) {
                var9 = var14;
              }
            }
          }
          var12 = param0;
          if (var12 - (-var9 - var5_int) > SoftwareRasterizer.field_i) {
            var12 = -var9 + (SoftwareRasterizer.field_i - var5_int);
          }
          var13Lifetime1 = 32 + (-this.field_f.field_N + param3);
          if (SoftwareRasterizer.field_c < var6 + (var13Lifetime1 + var10)) {
            var13Lifetime1 = -var6 - var10 + param3;
          }
          SoftwareRasterizer.drawRectangleOutline(var12, var13Lifetime1, var9 + var5_int, var6 + var10, this.field_k);
          if (param1 != -81) {
            return;
          }
          SoftwareRasterizer.fillRectangle(var12 + 1, 1 + var13Lifetime1, var5_int + var9 - 2, -2 + (var6 + var10), this.field_j);
          this.field_f.drawParagraph(param2, this.field_e + var12, var13Lifetime1 + this.field_l, var9, var10, this.field_a, -1, 0, 0, var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_30_0 = var5;
          stackIn_30_1 = new StringBuilder().append("lh.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',').append(param3).append(')').toString());
        }
    }

    final void initializeDefaultWidgetTheme(int param0, BitmapFont param1) {
        DefaultTextWidgetRenderer var18 = null;
        StateStyledWidget var4 = null;
        RgbSprite[] var5 = null;
        ArgbSprite var17 = null;
        ArgbSprite var19 = null;
        int var8_int = 0;
        StateStyledWidget var7 = null;
        StateStyledWidget var8 = null;
        DialControlRenderer discarded$0 = null;
        LinearSliderRenderer discarded$1 = null;
        StateStyledWidget var9 = null;
        RgbSprite[] var10 = null;
        RgbSprite[] var11 = null;
        RgbSprite dupTemp$2 = null;
        StateStyledWidget var12 = null;
        StateStyledWidget var13 = null;
        RgbSprite var14 = null;
        StateStyledWidget var15 = null;
        StateStyledWidget var20 = null;
        int var16 = DungeonAssault.field_K;
        StateStyledWidget var15Lifetime1;
        StateStyledWidget var15Lifetime2;
        try {
          var18 = new DefaultTextWidgetRenderer(param1, 2, 2, 2236962, 1, 1, 1, param1.field_H + (param1.field_E + 2));
          var18.field_g = 16777215;
          this.field_m = (WidgetRenderer) ((Object) var18);
          var4 = new StateStyledWidget();
          var18.copyStyleTo((byte) 126, var4);
          var4.field_t = 11711154;
          this.field_i = -1;
          this.field_a = 15658734;
          this.field_f = param1;
          this.field_j = 5592405;
          this.field_e = 3;
          this.field_g = 3;
          this.field_l = 3;
          this.field_h = 3;
          var4.field_j = 15658734;
          this.field_k = 15658734;
          var4.createStateStyle(0, (byte) -115).setTextColor(-7695, 15658734).setFrameSprites(ArchiveNetworkClient.createOnePixelBorderFrame(8947848, false, 7829367, 10066329), true);
          var4.createStateStyle(1, (byte) -90).setFrameSprites(ArchiveNetworkClient.createOnePixelBorderFrame(11184810, false, 13421772, 10066329), true);
          var4.createStateStyle(3, (byte) -97).setFrameSprites(ArchiveNetworkClient.createOnePixelBorderFrame(8947848, false, 10066329, 7829367), true).setHorizontalContentOffset(1, -114).setVerticalContentOffset(1, -33);
          int var6 = -31 / ((param0 + 69) / 45);
          var5 = new RgbSprite[9];
          var17 = new ArgbSprite(32, 32);
          var19 = var17;
          for (var8_int = 0; var8_int < var19.field_B.length; var8_int++) {
            var17.field_B[var8_int] = 1077952576;
          }
          var5[4] = (RgbSprite) ((Object) var19);
          var4.createStateStyle(4, (byte) -115).setDrawBaseBeforeOverrides((byte) -110, true).setFrameSprites(var5, true);
          var4.createStateStyle(5, (byte) -86).setFrameSprites(RaiderSelectionWidget.buildSinglePixelFrameSprites(0, 65793, (byte) 123, 0, 0), true).setDrawBaseBeforeOverrides((byte) -116, true).setTextColor(-7695, -1);
          this.field_o = (WidgetRenderer) ((Object) var4);
          var7 = new StateStyledWidget(var4, true);
          var7.field_f = 0;
          var8 = new StateStyledWidget(var4, true);
          var8.field_f = 0;
          var8.setSharedFrameSprites(FullscreenFocusCanvas.createCenterOnlyFrame((byte) -64, 8947848), 0);
          var8.createStateStyle(1, (byte) -107).setFrameSprites(FullscreenFocusCanvas.createCenterOnlyFrame((byte) -93, 11184810), true).setTextColor(-7695, 2236962);
          this.field_q = (WidgetRenderer) ((Object) new InsetIconLabelRenderer(param1, 2, 2, 16777215, -1, 5, 5, 15, 15, 4473924));
          discarded$0 = new DialControlRenderer(param1, 2, 2, 16777215, -1, 16777215, 16729156, 4473924);
          discarded$1 = new LinearSliderRenderer(param1, 16777215, -1, 125269879, 4473924, 3, 268435455);
          var9 = new StateStyledWidget();
          var18.copyStyleTo((byte) 126, var9);
          var9.createStateStyle(0, (byte) -99).setFrameSprites(ArchiveNetworkClient.createOnePixelBorderFrame(15658734, false, 10066329, 7829367), true).setTextColor(-7695, 1118481).setTextShadowColor(-1, 216);
          var9.createStateStyle(4, (byte) -91).setDrawBaseBeforeOverrides((byte) -111, true).setFrameSprites(var5, true);
          this.field_c = (WidgetRenderer) ((Object) var9);
          var10 = new RgbSprite[9];
          var10[4] = new RgbSprite(2, 1);
          var11 = new RgbSprite[9];
          var11[4] = new RgbSprite(1, 2);
          dupTemp$2 = var10[4];
          dupTemp$2.field_B = new int[]{6710886, 7829367};
          var11[4].field_B = new int[]{6710886, 7829367};
          var12 = new StateStyledWidget();
          var13 = new StateStyledWidget();
          var12.setFrameSpritesForState(0, var10, -116);
          var13.setFrameSpritesForState(0, var11, -116);
          var14 = new RgbSprite(7, 4);
          var14.field_B = new int[]{8947848, 8947848, 8947848, 13421772, 8947848, 8947848, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772};
          var15 = new StateStyledWidget(var4, true);
          var15.setContentSpriteForAllStates((byte) 47, var14.copy());
          var14.rotateClockwise();
          var15Lifetime1 = new StateStyledWidget(var4, true);
          var15Lifetime1.setContentSpriteForAllStates((byte) 47, var14.copy());
          var14.rotateClockwise();
          var15Lifetime2 = new StateStyledWidget(var4, true);
          var15Lifetime2.setContentSpriteForAllStates((byte) 47, var14.copy());
          var14.rotateClockwise();
          var20 = new StateStyledWidget(var4, true);
          var20.setContentSpriteForAllStates((byte) 47, var14);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "lh.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void fillThemeRectangleWithOpacity(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        SoftwareRasterizer.fillRectangleAlpha(param1, param2, param0, param6, param3, param5);
        if (param4 > -61) {
          this.drawThemeLine(-30, 77, 78, 91, 100, false);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_r = null;
        field_b = null;
        field_n = null;
        field_p = null;
        if (param0 > -54) {
          ClientWidgetTheme.clearStaticReferences(6);
        }
    }

    final void drawThemeLine(int param0, int param1, int param2, int param3, int param4, boolean param5) {
        SoftwareRasterizer.drawLine(param3, param2, param0, param1, param4);
        if (!param5) {
          this.field_s = true;
        }
    }

    private final void drawSingleLineTooltip(int param0, int param1, int param2, String param3) {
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
          var5_int = this.field_f.stringWidth(param3);
          var6 = this.field_f.field_N + this.field_f.field_E;
          var7 = param1;
          if (param2 != 28964) {
            return;
          }
          if (6 + (var7 + var5_int) > SoftwareRasterizer.field_i) {
            var7 = -var5_int + (SoftwareRasterizer.field_i - 6);
          }
          var8 = 32 - this.field_f.field_N + param0;
          if (6 + var6 + var8 > SoftwareRasterizer.field_c) {
            var8 = SoftwareRasterizer.field_c + (-var6 - 6);
          }
          SoftwareRasterizer.drawRectangleOutline(var7, var8, 6 + var5_int, 6 + var6, this.field_a);
          SoftwareRasterizer.fillRectangle(var7 + 1, var8 + 1, var5_int + 4, var6 + 4, this.field_j);
          this.field_f.drawString(param3, var7 + 3, this.field_f.field_N + var8 + 3, this.field_a, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("lh.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final void drawTooltip(String param0, int param1, int param2, int param3) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (this.field_s) {
            this.drawWrappedTooltip(param3, (byte) -81, param0, param2);
          } else {
            this.drawSingleLineTooltip(param2, param3, param1 - 6681922, param0);
          }
          if (param1 != 6710886) {
            field_r = (String) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("lh.G(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public ClientWidgetTheme() {
        this.field_s = true;
    }

    static {
        field_b = "<col=8B1717>Charge</col>";
        field_r = "Connection timed out. Please try using a different server.";
        field_t = 9;
        field_n = new String[]{"<%0> the Feared", "<%0> the Stalwart", "<%0> the Vengeful", "<%0> the Tyrant", "<%0>, Mistress of the Game"};
    }
}
