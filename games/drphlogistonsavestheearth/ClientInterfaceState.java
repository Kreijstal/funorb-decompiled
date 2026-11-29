/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientInterfaceState {
    static DialogTransitionPhase field_c;
    static float field_d;
    static Boolean field_a;
    static int field_b;

    final static void clearSharedKeyboardHandler(int param0) {
        Object var1 = null;
        Throwable var2 = null;
        Throwable decompiledCaughtException = null;
        if (param0 != -19495) {
          return;
        }
        if (null == KeyboardAndHudState.field_c) {
          return;
        }
        var1 = KeyboardAndHudState.field_c;
        synchronized (var1) {
          KeyboardAndHudState.field_c = null;
        }
    }

    public static void clearStaticReferences(int param0) {
        int var1 = -112 % ((-73 - param0) / 51);
        field_c = null;
        field_a = null;
    }

    static {
        field_c = new DialogTransitionPhase();
    }
}
