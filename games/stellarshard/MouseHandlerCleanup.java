/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MouseHandlerCleanup {
    static String field_a;

    final static void releaseMouseHandler(int param0) {
        int var1 = 0;
        Object var1_ref = null;
        Throwable var2 = null;
        Throwable decompiledCaughtException = null;
        if (null != AccountDialogState.field_c) {
          var1_ref = AccountDialogState.field_c;
          synchronized (var1_ref) {
            AccountDialogState.field_c = null;
          }
        }
        var1 = 36 / ((68 - param0) / 48);
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != -14755) {
          field_a = (String) null;
        }
    }

    static {
        field_a = "Play free version";
    }
}
