/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelPhysicsIntegrator {
    static String field_c;
    static int[] field_b;
    static int field_a;

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        if (param0 > -45) {
          LevelPhysicsIntegrator.clearStaticReferences((byte) 46);
          field_b = null;
          return;
        }
        field_b = null;
    }

    final static double[] integrateRollingPose(double param0, double[] param1, boolean param2, int param3, boolean param4, boolean param5, double param6, double param7, Level param8, double[] param9, double[] param10) {
        int var17 = 0;
        double[] stackIn_3_0 = null;
        double[] stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        int[] var14 = null;
        RuntimeException var14_ref = null;
        int[] var15 = null;
        double[] var16 = null;
        int var18 = 0;
        int[] var19 = null;
        double[] var20 = null;
        double[] var21 = null;
        var18 = Torquing.field_u;
        try {
          var19 = new int[]{6, 3, 3, 6};
          var14 = var19;
          var15 = new int[]{2, 2, 1, 1};
          ArrayBlockSupport.copyDoubleArrayRange(param9, 0, RangeRemapTextureOperation.field_z, 0, param9.length);
          if (param3 != -6076) {
            stackIn_3_0 = (double[]) null;
            return stackIn_3_0;
          }
          var21 = new double[13];
          var20 = var21;
          var16 = var20;
          ArrayBlockSupport.copyDoubleArrayRange(param9, 0, var16, 0, param9.length);
          DiagonalTileMaskTextureOperation.setContactIntegrationMode(0);
          for (var17 = 0; 4 > var17; var17++) {
            TextLineMetrics.refreshLevelCollisionContacts(param7, 72, param6, RangeRemapTextureOperation.field_z, param8);
            UiWidget.computeRollingPoseDerivative(param4, param10, -128, param6, param1, param0, param5, RangeRemapTextureOperation.field_z, AccountNameNormalizer.field_b, param2);
            if (1 != ShapeRasterState.field_d &&
              ShapeRasterState.field_d != 3) {
              VectorMath3D.accumulateScaledVector(param0 / (double)var19[var17], AccountNameNormalizer.field_b, var21);
              VectorMath3D.addScaledVector(param9, param0 / (double)var15[var17], AccountNameNormalizer.field_b, RangeRemapTextureOperation.field_z);
              IsaacPacketBuffer.clampAngularSpeed(param3 ^ -6073, RangeRemapTextureOperation.field_z);
              continue;
            }
            VectorMath3D.addScaledVector(RangeRemapTextureOperation.field_z, param0, AccountNameNormalizer.field_b, var21);
            break;
          }
          DraggableWidgetContainer.updateMotionLoopingSound((byte) -56, param2, param9, param7);
          IsaacPacketBuffer.clampAngularSpeed(3, var21);
          stackIn_12_0 = var16;
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var14_ref = decompiledCaughtException;
          stackIn_15_0 = var14_ref;
          stackIn_15_1 = new StringBuilder().append("hl.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',');
          if (param9 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',');
          if (param10 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    static {
        field_b = new int[8192];
        field_c = "<col=2>Note:</col> for the gyro key to work, you must have collected a gyroscope, as described below.";
    }
}
