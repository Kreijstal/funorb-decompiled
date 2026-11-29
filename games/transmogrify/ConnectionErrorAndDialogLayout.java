/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ConnectionErrorAndDialogLayout {
    static int[][] field_c;
    static String field_a;
    static String field_b;

    final static int getKeyboardIdleTicks(byte param0) {
        if (param0 != -20) {
          ConnectionErrorAndDialogLayout.getKeyboardIdleTicks((byte) 61);
          return MenuTheme.field_a;
        }
        return MenuTheme.field_a;
    }

    public static void clearStaticReferences(byte param0) {
        field_c = (int[][]) null;
        field_b = null;
        if (param0 != -24) {
          ConnectionErrorAndDialogLayout.clearStaticReferences((byte) -33);
          field_a = null;
          return;
        }
        field_a = null;
    }

    static {
        field_a = "Okay";
        field_b = "IO error - unable to communicate reliably with the data server. Please check any firewall/antivirus/filtering software.";
    }
}
