/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MonotonicClientClock {
    static boolean field_a;
    private static String field_z;

    final synchronized static long correctedCurrentTimeMillis(int param0) {
        long var1 = System.currentTimeMillis();
        if (!(TextSubstitutionAndClockState.field_c <= var1)) {
          ClientTimingAndSocketCleanupState.field_i = ClientTimingAndSocketCleanupState.field_i + (TextSubstitutionAndClockState.field_c - var1);
        }
        if (param0 <= -55) {
          TextSubstitutionAndClockState.field_c = var1;
          return var1 + ClientTimingAndSocketCleanupState.field_i;
        }
        field_a = false;
        TextSubstitutionAndClockState.field_c = var1;
        return var1 + ClientTimingAndSocketCleanupState.field_i;
    }

    static {
        field_z = "kh.A(";
        field_a = false;
    }
}
