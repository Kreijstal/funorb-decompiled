/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailFormatValidator extends TextFieldValidator {
    static int field_q;
    static String field_n;
    static QuickChatParameterType field_p;
    static MovementPathStep field_m;
    static String field_o;

    EmailFormatValidator(EditableTextField param0) {
        super(param0);
    }

    final InputValidationStatus getValidationStatus(String param0, int param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int stackIn_3_0 = 0;
        InputValidationStatus stackIn_5_0 = null;
        InputValidationStatus stackIn_8_0 = null;
        InputValidationStatus stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          stackIn_3_0 = (null != AccountEmailAndRegistration.validateEmailAddress(-29456, param0)) ? 0 : 1;
          var3_int = stackIn_3_0;
          if (param1 != 0) {
            stackIn_5_0 = (InputValidationStatus) null;
            return stackIn_5_0;
          }
          if (var3_int != 0) {
            stackIn_10_0 = AppletAndClientServices.field_c;
            return stackIn_10_0;
          }
          stackIn_8_0 = FullscreenNoticeType.field_d;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("fi.C(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_p = null;
        if (!param0) {
          return;
        }
        field_m = null;
        field_n = null;
        field_o = null;
    }

    final String getValidationMessage(String param0, int param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        String stackIn_3_0 = null;
        String stackIn_5_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.getValidationStatus(param0, 0) == FullscreenNoticeType.field_d) {
            stackIn_3_0 = RasterSnapshotPool.field_c;
            return stackIn_3_0;
          }
          var3_int = -41 % ((26 - param1) / 56);
          stackIn_5_0 = MusicPatchPcmStream.field_p;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("fi.B(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_n = "Equip ";
        field_p = new QuickChatParameterType(11, 0, 1, 2);
    }
}
