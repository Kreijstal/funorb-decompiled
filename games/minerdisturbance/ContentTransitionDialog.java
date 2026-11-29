/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ContentTransitionDialog extends ResizableModalDialog {
    private UiWidget field_hb;
    static int[] field_ib;
    private int field_kb;
    static boolean[] field_gb;
    private DialogTransitionStage field_cb;
    private int field_eb;
    static int[] field_db;
    private int field_fb;
    static QuickChatParameterType field_jb;
    static String field_lb;
    private int field_mb;
    private int field_Z;
    static int field_ab;
    private AlphaWidgetContainer field_bb;

    final static void openAppletRelativePage(java.applet.Applet param0, int param1, String param2) {
        try {
          java.net.URL var3 = null;
          Exception var3_ref = null;
          RuntimeException var3_ref2 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          StringBuilder stackIn_11_1 = null;
          String stackIn_12_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              if (param1 <= 47) {
                return;
              }
              var3 = new java.net.URL(param0.getCodeBase(), param2);
              var3 = MenuSelectionInput.buildAppletNavigationUrl(105, param0, var3);
              Bzip2State.openExternalUrl(param0, var3.toString(), 11050, true);
              return;
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var3_ref = (Exception) (Object) decompiledCaughtException;
              var3_ref.printStackTrace();
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var3_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var3_ref2;
            stackIn_8_1 = new StringBuilder().append("jk.I(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_12_2 = "null";
            } else {
              stackIn_12_2 = "{...}";
            }
            throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    void replaceContent(byte param0, UiWidget param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_hb = param1;
          if (param0 > -30) {
            return;
          }
          if (DialogResizeStage.field_a == this.field_cb) {
            this.resizeDialog(this.field_mb, true, this.field_hb.field_v + 12, this.field_hb.field_q + this.field_fb + 12);
            this.field_kb = 0;
            return;
          }
          if (DialogFadeOutState.field_a == this.field_cb) {
            return;
          }
          this.field_kb = 0;
          this.field_cb = DialogFadeOutState.field_a;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("jk.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final void finishResize(int param0) {
        if (null == this.field_cb) {
          super.finishResize(param0);
          return;
        }
        if (DisplayNameSelectionPanel.field_O != this.field_cb) {
          this.setCenteredSize(this.field_hb.field_q + 12 + this.field_fb, this.field_hb.field_v + 12, (byte) 55);
          this.installContent(28199, this.field_hb);
        } else {
          this.field_bb.field_L = 256;
          this.field_cb = null;
          super.finishResize(param0);
          return;
        }
        this.field_bb.field_L = 256;
        this.field_cb = null;
        super.finishResize(param0);
    }

    private final void installContent(int param0, UiWidget param1) {
        try {
          if (null != this.field_bb) {
            this.field_bb.unlink(34);
          }
          if (param1 != null) {
            param1.setBounds(param1.field_q, param0 ^ -28163, 6, param1.field_v, this.field_fb + 6);
            this.field_bb = new AlphaWidgetContainer(param1);
          } else {
            this.field_bb = new AlphaWidgetContainer();
          }
          this.addChild(-1, this.field_bb);
          if (param0 != 28199) {
            this.field_mb = -79;
          }
          this.field_hb = null;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "jk.N(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void releaseDeclaredStaticReferences(byte param0) {
        field_jb = null;
        field_ib = null;
        field_gb = null;
        field_db = null;
        field_lb = null;
        int var1 = -24 / ((10 - param0) / 39);
    }

    final static void postAwtWakeupEvent(int param0, PlatformTaskDispatcher param1, Object param2) {
        int var3_int = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        Throwable decompiledCaughtException = null;
        Exception var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        var4 = MinerDisturbance.field_ab;
        try {
          if (null == param1.field_p) {
            return;
          }
          for (var3_int = 0; var3_int < 50; var3_int++) {
            if (null != param1.field_p.peekEvent()) {
              MineEntity.sleepMillis(1L, -10309);
              continue;
            }
            break;
          }
          try {
            if (param0 != -23765) {
              return;
            }
            if (param2 == null) {
              return;
            }
            param1.field_p.postEvent((java.awt.AWTEvent) ((Object) new java.awt.event.ActionEvent(param2, 1001, "dummy")));
            return;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (Exception) (Object) decompiledCaughtException;
            return;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var3_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_18_0 = var3_ref;
          stackIn_18_1 = new StringBuilder().append("jk.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',');
          if (param2 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final void resizeCompleted(boolean param0) {
        if (this.field_cb == DialogFadeOutState.field_a) {
          return;
        }
        this.field_kb = 0;
        this.field_cb = DisplayNameSelectionPanel.field_O;
        this.installContent(28199, this.field_hb);
        this.field_bb.field_L = 0;
        if (param0) {
          this.field_hb = null;
          return;
        }
    }

    final boolean snapDialogAnimation(boolean param0) {
        if (param0) {
          return true;
        }
        this.finishResize(24619);
        return super.snapDialogAnimation(param0);
    }

    boolean handleKey(char param0, UiWidget param1, byte param2, int param3) {
        RuntimeException var5 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (this.field_bb == null) {
            return false;
          }
          if (98 == param3) {
            this.field_bb.takeFocus(param1, param2 + 199);
          }
          if (99 == param3) {
            this.field_bb.takeFocus(param1, param2 + 199);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_16_0 = var5;
          stackIn_16_1 = new StringBuilder().append("jk.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    boolean advanceDialogAnimation(int param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int fieldTemp$2 = 0;
        int var3 = MinerDisturbance.field_ab;
        if (param0 != -4) {
          this.field_Z = -38;
          if (null == this.field_cb) {
            return super.advanceDialogAnimation(param0 + 0);
          }
          if (DialogFadeOutState.field_a != this.field_cb) {
            if (this.field_cb != DisplayNameSelectionPanel.field_O) {
              return super.advanceDialogAnimation(param0 + 0);
            }
            fieldTemp$0 = this.field_kb + 1;
            this.field_kb = this.field_kb + 1;
            if (fieldTemp$0 != this.field_Z) {
              this.field_bb.field_L = (this.field_kb << 8) / this.field_Z;
              return super.advanceDialogAnimation(param0 + 0);
            }
            this.field_bb.field_L = 256;
            this.field_cb = null;
            return super.advanceDialogAnimation(param0 + 0);
          }
          fieldTemp$1 = this.field_kb + 1;
          this.field_kb = this.field_kb + 1;
          if (fieldTemp$1 == this.field_eb) {
            this.field_cb = DialogResizeStage.field_a;
            this.resizeDialog(this.field_mb, true, 12 + this.field_hb.field_v, 12 - (-this.field_fb - this.field_hb.field_q));
            this.field_bb.field_L = 0;
            this.field_kb = 0;
            return super.advanceDialogAnimation(param0 + 0);
          }
          this.field_bb.field_L = -((this.field_kb << 8) / this.field_eb) + 256;
          return super.advanceDialogAnimation(param0 + 0);
        }
        if (null == this.field_cb) {
          return super.advanceDialogAnimation(param0 + 0);
        }
        if (DialogFadeOutState.field_a != this.field_cb) {
          if (this.field_cb != DisplayNameSelectionPanel.field_O) {
            return super.advanceDialogAnimation(param0 + 0);
          }
          fieldTemp$2 = this.field_kb + 1;
          this.field_kb = this.field_kb + 1;
          if (fieldTemp$2 != this.field_Z) {
            this.field_bb.field_L = (this.field_kb << 8) / this.field_Z;
            return super.advanceDialogAnimation(param0 + 0);
          }
          this.field_bb.field_L = 256;
          this.field_cb = null;
          return super.advanceDialogAnimation(param0 + 0);
        }
        int fieldTemp$3 = this.field_kb + 1;
        this.field_kb = this.field_kb + 1;
        if (fieldTemp$3 == this.field_eb) {
          this.field_cb = DialogResizeStage.field_a;
          this.resizeDialog(this.field_mb, true, 12 + this.field_hb.field_v, 12 - (-this.field_fb - this.field_hb.field_q));
          this.field_bb.field_L = 0;
          this.field_kb = 0;
          return super.advanceDialogAnimation(param0 + 0);
        }
        this.field_bb.field_L = -((this.field_kb << 8) / this.field_eb) + 256;
        return super.advanceDialogAnimation(param0 + 0);
    }

    ContentTransitionDialog(ModalDialogHost param0, UiWidget param1, int param2, int param3, int param4) {
        super(param0, 12 + param1.field_v, param1.field_q + param2 + 12);
        try {
          this.field_fb = param2;
          this.field_mb = param4;
          this.field_Z = param3;
          this.field_eb = param3;
          this.installContent(28199, param1);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "jk.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    static {
        field_lb = "Loading Super Volcano...";
        field_ib = new int[128];
        field_ab = 0;
        field_jb = new QuickChatParameterType(7, 0, 1, 1);
    }
}
