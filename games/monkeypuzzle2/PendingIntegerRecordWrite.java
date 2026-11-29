/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingIntegerRecordWrite extends IntrusiveNode {
    int field_l;
    int field_e;
    int field_k;
    int field_f;
    static String field_i;
    static int[] field_m;
    int field_g;
    int field_j;
    static TrackerMusicModule field_h;

    final static long getGameSocketIdleMillis(int param0) {
        if (param0 < 44) {
          PendingIntegerRecordWrite.getGameSocketIdleMillis(-105);
          return ClientClockAndRandomSupport.correctedCurrentTimeMillis(0) - HighscoreSubmission.field_k;
        }
        return ClientClockAndRandomSupport.correctedCurrentTimeMillis(0) - HighscoreSubmission.field_k;
    }

    public static void clearMusicAndLayoutReferences(byte param0) {
        field_h = null;
        field_i = null;
        if (param0 != -47) {
          PendingIntegerRecordWrite.getGameSocketIdleMillis(14);
          field_m = null;
          return;
        }
        field_m = null;
    }

    final static void setMenuTextLayoutMetrics(int param0, int param1, int param2, int param3, int param4) {
        SpriteDecodeAndCanvasSupport.field_a = param2;
        if (param3 == 8192) {
          ResizableModalDialog.field_M = param1;
          GamePacketBuffer.field_n = param0;
          WhirlpoolHasher.field_a = param4;
          return;
        }
        PendingIntegerRecordWrite.clearMusicAndLayoutReferences((byte) 47);
        ResizableModalDialog.field_M = param1;
        GamePacketBuffer.field_n = param0;
        WhirlpoolHasher.field_a = param4;
    }

    private PendingIntegerRecordWrite() throws Throwable {
        throw new Error();
    }

    static {
        field_i = "Login: ";
        field_m = new int[8192];
    }
}
