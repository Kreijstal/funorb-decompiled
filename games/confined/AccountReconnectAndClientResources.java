/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountReconnectAndClientResources {
    static String[] field_c;
    static int field_a;
    static byte[][] field_f;
    static PcmSample field_b;
    static GameAppletShell field_e;
    static String field_d;

    public static void clearStaticReferences(int param0) {
        field_f = (byte[][]) null;
        field_c = null;
        field_b = null;
        field_d = null;
        int var1 = -67 / ((param0 - 30) / 49);
    }

    final static boolean shouldReconnectAccount(int param0) {
        if (param0 != 28404) {
          AccountReconnectAndClientResources.clearStaticReferences(58);
          if (IntrusiveNode.field_e < 10) {
            return false;
          }
          if (!WhirlpoolHasher.field_j) {
            return !ProxyAuthenticationRequiredException.isLoggedInConnectionActive(param0 ^ -28329) ? true : false;
          }
          return false;
        }
        if (IntrusiveNode.field_e < 10) {
          return false;
        }
        if (!WhirlpoolHasher.field_j) {
          return !ProxyAuthenticationRequiredException.isLoggedInConnectionActive(param0 ^ -28329) ? true : false;
        }
        return false;
    }

    static {
        field_e = null;
        field_a = 0;
        field_d = "<col=FFFFFF>Ready energy:</col> depleted when you use your energy weapons. If it runs out, your weapons will stop firing for a moment to allow it to recharge.";
        field_c = new String[]{"By rating", "By win percentage"};
    }
}
