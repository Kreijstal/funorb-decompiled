/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class jo {
    static String field_a;
    static int field_b;

    public static void a(int param0) {
        field_a = null;
        if (param0 != 16720) {
          og var2 = (og) null;
          jo.a(true, -106, (og) null);
        }
    }

    final static void a(boolean param0, int param1, og param2) {
        IsaacPacketBuffer var3 = null;
        try {
          if (!param0) {
            field_a = (String) null;
          }
          var3 = OutgoingPacketState.field_d;
          var3.writeCipheredOpcode(-121, param1);
          var3.writeByte(90, param2.field_j);
          var3.writeByte(90, param2.field_l);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "jo.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = "Unpacking sound effects";
    }
}
