/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WidgetTheme {
    int field_b;
    int field_c;
    int field_h;
    WidgetRenderer field_a;
    int field_f;
    WidgetRenderer field_n;
    int field_e;
    static int field_m;
    WidgetRenderer field_i;
    private int field_l;
    int field_p;
    BitmapFont field_j;
    WidgetRenderer field_k;
    WidgetRenderer field_g;
    int field_d;
    private boolean field_o;

    private final void drawSingleLineTooltip(String param0, int param1, int param2, byte param3) {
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
          var5_int = this.field_j.stringWidth(param0);
          var6 = this.field_j.field_s + this.field_j.field_t;
          var7 = param2;
          if (6 + (var5_int + var7) > SoftwareRasterizer.field_j) {
            var7 = SoftwareRasterizer.field_j + (-var5_int - 6);
          }
          var8 = -this.field_j.field_s + param1 + 32;
          if (SoftwareRasterizer.field_d < 6 + (var8 + var6)) {
            var8 = -var6 + (SoftwareRasterizer.field_d - 6);
          }
          if (param3 != -41) {
            this.field_j = (BitmapFont) null;
          }
          SoftwareRasterizer.drawRectangleOutline(var7, var8, var5_int + 6, 6 + var6, this.field_l);
          SoftwareRasterizer.fillRectangle(1 + var7, var8 + 1, var5_int + 4, 4 + var6, this.field_c);
          this.field_j.drawString(param0, 3 + var7, this.field_j.field_s + var8 + 3, this.field_l, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_11_0 = var5;
          stackIn_11_1 = new StringBuilder().append("dq.C(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void initializeDefaultStyles(BitmapFont param0, byte param1) {
        DefaultTextWidgetRenderer var18 = null;
        StatefulWidgetRenderer var4 = null;
        Sprite[] var5 = null;
        ArgbSprite var17 = null;
        ArgbSprite var19 = null;
        int var7_int = 0;
        StatefulWidgetRenderer var6 = null;
        StatefulWidgetRenderer var7 = null;
        DialWidgetRenderer discarded$0 = null;
        SliderScaleRenderer discarded$1 = null;
        StatefulWidgetRenderer var8 = null;
        Sprite[] var9 = null;
        Sprite[] var10 = null;
        Sprite dupTemp$2 = null;
        StatefulWidgetRenderer var11 = null;
        StatefulWidgetRenderer var12 = null;
        Sprite var13 = null;
        StatefulWidgetRenderer var14 = null;
        StatefulWidgetRenderer var20 = null;
        int var15 = Torquing.field_u;
        StatefulWidgetRenderer var14Lifetime1;
        StatefulWidgetRenderer var14Lifetime2;
        try {
          var18 = new DefaultTextWidgetRenderer(param0, 2, 2, 2236962, 1, 1, 1, param0.field_t + param0.field_x + 2);
          this.field_n = (WidgetRenderer) ((Object) var18);
          var18.field_h = 16777215;
          var4 = new StatefulWidgetRenderer();
          var18.copyStyleTo(-97, var4);
          this.field_b = -1;
          var4.field_b = 11711154;
          this.field_l = 15658734;
          this.field_h = 3;
          var4.field_j = 15658734;
          this.field_j = param0;
          this.field_d = 3;
          this.field_f = 3;
          this.field_p = 3;
          this.field_e = 15658734;
          this.field_c = 5592405;
          var4.createStyleForState(0, 4).setTextColor((byte) 101, 15658734).setFrameSprites(-2, ScaledLine.createSolidNineSlice(10066329, 7829367, 8947848, (byte) -124));
          var4.createStyleForState(1, 4).setFrameSprites(-2, ScaledLine.createSolidNineSlice(10066329, 13421772, 11184810, (byte) -124));
          var4.createStyleForState(3, 4).setFrameSprites(-2, ScaledLine.createSolidNineSlice(7829367, 10066329, 8947848, (byte) -124)).setHorizontalOffset(1, (byte) -113).setVerticalOffset((byte) 123, 1);
          var5 = new Sprite[9];
          var17 = new ArgbSprite(32, 32);
          var19 = var17;
          for (var7_int = 0; var7_int < var19.field_y.length; var7_int++) {
            var17.field_y[var7_int] = 1077952576;
          }
          var5[4] = (Sprite) ((Object) var19);
          var4.createStyleForState(4, 4).setDrawBeforeApplying(-86, true).setFrameSprites(-2, var5);
          var4.createStyleForState(5, 4).setFrameSprites(-2, MouseInputHandler.createOnePixelBorderNineSlice(65793, 0, 0, 0, (byte) 82)).setDrawBeforeApplying(-121, true).setTextColor((byte) 126, -1);
          this.field_k = (WidgetRenderer) ((Object) var4);
          var6 = new StatefulWidgetRenderer(var4, true);
          var6.field_f = 0;
          var7 = new StatefulWidgetRenderer(var4, true);
          var7.field_f = 0;
          var7.setFrameSpritesForStates(0, ProxySocketConnector.createSolidCenterNineSliceSprites(true, 8947848));
          var7.createStyleForState(1, 4).setFrameSprites(-2, ProxySocketConnector.createSolidCenterNineSliceSprites(true, 11184810)).setTextColor((byte) 119, 2236962);
          this.field_i = (WidgetRenderer) ((Object) new CheckboxRenderer(param0, 2, 2, 16777215, -1, 5, 5, 15, 15, 4473924));
          discarded$0 = new DialWidgetRenderer(param0, 2, 2, 16777215, -1, 16777215, 16729156, 4473924);
          discarded$1 = new SliderScaleRenderer(param0, 16777215, -1, 125269879, 4473924, 3, 268435455);
          var8 = new StatefulWidgetRenderer();
          var18.copyStyleTo(109, var8);
          var8.createStyleForState(0, 4).setFrameSprites(-2, ScaledLine.createSolidNineSlice(7829367, 10066329, 15658734, (byte) -124)).setTextColor((byte) 126, 1118481).setTextShadowColor(-1, -26249);
          var8.createStyleForState(4, 4).setDrawBeforeApplying(-97, true).setFrameSprites(-2, var5);
          this.field_g = (WidgetRenderer) ((Object) var8);
          if (param1 > -115) {
            String var16 = (String) null;
            this.drawSingleLineTooltip((String) null, 11, 13, (byte) -16);
          }
          var9 = new Sprite[9];
          var10 = new Sprite[9];
          var9[4] = new Sprite(2, 1);
          var10[4] = new Sprite(1, 2);
          dupTemp$2 = var9[4];
          dupTemp$2.field_y = new int[]{6710886, 7829367};
          var10[4].field_y = new int[]{6710886, 7829367};
          var11 = new StatefulWidgetRenderer();
          var12 = new StatefulWidgetRenderer();
          var11.setFrameSpritesForState(var9, 0, (byte) 100);
          var12.setFrameSpritesForState(var10, 0, (byte) 116);
          var13 = new Sprite(7, 4);
          var13.field_y = new int[]{8947848, 8947848, 8947848, 13421772, 8947848, 8947848, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772};
          var14 = new StatefulWidgetRenderer(var4, true);
          var14.setIconForAllStates((byte) -57, var13.copy());
          var13.rotateClockwise();
          var14Lifetime1 = new StatefulWidgetRenderer(var4, true);
          var14Lifetime1.setIconForAllStates((byte) -57, var13.copy());
          var13.rotateClockwise();
          var14Lifetime2 = new StatefulWidgetRenderer(var4, true);
          var14Lifetime2.setIconForAllStates((byte) -57, var13.copy());
          var13.rotateClockwise();
          var20 = new StatefulWidgetRenderer(var4, true);
          var20.setIconForAllStates((byte) -57, var13);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "dq.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void drawTooltip(int param0, String param1, int param2, int param3) {
        int var5_int = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          var5_int = -61 / ((param3 - 17) / 57);
          if (this.field_o) {
            this.drawWrappedTooltip(param0, 0, param2, param1);
          } else {
            this.drawSingleLineTooltip(param1, param2, param0, (byte) -41);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_6_0 = var5;
          stackIn_6_1 = new StringBuilder().append("dq.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void fillThemedHighlight(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        SoftwareRasterizer.fillRectangleAlpha(param3, param5, param1, param2, param6, param4);
        if (param0 != 16777215) {
          String var9 = (String) null;
          this.drawWrappedTooltip(125, 88, -122, (String) null);
        }
    }

    final void drawThemeDivider(int param0, int param1, boolean param2, int param3, int param4, int param5) {
        SoftwareRasterizer.drawLine(param3, param0, param5, param1, param4);
        if (param2) {
          String var8 = (String) null;
          this.drawTooltip(62, (String) null, 56, 0);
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
        int var11Lifetime1;
        int var13Lifetime1;
        int var13Lifetime2;
        var15 = Torquing.field_u;
        try {
          var5_int = this.field_p + this.field_d;
          var6 = this.field_h + this.field_f;
          var7 = this.field_b;
          if (param1 == ~var7) {
            var7 = this.field_j.field_t + this.field_j.field_x;
          }
          var8 = SoftwareRasterizer.field_j >> 2;
          var9 = this.field_j.stringWidth(param3);
          var10 = this.field_j.field_x + this.field_j.field_t;
          var11 = 1;
          if (var8 < var9 ||
            param3.indexOf("<br>") != -1) {
            if (var9 <= var8) {
              var12 = var8;
            } else {
              var13 = var9 / var8;
              var12 = var8 + (-1 + var13 + var9 % var8) / var13 * 2;
            }
            if (null == PointerAndAccountState.field_e) {
              PointerAndAccountState.field_e = new String[16];
            }
            var11Lifetime1 = this.field_j.wrapText(param3, new int[]{var12}, PointerAndAccountState.field_e);
            var9 = 0;
            var10 = var10 + (var11Lifetime1 - 1) * var7;
            for (var13Lifetime2 = 0; var11Lifetime1 > var13Lifetime2; var13Lifetime2++) {
              var14 = this.field_j.stringWidth(PointerAndAccountState.field_e[var13Lifetime2]);
              if (var9 < var14) {
                var9 = var14;
              }
            }
          }
          var12 = param0;
          if (SoftwareRasterizer.field_j < var12 - (-var9 - var5_int)) {
            var12 = -var9 + (SoftwareRasterizer.field_j - var5_int);
          }
          var13Lifetime1 = -this.field_j.field_s + (param2 + 32);
          if (SoftwareRasterizer.field_d < var10 + (var13Lifetime1 + var6)) {
            var13Lifetime1 = -var6 + (param2 - var10);
          }
          SoftwareRasterizer.drawRectangleOutline(var12, var13Lifetime1, var9 + var5_int, var10 + var6, this.field_e);
          SoftwareRasterizer.fillRectangle(1 + var12, 1 + var13Lifetime1, -2 + var9 + var5_int, -2 + var6 + var10, this.field_c);
          this.field_j.drawParagraph(param3, var12 + this.field_d, this.field_h + var13Lifetime1, var9, var10, this.field_l, -1, 0, 0, var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_29_0 = var5;
          stackIn_29_1 = new StringBuilder().append("dq.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(')').toString());
        }
    }

    public WidgetTheme() {
        this.field_o = true;
    }

    static {
    }
}
