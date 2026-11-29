/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientConnectionPhase {
    static RgbSprite field_f;
    static int field_g;
    static String[] field_e;
    static String field_d;
    static int[] field_h;
    static IndexedSprite field_b;
    static int field_c;
    static java.awt.Frame field_a;

    final boolean isAuthenticatedOrAwaitingLoginDetails(boolean param0) {
        if (param0) {
          ClientConnectionPhase.isLoginScreenActive((byte) 20);
          if (this == ResourceLoadingStep.field_c) {
            return true;
          }
          if (this != AppletSessionSupport.field_d) {
            return this == SectorCacheStore.field_d ? true : false;
          }
          return true;
        }
        if (this == ResourceLoadingStep.field_c) {
          return true;
        }
        if (this == AppletSessionSupport.field_d) {
          return true;
        }
        if (this != SectorCacheStore.field_d) {
          return false;
        }
        return true;
    }

    final static boolean isLoginScreenActive(byte param0) {
        GuestSessionSupport.field_a = true;
        BalancedTextWrapper.field_a = 15000L + InterfaceThemeAndRosterSupport.correctedCurrentTimeMillis(false);
        if (param0 == -103) {
          return ClientDisplaySupport.field_b == 11 ? true : false;
        }
        field_g = -116;
        return ClientDisplaySupport.field_b == 11 ? true : false;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          return;
        }
        field_f = null;
        field_b = null;
        field_h = null;
        field_e = null;
        field_d = null;
        field_a = null;
    }

    static {
        field_f = new RgbSprite(540, 140);
        field_e = new String[]{"Showing by rating", "Showing by win percentage"};
        field_d = "To Customer Support";
        field_c = 20;
    }
}
