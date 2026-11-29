/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MeshMaterial {
    int field_a;
    static String[] field_b;
    static PcmStreamMixer field_d;
    static String field_c;
    static int field_f;
    static long field_e;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_c = null;
        field_d = null;
        if (param0 <= 70) {
          MeshMaterial.clearStaticReferences((byte) -66);
        }
    }

    static {
        field_z = "he.A(";
        field_b = new String[]{"Level 4", "Cubed", "Déjà Vu", "Like a Boss", "Final Flight", "Miniboss", "Tunnel Master", "Popular", "Centre of Attention", "Expert Player", "Out with a Bang", "Perfectionist", "Relentless", "Nowhere to Run", "Missed Me", "Dust Explosion", "Cold War", "Physical Edge", "Frightening", "From the Brink"};
        field_c = "Create";
        field_f = -1;
    }
}
