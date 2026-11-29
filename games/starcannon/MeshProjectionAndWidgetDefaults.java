/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MeshProjectionAndWidgetDefaults {
    static int[] field_b;
    static WeaponInstructionsAndLoginMethod field_a;
    static int field_c;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        if (param0 != 8192) {
          MeshProjectionAndWidgetDefaults.clearStaticReferences(-57);
          field_b = null;
          field_a = null;
          return;
        }
        field_b = null;
        field_a = null;
    }

    static {
        field_z = "cd.A(";
        field_b = new int[8192];
        field_a = new WeaponInstructionsAndLoginMethod();
    }
}
