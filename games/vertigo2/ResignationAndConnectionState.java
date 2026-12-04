/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ResignationAndConnectionState {
    static Sprite field_b;
    static String field_c;
    static int field_a;

    public static void clearResignationResources(int param0) {
        field_b = null;
        if (param0 <= 63) {
          ResignationAndConnectionState.isGameServiceConnectionReady(44);
          field_c = null;
          return;
        }
        field_c = null;
    }

    final static boolean isGameServiceConnectionReady(int param0) {
        if (param0 != -27440) {
          return true;
        }
        if (null == WeightedObjectCache.field_k) {
          return false;
        }
        if (!ProxyAuthenticationRequiredException.field_d.isLoginOrSessionPhase((byte) 125)) {
          return false;
        }
        return true;
    }

    static {
        field_c = "You have resigned.";
    }
}
