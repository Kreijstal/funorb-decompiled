/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class dj {
    int field_g;
    static EmailValidationError field_f;
    int field_b;
    static int field_a;
    int field_c;
    static String field_e;
    int field_d;

    final static int c(int param0) {
        if (param0 != 0) {
          return -27;
        }
        return IntrusiveDequeIterator.field_a;
    }

    public static void clearStaticReferences(int param0) {
        field_f = null;
        if (param0 <= 48) {
          field_f = (EmailValidationError) null;
          field_e = null;
          return;
        }
        field_e = null;
    }

    final static DefaultTextWidgetRenderer getDefaultLabelRenderer(int param0) {
        if (null == t.field_j) {
          t.field_j = new DefaultTextWidgetRenderer(me.field_c, 20, 0, 0, 0, 11579568, -1, 0, 0, me.field_c.field_s, -1, 2147483647, true);
          if (param0 != 31959) {
            field_f = (EmailValidationError) null;
            return t.field_j;
          }
          return t.field_j;
        }
        if (param0 == 31959) {
          return t.field_j;
        }
        field_f = (EmailValidationError) null;
        return t.field_j;
    }

    static {
        field_f = new EmailValidationError();
    }
}
