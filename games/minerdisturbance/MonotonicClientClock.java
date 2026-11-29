/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MonotonicClientClock {
    static int[] field_a;

    public static void clearClockSharedArray(int param0) {
        if (param0 != 8192) {
          MonotonicClientClock.correctedCurrentTimeMillis((byte) 91);
          field_a = null;
          return;
        }
        field_a = null;
    }

    final synchronized static long correctedCurrentTimeMillis(byte param0) {
        int var3 = -9 / ((47 - param0) / 49);
        long var1 = System.currentTimeMillis();
        if (ArchiveRequest.field_A <= var1) {
          ArchiveRequest.field_A = var1;
          return var1 + QuickChatPhrase.field_u;
        }
        QuickChatPhrase.field_u = QuickChatPhrase.field_u + (-var1 + ArchiveRequest.field_A);
        ArchiveRequest.field_A = var1;
        return var1 + QuickChatPhrase.field_u;
    }

    static {
        field_a = new int[8192];
    }
}
