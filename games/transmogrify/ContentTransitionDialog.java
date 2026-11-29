/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ContentTransitionDialog extends ResizableModalDialog {
    private int field_X;
    private DialogTransitionState field_W;
    private UiWidget field_V;
    static MenuSelectionInput field_S;
    private int field_ab;
    static int[] field_T;
    private int field_P;
    static int field_Q;
    private int field_U;
    private AlphaWidgetContainer field_Z;
    static boolean field_bb;
    static Sprite field_R;
    private int field_Y;

    boolean advanceDialogAnimation(int param0) {
        int fieldTemp$2 = 0;
        int fieldTemp$3 = 0;
        int var3;
        var3 = Transmogrify.field_A ? 1 : 0;
        if (null == this.field_W) {
          if (param0 == 0) {
            return super.advanceDialogAnimation(0);
          }
          this.finishResize(-97);
          return super.advanceDialogAnimation(0);
        }
        if (this.field_W == ArchiveNetworkClient.field_r) {
          fieldTemp$2 = this.field_ab + 1;
          this.field_ab = this.field_ab + 1;
          if (fieldTemp$2 != this.field_P) {
            this.field_Z.field_A = -((this.field_ab << 8) / this.field_P) + 256;
          } else {
            this.field_W = SliderRenderer.field_d;
            this.resizeDialog(0, 12 + this.field_V.field_l, this.field_V.field_h + 12 + this.field_U, this.field_Y);
            this.field_ab = 0;
            this.field_Z.field_A = 0;
          }
          if (param0 == 0) {
            return super.advanceDialogAnimation(0);
          }
          this.finishResize(-97);
          return super.advanceDialogAnimation(0);
        }
        if (this.field_W != LoginFieldValue.field_b) {
          if (param0 == 0) {
            return super.advanceDialogAnimation(0);
          }
          this.finishResize(-97);
          return super.advanceDialogAnimation(0);
        }
        fieldTemp$3 = this.field_ab + 1;
        this.field_ab = this.field_ab + 1;
        if (this.field_X != fieldTemp$3) {
          this.field_Z.field_A = (this.field_ab << 8) / this.field_X;
        } else {
          this.field_Z.field_A = 256;
          this.field_W = null;
        }
        if (param0 == 0) {
          return super.advanceDialogAnimation(0);
        }
        this.finishResize(-97);
        return super.advanceDialogAnimation(0);
    }

    ContentTransitionDialog(ModalDialogHost param0, UiWidget param1, int param2, int param3, int param4) {
        super(param0, 12 + param1.field_l, param1.field_h + 12 + param2);
        try {
          this.field_U = param2;
          this.field_X = param3;
          this.field_P = param3;
          this.field_Y = param4;
          this.installContent((byte) 97, param1);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "a.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    private final void installContent(byte param0, UiWidget param1) {
        if (null != this.field_Z) {
          this.field_Z.unlink(5);
        }
        if (param0 < 68) {
          return;
        }
        try {
          if (param1 != null) {
            param1.setBounds(28, 6 + this.field_U, 6, param1.field_l, param1.field_h);
            this.field_Z = new AlphaWidgetContainer(param1);
          } else {
            this.field_Z = new AlphaWidgetContainer();
          }
          this.addChild((UiWidget) (this.field_Z), (byte) -88);
          this.field_V = null;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "a.SB(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void resizeCompleted(byte param0) {
        if (this.field_W == ArchiveNetworkClient.field_r) {
          return;
        }
        this.field_ab = 0;
        this.field_W = LoginFieldValue.field_b;
        this.installContent((byte) 101, this.field_V);
        this.field_Z.field_A = 0;
        this.field_V = null;
        if (param0 != -2) {
          UiWidget var3 = (UiWidget) null;
          this.replaceContent(-120, (UiWidget) null);
        }
    }

    final void finishResize(int param0) {
        if (this.field_W != null) {
          if (LoginFieldValue.field_b != this.field_W) {
            this.setCenteredSize(12 + this.field_V.field_l, 12 + this.field_U + this.field_V.field_h, false);
            this.installContent((byte) 93, this.field_V);
          }
          this.field_W = null;
          this.field_Z.field_A = 256;
        }
        if (param0 == 27830) {
          super.finishResize(param0 + 0);
          return;
        }
        this.resizeCompleted((byte) 73);
        super.finishResize(param0 + 0);
    }

    final boolean snapDialogAnimation(byte param0) {
        this.finishResize(param0 + 27927);
        if (param0 != -97) {
          return true;
        }
        return super.snapDialogAnimation((byte) -97);
    }

    void replaceContent(int param0, UiWidget param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_V = param1;
          var3_int = 115 % ((param0 - 34) / 54);
          if (SliderRenderer.field_d == this.field_W) {
            this.resizeDialog(0, 12 + this.field_V.field_l, this.field_U + (12 + this.field_V.field_h), this.field_Y);
            this.field_ab = 0;
            return;
          }
          if (ArchiveNetworkClient.field_r == this.field_W) {
            return;
          }
          this.field_ab = 0;
          this.field_W = ArchiveNetworkClient.field_r;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("a.RB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static void detachKeyboardListeners(int param0, java.awt.Component param1) {
        try {
          param1.removeKeyListener(ArchiveIndex.field_n);
          param1.removeFocusListener(ArchiveIndex.field_n);
          TileRack.field_b = -1;
          if (param0 < 36) {
            field_S = (MenuSelectionInput) null;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "a.UB(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_T = null;
        field_S = null;
        field_R = null;
        if (param0 != -13) {
          field_T = (int[]) null;
        }
    }

    boolean handleKey(int param0, UiWidget param1, byte param2, char param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, (byte) 122, param3)) {
            return true;
          }
          if (null != this.field_Z) {
            if (98 == param0) {
              this.field_Z.takeFocus(param1, -90);
            }
            if (param0 == 99) {
              this.field_Z.takeFocus(param1, -24);
            }
          }
          var5_int = -38 % ((param2 - 65) / 55);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("a.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_Q = 20;
        field_S = new MenuSelectionInput(2);
    }
}
