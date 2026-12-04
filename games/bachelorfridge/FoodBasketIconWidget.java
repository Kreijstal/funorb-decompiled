/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FoodBasketIconWidget extends UiComponent {
    PendingFoodItemCount field_yb;
    static String field_wb;
    static String field_xb;
    static String field_zb;
    static int field_vb;

    final static void writeProgressQueryPacket(int param0, LeaderboardRequestAndNoticeState param1, int param2) {
        BitPacketBuffer var3 = StandardContentDialog.field_fb;
        var3.writeCipheredByte(param2, (byte) 126);
        var3.writeByte(2, 0);
        var3.writeByte(0, 0);
        if (param0 <= 62) {
          return;
        }
        try {
          var3.writeByte(param1.field_i, 0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "kr.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public static void releaseStatics(int param0) {
        field_zb = null;
        int var1 = 110 % ((-79 - param0) / 43);
        field_xb = null;
        field_wb = null;
    }

    FoodBasketIconWidget(int param0, Sprite param1, PendingFoodItemCount param2) {
        try {
          this.field_p = 39;
          this.field_v = param1;
          this.field_sb = 39;
          if (FoodBasketWidgetState.field_b.children != null) {
            this.field_kb = 39 * (FoodBasketWidgetState.field_b.children.countWithOffset(0) % 4);
            this.field_rb = FoodBasketWidgetState.field_b.children.countWithOffset(0) / 4 * 39 - 8;
          }
          this.field_yb = param2;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "kr.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_wb = "(Including <%0>)";
        field_xb = "Arena combat. Follow the tooltips on screen to continue.";
        field_zb = "Email: ";
    }
}
