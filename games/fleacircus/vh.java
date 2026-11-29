/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class vh extends IntrusiveNode {
    int field_m;
    static int field_o;
    static String field_k;
    static int[][] field_j;
    int field_n;
    static int field_l;
    static int[] field_i;

    public static void clearControlRequestStaticReferences(int param0) {
        if (param0 == -889323520) {
          field_j = (int[][]) null;
          field_k = null;
          field_i = null;
          return;
        }
        vh.sleepMillis(-16L, -34);
        field_j = (int[][]) null;
        field_k = null;
        field_i = null;
    }

    private vh() throws Throwable {
        throw new Error();
    }

    final static void resetArchiveConnectionFailureCounters(int param0) {
        BufferedSocket.field_k.field_c = param0;
        BufferedSocket.field_k.field_b = 0;
    }

    final static void sleepMillis(long param0, int param1) {
        int var3 = 9 % ((param1 + 45) / 39);
        if (param0 <= 0L) {
          return;
        }
        if (param0 % 10L != 0L) {
          df.sleepIgnoringInterrupts(-119, param0);
          return;
        }
        df.sleepIgnoringInterrupts(-122, -1L + param0);
        df.sleepIgnoringInterrupts(71, 1L);
    }

    static {
        field_k = "Passwords must be between 5 and 20 characters long";
        field_o = -889323520;
    }
}
