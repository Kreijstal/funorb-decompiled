/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RadialSelectorWidget extends InteractiveWidget {
    int field_R;
    static Sprite[] field_L;
    int field_M;
    int field_S;
    static String field_T;
    int field_K;
    static NineSliceFrame field_O;
    int field_J;
    static int field_Q;
    int field_N;
    static int[] field_I;
    static ResourceArchive field_P;

    final static int pollAccountDialogInputResult(int param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int stackIn_3_0 = 0;
        int stackIn_10_0 = 0;
        int stackIn_13_0 = 0;
        int stackIn_16_0 = 0;
        int stackIn_20_0 = 0;
        int stackIn_23_0 = 0;
        int stackIn_25_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var2 = MinerDisturbance.field_ab;
        try {
          if (param0 != -27911) {
            stackIn_3_0 = 65;
            return stackIn_3_0;
          }
          AccountDialogHostState.field_b.processPointerInput(true, IntHashTable.field_d, TextLineMetrics.field_a, 0);
          AccountDialogHostState.field_b.advanceDialogs(param0 + 27655);
          while (PrintMineValueAction.pollKeyboardEvent((byte) 76)) {
            AccountDialogHostState.field_b.processKeyInput((byte) -65, DelimitedTextField.field_t, MeshMaterial.field_c);
          }
          if (ArchiveLoadProgress.field_j != -1) {
            var1_int = ArchiveLoadProgress.field_j;
            AlphaWidgetContainer.setAccountDialogAction(-1, 3);
            stackIn_10_0 = var1_int;
            return stackIn_10_0;
          }
          if (ClearFluidEditorTool.field_b) {
            stackIn_13_0 = 3;
            return stackIn_13_0;
          }
          if (AccountRequestState.field_h == AwtRasterBuffer.field_e) {
            stackIn_16_0 = 1;
            return stackIn_16_0;
          }
          if (!PcmResampler.field_f.isComplete(0)) {
            stackIn_20_0 = 1;
            return stackIn_20_0;
          }
          if (ProxySocketConnector.field_l != AwtRasterBuffer.field_e) {
            stackIn_25_0 = -1;
            return stackIn_25_0;
          }
          stackIn_23_0 = 2;
          return stackIn_23_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1), "s.C(" + param0 + ')');
        }
    }

    final boolean pointerPressed(int param0, int param1, int param2, int param3, int param4, UiWidget param5, int param6) {
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        int var9 = 0;
        double var10 = 0.0;
        int var12 = 0;
        var12 = MinerDisturbance.field_ab;
        try {
          if (!super.pointerPressed(param0, param1, param2, param3, param4, param5, param6)) {
            return false;
          }
          var8_int = param0 - this.field_M - this.field_u - param6;
          var9 = -this.field_t - param1 - (this.field_R - param3);
          if (var8_int * var8_int + var9 * var9 >= this.field_J * this.field_J) {
            return true;
          }
          var10 = Math.atan2((double)var9, (double)var8_int) - PlaceSilverOreEditorTool.field_a;
          if (!(0.0 > var10)) {
            if (0.0 < var10) {
              var10 = var10 + 3.141592653589793 / (double)this.field_N;
            }
          } else {
            var10 = var10 - 3.141592653589793 / (double)this.field_N;
          }
          this.field_S = (int)((double)this.field_N * var10 / 6.283185307179586);
          while (this.field_N <= this.field_S) {
            this.field_S = this.field_S - this.field_N;
          }
          while (this.field_S < 0) {
            this.field_S = this.field_S + this.field_N;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_20_0 = var8;
          stackIn_20_1 = new StringBuilder().append("s.RA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param6).append(')').toString());
        }
    }

    final static void blendHalfOpacityColorSpan(int[] param0, int param1, int param2, int param3, int param4) {
        int var8 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        int[] var5 = null;
        RuntimeException var5_ref = null;
        int var6 = 0;
        int var7 = 0;
        int[] var9 = null;
        var8 = MinerDisturbance.field_ab;
        if (param1 != -1) {
          return;
        }
        param4--;
        while (param4 >= 0) {
          try {
            var9 = param0;
            var5 = var9;
            var6 = param2;
            var7 = param3;
            var9[var6] = (MineResultsProcessor.bitwiseAnd(16711422, var9[var6]) >> 1) + var7;
            param2++;
          } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var5_ref = decompiledCaughtException;
            stackIn_10_0 = var5_ref;
            stackIn_10_1 = new StringBuilder().append("s.A(");
            if (param0 == null) {
              stackIn_11_2 = "null";
            } else {
              stackIn_11_2 = "{...}";
            }
            throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
          }
          param4--;
        }
    }

    private RadialSelectorWidget() throws Throwable {
        throw new Error();
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_O = null;
        field_I = null;
        if (param0 >= -113) {
          return;
        }
        field_P = null;
        field_L = null;
        field_T = null;
    }

    static {
        int var0 = 0;
        int var1 = 0;
        field_T = "Unpacking levels";
        field_I = new int[256];
        for (var0 = 0; var0 < 256; var0++) {
          var1 = var0 * 3 / 2 + var0;
          if (255 < var1) {
            var1 = 255;
          }
          field_I[var0] = MineResultsProcessor.bitwiseAnd(var1 << 16, 16754509);
          field_I[var0] = SpriteState.bitwiseOr(field_I[var0], MineResultsProcessor.bitwiseAnd(var0 * var0 >> 5 << 8, 65366));
        }
    }
}
