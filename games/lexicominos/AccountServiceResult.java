/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountServiceResult {
    static String field_a;
    String message;
    boolean success;
    String[] suggestions;
    boolean field_b;
    int statusCode;

    final static LoginIdentifier createLoginIdentifier(byte param0, String param1) {
        RuntimeException var2 = null;
        LoginIdentifier stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -63) {
            field_a = (String) null;
          }
          stackIn_3_0 = new LoginIdentifier(param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("mb.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void handleAccountValidationReply(int param0, int param1, String param2, String[] param3) {
        RuntimeException var4 = null;
        int var5 = 0;
        String[] var6 = null;
        String[] var7 = null;
        String[] var8 = null;
        boolean stackIn_7_0 = false;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = Lexicominos.field_L ? 1 : 0;
        try {
          if (param0 != 105) {
            var6 = (String[]) null;
            AccountServiceResult.handleAccountValidationReply(58, 95, (String) null, (String[]) null);
          }
          MouseWheelInput.field_c = DelayedGamePacket.field_o;
          if (param1 == 255) {
            stackIn_7_0 = !(PendingControlRequest.field_l >= 13);
            WidgetStateStyle.field_k = PendingIntArrayQuery.createAccountSuccessResult(stackIn_7_0, 102);
            var7 = (String[]) null;
            BitPacketBuffer.updateOptionLists((byte) 83, (String[]) null);
            return;
          }
          if (100 > param1) {
            WidgetStateStyle.field_k = SliderWidget.createAccountErrorResult(param1, (byte) -108, param2);
            return;
          }
          if (param1 > 105) {
            WidgetStateStyle.field_k = SliderWidget.createAccountErrorResult(param1, (byte) -108, param2);
            return;
          }
          var8 = param3;
          BitPacketBuffer.updateOptionLists((byte) 85, var8);
          WidgetStateStyle.field_k = HalfBlendTriangleRasterizer.createAccountSuggestionsResult(-118, param3);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_16_0 = var4;
          stackIn_16_1 = new StringBuilder().append("mb.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param3 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    final static void compactFaceDepthBuckets(int param0) {
        int var2 = 0;
        int var1_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var4 = Lexicominos.field_L ? 1 : 0;
        try {
          var1_int = MeshDepthBuckets.field_b[param0];
          for (var2 = 1; MeshDepthBuckets.field_b.length > var2; var2++) {
            var3 = MeshDepthBuckets.field_b[var2];
            ArrayBlockSupport.copyIntRange(WeightedLruCache.field_a, var2 << 4, WeightedLruCache.field_a, var1_int, var3);
            var1_int = var1_int + var3;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var1), "mb.C(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        int var1 = 72 / ((param0 - 46) / 49);
    }

    AccountServiceResult(boolean param0) {
        this.success = param0 ? true : false;
    }

    static {
    }
}
