/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HealthIconAndSpriteBuffers {
    static Sprite field_e;
    static Sprite field_c;
    static IndexedSprite field_b;
    static java.math.BigInteger field_a;
    static Sprite[] field_d;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        if (param0 <= -93) {
          field_b = null;
          field_a = null;
          field_e = null;
          field_c = null;
          return;
        }
        field_a = (java.math.BigInteger) null;
        field_b = null;
        field_a = null;
        field_e = null;
        field_c = null;
    }

    static {
        field_z = "mb.A(";
        field_e = new Sprite(96, 96);
        field_c = new Sprite(0, 0);
        field_a = new java.math.BigInteger("65537");
    }
}
