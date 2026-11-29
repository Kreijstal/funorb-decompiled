/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ii {
    static int[] field_b;
    static sg field_e;
    static String field_f;
    static int field_c;
    static boolean field_d;
    static volatile boolean field_a;

    public static void resetStaticState(int param0) {
        field_b = null;
        if (param0 != 4308) {
          field_c = 119;
          field_f = null;
          field_e = null;
          return;
        }
        field_f = null;
        field_e = null;
    }

    final static void a(AchievementSubmission param0, int param1, int param2) {
        if (param2 != 8192) {
          return;
        }
        try {
          IntrusiveNodeHashTable.field_c.addLast(param0, 27362);
          IntHashTable.a(param0, param1, 21719);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "ii.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_b = new int[8192];
        field_f = "Quit";
        field_e = new sg();
        field_a = true;
    }
}
