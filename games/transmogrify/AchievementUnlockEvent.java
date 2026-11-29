/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementUnlockEvent extends IntrusiveNode {
    static int field_j;
    static ResourceArchive field_g;
    static int field_k;
    static int field_h;
    int field_i;

    final static AccountNameValidationResult prepareValidationForChangedLoginName(int param0, String param1) {
        RuntimeException var2 = null;
        AccountNameValidationResult stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 17118) {
            AchievementUnlockEvent.resetStaticState((byte) 93);
          }
          if (CacheEntry.field_l.hasValidationResult(-26753) &&
            !param1.equals(CacheEntry.field_l.getRequestedName((byte) -41))) {
            CacheEntry.field_l = WeekdayNamesAndMenuAssets.createAccountNameValidationResult(param0 ^ -17080, param1);
          }
          stackIn_7_0 = CacheEntry.field_l;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("pi.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    public static void resetStaticState(byte param0) {
        field_g = null;
        if (param0 != -110) {
          field_k = -126;
        }
    }

    final static byte[] copyBytes(byte param0, byte[] param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        byte[] var3 = null;
        String var4 = null;
        byte[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = param1.length;
          var3 = new byte[var2_int];
          ArrayBlockSupport.copyByteRange(param1, 0, var3, 0, var2_int);
          if (param0 != -29) {
            var4 = (String) null;
            AchievementUnlockEvent.prepareValidationForChangedLoginName(-109, (String) null);
          }
          stackIn_3_0 = var3;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("pi.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    AchievementUnlockEvent(int param0) {
        this.field_i = param0;
    }

    static {
        field_j = 10;
    }
}
