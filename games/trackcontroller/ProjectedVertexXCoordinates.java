/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ProjectedVertexXCoordinates {
    static byte[] field_a;
    static int[] field_b;
    private static String field_z;

    public static void clearStaticReferences(boolean param0) {
        field_a = null;
        if (!param0) {
          ProjectedVertexXCoordinates.clearStaticReferences(true);
          field_b = null;
          return;
        }
        field_b = null;
    }

    static {
        field_z = "qa.A(";
        field_b = new int[8192];
    }
}
