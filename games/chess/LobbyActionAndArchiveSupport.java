/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyActionAndArchiveSupport {
    static LobbyWidget field_a;
    static boolean field_b;
    static String field_e;
    static String field_d;
    static String field_c;

    final static boolean pollArchiveMasterIndex(int param0) {
        if (param0 != 25331) {
          return false;
        }
        return FullscreenStatusDialog.field_fb.loadMasterIndex(false);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 == -16534) {
          field_e = null;
          field_c = null;
          field_a = null;
          field_d = null;
          return;
        }
        field_d = (String) null;
        field_e = null;
        field_c = null;
        field_a = null;
        field_d = null;
    }

    static {
        field_d = "Resign";
        field_c = "Report <%0> for abuse";
    }
}
