/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class VerticalGradientOperator extends TextureOperator {
    static int field_k;
    static int field_m;
    static String field_n;
    static String field_l;

    public static void resetStaticState(int param0) {
        field_n = null;
        if (param0 >= -18) {
          field_m = -104;
          field_l = null;
          return;
        }
        field_l = null;
    }

    final int[] getMonochromeRow(int param0, int param1) {
        int[] var4 = this.field_j.getMonochromeRow(param0, -1);
        int[] var3 = var4;
        if (param1 != 0) {
          field_n = (String) null;
          if (this.field_j.field_m) {
            ArrayOperations.fillInts(var4, 0, AccountRequestField.field_d, ShapeRasterState.field_f[param0]);
            return var4;
          }
          return var4;
        }
        if (!this.field_j.field_m) {
          return var4;
        }
        ArrayOperations.fillInts(var4, 0, AccountRequestField.field_d, ShapeRasterState.field_f[param0]);
        return var4;
    }

    public VerticalGradientOperator() {
        super(0, true);
    }

    final static ClientException wrapException(Throwable param0, String param1) {
        ClientException var2 = null;
        if (!(param0 instanceof ClientException)) {
          var2 = new ClientException(param0, param1);
        } else {
          var2 = (ClientException) ((Object) param0);
          var2.context = var2.context + ' ' + param1;
        }
        return var2;
    }

    static {
        field_m = 0;
        field_n = "Auto-respond to <%0>";
        field_k = 0;
        field_l = "Invite players";
    }
}
