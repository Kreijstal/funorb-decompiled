/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountErrorAndNoticeLayout {
    static String field_c;
    static Sprite[] field_a;
    static Archive field_b;

    final static AccountServiceResult createAccountErrorResult(int param0, byte param1, String param2) {
        AccountServiceResult var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        AccountServiceResult stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new AccountServiceResult(false);
          var3.message = param2;
          var4 = -32 % ((param1 - 37) / 49);
          var3.statusCode = param0;
          stackIn_1_0 = var3;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_4_0 = var3_ref;
          stackIn_4_1 = new StringBuilder().append("aj.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    final static void configureNoticeTextMetrics(int param0, int param1, int param2, int param3, int param4) {
        DebouncedFieldValidator.field_a = param4;
        TooltipTheme.field_a = param3;
        DelegatingCanvas.field_b = param2;
        if (param1 != -19605) {
          field_a = (Sprite[]) null;
          StartupMeshRenderer.field_d = param0;
          return;
        }
        StartupMeshRenderer.field_d = param0;
    }

    public static void clearStaticReferences(boolean param0) {
        field_c = null;
        if (param0) {
          field_b = (Archive) null;
          field_b = null;
          field_a = null;
          return;
        }
        field_b = null;
        field_a = null;
    }

    static {
        field_c = "Just play";
    }
}
