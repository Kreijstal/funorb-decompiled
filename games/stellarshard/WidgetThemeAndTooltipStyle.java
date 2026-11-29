/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WidgetThemeAndTooltipStyle {
    WidgetRenderer field_r;
    private boolean field_a;
    WidgetRenderer field_u;
    int field_c;
    static LoginCredentialKind field_s;
    int field_i;
    int field_l;
    private int field_n;
    static String[] field_m;
    WidgetRenderer field_b;
    int field_e;
    static String field_k;
    WidgetRenderer field_j;
    WidgetRenderer field_d;
    int field_o;
    static int[] field_f;
    int field_p;
    BitmapFont field_g;
    static String[] field_t;
    static String field_h;
    int field_q;

    final void fillWidgetRectangleAlpha(int param0, int param1, int param2, int param3, int param4, int param5, byte param6) {
        if (param6 < 64) {
          this.field_j = (WidgetRenderer) null;
        }
        SoftwareRasterizer.fillRectangleAlpha(param0, param3, param5, param4, param1, param2);
    }

    private final void drawWrappedTooltip(int param0, String param1, int param2, int param3) {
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
        var15 = stellarshard.field_B;
        try {
          var5_int = this.field_l + this.field_o;
          if (param2 <= 29) {
            return;
          }
          var6 = this.field_e + this.field_c;
          var7 = this.field_q;
          if (var7 == -1) {
            var7 = this.field_g.field_N + this.field_g.field_r;
          }
          var8 = SoftwareRasterizer.field_i >> 2;
          var9 = this.field_g.stringWidth(param1);
          var10 = this.field_g.field_N + this.field_g.field_r;
          var11 = 1;
          if (var8 < var9 ||
            param1.indexOf("<br>") != -1) {
            if (null == HighscorePlayerInfo.field_b) {
              HighscorePlayerInfo.field_b = new String[16];
            }
            if (var9 > var8) {
              var13 = var9 / var8;
              var12 = 2 * ((-1 + (var9 % var8 + var13)) / var13) + var8;
            } else {
              var12 = var8;
            }
            var11Lifetime1 = this.field_g.wrapText(param1, new int[]{var12}, HighscorePlayerInfo.field_b);
            var9 = 0;
            var10 = var10 + (var11Lifetime1 - 1) * var7;
            for (var13Lifetime2 = 0; var13Lifetime2 < var11Lifetime1; var13Lifetime2++) {
              var14 = this.field_g.stringWidth(HighscorePlayerInfo.field_b[var13Lifetime2]);
              if (var14 > var9) {
                var9 = var14;
              }
            }
          }
          var12 = param0;
          if (var5_int + (var9 + var12) > SoftwareRasterizer.field_i) {
            var12 = -var9 + SoftwareRasterizer.field_i - var5_int;
          }
          var13Lifetime1 = 32 + (-this.field_g.field_x + param3);
          if (SoftwareRasterizer.field_b < var6 + (var13Lifetime1 + var10)) {
            var13Lifetime1 = -var6 + param3 - var10;
          }
          SoftwareRasterizer.drawRectangleOutline(var12, var13Lifetime1, var9 + var5_int, var10 + var6, this.field_i);
          SoftwareRasterizer.fillRectangle(1 + var12, var13Lifetime1 + 1, -2 + (var9 + var5_int), -2 + var6 + var10, this.field_p);
          this.field_g.drawParagraph(param1, this.field_l + var12, var13Lifetime1 + this.field_c, var9, var10, this.field_n, -1, 0, 0, var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_29_0 = var5;
          stackIn_29_1 = new StringBuilder().append("hc.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void drawWidgetLine(int param0, int param1, int param2, int param3, int param4, int param5) {
        SoftwareRasterizer.drawLine(param4, param1, param3, param5, param0);
        if (param2 != 10066329) {
          BitmapFont var8 = (BitmapFont) null;
          this.initializeDefaultWidgetTheme(-79, (BitmapFont) null);
        }
    }

    private final void drawSingleLineTooltip(byte param0, String param1, int param2, int param3) {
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
          if (param0 >= -83) {
            WidgetThemeAndTooltipStyle.clearStaticReferences(92);
          }
          var5_int = this.field_g.stringWidth(param1);
          var6 = this.field_g.field_r + this.field_g.field_x;
          var7 = param3;
          if (SoftwareRasterizer.field_i < 6 + var7 + var5_int) {
            var7 = -var5_int + (SoftwareRasterizer.field_i - 6);
          }
          var8 = 32 + (param2 - this.field_g.field_x);
          if (SoftwareRasterizer.field_b < var8 + var6 + 6) {
            var8 = -6 + (-var6 + SoftwareRasterizer.field_b);
          }
          SoftwareRasterizer.drawRectangleOutline(var7, var8, var5_int + 6, 6 + var6, this.field_n);
          SoftwareRasterizer.fillRectangle(1 + var7, 1 + var8, 4 + var5_int, var6 + 4, this.field_p);
          this.field_g.drawString(param1, var7 + 3, 3 + (var8 + this.field_g.field_x), this.field_n, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_11_0 = var5;
          stackIn_11_1 = new StringBuilder().append("hc.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void initializeAccountInterface(ResourceArchive param0, ResourceArchive param1, ResourceArchive param2, boolean param3, byte param4) {
        try {
          SecondaryNodeQueue.field_f = RankingRowSorter.createAccountNameValidationResult("", -47);
          SecondaryNodeQueue.field_f.setValidationResponse(false, true);
          BufferedSocket.loadCommonUiResources(param0, param2, param1, (byte) -108);
          int var5_int = 37 % ((param4 + 36) / 42);
          LoginInterfaceSupport.initializeLoginInterface(4);
          DiskArchiveRequest.field_E = AccountFlowDefaults.field_a;
          IndexedSpriteState.field_l = AccountFlowDefaults.field_a;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "hc.E(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    final void drawTooltip(String param0, int param1, int param2, byte param3) {
        String var6 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (this.field_a) {
            this.drawWrappedTooltip(param2, param0, 63, param1);
          } else {
            this.drawSingleLineTooltip((byte) -95, param0, param1, param2);
          }
          if (param3 < 126) {
            var6 = (String) null;
            this.drawWrappedTooltip(-31, (String) null, -105, 118);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("hc.B(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void initializeDefaultWidgetTheme(int param0, BitmapFont param1) {
        DefaultTextWidgetRenderer var17 = null;
        StatefulSpriteWidgetRenderer var4 = null;
        Sprite[] var5 = null;
        ArgbSprite var16 = null;
        ArgbSprite var18 = null;
        int var7_int = 0;
        StatefulSpriteWidgetRenderer var6 = null;
        StatefulSpriteWidgetRenderer var7 = null;
        DialRenderer discarded$0 = null;
        SliderRenderer discarded$1 = null;
        StatefulSpriteWidgetRenderer var8 = null;
        Sprite[] var9 = null;
        Sprite[] var10 = null;
        Sprite dupTemp$2 = null;
        StatefulSpriteWidgetRenderer var11 = null;
        StatefulSpriteWidgetRenderer var12 = null;
        Sprite var13 = null;
        StatefulSpriteWidgetRenderer var14 = null;
        StatefulSpriteWidgetRenderer var19 = null;
        int var15 = stellarshard.field_B;
        StatefulSpriteWidgetRenderer var14Lifetime1;
        StatefulSpriteWidgetRenderer var14Lifetime2;
        try {
          var17 = new DefaultTextWidgetRenderer(param1, 2, 2, 2236962, 1, param0, 1, param1.field_N - (-param1.field_r - 2));
          this.field_r = (WidgetRenderer) ((Object) var17);
          var17.field_i = 16777215;
          var4 = new StatefulSpriteWidgetRenderer();
          var17.copyStyleTo(var4, (byte) -34);
          this.field_n = 15658734;
          this.field_c = 3;
          this.field_p = 5592405;
          this.field_g = param1;
          this.field_o = 3;
          this.field_l = 3;
          var4.field_o = 11711154;
          this.field_i = 15658734;
          this.field_q = -1;
          var4.field_n = 15658734;
          this.field_e = 3;
          var4.createStateStyle((byte) 119, 0).setTextColor(param0 ^ -2, 15658734).setFrameSprites((byte) 102, Base37DisplayNameDecoder.createWidgetBevelSprites(7829367, 10066329, 8947848, -17768));
          var4.createStateStyle((byte) 10, 1).setFrameSprites((byte) 104, Base37DisplayNameDecoder.createWidgetBevelSprites(13421772, 10066329, 11184810, -17768));
          var4.createStateStyle((byte) 115, 3).setFrameSprites((byte) 100, Base37DisplayNameDecoder.createWidgetBevelSprites(10066329, 7829367, 8947848, -17768)).setContentHorizontalOffset(1, false).setContentVerticalOffset(-2147483648, 1);
          var5 = new Sprite[9];
          var16 = new ArgbSprite(32, 32);
          var18 = var16;
          for (var7_int = 0; var18.field_z.length > var7_int; var7_int++) {
            var16.field_z[var7_int] = 1077952576;
          }
          var5[4] = (Sprite) ((Object) var18);
          var4.createStateStyle((byte) 116, 4).setReplaceUnderlyingStyle((byte) 126, true).setFrameSprites((byte) 120, var5);
          var4.createStateStyle((byte) -113, 5).setFrameSprites((byte) 120, FullscreenNoticeType.createPanelHighlightSprites(0, 0, 0, 65793, (byte) -80)).setReplaceUnderlyingStyle((byte) 124, true).setTextColor(-1, -1);
          this.field_b = (WidgetRenderer) ((Object) var4);
          var6 = new StatefulSpriteWidgetRenderer(var4, true);
          var6.field_h = 0;
          var7 = new StatefulSpriteWidgetRenderer(var4, true);
          var7.field_h = 0;
          var7.setFrameSpritesForAllStates(-74, PendingProgressReply.createSolidCenterFrameSprites((byte) -121, 8947848));
          var7.createStateStyle((byte) 120, 1).setFrameSprites((byte) 89, PendingProgressReply.createSolidCenterFrameSprites((byte) -120, 11184810)).setTextColor(-1, 2236962);
          this.field_j = (WidgetRenderer) ((Object) new CheckboxRenderer(param1, 2, 2, 16777215, -1, 5, 5, 15, 15, 4473924));
          discarded$0 = new DialRenderer(param1, 2, 2, 16777215, -1, 16777215, 16729156, 4473924);
          discarded$1 = new SliderRenderer(param1, 16777215, -1, 125269879, 4473924, 3, 268435455);
          var8 = new StatefulSpriteWidgetRenderer();
          var17.copyStyleTo(var8, (byte) -34);
          var8.createStateStyle((byte) -104, 0).setFrameSprites((byte) 108, Base37DisplayNameDecoder.createWidgetBevelSprites(10066329, 7829367, 15658734, -17768)).setTextColor(-1, 1118481).setTextShadow(false, -1);
          var8.createStateStyle((byte) 115, 4).setReplaceUnderlyingStyle((byte) 124, true).setFrameSprites((byte) 110, var5);
          this.field_d = (WidgetRenderer) ((Object) var8);
          var9 = new Sprite[9];
          var9[4] = new Sprite(2, 1);
          var10 = new Sprite[9];
          var10[4] = new Sprite(1, 2);
          dupTemp$2 = var9[4];
          dupTemp$2.field_z = new int[]{6710886, 7829367};
          var10[4].field_z = new int[]{6710886, 7829367};
          var11 = new StatefulSpriteWidgetRenderer();
          var12 = new StatefulSpriteWidgetRenderer();
          var11.setStateFrameSprites(0, -72, var9);
          var12.setStateFrameSprites(0, param0 - 56, var10);
          var13 = new Sprite(7, 4);
          var13.field_z = new int[]{8947848, 8947848, 8947848, 13421772, 8947848, 8947848, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772};
          var14 = new StatefulSpriteWidgetRenderer(var4, true);
          var14.setContentSpriteForAllStates(true, var13.copy());
          var13.rotateClockwise();
          var14Lifetime1 = new StatefulSpriteWidgetRenderer(var4, true);
          var14Lifetime1.setContentSpriteForAllStates(true, var13.copy());
          var13.rotateClockwise();
          var14Lifetime2 = new StatefulSpriteWidgetRenderer(var4, true);
          var14Lifetime2.setContentSpriteForAllStates(true, var13.copy());
          var13.rotateClockwise();
          var19 = new StatefulSpriteWidgetRenderer(var4, true);
          var19.setContentSpriteForAllStates(true, var13);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "hc.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_h = null;
        if (param0 != 21215) {
          return;
        }
        field_f = null;
        field_t = null;
        field_s = null;
        field_m = null;
        field_k = null;
    }

    public WidgetThemeAndTooltipStyle() {
        this.field_a = true;
    }

    static {
        field_s = new LoginCredentialKind(3);
        field_m = new String[16];
        field_f = new int[8192];
        field_h = "Splits into 4";
        field_t = new String[]{"Complete 5 levels with super cannon", "Earn 1000 points in phoenix mode", "Complete 5 levels with the flame cannon", "Complete 5 levels with lightning gun", "Complete 5 levels with mega laser", "Collect all weapons in 1 sitting", "Reach level 10 picking up no shields", "Reach level 20 picking up no shields", "Reach level 10 from level 1", "Reach level 30 from level 1", "Reach level 50 from level 1", "Destroy 20 alien ships", "Destroy 10 alien spinners", "Collect 20 sensor ghosts in one game during Hallowe'en"};
        field_k = "Loading sound effects";
    }
}
