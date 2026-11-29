/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientInputTiming {
    static int field_b;
    static String field_a;
    static PendingRankingTableRequest field_d;
    static int field_c;

    final static int getTicksSincePointerInput(boolean param0) {
        if (!param0) {
          return 109;
        }
        return GameApplet.field_e;
    }

    final static boolean hasStartupLogoFinished(byte param0) {
        if (param0 < 31) {
          return true;
        }
        return StartupUiState.field_d > 250 ? true : false;
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        field_a = null;
        if (param0 < 87) {
          ClientInputTiming.clearStaticReferences((byte) 2);
        }
    }

    static {
        field_a = "To server list";
        field_c = 0;
    }
}
