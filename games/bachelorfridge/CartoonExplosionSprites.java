/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CartoonExplosionSprites {
    static GameConnectionPhase field_b;
    static int[] field_a;
    static IntrusiveDeque field_c;
    static Sprite[] field_d;
    private static String field_z;

    public static void releaseStatics(int param0) {
        if (param0 <= -31) {
          field_b = null;
          field_d = null;
          field_c = null;
          field_a = null;
          return;
        }
        CartoonExplosionSprites.releaseStatics(18);
        field_b = null;
        field_d = null;
        field_c = null;
        field_a = null;
    }

    static {
        field_z = "mba.A(";
        field_b = new GameConnectionPhase();
    }
}
