/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GuestPlayConfirmationForm extends WidgetContainer implements WidgetActivationListener {
    private InteractiveWidget field_C;
    static int field_E;
    private InteractiveWidget field_D;
    private InteractiveWidget field_B;
    static ResourceArchive field_F;

    final boolean handleKey(int param0, UiWidget param1, char param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        boolean stackIn_9_0 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = 61 / ((param3 + 33) / 57);
          if (super.handleKey(param0, param1, param2, -94)) {
            return true;
          }
          if (param0 == 98) {
            stackIn_6_0 = this.focusPreviousChild((byte) -91, param1);
            return stackIn_6_0;
          }
          if (99 != param0) {
            return false;
          }
          stackIn_9_0 = this.focusNextChild(param1, -9928);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_14_0 = var5;
          stackIn_14_1 = new StringBuilder().append("fm.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void drawWidget(int param0, byte param1, int param2, int param3) {
        int var5 = param3 + this.x;
        int var6 = param2 + this.y;
        if (param1 > -7) {
          field_E = 119;
        }
        TranslucentSpriteLayer.field_e.drawParagraph(FootballSkinMesh.field_U, 20 + var5, var6 + 20, -40 + this.width, -50 + this.height, 16777215, -1, 1, 0, TranslucentSpriteLayer.field_e.field_x);
        super.drawWidget(param0, (byte) -112, param2, param3);
    }

    final static int countCharacterOccurrences(int param0, char param1, CharSequence param2) {
        int var5 = 0;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var6 = 0;
        int stackIn_8_0 = 0;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = Torquing.field_u;
        try {
          var3_int = param0;
          var4 = param2.length();
          for (var5 = 0; var4 > var5; var5++) {
            if (param2.charAt(var5) == param1) {
              var3_int++;
            }
          }
          stackIn_8_0 = var3_int;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("fm.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final static boolean isSupportedCp1252KeyCharacter(byte param0, char param1) {
        int var3 = 0;
        char[] var2 = null;
        RuntimeException var2_ref = null;
        int var4 = 0;
        int var5 = 0;
        char[] var6 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = Torquing.field_u;
        try {
          if (param0 != 32) {
            field_E = -78;
          }
          if ((0 >= param1 ||
            param1 >= 128) &&
            (param1 < 160 ||
            param1 > 255)) {
            if (param1 != 0) {
              var6 = Cp1252ExtensionTable.field_c;
              var2 = var6;
              for (var3 = 0; var3 < var6.length; var3++) {
                var4 = var6[var3];
                if (param1 == var4) {
                  return true;
                }
              }
            }
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var2_ref), "fm.E(" + param0 + ',' + param1 + ')');
        }
    }

    final static void beginLogin(boolean param0, int param1, String param2, String param3) {
        MembershipTextResources.field_a = param3;
        MenuScreenState.field_g = param2;
        if (param1 != -78) {
          return;
        }
        try {
          MenuTransitionSupport.showWaitingDialog(LongArrayPoolEntry.field_m, (byte) -79, param0);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "fm.F(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    public final void onWidgetActivated(byte param0, InteractiveWidget param1, int param2, int param3, int param4) {
        int var7 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var7 = Torquing.field_u;
        try {
          if (param0 > -85) {
            return;
          }
          if (this.field_D != param1) {
            if (param1 != this.field_C) {
              if (this.field_B == param1) {
                LevelEntity.closeValidationAndSetDialogMode((byte) 90);
              }
            } else {
              ViewportSizingController.openRegistrationPanel(11);
            }
          } else {
            RankingRequest.showEmptyLoginForm(9);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_13_0 = var6;
          stackIn_13_1 = new StringBuilder().append("fm.NA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public GuestPlayConfirmationForm() {
        super(0, 0, 476, 225, (WidgetRenderer) null);
        this.field_C = new InteractiveWidget(CubicCurveRasterizer.field_e, (WidgetEventListener) null);
        this.field_D = new InteractiveWidget(RichTextLayout.field_k, (WidgetEventListener) null);
        this.field_B = new InteractiveWidget(FrameTimer.field_c, (WidgetEventListener) null);
        ThemedButtonRenderer var1 = new ThemedButtonRenderer();
        this.field_C.renderer = (WidgetRenderer) ((Object) var1);
        this.field_D.renderer = (WidgetRenderer) ((Object) var1);
        this.field_B.renderer = (WidgetRenderer) ((Object) var1);
        int var2 = 4;
        int var3 = 326;
        int var4 = var3 - var2 >> 1;
        this.field_D.setBounds((byte) -52, this.width - var3 >> 1, -var2 + (-48 + this.height), 30, var4);
        this.field_B.setBounds((byte) 126, (this.width - var3 >> 1) + var4 + var2, -var2 + (-48 + this.height), 30, var4);
        this.field_C.setBounds((byte) 124, -var3 + this.width >> 1, -78 + this.height - var2 * 2, 30, var3);
        this.field_D.listener = (WidgetEventListener) (this);
        this.field_C.listener = (WidgetEventListener) (this);
        this.field_B.listener = (WidgetEventListener) (this);
        this.field_C.field_n = MatchingFieldValidator.field_q;
        this.field_B.field_n = ScaledRectangle.field_m;
        this.addChild(this.field_D, -6938);
        this.addChild(this.field_C, -6938);
        this.addChild(this.field_B, -6938);
    }

    public static void clearGuestFormArchive(int param0) {
        if (param0 >= -11) {
          GuestPlayConfirmationForm.isSupportedCp1252KeyCharacter((byte) -83, 'K');
        }
        field_F = null;
    }

    final static boolean isRepeatedCharacterString(byte param0, String param1) {
        int var3 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = Torquing.field_u;
        try {
          var2_int = param1.charAt(0);
          for (var3 = 1; param1.length() > var3; var3++) {
            if (var2_int != param1.charAt(var3)) {
              return false;
            }
          }
          if (param0 > -66) {
            field_F = (ResourceArchive) null;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("fm.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    static {
    }
}
