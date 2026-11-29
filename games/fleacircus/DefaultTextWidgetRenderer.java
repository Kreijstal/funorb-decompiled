/*
 * Decompiled by CFR-JS 0.4.0.
 */
class DefaultTextWidgetRenderer implements ComponentLayout, TextWidgetRenderer {
    private boolean field_l;
    static String field_g;
    int field_d;
    int field_i;
    BitmapFont field_j;
    int field_n;
    private int field_a;
    int field_h;
    int field_f;
    int field_k;
    int field_o;
    int field_c;
    int field_p;
    int field_m;
    static int field_b;
    static int field_e;

    final static String getDisplayNameValidationError(CharSequence param0, boolean param1, int param2) {
        int var4 = 0;
        String var3 = null;
        int var5 = 0;
        String stackIn_3_0 = null;
        String stackIn_10_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var5 = fleas.field_A ? 1 : 0;
        try {
          var3 = LevelProgressRequest.getDisplayNameFormatError(param0, param1, (byte) 124);
          if (var3 != null) {
            stackIn_3_0 = var3;
            return stackIn_3_0;
          }
          for (var4 = param2; param0.length() > var4; var4++) {
            if (!ArchiveProvider.isNameCharacterOrSeparator(45, param0.charAt(var4))) {
              stackIn_10_0 = LoginBufferState.field_b;
              return stackIn_10_0;
            }
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_15_0 = var3_ref;
          stackIn_15_1 = new StringBuilder().append("e.U(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    private final void drawText(int param0, int param1, int param2, UiComponent param3, int param4, int param5, int param6, int param7) {
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var9_int = 0;
        RuntimeException var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var13Lifetime1;
        var14 = fleas.field_A ? 1 : 0;
        try {
          boolean decompiledFrameRemainder0 = true;
          var10 = -16 / ((54 - param2) / 63);
          TextHotspotBounds.saveRasterStateAndIntersectClip((byte) -52, param3.field_u + (param3.field_y + param1), param1 + param3.field_y, param3.field_j + (param3.field_z + param5), param3.field_z + param5);
          var9_int = this.getTextAreaWidth(param3, (byte) -50);
          var11 = this.getTextAreaHeight(param3, 122);
          if (this.field_l) {
            this.field_j.drawParagraph(this.resolveDisplayText(66, param3), this.getUnalignedTextOriginX(param3, param4, true, param1), this.getUnalignedTextOriginY(param3, param5, param0, -3), var9_int, var11, param7, param6, this.field_i, this.field_h, this.field_d);
          } else {
            var13 = this.field_h;
            if (var13 != 0) {
              if (var13 == 2) {
                var12 = var11 - this.field_j.field_K;
              } else {
                if (3 != var13 &&
                  var13 != 1) {
                }
                var12 = (-this.field_j.field_H + var11 - this.field_j.field_K >> 1) + this.field_j.field_H;
              }
            } else {
              var12 = this.field_j.field_H;
            }
            var13Lifetime1 = this.field_i;
            if (var13Lifetime1 != 0 &&
              var13Lifetime1 != 3) {
              if (var13Lifetime1 == 1) {
                this.field_j.drawCentred(this.resolveDisplayText(45, param3), (var9_int >> 1) + this.getUnalignedTextOriginX(param3, param4, true, param1), this.getUnalignedTextOriginY(param3, param5, param0, -3) + var12, param7, param6);
              } else {
                if ((var13Lifetime1 == 2)) {
                  this.field_j.drawRightAligned(this.resolveDisplayText(90, param3), this.getUnalignedTextOriginX(param3, param4, true, param1) + var9_int, var12 + this.getUnalignedTextOriginY(param3, param5, param0, -3), param7, param6);
                }
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              this.field_j.drawString(this.resolveDisplayText(31, param3), this.getUnalignedTextOriginX(param3, param4, true, param1), var12 + this.getUnalignedTextOriginY(param3, param5, param0, -3), param7, param6);
            }
          }
          AwardListRequest.restoreSavedRasterState(-99);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_26_0 = var9;
          stackIn_26_1 = new StringBuilder().append("e.T(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(')').toString());
        }
    }

    public final int getTextAreaWidth(UiComponent param0, byte param1) {
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 < -37) {
            stackIn_4_0 = -this.field_o + (-this.field_n + param0.field_u);
            return stackIn_4_0;
          }
          stackIn_2_0 = 126;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("e.E(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    private final int getUnalignedTextOriginY(UiComponent param0, int param1, int param2, int param3) {
        RuntimeException var5 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 == -3) {
            stackIn_4_0 = param0.field_z + (param1 + (this.field_m + (param0.field_n + param2)));
            return stackIn_4_0;
          }
          stackIn_2_0 = 119;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("e.S(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final void drawTextWithDefaultStyle(UiComponent param0, int param1, int param2, byte param3) {
        try {
          if (param3 > -26) {
            UiComponent var6 = (UiComponent) null;
            this.getPreferredWidth(-19, (UiComponent) null);
          }
          this.drawText(0, param1, 120, param0, 0, param2, this.field_a, this.field_f);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "e.V(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final void copyStyleTo(int param0, DefaultTextWidgetRenderer param1) {
        try {
          param1.field_m = this.field_m;
          param1.field_k = this.field_k;
          if (param0 != 2) {
            UiComponent var4 = (UiComponent) null;
            this.rebuildTextLayout((UiComponent) null, (byte) 95);
          }
          param1.field_a = this.field_a;
          param1.field_o = this.field_o;
          param1.field_l = this.field_l;
          param1.field_c = this.field_c;
          param1.field_n = this.field_n;
          param1.field_f = this.field_f;
          param1.field_p = this.field_p;
          param1.field_j = this.field_j;
          param1.field_i = this.field_i;
          param1.field_h = this.field_h;
          param1.field_d = this.field_d;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "e.R(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public final void paintCaret(int param0, int param1, UiComponent param2, int param3, int param4) {
        TextLayout var14 = null;
        TextLayout var15 = null;
        int var7 = 0;
        TextLineMetrics var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        try {
          if (param1 != 0) {
            UiComponent var13 = (UiComponent) null;
            this.getPreferredWidth(67, (UiComponent) null);
          }
          if (param2.isFocused(1)) {
            var14 = this.getTextLayout(param2, (byte) -35);
            var15 = var14;
            var7 = var15.getLineIndexForTextOffset(param3, -1);
            var8 = var14.field_c[var7];
            var9 = var15.getXForTextOffset(-1, param3);
            var10 = this.getUnalignedTextOriginX(param2, var9, true, param4);
            var11 = this.getTextOriginY(param0, param2, (byte) 60) + Math.max(0, var8.field_a);
            var12 = this.getTextOriginY(param0, param2, (byte) -82) + Math.min(this.getTextAreaHeight(param2, -21), Math.min(var8.field_c, 1 + var7 >= var15.field_c.length ? var8.field_c : var14.field_c[1 + var7].field_a));
            TextHotspotBounds.saveRasterStateAndIntersectClip((byte) -52, param2.field_u + (param4 + param2.field_y), param4 + param2.field_y, param0 - (-param2.field_z - param2.field_j), param0 + param2.field_z);
            DisplayNameSelectionPanel.field_M.drawRasterLine(param1 ^ 4, var10, var11, var12, this.field_c, var10);
            AwardListRequest.restoreSavedRasterState(-69);
          }
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "e.D(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    public final int getFontLineHeight(byte param0) {
        if (param0 == 127) {
          return this.field_j.field_H + this.field_j.field_K;
        }
        UiComponent var3 = (UiComponent) null;
        int discarded$0 = this.getTextAreaHeight((UiComponent) null, -117);
        return this.field_j.field_H + this.field_j.field_K;
    }

    public final void paintSelection(UiComponent param0, int param1, int param2, int param3, int param4, int param5) {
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
        var16 = fleas.field_A ? 1 : 0;
        try {
          if (param4 != -30298) {
            return;
          }
          if (param1 == param3) {
            return;
          }
          if (!param0.isFocused(1)) {
            return;
          }
          var17 = this.getTextLayout(param0, (byte) -35);
          var18 = var17;
          if (param1 > param3) {
            var8 = param3;
            var9 = param1;
          } else {
            var9 = param3;
            var8 = param1;
          }
          var10 = var18.getLineIndexForTextOffset(var8, -1);
          var11 = var18.getLineIndexForTextOffset(var9, -1);
          TextHotspotBounds.saveRasterStateAndIntersectClip((byte) -52, param0.field_u + param5 + param0.field_y, param5 + param0.field_y, param0.field_z + param2 + param0.field_j, param2 + param0.field_z);
          for (var12 = var10; var11 >= var12; var12++) {
            var13 = var17.field_c[var12];
            if (var12 == var10) {
              stackIn_15_0 = var18.getXForTextOffset(-1, var8);
            } else {
              stackIn_15_0 = var13.field_d[0];
            }
            var14 = stackIn_15_0;
            if (var11 == var12) {
              stackIn_20_0 = var18.getXForTextOffset(-1, var9);
            } else {
              if (var13 != null) {
                stackIn_20_0 = var13.field_d[-1 + var13.field_d.length];
              } else {
                stackIn_20_0 = 0;
              }
            }
            var15 = stackIn_20_0;
            DisplayNameSelectionPanel.field_M.fillTranslucentRectangle(this.field_p >>> 24, var15 - var14, false, this.field_p, var13.field_c, this.field_m + param2 + param0.field_z + (param0.field_n + var13.field_a), this.getUnalignedTextOriginX(param0, var14, true, param5));
          }
          AwardListRequest.restoreSavedRasterState(-69);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_25_0 = var7;
          stackIn_25_1 = new StringBuilder().append("e.J(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    public final int getTextOriginX(boolean param0, int param1, UiComponent param2) {
        RuntimeException var4 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            this.field_d = 20;
          }
          stackIn_3_0 = this.getUnalignedTextOriginX(param2, 0, true, param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("e.G(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final TextLayout getTextLayout(UiComponent param0, byte param1) {
        RuntimeException var3 = null;
        TextLayout stackIn_8_0 = null;
        TextLayout stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null == param0.field_w) {
            param0.field_w = (TextLayout) ((Object) new RichTextLayout());
          }
          if (this.field_l) {
            ((RichTextLayout) (param0.field_w)).layoutWrappedText(true, this.field_d, this.field_i, this.field_j, this.resolveDisplayText(param1 ^ -93, param0), this.getTextAreaWidth(param0, (byte) -98), this.field_h, this.getTextAreaHeight(param0, 122));
          } else {
            this.rebuildTextLayout(param0, (byte) 64);
          }
          if (param1 == -35) {
            stackIn_10_0 = param0.field_w;
            return stackIn_10_0;
          }
          stackIn_8_0 = (TextLayout) null;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("e.A(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    public final int getPreferredWidth(int param0, UiComponent param1) {
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 > -84) {
            stackIn_2_0 = 94;
            return stackIn_2_0;
          }
          this.getTextLayout(param1, (byte) -35);
          stackIn_4_0 = param1.field_w.getMaxLineRightX((byte) 97) - (-this.field_n - this.field_o);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("e.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    private final int getTextAreaHeight(UiComponent param0, int param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = -90 / ((57 - param1) / 61);
          stackIn_1_0 = -this.field_m + param0.field_j - this.field_k;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_4_0 = var3;
          stackIn_4_1 = new StringBuilder().append("e.AA(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(')').toString());
        }
    }

    public final int findTextOffsetAtScreenPosition(int param0, UiComponent param1, byte param2, int param3, int param4, int param5) {
        RuntimeException var7 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.getTextLayout(param1, (byte) -35);
          if (param2 > 18) {
            stackIn_4_0 = param1.field_w.getTextOffsetAt(-this.getTextOriginX(false, param3, param1) + param5, param0 - this.getTextOriginY(param4, param1, (byte) 125), (byte) -116);
            return stackIn_4_0;
          }
          stackIn_2_0 = -15;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_7_0 = var7;
          stackIn_7_1 = new StringBuilder().append("e.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    public void paintWidget(int param0, int param1, boolean param2, UiComponent param3, int param4) {
        if (param0 > -36) {
          this.field_c = 31;
        }
        if (null == this.field_j) {
          return;
        }
        try {
          this.drawTextWithDefaultStyle(param3, param1, param4, (byte) -34);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "e.B(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    public final int getTextOriginY(int param0, UiComponent param1, byte param2) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = 124 % ((param2 + 3) / 53);
          stackIn_1_0 = this.getUnalignedTextOriginY(param1, param0, 0, -3);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_4_0 = var4;
          stackIn_4_1 = new StringBuilder().append("e.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param2).append(')').toString());
        }
    }

    DefaultTextWidgetRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        this(param0, param1, param1, param2, param2, param3, param4, param5, param6, param7, -1, 2147483647, false);
    }

    private final void rebuildTextLayout(UiComponent param0, byte param1) {
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var6Lifetime1;
        var7 = fleas.field_A ? 1 : 0;
        try {
          if (param0.field_w == null) {
            param0.field_w = (TextLayout) ((Object) new RichTextLayout());
          }
          var3_int = this.getTextAreaWidth(param0, (byte) -117);
          var4 = this.getTextAreaHeight(param0, -13);
          var6 = this.field_h;
          if (0 == var6) {
            var5 = this.field_j.field_H;
          } else {
            if (var6 != 2) {
              if (3 != var6 &&
                var6 == 1) {
              }
              var5 = (-this.field_j.field_K + var4 - this.field_j.field_H >> 1) + this.field_j.field_H;
            } else {
              var5 = var4 - this.field_j.field_K;
            }
          }
          if (param1 != 64) {
            field_b = 28;
          }
          var6Lifetime1 = this.field_i;
          if (var6Lifetime1 != 0 &&
            var6Lifetime1 != 3) {
            if (var6Lifetime1 == 1) {
              if (!(param0.field_w instanceof RichTextLayout)) {
                return;
              }
              ((RichTextLayout) (param0.field_w)).layoutSingleLineCentered(this.field_j, param1 ^ 4, this.resolveDisplayText(param1 + 46, param0), var3_int >> 1, var5);
              return;
            }
            if (var6Lifetime1 != 2) {
              return;
            }
            if (!(param0.field_w instanceof RichTextLayout)) {
              return;
            }
            ((RichTextLayout) (param0.field_w)).layoutSingleLineRightAligned(var3_int, var5, param1 - 64, this.resolveDisplayText(58, param0), this.field_j);
            return;
          }
          if (param0.field_w instanceof RichTextLayout) {
            ((RichTextLayout) (param0.field_w)).layoutSingleLineLeftAligned(this.resolveDisplayText(93, param0), 0, this.field_j, true, var5);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_31_0 = var3;
          stackIn_31_1 = new StringBuilder().append("e.CA(");
          if (param0 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param1).append(')').toString());
        }
    }

    public final int getPreferredHeight(int param0, UiComponent param1) {
        RuntimeException var3 = null;
        UiComponent var4 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.getTextLayout(param1, (byte) -35);
          if (param0 > -25) {
            var4 = (UiComponent) null;
            this.paintSelection((UiComponent) null, -4, 97, -107, -121, 31);
          }
          stackIn_3_0 = param1.field_w.getLayoutHeight(true) - (-this.field_m - this.field_k);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("e.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    protected DefaultTextWidgetRenderer() {
    }

    DefaultTextWidgetRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, boolean param12) {
        try {
          this.field_d = param9;
          this.field_n = param1;
          this.field_p = param11;
          this.field_m = param3;
          this.field_l = param12 ? true : false;
          this.field_k = param4;
          this.field_a = param6;
          this.field_j = param0;
          this.field_o = param2;
          this.field_f = param5;
          this.field_i = param7;
          this.field_h = param8;
          this.field_c = param10;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "e.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ',' + param10 + ',' + param11 + ',' + param12 + ')');
        }
    }

    private final int getUnalignedTextOriginX(UiComponent param0, int param1, boolean param2, int param3) {
        RuntimeException var5 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2) {
            stackIn_4_0 = param0.field_y + (param3 + (this.field_n + param0.field_r) + param1);
            return stackIn_4_0;
          }
          stackIn_2_0 = 64;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("e.BA(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_g = null;
        if (param0 != -92) {
          field_g = (String) null;
        }
    }

    String resolveDisplayText(int param0, UiComponent param1) {
        RuntimeException var3 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 21) {
            this.field_n = 77;
          }
          stackIn_3_0 = param1.field_i;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("e.DA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
        field_g = "OK";
        field_b = 0;
    }
}
