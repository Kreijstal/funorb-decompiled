/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveSocketRequestState {
    static String field_b;
    static String field_d;
    static PlatformTask field_a;
    static String field_e;
    static int field_c;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        if (param0 > 13) {
          field_a = null;
          field_b = null;
          field_d = null;
          field_e = null;
          return;
        }
        field_e = (String) null;
        field_a = null;
        field_b = null;
        field_d = null;
        field_e = null;
    }

    static {
        field_z = "kd.A(";
        field_d = "Enter a password for this account. Try to pick a strong password that can't easily be guessed.";
        field_b = "Names can only contain letters, numbers, spaces and underscores";
    }
}
