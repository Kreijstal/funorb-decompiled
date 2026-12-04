/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlayerListAndMusicLoadingResources {
    static IntrusiveDeque field_a;
    static String field_c;
    static UiPanel field_b;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 <= 124) {
          field_b = (UiPanel) null;
          field_a = null;
          field_c = null;
          return;
        }
        field_a = null;
        field_c = null;
    }

    static {
        field_z = "tm.A(";
        field_c = "Waiting for music";
    }
}
