/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SeededGradientNoiseSampler extends NoisePlaneSampler {
    static String field_f;
    static SpriteData[] powerchuteSpriteData;
    static int field_c;
    private int[] field_d;

    final void sampleNoisePlane(int param0, float param1, int param2, float param3, int param4, int param5, float param6, float param7, int param8, float[] param9, int param10) {
        String stackIn_12_2 = null;
        int var41 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          int var12_int = (int)((float)param2 * param6 - 1.0f);
          var12_int = var12_int & 255;
          int var13 = (int)(param7 * (float)param10 - 1.0f);
          var13 = var13 & 255;
          int var14 = (int)(param3 * (float)param4 - 1.0f);
          var14 = var14 & 255;
          float var15 = (float)param0 * param3;
          int var16 = (int)var15;
          int var17 = 1 + var16;
          float var18 = var15 - (float)var16;
          float var19 = -var18 + 1.0f;
          var16 = var16 & var14;
          var17 = var17 & var14;
          float var20 = LoginPanel.quinticSmoothstep(var18, -59);
          int var21 = this.field_d[var16];
          int var22 = this.field_d[var17];
          int var23 = 0;
          if (param5 > 0) {
            float[] var42 = (float[]) null;
            this.sampleNoisePlane(68, -0.00900564156472683f, -53, -0.8669494390487671f, -60, 124, -0.45034173130989075f, -0.870319664478302f, 33, (float[]) null, -26);
          }
          while (param10 > var23) {
            float var24 = param7 * (float)var23;
            int var25 = (int)var24;
            int var26 = var25 + 1;
            float var27 = var24 - (float)var25;
            float var28 = -var27 + 1.0f;
            var26 = var26 & var13;
            var25 = var25 & var13;
            float var29 = LoginPanel.quinticSmoothstep(var27, -87);
            int var30 = this.field_d[var21 + var25];
            int var31 = this.field_d[var21 + var26];
            int var32 = this.field_d[var22 + var25];
            int var33 = this.field_d[var22 + var26];
            for (int var34 = 0; param2 > var34; var34++) {
              float var35 = param6 * (float)var34;
              int var36 = (int)var35;
              int var37 = var36 + 1;
              float var38 = var35 - (float)var36;
              float var39 = -var38 + 1.0f;
              var37 = var37 & var12_int;
              float var40 = LoginPanel.quinticSmoothstep(var38, -81);
              var36 = var36 & var12_int;
              int incrementValue$1 = param8;
              param8++;
              param9[incrementValue$1] = LevelRingSpriteDataState.interpolateNoiseSample(var20, 26921, LevelRingSpriteDataState.interpolateNoiseSample(var29, 26921, LevelRingSpriteDataState.interpolateNoiseSample(var40, 26921, ViewportSizingController.computeGradientDotProduct(var38, var18, -87, var27, CanvasListenerRegistration.bitwiseAnd(7, this.field_d[var37 + var33])), ViewportSizingController.computeGradientDotProduct(var39, var18, -98, var27, CanvasListenerRegistration.bitwiseAnd(7, this.field_d[var36 + var33]))), LevelRingSpriteDataState.interpolateNoiseSample(var40, 26921, ViewportSizingController.computeGradientDotProduct(var38, var18, -116, var28, CanvasListenerRegistration.bitwiseAnd(7, this.field_d[var32 + var37])), ViewportSizingController.computeGradientDotProduct(var39, var18, -115, var28, CanvasListenerRegistration.bitwiseAnd(this.field_d[var32 + var36], 7)))), LevelRingSpriteDataState.interpolateNoiseSample(var29, 26921, LevelRingSpriteDataState.interpolateNoiseSample(var40, 26921, ViewportSizingController.computeGradientDotProduct(var38, var19, -47, var27, CanvasListenerRegistration.bitwiseAnd(this.field_d[var31 + var37], 7)), ViewportSizingController.computeGradientDotProduct(var39, var19, -111, var27, CanvasListenerRegistration.bitwiseAnd(7, this.field_d[var31 + var36]))), LevelRingSpriteDataState.interpolateNoiseSample(var40, 26921, ViewportSizingController.computeGradientDotProduct(var38, var19, -85, var28, CanvasListenerRegistration.bitwiseAnd(this.field_d[var37 + var30], 7)), ViewportSizingController.computeGradientDotProduct(var39, var19, -35, var28, CanvasListenerRegistration.bitwiseAnd(this.field_d[var30 + var36], 7))))) * param1;
            }
            var23++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var12 = decompiledCaughtException;
          RuntimeException stackIn_11_0 = var12;
          StringBuilder stackIn_11_1 = new StringBuilder().append("ol.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',');
          if (param9 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param10).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        powerchuteSpriteData = null;
        if (param0 < 88) {
          return;
        }
        field_f = null;
    }

    final static boolean containsTextOrReverse(String param0, int param1, String param2) {
        String stackIn_19_2 = null;
        String stackIn_22_2 = null;
        try {
          if (param1 > -123) {
            return true;
          }
          String var3 = IntrusiveNodeHashTable.reverseText(param0, 0);
          if (param2.indexOf(param0) == -1 &&
            -1 == param2.indexOf(var3)) {
            boolean stackIn_15_0 = (param2.startsWith(param0)) || (param2.startsWith(var3)) || (param2.endsWith(param0)) || (param2.endsWith(var3));
            return stackIn_15_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3_ref = decompiledCaughtException;
          RuntimeException stackIn_18_0 = var3_ref;
          StringBuilder stackIn_18_1 = new StringBuilder().append("ol.D(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          StringBuilder stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    SeededGradientNoiseSampler(int param0) {
        this.field_d = new int[512];
        Random var2 = new Random((long)param0);
        for (int var3 = 0; var3 < 256; var3++) {
          this.field_d[var3 + 256] = var3;
          this.field_d[var3] = var3;
        }
        int var6 = 0;
        int var3Lifetime1 = var6;
        while (var6 < 256) {
          int var4 = var2.nextInt() & 255;
          int var5 = this.field_d[var4];
          int dupTemp$0 = this.field_d[var6];
          this.field_d[var4 + 256] = dupTemp$0;
          this.field_d[var4] = dupTemp$0;
          this.field_d[256 + var6] = var5;
          this.field_d[var6] = var5;
          var6++;
        }
    }

    static {
        field_f = "Type your email address again to make sure it's correct";
    }
}
