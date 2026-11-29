/*
 * Decompiled by CFR-JS 0.4.0.
 */
class DefaultTextWidgetRenderer implements WidgetActionListener, TextWidgetRenderer {
    int field_m;
    static String field_q;
    BitmapFont field_j;
    int field_l;
    static boolean field_o;
    static String field_p;
    static boolean field_k;
    int field_e;
    static String[] field_i;
    int field_g;
    int field_d;
    int field_b;
    private int field_n;
    int field_h;
    int field_a;
    int field_r;
    private boolean field_c;
    int field_f;

    final static boolean pollKeyboardEvent(int param0) {
        Object var1 = null;
        Object var1_ref = null;
        Throwable var2 = null;
        boolean stackIn_5_0 = false;
        Throwable decompiledCaughtException = null;
        var1_ref = BattleMessage.field_g;
        synchronized (var1_ref) {
          if (ModalDialogHost.field_M == BattleUnit.field_V) {
            return false;
          }
          KeyboardState.field_c = BrowserCookieSupport.field_b[BattleUnit.field_V];
          SectorCacheStore.field_g = PasswordFieldStyle.field_E[BattleUnit.field_V];
          BattleUnit.field_V = param0 + BattleUnit.field_V & 127;
          stackIn_5_0 = true;
        }
        return stackIn_5_0;
    }

    public final int findTextOffsetAtScreenPosition(int param0, int param1, int param2, UiWidget param3, int param4, int param5) {
        RuntimeException var7 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.getTextLayout(param3, param1 ^ 18161);
          if (param1 != -3477) {
            this.getFontLineHeight(-103);
          }
          stackIn_3_0 = param3.field_q.getTextOffsetAt(param0 - this.getTextOriginX(param3, -99, param5), -1, param2 - this.getTextOriginY(param3, param4, (byte) -72));
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_6_0 = var7;
          stackIn_6_1 = new StringBuilder().append("fd.J(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    private final void rebuildTextLayout(int param0, UiWidget param1) {
        RuntimeException stackIn_33_0 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        UiWidget var8 = null;
        int var6Lifetime1;
        var7 = Terraphoenix.field_V;
        try {
          if (param0 <= 105) {
            var8 = (UiWidget) null;
            this.getTextOriginX((UiWidget) null, 98, 4);
          }
          if (null == param1.field_q) {
            param1.field_q = (TextLayout) ((Object) new RichTextLayout());
          }
          var3_int = this.getTextAreaWidth(28889, param1);
          var4 = this.getTextAreaHeight(127, param1);
          var6 = this.field_a;
          if (var6 != 0) {
            if (2 == var6) {
              var5 = var4 - this.field_j.field_p;
            } else {
              if (var6 != 3 &&
                var6 != 1) {
              }
              var5 = this.field_j.field_s + (-this.field_j.field_p - this.field_j.field_s + var4 >> 1);
            }
          } else {
            var5 = this.field_j.field_s;
          }
          var6Lifetime1 = this.field_h;
          if (var6Lifetime1 != 0 &&
            3 != var6Lifetime1) {
            if (1 != var6Lifetime1) {
              if (2 == var6Lifetime1) {
                if (!(param1.field_q instanceof RichTextLayout)) {
                  return;
                }
                ((RichTextLayout) (param1.field_q)).layoutSingleLineRightAligned(var5, 121, this.field_j, var3_int, this.resolveDisplayText(param1, 32032));
              }
            } else {
              if (param1.field_q instanceof RichTextLayout) {
                ((RichTextLayout) (param1.field_q)).layoutSingleLineCentered(var3_int >> 1, this.field_j, this.resolveDisplayText(param1, 32032), var5, 960877057);
                return;
              }
            }
            return;
          }
          if (!(param1.field_q instanceof RichTextLayout)) {
            return;
          }
          ((RichTextLayout) (param1.field_q)).layoutSingleLineLeftAligned(0, this.field_j, var5, this.resolveDisplayText(param1, 32032), (byte) -112);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_33_0 = var3;
          stackIn_33_1 = new StringBuilder().append("fd.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_33_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(')').toString());
        }
    }

    public final void paintSelection(int param0, int param1, int param2, UiWidget param3, int param4, int param5) {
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
        var16 = Terraphoenix.field_V;
        try {
          if (param4 == param5) {
            return;
          }
          if (param0 != 0) {
            this.field_b = 4;
          }
          if (!param3.isFocused(param0 ^ -111)) {
            return;
          }
          var17 = this.getTextLayout(param3, -19302);
          var18 = var17;
          if (param5 < param4) {
            var9 = param4;
            var8 = param5;
          } else {
            var8 = param4;
            var9 = param5;
          }
          var10 = var18.getLineIndexForTextOffset(var8, 0);
          var11 = var18.getLineIndexForTextOffset(var9, 0);
          TextFieldValidator.pushIntersectedRasterClip(param2 + param3.x + param3.width, param3.y + param1, 16105, param3.y + param1 + param3.height, param2 + param3.x);
          for (var12 = var10; var11 >= var12; var12++) {
            var13 = var17.field_f[var12];
            if (var10 != var12) {
              stackIn_15_0 = var13.field_d[0];
            } else {
              stackIn_15_0 = var18.getXForTextOffset(var8, 0);
            }
            var14 = stackIn_15_0;
            if (var11 != var12) {
              if (var13 == null) {
                stackIn_20_0 = 0;
              } else {
                stackIn_20_0 = var13.field_d[-1 + var13.field_d.length];
              }
            } else {
              stackIn_20_0 = var18.getXForTextOffset(var9, 0);
            }
            var15 = stackIn_20_0;
            FrameTimer.field_c.fillWidgetRectangleAlpha(this.field_r, this.getUnalignedTextOriginX(var14, param3, param2, (byte) 126), var13.field_e + param3.field_v + (this.field_b + param1) + param3.y, this.field_r >>> 24, param0 ^ 2, var13.field_a, var15 - var14);
          }
          MessageKeys.popRasterState(false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_25_0 = var7;
          stackIn_25_1 = new StringBuilder().append("fd.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    public final int getFontLineHeight(int param0) {
        if (param0 == 8233) {
          return this.field_j.field_s + this.field_j.field_p;
        }
        UiWidget var3 = (UiWidget) null;
        this.paintCaret(22, 56, (UiWidget) null, -76, -64);
        return this.field_j.field_s + this.field_j.field_p;
    }

    public final int getTextOriginY(UiWidget param0, int param1, byte param2) {
        RuntimeException var4 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != -72) {
            this.field_a = -64;
          }
          stackIn_3_0 = this.getUnalignedTextOriginY(param0, (byte) -33, 0, param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("fd.L(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public final void paintCaret(int param0, int param1, UiWidget param2, int param3, int param4) {
        RuntimeException var6 = null;
        int var7 = 0;
        TextLineMetrics var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        TextLayout var13 = null;
        TextLayout var14 = null;
        int stackIn_4_0 = 0;
        int stackIn_4_1 = 0;
        int stackIn_4_2 = 0;
        int stackIn_5_3;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2.isFocused(-123)) {
            var13 = this.getTextLayout(param2, -19302);
            var14 = var13;
            var7 = var14.getLineIndexForTextOffset(param0, param4 ^ -32135);
            var8 = var13.field_f[var7];
            var9 = var14.getXForTextOffset(param0, 0);
            var10 = this.getUnalignedTextOriginX(var9, param2, param3, (byte) 126);
            var11 = this.getTextOriginY(param2, param1, (byte) -72) + Math.max(0, var8.field_e);
            stackIn_4_0 = this.getTextOriginY(param2, param1, (byte) -72);
            stackIn_4_1 = this.getTextAreaHeight(127, param2);
            stackIn_4_2 = var8.field_a;
            if (1 + var7 >= var14.field_f.length) {
              stackIn_5_3 = var8.field_a;
            } else {
              stackIn_5_3 = var13.field_f[1 + var7].field_e;
            }
            var12 = stackIn_4_0 + Math.min(stackIn_4_1, Math.min(stackIn_4_2, stackIn_5_3));
            TextFieldValidator.pushIntersectedRasterClip(param2.x + (param3 + param2.width), param1 + param2.y, param4 ^ -17264, param2.height + (param2.y + param1), param3 + param2.x);
            FrameTimer.field_c.drawWidgetLine(this.field_g, var10, var10, var12, var11, true);
            MessageKeys.popRasterState(false);
          }
          if (param4 == -32135) {
            return;
          }
          this.field_a = 106;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_11_0 = var6;
          stackIn_11_1 = new StringBuilder().append("fd.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    String resolveDisplayText(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 32032) {
            this.getFontLineHeight(61);
          }
          stackIn_3_0 = param0.text;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("fd.T(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void showAccountPrompt(int param0) {
        HighscoreAndMembershipAssets.field_f.replaceContent(new GuestPlayConfirmationForm(), -110);
        if (param0 >= -16) {
          field_k = true;
        }
    }

    private final void drawText(int param0, int param1, int param2, int param3, int param4, UiWidget param5, byte param6, int param7) {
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
        int var12Lifetime1;
        var13 = Terraphoenix.field_V;
        try {
          TextFieldValidator.pushIntersectedRasterClip(param5.width + (param3 + param5.x), param4 + param5.y, param6 + 16035, param5.y + (param4 + param5.height), param5.x + param3);
          if (param6 != 70) {
            return;
          }
          boolean decompiledFrameRemainder0 = true;
          var9_int = this.getTextAreaWidth(28889, param5);
          var10 = this.getTextAreaHeight(127, param5);
          if (this.field_c) {
            this.field_j.drawParagraph(this.resolveDisplayText(param5, 32032), this.getUnalignedTextOriginX(param2, param5, param3, (byte) 127), this.getUnalignedTextOriginY(param5, (byte) -33, param1, param4), var9_int, var10, param0, param7, this.field_h, this.field_a, this.field_m);
          } else {
            var12 = this.field_a;
            if (var12 == 0) {
              var11 = this.field_j.field_s;
            } else {
              if (var12 != 2) {
                if (3 != var12 &&
                  var12 == 1) {
                }
                var11 = (-this.field_j.field_p + var10 - this.field_j.field_s >> 1) + this.field_j.field_s;
              } else {
                var11 = -this.field_j.field_p + var10;
              }
            }
            var12Lifetime1 = this.field_h;
            if (var12Lifetime1 != 0 &&
              var12Lifetime1 != 3) {
              if (var12Lifetime1 == 1) {
                this.field_j.drawCentred(this.resolveDisplayText(param5, param6 + 31962), this.getUnalignedTextOriginX(param2, param5, param3, (byte) 124) + (var9_int >> 1), var11 + this.getUnalignedTextOriginY(param5, (byte) -33, param1, param4), param0, param7);
              } else {
                if ((var12Lifetime1 == 2)) {
                  this.field_j.drawRightAligned(this.resolveDisplayText(param5, 32032), var9_int + this.getUnalignedTextOriginX(param2, param5, param3, (byte) 125), this.getUnalignedTextOriginY(param5, (byte) -33, param1, param4) + var11, param0, param7);
                }
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              this.field_j.drawString(this.resolveDisplayText(param5, 32032), this.getUnalignedTextOriginX(param2, param5, param3, (byte) 126), this.getUnalignedTextOriginY(param5, (byte) -33, param1, param4) + var11, param0, param7);
            }
          }
          MessageKeys.popRasterState(false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_27_0 = var9;
          stackIn_27_1 = new StringBuilder().append("fd.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param6).append(',').append(param7).append(')').toString());
        }
    }

    private final int getTextAreaHeight(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        DefaultTextWidgetRenderer var4 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 127) {
            var4 = (DefaultTextWidgetRenderer) null;
            this.copyStyleTo((DefaultTextWidgetRenderer) null, -10);
          }
          stackIn_3_0 = param1.height - this.field_b - this.field_f;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("fd.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    DefaultTextWidgetRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        this(param0, param1, param1, param2, param2, param3, param4, param5, param6, param7, -1, 2147483647, false);
    }

    public final TextLayout getTextLayout(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        TextLayout stackIn_4_0 = null;
        TextLayout stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null == param0.field_q) {
            param0.field_q = (TextLayout) ((Object) new RichTextLayout());
          }
          if (param1 != -19302) {
            stackIn_4_0 = (TextLayout) null;
            return stackIn_4_0;
          }
          if (!this.field_c) {
            this.rebuildTextLayout(114, param0);
          } else {
            ((RichTextLayout) (param0.field_q)).layoutWrappedText(this.field_h, this.field_a, this.getTextAreaHeight(param1 ^ -19227, param0), this.field_j, -119, this.resolveDisplayText(param0, 32032), this.getTextAreaWidth(28889, param0), this.field_m);
          }
          stackIn_9_0 = param0.field_q;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("fd.Q(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void resetStaticState(int param0) {
        field_q = null;
        field_i = null;
        if (param0 < 42) {
          field_o = false;
          field_p = null;
          return;
        }
        field_p = null;
    }

    public final int getTextAreaWidth(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        UiWidget var4 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 28889) {
            var4 = (UiWidget) null;
            this.rebuildTextLayout(-45, (UiWidget) null);
          }
          stackIn_3_0 = param1.width - this.field_d - this.field_l;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("fd.S(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final int getPreferredHeight(UiWidget param0, byte param1) {
        RuntimeException var3 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.getTextLayout(param0, -19302);
          if (param1 < 102) {
            field_k = false;
          }
          stackIn_3_0 = param0.field_q.getLayoutHeight(5859) + this.field_b + this.field_f;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("fd.N(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final void copyStyleTo(DefaultTextWidgetRenderer param0, int param1) {
        try {
          param0.field_f = this.field_f;
          param0.field_a = this.field_a;
          param0.field_b = this.field_b;
          param0.field_r = this.field_r;
          if (param1 > -27) {
            DefaultTextWidgetRenderer.showAccountPrompt(-31);
          }
          param0.field_n = this.field_n;
          param0.field_m = this.field_m;
          param0.field_d = this.field_d;
          param0.field_e = this.field_e;
          param0.field_h = this.field_h;
          param0.field_g = this.field_g;
          param0.field_l = this.field_l;
          param0.field_j = this.field_j;
          param0.field_c = this.field_c;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "fd.W(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final int getTextOriginX(UiWidget param0, int param1, int param2) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = 9 / ((param1 - 30) / 62);
          stackIn_1_0 = this.getUnalignedTextOriginX(0, param0, param2, (byte) 124);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_4_0 = var4;
          stackIn_4_1 = new StringBuilder().append("fd.P(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    private final int getUnalignedTextOriginY(UiWidget param0, byte param1, int param2, int param3) {
        RuntimeException var5 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == -33) {
            stackIn_4_0 = param2 + param0.field_v + param0.y + (param3 + this.field_b);
            return stackIn_4_0;
          }
          stackIn_2_0 = 78;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("fd.M(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final void drawTextWithDefaultStyle(int param0, int param1, int param2, UiWidget param3) {
        try {
          this.drawText(this.field_e, 0, 0, param2, param0, param3, (byte) 70, this.field_n);
          if (param1 != -6087) {
            this.field_f = 105;
          }
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "fd.U(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    private final int getUnalignedTextOriginX(int param0, UiWidget param1, int param2, byte param3) {
        RuntimeException var5 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 <= 123) {
            this.field_a = -33;
          }
          stackIn_3_0 = param1.x + (param2 + (this.field_d + param1.field_y)) + param0;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_6_0 = var5;
          stackIn_6_1 = new StringBuilder().append("fd.AA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public final int getPreferredWidth(UiWidget param0, byte param1) {
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.getTextLayout(param0, -19302);
          if (param1 >= 61) {
            stackIn_4_0 = param0.field_q.getMaxLineRightX(0) - (-this.field_d - this.field_l);
            return stackIn_4_0;
          }
          stackIn_2_0 = -75;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("fd.O(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    public void paintWidget(int param0, UiWidget param1, int param2, int param3, boolean param4) {
        if (param3 != -24381) {
          return;
        }
        if (null == this.field_j) {
          return;
        }
        try {
          this.drawTextWithDefaultStyle(param0, -6087, param2, param1);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "fd.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    protected DefaultTextWidgetRenderer() {
    }

    DefaultTextWidgetRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, boolean param12) {
        try {
          this.field_b = param3;
          this.field_r = param11;
          this.field_n = param6;
          this.field_c = param12 ? true : false;
          this.field_h = param7;
          this.field_g = param10;
          this.field_l = param2;
          this.field_a = param8;
          this.field_e = param5;
          this.field_j = param0;
          this.field_f = param4;
          this.field_d = param1;
          this.field_m = param9;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "fd.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ',' + param10 + ',' + param11 + ',' + param12 + ')');
        }
    }

    static {
        field_p = "Names cannot contain consecutive spaces";
        field_q = "Connection lost. <%0>";
        field_o = true;
        field_i = new String[]{"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        field_k = false;
    }
}
