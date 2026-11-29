/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameAlphabetAndSuggestions {
    static String field_b;
    static String[] field_a;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        if (param0 != -24856) {
          AccountNameAlphabetAndSuggestions.clearStaticReferences(15);
          field_b = null;
          field_a = null;
          return;
        }
        field_b = null;
        field_a = null;
    }

    static {
        field_z = "cg.A(";
        field_b = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        field_a = new String[255];
    }
}
