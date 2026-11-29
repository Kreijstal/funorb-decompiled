/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingLookupQuery extends IntrusiveNode {
    static IntrusiveDeque field_k;
    static int[] field_h;
    static String field_j;
    static BitmapFont field_i;

    final static boolean scheduleReconnectCheck(boolean param0) {
        ByteStorage.field_c = param0 ? true : false;
        PendingIntArrayQuery.field_i = 15000L + ClientTimingSupport.correctedCurrentTimeMillis(0);
        return IntrusiveDequeCursor.field_g == 11 ? true : false;
    }

    private PendingLookupQuery() throws Throwable {
        throw new Error();
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 == -48) {
          field_h = null;
          field_j = null;
          field_i = null;
          field_k = null;
          return;
        }
        PendingLookupQuery.clearStaticReferences((byte) -113);
        field_h = null;
        field_j = null;
        field_i = null;
        field_k = null;
    }

    static {
        field_k = new IntrusiveDeque();
    }
}
