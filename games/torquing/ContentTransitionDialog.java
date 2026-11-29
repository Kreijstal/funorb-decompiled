/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ContentTransitionDialog extends ResizableModalDialog {
    private int field_P;
    private int field_O;
    private int field_W;
    static AccountConnectionPhase field_U;
    private int field_R;
    private int field_N;
    private ShapeRasterState field_S;
    static byte[] field_X;
    private UiWidget field_V;
    static volatile long field_Q;
    private AlphaWidgetContainer field_T;

    private final void installContent(byte param0, UiWidget param1) {
        try {
          if (null != this.field_T) {
            this.field_T.unlink(0);
          }
          int var3_int = 54 % ((-33 - param0) / 56);
          if (param1 != null) {
            param1.setBounds((byte) 125, 6, this.field_N + 6, param1.height, param1.width);
            this.field_T = new AlphaWidgetContainer(param1);
          } else {
            this.field_T = new AlphaWidgetContainer();
          }
          this.addChild(this.field_T, -6938);
          this.field_V = null;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "aa.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    void replaceContent(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_V = param0;
          if (param1 != 33) {
            return;
          }
          if (this.field_S == IsaacCipher.field_b) {
            this.resizeDialog(this.field_N + 12 + this.field_V.height, (byte) -15, this.field_O, this.field_V.width + 12);
            this.field_P = 0;
            return;
          }
          if (this.field_S == TextFieldValidator.field_j) {
            return;
          }
          this.field_S = TextFieldValidator.field_j;
          this.field_P = 0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("aa.A(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    ContentTransitionDialog(ModalDialogHost param0, UiWidget param1, int param2, int param3, int param4) {
        super(param0, param1.width + 12, param1.height + 12 + param2);
        try {
          this.field_R = param3;
          this.field_W = param3;
          this.field_O = param4;
          this.field_N = param2;
          this.installContent((byte) -124, param1);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "aa.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_X = null;
        if (param0 != 0) {
          return;
        }
        field_U = null;
    }

    boolean advanceDialogAnimation(int param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int var3 = Torquing.field_u;
        if (this.field_S != null) {
          if (this.field_S == TextFieldValidator.field_j) {
            fieldTemp$0 = this.field_P + 1;
            this.field_P = this.field_P + 1;
            if (this.field_W != fieldTemp$0) {
              this.field_T.field_D = 256 - (this.field_P << 8) / this.field_W;
              if (param0 != -7) {
                this.resizeCompleted((byte) 13);
                return super.advanceDialogAnimation(param0 + 0);
              }
              return super.advanceDialogAnimation(param0 + 0);
            }
            this.field_S = IsaacCipher.field_b;
            this.resizeDialog(this.field_V.height + (12 + this.field_N), (byte) -15, this.field_O, 12 + this.field_V.width);
            this.field_T.field_D = 0;
            this.field_P = 0;
            if (param0 != -7) {
              this.resizeCompleted((byte) 13);
              return super.advanceDialogAnimation(param0 + 0);
            }
            return super.advanceDialogAnimation(param0 + 0);
          }
          if (MaskBlendTextureOperation.field_s != this.field_S) {
            if (param0 == -7) {
              return super.advanceDialogAnimation(param0 + 0);
            }
            this.resizeCompleted((byte) 13);
            return super.advanceDialogAnimation(param0 + 0);
          }
          fieldTemp$1 = this.field_P + 1;
          this.field_P = this.field_P + 1;
          if (this.field_R != fieldTemp$1) {
            this.field_T.field_D = (this.field_P << 8) / this.field_R;
            if (param0 == -7) {
              return super.advanceDialogAnimation(param0 + 0);
            }
            this.resizeCompleted((byte) 13);
            return super.advanceDialogAnimation(param0 + 0);
          }
          this.field_T.field_D = 256;
          this.field_S = null;
          if (param0 == -7) {
            return super.advanceDialogAnimation(param0 + 0);
          }
          this.resizeCompleted((byte) 13);
          return super.advanceDialogAnimation(param0 + 0);
        }
        if (param0 == -7) {
          return super.advanceDialogAnimation(param0 + 0);
        }
        this.resizeCompleted((byte) 13);
        return super.advanceDialogAnimation(param0 + 0);
    }

    boolean handleKey(int param0, UiWidget param1, char param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = 55 % ((-33 - param3) / 57);
          if (super.handleKey(param0, param1, param2, 36)) {
            return true;
          }
          if (this.field_T == null) {
            return false;
          }
          if (param0 == 98) {
            this.field_T.takeFocus(param1, false);
          }
          if (param0 == 99) {
            this.field_T.takeFocus(param1, false);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("aa.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void finishResize(int param0) {
        if (null == this.field_S) {
          super.finishResize(param0);
          return;
        }
        if (MaskBlendTextureOperation.field_s != this.field_S) {
          this.setCenteredSize(this.field_V.width + 12, (byte) -25, this.field_N + 12 + this.field_V.height);
          this.installContent((byte) -101, this.field_V);
        } else {
          this.field_S = null;
          this.field_T.field_D = 256;
          super.finishResize(param0);
          return;
        }
        this.field_S = null;
        this.field_T.field_D = 256;
        super.finishResize(param0);
    }

    final void resizeCompleted(byte param0) {
        if (TextFieldValidator.field_j == this.field_S) {
          return;
        }
        this.field_S = MaskBlendTextureOperation.field_s;
        this.field_P = 0;
        if (param0 > 122) {
          this.installContent((byte) 83, this.field_V);
          this.field_V = null;
          this.field_T.field_D = 0;
          return;
        }
        ContentTransitionDialog.clearDeclaredStaticReferences(2);
        this.installContent((byte) 83, this.field_V);
        this.field_V = null;
        this.field_T.field_D = 0;
    }

    final boolean snapDialogAnimation(byte param0) {
        this.finishResize(0);
        if (param0 < 114) {
          return false;
        }
        return super.snapDialogAnimation((byte) 122);
    }

    static {
        field_U = new AccountConnectionPhase();
        field_Q = 0L;
        field_X = new byte[520];
    }
}
