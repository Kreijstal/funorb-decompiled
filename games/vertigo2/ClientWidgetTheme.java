/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientWidgetTheme {
    int field_a;
    int field_l;
    WidgetListener field_p;
    int field_b;
    int field_r;
    int field_d;
    WidgetListener field_g;
    private int field_j;
    int field_o;
    static IntrusiveDeque field_i;
    int field_m;
    static String field_f;
    BitmapFont field_n;
    WidgetListener field_c;
    static int field_e;
    private boolean field_k;
    WidgetListener field_h;
    WidgetListener field_q;

    private final void drawWrappedTooltip(String param0, int param1, byte param2, int param3) {
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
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
        int var16 = 0;
        int var12Lifetime1;
        int var14Lifetime1;
        int var14Lifetime2;
        var16 = Vertigo2.field_L ? 1 : 0;
        try {
          var5_int = this.field_l + this.field_m;
          var6 = this.field_r + this.field_a;
          var7 = this.field_o;
          if (var7 == -1) {
            var7 = this.field_n.field_z + this.field_n.field_M;
          }
          var10 = -33 / ((-35 - param2) / 50);
          var8 = SoftwareRasterizer.field_e >> 2;
          var9 = this.field_n.stringWidth(param0);
          var11 = this.field_n.field_M + this.field_n.field_z;
          var12 = 1;
          if (var9 > var8 ||
            param0.indexOf("<br>") != -1) {
            if (null == ThreeSliceButtonStyle.field_u) {
              ThreeSliceButtonStyle.field_u = new String[16];
            }
            if (var9 > var8) {
              var14 = var9 / var8;
              var13 = (-1 + var9 % var8 + var14) / var14 * 2 + var8;
            } else {
              var13 = var8;
            }
            var12Lifetime1 = this.field_n.wrapText(param0, new int[]{var13}, ThreeSliceButtonStyle.field_u);
            var11 = var11 + var7 * (-1 + var12Lifetime1);
            var9 = 0;
            for (var14Lifetime2 = 0; var14Lifetime2 < var12Lifetime1; var14Lifetime2++) {
              var15 = this.field_n.stringWidth(ThreeSliceButtonStyle.field_u[var14Lifetime2]);
              if (var9 < var15) {
                var9 = var15;
              }
            }
          }
          var13 = param1;
          if (var9 + var13 + var5_int > SoftwareRasterizer.field_e) {
            var13 = SoftwareRasterizer.field_e - var9 - var5_int;
          }
          var14Lifetime1 = 32 + (param3 - this.field_n.field_t);
          if (var14Lifetime1 + (var11 + var6) > SoftwareRasterizer.field_j) {
            var14Lifetime1 = -var6 - var11 + param3;
          }
          SoftwareRasterizer.drawRectangleOutline(var13, var14Lifetime1, var9 + var5_int, var11 + var6, this.field_b);
          SoftwareRasterizer.fillRectangle(1 + var13, 1 + var14Lifetime1, -2 + (var5_int + var9), var11 - (-var6 + 2), this.field_d);
          this.field_n.drawParagraph(param0, this.field_m + var13, this.field_r + var14Lifetime1, var9, var11, this.field_j, -1, 0, 0, var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_28_0 = var5;
          stackIn_28_1 = new StringBuilder().append("mc.H(");
          if (param0 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final void drawSingleLineTooltip(int param0, String param1, int param2, byte param3) {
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
          var5_int = this.field_n.stringWidth(param1);
          var6 = this.field_n.field_M + this.field_n.field_t;
          var7 = param0;
          if (param3 < 115) {
            this.field_p = (WidgetListener) null;
          }
          if (SoftwareRasterizer.field_e < var7 + (var5_int + 6)) {
            var7 = -var5_int + (SoftwareRasterizer.field_e - 6);
          }
          var8 = -this.field_n.field_t + param2 + 32;
          if (6 + var6 + var8 > SoftwareRasterizer.field_j) {
            var8 = -var6 + (SoftwareRasterizer.field_j - 6);
          }
          SoftwareRasterizer.drawRectangleOutline(var7, var8, 6 + var5_int, var6 + 6, this.field_j);
          SoftwareRasterizer.fillRectangle(var7 + 1, 1 + var8, 4 + var5_int, var6 + 4, this.field_d);
          this.field_n.drawString(param1, var7 + 3, this.field_n.field_t + var8 + 3, this.field_j, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_11_0 = var5;
          stackIn_11_1 = new StringBuilder().append("mc.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void resetStaticState(int param0) {
        field_f = null;
        field_i = null;
        if (param0 > -61) {
          field_e = 60;
        }
    }

    final void initializeDefaultWidgetTheme(BitmapFont param0, int param1) {
        DefaultTextWidgetRenderer var17 = null;
        StatefulWidgetRenderer var4 = null;
        Sprite[] var5 = null;
        ArgbSprite var16 = null;
        ArgbSprite var18 = null;
        int var7_int = 0;
        StatefulWidgetRenderer var6 = null;
        StatefulWidgetRenderer var7 = null;
        DialWidgetStyle discarded$0 = null;
        TickMarkSliderStyle discarded$1 = null;
        StatefulWidgetRenderer var8 = null;
        Sprite[] var9 = null;
        Sprite[] var10 = null;
        Sprite dupTemp$2 = null;
        StatefulWidgetRenderer var11 = null;
        StatefulWidgetRenderer var12 = null;
        Sprite var13 = null;
        StatefulWidgetRenderer var14 = null;
        StatefulWidgetRenderer var19 = null;
        int var15 = Vertigo2.field_L ? 1 : 0;
        StatefulWidgetRenderer var14Lifetime1;
        StatefulWidgetRenderer var14Lifetime2;
        try {
          var17 = new DefaultTextWidgetRenderer(param0, 2, 2, 2236962, 1, 1, 1, param0.field_M + (param0.field_z + 2));
          this.field_h = (WidgetListener) ((Object) var17);
          var17.field_e = 16777215;
          var4 = new StatefulWidgetRenderer();
          if (param1 != -2) {
            this.field_b = -17;
          }
          var17.copyStyleTo(16777215, var4);
          this.field_d = 5592405;
          this.field_o = -1;
          this.field_j = 15658734;
          this.field_r = 3;
          var4.field_a = 11711154;
          var4.field_p = 15658734;
          this.field_b = 15658734;
          this.field_m = 3;
          this.field_n = param0;
          this.field_l = 3;
          this.field_a = 3;
          var4.createWidgetStateAppearance(0, 6216).setTextColor((byte) -59, 15658734).setFrameSprites(-115, DomainValidationStatus.getCachedSpriteFrames(10066329, (byte) 75, 7829367, 8947848));
          var4.createWidgetStateAppearance(1, 6216).setFrameSprites(param1 - 115, DomainValidationStatus.getCachedSpriteFrames(10066329, (byte) 120, 13421772, 11184810));
          var4.createWidgetStateAppearance(3, 6216).setFrameSprites(-121, DomainValidationStatus.getCachedSpriteFrames(7829367, (byte) 77, 10066329, 8947848)).setHorizontalContentOffset(param1 ^ 32350, 1).setVerticalContentOffset(97, 1);
          var5 = new Sprite[9];
          var16 = new ArgbSprite(32, 32);
          var18 = var16;
          for (var7_int = 0; var7_int < var18.field_F.length; var7_int++) {
            var16.field_F[var7_int] = 1077952576;
          }
          var5[4] = (Sprite) ((Object) var18);
          var4.createWidgetStateAppearance(4, 6216).setApplyWidgetBounds(true, -107).setFrameSprites(param1 ^ 127, var5);
          var4.createWidgetStateAppearance(5, 6216).setFrameSprites(-114, MenuProjectionAndPointerState.createBeveledWidgetFrame(0, 65793, 0, param1 ^ -28292, 0)).setApplyWidgetBounds(true, param1 ^ 90).setTextColor((byte) -68, -1);
          this.field_p = (WidgetListener) ((Object) var4);
          var6 = new StatefulWidgetRenderer(var4, true);
          var6.field_m = 0;
          var7 = new StatefulWidgetRenderer(var4, true);
          var7.field_m = 0;
          var7.setFrameSpritesForAllStates(AnimatedMenuBackdrop.createSolidCenterNineSlice(-105, 8947848), (byte) 62);
          var7.createWidgetStateAppearance(1, 6216).setFrameSprites(-124, AnimatedMenuBackdrop.createSolidCenterNineSlice(-115, 11184810)).setTextColor((byte) -105, 2236962);
          this.field_g = (WidgetListener) ((Object) new CheckboxLabelStyle(param0, 2, 2, 16777215, -1, 5, 5, 15, 15, 4473924));
          discarded$0 = new DialWidgetStyle(param0, 2, 2, 16777215, -1, 16777215, 16729156, 4473924);
          discarded$1 = new TickMarkSliderStyle(param0, 16777215, -1, 125269879, 4473924, 3, 268435455);
          var8 = new StatefulWidgetRenderer();
          var17.copyStyleTo(16777215, var8);
          var8.createWidgetStateAppearance(0, param1 + 6218).setFrameSprites(param1 - 119, DomainValidationStatus.getCachedSpriteFrames(7829367, (byte) 118, 10066329, 15658734)).setTextColor((byte) -57, 1118481).setTextShadowColor(-1, -101);
          var8.createWidgetStateAppearance(4, 6216).setApplyWidgetBounds(true, param1 - 91).setFrameSprites(-117, var5);
          this.field_c = (WidgetListener) ((Object) var8);
          var9 = new Sprite[9];
          var10 = new Sprite[9];
          var9[4] = new Sprite(2, 1);
          var10[4] = new Sprite(1, 2);
          dupTemp$2 = var9[4];
          dupTemp$2.field_F = new int[]{6710886, 7829367};
          var10[4].field_F = new int[]{6710886, 7829367};
          var11 = new StatefulWidgetRenderer();
          var12 = new StatefulWidgetRenderer();
          var11.setWidgetStateFrameSprites(0, var9, false);
          var12.setWidgetStateFrameSprites(0, var10, false);
          var13 = new Sprite(7, 4);
          var13.field_F = new int[]{8947848, 8947848, 8947848, 13421772, 8947848, 8947848, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772};
          var14 = new StatefulWidgetRenderer(var4, true);
          var14.setIconForAllWidgetStates((byte) 73, var13.copy());
          var13.rotateClockwise();
          var14Lifetime1 = new StatefulWidgetRenderer(var4, true);
          var14Lifetime1.setIconForAllWidgetStates((byte) -90, var13.copy());
          var13.rotateClockwise();
          var14Lifetime2 = new StatefulWidgetRenderer(var4, true);
          var14Lifetime2.setIconForAllWidgetStates((byte) -87, var13.copy());
          var13.rotateClockwise();
          var19 = new StatefulWidgetRenderer(var4, true);
          var19.setIconForAllWidgetStates((byte) 44, var13);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "mc.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void fillTranslucentRectangle(int param0, byte param1, int param2, int param3, int param4, int param5, int param6) {
        if (param1 > -68) {
          this.drawSolidLine(-70, 47, -40, -101, 33, 6);
        }
        SoftwareRasterizer.fillRectangleAlpha(param5, param2, param6, param0, param3, param4);
    }

    final void drawSolidLine(int param0, int param1, int param2, int param3, int param4, int param5) {
        SoftwareRasterizer.drawLine(param3, param4, param0, param1, param2);
        if (param5 < 79) {
          ClientWidgetTheme.createFirstDecodedIndexedSprite((byte) -78);
        }
    }

    final static IndexedSprite createFirstDecodedIndexedSprite(byte param0) {
        IndexedSprite var1 = new IndexedSprite(BirthDateChatEnableForm.field_M, DisplayNameSuggestionSupport.field_c, LobbyLayoutAndPacketState.field_a[0], SpriteOffsetsAndLobbyNotice.field_a[0], SpriteWidthsAndLobbySetup.field_c[0], CampaignScoreSubmission.field_w[0], SlopeMagnitudeTextureFilter.field_y[0], ChatHistoryAndClientUi.field_c);
        if (param0 != 9) {
          return (IndexedSprite) null;
        }
        FixedCapacityNodeCache.clearDecodedSpriteScratch((byte) 116);
        return var1;
    }

    final void drawTooltip(String param0, int param1, int param2, int param3) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (!this.field_k) {
            this.drawSingleLineTooltip(param2, param0, param3, (byte) 116);
          } else {
            this.drawWrappedTooltip(param0, param2, (byte) 100, param3);
          }
          if (param1 >= -1) {
            this.field_n = (BitmapFont) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("mc.A(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public ClientWidgetTheme() {
        this.field_k = true;
    }

    static {
        field_f = "<col=DE9200>time:</col> <%0>";
        field_i = new IntrusiveDeque();
    }
}
