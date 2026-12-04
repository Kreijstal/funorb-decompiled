/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PasswordValidator extends TextFieldValidator {
    static String field_f;
    private EditableTextField field_i;
    private EditableTextField field_h;
    static String field_g;
    static boolean[] field_e;

    final static void setLoadingProgress(int obfuscationGuard, float percent, String message) {
        try {
          AccountRequestState.loadingMessage = message;
          NetworkGameClient.loadingPercent = percent;
          if (obfuscationGuard >= -23) {
            field_g = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "fh.E(" + obfuscationGuard + ',' + percent + ',' + (message != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean isReconnectLoginMode(int param0) {
        if (param0 != 31574) {
          field_f = (String) null;
          return TextureCoordinateGenerationMode.field_a;
        }
        return TextureCoordinateGenerationMode.field_a;
    }

    final static String getVisibleTooltipText(byte param0) {
        int var1 = 106 / ((-51 - param0) / 60);
        if (FullscreenUnavailableAndAccountState.field_g) {
          return null;
        }
        if (NearestTextureFilterState.field_b > ScreenParticle.field_o) {
          return null;
        }
        if (!(ScreenParticle.field_o >= NetworkGameClient.field_B + NearestTextureFilterState.field_b)) {
          return StrongCacheReference.field_s;
        }
        return null;
    }

    private final boolean containsEmailComponent(String param0, int param1) {
        String stackIn_20_2 = null;
        try {
          if (param1 != -1) {
            field_e = (boolean[]) null;
          }
          String var8 = this.field_h.field_f.toLowerCase();
          String var4 = param0.toLowerCase();
          if (0 < var8.length()) {
            if (var4.length() <= 0) {
              return false;
            }
            int var5 = var8.lastIndexOf("@");
            if (var5 >= 0 &&
              var5 < -1 + var8.length()) {
              String var6 = var8.substring(0, var5);
              String var7 = var8.substring(1 + var5);
              if (var4.indexOf(var6) >= 0) {
                return true;
              }
              boolean stackIn_14_0 = (var4.indexOf(var7) >= 0);
              return stackIn_14_0;
            }
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_19_0 = var3;
          StringBuilder stackIn_19_1 = new StringBuilder().append("fh.F(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_e = null;
        field_f = null;
        if (!param0) {
          field_f = (String) null;
          field_g = null;
          return;
        }
        field_g = null;
    }

    final String getValidationMessage(String param0, byte param1) {
        String stackIn_39_2 = null;
        try {
          String var6 = this.field_i.field_f.toLowerCase();
          String var4 = param0.toLowerCase();
          if (0 == var4.length()) {
            Object stackIn_2_0 = null;
            return (String) (stackIn_2_0);
          }
          if (param1 != 72) {
            String stackIn_5_0 = (String) null;
            return stackIn_5_0;
          }
          String var5 = var4;
          if (OpenGlMaterialEffectManager.hasInvalidPasswordLength(var5, param1 ^ 74)) {
            String stackIn_9_0 = TextLineMetrics.field_a;
            return stackIn_9_0;
          }
          if (MaskedPasswordFieldPainter.containsNonAsciiAlphanumeric(var5, (byte) -115)) {
            String stackIn_12_0 = ConfirmedEmailAvailabilityValidator.field_g;
            return stackIn_12_0;
          }
          if (Vector2.hasUniformCharacters(var5, 26035)) {
            String stackIn_16_0 = OpenGlVolumeTexture.field_j;
            return stackIn_16_0;
          }
          if (this.containsEmailComponent(param0, -1)) {
            String stackIn_20_0 = PasswordEmailWarningState.field_b;
            return stackIn_20_0;
          }
          if (var6.length() <= 0) {
            String stackIn_23_0 = OpenGlVertexArrayBuffer.field_g;
            return stackIn_23_0;
          }
          if (SeededGradientNoiseSampler.containsTextOrReverse(var6, -128, var5)) {
            String stackIn_27_0 = PasswordPlayerNameWarningState.field_a;
            return stackIn_27_0;
          }
          if (NanoFrameTimer.containsNameOrReverseIgnoringUnderscores(var5, var6, (byte) 52)) {
            String stackIn_30_0 = KeyboardIconAndPasswordTextState.field_c;
            return stackIn_30_0;
          }
          if (!SoftwareFramebuffer.containsNameOrReverse(var6, var5, -115)) {
            String stackIn_35_0 = TextLineMetrics.field_a;
            return stackIn_35_0;
          }
          String stackIn_33_0 = PasswordPlayerNameWarningState.field_a;
          return stackIn_33_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_38_0 = var3;
          StringBuilder stackIn_38_1 = new StringBuilder().append("fh.EA(");
          if (param0 == null) {
            stackIn_39_2 = "null";
          } else {
            stackIn_39_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_38_0), ((StringBuilder) (Object) stackIn_38_1).append(stackIn_39_2).append(',').append(param1).append(')').toString());
        }
    }

    final AccountValidationOutcome getValidationStatus(String param0, int param1) {
        String stackIn_18_2 = null;
        try {
          if (param1 != 8192) {
            AccountValidationOutcome stackIn_2_0 = (AccountValidationOutcome) null;
            return stackIn_2_0;
          }
          String var3 = this.field_i.field_f.toLowerCase();
          String var4 = param0.toLowerCase();
          if (var4.length() == 0) {
            AccountValidationOutcome stackIn_6_0 = InstructionsAndAccountPromptText.field_a;
            return stackIn_6_0;
          }
          if (!CommonUiReadiness.passesPasswordChecks(118, var4, var3)) {
            AccountValidationOutcome stackIn_9_0 = InstructionsAndAccountPromptText.field_a;
            return stackIn_9_0;
          }
          if (!this.containsEmailComponent(param0, -1)) {
            AccountValidationOutcome stackIn_14_0 = OpenGlVolumeTextureData.field_a;
            return stackIn_14_0;
          }
          AccountValidationOutcome stackIn_12_0 = InstructionsAndAccountPromptText.field_a;
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3_ref = decompiledCaughtException;
          RuntimeException stackIn_17_0 = var3_ref;
          StringBuilder stackIn_17_1 = new StringBuilder().append("fh.DA(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(')').toString());
        }
    }

    PasswordValidator(EditableTextField param0, EditableTextField param1, EditableTextField param2) {
        super(param0);
        try {
          this.field_i = param1;
          this.field_h = param2;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "fh.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = new boolean[64];
        field_g = "???";
        field_f = "CRC mismatch - unable to get a valid download. Please check any firewall/antivirus/filtering software.";
    }
}
