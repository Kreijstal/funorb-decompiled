/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ReflectionCheckQueue {
    static IntrusiveDeque field_c;
    static boolean field_d;
    static volatile int field_b;
    static int field_e;
    static String field_a;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          return;
        }
        field_a = null;
        field_c = null;
    }

    static {
        field_z = "oc.A(";
        field_b = 0;
        field_e = 0;
        field_c = new IntrusiveDeque();
    }
}
