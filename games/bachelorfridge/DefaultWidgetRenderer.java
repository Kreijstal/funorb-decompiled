/*
 * Decompiled by CFR-JS 0.4.0.
 */
class DefaultWidgetRenderer implements WidgetRenderer, WidgetMetrics {
    int field_s;
    int field_k;
    int field_c;
    static int field_e;
    private int field_n;
    int field_p;
    static long field_a;
    int field_g;
    static UiComponent field_d;
    static int field_q;
    int field_r;
    static IndexedSprite field_b;
    int field_m;
    int field_j;
    private boolean field_o;
    int field_i;
    int field_f;
    static IndexedSprite field_h;
    BitmapFont field_l;

    public final int getTextOriginY(UiWidget param0, int param1, byte param2) {
        RuntimeException var4 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != -54) {
            this.field_p = 15;
          }
          stackIn_3_0 = this.getUnalignedTextOriginY(0, param1, param0, (byte) 105);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("gha.S(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    DefaultWidgetRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        this(param0, param1, param1, param2, param2, param3, param4, param5, param6, param7, -1, 2147483647, false);
    }

    public static void releaseStatics(byte param0) {
        field_b = null;
        field_h = null;
        if (param0 != -124) {
          return;
        }
        field_d = null;
    }

    private final int getUnalignedTextOriginX(byte param0, UiWidget param1, int param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = 26 / ((-59 - param0) / 47);
          stackIn_1_0 = param3 + (param1.x + param2) + (this.field_i + param1.field_m);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_4_0 = var5;
          stackIn_4_1 = new StringBuilder().append("gha.L(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final int getTextAreaHeight(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 8) {
            this.field_o = true;
          }
          stackIn_3_0 = -this.field_r + (param0.height - this.field_j);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("gha.O(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void drawTextWithDefaultStyle(UiWidget param0, int param1, int param2, int param3) {
        try {
          this.drawText(0, param2, -98, param3, param0, this.field_n, param1, this.field_k);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gha.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public final int getTextAreaWidth(UiWidget param0, boolean param1) {
        RuntimeException var3 = null;
        UiWidget var4 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            var4 = (UiWidget) null;
            this.drawText(101, 26, -25, 13, (UiWidget) null, 108, 37, -67);
          }
          stackIn_3_0 = -this.field_s - this.field_i + param0.width;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("gha.Q(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    public final TextLayout getTextLayout(UiWidget param0, boolean param1) {
        RuntimeException var3 = null;
        TextLayout stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            DefaultWidgetRenderer.setFridgeTutorialProgress(109, -23);
          }
          if (param0.field_j == null) {
            param0.field_j = (TextLayout) ((Object) new RichTextLayout());
          }
          if (this.field_o) {
            ((RichTextLayout) (param0.field_j)).layoutWrappedText(this.field_l, this.field_c, this.field_g, 99, this.resolveDisplayText(param0, 1), this.field_m, this.getTextAreaHeight(param0, 8), this.getTextAreaWidth(param0, false));
          } else {
            this.rebuildTextLayout(param0, 61);
          }
          stackIn_8_0 = param0.field_j;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("gha.J(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    public final int getFontLineHeight(int param0) {
        if (param0 == -30983) {
          return this.field_l.field_B + this.field_l.field_u;
        }
        UiWidget var3 = (UiWidget) null;
        this.findTextOffsetAtScreenPosition((UiWidget) null, -11, -27, -128, -64, (byte) 124);
        return this.field_l.field_B + this.field_l.field_u;
    }

    private final void rebuildTextLayout(UiWidget param0, int param1) {
        int discarded$0 = 0;
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        UiWidget var8 = null;
        int var6Lifetime1;
        var7 = BachelorFridge.field_y;
        try {
          if (param0.field_j == null) {
            param0.field_j = (TextLayout) ((Object) new RichTextLayout());
          }
          if (param1 <= 51) {
            var8 = (UiWidget) null;
            discarded$0 = this.getTextAreaHeight((UiWidget) null, 69);
          }
          var3_int = this.getTextAreaWidth(param0, false);
          var4 = this.getTextAreaHeight(param0, 8);
          var6 = this.field_g;
          if (var6 == 0) {
            var5 = this.field_l.field_u;
          } else {
            if (var6 == 2) {
              var5 = var4 - this.field_l.field_B;
            } else {
              if (var6 != 3 &&
                var6 != 1) {
              }
              var5 = (-this.field_l.field_B + (-this.field_l.field_u + var4) >> 1) + this.field_l.field_u;
            }
          }
          var6Lifetime1 = this.field_m;
          if (var6Lifetime1 != 0 &&
            var6Lifetime1 != 3) {
            if (var6Lifetime1 == 1) {
              if (!(param0.field_j instanceof RichTextLayout)) {
                return;
              }
              ((RichTextLayout) (param0.field_j)).layoutSingleLineCentered(var5, 1, this.field_l, this.resolveDisplayText(param0, 1), var3_int >> 1);
              return;
            }
            if (var6Lifetime1 != 2) {
              return;
            }
            if (!(param0.field_j instanceof RichTextLayout)) {
              return;
            }
            ((RichTextLayout) (param0.field_j)).layoutSingleLineRightAligned(this.field_l, this.resolveDisplayText(param0, 1), var5, var3_int, 2);
            return;
          }
          if (param0.field_j instanceof RichTextLayout) {
            ((RichTextLayout) (param0.field_j)).layoutSingleLineLeftAligned(0, this.resolveDisplayText(param0, 1), this.field_l, var5, 0);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_28_0 = var3;
          stackIn_28_1 = new StringBuilder().append("gha.V(");
          if (param0 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param1).append(')').toString());
        }
    }

    public final int getPreferredWidth(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -21928) {
            stackIn_2_0 = 33;
            return stackIn_2_0;
          }
          this.getTextLayout(param1, false);
          stackIn_4_0 = param1.field_j.getMaxLineRightX((byte) 127) + this.field_i + this.field_s;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("gha.R(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    public final int findTextOffsetAtScreenPosition(UiWidget param0, int param1, int param2, int param3, int param4, byte param5) {
        RuntimeException var7 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param5 > -62) {
            stackIn_2_0 = 23;
            return stackIn_2_0;
          }
          this.getTextLayout(param0, false);
          stackIn_4_0 = param0.field_j.getTextOffsetAt(-14017, param1 - this.getTextOriginY(param0, param3, (byte) -54), -this.getTextOriginX(param2, 0, param0) + param4);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_7_0 = var7;
          stackIn_7_1 = new StringBuilder().append("gha.I(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final void copyStyleTo(int param0, DefaultWidgetRenderer param1) {
        try {
          param1.field_i = this.field_i;
          param1.field_p = this.field_p;
          int var3_int = 127 % ((46 - param0) / 47);
          param1.field_k = this.field_k;
          param1.field_j = this.field_j;
          param1.field_r = this.field_r;
          param1.field_l = this.field_l;
          param1.field_n = this.field_n;
          param1.field_c = this.field_c;
          param1.field_g = this.field_g;
          param1.field_o = this.field_o;
          param1.field_f = this.field_f;
          param1.field_s = this.field_s;
          param1.field_m = this.field_m;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gha.P(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public final void paintCaret(byte param0, int param1, UiWidget param2, int param3, int param4) {
        RuntimeException var6 = null;
        int var7 = 0;
        TextLineMetrics var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        TextLayout var13 = null;
        TextLayout var14 = null;
        int stackIn_6_0 = 0;
        int stackIn_6_1 = 0;
        int stackIn_6_2 = 0;
        int stackIn_7_3;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 > -87) {
            return;
          }
          if (!param2.isFocused(1023)) {
            return;
          }
          var13 = this.getTextLayout(param2, false);
          var14 = var13;
          var7 = var14.getLineIndexForTextOffset(97, param3);
          var8 = var13.field_a[var7];
          var9 = var14.getXForTextOffset(param3, (byte) -99);
          var10 = this.getUnalignedTextOriginX((byte) 100, param2, param4, var9);
          var11 = this.getTextOriginY(param2, param1, (byte) -54) + Math.max(0, var8.field_c);
          stackIn_6_0 = this.getTextOriginY(param2, param1, (byte) -54);
          stackIn_6_1 = this.getTextAreaHeight(param2, 8);
          stackIn_6_2 = var8.field_d;
          if (var14.field_a.length <= var7 + 1) {
            stackIn_7_3 = var8.field_d;
          } else {
            stackIn_7_3 = var13.field_a[var7 + 1].field_c;
          }
          var12 = stackIn_6_0 + Math.min(stackIn_6_1, Math.min(stackIn_6_2, stackIn_7_3));
          DirectionalCreatureParticleTrail.pushAndIntersectRasterClip(param2.width + (param4 + param2.x), (byte) 114, param2.y + param1, param2.x + param4, param2.y + (param1 + param2.height));
          RemoveDefeatedCreatureEffect.field_i.drawThemeLine(var10, var10, var11, var12, this.field_p, 1);
          StartupArchiveState.restoreRasterState(82);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_11_0 = var6;
          stackIn_11_1 = new StringBuilder().append("gha.W(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static void registerBoardTileDefinitions(int param0) {
        NanoGameClock.registerBoardTileType(0, (byte) -101, -1, false, false, 0);
        NanoGameClock.registerBoardTileType(0, (byte) 113, 2, true, true, 6);
        NanoGameClock.registerBoardTileType(0, (byte) 126, 3, true, true, 7);
        NanoGameClock.registerBoardTileType(0, (byte) -44, 2, true, true, 8);
        NanoGameClock.registerBoardTileType(0, (byte) 127, 3, true, true, 9);
        NanoGameClock.registerBoardTileType(0, (byte) 114, 2, true, true, 10);
        NanoGameClock.registerBoardTileType(0, (byte) 125, 3, true, true, 11);
        NanoGameClock.registerBoardTileType(0, (byte) -91, 2, true, true, 12);
        NanoGameClock.registerBoardTileType(0, (byte) 115, 3, true, true, 13);
        NanoGameClock.registerBoardTileType(0, (byte) -78, 5, false, true, 14);
        NanoGameClock.registerBoardTileType(0, (byte) -70, 4, false, true, 15);
        NanoGameClock.registerBoardTileType(0, (byte) -60, 9, true, false, param0);
        NanoGameClock.registerBoardTileType(0, (byte) -40, 4, false, false, 17);
        NanoGameClock.registerBoardTileType(0, (byte) -83, 0, true, false, 18);
        NanoGameClock.registerBoardTileType(0, (byte) -114, -1, false, false, 19);
        NanoGameClock.registerBoardTileType(0, (byte) -4, 1, false, true, 20);
        NanoGameClock.registerBoardTileType(0, (byte) -60, 8, false, false, 21);
        NanoGameClock.registerBoardTileType(0, (byte) -5, 8, false, false, 22);
        NanoGameClock.registerBoardTileType(0, (byte) -67, 8, true, false, 23);
        NanoGameClock.registerBoardTileType(0, (byte) 121, 8, true, false, 24);
        NanoGameClock.registerBoardTileType(0, (byte) -77, 8, true, false, 25);
        NanoGameClock.registerBoardTileType(0, (byte) -82, 8, true, false, 26);
        NanoGameClock.registerBoardTileType(0, (byte) 116, 8, false, false, 27);
        NanoGameClock.registerBoardTileType(50, (byte) 122, 8, false, false, 28);
        NanoGameClock.registerBoardTileType(0, (byte) -121, 8, true, false, 29);
        NanoGameClock.registerBoardTileType(10, (byte) 113, 8, false, false, 30);
        NanoGameClock.registerBoardTileType(0, (byte) -104, 8, false, false, 31);
        NanoGameClock.registerBoardTileType(0, (byte) -106, 8, false, false, 32);
        NanoGameClock.registerBoardTileType(0, (byte) -80, 8, false, true, 33);
        NanoGameClock.registerBoardTileType(5, (byte) -42, 8, false, false, 34);
        NanoGameClock.registerBoardTileType(50, (byte) -37, 8, false, false, 35);
        NanoGameClock.registerBoardTileType(50, (byte) 119, 8, false, false, 36);
        NanoGameClock.registerBoardTileType(0, (byte) -105, 8, false, true, 37);
        NanoGameClock.registerBoardTileType(0, (byte) 118, 8, false, true, 38);
        NanoGameClock.registerBoardTileType(20, (byte) -55, -1, false, false, 39);
    }

    final static void setFridgeTutorialProgress(int param0, int param1) {
        CreatureBounceAnimation.field_m.field_g = param1;
        if (param0 != 8) {
          return;
        }
        IsaacRandom.writeTutorialProgressPacket(param1, (byte) -89);
    }

    private final void drawText(int param0, int param1, int param2, int param3, UiWidget param4, int param5, int param6, int param7) {
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var9_int = 0;
        RuntimeException var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var13Lifetime1;
        var14 = BachelorFridge.field_y;
        try {
          boolean decompiledFrameRemainder0 = true;
          DirectionalCreatureParticleTrail.pushAndIntersectRasterClip(param4.width + param3 + param4.x, (byte) 124, param6 + param4.y, param4.x + param3, param4.y + (param6 + param4.height));
          var9_int = 32 / ((-2 - param2) / 49);
          var10 = this.getTextAreaWidth(param4, false);
          var11 = this.getTextAreaHeight(param4, 8);
          if (this.field_o) {
            this.field_l.drawParagraph(this.resolveDisplayText(param4, 1), this.getUnalignedTextOriginX((byte) -110, param4, param3, param1), this.getUnalignedTextOriginY(param0, param6, param4, (byte) 110), var10, var11, param7, param5, this.field_m, this.field_g, this.field_c);
          } else {
            var13 = this.field_g;
            if (var13 != 0) {
              if (2 == var13) {
                var12 = -this.field_l.field_B + var11;
              } else {
                if (var13 != 3 &&
                  var13 == 1) {
                }
                var12 = this.field_l.field_u + (-this.field_l.field_B + (var11 - this.field_l.field_u) >> 1);
              }
            } else {
              var12 = this.field_l.field_u;
            }
            var13Lifetime1 = this.field_m;
            if (var13Lifetime1 != 0 &&
              var13Lifetime1 != 3) {
              if (1 == var13Lifetime1) {
                this.field_l.drawCentred(this.resolveDisplayText(param4, 1), (var10 >> 1) + this.getUnalignedTextOriginX((byte) 52, param4, param3, param1), var12 + this.getUnalignedTextOriginY(param0, param6, param4, (byte) -116), param7, param5);
              } else {
                if ((var13Lifetime1 == 2)) {
                  this.field_l.drawRightAligned(this.resolveDisplayText(param4, 1), this.getUnalignedTextOriginX((byte) 67, param4, param3, param1) + var10, this.getUnalignedTextOriginY(param0, param6, param4, (byte) -34) + var12, param7, param5);
                }
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              this.field_l.drawText(this.resolveDisplayText(param4, 1), this.getUnalignedTextOriginX((byte) 77, param4, param3, param1), this.getUnalignedTextOriginY(param0, param6, param4, (byte) 100) + var12, param7, param5);
            }
          }
          StartupArchiveState.restoreRasterState(105);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_27_0 = var9;
          stackIn_27_1 = new StringBuilder().append("gha.T(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(')').toString());
        }
    }

    public void paintWidget(int param0, UiWidget param1, int param2, int param3, boolean param4) {
        if (param2 != 32679) {
          return;
        }
        if (null == this.field_l) {
          return;
        }
        try {
          this.drawTextWithDefaultStyle(param1, param3, 0, param0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gha.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    public final int getTextOriginX(int param0, int param1, UiWidget param2) {
        int discarded$1 = 0;
        RuntimeException var4 = null;
        UiWidget var5 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 0) {
            var5 = (UiWidget) null;
            discarded$1 = this.getUnalignedTextOriginY(100, 106, (UiWidget) null, (byte) -115);
          }
          stackIn_3_0 = this.getUnalignedTextOriginX((byte) 72, param2, param0, 0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("gha.BA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    String resolveDisplayText(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        String stackIn_2_0 = null;
        String stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == 1) {
            stackIn_4_0 = param0.text;
            return stackIn_4_0;
          }
          stackIn_2_0 = (String) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("gha.K(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    public final void paintSelection(int param0, int param1, int param2, int param3, int param4, UiWidget param5) {
        int var12 = 0;
        int stackIn_15_0 = 0;
        int stackIn_20_0 = 0;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        TextLineMetrics var13 = null;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        TextLayout var17 = null;
        TextLayout var18 = null;
        var16 = BachelorFridge.field_y;
        try {
          if (param0 == param3) {
            return;
          }
          if (param1 != -17394) {
            this.field_o = false;
          }
          if (param5.isFocused(1023)) {
            var17 = this.getTextLayout(param5, false);
            var18 = var17;
            if (param0 >= param3) {
              var8 = param3;
              var9 = param0;
            } else {
              var9 = param3;
              var8 = param0;
            }
            var10 = var18.getLineIndexForTextOffset(param1 + 17520, var8);
            var11 = var18.getLineIndexForTextOffset(112, var9);
            DirectionalCreatureParticleTrail.pushAndIntersectRasterClip(param2 + param5.x + param5.width, (byte) 6, param5.y + param4, param2 + param5.x, param5.y + (param4 + param5.height));
            for (var12 = var10; var11 >= var12; var12++) {
              var13 = var17.field_a[var12];
              if (var10 == var12) {
                stackIn_15_0 = var18.getXForTextOffset(var8, (byte) -99);
              } else {
                stackIn_15_0 = var13.field_a[0];
              }
              var14 = stackIn_15_0;
              if (var11 != var12) {
                if (var13 != null) {
                  stackIn_20_0 = var13.field_a[var13.field_a.length - 1];
                } else {
                  stackIn_20_0 = 0;
                }
              } else {
                stackIn_20_0 = var18.getXForTextOffset(var9, (byte) -99);
              }
              var15 = stackIn_20_0;
              RemoveDefeatedCreatureEffect.field_i.fillThemeRectangleAlpha(this.field_f, var13.field_c + (param5.y + (param4 + this.field_j)) + param5.field_o, 27209, this.field_f >>> 24, var13.field_d, var15 - var14, this.getUnalignedTextOriginX((byte) -115, param5, param2, var14));
            }
            StartupArchiveState.restoreRasterState(param1 + 17462);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_25_0 = var7;
          stackIn_25_1 = new StringBuilder().append("gha.U(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    public final int getPreferredHeight(UiWidget param0, boolean param1) {
        RuntimeException var3 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.getTextLayout(param0, param1);
          stackIn_1_0 = param0.field_j.getLayoutHeight(false) + this.field_j + this.field_r;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_4_0 = var3;
          stackIn_4_1 = new StringBuilder().append("gha.AA(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(')').toString());
        }
    }

    protected DefaultWidgetRenderer() {
    }

    DefaultWidgetRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, boolean param12) {
        try {
          this.field_r = param4;
          this.field_j = param3;
          this.field_o = param12 ? true : false;
          this.field_p = param10;
          this.field_s = param2;
          this.field_n = param6;
          this.field_f = param11;
          this.field_g = param8;
          this.field_i = param1;
          this.field_m = param7;
          this.field_k = param5;
          this.field_l = param0;
          this.field_c = param9;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gha.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ',' + param10 + ',' + param11 + ',' + param12 + ')');
        }
    }

    private final int getUnalignedTextOriginY(int param0, int param1, UiWidget param2, byte param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = 82 % ((38 - param3) / 61);
          stackIn_1_0 = param0 + this.field_j + (param2.y + param1) + param2.field_o;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_4_0 = var5;
          stackIn_4_1 = new StringBuilder().append("gha.N(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_e = 557;
        field_q = 0;
    }
}
