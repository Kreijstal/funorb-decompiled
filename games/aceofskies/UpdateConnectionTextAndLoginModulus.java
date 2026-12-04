/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class UpdateConnectionTextAndLoginModulus {
    static java.math.BigInteger field_a;
    static String[] field_b;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 != -53) {
          UpdateConnectionTextAndLoginModulus.clearStaticReferences((byte) -104);
          field_b = null;
          return;
        }
        field_b = null;
    }

    static {
        field_z = "pb.A(";
        field_a = new java.math.BigInteger("6757747274818513864204534133465045479284128469717186816691454417744823753827902036844748836683348383638677747113757906301249837209713747402067689777172847");
        field_b = new String[]{"Connecting to update server", "Verbinde mit Aktualisierungsserver", "Connexion au serveur de mise à jour", "Conectando ao servidor de atualização", "Met updateserver verbinden", "Connecting to update server (untranslated)"};
    }
}
