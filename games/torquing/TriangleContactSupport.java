/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TriangleContactSupport extends IntrusiveNode {
    static String[] field_k;
    static String field_j;
    static String[] field_m;
    static int field_l;

    public static void clearStaticReferences(int param0) {
        field_m = null;
        field_j = null;
        if (param0 < 66) {
          TriangleContactSupport.finishAccountDialog((byte) 106);
          field_k = null;
          return;
        }
        field_k = null;
    }

    final static void finishAccountDialog(byte param0) {
        int var1;
        int var2;
        var2 = Torquing.field_u;
        AccountFlowState.field_c = false;
        LevelRun.field_u = null;
        if (LocalizedTextFormatter.field_a) {
          IsaacCipher.field_m.showConnectionFailure(-20041);
          if (param0 <= -43) {
            return;
          }
          field_k = (String[]) null;
          return;
        }
        var1 = MeshDataBase.field_c;
        if (var1 > 0) {
          if (var1 != 1) {
            LevelRun.field_u = LocalizedTextFormatter.substituteIndexedPlaceholders(new String[]{Integer.toString(var1)}, 0, EmailAvailabilityRequest.field_h);
          } else {
            LevelRun.field_u = ArchiveRequest.field_q;
          }
          LevelRun.field_u = NetworkArchiveRequest.joinText(-115, new CharSequence[]{(CharSequence) ((Object) LevelRun.field_u), (CharSequence) ((Object) "<br>"), (CharSequence) ((Object) SpriteSheetDecoder.field_b)});
        }
        IsaacCipher.field_m.closeDialog(true);
        ValidatedTextField.showLoadingProgressDialog((byte) -34);
        if (param0 <= -43) {
          return;
        }
        field_k = (String[]) null;
        return;
    }

    final static double[] findClosestTriangleContact(int param0, int param1, int param2, int param3, int param4, int param5, byte param6, int param7, int param8, double[] param9, int param10) {
        double[] var11 = null;
        RuntimeException var11_ref = null;
        double[] var12 = null;
        double var13 = 0.0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        double[] var24 = null;
        double[] var25 = null;
        double[] var26 = null;
        double[] var27 = null;
        double[] var28 = null;
        double[] var29 = null;
        double[] var30 = null;
        double[] var31 = null;
        double[] stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var30 = new double[12];
          var27 = var30;
          var25 = var27;
          var31 = var25;
          var28 = var31;
          var11 = var28;
          var29 = new double[9];
          var26 = var29;
          var12 = var26;
          var12[0] = (double)(param0 - param10);
          var12[3] = (double)(-param10 + param5);
          var12[4] = (double)(-param1 + param7);
          var12[5] = (double)(-param3 + param4);
          var12[1] = (double)(param8 - param1);
          var12[2] = (double)(-param3 + param2);
          VectorMath3D.crossProductSecondByFirst(var29, 0, var29, 3, var30, 9);
          VectorMath3D.normalizeVector3(var30, 9);
          var12[2] = (double)(-param3) + param9[2];
          var12[1] = (double)(-param1) + param9[1];
          var12[0] = (double)(-param10) + param9[0];
          var13 = VectorMath3D.dotProduct3(var29, 0, var30, 9);
          var12[3] = -(var13 * var30[9]) + param9[0];
          var12[4] = -(var13 * var30[10]) + param9[1];
          var12[5] = param9[2] - var13 * var30[11];
          var15 = -param10 + param0;
          var16 = -param1 + param8;
          var17 = param2 - param3;
          var18 = param5 - param10;
          var19 = -param1 + param7;
          if (param6 >= -24) {
            var24 = (double[]) null;
            TriangleContactSupport.findClosestTriangleContact(71, -82, 59, 85, 8, 90, (byte) -64, -61, -48, (double[]) null, 62);
          }
          var20 = param4 - param3;
          var21 = -(var20 * var16) + var19 * var17;
          var22 = var15 * var20 - var18 * var17;
          var23 = -(var15 * var19) + var18 * var16;
          if (VectorMath3D.isPointInsideProjectedTriangle(param0, param8, param2, param10, param1, param3, param5, param7, param4, var21, var22, var23, var29[3], var29[4], var29[5])) {
            var11[2] = var29[5];
            var11[1] = var29[4];
            var11[0] = var29[3];
            var11[3] = Math.abs(var13);
            var11[8] = var31[11];
            var11[7] = var31[10];
            var11[6] = var31[9];
          } else {
            VectorMath3D.findClosestPointOnTriangleEdges(param9[0], param9[1], param9[2], (double)param0, (double)param8, (double)param2, (double)param10, (double)param1, (double)param3, (double)param5, (double)param7, (double)param4, var30);
            var25[8] = -var30[2] + param9[2];
            var25[6] = param9[0] - var30[0];
            var25[7] = param9[1] - var30[1];
            VectorMath3D.normalizeVector3(var30, 6);
          }
          stackIn_6_0 = var11;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var11_ref = decompiledCaughtException;
          stackIn_9_0 = var11_ref;
          stackIn_9_1 = new StringBuilder().append("qa.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',');
          if (param9 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param10).append(')').toString());
        }
    }

    private TriangleContactSupport() throws Throwable {
        throw new Error();
    }

    static {
        field_k = new String[]{"", "In order to keep your level progress:", "In order to keep your score:", "In order to keep your score and level progress:", "In order to keep your achievements:", "In order to keep your achievements and level progress:", "In order to keep your score and achievements:", "In order to keep your score, achievements, and level progress:"};
        field_m = new String[]{null, "Or click", "Or click", "Or click", "Or click", "Or click", "Or click", "Or click"};
        field_j = "New twists";
    }
}
