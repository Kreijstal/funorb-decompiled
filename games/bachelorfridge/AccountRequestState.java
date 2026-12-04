/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountRequestState {
    static VerticalScrollPane field_b;
    static boolean field_a;
    static int field_c;

    public static void releaseStatics(int param0) {
        if (param0 != 9680) {
          AccountRequestState.getChatFilterForChannel(73, 86);
          field_b = null;
          return;
        }
        field_b = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static int getChatFilterForChannel(int param0, int param1) {
        int var2 = 0;
        int var2Lifetime1;
        if (param1 == 26291) {
          var2 = 0;
          if (param0 == 0) {
            var2 = ShuffleSpecial.field_p;
          }
          if (param0 == 1) {
            var2 = IncomingGamePacketState.field_c;
          }
          if (2 == param0) {
            var2 = SavedRasterState.field_g;
          }
          return var2;
        }
        AccountRequestState.getChatFilterForChannel(-60, 33);
        var2Lifetime1 = 0;
        if (param0 == 0) {
          var2Lifetime1 = ShuffleSpecial.field_p;
        }
        if (param0 == 1) {
          var2Lifetime1 = IncomingGamePacketState.field_c;
        }
        if (2 == param0) {
          var2Lifetime1 = SavedRasterState.field_g;
        }
        return var2Lifetime1;
    }

    static {
    }
}
