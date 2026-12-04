/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MonotonicClientClock {
    static int field_b;
    static Sprite field_c;
    static BufferedCacheFile field_a;

    final synchronized static long correctedCurrentTimeMillis(byte param0) {
        long var1 = 0L;
        long var1Lifetime1;
        if (param0 == 73) {
          var1 = System.currentTimeMillis();
          if (!(var1 >= FoodDefinitionTableState.field_l)) {
            GameFullNoticeState.field_f = GameFullNoticeState.field_f + (FoodDefinitionTableState.field_l - var1);
          }
          FoodDefinitionTableState.field_l = var1;
          return var1 + GameFullNoticeState.field_f;
        }
        MonotonicClientClock.correctedCurrentTimeMillis((byte) 126);
        var1Lifetime1 = System.currentTimeMillis();
        if (!(var1Lifetime1 >= FoodDefinitionTableState.field_l)) {
          GameFullNoticeState.field_f = GameFullNoticeState.field_f + (FoodDefinitionTableState.field_l - var1Lifetime1);
        }
        FoodDefinitionTableState.field_l = var1Lifetime1;
        return var1Lifetime1 + GameFullNoticeState.field_f;
    }

    final static void queueAccountBackAction(byte param0) {
        if (param0 < 88) {
          return;
        }
        FridgeDirtLevelState.queueAccountUiAction(4, 8192);
    }

    public static void releaseClockStatics(boolean param0) {
        field_a = null;
        if (!param0) {
          MonotonicClientClock.correctedCurrentTimeMillis((byte) -90);
          field_c = null;
          return;
        }
        field_c = null;
    }

    static {
        field_b = -1;
    }
}
