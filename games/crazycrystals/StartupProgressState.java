/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupProgressState {
    static double[] field_c;
    static SpatialSoundEffect field_e;
    static String field_a;
    static ProgressDialog field_b;
    static int field_d;

    final static void setStartupLoadingStatus(float param0, String param1, boolean param2) {
        try {
          AnimatedScoreTallyPhase.field_i = param1;
          WallTile.field_p = param0;
          if (param2) {
            field_d = 90;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "td.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        field_c = null;
        if (param0 != 0) {
          field_c = (double[]) null;
          field_e = null;
          return;
        }
        field_e = null;
    }

    static {
        field_a = "Account created successfully!";
        field_d = 0;
    }
}
