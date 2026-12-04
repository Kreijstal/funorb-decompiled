/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NativeLibraryArchiveAndMembershipState {
    static boolean[] field_c;
    static ResourceArchive field_b;
    static String field_a;
    private static String field_z;

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          field_c = null;
          field_a = null;
          field_b = null;
          return;
        }
        NativeLibraryArchiveAndMembershipState.clearStaticReferences(true);
        field_c = null;
        field_a = null;
        field_b = null;
    }

    static {
        field_z = "rj.A(";
        field_c = new boolean[]{true, true, false};
        field_a = "Members";
    }
}
