/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingRankingQueries {
    static IntrusiveDeque field_a;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        int var1 = -77 % ((-10 - param0) / 58);
        field_a = null;
    }

    static {
        field_z = "nh.A(";
        field_a = new IntrusiveDeque();
    }
}
