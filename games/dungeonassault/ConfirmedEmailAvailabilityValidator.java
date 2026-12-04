/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ConfirmedEmailAvailabilityValidator extends TextFieldValidator {
    static RgbSprite[] field_o;
    static int field_p;
    private MatchingFieldValidator field_q;
    private String field_m;
    static int field_n;
    static RgbSprite field_r;
    private boolean field_s;

    public static void clearStaticReferences(byte param0) {
        field_r = null;
        if (param0 != 75) {
          field_o = (RgbSprite[]) null;
          field_o = null;
          return;
        }
        field_o = null;
    }

    final String getValidationMessage(byte param0, String param1) {
        RuntimeException var3 = null;
        String var4 = null;
        String stackIn_3_0 = null;
        String stackIn_6_0 = null;
        String stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_q.getValidationStatus(param1, 65) == VerticalScrollbar.field_J) {
            stackIn_3_0 = this.field_q.getValidationMessage((byte) 96, param1);
            return stackIn_3_0;
          }
          if (this.getValidationStatus(param1, 60) == VerticalScrollbar.field_J) {
            stackIn_6_0 = CombatState.field_n;
            return stackIn_6_0;
          }
          if (param0 < 44) {
            var4 = (String) null;
            this.getValidationMessage((byte) 49, (String) null);
          }
          stackIn_10_0 = DungeonTraversalAndSoundSupport.field_b;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("ga.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final FieldValidationState getValidationStatus(String param0, int param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        DisplayNameAvailabilityCheck var4 = null;
        FieldValidationState stackIn_2_0 = null;
        FieldValidationState stackIn_7_0 = null;
        FieldValidationState stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = -10 / ((5 - param1) / 44);
          if (this.field_q.getValidationStatus(param0, 104) == VerticalScrollbar.field_J) {
            stackIn_2_0 = VerticalScrollbar.field_J;
            return stackIn_2_0;
          }
          if (!param0.equals(this.field_m)) {
            var4 = DisplayNameSelectionPanel.getOrRefreshNameAvailabilityCheck(-115, param0);
            if (!var4.hasCompleted(36)) {
              stackIn_7_0 = RaidEncounterDialog.field_A;
              return stackIn_7_0;
            }
            this.field_m = param0;
            this.field_s = var4.isNameAvailable((byte) 109);
          }
          if (this.field_s) {
            stackIn_12_0 = AwtRasterBuffer.field_d;
          } else {
            stackIn_12_0 = VerticalScrollbar.field_J;
          }
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_15_0 = var3;
          stackIn_15_1 = new StringBuilder().append("ga.C(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    final static java.awt.Frame enterFullscreenFrame(PlatformTaskDispatcher param0, int param1, int param2, int param3, int param4, int param5) {
        int var8 = 0;
        Object stackIn_3_0 = null;
        Object stackIn_8_0 = null;
        Object stackIn_24_0 = null;
        Object stackIn_31_0 = null;
        Object stackIn_34_0 = null;
        java.awt.Frame stackIn_36_0 = null;
        RuntimeException stackIn_39_0 = null;
        StringBuilder stackIn_39_1 = null;
        String stackIn_40_2 = null;
        RuntimeException decompiledCaughtException = null;
        DisplayMode[] var6 = null;
        RuntimeException var6_ref = null;
        int var7_int = 0;
        java.awt.Frame var7 = null;
        int var9 = 0;
        DisplayMode[] var10 = null;
        PlatformTask var11 = null;
        var9 = DungeonAssault.field_K;
        try {
          if (!param0.isFullscreenAvailable(50)) {
            stackIn_3_0 = null;
            return (java.awt.Frame) (stackIn_3_0);
          }
          if (param2 == 0) {
            var10 = DialogMessagePane.enumerateDisplayModes(param0, 10);
            var6 = var10;
            if (var6 == null) {
              stackIn_8_0 = null;
              return (java.awt.Frame) (stackIn_8_0);
            }
            var7_int = 0;
            for (var8 = 0; var10.length > var8; var8++) {
              if (param1 == var10[var8].field_g &&
                var10[var8].field_d == param5 && ((param3 == 0 ||
                var10[var8].field_a == param3) &&
                (var7_int == 0 ||
                !(var10[var8].field_b <= param2)))) {
                param2 = var10[var8].field_b;
                var7_int = 1;
              }
            }
            if (var7_int == 0) {
              stackIn_24_0 = null;
              return (java.awt.Frame) (stackIn_24_0);
            }
          }
          var11 = param0.requestFullscreenEnter((byte) -102, param3, param1, param2, param5);
          if (param4 <= 99) {
            field_o = (RgbSprite[]) null;
          }
          while (var11.status == 0) {
            CombatState.sleepMillis(0, 10L);
          }
          var7 = (java.awt.Frame) (var11.result);
          if (var7 == null) {
            stackIn_31_0 = null;
            return (java.awt.Frame) (stackIn_31_0);
          }
          if (2 != var11.status) {
            stackIn_36_0 = var7;
            return stackIn_36_0;
          }
          ValidationStatusIcon.exitFullscreenFrame(param0, 48, var7);
          stackIn_34_0 = null;
          return (java.awt.Frame) (stackIn_34_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_39_0 = var6_ref;
          stackIn_39_1 = new StringBuilder().append("ga.B(");
          if (param0 == null) {
            stackIn_40_2 = "null";
          } else {
            stackIn_40_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_39_0), ((StringBuilder) (Object) stackIn_39_1).append(stackIn_40_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    ConfirmedEmailAvailabilityValidator(EditableTextField param0, EditableTextField param1) {
        super(param0);
        this.field_m = "";
        this.field_s = false;
        try {
          this.field_q = new MatchingFieldValidator(param0, param1);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ga.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_p = 250;
        field_n = 1;
    }
}
