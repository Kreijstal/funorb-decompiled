/*
 * Decompiled by CFR-JS 0.4.0.
 */
class BeveledTextFieldPainter extends DefaultTextWidgetRenderer {
    static volatile int field_u;
    static IndexedSprite[] field_w;
    static RgbSprite field_v;
    static String field_t;

    BeveledTextFieldPainter(int param0) {
        this(DualLinkNode.field_i, param0);
    }

    final static String decodeCp1252Bytes(byte param0, byte[] param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        String stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = -41 % ((param0 + 59) / 35);
          stackIn_1_0 = Cp1252TextSupport.decodeCp1252String(param1.length, (byte) 79, param1, 0);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("mj.DA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    BeveledTextFieldPainter(BitmapFont param0, int param1) {
        super(param0, 4, 2, 2, 2, param1, -1, 0, 1, param0.field_x, -1, 2147483647, false);
    }

    public static void clearTextFieldPainterSharedReferences(int param0) {
        field_t = null;
        field_v = null;
        field_w = null;
        if (param0 != 2147483647) {
          byte[] var2 = (byte[]) null;
          BeveledTextFieldPainter.decodeCp1252Bytes((byte) 69, (byte[]) null);
        }
    }

    public final void paintWidget(boolean param0, int param1, UiWidget param2, int param3, int param4) {
        RuntimeException var6 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            MouseInput.drawBeveledWidgetBorder(param2.field_w, param4 + param2.field_o, param2.field_m + param3, param2.field_k, 60);
          }
          super.paintWidget(param0, 127, param2, param3, param4);
          if (param1 >= 94) {
            return;
          }
          BeveledTextFieldPainter.clearTextFieldPainterSharedReferences(-42);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_8_0 = var6;
          stackIn_8_1 = new StringBuilder().append("mj.J(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static boolean isEmailValidationPending(byte param0) {
        if (param0 != 114) {
          return true;
        }
        return !PowerUpPickup.field_f.isAvailabilityCheckComplete(false) ? true : false;
    }

    static {
        field_u = -1;
        field_t = "Easy";
    }
}
