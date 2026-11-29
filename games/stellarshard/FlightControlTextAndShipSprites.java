/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FlightControlTextAndShipSprites {
    static IntrusiveDeque field_c;
    static int field_a;
    static Sprite[] field_d;
    static String field_b;
    static String field_e;

    public static void clearStaticReferences(int param0) {
        int var1 = -21 / ((-47 - param0) / 36);
        field_b = null;
        field_e = null;
        field_d = null;
        field_c = null;
    }

    final static void checkIdleDisconnectGuard(byte param0) {
        if (param0 > -53) {
          FlightControlTextAndShipSprites.clearStaticReferences(22);
        }
    }

    static {
        field_b = "EXCLUSIVE";
        field_e = "Back-Thrust - <img=6>     Fire - <img=1> or <img=2>     Options - <img=3>";
        field_d = new Sprite[64];
    }
}
