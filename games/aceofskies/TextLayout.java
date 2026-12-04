/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class TextLayout {
    static int field_a;
    TextLineMetrics[] field_b;

    final int getTextOffsetAt(int param0, byte param1, int param2) {
        int var8 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (this.field_b == null ||
          0 == this.field_b.length ||
          param2 < this.field_b[0].field_f) {
          return -1;
        }
        if (!(this.field_b[-1 + this.field_b.length].field_d >= param2)) {
          return -1;
        }
        if (1 == this.field_b.length) {
          return this.field_b[0].findNearestCharacterIndex(true, param0);
        }
        int var4 = 0;
        if (param1 < 34) {
          this.getLayoutHeight(103);
        }
        for (int var5 = 0; this.field_b.length > var5; var5++) {
          TextLineMetrics var6 = this.field_b[var5];
          if (param2 >= var6.field_f &&
            !(var6.field_d < param2)) {
            int var7 = var6.findNearestCharacterIndex(true, param0);
            if (-1 == var7) {
              return -1;
            }
            return var7 + var4;
          }
          var4 = var4 + (var6.field_h.length - 1);
        }
        return -1;
    }

    final int getLineIndexForTextOffset(int param0, int param1) {
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (param0 != 1) {
          return 124;
        }
        for (int var3 = 0; var3 < this.field_b.length; var3++) {
          TextLineMetrics var4 = this.field_b[var3];
          if (!(var4.field_h.length <= param1)) {
            return var3;
          }
          param1 = param1 - (var4.field_h.length - 1);
        }
        return this.field_b.length;
    }

    final int getXForTextOffset(int param0, int param1) {
        int var6 = AceOfSkies.obfuscationControl ? 1 : 0;
        TextLineMetrics[] var7 = this.field_b;
        TextLineMetrics[] var3 = var7;
        int var4 = 0;
        if (param1 >= -101) {
          return 7;
        }
        while (var4 < var7.length) {
          TextLineMetrics var5 = var7[var4];
          if (param0 < var5.field_h.length) {
            return var5.field_h[param0];
          }
          param0 = param0 - (var5.field_h.length - 1);
          var4++;
        }
        return 0;
    }

    final int computeJustificationStep(int param0, int param1, String param2, int param3) {
        String stackIn_26_2 = null;
        int var10 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          int var5_int = 0;
          boolean var6 = false;
          int var7 = param2.length();
          for (int var8 = 0; var7 > var8; var8++) {
            int var9 = param2.charAt(var8);
            if (var9 == 60) {
              var6 = true;
            } else if (var9 == 62) {
              var6 = false;
            } else if (!var6 &&
              var9 == 32) {
              var5_int++;
            }
          }
          if (~var5_int < param1) {
            int stackIn_20_0 = (-param3 + param0 << 8) / var5_int;
            return stackIn_20_0;
          }
          int stackIn_22_0 = 0;
          return stackIn_22_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_25_0 = var5;
          StringBuilder stackIn_25_1 = new StringBuilder().append("pp.J(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void publishAccountCreationResult(String[] args, int param1, String param2, int param3) {
        String stackIn_17_2 = null;
        String stackIn_20_2 = null;
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (param3 != 26326) {
            return;
          }
          FullscreenUnavailableAndAccountState.field_k = LogoIntroAndResourceState.field_j;
          if (param1 == 255) {
            int stackIn_11_0 = 111;
            boolean stackIn_12_1 = !(OpenGlWaterReflectionEffect.field_h >= 13);
            AccountResultAndClientResetState.field_c = OpenGlRendererShaderProgram.createAccountSuccessResultWithIntGuard(stackIn_11_0, stackIn_12_1);
          } else {
            if (param1 >= 100 &&
              param1 <= 105) {
              AccountResultAndClientResetState.field_c = FullscreenStatusDialog.createAccountSuggestionsResult((byte) -63, args);
              return;
            }
            AccountResultAndClientResetState.field_c = AccountRequestState.createAccountErrorResult(param1, 32, param2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_16_0 = var4;
          StringBuilder stackIn_16_1 = new StringBuilder().append("pp.I(");
          if (args == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          StringBuilder stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param3).append(')').toString());
        }
    }

    final int getMaxLineRightX(byte param0) {
        int var7 = AceOfSkies.obfuscationControl ? 1 : 0;
        int var2 = -1;
        if (param0 != 24) {
          String var8 = (String) null;
          TextLayout.publishAccountCreationResult((String[]) null, -43, (String) null, -67);
        }
        if (null != this.field_b) {
          TextLineMetrics[] var3 = this.field_b;
          for (int var4 = 0; var3.length > var4; var4++) {
            TextLineMetrics var5 = var3[var4];
            if (var5 != null) {
              int var6 = var5.getRightX(true);
              if (var2 < var6) {
                var2 = var6;
              }
            }
          }
        }
        return var2;
    }

    final int getLayoutHeight(int param0) {
        int stackIn_6_0 = 0;
        if (param0 != 0) {
          this.getMaxLineRightX((byte) 95);
        }
        if (this.field_b != null &&
          this.field_b.length > 0) {
          stackIn_6_0 = this.field_b[-1 + this.field_b.length].field_d - this.field_b[0].field_f;
        } else {
          stackIn_6_0 = 0;
        }
        return stackIn_6_0;
    }

    static {
    }
}
