/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PowerOrbAndMembershipResources {
    static PowerupType field_a;
    static int field_f;
    static byte[][] field_d;
    static String field_c;
    static String[] field_b;
    static String field_g;
    static int field_e;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        if (param0 != -77) {
          return;
        }
        field_a = null;
        field_d = (byte[][]) null;
        field_b = null;
        field_c = null;
        field_g = null;
    }

    static {
        field_z = "ac.A(";
        field_a = new PowerupType(6, 0, 4, 2);
        field_c = "Shooting a power orb will change its type, allowing you to customise your ship.";
        field_g = "Accept";
        field_b = new String[]{"All other member expansions", "Loads more Achievements", "Full community features"};
    }
}
