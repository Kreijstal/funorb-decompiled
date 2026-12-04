/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RatedGameAndNextLabels {
    static String field_d;
    static String field_c;
    int field_b;
    int field_a;

    RatedGameAndNextLabels(int param0, int param1, int param2) {
        this.field_a = param1;
        this.field_b = param0;
    }

    public static void releaseStatics(int param0) {
        field_d = null;
        field_c = null;
        if (param0 != -28415) {
          RatedGameAndNextLabels.releaseStatics(85);
        }
    }

    static {
        field_c = "Next";
        field_d = "Play rated game";
    }
}
