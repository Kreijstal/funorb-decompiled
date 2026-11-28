/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WidgetTheme {
    WidgetRenderer field_l;
    int field_m;
    WidgetRenderer field_e;
    WidgetRenderer field_c;
    int field_o;
    int field_k;
    WidgetRenderer field_a;
    private boolean field_j;
    static int field_i;
    private int field_p;
    static boolean field_g;
    int field_h;
    WidgetRenderer field_b;
    int field_q;
    int field_n;
    int field_f;
    BitmapFont field_d;

    private final void drawWrappedTooltip(String param0, int param1, int param2, boolean param3) {
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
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
        var15 = Bounce.field_N;
        try {
          var5_int = this.field_f + this.field_k;
          var6 = this.field_h + this.field_o;
          var7 = this.field_n;
          if (var7 == -1) {
            var7 = this.field_d.field_s + this.field_d.field_x;
          }
          var8 = SoftwareRasterizer.field_e >> 2;
          var9 = this.field_d.stringWidth(param0);
          var10 = this.field_d.field_x + this.field_d.field_s;
          var11 = 1;
          if (var8 < var9 ||
            param0.indexOf("<br>") != -1) {
            if (IntrusiveNode.field_a == null) {
              IntrusiveNode.field_a = new String[16];
            }
            if (var9 <= var8) {
              var12 = var8;
            } else {
              var13 = var9 / var8;
              var12 = 2 * ((-1 + var13 + var9 % var8) / var13) + var8;
            }
            var11Lifetime1 = this.field_d.wrapText(param0, new int[]{var12}, IntrusiveNode.field_a);
            var10 = var10 + var7 * (var11Lifetime1 - 1);
            var9 = 0;
            for (var13Lifetime2 = 0; var11Lifetime1 > var13Lifetime2; var13Lifetime2++) {
              var14 = this.field_d.stringWidth(IntrusiveNode.field_a[var13Lifetime2]);
              if (var14 > var9) {
                var9 = var14;
              }
            }
          }
          var12 = param2;
          if (SoftwareRasterizer.field_e < var9 + (var12 + var5_int)) {
            var12 = -var9 + SoftwareRasterizer.field_e - var5_int;
          }
          var13Lifetime1 = param1 - this.field_d.field_F + 32;
          if (var6 + (var10 + var13Lifetime1) > SoftwareRasterizer.field_k) {
            var13Lifetime1 = param1 - (var10 + var6);
          }
          if (!param3) {
            var16 = (String) null;
            this.drawSingleLineTooltip((byte) 90, (String) null, -77, 113);
          }
          SoftwareRasterizer.drawRectangleOutline(var12, var13Lifetime1, var5_int + var9, var10 + var6, this.field_q);
          SoftwareRasterizer.fillRectangle(var12 + 1, 1 + var13Lifetime1, -2 + var5_int + var9, -2 + (var10 + var6), this.field_m);
          this.field_d.drawParagraph(param0, this.field_k + var12, this.field_o + var13Lifetime1, var9, var10, this.field_p, -1, 0, 0, var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_31_0 = var5;
          stackIn_31_1 = new StringBuilder().append("fe.E(");
          if (param0 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void drawLine(int param0, int param1, int param2, boolean param3, int param4, int param5) {
        SoftwareRasterizer.drawLine(param0, param1, param4, param5, param2);
        if (param3) {
          this.field_e = (WidgetRenderer) null;
        }
    }

    final void drawTooltip(int param0, String param1, int param2, boolean param3) {
        RuntimeException var5 = null;
        BitmapFont var6 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!this.field_j) {
            this.drawSingleLineTooltip((byte) 121, param1, param2, param0);
          } else {
            this.drawWrappedTooltip(param1, param0, param2, param3);
          }
          if (param3) {
            return;
          }
          var6 = (BitmapFont) null;
          this.installDefaultPainters(87, (BitmapFont) null);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("fe.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final void drawSingleLineTooltip(byte param0, String param1, int param2, int param3) {
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        try {
          var5_int = this.field_d.stringWidth(param1);
          var6 = this.field_d.field_F + this.field_d.field_x;
          var7 = param2;
          if (SoftwareRasterizer.field_e < var5_int + var7 + 6) {
            var7 = -6 + SoftwareRasterizer.field_e - var5_int;
          }
          var9 = -45 % ((-17 - param0) / 47);
          var8 = 32 + (param3 - this.field_d.field_F);
          if (var8 + var6 + 6 > SoftwareRasterizer.field_k) {
            var8 = SoftwareRasterizer.field_k - var6 - 6;
          }
          SoftwareRasterizer.drawRectangleOutline(var7, var8, var5_int + 6, 6 + var6, this.field_p);
          SoftwareRasterizer.fillRectangle(var7 + 1, 1 + var8, var5_int + 4, var6 + 4, this.field_m);
          this.field_d.drawString(param1, 3 + var7, this.field_d.field_F + (3 + var8), this.field_p, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("fe.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void installDefaultPainters(int param0, BitmapFont param1) {
        DefaultTextWidgetRenderer var17 = null;
        LayeredButtonRenderer var4 = null;
        RgbSprite[] var5 = null;
        ArgbSprite var16 = null;
        ArgbSprite var18 = null;
        int var7_int = 0;
        LayeredButtonRenderer var6 = null;
        LayeredButtonRenderer var7 = null;
        DialWidgetRenderer discarded$0 = null;
        MarkerSliderRenderer discarded$1 = null;
        LayeredButtonRenderer var8 = null;
        RgbSprite[] var9 = null;
        RgbSprite[] var10 = null;
        RgbSprite dupTemp$2 = null;
        LayeredButtonRenderer var11 = null;
        LayeredButtonRenderer var12 = null;
        RgbSprite var13 = null;
        LayeredButtonRenderer var14 = null;
        LayeredButtonRenderer var19 = null;
        int var15 = Bounce.field_N;
        LayeredButtonRenderer var14Lifetime1;
        LayeredButtonRenderer var14Lifetime2;
        try {
          var17 = new DefaultTextWidgetRenderer(param1, 2, 2, 2236962, 1, 1, 1, param1.field_s + (param1.field_x + 2));
          this.field_c = (WidgetRenderer) ((Object) var17);
          var17.field_h = 16777215;
          var4 = new LayeredButtonRenderer();
          var17.copyStyleTo(var4, (byte) -122);
          this.field_d = param1;
          this.field_h = 3;
          this.field_m = 5592405;
          this.field_o = 3;
          var4.field_j = 15658734;
          this.field_p = 15658734;
          this.field_q = 15658734;
          this.field_n = -1;
          this.field_k = 3;
          var4.field_i = 11711154;
          this.field_f = 3;
          var4.createStateStyle(-1, 0).setTextColor(15658734, -2).setFrameSprites(TextLayout.createWidgetFrameSprites(8947848, 7829367, 78, 10066329), -1);
          var4.createStateStyle(-1, 1).setFrameSprites(TextLayout.createWidgetFrameSprites(11184810, 13421772, 73, 10066329), -1);
          var4.createStateStyle(param0 - 33, 3).setFrameSprites(TextLayout.createWidgetFrameSprites(8947848, 10066329, param0 ^ 78, 7829367), param0 - 33).setOffsetX((byte) 74, 1).setOffsetY(1, (byte) -54);
          var5 = new RgbSprite[9];
          var16 = new ArgbSprite(32, param0);
          var18 = var16;
          for (var7_int = 0; var18.field_v.length > var7_int; var7_int++) {
            var16.field_v[var7_int] = 1077952576;
          }
          var5[4] = (RgbSprite) ((Object) var18);
          var4.createStateStyle(-1, 4).setResetBeforeApplying(true, (byte) -118).setFrameSprites(var5, -1);
          var4.createStateStyle(-1, 5).setFrameSprites(BoundedRandomAccessFile.createBeveledPanelSprites(param0 ^ 18906, 0, 0, 0, 65793), -1).setResetBeforeApplying(true, (byte) -46).setTextColor(-1, param0 - 34);
          this.field_b = (WidgetRenderer) ((Object) var4);
          var6 = new LayeredButtonRenderer(var4, true);
          var6.field_d = 0;
          var7 = new LayeredButtonRenderer(var4, true);
          var7.field_d = 0;
          var7.setFrameSprites(param0 - 25, PanelSpriteFactory.createSolidCenterPanelSprites((byte) -67, 8947848));
          var7.createStateStyle(-1, 1).setFrameSprites(PanelSpriteFactory.createSolidCenterPanelSprites((byte) -63, 11184810), param0 ^ -33).setTextColor(2236962, param0 ^ -34);
          this.field_a = (WidgetRenderer) ((Object) new FlatCheckboxStyle(param1, 2, 2, 16777215, -1, 5, 5, 15, 15, 4473924));
          discarded$0 = new DialWidgetRenderer(param1, 2, 2, 16777215, -1, 16777215, 16729156, 4473924);
          discarded$1 = new MarkerSliderRenderer(param1, 16777215, -1, 125269879, 4473924, 3, 268435455);
          var8 = new LayeredButtonRenderer();
          var17.copyStyleTo(var8, (byte) -122);
          var8.createStateStyle(-1, 0).setFrameSprites(TextLayout.createWidgetFrameSprites(15658734, 10066329, 67, 7829367), -1).setTextColor(1118481, param0 ^ -34).setTextShadowColor(-1, (byte) -49);
          var8.createStateStyle(param0 ^ -33, 4).setResetBeforeApplying(true, (byte) -61).setFrameSprites(var5, -1);
          this.field_e = (WidgetRenderer) ((Object) var8);
          var9 = new RgbSprite[9];
          var9[4] = new RgbSprite(2, 1);
          var10 = new RgbSprite[9];
          var10[4] = new RgbSprite(1, 2);
          dupTemp$2 = var9[4];
          dupTemp$2.field_v = new int[]{6710886, 7829367};
          var10[4].field_v = new int[]{6710886, 7829367};
          var11 = new LayeredButtonRenderer();
          var12 = new LayeredButtonRenderer();
          var11.setStateFrameSprites(param0 - 25058, 0, var9);
          var12.setStateFrameSprites(-25026, 0, var10);
          var13 = new RgbSprite(7, 4);
          var13.field_v = new int[]{8947848, 8947848, 8947848, 13421772, 8947848, 8947848, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772};
          var14 = new LayeredButtonRenderer(var4, true);
          var14.setIcon(true, var13.copy());
          var13.rotateClockwise();
          var14Lifetime1 = new LayeredButtonRenderer(var4, true);
          var14Lifetime1.setIcon(true, var13.copy());
          var13.rotateClockwise();
          var14Lifetime2 = new LayeredButtonRenderer(var4, true);
          var14Lifetime2.setIcon(true, var13.copy());
          var13.rotateClockwise();
          var19 = new LayeredButtonRenderer(var4, true);
          var19.setIcon(true, var13);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "fe.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void fillRectangleAlpha(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        SoftwareRasterizer.fillRectangleAlpha(param5, param6, param4, param1, param2, param3);
        if (param0 != -1) {
          String var9 = (String) null;
          WidgetTheme.hasKnownPlayerName((String) null, (byte) 2);
        }
    }

    public WidgetTheme() {
        this.field_j = true;
    }

    final static boolean hasKnownPlayerName(String param0, byte param1) {
        RuntimeException var2 = null;
        boolean stackIn_5_0 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 < 123) {
            field_i = 109;
          }
          stackIn_5_0 = (ArchiveConnectionHandshake.findSocialListEntry(param0, true) != null);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("fe.G(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
    }
}
