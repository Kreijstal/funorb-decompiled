/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class rb extends mi {
    static String field_f;
    static td field_h;
    static int field_g;

    rb(long param0, String param1) {
        super(param0, param1);
    }

    final fe a(byte param0) {
        if (param0 != -24) {
          rb.clearDeclaredStaticReferences(-84);
          return MarkerSliderWidget.field_I;
        }
        return MarkerSliderWidget.field_I;
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_h = null;
        field_f = null;
        if (param0 >= -70) {
          rb.clearDeclaredStaticReferences(69);
        }
    }

    static {
        field_f = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!#$%&'*+-/=?^_{}~";
        field_h = new td();
        field_g = 0;
    }
}
