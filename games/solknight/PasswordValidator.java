/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PasswordValidator extends TextFieldValidator {
    private EditableTextField field_j;
    private EditableTextField field_l;
    static Sprite field_k;

    final String getValidationMessage(String param0, boolean param1) {
        RuntimeException var3 = null;
        String var4 = null;
        String var5 = null;
        String var6 = null;
        String var7 = null;
        Object stackIn_2_0 = null;
        String stackIn_6_0 = null;
        String stackIn_9_0 = null;
        String stackIn_15_0 = null;
        String stackIn_18_0 = null;
        String stackIn_23_0 = null;
        String stackIn_27_0 = null;
        String stackIn_31_0 = null;
        String stackIn_33_0 = null;
        RuntimeException stackIn_36_0 = null;
        StringBuilder stackIn_36_1 = null;
        String stackIn_37_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var7 = this.field_j.field_i.toLowerCase();
          var4 = param0.toLowerCase();
          if (0 == var4.length()) {
            stackIn_2_0 = null;
            return (String) (stackIn_2_0);
          }
          var5 = var4;
          if (LoginOptionsAndTextSupport.hasInvalidAccountTextLength(var5, (byte) 117)) {
            stackIn_6_0 = AudioSetupAndPasswordText.field_a;
            return stackIn_6_0;
          }
          if (ClientRequestAndFrameState.containsNonAsciiAlphanumeric(0, var5)) {
            stackIn_9_0 = ClientProtocolPhaseAndLevelState.field_e;
            return stackIn_9_0;
          }
          if (param1) {
            var6 = (String) null;
            this.getValidationMessage((String) null, false);
          }
          if (MusicPatchPcmStream.hasUniformCharacters(var5, (byte) -112)) {
            stackIn_15_0 = StarSpritesAndAccountText.field_P;
            return stackIn_15_0;
          }
          if (this.containsEmailComponent((byte) 85, param0)) {
            stackIn_18_0 = SharedWidgetThemeAndValidationText.field_c;
            return stackIn_18_0;
          }
          if (var7.length() <= 0) {
            stackIn_33_0 = SecondaryNodeDeque.field_a;
            return stackIn_33_0;
          }
          if (ArchiveSourceManager.containsTextOrReverse(var5, false, var7)) {
            stackIn_23_0 = PendingAchievementNotice.field_m;
            return stackIn_23_0;
          }
          if (ViewportSizingController.containsNameOrVariant(var5, 124, var7)) {
            stackIn_27_0 = DebouncedFieldValidator.field_a;
            return stackIn_27_0;
          }
          if (!SoundLoadingAndRankingState.containsNameOrReverseWithoutUnderscores(var7, var5, 0)) {
            return AudioSetupAndPasswordText.field_a;
          }
          stackIn_31_0 = PendingAchievementNotice.field_m;
          return stackIn_31_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_36_0 = var3;
          stackIn_36_1 = new StringBuilder().append("uk.K(");
          if (param0 == null) {
            stackIn_37_2 = "null";
          } else {
            stackIn_37_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_36_0), ((StringBuilder) (Object) stackIn_36_1).append(stackIn_37_2).append(',').append(param1).append(')').toString());
        }
    }

    final AccountFeedbackAndFrameHistory getValidationStatus(String param0, byte param1) {
        String var3 = null;
        RuntimeException var3_ref = null;
        String var4 = null;
        AccountFeedbackAndFrameHistory stackIn_3_0 = null;
        AccountFeedbackAndFrameHistory stackIn_6_0 = null;
        AccountFeedbackAndFrameHistory stackIn_11_0 = null;
        AccountFeedbackAndFrameHistory stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = this.field_j.field_i.toLowerCase();
          var4 = param0.toLowerCase();
          if (var4.length() == 0) {
            stackIn_3_0 = NameValidationAndGameOverResources.field_f;
            return stackIn_3_0;
          }
          if (!LoginFieldRenderer.passesPasswordRestrictions(var3, 74, var4)) {
            stackIn_6_0 = NameValidationAndGameOverResources.field_f;
            return stackIn_6_0;
          }
          if (param1 >= -109) {
            PasswordValidator.sampleFixedPointSine((byte) -12, 94);
          }
          if (!this.containsEmailComponent((byte) 82, param0)) {
            stackIn_13_0 = IndexedSpriteState.field_g;
            return stackIn_13_0;
          }
          stackIn_11_0 = NameValidationAndGameOverResources.field_f;
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_16_0 = var3_ref;
          stackIn_16_1 = new StringBuilder().append("uk.J(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(')').toString());
        }
    }

    final static boolean isStartupLogoAnimationFinished(int param0) {
        if (param0 == 250) {
          return 250 < BufferedSocket.field_h ? true : false;
        }
        PasswordValidator.createEightElementWorkArray(78);
        return 250 < BufferedSocket.field_h ? true : false;
    }

    PasswordValidator(EditableTextField param0, EditableTextField param1, EditableTextField param2) {
        super(param0);
        try {
          this.field_l = param2;
          this.field_j = param1;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "uk.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static int sampleFixedPointSine(byte param0, int param1) {
        param1 = param1 & 8191;
        if (param0 != -64) {
          return 94;
        }
        if (param1 >= 4096) {
          return 6144 <= param1 ? -SpriteState.field_m[8192 - param1] : -SpriteState.field_m[param1 - 4096];
        }
        return 2048 <= param1 ? SpriteState.field_m[4096 - param1] : SpriteState.field_m[param1];
    }

    private final boolean containsEmailComponent(byte param0, String param1) {
        RuntimeException var3 = null;
        String var4 = null;
        int var5 = 0;
        String var6 = null;
        String var7 = null;
        String var8 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var8 = this.field_l.field_i.toLowerCase();
          var4 = param1.toLowerCase();
          if (param0 < 3) {
            field_k = (Sprite) null;
          }
          if (var8.length() > 0 &&
            var4.length() > 0) {
            var5 = var8.lastIndexOf("@");
            if (var5 >= 0) {
              if (-1 + var8.length() <= var5) {
                return false;
              }
              var6 = var8.substring(0, var5);
              var7 = var8.substring(1 + var5);
              if (var4.indexOf(var6) >= 0) {
                return true;
              }
              if (0 <= var4.indexOf(var7)) {
                return true;
              }
            }
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_17_0 = var3;
          stackIn_17_1 = new StringBuilder().append("uk.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    final static int[] createEightElementWorkArray(int param0) {
        if (param0 != -1) {
          PasswordValidator.isStartupLogoAnimationFinished(48);
          return new int[8];
        }
        return new int[8];
    }

    public static void clearPasswordValidationResources(int param0) {
        field_k = null;
        if (param0 != 8191) {
          PasswordValidator.sampleFixedPointSine((byte) -70, 101);
        }
    }

    static {
    }
}
