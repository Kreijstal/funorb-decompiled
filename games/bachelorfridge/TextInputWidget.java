/*
 * Decompiled by CFR-JS 0.4.0.
 */
class TextInputWidget extends InteractiveWidget {
    private boolean field_D;
    private int field_I;
    private boolean field_L;
    static String[][] field_E;
    private long field_A;
    private int field_H;
    private int field_J;
    private long field_F;
    static int[] field_G;
    private int field_K;

    private final void pasteClipboardText(int param0) {
        try {
          Throwable decompiledCaughtException = null;
          String var2 = null;
          Exception var2_ref = null;
          int var3 = 0;
          try {
            var3 = 123 % ((param0 - 55) / 48);
            var2 = (String) (java.awt.Toolkit.getDefaultToolkit().getSystemClipboard().getContents((Object) null).getTransferData(java.awt.datatransfer.DataFlavor.stringFlavor));
            this.deleteSelection(-12);
            this.insertTextAtCaret(var2, (byte) -51);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2_ref = (Exception) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final int findPreviousWordBoundary(int param0) {
        int var2;
        int var3;
        var3 = BachelorFridge.field_y;
        if (param0 == this.field_H) {
          return this.field_H;
        }
        for (var2 = -1 + this.field_H; var2 > 0; var2--) {
          if (this.text.charAt(var2 - 1) == 32) {
            return var2;
          }
        }
        return var2;
    }

    public static void releaseStatics(byte param0) {
        if (param0 >= -122) {
          field_G = (int[]) null;
          field_E = (String[][]) null;
          field_G = null;
          return;
        }
        field_E = (String[][]) null;
        field_G = null;
    }

    final void clearText(byte param0) {
        int var2 = -106 / ((52 - param0) / 41);
        this.field_K = 0;
        this.text = "";
        this.field_H = 0;
        this.notifyTextChanged((byte) -118);
    }

    private final int findNextWordBoundary(byte param0) {
        int var2;
        int var3;
        int var4;
        var4 = BachelorFridge.field_y;
        if (param0 != -26) {
          return 120;
        }
        var2 = this.text.length();
        if (var2 == this.field_H) {
          return this.field_H;
        }
        for (var3 = 1 + this.field_H; var2 > var3; var3++) {
          if (this.text.charAt(-1 + var3) == 32) {
            return var3;
          }
        }
        return var3;
    }

    void notifyTextChanged(byte param0) {
        if (param0 >= -87) {
          field_G = (int[]) null;
          if (this.listener instanceof TextFieldListener) {
            ((TextFieldListener) (this.listener)).onTextChanged(this, (byte) 63);
            return;
          }
          return;
        }
        if (!(this.listener instanceof TextFieldListener)) {
          return;
        }
        ((TextFieldListener) (this.listener)).onTextChanged(this, (byte) 63);
    }

    final static Sprite padSpriteAndAddOutline(byte param0, Sprite param1) {
        RuntimeException var2 = null;
        Sprite stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 54) {
            TextInputWidget.releaseStatics((byte) -47);
          }
          param1.padWithinCanvas(2);
          param1.addOutline(65793);
          stackIn_3_0 = (Sprite) (param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("lka.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    private final void insertTextAtCaret(String param0, byte param1) {
        int var3_int = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (this.field_I != -1) {
            var3_int = this.field_I - this.text.length();
            if (var3_int >= 0) {
              return;
            }
            param0 = param0.substring(0, var3_int);
          }
          if (param1 != -51) {
            this.deleteSelection(122);
          }
          if (this.field_H != this.text.length()) {
            this.text = this.text.substring(0, this.field_H) + param0 + this.text.substring(this.field_H, this.text.length());
          } else {
            this.text = this.text + param0;
          }
          this.field_H = this.field_H + param0.length();
          this.field_K = this.field_H;
          this.notifyTextChanged((byte) -104);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_14_0 = var3;
          stackIn_14_1 = new StringBuilder().append("lka.G(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void cutSelection(int param0) {
        if (param0 == 81) {
          this.copySelection(false);
          this.deleteSelection(115);
          return;
        }
        field_G = (int[]) null;
        this.copySelection(false);
        this.deleteSelection(115);
    }

    final boolean pointerPressed(int param0, int param1, int param2, int param3, int param4, UiWidget param5, int param6) {
        boolean stackIn_5_1 = false;
        int stackIn_6_2 = 0;
        boolean stackIn_9_1 = false;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        long var8_long = 0L;
        RuntimeException var8 = null;
        try {
          if (!super.pointerPressed(param0, param1, param2, param3, param4, param5, param6)) {
            return false;
          }
          if (!(this.renderer instanceof WidgetMetrics)) {
            return false;
          }
          var8_int = ((WidgetMetrics) ((Object) this.renderer)).findTextOffsetAtScreenPosition((UiWidget) (this), PointerYAndBoardTileState.field_m, param2, param4, CreatureProfileDialog.field_p, (byte) -86);
          stackIn_5_1 = true;
          if (-1 != var8_int) {
            stackIn_6_2 = var8_int;
          } else {
            stackIn_6_2 = 0;
          }
          this.moveCaret(stackIn_5_1, stackIn_6_2);
          var8_long = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
          stackIn_9_1 = !(var8_long - this.field_A >= 250L);
          this.field_L = stackIn_9_1;
          if (this.field_L) {
            this.field_K = this.findPreviousWordBoundary(0);
            this.field_H = this.findNextWordBoundary((byte) -26);
            if (this.field_H > 0 &&
              this.text.charAt(this.field_H - 1) == 32) {
              this.field_H = this.field_H - 1;
            }
            this.field_J = this.field_H;
          }
          this.field_A = var8_long;
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_21_0 = var8;
          stackIn_21_1 = new StringBuilder().append("lka.L(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param6).append(')').toString());
        }
    }

    private final void moveCaret(boolean param0, int param1) {
        if (!param0) {
          return;
        }
        this.field_H = param1;
        if (!InvincibleEvent.field_q[81]) {
          this.field_K = this.field_H;
        }
    }

    private final void submitText(byte param0) {
        if (this.listener instanceof TextFieldListener) {
          ((TextFieldListener) (this.listener)).onTextSubmitted(this, 0);
        }
        if (param0 > 18) {
          return;
        }
        field_E = (String[][]) null;
    }

    TextInputWidget(String param0, WidgetListener param1, int param2) {
        super(param0, param1);
        this.field_L = false;
        this.field_A = 0L;
        this.field_J = -1;
        try {
          this.renderer = RemoveDefeatedCreatureEffect.field_i.field_s;
          this.field_I = param2;
          this.setText((byte) -26, param0, true);
          this.field_D = true;
          this.field_F = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "lka.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    private final String getSelectedText(byte param0) {
        int stackIn_4_0 = 0;
        int stackIn_7_0 = 0;
        int stackIn_11_0 = 0;
        int stackIn_14_0 = 0;
        int var2;
        int var3;
        int var2Lifetime1;
        int var3Lifetime1;
        if (param0 == -53) {
          if (this.field_H <= this.field_K) {
            stackIn_4_0 = this.field_H;
          } else {
            stackIn_4_0 = this.field_K;
          }
          var2 = stackIn_4_0;
          if (this.field_H <= this.field_K) {
            stackIn_7_0 = this.field_K;
          } else {
            stackIn_7_0 = this.field_H;
          }
          var3 = stackIn_7_0;
          return this.text.substring(var2, var3);
        }
        this.field_H = -11;
        if (this.field_H <= this.field_K) {
          stackIn_11_0 = this.field_H;
        } else {
          stackIn_11_0 = this.field_K;
        }
        var2Lifetime1 = stackIn_11_0;
        if (this.field_H <= this.field_K) {
          stackIn_14_0 = this.field_K;
        } else {
          stackIn_14_0 = this.field_H;
        }
        var3Lifetime1 = stackIn_14_0;
        return this.text.substring(var2Lifetime1, var3Lifetime1);
    }

    private final void scrollCaretIntoView(byte param0) {
        TextLayout var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        WidgetMetrics var10;
        TextLayout var11;
        WidgetMetrics var12;
        TextLayout var13;
        var8 = BachelorFridge.field_y;
        if (!this.field_D) {
          this.field_m = 0;
          this.field_o = 0;
          return;
        }
        if (param0 < -71) {
          if (!(this.renderer instanceof WidgetMetrics)) {
            return;
          }
          var12 = (WidgetMetrics) ((Object) this.renderer);
          var13 = var12.getTextLayout((UiWidget) (this), false);
          var4 = var13.getMaxLineRightX((byte) 124);
          var5 = var12.getTextAreaWidth((UiWidget) (this), false);
          var6 = var12.getFontLineHeight(-30983) >> 1;
          if (-var6 + var5 > var4) {
            this.field_o = 0;
            this.field_m = 0;
            return;
          }
          var7 = this.field_m + var13.getXForTextOffset(this.field_H, (byte) -99);
        } else {
          this.field_J = -15;
          if (!(this.renderer instanceof WidgetMetrics)) {
            return;
          }
          var10 = (WidgetMetrics) ((Object) this.renderer);
          var11 = var10.getTextLayout((UiWidget) (this), false);
          var3 = var11;
          var4 = var11.getMaxLineRightX((byte) 124);
          var5 = var10.getTextAreaWidth((UiWidget) (this), false);
          var6 = var10.getFontLineHeight(-30983) >> 1;
          if (-var6 + var5 > var4) {
            this.field_o = 0;
            this.field_m = 0;
            return;
          }
          var7 = this.field_m + var11.getXForTextOffset(this.field_H, (byte) -99);
        }
        if (var7 > var5 - var6) {
          this.field_m = -var7 + (var5 - var6 + this.field_m);
        } else {
          if (var6 > var7) {
            this.field_m = this.field_m + (var6 - var7);
          }
        }
        if (0 < this.field_m) {
          this.field_m = 0;
          return;
        }
        if (this.field_m >= -var5 + var6) {
          return;
        }
        this.field_m = var6 - var5;
    }

    void updateMouseOver(int param0, int param1, UiWidget param2, int param3) {
        RuntimeException var5 = null;
        int var6 = 0;
        WidgetMetrics var7 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          super.updateMouseOver(param0, param1, param2, param3 + 0);
          this.scrollCaretIntoView((byte) -75);
          if (param3 != 20) {
            return;
          }
          if (this.field_u != 1) {
            return;
          }
          if (this.renderer instanceof WidgetMetrics) {
            var7 = (WidgetMetrics) ((Object) this.renderer);
            var6 = var7.findTextOffsetAtScreenPosition((UiWidget) (this), PointerYAndBoardTileState.field_m, param0, param1, CreatureProfileDialog.field_p, (byte) -85);
            if (-1 != var6) {
              if (this.field_L &&
                this.field_J > var6 &&
                this.field_K < var6) {
                var6 = this.field_J;
              }
              this.field_H = var6;
            }
          }
          this.field_F = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_16_0 = var5;
          stackIn_16_1 = new StringBuilder().append("lka.O(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param3).append(')').toString());
        }
    }

    final void setText(byte param0, String param1, boolean param2) {
        int dupTemp$1 = 0;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == null) {
            param1 = "";
          }
          var4_int = -101 / ((param0 - 58) / 54);
          this.text = param1;
          var5 = param1.length();
          if (this.field_I != -1 &&
            this.field_I < var5) {
            this.text = this.text.substring(0, this.field_I);
          }
          dupTemp$1 = this.text.length();
          this.field_K = dupTemp$1;
          this.field_H = dupTemp$1;
          if (param2) {
            return;
          }
          this.notifyTextChanged((byte) -90);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_13_0 = var4;
          stackIn_13_1 = new StringBuilder().append("lka.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void copySelection(boolean param0) {
        try {
          String var2 = this.getSelectedText((byte) -53);
          if (!param0) {
            if (!(var2.length() <= 0)) {
              java.awt.Toolkit.getDefaultToolkit().getSystemClipboard().setContents((java.awt.datatransfer.Transferable) ((Object) new java.awt.datatransfer.StringSelection(this.getSelectedText((byte) -53))), (java.awt.datatransfer.ClipboardOwner) null);
            }
            return;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final boolean handleKey(int param0, int param1, char param2, UiWidget param3) {
        int dupTemp$0 = 0;
        boolean stackIn_27_1 = false;
        int stackIn_28_2 = 0;
        boolean stackIn_34_1 = false;
        int stackIn_35_2 = 0;
        RuntimeException stackIn_80_0 = null;
        StringBuilder stackIn_80_1 = null;
        String stackIn_81_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        UiWidget var6 = null;
        try {
          this.field_F = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
          if (param2 != 60 &&
            62 != param2) {
            if (32 <= param2 &&
              param2 <= 126) {
              if (this.field_H != this.field_K) {
                this.deleteSelection(param0 ^ -49);
              }
              if (-1 == this.field_I ||
                !(this.text.length() >= this.field_I)) {
                if (this.field_H < this.text.length()) {
                  this.text = this.text.substring(0, this.field_H) + param2 + this.text.substring(this.field_H, this.text.length());
                  this.field_H = this.field_H + 1;
                  this.field_K = this.field_H;
                } else {
                  this.text = this.text + param2;
                  dupTemp$0 = this.text.length();
                  this.field_H = dupTemp$0;
                  this.field_K = dupTemp$0;
                }
                this.notifyTextChanged((byte) -123);
              }
              return true;
            }
            if (param1 == 85) {
              if (this.field_H != this.field_K) {
                this.deleteSelection(120);
                return true;
              }
              if (this.field_H > 0) {
                this.field_K = this.field_H - 1;
                this.deleteSelection(111);
                return true;
              }
            } else {
              if (param1 == 101) {
                if (this.field_H != this.field_K) {
                  this.deleteSelection(param0 + 109);
                  return true;
                }
                if (this.field_H < this.text.length()) {
                  this.field_K = 1 + this.field_H;
                  this.deleteSelection(106);
                  return true;
                }
              } else {
                if (param1 == 13) {
                  this.clearText((byte) -85);
                  return true;
                }
                if (param1 != 96) {
                  if (97 != param1) {
                    if (param1 == 102) {
                      this.moveCaret(true, 0);
                      return true;
                    }
                    if (103 == param1) {
                      this.moveCaret(true, this.text.length());
                      return true;
                    }
                    if (84 == param1) {
                      this.submitText((byte) 52);
                      return true;
                    }
                    if (InvincibleEvent.field_q[82] &&
                      param1 == 65) {
                      this.cutSelection(81);
                      return true;
                    }
                    if (InvincibleEvent.field_q[82] &&
                      param1 == 66) {
                      this.copySelection(false);
                      return true;
                    }
                    if (InvincibleEvent.field_q[82] &&
                      param1 == 67) {
                      this.pasteClipboardText(104);
                      return true;
                    }
                  } else {
                    if (this.field_H < this.text.length()) {
                      stackIn_34_1 = true;
                      if (!InvincibleEvent.field_q[82]) {
                        stackIn_35_2 = 1 + this.field_H;
                      } else {
                        stackIn_35_2 = this.findNextWordBoundary((byte) -26);
                      }
                      this.moveCaret(stackIn_34_1, stackIn_35_2);
                      return true;
                    }
                  }
                } else {
                  if (this.field_H > 0) {
                    stackIn_27_1 = true;
                    if (InvincibleEvent.field_q[82]) {
                      stackIn_28_2 = this.findPreviousWordBoundary(0);
                    } else {
                      stackIn_28_2 = -1 + this.field_H;
                    }
                    this.moveCaret(stackIn_27_1, stackIn_28_2);
                    return true;
                  }
                }
              }
            }
            if (param0 == 10) {
              return false;
            }
            var6 = (UiWidget) null;
            this.pointerPressed(-24, 51, -40, -52, -18, (UiWidget) null, -94);
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_80_0 = var5;
          stackIn_80_1 = new StringBuilder().append("lka.I(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_81_2 = "null";
          } else {
            stackIn_81_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_80_0), ((StringBuilder) (Object) stackIn_80_1).append(stackIn_81_2).append(')').toString());
        }
    }

    private final void deleteSelection(int param0) {
        int var3 = 0;
        int var4 = 0;
        int var2 = -97 / ((43 - param0) / 38);
        if (this.field_H != this.field_K) {
          var3 = this.field_H <= this.field_K ? this.field_H : this.field_K;
          var4 = this.field_K < this.field_H ? this.field_H : this.field_K;
          this.field_H = var3;
          this.field_K = var3;
          this.text = this.text.substring(0, var3) + this.text.substring(var4, this.text.length());
          this.notifyTextChanged((byte) -106);
        }
    }

    final void draw(byte param0, int param1, int param2, int param3) {
        int var5 = 0;
        long var6 = 0L;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var5Lifetime4;
        int var5Lifetime5;
        long var6Lifetime1;
        int var5Lifetime3Lifetime1;
        if (null == this.renderer) {
          var5 = -91 / ((-20 - param0) / 54);
          return;
        }
        if (param2 != 0) {
          var5Lifetime1 = -91 / ((-20 - param0) / 54);
          return;
        }
        this.renderer.paintWidget(param3, (UiWidget) (this), 32679, param1, this.field_z);
        if (!(this.renderer instanceof WidgetMetrics)) {
          var5Lifetime2 = -91 / ((-20 - param0) / 54);
          return;
        }
        WidgetMetrics var8 = (WidgetMetrics) ((Object) this.renderer);
        if (this.field_K != this.field_H) {
          var8.paintSelection(this.field_K, -17394, param3, this.field_H, param1, (UiWidget) (this));
          var6 = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
          if ((-this.field_F + var6) % 1000L >= 500L) {
            var5Lifetime3 = -91 / ((-20 - param0) / 54);
            return;
          }
          var8.paintCaret((byte) -88, param1, (UiWidget) (this), this.field_H, param3);
          var5Lifetime3Lifetime1 = -91 / ((-20 - param0) / 54);
          return;
        }
        var6Lifetime1 = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
        if ((-this.field_F + var6Lifetime1) % 1000L >= 500L) {
          var5Lifetime4 = -91 / ((-20 - param0) / 54);
          return;
        }
        var8.paintCaret((byte) -88, param1, (UiWidget) (this), this.field_H, param3);
        var5Lifetime5 = -91 / ((-20 - param0) / 54);
    }

    static {
    }
}
