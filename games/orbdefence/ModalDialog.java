/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ModalDialog extends DequeWidgetContainer {
    boolean field_A;
    static int field_B;
    static String field_E;
    private ModalDialogHost field_C;
    static String field_F;
    private int field_D;

    private final int getTargetAlpha(boolean param0) {
        if (param0) {
          this.field_A = false;
        }
        return this.field_A ? this != this.field_C.getTopOpenDialog(3469) ? 0 : 256 : 0;
    }

    final void setCenteredSize(int param0, byte param1, int param2) {
        this.setBounds(TextLineMetrics.field_a - param2 >> 1, AppletSessionCookieSupport.field_d - param0 >> 1, param0, (byte) -90, param2);
        if (param1 != -81) {
          field_E = (String) null;
        }
    }

    boolean snapDialogAnimation(int param0) {
        int discarded$1 = 0;
        boolean stackIn_6_0 = false;
        if (param0 != 194) {
          discarded$1 = this.getTargetAlpha(true);
        }
        this.field_D = this.getTargetAlpha(false);
        stackIn_6_0 = (this.field_D == 0) && (!this.field_A);
        return stackIn_6_0;
    }

    boolean advanceDialogAnimation(boolean param0) {
        int var2;
        int var3;
        boolean stackIn_9_0 = false;
        var2 = this.getTargetAlpha(param0);
        var3 = var2 - this.field_D;
        if (var3 > 0) {
          this.field_D = this.field_D + (var3 + 8 - 1) / 8;
        }
        if (var3 < 0) {
          this.field_D = this.field_D + (-16 + (var3 + 1)) / 16;
        }
        stackIn_9_0 = (0 == this.field_D) && (0 == var2) && (!this.field_A);
        return stackIn_9_0;
    }

    final static void showEmptyLoginForm(int param0) {
        if (param0 != -16) {
          field_E = (String) null;
        }
        TextLineMetrics.replaceAccountContentWithLoginForm((String) null, param0 + 16, "");
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        if (this.field_D == 0) {
          return;
        }
        if (this.field_D >= 256) {
          if (param1 != 0) {
            return;
          }
          this.drawDialogBackground(param3 + this.field_s, param0 + this.field_n, -9111);
          super.drawWidget(param0, param1, param2 + 0, param3);
          return;
        }
        if (WorldParticle.field_f == null ||
          !(this.field_m <= WorldParticle.field_f.field_o) ||
          !(WorldParticle.field_f.field_k >= this.field_r)) {
          WorldParticle.field_f = new RgbSprite(this.field_m, this.field_r);
        }
        CanvasRenderingSupport.bindSpriteRasterBuffer(param2 ^ -1048454, WorldParticle.field_f);
        SoftwareRasterizer.clearRaster();
        this.drawDialogBackground(0, 0, -9111);
        super.drawWidget(-param0 - this.field_n, param1, param2, -this.field_s - param3);
        ValidatedTextField.popRasterState((byte) -105);
        WorldParticle.field_f.drawWithOpacity(param3 + this.field_s, param0 + this.field_n, this.field_D);
    }

    ModalDialog(ModalDialogHost param0, int param1, int param2) {
        super(TextLineMetrics.field_a - param1 >> 1, -param2 + AppletSessionCookieSupport.field_d >> 1, param1, param2, (WidgetRenderer) null);
        try {
          this.field_C = param0;
          this.field_A = false;
          this.field_D = 0;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "sg.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    abstract void drawDialogBackground(int param0, int param1, int param2);

    final static boolean needsGameLogin(boolean param0) {
        boolean stackIn_7_0 = false;
        if (!param0) {
          return true;
        }
        stackIn_7_0 = (TextFieldValidator.field_k >= 10) && (!PendingRankingRequest.field_k) && (!GameSocketState.isGameSocketLoggedIn(23236));
        return stackIn_7_0;
    }

    final static EmailValidationError validateEmailDomain(int param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        String[] var3 = null;
        String[] var4 = null;
        int var5 = 0;
        String var6 = null;
        EmailValidationError var7 = null;
        int var8 = 0;
        EmailValidationError stackIn_4_0 = null;
        EmailValidationError stackIn_8_0 = null;
        EmailValidationError stackIn_13_0 = null;
        EmailValidationError stackIn_18_0 = null;
        EmailValidationError stackIn_21_0 = null;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = OrbDefence.field_D ? 1 : 0;
        try {
          var2_int = param1.length();
          if (var2_int == 0) {
            stackIn_4_0 = ValidatedTextField.field_M;
            return stackIn_4_0;
          }
          if (var2_int > 255) {
            stackIn_8_0 = MenuRasterAndAnimationSupport.field_c;
            return stackIn_8_0;
          }
          if (param0 != -1326) {
            field_B = -11;
          }
          var3 = NanoFrameTimer.splitOnCharacter(-121, '.', param1);
          if (var3.length < 2) {
            stackIn_13_0 = ValidatedTextField.field_M;
            return stackIn_13_0;
          }
          var4 = var3;
          var5 = 0;
          while (true) {
            if (var5 >= var4.length) {
              stackIn_21_0 = ProgressMessageDialog.rejectNumericEmailLabel(var3[-1 + var3.length], (byte) 118);
              return stackIn_21_0;
            }
            var6 = var4[var5];
            var7 = PasswordTextPainter.validateEmailDomainLabel(0, var6);
            if (var7 == null) {
              var5++;
              continue;
            }
            break;
          }
          stackIn_18_0 = var7;
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_24_0 = var2;
          stackIn_24_1 = new StringBuilder().append("sg.QB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    final UiWidget getFocusedChild(byte param0) {
        UiWidget var2 = super.getFocusedChild(param0);
        if (var2 != null) {
          return var2;
        }
        return (UiWidget) (this);
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_F = null;
        field_E = null;
        int var1 = 30 / ((param0 + 17) / 47);
    }

    static {
        field_F = "Passwords must be between 5 and 20 characters long";
    }
}
