/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ContactEntry extends WidgetStyleProperties {
    int field_mb;
    static int[][] field_kb;
    String field_jb;
    static String field_ib;
    String field_lb;
    static int field_ob;
    static int field_nb;

    final static void detachSharedMouseHandler(byte param0) {
        int var1 = 0;
        Object var2 = null;
        Throwable var3 = null;
        Throwable decompiledCaughtException = null;
        var1 = 61 % ((7 - param0) / 35);
        if (ChatMessage.field_i == null) {
          return;
        }
        var2 = ChatMessage.field_i;
        synchronized (var2) {
          ChatMessage.field_i = null;
        }
    }

    public static void clearDeclaredStaticReferences(boolean param0) {
        field_ib = null;
        if (param0) {
          return;
        }
        field_kb = (int[][]) null;
    }

    ContactEntry() {
        super(0L, (WidgetStyleProperties) null);
    }

    static {
        field_ib = "<%0>Bridge:<%1> these collapse as the fleas run across so that only one flea gets over, and the others fall down behind.";
    }
}
