/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveTimeoutAndEffectSupport {
    static long field_a;
    static String field_b;

    public static void clearStaticReferences(int param0) {
        if (param0 != -20562) {
          ArchiveTimeoutAndEffectSupport.clearStaticReferences(-20);
          field_b = null;
          return;
        }
        field_b = null;
    }

    final static void setEffectExtent(ExplosionEffect param0, int param1) {
        try {
          param0.field_M.field_w = (double)param1;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "fl.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_b = "Return to Main Menu";
    }
}
