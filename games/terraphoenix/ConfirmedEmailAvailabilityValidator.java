/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ConfirmedEmailAvailabilityValidator extends TextFieldValidator {
    static String field_m;
    static int field_q;
    static int[] field_s;
    static boolean field_o;
    private boolean field_u;
    static AccountConnectionPhase field_n;
    private MatchingFieldValidator field_r;
    static int field_p;
    private String field_t;

    final InputValidationStatus getValidationStatus(String param0, int param1) {
        TextValidationResult var3 = null;
        RuntimeException var3_ref = null;
        InputValidationStatus stackIn_3_0 = null;
        InputValidationStatus stackIn_9_0 = null;
        InputValidationStatus stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_r.getValidationStatus(param0, param1) == FullscreenNoticeType.field_d) {
            stackIn_3_0 = FullscreenNoticeType.field_d;
            return stackIn_3_0;
          }
          if (!param0.equals(this.field_t)) {
            var3 = ResizableModalDialog.getOrRefreshAccountTextValidation(-110, param0);
            if (!var3.hasValidationResponse(-72)) {
              stackIn_9_0 = EquipmentInstance.field_b;
              return stackIn_9_0;
            }
            this.field_t = param0;
            this.field_u = var3.isAccepted(true);
          }
          if (!this.field_u) {
            stackIn_14_0 = FullscreenNoticeType.field_d;
          } else {
            stackIn_14_0 = AppletAndClientServices.field_c;
          }
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_17_0 = var3_ref;
          stackIn_17_1 = new StringBuilder().append("ha.C(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(')').toString());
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
          if (this.field_r.getValidationStatus(param0, 0) == FullscreenNoticeType.field_d) {
            stackIn_3_0 = this.field_r.getValidationMessage(param0, -85);
            return stackIn_3_0;
          }
          if (this.getValidationStatus(param0, 0) == FullscreenNoticeType.field_d) {
            stackIn_6_0 = AccountNameResponse.field_a;
            return stackIn_6_0;
          }
          var3_int = -41 % ((param1 - 26) / 56);
          stackIn_8_0 = MusicPatchPcmStream.field_p;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("ha.B(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void queuePendingAchievementUpdate(AchievementUpdateRequest param0, int param1, byte param2) {
        if (param2 <= 50) {
          return;
        }
        try {
          ActionButtonStyle.field_s.addFirst(param0, -16611);
          ClientStartupAndLoginServices.writeAchievementUpdate(param1, param0, (byte) 118);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "ha.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void insertNodeBefore(int param0, IntrusiveNode param1, IntrusiveNode param2) {
        try {
          if (null != param2.next) {
            param2.unlink((byte) 12);
          }
          if (param0 <= 63) {
            field_p = 107;
          }
          param2.next = param1.next;
          param2.previous = param1;
          param2.next.previous = param2;
          param2.previous.next = param2;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "ha.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    ConfirmedEmailAvailabilityValidator(EditableTextField param0, EditableTextField param1) {
        super(param0);
        this.field_u = false;
        this.field_t = "";
        try {
          this.field_r = new MatchingFieldValidator(param0, param1);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "ha.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearDisplayModeReferences(int param0) {
        field_n = null;
        field_m = null;
        field_s = null;
        if (param0 != 0) {
          AchievementUpdateRequest var2 = (AchievementUpdateRequest) null;
          ConfirmedEmailAvailabilityValidator.queuePendingAchievementUpdate((AchievementUpdateRequest) null, -9, (byte) -50);
        }
    }

    static {
        field_q = 0;
        field_m = "Aimed Accuracy: ";
        field_o = false;
        field_n = new AccountConnectionPhase();
    }
}
