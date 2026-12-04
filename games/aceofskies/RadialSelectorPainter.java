/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RadialSelectorPainter implements WidgetRenderer {
    private BitmapFont field_c;
    private int field_d;
    private int field_e;
    private int field_a;
    private int field_g;
    private int field_b;
    private int field_f;
    private int field_h;

    public final void paintWidget(boolean param0, int param1, int param2, UiWidget param3, int param4) {
        try {
          RadialSelectorWidget var14 = !(param3 instanceof RadialSelectorWidget) ? null : (RadialSelectorWidget) (param3);
          SoftwareRasterizer.fillRectangle(param3.field_p + param2, param4 + param3.field_h, param3.field_q, param3.field_n, this.field_b);
          if (var14 != null) {
          }
          int var7 = param2 + (param3.field_p + var14.field_C);
          int var8 = param4 + param3.field_h + var14.field_x;
          SoftwareRasterizer.fillCircle(var7, var8, var14.field_A, this.field_g);
          if (var14.field_B != -1) {
            double var9 = 3.141592653589793 * (double)var14.field_B * 2.0 / (double)var14.field_w;
            int var11 = (int)(-Math.sin(var9) * (double)var14.field_A);
            int var12 = (int)(Math.cos(var9) * (double)var14.field_A);
            SoftwareRasterizer.fillCircle(var7 + var11, var8 + var12, 1, this.field_f);
          }
          SoftwareRasterizer.fillCircle(var7, var8, 2, 1);
          double var9Lifetime1 = 2.0 * ((double)var14.field_y * 3.141592653589793) / (double)var14.field_w;
          int var11Lifetime1 = (int)(-Math.sin(var9Lifetime1) * (double)var14.field_A);
          int var12Lifetime1 = (int)(Math.cos(var9Lifetime1) * (double)var14.field_A);
          SoftwareRasterizer.drawLine(var7, var8, var7 + var11Lifetime1, var12Lifetime1 + var8, 1);
          if (param1 != -7592) {
            this.field_e = 72;
          }
          if (this.field_c != null) {
            int var13 = var14.field_C + var14.field_A + this.field_d;
            this.field_c.drawParagraph(param3.field_f, param2 + param3.field_p + var13, param3.field_h + param4 + this.field_h, param3.field_q - var13 - this.field_d, -(this.field_d << 1) + param3.field_n, this.field_a, this.field_e, 1, 1, 0);
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "de.B(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    final static void attachMouseListeners(java.awt.Component param0, boolean param1) {
        String stackIn_5_2 = null;
        try {
          param0.addMouseListener(PointerListenerState.field_b);
          param0.addMouseMotionListener(PointerListenerState.field_b);
          param0.addFocusListener(PointerListenerState.field_b);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_4_0 = var2;
          StringBuilder stackIn_4_1 = new StringBuilder().append("de.C(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(')').toString());
        }
    }

    final static int pollAccountDialogInputResult(byte param0) {
        int var2 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (param0 != 92) {
            int stackIn_3_0 = -79;
            return stackIn_3_0;
          }
          AgeValidator.field_f.processPointerInput(DefaultSteeringModeState.field_b, true, LegacyOpenGlWaterTextureBank.field_k, true);
          AgeValidator.field_f.advanceDialogs((byte) -117);
          while (NameSuggestionsPanel.pollKeyboardEvent((byte) -127)) {
            AgeValidator.field_f.processKeyInput(param0 - 42, AccountServiceResult.field_e, OpenGlAnimatedTextureProgramEffect.lastKeyCode);
          }
          if (-1 != InstrumentEnvelope.field_c) {
            int var1_int = InstrumentEnvelope.field_c;
            CommonUiArchiveAndFontState.setAccountActionCode(-1, param0 + 20573);
            int stackIn_9_0 = var1_int;
            return stackIn_9_0;
          }
          if (StripedProgressWidget.field_t) {
            int stackIn_13_0 = 3;
            return stackIn_13_0;
          }
          if (AccountCreationResultPanel.field_fb == OpenGlEffectTextureData.field_c) {
            int stackIn_17_0 = 1;
            return stackIn_17_0;
          }
          if (!ModalDialog.field_x.isEmailAvailabilityCheckComplete(false)) {
            int stackIn_20_0 = 1;
            return stackIn_20_0;
          }
          if (AccountCreationResultPanel.field_fb != FullscreenUnavailableAndAccountState.field_k) {
            int stackIn_25_0 = -1;
            return stackIn_25_0;
          }
          int stackIn_23_0 = 2;
          return stackIn_23_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var1 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var1), "de.A(" + param0 + ')');
        }
    }

    RadialSelectorPainter(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        try {
          this.field_h = param2;
          this.field_b = param7;
          this.field_c = param0;
          this.field_e = param4;
          this.field_g = param5;
          this.field_a = param3;
          this.field_f = param6;
          this.field_d = param1;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "de.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    static {
    }
}
