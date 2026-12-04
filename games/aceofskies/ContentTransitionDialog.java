/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ContentTransitionDialog extends ResizableModalDialog {
    private AlphaWidgetContainer field_M;
    private int field_K;
    static int[] field_Q;
    private int field_S;
    static String field_L;
    private int field_O;
    private int field_N;
    private FixedPointOrientationSupport field_R;
    private int field_J;
    private UiWidget field_P;

    final void resizeCompleted(byte param0) {
        if (RendererContextState.field_g == this.field_R) {
          return;
        }
        this.field_R = GraphicsRenderer.field_b;
        this.field_K = 0;
        if (param0 < -28) {
          this.installContent(this.field_P, -15291);
          this.field_P = null;
          this.field_M.field_u = 0;
          return;
        }
        this.advanceDialogAnimation(-95);
        this.installContent(this.field_P, -15291);
        this.field_P = null;
        this.field_M.field_u = 0;
    }

    final boolean snapDialogAnimation(int param0) {
        this.finishResize((byte) 82);
        int var2 = -118 / ((20 - param0) / 62);
        return super.snapDialogAnimation(126);
    }

    final void finishResize(byte param0) {
        if (param0 <= 26) {
          this.advanceDialogAnimation(127);
          if (null == this.field_R) {
            super.finishResize((byte) 101);
            return;
          }
          if (GraphicsRenderer.field_b != this.field_R) {
            this.setCenteredSize(12 + this.field_P.field_q, (byte) 29, this.field_P.field_n + this.field_N + 12);
            this.installContent(this.field_P, -15291);
          } else {
            this.field_R = null;
            this.field_M.field_u = 256;
            super.finishResize((byte) 101);
            return;
          }
          this.field_R = null;
          this.field_M.field_u = 256;
          super.finishResize((byte) 101);
          return;
        }
        if (null == this.field_R) {
          super.finishResize((byte) 101);
          return;
        }
        if (GraphicsRenderer.field_b != this.field_R) {
          this.setCenteredSize(12 + this.field_P.field_q, (byte) 29, this.field_P.field_n + this.field_N + 12);
          this.installContent(this.field_P, -15291);
        } else {
          this.field_R = null;
          this.field_M.field_u = 256;
          super.finishResize((byte) 101);
          return;
        }
        this.field_R = null;
        this.field_M.field_u = 256;
        super.finishResize((byte) 101);
    }

    void replaceContent(UiWidget param0, int param1) {
        String stackIn_11_2 = null;
        try {
          if (param1 != -30244) {
            this.field_N = -48;
          }
          this.field_P = param0;
          if (this.field_R == AccountTermsNoticeState.field_a) {
            this.resizeDialog(param1 + 30131, this.field_P.field_n + 12 + this.field_N, this.field_P.field_q + 12, this.field_S);
            this.field_K = 0;
            return;
          }
          if (this.field_R == RendererContextState.field_g) {
            return;
          }
          this.field_K = 0;
          this.field_R = RendererContextState.field_g;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_10_0 = var3;
          StringBuilder stackIn_10_1 = new StringBuilder().append("dg.CA(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    boolean advanceDialogAnimation(int param0) {
        int var3 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (this.field_R != null) {
          if (this.field_R == RendererContextState.field_g) {
            int fieldTemp$0 = this.field_K + 1;
            this.field_K = this.field_K + 1;
            if (fieldTemp$0 != this.field_O) {
              this.field_M.field_u = 256 - (this.field_K << 8) / this.field_O;
              if (param0 != 11) {
                this.resizeCompleted((byte) 126);
                return super.advanceDialogAnimation(11);
              }
              return super.advanceDialogAnimation(11);
            }
            this.field_R = AccountTermsNoticeState.field_a;
            this.resizeDialog(-34, this.field_N + (12 + this.field_P.field_n), this.field_P.field_q + 12, this.field_S);
            this.field_K = 0;
            this.field_M.field_u = 0;
            if (param0 != 11) {
              this.resizeCompleted((byte) 126);
              return super.advanceDialogAnimation(11);
            }
            return super.advanceDialogAnimation(11);
          }
          if (GraphicsRenderer.field_b != this.field_R) {
            if (param0 == 11) {
              return super.advanceDialogAnimation(11);
            }
            this.resizeCompleted((byte) 126);
            return super.advanceDialogAnimation(11);
          }
          int fieldTemp$1 = this.field_K + 1;
          this.field_K = this.field_K + 1;
          if (fieldTemp$1 == this.field_J) {
            this.field_R = null;
            this.field_M.field_u = 256;
            if (param0 == 11) {
              return super.advanceDialogAnimation(11);
            }
            this.resizeCompleted((byte) 126);
            return super.advanceDialogAnimation(11);
          }
          this.field_M.field_u = (this.field_K << 8) / this.field_J;
          if (param0 == 11) {
            return super.advanceDialogAnimation(11);
          }
          this.resizeCompleted((byte) 126);
          return super.advanceDialogAnimation(11);
        }
        if (param0 == 11) {
          return super.advanceDialogAnimation(11);
        }
        this.resizeCompleted((byte) 126);
        return super.advanceDialogAnimation(11);
    }

    boolean handleKey(int param0, int param1, char param2, UiWidget param3) {
        String stackIn_15_2 = null;
        try {
          int var5_int = 71 % ((-53 - param0) / 33);
          if (super.handleKey(82, param1, param2, param3)) {
            return true;
          }
          if (this.field_M == null) {
            return false;
          }
          if (param1 == 98) {
            this.field_M.takeFocus(param3, (byte) -42);
          }
          if (param1 == 99) {
            this.field_M.takeFocus(param3, (byte) -42);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_14_0 = var5;
          StringBuilder stackIn_14_1 = new StringBuilder().append("dg.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    private final void installContent(UiWidget param0, int param1) {
        String stackIn_11_2 = null;
        try {
          if (this.field_M != null) {
            this.field_M.unlink(-127);
          }
          if (param0 == null) {
            this.field_M = new AlphaWidgetContainer();
          } else {
            param0.setBounds(param0.field_n, 6, this.field_N + 6, param0.field_q, (byte) 124);
            this.field_M = new AlphaWidgetContainer(param0);
          }
          this.addChild(this.field_M, 1);
          this.field_P = null;
          if (param1 == -15291) {
            return;
          }
          this.field_O = -42;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_10_0 = var3;
          StringBuilder stackIn_10_1 = new StringBuilder().append("dg.KB(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearContentTransitionDialogReferences(int param0) {
        field_L = null;
        if (param0 != 12) {
          ContentTransitionDialog.shouldAttemptGameReconnect(-73);
          field_Q = null;
          return;
        }
        field_Q = null;
    }

    ContentTransitionDialog(ModalDialogHost param0, UiWidget param1, int param2, int param3, int param4) {
        super(param0, param1.field_q + 12, param2 + 12 + param1.field_n);
        try {
          this.field_S = param4;
          this.field_J = param3;
          this.field_O = param3;
          this.field_N = param2;
          this.installContent(param1, -15291);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "dg.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static boolean shouldAttemptGameReconnect(int param0) {
        if (param0 != 27711) {
          return false;
        }
        if (10 > SoundCache.field_d) {
          return false;
        }
        if (!QuickChatParameterTypes.field_b) {
          return !FlightMusicTrackBank.isGameConnectionEstablished(-90) ? true : false;
        }
        return false;
    }

    static {
        field_Q = new int[2];
        field_L = "Please enter your age in years";
    }
}
