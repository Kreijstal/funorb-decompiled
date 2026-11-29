/*
 * Decompiled by CFR-JS 0.4.0.
 */
class DefaultTextWidgetRenderer implements WidgetRenderer, TextWidgetRenderer {
    int field_d;
    private boolean field_a;
    int field_f;
    static String field_g;
    int field_j;
    BitmapFont field_k;
    int field_e;
    int field_l;
    private int field_m;
    int field_c;
    int field_b;
    int field_n;
    int field_h;
    int field_i;

    public static void clearStaticReferences(byte param0) {
        if (param0 >= -29) {
          field_g = (String) null;
        }
        field_g = null;
    }

    public final int getTextOriginX(int param0, UiWidget param1, int param2) {
        RuntimeException var4 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 0) {
            this.field_c = -91;
          }
          stackIn_3_0 = this.getUnalignedTextOriginX(0, param0, param1, (byte) -128);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("ic.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(')').toString());
        }
    }

    DefaultTextWidgetRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        this(param0, param1, param1, param2, param2, param3, param4, param5, param6, param7, -1, 2147483647, false);
    }

    public final TextLayout getTextLayout(byte param0, UiWidget param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        TextLayout stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = -22 / ((param0 - 11) / 50);
          if (param1.field_k == null) {
            param1.field_k = (TextLayout) ((Object) new RichTextLayout());
          }
          if (!this.field_a) {
            this.rebuildTextLayout((byte) 116, param1);
          } else {
            ((RichTextLayout) (param1.field_k)).layoutWrappedText(this.field_k, 64, this.field_f, this.getTextAreaHeight(17910, param1), this.field_n, this.getTextAreaWidth(param1, 112), this.resolveDisplayText((byte) 106, param1), this.field_l);
          }
          stackIn_7_0 = param1.field_k;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("ic.J(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static boolean isMainUiReady(int param0) {
        boolean stackIn_6_0 = false;
        if (param0 != 1) {
          return false;
        }
        stackIn_6_0 = (LoginPanel.field_N >= 10) && (13 <= AlphaWidgetContainer.field_I);
        return stackIn_6_0;
    }

    final void copyStyleTo(int param0, DefaultTextWidgetRenderer param1) {
        try {
          if (param0 != -19397) {
            UiWidget var4 = (UiWidget) null;
            this.getPreferredWidth(true, (UiWidget) null);
          }
          param1.field_i = this.field_i;
          param1.field_a = this.field_a;
          param1.field_n = this.field_n;
          param1.field_d = this.field_d;
          param1.field_m = this.field_m;
          param1.field_k = this.field_k;
          param1.field_h = this.field_h;
          param1.field_l = this.field_l;
          param1.field_b = this.field_b;
          param1.field_c = this.field_c;
          param1.field_e = this.field_e;
          param1.field_j = this.field_j;
          param1.field_f = this.field_f;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ic.GA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public final int getTextOriginY(UiWidget param0, int param1, int param2) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = -32 % ((50 - param1) / 39);
          stackIn_1_0 = this.getUnalignedTextOriginY(param2, 0, param0, -110);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_4_0 = var4;
          stackIn_4_1 = new StringBuilder().append("ic.D(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public final int findTextOffsetAtScreenPosition(int param0, int param1, int param2, int param3, int param4, UiWidget param5) {
        int var7_int = 0;
        RuntimeException var7 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var7_int = -126 / ((18 - param2) / 61);
          this.getTextLayout((byte) -116, param5);
          stackIn_1_0 = param5.field_k.getTextOffsetAt(param1 - this.getTextOriginX(param4, param5, 0), false, param3 - this.getTextOriginY(param5, 122, param0));
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_4_0 = var7;
          stackIn_4_1 = new StringBuilder().append("ic.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    public final int getPreferredHeight(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.getTextLayout((byte) 72, param1);
          if (param0 >= 82) {
            stackIn_4_0 = param1.field_k.getLayoutHeight(12323) + this.field_h + this.field_d;
            return stackIn_4_0;
          }
          stackIn_2_0 = 94;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("ic.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    public final int getFontLineHeight(byte param0) {
        if (param0 != 46) {
          return -9;
        }
        return this.field_k.field_u + this.field_k.field_G;
    }

    private final void rebuildTextLayout(byte param0, UiWidget param1) {
        RuntimeException stackIn_34_0 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var6Lifetime1;
        var7 = TrackController.field_F ? 1 : 0;
        try {
          if (null == param1.field_k) {
            param1.field_k = (TextLayout) ((Object) new RichTextLayout());
          }
          var3_int = this.getTextAreaWidth(param1, 107);
          var4 = this.getTextAreaHeight(17910, param1);
          if (param0 < 112) {
            this.field_d = -71;
          }
          var6 = this.field_l;
          if (var6 != 0) {
            if (var6 != 2) {
              if (var6 != 3 &&
                1 != var6) {
              }
              var5 = this.field_k.field_G + (-this.field_k.field_G + var4 - this.field_k.field_u >> 1);
            } else {
              var5 = var4 - this.field_k.field_u;
            }
          } else {
            var5 = this.field_k.field_G;
          }
          var6Lifetime1 = this.field_f;
          if (0 != var6Lifetime1 &&
            3 != var6Lifetime1) {
            if (var6Lifetime1 == 1) {
              if (!(param1.field_k instanceof RichTextLayout)) {
                return;
              }
              ((RichTextLayout) (param1.field_k)).layoutSingleLineCentered(113, this.field_k, this.resolveDisplayText((byte) 78, param1), var5, var3_int >> 1);
              return;
            }
            if (var6Lifetime1 != 2) {
              return;
            }
            if (!(param1.field_k instanceof RichTextLayout)) {
              return;
            }
            ((RichTextLayout) (param1.field_k)).layoutSingleLineRightAligned(-19121, this.resolveDisplayText((byte) 78, param1), var5, this.field_k, var3_int);
            return;
          }
          if (param1.field_k instanceof RichTextLayout) {
            ((RichTextLayout) (param1.field_k)).layoutSingleLineLeftAligned(1888, var5, this.field_k, 0, this.resolveDisplayText((byte) 67, param1));
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_34_0 = var3;
          stackIn_34_1 = new StringBuilder().append("ic.U(").append(param0).append(',');
          if (param1 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_34_0), ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(')').toString());
        }
    }

    String resolveDisplayText(byte param0, UiWidget param1) {
        RuntimeException var3 = null;
        String stackIn_2_0 = null;
        String stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 >= 49) {
            stackIn_4_0 = param1.field_s;
            return stackIn_4_0;
          }
          stackIn_2_0 = (String) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("ic.T(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    private final void drawTextWithDefaultStyle(byte param0, int param1, UiWidget param2, int param3) {
        try {
          this.drawText(param2, this.field_m, 0, 0, param3, param1, (byte) -114, this.field_i);
          if (param0 >= -37) {
            UiWidget var6 = (UiWidget) null;
            this.getTextAreaWidth((UiWidget) null, 74);
          }
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ic.AA(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    private final int getUnalignedTextOriginY(int param0, int param1, UiWidget param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = -125 % ((param3 + 22) / 57);
          stackIn_1_0 = this.field_h + (param0 + param2.field_m) + (param2.field_A + param1);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_4_0 = var5;
          stackIn_4_1 = new StringBuilder().append("ic.EA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param3).append(')').toString());
        }
    }

    public void paintWidget(int param0, UiWidget param1, int param2, boolean param3, int param4) {
        if (param0 != -24969) {
          this.field_e = 120;
        }
        if (this.field_k == null) {
          return;
        }
        try {
          this.drawTextWithDefaultStyle((byte) -110, param2, param1, param4);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ic.L(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    public final int getPreferredWidth(boolean param0, UiWidget param1) {
        RuntimeException var3 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            this.field_l = 99;
          }
          this.getTextLayout((byte) -51, param1);
          stackIn_3_0 = param1.field_k.getMaxLineRightX(-1) + this.field_e + this.field_b;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("ic.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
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
        var16 = TrackController.field_F ? 1 : 0;
        try {
          if (param3 > -36) {
            this.field_l = -49;
          }
          if (param2 == param4) {
            return;
          }
          if (param5.isFocused(-123)) {
            var17 = this.getTextLayout((byte) -106, param5);
            var18 = var17;
            if (param2 <= param4) {
              var8 = param2;
              var9 = param4;
            } else {
              var9 = param2;
              var8 = param4;
            }
            var10 = var18.getLineIndexForTextOffset(var8, (byte) -36);
            var11 = var18.getLineIndexForTextOffset(var9, (byte) -36);
            SecondaryNodeQueueWithCursor.pushRasterClip(param0 + param5.field_p, param5.field_m + param1, param5.field_u + (param5.field_m + param1), (byte) -84, param0 + param5.field_p + param5.field_x);
            for (var12 = var10; var12 <= var11; var12++) {
              var13 = var17.field_b[var12];
              if (var10 != var12) {
                stackIn_15_0 = var13.field_b[0];
              } else {
                stackIn_15_0 = var18.getXForTextOffset((byte) 111, var8);
              }
              var14 = stackIn_15_0;
              if (var11 != var12) {
                if (var13 != null) {
                  stackIn_20_0 = var13.field_b[-1 + var13.field_b.length];
                } else {
                  stackIn_20_0 = 0;
                }
              } else {
                stackIn_20_0 = var18.getXForTextOffset((byte) 111, var9);
              }
              var15 = stackIn_20_0;
              EditableTextField.field_O.fillWidgetRectangleAlpha(var13.field_c + this.field_h + param1 - (-param5.field_m - param5.field_A), 10066329, -var14 + var15, this.field_j >>> 24, this.field_j, var13.field_f, this.getUnalignedTextOriginX(var14, param0, param5, (byte) -33));
            }
            GameShell.restoreRasterState(-85);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_25_0 = var7;
          stackIn_25_1 = new StringBuilder().append("ic.I(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    private final int getUnalignedTextOriginX(int param0, int param1, UiWidget param2, byte param3) {
        RuntimeException var5 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 > -24) {
            this.field_h = 5;
          }
          stackIn_3_0 = this.field_e + param2.field_p + (param1 + param2.field_o + param0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_6_0 = var5;
          stackIn_6_1 = new StringBuilder().append("ic.FA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param3).append(')').toString());
        }
    }

    private final void drawText(UiWidget param0, int param1, int param2, int param3, int param4, int param5, byte param6, int param7) {
        RuntimeException stackIn_29_0 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var9_int = 0;
        RuntimeException var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var12Lifetime1;
        var13 = TrackController.field_F ? 1 : 0;
        try {
          boolean decompiledFrameRemainder0 = true;
          SecondaryNodeQueueWithCursor.pushRasterClip(param0.field_p + param4, param0.field_m + param5, param0.field_u + param0.field_m + param5, (byte) -64, param4 + param0.field_p + param0.field_x);
          var9_int = this.getTextAreaWidth(param0, 103);
          var10 = this.getTextAreaHeight(17910, param0);
          if (!this.field_a) {
            var12 = this.field_l;
            if (var12 != 0) {
              if (var12 != 2) {
                if (var12 != 3 &&
                  var12 == 1) {
                }
                var11 = this.field_k.field_G + (-this.field_k.field_G + var10 - this.field_k.field_u >> 1);
              } else {
                var11 = var10 - this.field_k.field_u;
              }
            } else {
              var11 = this.field_k.field_G;
            }
            var12Lifetime1 = this.field_f;
            if (var12Lifetime1 != 0 &&
              3 != var12Lifetime1) {
              if (var12Lifetime1 == 1) {
                this.field_k.drawCentred(this.resolveDisplayText((byte) 100, param0), this.getUnalignedTextOriginX(param3, param4, param0, (byte) -66) + (var9_int >> 1), this.getUnalignedTextOriginY(param5, param2, param0, 78) + var11, param7, param1);
              } else {
                if ((var12Lifetime1 == 2)) {
                  this.field_k.drawRightAligned(this.resolveDisplayText((byte) 118, param0), var9_int + this.getUnalignedTextOriginX(param3, param4, param0, (byte) -125), this.getUnalignedTextOriginY(param5, param2, param0, 124) + var11, param7, param1);
                }
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              this.field_k.drawString(this.resolveDisplayText((byte) 95, param0), this.getUnalignedTextOriginX(param3, param4, param0, (byte) -112), var11 + this.getUnalignedTextOriginY(param5, param2, param0, 123), param7, param1);
            }
          } else {
            this.field_k.drawParagraph(this.resolveDisplayText((byte) 86, param0), this.getUnalignedTextOriginX(param3, param4, param0, (byte) -45), this.getUnalignedTextOriginY(param5, param2, param0, 37), var9_int, var10, param7, param1, this.field_f, this.field_l, this.field_n);
          }
          if (param6 != -114) {
            return;
          }
          GameShell.restoreRasterState(67);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_29_0 = var9;
          stackIn_29_1 = new StringBuilder().append("ic.DA(");
          if (param0 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(')').toString());
        }
    }

    private final int getTextAreaHeight(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 17910) {
            this.field_e = -68;
          }
          stackIn_3_0 = -this.field_d + (param1.field_u - this.field_h);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("ic.W(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    protected DefaultTextWidgetRenderer() {
    }

    public final void paintCaret(int param0, UiWidget param1, int param2, int param3, int param4) {
        int discarded$1 = 0;
        int var7 = 0;
        TextLineMetrics var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        UiWidget var13 = null;
        TextLayout var14 = null;
        TextLayout var15 = null;
        int stackIn_3_0 = 0;
        int stackIn_3_1 = 0;
        int stackIn_3_2 = 0;
        int stackIn_4_3;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        try {
          if (param1.isFocused(-125)) {
            var14 = this.getTextLayout((byte) 82, param1);
            var15 = var14;
            var7 = var15.getLineIndexForTextOffset(param0, (byte) -36);
            var8 = var14.field_b[var7];
            var9 = var15.getXForTextOffset((byte) 111, param0);
            var10 = this.getUnalignedTextOriginX(var9, param4, param1, (byte) -108);
            var11 = this.getTextOriginY(param1, -119, param3) + Math.max(0, var8.field_c);
            stackIn_3_0 = this.getTextOriginY(param1, 98, param3);
            stackIn_3_1 = this.getTextAreaHeight(17910, param1);
            stackIn_3_2 = var8.field_f;
            if (var15.field_b.length <= 1 + var7) {
              stackIn_4_3 = var8.field_f;
            } else {
              stackIn_4_3 = var14.field_b[1 + var7].field_c;
            }
            var12 = stackIn_3_0 + Math.min(stackIn_3_1, Math.min(stackIn_3_2, stackIn_4_3));
            SecondaryNodeQueueWithCursor.pushRasterClip(param1.field_p + param4, param3 + param1.field_m, param3 + (param1.field_m + param1.field_u), (byte) -69, param4 + param1.field_p + param1.field_x);
            EditableTextField.field_O.drawWidgetLine(94, var10, var12, this.field_c, var11, var10);
            GameShell.restoreRasterState(88);
          }
          if (param2 >= -73) {
            var13 = (UiWidget) null;
            discarded$1 = this.getUnalignedTextOriginX(122, 27, (UiWidget) null, (byte) -18);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_10_0 = var6;
          stackIn_10_1 = new StringBuilder().append("ic.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public final int getTextAreaWidth(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 >= 78) {
            stackIn_4_0 = -this.field_b + (-this.field_e + param0.field_x);
            return stackIn_4_0;
          }
          stackIn_2_0 = 116;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("ic.G(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    DefaultTextWidgetRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, boolean param12) {
        try {
          this.field_f = param7;
          this.field_e = param1;
          this.field_m = param6;
          this.field_n = param9;
          this.field_d = param4;
          this.field_j = param11;
          this.field_a = param12 ? true : false;
          this.field_i = param5;
          this.field_h = param3;
          this.field_b = param2;
          this.field_k = param0;
          this.field_l = param8;
          this.field_c = param10;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ic.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ',' + param10 + ',' + param11 + ',' + param12 + ')');
        }
    }

    final static boolean isStartupLogoAnimationFinished(boolean param0) {
        if (param0) {
          field_g = (String) null;
        }
        return StartupProgressPainter.field_a > 250 ? true : false;
    }

    static {
        field_g = "Create your own free Jagex account";
    }
}
