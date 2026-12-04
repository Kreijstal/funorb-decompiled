/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CreaturePoseInterpolator {
    WrappedAngleInterpolator[][] field_b;
    static String field_e;
    private CreaturePartKeyframe[] field_c;
    CubicBezierCurve[][] field_d;
    CubicBezierCurve[][] field_f;
    static String field_a;

    private final void buildAngleInterpolators(int param0) {
        int var2 = 0;
        int var3 = 0;
        CreaturePartKeyframe var4 = null;
        CreaturePartKeyframe var5 = null;
        int var6 = BachelorFridge.field_y;
        if (param0 != -12) {
          CreaturePoseInterpolator.releaseStatics(false);
        }
        for (var2 = 0; var2 < 11; var2++) {
          for (var3 = 0; var3 < -1 + this.field_c.length; var3++) {
            var4 = this.field_c[var3];
            var5 = this.field_c[1 + var3];
            this.field_b[var2][var3] = new WrappedAngleInterpolator(var4.field_b[var2].field_j, var5.field_b[var2].field_j, -var4.field_a + var5.field_a);
          }
        }
    }

    private final void buildPartSizeCurves(boolean param0) {
        int var3 = 0;
        CreaturePartKeyframe var4 = null;
        CreaturePartKeyframe var5 = null;
        CurvePoint var6 = null;
        CurvePoint var7 = null;
        int var8 = 0;
        int var9 = 0;
        CurvePoint var10 = null;
        CurvePoint var11 = null;
        int var12 = BachelorFridge.field_y;
        int var2 = 0;
        if (!param0) {
          CreaturePoseInterpolator.releaseStatics(false);
        }
        while (11 > var2) {
          for (var3 = 0; -1 + this.field_c.length > var3; var3++) {
            var4 = this.field_c[var3];
            var5 = this.field_c[var3 + 1];
            var6 = new CurvePoint(var4.field_b[var2].field_d, var4.field_b[var2].field_e);
            var7 = new CurvePoint(var5.field_b[var2].field_d, var5.field_b[var2].field_e);
            var8 = -var6.field_c + var7.field_c >> 2;
            var9 = -var6.field_a + var7.field_a >> 2;
            var10 = new CurvePoint(var6.field_c + var8, var9 + var6.field_a);
            var11 = new CurvePoint(-var8 + var7.field_c, var7.field_a - var9);
            this.field_d[var2][var3] = new CubicBezierCurve(var6, var10, var11, var7, 0);
          }
          var2++;
        }
    }

    public static void releaseStatics(boolean param0) {
        field_e = null;
        field_a = null;
        if (!param0) {
          field_e = (String) null;
        }
    }

    private final void buildPartPositionCurves(int param0) {
        int var2 = 0;
        int var3 = 0;
        CreaturePartKeyframe var4 = null;
        CreaturePartKeyframe var5 = null;
        CurvePoint var6 = null;
        CurvePoint var7 = null;
        int var8 = 0;
        int var9 = 0;
        CurvePoint var10 = null;
        CurvePoint var11 = null;
        int var12 = BachelorFridge.field_y;
        if (param0 <= 94) {
          this.field_d = (CubicBezierCurve[][]) null;
        }
        for (var2 = 0; 11 > var2; var2++) {
          for (var3 = 0; var3 < -1 + this.field_c.length; var3++) {
            var4 = this.field_c[var3];
            var5 = this.field_c[var3 + 1];
            var6 = new CurvePoint(var4.field_b[var2].field_h, var4.field_b[var2].field_l);
            var7 = new CurvePoint(var5.field_b[var2].field_h, var5.field_b[var2].field_l);
            var8 = -var6.field_c + var7.field_c >> 2;
            var9 = -var6.field_a + var7.field_a >> 2;
            var10 = new CurvePoint(var6.field_c + var8, var6.field_a + var9);
            var11 = new CurvePoint(-var8 + var7.field_c, var7.field_a - var9);
            this.field_f[var2][var3] = new CubicBezierCurve(var6, var10, var11, var7, 0);
          }
        }
    }

    CreaturePoseInterpolator(CreaturePartKeyframe[] param0) {
        try {
          this.field_c = param0;
          this.field_f = new CubicBezierCurve[11][this.field_c.length - 1];
          this.field_d = new CubicBezierCurve[11][-1 + this.field_c.length];
          this.field_b = new WrappedAngleInterpolator[11][this.field_c.length - 1];
          this.buildPartPositionCurves(123);
          this.buildPartSizeCurves(true);
          this.buildAngleInterpolators(-12);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "su.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = "Name is available";
        field_e = "Click the walk action to activate it.";
    }
}
