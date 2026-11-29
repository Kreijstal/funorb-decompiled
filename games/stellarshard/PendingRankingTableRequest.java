/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingRankingTableRequest extends IntrusiveNode {
    boolean field_s;
    long[][] field_w;
    String[][] field_u;
    static String field_m;
    static int field_k;
    static String field_v;
    static Sprite[] field_l;
    static int field_n;
    int field_q;
    int[][] field_o;
    int field_r;
    static int field_p;
    int field_t;

    final static boolean matchesLocalDisplayName(int param0, String param1) {
        RuntimeException var2 = null;
        CharSequence var3 = null;
        boolean stackIn_4_0 = false;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 86) {
            return true;
          }
          var3 = (CharSequence) ((Object) param1);
          stackIn_4_0 = AccountValidationStatus.field_b.equals(Base37LoginCredentials.normalizeAccountName(var3, false));
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("hk.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_m = null;
        field_v = null;
        if (param0) {
          field_m = (String) null;
          field_l = null;
          return;
        }
        field_l = null;
    }

    PendingRankingTableRequest() {
    }

    static {
        field_m = null;
        field_k = -1;
        field_v = "By clicking Create, you agree to the <%0><hotspot=0>Terms of Use</hotspot><%1> and <%0><hotspot=1>Privacy Policy</hotspot><%1>.";
        field_n = 0;
        field_p = 810586144;
    }
}
