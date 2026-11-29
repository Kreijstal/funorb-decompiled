/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class UiTheme {
    static String field_n;
    private int field_a;
    WidgetRenderer field_u;
    static boolean field_o;
    static String field_q;
    private boolean field_b;
    WidgetRenderer field_m;
    WidgetRenderer field_w;
    int field_g;
    WidgetRenderer field_h;
    WidgetRenderer field_j;
    int field_c;
    int field_l;
    static String field_f;
    static int field_t;
    int field_p;
    BitmapFont field_i;
    static String field_r;
    static java.applet.Applet field_d;
    int field_s;
    int field_e;
    int field_v;
    static java.applet.Applet field_k;

    final static StartupLogoMesh decodePackedLogoMesh(int param0, CipherPacketBuffer param1) {
        int var7 = 0;
        StartupLogoMesh stackIn_13_0 = null;
        StartupLogoMesh stackIn_26_0 = null;
        RuntimeException stackIn_29_0 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        StartupLogoMesh var5 = null;
        int var6 = 0;
        int var8 = 0;
        var8 = Confined.field_J ? 1 : 0;
        try {
          var2_int = param1.readBits(8, param0 ^ 30035);
          if (var2_int > 0) {
            throw new IllegalStateException("" + var2_int);
          }
          var3 = DiskArchiveRequest.readBooleanBit(37, param1) ? 1 : 0;
          var4 = DiskArchiveRequest.readBooleanBit(-128, param1) ? 1 : 0;
          var5 = new StartupLogoMesh();
          var5.field_b = (short)param1.readBits(16, 0);
          var5.field_x = AccountTextValue.readPackedShortArray(param0 ^ 30035, param1, var5.field_x, 16);
          var5.field_v = AccountTextValue.readPackedShortArray(0, param1, var5.field_v, 16);
          var5.field_F = AccountTextValue.readPackedShortArray(0, param1, var5.field_F, 16);
          var5.field_w = (short)param1.readBits(16, 0);
          var5.field_z = AccountTextValue.readPackedShortArray(0, param1, var5.field_z, 16);
          var5.field_m = AccountTextValue.readPackedShortArray(param0 - 30035, param1, var5.field_m, 16);
          var5.field_J = AccountTextValue.readPackedShortArray(0, param1, var5.field_J, 16);
          if (var3 != 0) {
            var5.field_g = (short)param1.readBits(16, 0);
            var5.field_E = AccountTextValue.readPackedShortArray(0, param1, var5.field_E, 16);
            var5.field_y = AccountTextValue.readPackedShortArray(param0 ^ 30035, param1, var5.field_y, 16);
            var5.field_r = AccountTextValue.readPackedShortArray(0, param1, var5.field_r, 16);
            var5.field_j = AccountTextValue.readPackedShortArray(0, param1, var5.field_j, 16);
            var5.field_l = AccountTextValue.readPackedShortArray(0, param1, var5.field_l, 16);
            var5.field_o = AccountTextValue.readPackedShortArray(0, param1, var5.field_o, 16);
          }
          if (var4 != 0) {
            param1.readBits(16, 0);
            var5.field_h = AccountTextValue.readPackedShortArray(0, param1, var5.field_h, 16);
            var5.field_u = AccountTextValue.readPackedShortArray(param0 ^ 30035, param1, var5.field_u, 16);
            var5.field_k = AccountTextValue.readPackedShortArray(0, param1, var5.field_k, 16);
            var5.field_G = AccountTextValue.readPackedShortArray(0, param1, var5.field_G, 16);
            var5.field_C = AccountTextValue.readPackedShortArray(0, param1, var5.field_C, 16);
          }
          if (DiskArchiveRequest.readBooleanBit(-127, param1)) {
            var5.field_a = AccountTextValue.readPackedShortArray(param0 - 30035, param1, var5.field_a, 16);
          }
          if (param0 != 30035) {
            stackIn_13_0 = (StartupLogoMesh) null;
            return stackIn_13_0;
          }
          if (DiskArchiveRequest.readBooleanBit(119, param1)) {
            var5.field_P = DiskCacheWorker.readDeltaEncodedByteArray(var5.field_P, (byte) -126, param1, 16);
            var6 = 0;
            for (var7 = 0; var5.field_P.length > var7; var7++) {
              if ((var5.field_P[var7] & 255) > var6) {
                var6 = 255 & var5.field_P[var7];
              }
            }
            if (var6 == 0) {
              var5.field_P = null;
            } else {
              var5.field_A = (byte)(1 + var6);
            }
          }
          stackIn_26_0 = var5;
          return stackIn_26_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_29_0 = var2;
          stackIn_29_1 = new StringBuilder().append("kc.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(')').toString());
        }
    }

    final void buildDefaultWidgetStyles(boolean param0, BitmapFont param1) {
        DefaultTextWidgetRenderer var17 = null;
        StatefulWidgetStyle var4 = null;
        RgbSprite[] var5 = null;
        ArgbSprite var16 = null;
        ArgbSprite var18 = null;
        int var7_int = 0;
        StatefulWidgetStyle var6 = null;
        StatefulWidgetStyle var7 = null;
        DialWidgetRenderer discarded$0 = null;
        SliderRenderer discarded$1 = null;
        StatefulWidgetStyle var8 = null;
        RgbSprite[] var9 = null;
        RgbSprite[] var10 = null;
        RgbSprite dupTemp$2 = null;
        StatefulWidgetStyle var11 = null;
        StatefulWidgetStyle var12 = null;
        RgbSprite var13 = null;
        StatefulWidgetStyle var14 = null;
        StatefulWidgetStyle var19 = null;
        int var15 = Confined.field_J ? 1 : 0;
        StatefulWidgetStyle var14Lifetime1;
        StatefulWidgetStyle var14Lifetime2;
        try {
          var17 = new DefaultTextWidgetRenderer(param1, 2, 2, 2236962, 1, 1, 1, param1.field_C + param1.field_D + 2);
          this.field_m = (WidgetRenderer) ((Object) var17);
          var17.field_i = 16777215;
          var4 = new StatefulWidgetStyle();
          var17.copyStyleTo(param0, var4);
          this.field_v = 3;
          this.field_a = 15658734;
          this.field_e = 3;
          var4.field_m = 15658734;
          this.field_i = param1;
          this.field_p = 5592405;
          this.field_l = 3;
          var4.field_g = 11711154;
          this.field_g = 15658734;
          this.field_c = -1;
          this.field_s = 3;
          var4.createStateAppearance(0, -69).setTextColor(1918, 15658734).setFrameSprites(-1, SolidFrameFactory.createSolidOnePixelFrame(!param0 ? true : false, 8947848, 7829367, 10066329));
          var4.createStateAppearance(1, -57).setFrameSprites(-1, SolidFrameFactory.createSolidOnePixelFrame(!param0 ? true : false, 11184810, 13421772, 10066329));
          var4.createStateAppearance(3, -62).setFrameSprites(-1, SolidFrameFactory.createSolidOnePixelFrame(true, 8947848, 10066329, 7829367)).setHorizontalContentOffset(1, -2147483648).setVerticalContentOffset(1, -2);
          var5 = new RgbSprite[9];
          var16 = new ArgbSprite(32, 32);
          var18 = var16;
          for (var7_int = 0; var18.field_z.length > var7_int; var7_int++) {
            var16.field_z[var7_int] = 1077952576;
          }
          var5[4] = (RgbSprite) ((Object) var18);
          var4.createStateAppearance(4, -90).setPaintLayersSeparately(true, 0).setFrameSprites(-1, var5);
          var4.createStateAppearance(5, -97).setFrameSprites(-1, LoginCredentials.createThinBorderNineSlice(0, 0, 65793, (byte) 2, 0)).setPaintLayersSeparately(true, 0).setTextColor(1918, -1);
          this.field_h = (WidgetRenderer) ((Object) var4);
          var6 = new StatefulWidgetStyle(var4, true);
          var6.field_p = 0;
          var7 = new StatefulWidgetStyle(var4, true);
          var7.field_p = 0;
          var7.setSharedFrameSprites((byte) -86, ArchiveNetworkClient.createCenterOnlyNineSlice(8947848, (byte) 99));
          var7.createStateAppearance(1, -93).setFrameSprites(-1, ArchiveNetworkClient.createCenterOnlyNineSlice(11184810, (byte) 86)).setTextColor(1918, 2236962);
          this.field_j = (WidgetRenderer) ((Object) new CheckboxRenderer(param1, 2, 2, 16777215, -1, 5, 5, 15, 15, 4473924));
          discarded$0 = new DialWidgetRenderer(param1, 2, 2, 16777215, -1, 16777215, 16729156, 4473924);
          discarded$1 = new SliderRenderer(param1, 16777215, -1, 125269879, 4473924, 3, 268435455);
          var8 = new StatefulWidgetStyle();
          var17.copyStyleTo(false, var8);
          var8.createStateAppearance(0, -69).setFrameSprites(-1, SolidFrameFactory.createSolidOnePixelFrame(!param0 ? true : false, 15658734, 10066329, 7829367)).setTextColor(1918, 1118481).setTextShadowColor(-1, 97);
          var8.createStateAppearance(4, -106).setPaintLayersSeparately(true, 0).setFrameSprites(-1, var5);
          this.field_u = (WidgetRenderer) ((Object) var8);
          var9 = new RgbSprite[9];
          var10 = new RgbSprite[9];
          var9[4] = new RgbSprite(2, 1);
          var10[4] = new RgbSprite(1, 2);
          dupTemp$2 = var9[4];
          dupTemp$2.field_z = new int[]{6710886, 7829367};
          var10[4].field_z = new int[]{6710886, 7829367};
          var11 = new StatefulWidgetStyle();
          var12 = new StatefulWidgetStyle();
          var11.setStateFrameSprites((byte) -70, var9, 0);
          var12.setStateFrameSprites((byte) 69, var10, 0);
          var13 = new RgbSprite(7, 4);
          var13.field_z = new int[]{8947848, 8947848, 8947848, 13421772, 8947848, 8947848, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772};
          var14 = new StatefulWidgetStyle(var4, true);
          var14.setSharedContentSprite(-92, var13.copy());
          var13.rotateClockwise();
          var14Lifetime1 = new StatefulWidgetStyle(var4, true);
          var14Lifetime1.setSharedContentSprite(94, var13.copy());
          var13.rotateClockwise();
          var14Lifetime2 = new StatefulWidgetStyle(var4, true);
          var14Lifetime2.setSharedContentSprite(-75, var13.copy());
          var13.rotateClockwise();
          var19 = new StatefulWidgetStyle(var4, true);
          var19.setSharedContentSprite(-69, var13);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "kc.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void configureNoticeFrameStyle(int param0, int param1, NineSliceFrame param2, int param3) {
        try {
          CanvasAndOverlaySupport.field_a = param3;
          TunnelStarfield.field_d = param2;
          LoginFactoryAndRuntimeSupport.field_n = param1;
          if (param0 != 13421772) {
            NineSliceFrame var5 = (NineSliceFrame) null;
            UiTheme.configureNoticeFrameStyle(-114, -12, (NineSliceFrame) null, 16);
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "kc.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        field_k = null;
        field_n = null;
        if (param0 != 110) {
          return;
        }
        field_f = null;
        field_q = null;
        field_r = null;
    }

    final static DefaultTextWidgetRenderer getCachedListEntryStyle(byte param0) {
        int var1 = 0;
        int var1Lifetime1;
        if (StatefulWidgetStyle.field_y != null) {
          var1 = 9 / ((11 - param0) / 59);
          return StatefulWidgetStyle.field_y;
        }
        StatefulWidgetStyle.field_y = new DefaultTextWidgetRenderer(CheckboxWidget.field_Q, 20, 0, 0, 0, 11579568, -1, 0, 0, CheckboxWidget.field_Q.field_C, -1, 2147483647, true);
        var1Lifetime1 = 9 / ((11 - param0) / 59);
        return StatefulWidgetStyle.field_y;
    }

    private final void drawWrappedTooltip(int param0, String param1, int param2, int param3) {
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
        var15 = Confined.field_J ? 1 : 0;
        try {
          var5_int = this.field_s + this.field_v;
          var6 = this.field_l + this.field_e;
          var7 = this.field_c;
          if (var7 == -1) {
            var7 = this.field_i.field_C + this.field_i.field_D;
          }
          var8 = SoftwareRasterizer.field_g >> 2;
          var9 = this.field_i.stringWidth(param1);
          if (param3 != -9645) {
            return;
          }
          var10 = this.field_i.field_C + this.field_i.field_D;
          var11 = 1;
          if (var9 > var8 ||
            param1.indexOf("<br>") != -1) {
            if (TunnelMesh.field_l == null) {
              TunnelMesh.field_l = new String[16];
            }
            if (var9 <= var8) {
              var12 = var8;
            } else {
              var13 = var9 / var8;
              var12 = (-1 + var9 % var8 + var13) / var13 * 2 + var8;
            }
            var11Lifetime1 = this.field_i.wrapText(param1, new int[]{var12}, TunnelMesh.field_l);
            var10 = var10 + (-1 + var11Lifetime1) * var7;
            var9 = 0;
            for (var13Lifetime2 = 0; var11Lifetime1 > var13Lifetime2; var13Lifetime2++) {
              var14 = this.field_i.stringWidth(TunnelMesh.field_l[var13Lifetime2]);
              if (var14 > var9) {
                var9 = var14;
              }
            }
          }
          var12 = param2;
          if (SoftwareRasterizer.field_g < var5_int + var12 + var9) {
            var12 = SoftwareRasterizer.field_g - var9 - var5_int;
          }
          var13Lifetime1 = -this.field_i.field_y + (param0 + 32);
          if (SoftwareRasterizer.field_l < var6 + (var10 + var13Lifetime1)) {
            var13Lifetime1 = param0 - var10 - var6;
          }
          SoftwareRasterizer.drawRectangleOutline(var12, var13Lifetime1, var5_int + var9, var10 + var6, this.field_g);
          SoftwareRasterizer.fillRectangle(var12 + 1, 1 + var13Lifetime1, -2 + var5_int + var9, -2 + var10 + var6, this.field_p);
          this.field_i.drawParagraph(param1, var12 + this.field_v, var13Lifetime1 + this.field_e, var9, var10, this.field_a, -1, 0, 0, var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_30_0 = var5;
          stackIn_30_1 = new StringBuilder().append("kc.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void drawTooltip(String param0, byte param1, int param2, int param3) {
        RuntimeException var5 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 <= 0) {
            return;
          }
          if (!this.field_b) {
            this.drawSingleLineTooltip(param3, param0, -6, param2);
            return;
          }
          this.drawWrappedTooltip(param3, param0, param2, -9645);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("kc.K(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void fillUiRectangleAlpha(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        SoftwareRasterizer.fillRectangleAlpha(param0, param1, param4, param5, param6, param2);
        if (param3 < 16) {
          this.field_w = (WidgetRenderer) null;
        }
    }

    final void drawUiLine(int param0, int param1, int param2, int param3, byte param4, int param5) {
        if (param4 < -42) {
          SoftwareRasterizer.drawLine(param3, param1, param0, param2, param5);
          return;
        }
        this.field_h = (WidgetRenderer) null;
        SoftwareRasterizer.drawLine(param3, param1, param0, param2, param5);
    }

    private final void drawSingleLineTooltip(int param0, String param1, int param2, int param3) {
        int var5_int = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        try {
          var5_int = this.field_i.stringWidth(param1);
          var6 = this.field_i.field_y + this.field_i.field_D;
          var7 = param3;
          if (!(SoftwareRasterizer.field_g >= 6 + var7 + var5_int)) {
            var7 = -var5_int + (SoftwareRasterizer.field_g - 6);
          }
          var8 = -this.field_i.field_y + (param0 + 32);
          if (6 + var8 + var6 > SoftwareRasterizer.field_l) {
            var8 = -6 + (-var6 + SoftwareRasterizer.field_l);
          }
          SoftwareRasterizer.drawRectangleOutline(var7, var8, var5_int - param2, var6 + 6, this.field_a);
          SoftwareRasterizer.fillRectangle(var7 + 1, 1 + var8, 4 + var5_int, 4 + var6, this.field_p);
          this.field_i.drawString(param1, 3 + var7, var8 + (3 + this.field_i.field_y), this.field_a, -1);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "kc.G(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    public UiTheme() {
        this.field_b = true;
    }

    final static void drawPowerUpIcon(boolean param0, int param1, int param2, int param3) {
        int var4 = (int)(HudAndOverlayLayoutResources.field_e[param2] * 48.0 + 0.5);
        int var5 = -var4 + 48 >> 1;
        if ((1 << param2 & 50087) != 0) {
          SoundCache.field_i[param2].drawScaledAdditive(param3 + var5, param1 + var5, var4, var4, 256);
          TunnelEntity.field_w[HighscoresRequest.field_r >> 1 & 15].drawScaledAdditive(param3, param1, 48, 48, 256);
          if (param0) {
            field_k = (java.applet.Applet) null;
            return;
          }
          return;
        }
        SoundCache.field_i[param2].drawScaled(param3 + var5, param1 + var5, var4, var4);
        TunnelEntity.field_w[HighscoresRequest.field_r >> 1 & 15].drawScaledAdditive(param3, param1, 48, 48, 256);
        if (param0) {
          field_k = (java.applet.Applet) null;
          return;
        }
    }

    final static void queueEntityHudMessage(String param0, TunnelEntity param1, int param2, boolean param3) {
        BinaryBitmapFont stackIn_7_0 = null;
        int stackIn_10_0 = 0;
        int stackIn_13_0 = 0;
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        RuntimeException decompiledCaughtException = null;
        BinaryBitmapFont var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        TunnelCamera var8 = null;
        double var9 = 0.0;
        double var11 = 0.0;
        double var13 = 0.0;
        double var15 = 0.0;
        double var17 = 0.0;
        double var19 = 0.0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        TunnelEntity var24 = null;
        BinaryBitmapFont var25 = null;
        var23 = Confined.field_J ? 1 : 0;
        try {
          AccountFormAndClientSupport.field_d[HudMessagesAndGuestAction.field_a] = param0;
          if (param3) {
            ProgressPromptAndTextSupport.field_a = ProgressPromptAndTextSupport.field_a | 1 << HudMessagesAndGuestAction.field_a;
          } else {
            ProgressPromptAndTextSupport.field_a = ProgressPromptAndTextSupport.field_a & ~(1 << HudMessagesAndGuestAction.field_a);
          }
          if (param3) {
            stackIn_7_0 = TunnelCamera.field_I;
          } else {
            stackIn_7_0 = WidgetAppearance.field_a;
          }
          var25 = stackIn_7_0;
          var4 = var25;
          stackIn_10_0 = (!param3) ? 16 : 32;
          var5 = stackIn_10_0;
          stackIn_13_0 = (!param3) ? 12 : 24;
          var6 = stackIn_13_0;
          var7 = var25.stringWidth(param0) >> 1;
          var8 = HighscoresRequest.field_v.field_m;
          var8.updateEffectiveViewOrigin(10959);
          var9 = -var8.field_T + param1.field_E;
          var11 = -var8.field_L + param1.field_t;
          var13 = param1.field_D - var8.field_O;
          if (param2 < 115) {
            var24 = (TunnelEntity) null;
            UiTheme.queueEntityHudMessage((String) null, (TunnelEntity) null, 53, false);
          }
          var15 = var8.field_R * var9 + var8.field_ab * var11 + var8.field_M * var13;
          var17 = var9 * var8.field_V + var11 * var8.field_U + var13 * var8.field_F;
          var19 = var13 * var8.field_N + (var8.field_H * var11 + var8.field_P * var9);
          if (var19 >= 0.15) {
            var21 = (int)(var15 / var19 * 640.0) + 320;
            var22 = (int)(var17 / var19 * 640.0) + 188;
            if (var21 < var7 + 4) {
              var21 = 4 + var7;
            } else {
              if (-var7 + 636 < var21) {
                var21 = 636 - var7;
              }
            }
            if (var22 >= 4 + var5) {
              if (var22 > 372) {
                var22 = 372;
              }
            } else {
              var22 = var5 + 4;
            }
            var21 = var21 - var7;
            TextLayout.field_d[HudMessagesAndGuestAction.field_a] = var21;
            var22 = var22 - (var5 - var6);
            HudAndOverlayLayoutResources.field_g[HudMessagesAndGuestAction.field_a] = var22 << 4;
          } else {
            TextLayout.field_d[HudMessagesAndGuestAction.field_a] = 320;
            HudAndOverlayLayoutResources.field_g[HudMessagesAndGuestAction.field_a] = 3008;
          }
          CollisionAndPreferenceSupport.field_a[HudMessagesAndGuestAction.field_a] = 0;
          HudMessagesAndGuestAction.field_a = (1 + HudMessagesAndGuestAction.field_a) % 10;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_31_0 = var4_ref;
          stackIn_31_1 = new StringBuilder().append("kc.C(");
          if (param0 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          stackIn_34_1 = ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',');
          if (param1 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_q = "END";
        field_r = "X";
        field_t = 50;
    }
}
