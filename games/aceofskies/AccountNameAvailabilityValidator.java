/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameAvailabilityValidator extends TextFieldValidator {
    static RenderSprite titleImage;
    static String field_e;
    private boolean nameAvailable;
    static volatile int field_g;
    private String checkedName;

    final AccountValidationOutcome getValidationStatus(String param0, int param1) {
        AccountValidationOutcome stackIn_17_0 = null;
        String stackIn_21_2 = null;
        try {
          CharSequence var5 = (CharSequence) ((Object) param0);
          if (!SmokeParticle.isValidPlayerName(var5, 0)) {
            AccountValidationOutcome stackIn_3_0 = InstructionsAndAccountPromptText.field_a;
            return stackIn_3_0;
          }
          if (param1 != 8192) {
            String var4 = (String) null;
            this.getValidationMessage((String) null, (byte) -114);
          }
          if (!param0.equals(this.checkedName)) {
            AccountServiceResult var3 = DraggableWidgetContainer.pollAccountNameCheck(param1 ^ 2147475455, param0);
            if (var3 != null &&
              var3.message == null) {
              this.nameAvailable = var3.success;
              this.checkedName = param0;
            } else {
              AccountValidationOutcome stackIn_12_0 = LoginPanel.field_t;
              return stackIn_12_0;
            }
          }
          if (!this.nameAvailable) {
            stackIn_17_0 = InstructionsAndAccountPromptText.field_a;
          } else {
            stackIn_17_0 = OpenGlVolumeTextureData.field_a;
          }
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3_ref = decompiledCaughtException;
          RuntimeException stackIn_20_0 = var3_ref;
          StringBuilder stackIn_20_1 = new StringBuilder().append("mp.DA(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    AccountNameAvailabilityValidator(EditableTextField param0) {
        super(param0);
        this.nameAvailable = false;
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -11) {
          AccountNameAvailabilityValidator.clearStaticReferences((byte) -28);
          field_e = null;
          titleImage = null;
          return;
        }
        field_e = null;
        titleImage = null;
    }

    final void invalidateCheckedName(int param0) {
        this.checkedName = null;
        if (param0 >= -86) {
          AccountNameAvailabilityValidator.clearStaticReferences((byte) 34);
        }
    }

    final String getValidationMessage(String param0, byte param1) {
        String stackIn_22_2 = null;
        try {
          if (param1 != 72) {
            String stackIn_2_0 = (String) null;
            return stackIn_2_0;
          }
          CharSequence var5 = (CharSequence) ((Object) param0);
          String var3 = LegacyOpenGlCubeTextureProvider.getDisplayNameValidationError(var5, 0);
          if (var3 != null) {
            String stackIn_5_0 = var3;
            return stackIn_5_0;
          }
          if (!param0.equals(this.checkedName)) {
            AccountServiceResult var4 = DraggableWidgetContainer.pollAccountNameCheck(2147483647, param0);
            if (var4 == null) {
              return null;
            }
            if (var4.message != null) {
              Object stackIn_12_0 = null;
              return (String) (stackIn_12_0);
            }
            this.nameAvailable = var4.success;
            this.checkedName = param0;
          }
          if (this.nameAvailable) {
            String stackIn_18_0 = DiskCacheWorker.field_k;
            return stackIn_18_0;
          }
          String stackIn_16_0 = HudMessage.field_e;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3_ref = decompiledCaughtException;
          RuntimeException stackIn_21_0 = var3_ref;
          StringBuilder stackIn_21_1 = new StringBuilder().append("mp.EA(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_e = "Loading...";
        field_g = 0;
    }
}
