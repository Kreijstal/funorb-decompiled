/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CampaignScoreState {
    static int field_e;
    static String field_f;
    static EmailValidationError field_a;
    static String field_c;
    static Boolean field_d;
    static int field_b;

    public static void resetStaticState(int param0) {
        field_f = null;
        field_d = null;
        field_c = null;
        field_a = null;
        if (param0 <= -102) {
          return;
        }
        field_b = -22;
    }

    final static int greatestCommonDivisor(int param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int stackIn_3_0 = 0;
        int stackIn_9_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_intLifetime1;
        var4 = Terraphoenix.field_V;
        try {
          if (param0 != -1) {
            stackIn_3_0 = -89;
            return stackIn_3_0;
          }
          if (param1 > param2) {
            var3_int = param2;
            param2 = param1;
            param1 = var3_int;
          }
          while (param1 != 0) {
            var3_intLifetime1 = param2 % param1;
            param2 = param1;
            param1 = var3_intLifetime1;
          }
          stackIn_9_0 = param2;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var3), "ge.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_f = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        field_a = new EmailValidationError();
        field_b = 608;
    }
}
