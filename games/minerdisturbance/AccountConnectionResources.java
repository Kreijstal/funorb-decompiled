/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountConnectionResources {
    static int field_d;
    static Sprite field_a;
    static String field_e;
    static String field_c;
    static java.math.BigInteger field_b;
    static IndexedSprite[] field_f;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 == 16574) {
          field_f = null;
          field_e = null;
          field_c = null;
          field_b = null;
          return;
        }
        field_c = (String) null;
        field_f = null;
        field_e = null;
        field_c = null;
        field_b = null;
    }

    static {
        field_z = "kc.A(";
        field_e = "IO error - unable to communicate reliably with the data server. Please check any firewall/antivirus/filtering software.";
        field_c = "You can store your earned Achievements by logging in or creating a free account.<br><br>You will be given an opportunity to do this at the end of your current game, even if you select 'End Game' from the pause menu.";
        field_b = new java.math.BigInteger("6757747274818513864204534133465045479284128469717186816691454417744823753827902036844748836683348383638677747113757906301249837209713747402067689777172847");
    }
}
