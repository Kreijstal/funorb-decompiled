/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class VectorMath3D {
    private static RotationQuaternion field_a;

    final static int dotProduct3(int[] param0, int param1, int[] param2, int param3) {
        return param0[param1] * param2[param3] + param0[param1 + 1] * param2[param3 + 1] + param0[param1 + 2] * param2[param3 + 2];
    }

    final static double dotProduct3(double[] param0, int param1, double[] param2, int param3) {
        return param0[param1] * param2[param3] + param0[param1 + 1] * param2[param3 + 1] + param0[param1 + 2] * param2[param3 + 2];
    }

    private final static double distanceBetweenPoints(double[] param0, int param1, double param2, double param3, double param4) {
        return VectorMath3D.distanceBetweenPoints(param0[param1], param0[param1 + 1], param0[param1 + 2], param2, param3, param4);
    }

    final static void addScaledVector(double[] param0, double param1, double[] param2, double[] param3) {
        int var5 = 0;
        for (var5 = 0; var5 < param3.length; var5++) {
          param3[var5] = param0[var5] + param1 * param2[var5];
        }
    }

    final static void crossProductSecondByFirst(int[] param0, int param1, int[] param2, int param3, int[] param4, int param5) {
        param4[param5] = param0[param1 + 2] * param2[param3 + 1] - param0[param1 + 1] * param2[param3 + 2];
        param4[param5 + 1] = param0[param1] * param2[param3 + 2] - param0[param1 + 2] * param2[param3];
        param4[param5 + 2] = param0[param1 + 1] * param2[param3] - param0[param1] * param2[param3 + 1];
    }

    final static boolean isPointInsideProjectedTriangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, double param12, double param13, double param14) {
        int stackIn_7_0 = 0;
        boolean stackIn_19_0 = false;
        int var18;
        int var19;
        int var20;
        int var21;
        int var22;
        int var23;
        int var24;
        int var25;
        int var26;
        double var27;
        double var29;
        double var31;
        double var33;
        var18 = Math.abs(param9);
        var19 = Math.abs(param10);
        var20 = Math.abs(param11);
        if (var18 <= var19) {
          stackIn_7_0 = (var19 <= var20) ? 2 : 1;
        } else {
          stackIn_7_0 = (var18 <= var20) ? 2 : 0;
        }
        var21 = stackIn_7_0;
        if (var21 != 0) {
          if (var21 != 1) {
            if (var21 != 2) {
              var25 = 1;
              var24 = 1;
              var23 = 1;
              var22 = 1;
              var26 = 1;
              var29 = 1.0;
              var27 = 1.0;
            } else {
              var22 = param0 - param3;
              var23 = param6 - param3;
              var27 = param12 - (double)param3;
              var24 = param1 - param4;
              var25 = param7 - param4;
              var29 = param13 - (double)param4;
              var26 = param11;
            }
          } else {
            var22 = param2 - param5;
            var23 = param8 - param5;
            var27 = param14 - (double)param5;
            var24 = param0 - param3;
            var25 = param6 - param3;
            var29 = param12 - (double)param3;
            var26 = param10;
          }
        } else {
          var22 = param1 - param4;
          var23 = param7 - param4;
          var27 = param13 - (double)param4;
          var24 = param2 - param5;
          var25 = param8 - param5;
          var29 = param14 - (double)param5;
          var26 = param9;
        }
        var31 = (var29 * (double)var23 - var27 * (double)var25) / (double)var26;
        var33 = (var27 * (double)var24 - var29 * (double)var22) / (double)var26;
        stackIn_19_0 = (var31 >= 0.0) && (var33 >= 0.0) && (var31 + var33 <= 1.0);
        return stackIn_19_0;
    }

    final static void findClosestPointOnTriangleEdges(double param0, double param1, double param2, double param3, double param4, double param5, double param6, double param7, double param8, double param9, double param10, double param11, double[] param12) {
        double var25;
        double var27;
        double var29;
        double var31;
        double var33;
        double var35;
        double var37;
        double var39;
        double var41;
        param12[0] = param9 - param6;
        param12[1] = param10 - param7;
        param12[2] = param11 - param8;
        param12[3] = param0 - param6;
        param12[4] = param1 - param7;
        param12[5] = param2 - param8;
        var25 = VectorMath3D.dotProduct3(param12, 0, param12, 3) / VectorMath3D.dotProduct3(param12, 0, param12, 0);
        var25 = Math.max(Math.min(var25, 1.0), 0.0);
        var27 = 1.0 - var25;
        param12[0] = param3 - param6;
        param12[1] = param4 - param7;
        param12[2] = param5 - param8;
        var29 = VectorMath3D.dotProduct3(param12, 0, param12, 3) / VectorMath3D.dotProduct3(param12, 0, param12, 0);
        var29 = Math.max(Math.min(var29, 1.0), 0.0);
        var31 = 1.0 - var29;
        param12[0] = param9 - param3;
        param12[1] = param10 - param4;
        param12[2] = param11 - param5;
        param12[3] = param0 - param3;
        param12[4] = param1 - param4;
        param12[5] = param2 - param5;
        var33 = VectorMath3D.dotProduct3(param12, 0, param12, 3) / VectorMath3D.dotProduct3(param12, 0, param12, 0);
        var33 = Math.max(Math.min(var33, 1.0), 0.0);
        var35 = 1.0 - var33;
        param12[0] = var27 * param6 + var25 * param9;
        param12[1] = var27 * param7 + var25 * param10;
        param12[2] = var27 * param8 + var25 * param11;
        param12[3] = var31 * param6 + var29 * param3;
        param12[4] = var31 * param7 + var29 * param4;
        param12[5] = var31 * param8 + var29 * param5;
        param12[6] = var35 * param3 + var33 * param9;
        param12[7] = var35 * param4 + var33 * param10;
        param12[8] = var35 * param5 + var33 * param11;
        var37 = VectorMath3D.distanceBetweenPoints(param12, 0, param0, param1, param2);
        var39 = VectorMath3D.distanceBetweenPoints(param12, 3, param0, param1, param2);
        var41 = VectorMath3D.distanceBetweenPoints(param12, 6, param0, param1, param2);
        if (!(var37 < var39)) {
          if (var39 < var41) {
            param12[0] = param12[3];
            param12[1] = param12[4];
            param12[2] = param12[5];
            param12[3] = var39;
            return;
          }
        } else {
          if (var37 < var41) {
            param12[3] = var37;
            return;
          }
        }
        param12[0] = param12[6];
        param12[1] = param12[7];
        param12[2] = param12[8];
        param12[3] = var41;
    }

    final static double distanceBetweenPoints(double[] param0, int param1, double[] param2, int param3) {
        return VectorMath3D.distanceBetweenPoints(param0[param1], param0[param1 + 1], param0[param1 + 2], param2[param3], param2[param3 + 1], param2[param3 + 2]);
    }

    final static int[] buildFixedPointRotation(int[] param0, int[] param1) {
        return VectorMath3D.buildFixedPointRotation(param0, param1[0], param1[1], param1[2]);
    }

    final static void normalizeVector3(double[] param0, int param1) {
        double var2 = param0[param1];
        double var4 = param0[param1 + 1];
        double var6 = param0[param1 + 2];
        double var8 = var2 * var2 + var4 * var4 + var6 * var6;
        if (Math.abs(var8 - 1.0) < 1e-16) {
          return;
        }
        var8 = Math.sqrt(var8);
        param0[param1] = var2 / var8;
        param0[param1 + 1] = var4 / var8;
        param0[param1 + 2] = var6 / var8;
    }

    private final static int[] buildFixedPointRotation(int[] param0, int param1, int param2, int param3) {
        if (param0 == null) {
          param0 = new int[12];
        }
        param1 = HashNoiseTextureOperation.positiveModulo(2048, param1, -25034);
        param2 = HashNoiseTextureOperation.positiveModulo(2048, param2, -25034);
        param3 = HashNoiseTextureOperation.positiveModulo(2048, param3, -25034);
        int var4 = TriangleRasterizer.field_l[param1];
        int var5 = TriangleRasterizer.field_o[param1];
        int var6 = TriangleRasterizer.field_l[param2];
        int var7 = TriangleRasterizer.field_o[param2];
        int var8 = TriangleRasterizer.field_l[param3];
        int var9 = TriangleRasterizer.field_o[param3];
        VectorMath3D.rotateFixedPointVector(param0, 3, 65536, 0, 0, param1, param2, param3, var4, var5, var6, var7, var8, var9);
        VectorMath3D.rotateFixedPointVector(param0, 6, 0, 65536, 0, param1, param2, param3, var4, var5, var6, var7, var8, var9);
        VectorMath3D.rotateFixedPointVector(param0, 9, 0, 0, 65536, param1, param2, param3, var4, var5, var6, var7, var8, var9);
        return param0;
    }

    private final static double distanceBetweenPoints(double param0, double param1, double param2, double param3, double param4, double param5) {
        double var12 = param0 - param3;
        double var14 = param1 - param4;
        double var16 = param2 - param5;
        return Math.sqrt(var12 * var12 + var14 * var14 + var16 * var16);
    }

    public static void clearStaticReferences() {
        field_a = null;
    }

    final static void accumulateScaledVector(double param0, double[] param1, double[] param2) {
        int var4 = 0;
        for (var4 = 0; var4 < param2.length; var4++) {
          param2[var4] = param2[var4] + param0 * param1[var4];
        }
    }

    private final static void rotateFixedPointVector(int[] param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, int param12, int param13) {
        int var14 = 0;
        int var14Lifetime1;
        int var14Lifetime2;
        param2 = param2 / 2;
        param3 = param3 / 2;
        param4 = param4 / 2;
        if (param7 != 0) {
          var14 = param3 * param12 + param2 * param13 >> 16;
          param3 = param3 * param13 - param2 * param12 >> 16;
          param2 = var14;
        }
        if (param5 != 0) {
          var14Lifetime1 = param3 * param9 - param4 * param8 >> 16;
          param4 = param3 * param8 + param4 * param9 >> 16;
          param3 = var14Lifetime1;
        }
        if (param6 != 0) {
          var14Lifetime2 = param4 * param10 + param2 * param11 >> 16;
          param4 = param4 * param11 - param2 * param10 >> 16;
          param2 = var14Lifetime2;
        }
        param2 = param2 * 2;
        param3 = param3 * 2;
        param4 = param4 * 2;
        param0[param1 + 0] = param2;
        param0[param1 + 1] = param3;
        param0[param1 + 2] = param4;
    }

    final static void computeQuaternionRate(double[] param0, int param1, double[] param2, int param3, double[] param4, int param5, double param6) {
        double[] var10_ref_double__ = null;
        int var11 = 0;
        double[] var16 = null;
        int var13_int = 0;
        double[] var14 = null;
        int var15 = 0;
        double var8 = VectorMath3D.dotProduct3(param2, param3, param2, param3);
        if (var8 < 1e-16) {
          var10_ref_double__ = param4;
          var11 = param5;
          var16 = param4;
          double[] var12 = var16;
          var13_int = param5 + 1;
          var14 = param4;
          var15 = param5 + 2;
          param4[param5 + 3] = 0.0;
          var14[var15] = 0.0;
          var16[var13_int] = 0.0;
          var10_ref_double__[var11] = 0.0;
          return;
        }
        double var10 = Math.sqrt(var8);
        field_a.setFromAxisAngle(param2[param3] / var10, param2[param3 + 1] / var10, param2[param3 + 2] / var10, (byte) 76, -var10 * param6);
        RotationQuaternion var17 = MaskBlendTextureOperation.field_u;
        RotationQuaternion var18 = var17;
        var17.field_a = param0[param1];
        var17.field_d = param0[param1 + 1];
        var17.field_b = param0[param1 + 2];
        var17.field_e = param0[param1 + 3];
        var18.multiplyAndNormalize(field_a, 65536);
        double var13 = 1.0 / param6;
        param4[param5] = (var17.field_a - param0[param1]) * var13;
        param4[param5 + 1] = (var17.field_d - param0[param1 + 1]) * var13;
        param4[param5 + 2] = (var17.field_b - param0[param1 + 2]) * var13;
        param4[param5 + 3] = (var17.field_e - param0[param1 + 3]) * var13;
    }

    final static void crossProductSecondByFirst(double[] param0, int param1, double[] param2, int param3, double[] param4, int param5) {
        param4[param5] = param0[param1 + 2] * param2[param3 + 1] - param0[param1 + 1] * param2[param3 + 2];
        param4[param5 + 1] = param0[param1] * param2[param3 + 2] - param0[param1 + 2] * param2[param3];
        param4[param5 + 2] = param0[param1 + 1] * param2[param3] - param0[param1] * param2[param3 + 1];
    }

    static {
        field_a = new RotationQuaternion();
    }
}
