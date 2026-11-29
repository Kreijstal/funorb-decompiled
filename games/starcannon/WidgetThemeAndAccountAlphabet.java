/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WidgetThemeAndAccountAlphabet {
    int field_u;
    int field_s;
    private int field_a;
    static String field_o;
    private boolean field_f;
    static String field_n;
    WidgetRenderer field_c;
    WidgetRenderer field_j;
    int field_r;
    WidgetRenderer field_d;
    static java.awt.Frame field_i;
    static int field_k;
    BitmapFont field_l;
    WidgetRenderer field_t;
    int field_b;
    static int field_e;
    static int field_q;
    int field_g;
    WidgetRenderer field_p;
    int field_m;
    int field_h;

    private final void drawWrappedTooltip(int param0, int param1, String param2, int param3) {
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
        var15 = StarCannon.field_A;
        try {
          var5_int = this.field_r + this.field_g;
          var6 = this.field_m + this.field_u;
          var7 = this.field_b;
          if (-1 == var7) {
            var7 = this.field_l.field_q + this.field_l.field_p;
          }
          var8 = SoftwareRasterizer.field_j >> 2;
          var9 = this.field_l.stringWidth(param2);
          var10 = this.field_l.field_q + this.field_l.field_p;
          var11 = 1;
          if (var9 > var8 ||
            param2.indexOf("<br>") != -1) {
            if (var8 < var9) {
              var13 = var9 / var8;
              var12 = (var9 % var8 - (-var13 + 1)) / var13 * 2 + var8;
            } else {
              var12 = var8;
            }
            if (null == EmailLoginCredentials.field_f) {
              EmailLoginCredentials.field_f = new String[16];
            }
            var11Lifetime1 = this.field_l.wrapText(param2, new int[]{var12}, EmailLoginCredentials.field_f);
            var10 = var10 + (var11Lifetime1 - 1) * var7;
            var9 = 0;
            for (var13Lifetime2 = 0; var13Lifetime2 < var11Lifetime1; var13Lifetime2++) {
              var14 = this.field_l.stringWidth(EmailLoginCredentials.field_f[var13Lifetime2]);
              if (var9 < var14) {
                var9 = var14;
              }
            }
          }
          var12 = param3;
          if (SoftwareRasterizer.field_j < var12 + var9 + var5_int) {
            var12 = SoftwareRasterizer.field_j - var9 - var5_int;
          }
          var13Lifetime1 = 32 + param1 - this.field_l.field_r;
          if (SoftwareRasterizer.field_f < var10 + var13Lifetime1 + var6) {
            var13Lifetime1 = -var10 + param1 - var6;
          }
          SoftwareRasterizer.drawRectangleOutline(var12, var13Lifetime1, var9 + var5_int, var6 + var10, this.field_h);
          SoftwareRasterizer.fillRectangle(1 + var12, var13Lifetime1 + 1, var5_int + (var9 - 2), param0 + (var6 + var10), this.field_s);
          this.field_l.drawParagraph(param2, var12 + this.field_r, var13Lifetime1 + this.field_u, var9, var10, this.field_a, -1, 0, 0, var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_29_0 = var5;
          stackIn_29_1 = new StringBuilder().append("sg.F(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param3).append(')').toString());
        }
    }

    final void fillWidgetRectangleAlpha(int param0, int param1, int param2, int param3, int param4, int param5, byte param6) {
        if (param6 != 113) {
          return;
        }
        SoftwareRasterizer.fillRectangleAlpha(param4, param2, param3, param5, param1, param0);
    }

    private final void drawSingleLineTooltip(int param0, boolean param1, String param2, int param3) {
        int var5_int = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        try {
          var5_int = this.field_l.stringWidth(param2);
          var6 = this.field_l.field_r + this.field_l.field_q;
          var7 = param0;
          if (SoftwareRasterizer.field_j < 6 + (var5_int + var7)) {
            var7 = -6 + (-var5_int + SoftwareRasterizer.field_j);
          }
          var8 = 32 + param3 - this.field_l.field_r;
          if (6 + (var8 + var6) > SoftwareRasterizer.field_f) {
            var8 = SoftwareRasterizer.field_f - var6 - 6;
          }
          if (!param1) {
            this.fillWidgetRectangleAlpha(-128, 24, -71, 13, 44, 91, (byte) -1);
          }
          SoftwareRasterizer.drawRectangleOutline(var7, var8, 6 + var5_int, var6 + 6, this.field_a);
          SoftwareRasterizer.fillRectangle(var7 + 1, var8 + 1, var5_int + 4, var6 + 4, this.field_s);
          this.field_l.drawString(param2, 3 + var7, 3 + (var8 + this.field_l.field_r), this.field_a, -1);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "sg.D(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final void drawWidgetLine(int param0, int param1, int param2, int param3, int param4, boolean param5) {
        if (param5) {
          this.field_f = false;
        }
        SoftwareRasterizer.drawLine(param1, param2, param4, param3, param0);
    }

    public static void clearStaticReferences(boolean param0) {
        field_o = null;
        field_n = null;
        if (param0) {
          return;
        }
        field_i = null;
    }

    final void drawTooltip(int param0, int param1, String param2, int param3) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (this.field_f) {
            this.drawWrappedTooltip(-2, param0, param2, param3);
          } else {
            this.drawSingleLineTooltip(param3, true, param2, param0);
          }
          if (param1 > -20) {
            this.field_a = 81;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("sg.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    final void initializeDefaultWidgetTheme(byte param0, BitmapFont param1) {
        DefaultTextWidgetRenderer var18 = null;
        StatefulWidgetTheme var4 = null;
        Sprite[] var5 = null;
        ArgbSprite var17 = null;
        ArgbSprite var19 = null;
        int var7_int = 0;
        StatefulWidgetTheme var6 = null;
        StatefulWidgetTheme var7 = null;
        RotarySelectorRenderer discarded$0 = null;
        SliderTrackRenderer discarded$1 = null;
        StatefulWidgetTheme var8 = null;
        Sprite[] var9 = null;
        Sprite[] var10 = null;
        Sprite dupTemp$2 = null;
        StatefulWidgetTheme var11 = null;
        StatefulWidgetTheme var12 = null;
        Sprite var13 = null;
        StatefulWidgetTheme var14 = null;
        StatefulWidgetTheme var20 = null;
        int var15 = StarCannon.field_A;
        StatefulWidgetTheme var14Lifetime1;
        StatefulWidgetTheme var14Lifetime2;
        try {
          var18 = new DefaultTextWidgetRenderer(param1, 2, 2, 2236962, 1, 1, 1, 2 + param1.field_q + param1.field_p);
          var18.field_c = 16777215;
          this.field_j = (WidgetRenderer) ((Object) var18);
          var4 = new StatefulWidgetTheme();
          var18.copyStyleTo(-68, var4);
          this.field_a = 15658734;
          this.field_g = 3;
          this.field_m = 3;
          this.field_s = 5592405;
          if (param0 < 102) {
            String var16 = (String) null;
            this.drawWrappedTooltip(-47, -18, (String) null, 92);
          }
          this.field_u = 3;
          this.field_h = 15658734;
          var4.field_m = 11711154;
          var4.field_j = 15658734;
          this.field_l = param1;
          this.field_b = -1;
          this.field_r = 3;
          var4.createStateStyle(0, (byte) -76).withTextColor(15658734, 2).setFrameSprites(RadialSelectorWidget.createBeveledButtonFrame(10066329, 22396, 7829367, 8947848), (byte) -74);
          var4.createStateStyle(1, (byte) -76).setFrameSprites(RadialSelectorWidget.createBeveledButtonFrame(10066329, 22396, 13421772, 11184810), (byte) -74);
          var4.createStateStyle(3, (byte) -76).setFrameSprites(RadialSelectorWidget.createBeveledButtonFrame(7829367, 22396, 10066329, 8947848), (byte) -74).setTextLeftInset(1, -86).setContentVerticalOffset(256, 1);
          var5 = new Sprite[9];
          var17 = new ArgbSprite(32, 32);
          var19 = var17;
          for (var7_int = 0; var7_int < var19.field_B.length; var7_int++) {
            var17.field_B[var7_int] = 1077952576;
          }
          var5[4] = (Sprite) ((Object) var19);
          var4.createStateStyle(4, (byte) -76).setFlushBeforeApply(-38, true).setFrameSprites(var5, (byte) -74);
          var4.createStateStyle(5, (byte) -76).setFrameSprites(RichTextWidget.createSolidFrameSprites(0, -25343, 0, 0, 65793), (byte) -74).setFlushBeforeApply(-52, true).withTextColor(-1, 2);
          this.field_d = (WidgetRenderer) ((Object) var4);
          var6 = new StatefulWidgetTheme(var4, true);
          var6.field_h = 0;
          var7 = new StatefulWidgetTheme(var4, true);
          var7.field_h = 0;
          var7.setSharedFrameSprites((byte) 68, HighscoreAndBackdropResources.createCenterOnlyFrameSprites(4477, 8947848));
          var7.createStateStyle(1, (byte) -76).setFrameSprites(HighscoreAndBackdropResources.createCenterOnlyFrameSprites(4477, 11184810), (byte) -74).withTextColor(2236962, 2);
          this.field_p = (WidgetRenderer) ((Object) new CheckBoxRenderer(param1, 2, 2, 16777215, -1, 5, 5, 15, 15, 4473924));
          discarded$0 = new RotarySelectorRenderer(param1, 2, 2, 16777215, -1, 16777215, 16729156, 4473924);
          discarded$1 = new SliderTrackRenderer(param1, 16777215, -1, 125269879, 4473924, 3, 268435455);
          var8 = new StatefulWidgetTheme();
          var18.copyStyleTo(-121, var8);
          var8.createStateStyle(0, (byte) -76).setFrameSprites(RadialSelectorWidget.createBeveledButtonFrame(7829367, 22396, 10066329, 15658734), (byte) -74).withTextColor(1118481, 2).withTextShadowColor((byte) -104, -1);
          var8.createStateStyle(4, (byte) -76).setFlushBeforeApply(-120, true).setFrameSprites(var5, (byte) -74);
          this.field_c = (WidgetRenderer) ((Object) var8);
          var9 = new Sprite[9];
          var10 = new Sprite[9];
          var9[4] = new Sprite(2, 1);
          var10[4] = new Sprite(1, 2);
          dupTemp$2 = var9[4];
          dupTemp$2.field_B = new int[]{6710886, 7829367};
          var10[4].field_B = new int[]{6710886, 7829367};
          var11 = new StatefulWidgetTheme();
          var12 = new StatefulWidgetTheme();
          var11.setStateFrameSprites(4, 0, var9);
          var12.setStateFrameSprites(4, 0, var10);
          var13 = new Sprite(7, 4);
          var13.field_B = new int[]{8947848, 8947848, 8947848, 13421772, 8947848, 8947848, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772};
          var14 = new StatefulWidgetTheme(var4, true);
          var14.setSharedContentSprite(-127, var13.copy());
          var13.rotateClockwise();
          var14Lifetime1 = new StatefulWidgetTheme(var4, true);
          var14Lifetime1.setSharedContentSprite(-118, var13.copy());
          var13.rotateClockwise();
          var14Lifetime2 = new StatefulWidgetTheme(var4, true);
          var14Lifetime2.setSharedContentSprite(-34, var13.copy());
          var13.rotateClockwise();
          var20 = new StatefulWidgetTheme(var4, true);
          var20.setSharedContentSprite(-85, var13);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "sg.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public WidgetThemeAndAccountAlphabet() {
        this.field_f = true;
    }

    static {
        field_o = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        field_n = null;
        field_q = 0;
    }
}
