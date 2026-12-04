/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SharedPanelAndClientSettingsResources {
    static UiPanel field_d;
    static byte[] field_a;
    static BirthDateValidationStatus field_c;
    static UiPanel field_b;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_b = null;
        field_c = null;
        if (param0 != 16363) {
          SharedPanelAndClientSettingsResources.clearStaticReferences(7);
          field_d = null;
          return;
        }
        field_d = null;
    }

    static {
        field_z = "dj.A(";
        field_c = new BirthDateValidationStatus();
    }
}
