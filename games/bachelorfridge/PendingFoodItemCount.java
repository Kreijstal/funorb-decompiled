/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingFoodItemCount extends IntrusiveNode {
    int field_h;
    static boolean field_f;
    int field_g;
    static UiComponent field_i;
    static String field_j;
    static int field_k;

    final void decrementPendingFoodCount(byte param0) {
        this.field_g = this.field_g - 1;
        int var2 = 41 % ((param0 + 14) / 40);
    }

    PendingFoodItemCount(int param0, int param1) {
        this.field_g = param1;
        this.field_h = param0;
    }

    public static void releaseStatics(int param0) {
        if (param0 > -111) {
          PendingFoodItemCount.releaseStatics(36);
          field_j = null;
          field_i = null;
          return;
        }
        field_j = null;
        field_i = null;
    }

    final void incrementPendingFoodCount(byte param0) {
        this.field_g = this.field_g + 1;
        int var2 = 115 / ((-80 - param0) / 46);
    }

    static {
        field_j = "No Awards";
    }
}
