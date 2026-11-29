/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WidgetThemeAndTooltipStyle {
    static int[] field_f;
    WidgetRenderer field_k;
    int field_t;
    int field_u;
    WidgetRenderer field_j;
    WidgetRenderer field_h;
    WidgetRenderer field_e;
    private int field_n;
    int field_q;
    static MouseWheelInput field_l;
    int field_p;
    WidgetRenderer field_g;
    static LoginMethod field_o;
    int field_a;
    private boolean field_r;
    static int field_b;
    static String field_i;
    BitmapFont field_c;
    int field_m;
    static int[] field_s;
    int field_d;

    final void fillWidgetRectangleAlpha(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        if (param1 != 10066329) {
          return;
        }
        SoftwareRasterizer.fillRectangleAlpha(param6, param0, param2, param5, param4, param3);
    }

    final void drawWidgetLine(int param0, int param1, int param2, int param3, int param4, int param5) {
        if (param0 <= 73) {
          return;
        }
        SoftwareRasterizer.drawLine(param5, param4, param1, param2, param3);
    }

    private final void drawWrappedTooltip(String param0, boolean param1, int param2, int param3) {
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
        var15 = TrackController.field_F ? 1 : 0;
        try {
          var5_int = this.field_d + this.field_p;
          var6 = this.field_m + this.field_q;
          var7 = this.field_u;
          if (var7 == -1) {
            var7 = this.field_c.field_G + this.field_c.field_u;
          }
          var8 = SoftwareRasterizer.stride >> 2;
          var9 = this.field_c.stringWidth(param0);
          if (!param1) {
            this.field_g = (WidgetRenderer) null;
          }
          var10 = this.field_c.field_u + this.field_c.field_G;
          var11 = 1;
          if (var9 > var8 ||
            param0.indexOf("<br>") != -1) {
            if (null == IsaacRandom.field_g) {
              IsaacRandom.field_g = new String[16];
            }
            if (var9 > var8) {
              var13 = var9 / var8;
              var12 = var8 + (var9 % var8 + (var13 - 1)) / var13 * 2;
            } else {
              var12 = var8;
            }
            var11Lifetime1 = this.field_c.wrapText(param0, new int[]{var12}, IsaacRandom.field_g);
            var10 = var10 + (var11Lifetime1 - 1) * var7;
            var9 = 0;
            for (var13Lifetime2 = 0; var11Lifetime1 > var13Lifetime2; var13Lifetime2++) {
              var14 = this.field_c.stringWidth(IsaacRandom.field_g[var13Lifetime2]);
              if (var14 > var9) {
                var9 = var14;
              }
            }
          }
          var12 = param3;
          if (var9 + var12 + var5_int > SoftwareRasterizer.stride) {
            var12 = SoftwareRasterizer.stride + (-var9 - var5_int);
          }
          var13Lifetime1 = 32 + (-this.field_c.field_H + param2);
          if (var6 + var13Lifetime1 + var10 > SoftwareRasterizer.field_k) {
            var13Lifetime1 = -var6 - var10 + param2;
          }
          SoftwareRasterizer.drawRectangleOutline(var12, var13Lifetime1, var5_int + var9, var10 + var6, this.field_a);
          SoftwareRasterizer.fillRectangle(1 + var12, var13Lifetime1 + 1, var5_int + (var9 - 2), var10 + (var6 - 2), this.field_t);
          this.field_c.drawParagraph(param0, var12 + this.field_p, this.field_m + var13Lifetime1, var9, var10, this.field_n, -1, 0, 0, var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_30_0 = var5;
          stackIn_30_1 = new StringBuilder().append("rd.D(");
          if (param0 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void drawTooltip(byte param0, int param1, int param2, String param3) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (!this.field_r) {
            this.drawSingleLineTooltip(false, param1, param2, param3);
          } else {
            this.drawWrappedTooltip(param3, true, param2, param1);
          }
          if (param0 != -86) {
            this.field_n = -89;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("rd.J(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final static void acknowledgeQueuedValueRequest(int param0) {
        if (param0 != 1) {
          field_f = (int[]) null;
        }
        GameStringTable var1 = (GameStringTable) (LevelData.field_t.first(2));
        if (var1 == null) {
          GameKeyHandler.closeGameSocket((byte) 114);
          return;
        }
        BitPacketBuffer var2 = HyperlinkRenderer.field_a;
        var2.readInt((byte) 113);
        var2.readInt((byte) 113);
        var2.readInt((byte) 113);
        var2.readInt((byte) 113);
        var1.unlink(-33);
    }

    final static int parseIntInRadix(int param0, boolean param1, CharSequence param2, int param3) {
        int var8 = 0;
        int stackIn_40_0 = 0;
        RuntimeException stackIn_43_0 = null;
        StringBuilder stackIn_43_1 = null;
        String stackIn_44_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        var11 = TrackController.field_F ? 1 : 0;
        try {
          if (param3 >= 2 &&
            36 >= param3) {
            var4_int = 0;
            var5 = 0;
            var6 = 0;
            if (param0 != 8058) {
              field_o = (LoginMethod) null;
            }
            var7 = param2.length();
            for (var8 = 0; var7 > var8; var8++) {
              boolean decompiledFrameRemainder0 = true;
              var9 = param2.charAt(var8);
              if ((var8 == 0) &&
                (var9 == 45)) {
                var4_int = 1;
                decompiledFrameRemainder0 = false;
              }
              if ((decompiledFrameRemainder0) && (var8 != 0 || (var9 != 43 ||
                !param1))) {
                if (48 <= var9 &&
                  var9 <= 57) {
                  var9 -= 48;
                } else if (65 <= var9 &&
                  var9 <= 90) {
                  var9 -= 55;
                } else if (97 <= var9 &&
                  var9 <= 122) {
                  var9 -= 87;
                } else {
                  throw new NumberFormatException();
                }
                if (param3 <= var9) {
                  throw new NumberFormatException();
                }
                if (var4_int != 0) {
                  var9 = -var9;
                }
                var10 = param3 * var6 + var9;
                if (var6 != var10 / param3) {
                  throw new NumberFormatException();
                }
                var5 = 1;
                var6 = var10;
              }
            }
            if (var5 == 0) {
              throw new NumberFormatException();
            }
            stackIn_40_0 = var6;
            return stackIn_40_0;
          }
          throw new IllegalArgumentException("" + param3);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_43_0 = var4;
          stackIn_43_1 = new StringBuilder().append("rd.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_44_2 = "null";
          } else {
            stackIn_44_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_43_0), ((StringBuilder) (Object) stackIn_43_1).append(stackIn_44_2).append(',').append(param3).append(')').toString());
        }
    }

    private final void drawSingleLineTooltip(boolean param0, int param1, int param2, String param3) {
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        try {
          var5_int = this.field_c.stringWidth(param3);
          var6 = this.field_c.field_H + this.field_c.field_u;
          var7 = param1;
          if (SoftwareRasterizer.stride < 6 + (var7 + var5_int)) {
            var7 = -6 + (-var5_int + SoftwareRasterizer.stride);
          }
          var8 = param2 - (this.field_c.field_H - 32);
          if (6 + var6 + var8 > SoftwareRasterizer.field_k) {
            var8 = -var6 + SoftwareRasterizer.field_k - 6;
          }
          SoftwareRasterizer.drawRectangleOutline(var7, var8, var5_int + 6, 6 + var6, this.field_n);
          SoftwareRasterizer.fillRectangle(var7 + 1, 1 + var8, var5_int + 4, var6 + 4, this.field_t);
          if (param0) {
            field_l = (MouseWheelInput) null;
          }
          this.field_c.drawString(param3, var7 + 3, 3 + var8 + this.field_c.field_H, this.field_n, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("rd.F(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final void initializeDefaultWidgetTheme(int param0, BitmapFont param1) {
        DefaultTextWidgetRenderer var17 = null;
        StatefulWidgetTheme var4 = null;
        Sprite[] var5 = null;
        ArgbSprite var16 = null;
        ArgbSprite var18 = null;
        int var7_int = 0;
        StatefulWidgetTheme var6 = null;
        StatefulWidgetTheme var7 = null;
        RotarySelectorRenderer discarded$0 = null;
        SliderWidgetRenderer discarded$1 = null;
        StatefulWidgetTheme var8 = null;
        Sprite[] var9 = null;
        Sprite[] var10 = null;
        Sprite dupTemp$2 = null;
        StatefulWidgetTheme var11 = null;
        StatefulWidgetTheme var12 = null;
        Sprite var13 = null;
        StatefulWidgetTheme var14 = null;
        StatefulWidgetTheme var19 = null;
        int var15 = TrackController.field_F ? 1 : 0;
        StatefulWidgetTheme var14Lifetime1;
        StatefulWidgetTheme var14Lifetime2;
        try {
          var17 = new DefaultTextWidgetRenderer(param1, 2, 2, 2236962, 1, 1, 1, 2 + (param1.field_G + param1.field_u));
          var17.field_i = 16777215;
          this.field_k = (WidgetRenderer) ((Object) var17);
          var4 = new StatefulWidgetTheme();
          var17.copyStyleTo(-19397, var4);
          var4.field_j = 11711154;
          this.field_d = 3;
          this.field_a = 15658734;
          this.field_m = 3;
          this.field_n = 15658734;
          this.field_q = 3;
          this.field_c = param1;
          this.field_p = 3;
          var4.field_c = 15658734;
          this.field_t = 5592405;
          this.field_u = -1;
          var4.createStateStyle((byte) 118, 0).setTextColor(15658734, false).setFrameSprites(param0 ^ 13421731, CrossfadingMidiPcmStream.buildColoredWidgetSprites(8947848, 7829367, 10066329, param0 - 13421771));
          var4.createStateStyle((byte) 118, 1).setFrameSprites(param0 - 13421653, CrossfadingMidiPcmStream.buildColoredWidgetSprites(11184810, 13421772, 10066329, param0 ^ 13421773));
          var4.createStateStyle((byte) 118, 3).setFrameSprites(125, CrossfadingMidiPcmStream.buildColoredWidgetSprites(8947848, 10066329, 7829367, 1)).setHorizontalOffset(255, 1).setVerticalOffset((byte) 85, 1);
          var5 = new Sprite[9];
          var16 = new ArgbSprite(32, 32);
          var18 = var16;
          for (var7_int = 0; var7_int < var18.pixels.length; var7_int++) {
            var16.pixels[var7_int] = 1077952576;
          }
          var5[4] = (Sprite) ((Object) var18);
          var4.createStateStyle((byte) 118, 4).setFlushBeforeApply(true, 19749).setFrameSprites(param0 ^ 13421758, var5);
          var4.createStateStyle((byte) 118, 5).setFrameSprites(113, SpriteBackedWidgetStyle.buildBorderedPanelSprites(65793, 0, (byte) 116, 0, 0)).setFlushBeforeApply(true, 19749).setTextColor(-1, false);
          this.field_h = (WidgetRenderer) ((Object) var4);
          var6 = new StatefulWidgetTheme(var4, true);
          var6.field_f = 0;
          var7 = new StatefulWidgetTheme(var4, true);
          var7.field_f = 0;
          var7.setSharedFrameSprites(-75, GameApplet.createCenterOnlyFrameSprites((byte) 125, 8947848));
          var7.createStateStyle((byte) 118, 1).setFrameSprites(124, GameApplet.createCenterOnlyFrameSprites((byte) 121, 11184810)).setTextColor(2236962, false);
          this.field_j = (WidgetRenderer) ((Object) new CrossMarkCheckboxRenderer(param1, 2, 2, 16777215, -1, 5, 5, 15, 15, 4473924));
          discarded$0 = new RotarySelectorRenderer(param1, 2, 2, 16777215, -1, 16777215, 16729156, 4473924);
          discarded$1 = new SliderWidgetRenderer(param1, 16777215, -1, 125269879, 4473924, 3, 268435455);
          var8 = new StatefulWidgetTheme();
          var17.copyStyleTo(param0 - 13441169, var8);
          var8.createStateStyle((byte) 118, 0).setFrameSprites(112, CrossfadingMidiPcmStream.buildColoredWidgetSprites(15658734, 10066329, 7829367, 1)).setTextColor(1118481, false).setTextShadow(-1, 113);
          var8.createStateStyle((byte) 118, 4).setFlushBeforeApply(true, 19749).setFrameSprites(110, var5);
          this.field_e = (WidgetRenderer) ((Object) var8);
          var9 = new Sprite[9];
          var10 = new Sprite[9];
          var9[4] = new Sprite(2, 1);
          var10[4] = new Sprite(1, 2);
          dupTemp$2 = var9[4];
          dupTemp$2.pixels = new int[]{6710886, 7829367};
          var10[4].pixels = new int[]{6710886, 7829367};
          var11 = new StatefulWidgetTheme();
          var12 = new StatefulWidgetTheme();
          var11.setStateFrameSprites(0, var9, (byte) -33);
          var12.setStateFrameSprites(0, var10, (byte) -33);
          var13 = new Sprite(7, 4);
          var13.pixels = new int[]{8947848, 8947848, 8947848, 13421772, 8947848, 8947848, 8947848, 8947848, 8947848, 13421772, param0, 13421772, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772};
          var14 = new StatefulWidgetTheme(var4, true);
          var14.setSharedContentSprite(var13.copy(), -112);
          var13.rotateClockwise();
          var14Lifetime1 = new StatefulWidgetTheme(var4, true);
          var14Lifetime1.setSharedContentSprite(var13.copy(), param0 ^ -13421731);
          var13.rotateClockwise();
          var14Lifetime2 = new StatefulWidgetTheme(var4, true);
          var14Lifetime2.setSharedContentSprite(var13.copy(), -116);
          var13.rotateClockwise();
          var19 = new StatefulWidgetTheme(var4, true);
          var19.setSharedContentSprite(var13, -119);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "rd.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearWidgetThemeReferences(int param0) {
        field_f = null;
        field_s = null;
        if (param0 != 3) {
          WidgetThemeAndTooltipStyle.acknowledgeQueuedValueRequest(-15);
        }
        field_o = null;
        field_l = null;
        field_i = null;
    }

    final static void writeBytePairRequestPacket(PendingBytePairRequest param0, int param1, int param2) {
        BitPacketBuffer var3 = LevelView.field_C;
        var3.writeCipheredByte(param2, 7);
        var3.writeByte(param0.field_m, (byte) -89);
        if (param1 != 4) {
          return;
        }
        try {
          var3.writeByte(param0.field_k, (byte) -114);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "rd.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public WidgetThemeAndTooltipStyle() {
        this.field_r = true;
    }

    static {
        field_f = new int[]{1, 2, 3, 5, 2, 3, 5, 10, 1, 2, 3, 5, 3};
        field_o = new LoginMethod("email");
        field_s = new int[8192];
        field_i = "Discard";
    }
}
