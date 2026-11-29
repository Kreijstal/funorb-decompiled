/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class AccountDialogResources {
    static String field_a;
    static String[] field_c;
    static AccountRegistrationPanel field_b;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        if (param0 == -22719) {
          field_c = null;
          field_b = null;
          field_a = null;
          return;
        }
        AccountDialogResources.clearStaticReferences(54);
        field_c = null;
        field_b = null;
        field_a = null;
    }

    static {
        field_z = "ib.A(";
        field_a = "IO error - unable to communicate reliably with the data server. Please check any firewall/antivirus/filtering software.";
    }
}
