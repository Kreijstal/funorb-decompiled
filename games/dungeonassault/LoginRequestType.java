/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginRequestType {
    static String[] field_b;
    static String field_a;
    int field_c;

    final static FrameTimer createFrameTimer(byte param0) {
        if (param0 != 108) {
          return (FrameTimer) null;
        }
        return (FrameTimer) ((Object) new NanoFrameTimer());
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void clearGlobalPointerInputListener(int param0) {
        Object var1 = null;
        Throwable var2 = null;
        Throwable decompiledCaughtException = null;
        if (DungeonGridDimensions.field_f != null) {
          var1 = DungeonGridDimensions.field_f;
          synchronized (var1) {
            DungeonGridDimensions.field_f = null;
          }
        }
        if (param0 < 24) {
          field_a = (String) null;
        }
    }

    public static void clearLoginRequestTypeStatics(byte param0) {
        field_b = null;
        if (param0 < 18) {
          LoginRequestType.clearGlobalPointerInputListener(-49);
          field_a = null;
          return;
        }
        field_a = null;
    }

    LoginRequestType(int param0) {
        this.field_c = param0;
    }

    static {
        field_a = "How will you style yourself?";
    }
}
