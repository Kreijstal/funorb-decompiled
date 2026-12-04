/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpenGlRendererShaderProgram {
    static int[] field_b;
    long field_d;
    static RenderSprite[] scoreDigitSprites;
    private OpenGlRenderer field_a;

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          field_b = (int[]) null;
        }
        field_b = null;
        scoreDigitSprites = null;
    }

    protected final void finalize() throws Throwable {
        this.field_a.queueShaderObjectDeletion(this.field_d, 3);
        super.finalize();
    }

    final static AccountServiceResult createAccountSuccessResult(byte param0, boolean param1) {
        AccountServiceResult var2 = new AccountServiceResult(true);
        var2.field_d = param1 ? true : false;
        if (param0 != 111) {
          field_b = (int[]) null;
        }
        return var2;
    }

    OpenGlRendererShaderProgram(OpenGlRenderer param0, long param1, OpenGlRendererShader[] param2) {
        try {
          this.field_a = param0;
          this.field_d = param1;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "in.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static EmailValidationError validateEmailDomain(int param0, String param1) {
        String stackIn_27_2 = null;
        int var8 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          int var2_int = param1.length();
          if (var2_int == 0) {
            EmailValidationError stackIn_4_0 = AccountInputAndTooltipState.field_f;
            return stackIn_4_0;
          }
          if (255 < var2_int) {
            EmailValidationError stackIn_8_0 = GzipInflater.field_d;
            return stackIn_8_0;
          }
          String[] var3 = LegacyOpenGlCubeTextureProvider.splitStringOnCharacter((byte) 10, '.', param1);
          if (var3.length < 2) {
            EmailValidationError stackIn_12_0 = AccountInputAndTooltipState.field_f;
            return stackIn_12_0;
          }
          if (param0 < 124) {
            scoreDigitSprites = (RenderSprite[]) null;
          }
          String[] var4 = var3;
          for (int var5 = 0; var5 < var4.length; var5++) {
            String var6 = var4[var5];
            EmailValidationError var7 = EndGameCaptionState.validateEmailDomainLabel(var6, false);
            if (var7 != null) {
              EmailValidationError stackIn_20_0 = var7;
              return stackIn_20_0;
            }
          }
          EmailValidationError stackIn_23_0 = AccountTermsNoticeState.validateEmailTopLevelDomain(var3[-1 + var3.length], -120);
          return stackIn_23_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_26_0 = var2;
          StringBuilder stackIn_26_1 = new StringBuilder().append("in.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(')').toString());
        }
    }

    static {
        field_b = new int[1000];
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static AccountServiceResult createAccountSuccessResultWithIntGuard(int param0, boolean param1) {
        AccountServiceResult var2 = new AccountServiceResult(true);
        var2.field_d = param1 ? true : false;
        if (param0 != 111) {
          field_b = (int[]) null;
        }
        return var2;
    }
}
