/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterStateStack {
    static String field_f;
    static int field_d;
    static String field_c;
    static String field_a;
    static int field_b;
    static long field_e;

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_a = null;
        if (param0 != -13268) {
          RasterStateStack.clearStaticReferences(34);
          field_f = null;
          return;
        }
        field_f = null;
    }

    final static void pushRasterState(boolean param0) {
        RasterStateSnapshot var1 = null;
        if (param0) {
          var1 = (RasterStateSnapshot) (GuestPlayConfirmationForm.field_B.removeLast((byte) 123));
          if (var1 == null) {
            var1 = new RasterStateSnapshot();
          }
          var1.captureRasterState(SoftwareRasterizer.field_b, -94, SoftwareRasterizer.field_k, SoftwareRasterizer.field_f, SoftwareRasterizer.field_g, SoftwareRasterizer.field_e, SoftwareRasterizer.field_i, SoftwareRasterizer.field_d);
          IsaacRandom.field_g.addLast(1, var1);
          return;
        }
    }

    static {
        field_f = "Try again";
        field_d = -1;
        field_c = "Quit";
        field_a = "Arrow";
    }
}
