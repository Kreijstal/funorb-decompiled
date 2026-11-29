/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Quaternion {
    static boolean field_b;
    private double field_c;
    private double field_f;
    static String field_a;
    private double field_d;
    static boolean field_i;
    static PcmSample field_g;
    static RawPcmStream field_j;
    static int field_h;
    private double field_k;
    static GameMenuDialog field_e;

    final static void drawHalfBlendTriangle(int param0, int param1, int param2, byte param3, int param4, int param5, int param6, int param7) {
        int var9 = Confined.field_J ? 1 : 0;
        if (param3 > -75) {
          return;
        }
        if (param7 <= param2) {
          if (param4 > param2) {
            ShockwaveBlast.rasterizeHalfBlendTriangle(param4, param6, param2, param7, param5, SoftwareRasterizer.field_h, param0, param1, (byte) 112);
            return;
          }
          if (param4 <= param7) {
            ShockwaveBlast.rasterizeHalfBlendTriangle(param2, param6, param7, param4, param0, SoftwareRasterizer.field_h, param1, param5, (byte) 112);
            return;
          }
          ShockwaveBlast.rasterizeHalfBlendTriangle(param2, param6, param4, param7, param5, SoftwareRasterizer.field_h, param1, param0, (byte) 112);
          return;
        }
        if (param7 < param4) {
          ShockwaveBlast.rasterizeHalfBlendTriangle(param4, param6, param7, param2, param1, SoftwareRasterizer.field_h, param0, param5, (byte) 112);
          return;
        }
        if (param2 >= param4) {
          ShockwaveBlast.rasterizeHalfBlendTriangle(param7, param6, param2, param4, param0, SoftwareRasterizer.field_h, param5, param1, (byte) 112);
          return;
        }
        ShockwaveBlast.rasterizeHalfBlendTriangle(param7, param6, param4, param2, param1, SoftwareRasterizer.field_h, param5, param0, (byte) 112);
    }

    final void scaleRotationAngle(double param0, byte param1) {
        double var6 = 0.0;
        double var8 = 0.0;
        double var10 = 0.0;
        double var12 = 0.0;
        double var4 = Math.sqrt(this.field_f * this.field_f + this.field_c * this.field_c + this.field_d * this.field_d);
        double var6Lifetime1;
        double var8Lifetime1;
        double var10Lifetime1;
        double var12Lifetime1;
        if (var4 <= 0.0001) {
          return;
        }
        if (param1 == -65) {
          var6 = Math.atan2(var4, this.field_k);
          var8 = this.field_f / var4;
          var10 = this.field_c / var4;
          var6 = var6 * param0;
          var12 = this.field_d / var4;
          this.field_k = Math.cos(var6);
          var4 = Math.sin(var6);
          this.field_c = var4 * var10;
          this.field_f = var4 * var8;
          this.field_d = var4 * var12;
          return;
        }
        this.field_k = -1.916192409169927;
        var6Lifetime1 = Math.atan2(var4, this.field_k);
        var8Lifetime1 = this.field_f / var4;
        var10Lifetime1 = this.field_c / var4;
        var6Lifetime1 = var6Lifetime1 * param0;
        var12Lifetime1 = this.field_d / var4;
        this.field_k = Math.cos(var6Lifetime1);
        var4 = Math.sin(var6Lifetime1);
        this.field_c = var4 * var10Lifetime1;
        this.field_f = var4 * var8Lifetime1;
        this.field_d = var4 * var12Lifetime1;
    }

    public static void clearRotationSupportStatics(int param0) {
        field_j = null;
        field_g = null;
        field_a = null;
        field_e = null;
        if (param0 != -12961) {
          Quaternion.drawHalfBlendTriangle(69, -21, 50, (byte) -48, 34, -124, -53, 1);
        }
    }

    final void interpolateRotation(byte param0, Quaternion param1, double param2) {
        double var5_double = 0.0;
        RuntimeException var5 = null;
        double var7 = 0.0;
        double var9 = 0.0;
        double var11 = 0.0;
        double var13 = 0.0;
        int var15 = 0;
        Quaternion var16 = null;
        double stackIn_6_0 = 0.0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        double var9Lifetime1;
        var15 = Confined.field_J ? 1 : 0;
        try {
          var5_double = this.field_d * param1.field_d + (param1.field_k * this.field_k + param1.field_f * this.field_f + this.field_c * param1.field_c);
          if (1.0 <= var5_double) {
            stackIn_6_0 = 0.0;
          } else {
            if (!(-1.0 >= var5_double)) {
              stackIn_6_0 = Math.acos(var5_double);
            } else {
              stackIn_6_0 = 3.141592653589793;
            }
          }
          var7 = stackIn_6_0;
          if (!(var7 < 0.0001) &&
            !(var7 > 3.141492653589793)) {
            var9 = Math.sin(var7);
            var11 = Math.sin(var7 * (1.0 - param2)) / var9;
            var13 = Math.sin(var7 * param2) / var9;
            this.field_d = this.field_d * var11 + param1.field_d * var13;
            this.field_f = param1.field_f * var13 + var11 * this.field_f;
            this.field_c = param1.field_c * var13 + var11 * this.field_c;
            this.field_k = this.field_k * var11 + param1.field_k * var13;
          } else {
            this.field_d = this.field_d + (param1.field_d - this.field_d) * param2;
            this.field_k = this.field_k + param2 * (-this.field_k + param1.field_k);
            this.field_f = this.field_f + param2 * (param1.field_f - this.field_f);
            this.field_c = this.field_c + (param1.field_c - this.field_c) * param2;
          }
          if (param0 != 116) {
            var16 = (Quaternion) null;
            this.multiplyRotation(87, (Quaternion) null);
          }
          var9Lifetime1 = this.field_d * this.field_d + (this.field_c * this.field_c + (this.field_f * this.field_f + this.field_k * this.field_k));
          if (1e-7 > var9Lifetime1) {
            this.field_k = 1.0;
            this.field_c = 0.0;
            this.field_f = 0.0;
            this.field_d = 0.0;
            return;
          }
          var9Lifetime1 = 1.0 / var9Lifetime1;
          this.field_k = this.field_k * var9Lifetime1;
          this.field_f = this.field_f * var9Lifetime1;
          this.field_c = this.field_c * var9Lifetime1;
          this.field_d = this.field_d * var9Lifetime1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_18_0 = var5;
          stackIn_18_1 = new StringBuilder().append("da.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(')').toString());
        }
    }

    final void writeFixedPointRotationMatrix(int[] param0, int param1) {
        double var3_double = 0.0;
        double var5 = 0.0;
        double var7 = 0.0;
        double var9 = 0.0;
        double var11 = 0.0;
        double var13 = 0.0;
        double var15 = 0.0;
        double var17 = 0.0;
        double var20 = 0.0;
        double var22 = 0.0;
        try {
          var3_double = this.field_k * this.field_k;
          var5 = this.field_f * this.field_k;
          var7 = this.field_c * this.field_k;
          var9 = this.field_k * this.field_d;
          var11 = this.field_f * this.field_f;
          var13 = this.field_c * this.field_f;
          var15 = this.field_f * this.field_d;
          int var19 = -87 % ((-38 - param1) / 58);
          var17 = this.field_c * this.field_c;
          var20 = this.field_c * this.field_d;
          var22 = this.field_d * this.field_d;
          param0[11] = (int)(65536.0 * (-var11 + (var22 + var3_double - var17)));
          param0[9] = (int)(65536.0 * (var7 + (var15 + var7 + var15)));
          param0[8] = (int)((var20 + (var5 + var20) + var5) * 65536.0);
          param0[4] = (int)((var9 + var13 + var13 + var9) * 65536.0);
          param0[7] = (int)((-var22 + (var17 + var3_double - var11)) * 65536.0);
          param0[3] = (int)(65536.0 * (var11 + var3_double - var22 - var17));
          param0[6] = (int)((-var9 + (var13 - var9) + var13) * 65536.0);
          param0[5] = (int)(65536.0 * (-var7 + var15 - var7 + var15));
          param0[10] = (int)((var20 + (-var5 + (-var5 + var20))) * 65536.0);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "da.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void writeRotationMatrix(byte param0, double[] param1) {
        double var3_double = this.field_k * this.field_k;
        double var5 = this.field_f * this.field_k;
        double var7 = this.field_c * this.field_k;
        double var9 = this.field_k * this.field_d;
        double var11 = this.field_f * this.field_f;
        double var13 = this.field_f * this.field_c;
        double var15 = this.field_f * this.field_d;
        double var17 = this.field_c * this.field_c;
        double var19 = this.field_d * this.field_c;
        double var21 = this.field_d * this.field_d;
        param1[3] = -var17 + (var3_double + var11 - var21);
        param1[5] = -var7 + (var15 - var7) + var15;
        param1[11] = -var11 + (var3_double + var21 - var17);
        param1[8] = var5 + (var19 + var5 + var19);
        param1[4] = var9 + (var13 + var9 + var13);
        param1[9] = var15 + (var7 + var15) + var7;
        param1[7] = var17 + var3_double - var11 - var21;
        if (param0 <= 19) {
          return;
        }
        try {
          param1[6] = var13 - var9 - var9 + var13;
          param1[10] = var19 + (-var5 + (-var5 + var19));
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "da.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void setFromAxisAngle(double param0, double param1, double param2, double param3, int param4) {
        param0 = param0 * 0.5;
        double var10 = Math.sin(param0);
        double var12 = Math.cos(param0);
        this.field_k = var12;
        if (param4 == 7) {
          this.field_d = param1 * var10;
          this.field_f = var10 * param2;
          this.field_c = var10 * param3;
          return;
        }
        field_a = (String) null;
        this.field_d = param1 * var10;
        this.field_f = var10 * param2;
        this.field_c = var10 * param3;
    }

    final void multiplyRotation(int param0, Quaternion param1) {
        double var9 = 0.0;
        double var3_double = -(param1.field_f * this.field_f) + this.field_k * param1.field_k - this.field_c * param1.field_c - this.field_d * param1.field_d;
        double var5 = -(this.field_c * param1.field_d) + (this.field_d * param1.field_c + (param1.field_f * this.field_k + this.field_f * param1.field_k));
        double var7 = this.field_k * param1.field_c + param1.field_k * this.field_c + param1.field_d * this.field_f - param1.field_f * this.field_d;
        this.field_d = param1.field_f * this.field_c + (param1.field_k * this.field_d + this.field_k * param1.field_d) - param1.field_c * this.field_f;
        this.field_k = var3_double;
        this.field_f = var5;
        this.field_c = var7;
        if (param0 > -6) {
          return;
        }
        try {
          var9 = 1.0 / Math.sqrt(this.field_c * this.field_c + (this.field_f * this.field_f + this.field_k * this.field_k) + this.field_d * this.field_d);
          this.field_d = this.field_d * var9;
          this.field_k = this.field_k * var9;
          this.field_c = this.field_c * var9;
          this.field_f = this.field_f * var9;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "da.J(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void resetRotation(int param0) {
        this.field_k = 1.0;
        this.field_d = (double)param0;
        this.field_f = 0.0;
        this.field_c = 0.0;
    }

    final static void playSpatialOneShot(int param0, int param1, PcmSample param2, boolean param3, TunnelEntity param4) {
        SpatialSoundSource var5 = null;
        try {
          var5 = new SpatialSoundSource(param4, param2, param1);
          var5.field_m = param0;
          var5.field_o = param3 ? true : false;
          var5.updateSpatialAudio(6466);
          var5.field_t = null;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "da.G(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    Quaternion() {
        this.field_k = 1.0;
    }

    Quaternion(Quaternion param0) {
        try {
          this.field_c = param0.field_c;
          this.field_k = param0.field_k;
          this.field_d = param0.field_d;
          this.field_f = param0.field_f;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "da.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = false;
        field_i = true;
        field_a = "Upgrade controls";
    }
}
