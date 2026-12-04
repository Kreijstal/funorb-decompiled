/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StrongCacheEntry extends WeightedCacheEntry {
    static String field_p;
    static boolean field_q;
    private Object field_o;
    static int field_r;

    public static void resetStaticState(int param0) {
        field_p = null;
        if (param0 != 400) {
          field_r = 18;
        }
    }

    final static void setScaledAnimationTiming(int param0, int param1) {
        ByteArrayPoolSupport.field_c = 400 * param1 / 150;
        ByteArrayPoolSupport.field_a = (param1 << 16) / 150;
        if (param0 < -71) {
          ByteArrayPoolSupport.field_b = 100 * param1 / 150;
          return;
        }
        StrongCacheEntry.setScaledAnimationTiming(-106, -80);
        ByteArrayPoolSupport.field_b = 100 * param1 / 150;
    }

    StrongCacheEntry(Object param0, int param1) {
        super(param1);
        try {
          this.field_o = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "qd.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final boolean isSoftCacheEntry(int param0) {
        if (param0 != -964) {
          field_q = true;
          return false;
        }
        return false;
    }

    final Object getCachedValue(int param0) {
        if (param0 != -18088) {
          return (Object) null;
        }
        return this.field_o;
    }

    static {
        field_p = "This is a key.<br><br>When you collect a key,<br>all the safes of the same<br>colour will open. The<br>safes usually contain crystals, so you'll probably need to open them to complete the level.";
        field_r = 64;
    }
}
