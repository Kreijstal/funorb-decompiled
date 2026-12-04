/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MouldyFoodIconState extends RetryMessageAndSearchFilterState {
    static String[] field_e;
    static Sprite[] field_c;
    static String field_d;
    private static String field_z;

    public static void releaseStatics(int param0) {
        field_d = null;
        int var1 = 71 % ((param0 - 1) / 60);
        field_e = null;
        field_c = null;
    }

    static {
        field_z = "ca.A(";
        field_e = new String[]{"angry", "norm", "shy"};
        field_d = "Year";
    }
}
