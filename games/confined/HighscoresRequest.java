/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscoresRequest extends IntrusiveNode {
    int[][] field_q;
    int field_o;
    int field_w;
    boolean field_t;
    long[][] field_p;
    int field_s;
    static int field_n;
    static int field_r;
    static GameSession field_v;
    String[][] field_u;
    static String field_x;
    static String field_m;

    public static void clearStaticReferences(int param0) {
        if (param0 != -1362) {
          return;
        }
        field_x = null;
        field_m = null;
        field_v = null;
    }

    final static boolean tryLoadAllArchiveGroups(ResourceArchive param0, int param1) {
        RuntimeException var2 = null;
        boolean stackIn_4_0 = false;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == -1) {
            stackIn_4_0 = param0.tryLoadAllGroups(25057);
            return stackIn_4_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("qn.A(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void setTickRate(int param0, int param1) {
        SkeletalAnimationRig.field_u = 1000000000L / (long)param1;
        if (param0 <= 41) {
          HighscoresRequest.setTickRate(-4, -31);
        }
    }

    HighscoresRequest() {
    }

    static {
        field_n = -1;
        field_x = "D";
        field_m = "Go Back";
    }
}
