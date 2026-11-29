/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class TooltipAndWidgetTheme {
    WidgetRenderer field_i;
    int field_s;
    private int field_o;
    BitmapFont field_g;
    int field_k;
    int field_n;
    WidgetRenderer field_f;
    WidgetRenderer field_a;
    static Random field_d;
    int field_q;
    static long field_j;
    int field_c;
    int field_t;
    WidgetRenderer field_h;
    private boolean field_p;
    static long field_l;
    int field_r;
    WidgetRenderer field_b;
    static int field_e;
    static IndexedSprite[] field_m;

    final void initializeWidgetTheme(int param0, BitmapFont param1) {
        int var7_int = 0;
        StatefulWidgetStyle var19 = null;
        int var15 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        DefaultTextWidgetRenderer var17 = new DefaultTextWidgetRenderer(param1, 2, 2, 2236962, 1, 1, 1, 2 + (param1.field_S + param1.field_x));
        var17.field_o = 16777215;
        this.field_i = (WidgetRenderer) ((Object) var17);
        StatefulWidgetStyle var4 = new StatefulWidgetStyle();
        var17.copyStyleTo(var4, -66);
        var4.field_b = 11711154;
        this.field_s = 3;
        this.field_o = 15658734;
        this.field_g = param1;
        this.field_r = 15658734;
        this.field_k = 5592405;
        var4.field_l = 15658734;
        this.field_q = -1;
        this.field_n = 3;
        this.field_c = 3;
        this.field_t = 3;
        var4.createAppearanceForState((byte) 63, 0).setTextColor(256, 15658734).setFrameSprites(ClientSocketSupport.createDefaultNineSliceFrame((byte) 126, 10066329, 7829367, 8947848), -61);
        var4.createAppearanceForState((byte) 112, 1).setFrameSprites(ClientSocketSupport.createDefaultNineSliceFrame((byte) 70, 10066329, 13421772, 11184810), -123);
        var4.createAppearanceForState((byte) 74, 3).setFrameSprites(ClientSocketSupport.createDefaultNineSliceFrame((byte) 98, 7829367, 10066329, 8947848), -87).setHorizontalContentOffset((byte) 92, 1).setVerticalContentOffset(-4130, 1);
        RgbSprite[] var5 = new RgbSprite[9];
        ArgbSprite var16 = new ArgbSprite(32, 32);
        ArgbSprite var18 = var16;
        for (var7_int = 0; var18.field_B.length > var7_int; var7_int++) {
          var16.field_B[var7_int] = 1077952576;
        }
        var5[4] = (RgbSprite) ((Object) var18);
        var4.createAppearanceForState((byte) 104, 4).setDrawBaseBeforeOverrides((byte) 125, true).setFrameSprites(var5, -111);
        var4.createAppearanceForState((byte) 124, 5).setFrameSprites(AlphaWidgetContainer.createBeveledNineSliceFrame((byte) 58, 0, 65793, 0, 0), -86).setDrawBaseBeforeOverrides((byte) 108, true).setTextColor(256, -1);
        this.field_b = (WidgetRenderer) ((Object) var4);
        StatefulWidgetStyle var6 = new StatefulWidgetStyle(var4, true);
        var6.field_p = 0;
        StatefulWidgetStyle var7 = new StatefulWidgetStyle(var4, true);
        var7.field_p = 0;
        var7.setSharedFrameSprites(0, DualLinkNode.buildSolidCenterFillFrame((byte) 121, 8947848));
        var7.createAppearanceForState((byte) 65, 1).setFrameSprites(DualLinkNode.buildSolidCenterFillFrame((byte) 121, 11184810), -87).setTextColor(256, 2236962);
        this.field_h = (WidgetRenderer) ((Object) new CheckboxPainter(param1, 2, 2, 16777215, -1, 5, 5, 15, 15, 4473924));
        DialPainter discarded$0 = new DialPainter(param1, 2, 2, 16777215, -1, 16777215, 16729156, 4473924);
        TickMarkSliderPainter discarded$1 = new TickMarkSliderPainter(param1, 16777215, -1, 125269879, 4473924, 3, 268435455);
        StatefulWidgetStyle var8 = new StatefulWidgetStyle();
        var17.copyStyleTo(var8, -54);
        var8.createAppearanceForState((byte) 69, 0).setFrameSprites(ClientSocketSupport.createDefaultNineSliceFrame((byte) 96, 7829367, 10066329, 15658734), -100).setTextColor(256, 1118481).setTextShadowColor(-1, 85);
        var8.createAppearanceForState((byte) 106, 4).setDrawBaseBeforeOverrides((byte) 117, true).setFrameSprites(var5, -63);
        this.field_f = (WidgetRenderer) ((Object) var8);
        RgbSprite[] var9 = new RgbSprite[9];
        var9[4] = new RgbSprite(2, 1);
        RgbSprite[] var10 = new RgbSprite[9];
        var10[4] = new RgbSprite(1, 2);
        RgbSprite dupTemp$2 = var9[4];
        dupTemp$2.field_B = new int[]{6710886, 7829367};
        var10[4].field_B = new int[]{6710886, 7829367};
        StatefulWidgetStyle var11 = new StatefulWidgetStyle();
        StatefulWidgetStyle var12 = new StatefulWidgetStyle();
        var11.setFrameSpritesForState(var9, 0, 120);
        var12.setFrameSpritesForState(var10, 0, 127);
        RgbSprite var13 = new RgbSprite(7, 4);
        var13.field_B = new int[]{8947848, 8947848, 8947848, 13421772, 8947848, 8947848, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772};
        StatefulWidgetStyle var14 = new StatefulWidgetStyle(var4, true);
        if (param0 <= 41) {
          return;
        }
        try {
          var14.setSharedContentSprite(-32680, var13.copy());
          var13.rotateClockwise();
          var14 = new StatefulWidgetStyle(var4, true);
          var14.setSharedContentSprite(-32680, var13.copy());
          var13.rotateClockwise();
          var14 = new StatefulWidgetStyle(var4, true);
          var14.setSharedContentSprite(-32680, var13.copy());
          var13.rotateClockwise();
          var19 = new StatefulWidgetStyle(var4, true);
          var19.setSharedContentSprite(-32680, var13);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "sf.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void fillUiRectangleAlpha(boolean param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        SoftwareRasterizer.fillRectangleAlpha(param6, param4, param2, param5, param1, param3);
        if (param0) {
          this.field_b = (WidgetRenderer) null;
        }
    }

    final void drawUiLine(byte param0, int param1, int param2, int param3, int param4, int param5) {
        SoftwareRasterizer.drawLine(param3, param5, param2, param1, param4);
        if (param0 != 95) {
          this.field_b = (WidgetRenderer) null;
        }
    }

    final void drawTooltip(int param0, String param1, int param2, int param3) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (this.field_p) {
            this.drawWrappedTooltip(param0, param3, param1, (byte) -1);
          } else {
            this.drawSingleLineTooltip(param3, (byte) -23, param0, param1);
          }
          if (param2 > -125) {
            this.field_c = -60;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("sf.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void resetStaticState(boolean param0) {
        if (param0) {
          field_j = -126L;
        }
        field_m = null;
        field_d = null;
    }

    private final void drawWrappedTooltip(int param0, int param1, String param2, byte param3) {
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
        int var16 = 0;
        int var12Lifetime1;
        int var14Lifetime1;
        int var14Lifetime2;
        var16 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var5_int = this.field_n + this.field_s;
          var6 = this.field_t + this.field_c;
          var7 = this.field_q;
          if (-1 == var7) {
            var7 = this.field_g.field_S + this.field_g.field_x;
          }
          var8 = SoftwareRasterizer.field_k >> 2;
          var9 = this.field_g.stringWidth(param2);
          var11 = 118 / ((param3 - 87) / 38);
          var10 = this.field_g.field_x + this.field_g.field_S;
          var12 = 1;
          if (var9 > var8 ||
            param2.indexOf("<br>") != -1) {
            if (var8 < var9) {
              var14 = var9 / var8;
              var13 = var8 + 2 * ((var9 % var8 + var14 - 1) / var14);
            } else {
              var13 = var8;
            }
            if (null == LoginMethod.field_b) {
              LoginMethod.field_b = new String[16];
            }
            var12Lifetime1 = this.field_g.wrapText(param2, new int[]{var13}, LoginMethod.field_b);
            var9 = 0;
            var10 = var10 + var7 * (-1 + var12Lifetime1);
            for (var14Lifetime2 = 0; var14Lifetime2 < var12Lifetime1; var14Lifetime2++) {
              var15 = this.field_g.stringWidth(LoginMethod.field_b[var14Lifetime2]);
              if (var15 > var9) {
                var9 = var15;
              }
            }
          }
          var13 = param1;
          if (SoftwareRasterizer.field_k < var13 + var9 + var5_int) {
            var13 = -var5_int + (SoftwareRasterizer.field_k - var9);
          }
          var14Lifetime1 = -this.field_g.field_L + param0 + 32;
          if (var6 + var10 + var14Lifetime1 > SoftwareRasterizer.field_c) {
            var14Lifetime1 = -var6 + param0 - var10;
          }
          SoftwareRasterizer.drawRectangleOutline(var13, var14Lifetime1, var5_int + var9, var10 + var6, this.field_r);
          SoftwareRasterizer.fillRectangle(1 + var13, 1 + var14Lifetime1, -2 + var9 + var5_int, var6 + (var10 - 2), this.field_k);
          this.field_g.drawParagraph(param2, this.field_s + var13, var14Lifetime1 + this.field_c, var9, var10, this.field_o, -1, 0, 0, var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_27_0 = var5;
          stackIn_27_1 = new StringBuilder().append("sf.I(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void handleHighscoreResponsePacket(byte param0) {
        int var8_int = 0;
        String[][] dupTemp$0 = null;
        long[][] dupTemp$1 = null;
        int[][] dupTemp$2 = null;
        int var19 = 0;
        int incrementValue$3 = 0;
        int incrementValue$4 = 0;
        int incrementValue$5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        long var4 = 0L;
        HighscoreTableRequest var4_ref_vb = null;
        int var5 = 0;
        HighscoreSubmissionRequest var6 = null;
        int var6_int = 0;
        int var7 = 0;
        String[][] var8 = null;
        String[][] var9 = null;
        long[][] var10 = null;
        int[][] var11 = null;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var20 = 0;
        String var21 = null;
        long var22 = 0L;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        BitPacketBuffer var27 = null;
        int var3Lifetime1;
        int var25Lifetime1;
        int var25Lifetime2;
        var26 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var27 = LabeledWidgetContainer.field_N;
          if (param0 != -4) {
            TooltipAndWidgetTheme.setPendingDialogAction(88, 112);
          }
          var2 = var27.readUnsignedByte(param0 + 31764);
          if (0 == var2) {
            var3 = var27.readUnsignedShort(param0 - 788751188);
            var4_ref_vb = (HighscoreTableRequest) (AchievementSubmission.field_i.beginForward(-11151));
            while (var4_ref_vb != null) {
              if (var4_ref_vb.field_i != var3) {
                var4_ref_vb = (HighscoreTableRequest) (AchievementSubmission.field_i.nextForward(0));
                continue;
              }
              break;
            }
            if (var4_ref_vb == null) {
              ClientSocketSupport.closeClientSocket((byte) 126);
              return;
            }
            var5 = var27.readUnsignedByte(31760);
            if (0 != var5) {
              var6_int = var4_ref_vb.field_h;
              QuickChatPhraseRepository.field_d[0].field_e = null;
              var7 = var4_ref_vb.field_m;
              QuickChatPhraseRepository.field_d[0].field_a = SecondaryNodeDequeIterator.field_d;
              QuickChatPhraseRepository.field_d[0].field_d = false;
              for (var8_int = 1; var5 > var8_int; var8_int++) {
                QuickChatPhraseRepository.field_d[var8_int].field_a = var27.readString((byte) -57);
                QuickChatPhraseRepository.field_d[var8_int].field_d = false;
                if (var27.readUnsignedByte(31760) == 1) {
                  QuickChatPhraseRepository.field_d[var8_int].field_e = var27.readString((byte) -64);
                } else {
                  QuickChatPhraseRepository.field_d[var8_int].field_e = null;
                }
              }
              dupTemp$0 = new String[3][var6_int];
              var4_ref_vb.field_p = dupTemp$0;
              var8 = dupTemp$0;
              var9 = new String[3][var6_int];
              dupTemp$1 = new long[3][var6_int];
              var4_ref_vb.field_j = dupTemp$1;
              var10 = dupTemp$1;
              dupTemp$2 = new int[3][var7 * var6_int];
              var4_ref_vb.field_t = dupTemp$2;
              var11 = dupTemp$2;
              var12 = 0;
              var13 = 0;
              var14 = 0;
              var15 = 0;
              var16 = 0;
              var17 = 0;
              var18 = var27.readUnsignedByte(31760);
              if (0 < var18) {
                for (var19 = 0; var19 < var18; var19++) {
                  var20 = var27.readUnsignedByte(31760);
                  var21 = QuickChatPhraseRepository.field_d[var20].field_a;
                  var22 = var27.readLong((byte) -53);
                  var24 = var27.position;
                  if (var19 < var6_int) {
                    var8[0][var12] = var21;
                    var9[0][var12] = QuickChatPhraseRepository.field_d[var20].field_e;
                    var10[0][var12] = var22;
                    var12++;
                    for (var25 = 0; var7 > var25; var25++) {
                      incrementValue$3 = var15;
                      var15++;
                      var11[0][incrementValue$3] = var27.readInt(-99);
                    }
                  }
                  if (var21 != null &&
                    IsaacRandom.matchesLocalDisplayName(6, var21)) {
                    var8[1][var13] = SecondaryNodeDequeIterator.field_d;
                    var9[1][var13] = null;
                    var10[1][var13] = var22;
                    var13++;
                    var27.position = var24;
                    for (var25Lifetime1 = 0; var7 > var25Lifetime1; var25Lifetime1++) {
                      incrementValue$4 = var16;
                      var16++;
                      var11[1][incrementValue$4] = var27.readInt(89);
                    }
                  }
                  if (var6_int > var14 &&
                    !QuickChatPhraseRepository.field_d[var20].field_d) {
                    QuickChatPhraseRepository.field_d[var20].field_d = true;
                    var8[2][var14] = var21;
                    var9[2][var14] = QuickChatPhraseRepository.field_d[var20].field_e;
                    var10[2][var14] = var22;
                    var27.position = var24;
                    var14++;
                    for (var25Lifetime2 = 0; var7 > var25Lifetime2; var25Lifetime2++) {
                      incrementValue$5 = var17;
                      var17++;
                      var11[2][incrementValue$5] = var27.readInt(-14);
                    }
                  }
                }
              }
            }
            var4_ref_vb.field_r = true;
            var4_ref_vb.unlink(param0 - 16171);
            return;
          }
          if (1 == var2) {
            var3Lifetime1 = var27.readUnsignedShort(-788751192);
            var4 = var27.readLong((byte) -53);
            var6 = (HighscoreSubmissionRequest) (LevelProjectile.field_h.beginForward(param0 ^ 11149));
            while (var6 != null) {
              if (var6.field_i != var3Lifetime1) {
                var6 = (HighscoreSubmissionRequest) (LevelProjectile.field_h.nextForward(param0 + 4));
                continue;
              }
              break;
            }
            if (var6 == null) {
              ClientSocketSupport.closeClientSocket((byte) 126);
              return;
            }
            var6.field_n = var4;
            var6.unlink(-16175);
            return;
          }
          ArchiveNetworkClient.reportClientError((Throwable) null, "HS1: " + ClientResourceFactories.formatInboundPacketDiagnostic(-71), param0 + 14);
          ClientSocketSupport.closeClientSocket((byte) 126);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var1), "sf.A(" + param0 + ')');
        }
    }

    private final void drawSingleLineTooltip(int param0, byte param1, int param2, String param3) {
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
          var5_int = this.field_g.stringWidth(param3);
          var6 = this.field_g.field_L + this.field_g.field_S;
          var7 = param0;
          if (SoftwareRasterizer.field_k < 6 + var7 + var5_int) {
            var7 = -var5_int + (SoftwareRasterizer.field_k - 6);
          }
          var8 = 32 - this.field_g.field_L + param2;
          if (6 + var8 + var6 > SoftwareRasterizer.field_c) {
            var8 = -6 + (-var6 + SoftwareRasterizer.field_c);
          }
          SoftwareRasterizer.drawRectangleOutline(var7, var8, var5_int + 6, var6 + 6, this.field_o);
          SoftwareRasterizer.fillRectangle(var7 + 1, var8 + 1, 4 + var5_int, 4 + var6, this.field_k);
          this.field_g.drawString(param3, 3 + var7, 3 + var8 + this.field_g.field_L, this.field_o, -1);
          if (param1 != -23) {
            this.field_t = -69;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_11_0 = var5;
          stackIn_11_1 = new StringBuilder().append("sf.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final static void setPendingDialogAction(int param0, int param1) {
        if (param1 != 11649) {
          TooltipAndWidgetTheme.setPendingDialogAction(118, -101);
        }
        IndexedSpriteState.field_b = param0;
    }

    public TooltipAndWidgetTheme() {
        this.field_p = true;
    }

    static {
        field_j = 0L;
        field_d = new Random(156L);
    }
}
