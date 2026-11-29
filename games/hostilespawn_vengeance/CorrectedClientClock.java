/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CorrectedClientClock {
    static String field_c;
    static String field_d;
    static RgbSprite field_e;
    static int field_a;
    static int field_b;

    final synchronized static long correctedCurrentTimeMillis(byte param0) {
        long var1 = System.currentTimeMillis();
        if (ResourceArchive.field_e > var1) {
          BufferedSocket.field_c = BufferedSocket.field_c + (-var1 + ResourceArchive.field_e);
          ResourceArchive.field_e = var1;
          if (param0 == 80) {
            return var1 + BufferedSocket.field_c;
          }
          return 95L;
        }
        ResourceArchive.field_e = var1;
        if (param0 == 80) {
          return var1 + BufferedSocket.field_c;
        }
        return 95L;
    }

    public static void clearClockAndMenuStatics(boolean param0) {
        field_c = null;
        field_d = null;
        field_e = null;
        if (param0) {
          CorrectedClientClock.correctedCurrentTimeMillis((byte) 43);
        }
    }

    static {
        field_c = "Waiting for sound effects";
        field_d = "Resume Game";
        field_b = -1;
    }
}
