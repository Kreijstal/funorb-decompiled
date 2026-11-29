/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ModalDialogUiState {
    static String field_b;
    static RgbSprite[] field_a;
    static ModalDialogHost field_e;
    static String field_d;
    static int field_f;
    static IndexedSprite field_g;
    static ResourceArchive field_c;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_b = null;
        field_a = null;
        field_g = null;
        field_e = null;
        field_d = null;
        if (param0 != -14986) {
          ModalDialogUiState.clearStaticReferences(-24);
        }
    }

    static {
        field_z = "im.A(";
        field_b = "Reload game";
        field_d = "Ok, both the door and lift are unlocked now. Time to head on down.";
    }
}
