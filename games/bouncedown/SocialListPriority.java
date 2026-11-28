/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SocialListPriority {
    static java.math.BigInteger field_a;
    static int[] field_c;
    static int field_d;
    static String field_b;

    public static void clearSharedKeyAndTableReferences(boolean param0) {
        if (!param0) {
          field_b = null;
          field_a = null;
          field_c = null;
          return;
        }
        SocialListEntry var2 = (SocialListEntry) null;
        SocialListPriority.hasHigherSocialListPriority((SocialListEntry) null, 3, (SocialListEntry) null);
        field_b = null;
        field_a = null;
        field_c = null;
    }

    final static boolean hasHigherSocialListPriority(SocialListEntry param0, int param1, SocialListEntry param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = Bounce.field_N;
        try {
          if (param1 != 200) {
            field_c = (int[]) null;
          }
          var3_int = param2.field_mb - param0.field_mb;
          if (param2.field_kb == PcmResampler.field_d) {
            var3_int -= 200;
          } else {
            if (null == param2.field_kb) {
              var3_int += 200;
            }
          }
          if (param0.field_kb != PcmResampler.field_d) {
            if (param0.field_kb == null) {
              var3_int -= 200;
            }
          } else {
            var3_int += 200;
          }
          return !(var3_int <= 0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_17_0 = var3;
          stackIn_17_1 = new StringBuilder().append("ja.B(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    static {
        IntrusiveDeque discarded$0 = new IntrusiveDeque();
        field_a = new java.math.BigInteger("6757747274818513864204534133465045479284128469717186816691454417744823753827902036844748836683348383638677747113757906301249837209713747402067689777172847");
        field_d = 64;
        field_c = new int[1024];
    }
}
