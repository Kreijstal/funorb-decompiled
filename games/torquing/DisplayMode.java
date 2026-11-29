/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayMode {
    int field_b;
    int field_d;
    int field_e;
    static int field_a;
    int field_c;
    private static String field_z;

    final static boolean shouldShowStartupLoadingView(int param0) {
        if (param0 != -1) {
          field_a = -56;
          if (20 > HashNoiseTextureOperation.field_x) {
            return true;
          }
          if (!ResourceArchive.isClientStartupReady(true)) {
            return true;
          }
          if (MeshDataBase.field_c <= 0) {
            return false;
          }
          if (!ShapeRasterTextureOperation.isSessionStartupGateOpen((byte) 52)) {
            return true;
          }
          return false;
        }
        if (20 > HashNoiseTextureOperation.field_x) {
          return true;
        }
        if (!ResourceArchive.isClientStartupReady(true)) {
          return true;
        }
        if (MeshDataBase.field_c <= 0) {
          return false;
        }
        if (!ShapeRasterTextureOperation.isSessionStartupGateOpen((byte) 52)) {
          return true;
        }
        return false;
    }

    static {
        field_z = "sf.A(";
    }
}
