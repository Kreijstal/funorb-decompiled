/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountDetailsValidation {
    static IndexedSprite field_f;
    static String field_e;
    static int field_b;
    static int field_a;
    static String field_c;
    static int field_d;

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        field_f = null;
        if (param0 >= -51) {
          field_f = (IndexedSprite) null;
          field_c = null;
          return;
        }
        field_c = null;
    }

    final static int pollAccountDetailsValidation(AccountIdentifier param0, int param1, AccountIdentifier param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        String var4 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = 9 / ((param1 + 24) / 60);
          var4 = (String) null;
          stackIn_1_0 = CachedArchiveSource.pollAccountRegistrationRequest((String) null, param0, param2, false, 0, (byte) 96, 0);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_4_0 = var3;
          stackIn_4_1 = new StringBuilder().append("fg.A(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    static {
        field_e = null;
        field_d = -1;
    }
}
