/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientInputAndNoticeResources {
    static RgbSprite field_a;
    static String[] field_e;
    static int field_b;
    static int field_f;
    static GameConnectionPhase field_h;
    static int field_c;
    static String field_d;
    static String field_g;

    final static void clearSharedInputHandler(int param0) {
        int var1 = 0;
        Object var2 = null;
        Throwable var3 = null;
        Throwable decompiledCaughtException = null;
        var1 = -57 / ((param0 - 13) / 46);
        if (ArchiveLoadStage.field_b == null) {
          return;
        }
        var2 = ArchiveLoadStage.field_b;
        synchronized (var2) {
          ArchiveLoadStage.field_b = null;
        }
    }

    public static void resetStaticState(int param0) {
        if (param0 == -32311) {
          field_h = null;
          field_g = null;
          field_d = null;
          field_a = null;
          field_e = null;
          return;
        }
        field_c = -92;
        field_h = null;
        field_g = null;
        field_d = null;
        field_a = null;
        field_e = null;
    }

    static {
        field_d = "An orb has been destroyed!";
        field_h = new GameConnectionPhase();
        field_g = "ICE SHOT";
    }
}
