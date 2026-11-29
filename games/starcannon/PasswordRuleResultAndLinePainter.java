/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PasswordRuleResultAndLinePainter {
    static String field_a;
    static boolean field_b;
    static FullscreenAndMenuSpriteState field_c;

    final static void drawGradientFieldBorder(int param0, int param1, int param2, boolean param3, int param4) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        var10 = StarCannon.field_A;
        try {
          SoftwareRasterizer.drawHorizontalLine(param0, param4, param1 + 1, 10000536);
          SoftwareRasterizer.drawHorizontalLine(param0, param2 + param4, 1 + param1, 12105912);
          var5_int = 1;
          if (SoftwareRasterizer.field_e > var5_int + param4) {
            var5_int = -param4 + SoftwareRasterizer.field_e;
          }
          var6 = param2;
          if (SoftwareRasterizer.field_i < var6 + param4) {
            var6 = -param4 + SoftwareRasterizer.field_i;
          }
          if (!param3) {
            field_b = true;
          }
          for (var7 = var5_int; var7 < var6; var7++) {
            var8 = 152 + 48 * var7 / param2;
            var9 = var8 << 16 | var8 << 8 | var8;
            SoftwareRasterizer.field_a[param0 + SoftwareRasterizer.field_j * (param4 + var7)] = var9;
            SoftwareRasterizer.field_a[param0 + SoftwareRasterizer.field_j * (param4 + var7) + param1] = var9;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var5), "sk.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void clearValidationClassReferences(boolean param0) {
        field_a = null;
        field_c = null;
        if (param0) {
          PasswordRuleResultAndLinePainter.drawGradientFieldBorder(89, -5, -15, false, 94);
        }
    }

    static {
        field_a = "Passwords must be between 5 and 20 letters and numbers";
        field_c = new FullscreenAndMenuSpriteState();
    }
}
