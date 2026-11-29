/*
 * Decompiled by CFR-JS 0.4.0.
 */
class GameServiceRequestQueue {
    static IntrusiveDeque field_a;
    private static String field_z;

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          GameServiceRequestQueue.clearStaticReferences(false);
          field_a = null;
          return;
        }
        field_a = null;
    }

    static {
        field_z = "qf.F(";
        field_a = new IntrusiveDeque();
    }
}
