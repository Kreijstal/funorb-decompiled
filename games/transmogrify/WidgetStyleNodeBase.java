/*
 * Decompiled by CFR-JS 0.4.0.
 */
class WidgetStyleNodeBase extends DualLinkNode {
    static java.math.BigInteger field_p;
    static volatile boolean field_l;
    static String field_o;
    static DynamicTextParameterType field_q;
    static int[] field_m;
    static GameLoadRequest field_n;

    final static DynamicTextParameterType findParameterTypeById(int param0, boolean param1) {
        int var3 = 0;
        DynamicTextParameterType[] var2;
        int var4;
        DynamicTextParameterType[] var5;
        var4 = Transmogrify.field_A ? 1 : 0;
        var5 = ArchiveRequest.listClientParameterTypes(-26481);
        var2 = var5;
        if (!param1) {
          return (DynamicTextParameterType) null;
        }
        for (var3 = 0; var5.length > var3; var3++) {
          if (var5[var3].field_c == param0) {
            return var5[var3];
          }
        }
        return null;
    }

    final static byte[] readSharedTextResource(String param0, byte param1) {
        RuntimeException var2 = null;
        byte[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 <= 104) {
            WidgetStyleNodeBase.clearStaticReferences(true);
          }
          stackIn_3_0 = AchievementUnlockEvent.field_g.getFileByName(param0, (byte) 118, "");
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("kb.B(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_n = null;
        field_m = null;
        field_o = null;
        field_p = null;
        field_q = null;
        if (param0) {
          field_o = (String) null;
        }
    }

    WidgetStyleNodeBase() {
    }

    static {
        field_l = true;
        field_p = new java.math.BigInteger("65537");
        field_m = new int[]{0, 1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, 32767, 65535, 131071, 262143, 524287, 1048575, 2097151, 4194303, 8388607, 16777215, 33554431, 67108863, 134217727, 268435455, 536870911, 1073741823, 2147483647, -1};
        field_q = new DynamicTextParameterType(13, 0, 1, 0);
        field_n = null;
    }
}
