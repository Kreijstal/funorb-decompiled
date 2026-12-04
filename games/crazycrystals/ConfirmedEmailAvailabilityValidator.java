/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ConfirmedEmailAvailabilityValidator extends TextFieldValidator {
    static String field_i;
    static CipherPacketBuffer field_n;
    static String field_m;
    static int[] field_j;
    static double[] field_l;
    private String field_p;
    static String field_k;
    private MatchingFieldValidator field_o;
    private boolean field_q;

    public static void clearDeclaredStaticReferences(byte param0) {
        field_l = null;
        if (param0 != -33) {
          return;
        }
        field_m = null;
        field_j = null;
        field_i = null;
        field_k = null;
        field_n = null;
    }

    final static void updateFullscreenDialogs(int param0) {
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = CrazyCrystals.field_B;
        try {
          if (!CipherPacketBuffer.hasOpenDialog(-81)) {
            if (RegistrationAgreementPane.field_E != null &&
              RegistrationAgreementPane.field_E.focusLost) {
              AccountNameAvailabilityValidator.exitFullscreenAndRestoreFocus((byte) -23);
              StartupUiState.field_h.showDialog(-3264, new FullscreenStatusDialog(StartupUiState.field_h, ModalDialog.field_A));
            }
            return;
          }
          if (param0 != 3) {
            return;
          }
          StartupUiState.field_h.processPointerInput(NetworkGameClient.field_l, false, true, ArchiveProgressDisplay.field_a);
          StartupUiState.field_h.advanceDialogs(false);
          while (QueuedKeyboardEvents.pollKeyboardEvent(-65)) {
            StartupUiState.field_h.processKeyInput(WallTile.field_q, false, LaserHubTile.field_p);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "kd.E(" + param0 + ')');
        }
    }

    ConfirmedEmailAvailabilityValidator(EditableTextField param0, EditableTextField param1) {
        super(param0);
        this.field_p = "";
        this.field_q = false;
        try {
          this.field_o = new MatchingFieldValidator(param0, param1);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "kd.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final FieldValidationState getValidationStatus(String param0, byte param1) {
        NameAvailabilityCheck var3 = null;
        RuntimeException var3_ref = null;
        FieldValidationState stackIn_3_0 = null;
        FieldValidationState stackIn_7_0 = null;
        FieldValidationState stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_o.getValidationStatus(param0, param1) == AccountDialogActions.field_c) {
            stackIn_3_0 = AccountDialogActions.field_c;
            return stackIn_3_0;
          }
          if (!param0.equals(this.field_p)) {
            var3 = FrameTimer.getOrReplaceNameAvailabilityCheck(param0, 28515);
            if (!var3.isComplete(param1 ^ 82)) {
              stackIn_7_0 = SurvivalBonus.field_h;
              return stackIn_7_0;
            }
            this.field_p = param0;
            this.field_q = var3.isNameAvailable((byte) 47);
          }
          if (this.field_q) {
            stackIn_12_0 = GzipDecompressor.field_b;
          } else {
            stackIn_12_0 = AccountDialogActions.field_c;
          }
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_15_0 = var3_ref;
          stackIn_15_1 = new StringBuilder().append("kd.G(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    final String getValidationMessage(String param0, int param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        String stackIn_3_0 = null;
        String stackIn_6_0 = null;
        String stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_o.getValidationStatus(param0, (byte) -122) == AccountDialogActions.field_c) {
            stackIn_3_0 = this.field_o.getValidationMessage(param0, -21);
            return stackIn_3_0;
          }
          if (this.getValidationStatus(param0, (byte) -122) == AccountDialogActions.field_c) {
            stackIn_6_0 = AsyncUrlDownload.field_l;
            return stackIn_6_0;
          }
          var3_int = -117 / ((41 - param1) / 49);
          stackIn_8_0 = FirstCrystalTallyStep.field_f;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("kd.H(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_i = "Bomb";
        field_j = new int[]{0, 1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, 32767, 65535, 131071, 262143, 524287, 1048575, 2097151, 4194303, 8388607, 16777215, 33554431, 67108863, 134217727, 268435455, 536870911, 1073741823, 2147483647, -1};
        field_k = "This password contains your email address, and would be easy to guess";
        field_m = "This is a laser hub.<br>It beams lasers in all<br>directions. Be careful!";
    }
}
