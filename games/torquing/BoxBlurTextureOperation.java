/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BoxBlurTextureOperation extends TextureOperation {
    private int field_u;
    private int field_s;
    static String field_t;

    final int[][] getColorRow(int param0, int param1) {
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int[][][] var38 = null;
        int[][][] var30 = null;
        int[][][] var8 = null;
        int var9_int = 0;
        int[][] var46 = null;
        int[][] var50 = null;
        int[] var47 = null;
        int[] var48 = null;
        int[] var49 = null;
        int var18_int = 0;
        int var19_int = 0;
        int[] var18 = null;
        int[] var19 = null;
        int[] var20 = null;
        int var21 = 0;
        int var22 = 0;
        int[] var9 = null;
        int[] var10 = null;
        int[] var11 = null;
        int var15 = 0;
        int var16 = 0;
        int[][] var51 = null;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var23 = Torquing.field_u;
        int var22Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        int var14Lifetime1;
        if (param0 != -29116) {
          return (int[][]) null;
        }
        int[][] var37 = this.field_r.getRow(15142, param1);
        int[][] var29 = var37;
        int[][] var3 = var29;
        if (this.field_r.field_b) {
          var4 = this.field_u + this.field_u + 1;
          var5 = 65536 / var4;
          var6 = this.field_s + this.field_s + 1;
          var7 = 65536 / var6;
          var38 = new int[var4][][];
          var30 = var38;
          var8 = var30;
          for (var9_int = param1 - this.field_u; var9_int <= param1 + this.field_u; var9_int++) {
            var46 = this.getColorInputRow(24066, NameSuggestionsPanel.field_I & var9_int, 0);
            var50 = new int[3][AccountValidationSupport.field_c];
            var12 = 0;
            var13 = 0;
            var14 = 0;
            var47 = var46[0];
            var48 = var46[1];
            var49 = var46[2];
            for (var18_int = -this.field_s; var18_int <= this.field_s; var18_int++) {
              var19_int = SingleChildWidgetContainer.field_A & var18_int;
              var12 = var12 + var47[var19_int];
              var13 = var13 + var48[var19_int];
              var14 = var14 + var49[var19_int];
            }
            var18 = var50[0];
            var19 = var50[1];
            var20 = var50[2];
            var21 = 0;
            while (AccountValidationSupport.field_c > var21) {
              var18[var21] = var7 * var12 >> 16;
              var19[var21] = var7 * var13 >> 16;
              var20[var21] = var14 * var7 >> 16;
              var22 = SingleChildWidgetContainer.field_A & var21 - this.field_s;
              var13 = var13 - var48[var22];
              var21++;
              var14 = var14 - var49[var22];
              var12 = var12 - var47[var22];
              var22Lifetime1 = this.field_s + var21 & SingleChildWidgetContainer.field_A;
              var12 = var12 + var47[var22Lifetime1];
              var13 = var13 + var48[var22Lifetime1];
              var14 = var14 + var49[var22Lifetime1];
            }
            var8[-param1 + this.field_u + var9_int] = var50;
          }
          var9 = var37[0];
          var10 = var37[1];
          var11 = var37[2];
          for (var12Lifetime1 = 0; AccountValidationSupport.field_c > var12Lifetime1; var12Lifetime1++) {
            var13Lifetime1 = 0;
            var14Lifetime1 = 0;
            var15 = 0;
            for (var16 = 0; var4 > var16; var16++) {
              var51 = var38[var16];
              var14Lifetime1 = var14Lifetime1 + var51[1][var12Lifetime1];
              var15 = var15 + var51[2][var12Lifetime1];
              var13Lifetime1 = var13Lifetime1 + var51[0][var12Lifetime1];
            }
            var9[var12Lifetime1] = var5 * var13Lifetime1 >> 16;
            var10[var12Lifetime1] = var5 * var14Lifetime1 >> 16;
            var11[var12Lifetime1] = var15 * var5 >> 16;
          }
        }
        return var3;
    }

    final int[] getMonochromeRow(byte param0, int param1) {
        int var11 = 0;
        int[] var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int[][] var8;
        int var9;
        int var10;
        int[] var10_ref_int__;
        int[] var11_ref_int__;
        int var12;
        int var13;
        int var14;
        int var15;
        int[] var16;
        int[][] var17;
        int[] var18;
        int[][] var19;
        int var9Lifetime1;
        int var13Lifetime1;
        var14 = Torquing.field_u;
        var3 = this.field_l.getRow(param1, 25657);
        if (param0 < 86) {
          return (int[]) null;
        }
        if (this.field_l.field_b) {
          var4 = 1 + this.field_u + this.field_u;
          var5 = 65536 / var4;
          var6 = 1 + (this.field_s + this.field_s);
          var7 = 65536 / var6;
          var19 = new int[var4][];
          var17 = var19;
          var8 = var17;
          for (var9 = -this.field_u + param1; this.field_u + param1 >= var9; var9++) {
            var10_ref_int__ = this.getMonochromeInputRow(0, 0, NameSuggestionsPanel.field_I & var9);
            var18 = new int[AccountValidationSupport.field_c];
            var16 = var18;
            var11_ref_int__ = var16;
            var12 = 0;
            for (var13 = -this.field_s; this.field_s >= var13; var13++) {
              var12 = var12 + var10_ref_int__[SingleChildWidgetContainer.field_A & var13];
            }
            var15 = 0;
            var13Lifetime1 = var15;
            while (AccountValidationSupport.field_c > var15) {
              var11_ref_int__[var15] = var7 * var12 >> 16;
              var12 = var12 - var10_ref_int__[-this.field_s + var15 & SingleChildWidgetContainer.field_A];
              var15++;
              var12 = var12 + var10_ref_int__[this.field_s + var15 & SingleChildWidgetContainer.field_A];
            }
            var8[var9 + this.field_u - param1] = var18;
          }
          for (var9Lifetime1 = 0; var9Lifetime1 < AccountValidationSupport.field_c; var9Lifetime1++) {
            var10 = 0;
            for (var11 = 0; var4 > var11; var11++) {
              var10 = var10 + var19[var11][var9Lifetime1];
            }
            var3[var9Lifetime1] = var5 * var10 >> 16;
          }
        }
        return var3;
    }

    public static void clearPreviousButtonLabel(int param0) {
        if (param0 != -445141584) {
          BoxBlurTextureOperation.drawHalfAlphaFlatTriangle(-70, 86, 23, -112, 121, 125, -7, -25);
        }
        field_t = null;
    }

    public BoxBlurTextureOperation() {
        super(1, false);
        this.field_u = 1;
        this.field_s = 1;
    }

    final static void drawHalfAlphaFlatTriangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int var9;
        var9 = Torquing.field_u;
        if (param2 > -69) {
          field_t = (String) null;
        }
        if (param3 < param6) {
          if (param6 < param5) {
            EditableTextField.rasterizeHalfAlphaFlatTriangle(param0, param5, param1, param3, param4, param6, SoftwareRasterizer.field_e, param7, (byte) 122);
          } else {
            if (param5 > param3) {
              EditableTextField.rasterizeHalfAlphaFlatTriangle(param0, param6, param1, param3, param7, param5, SoftwareRasterizer.field_e, param4, (byte) 126);
            } else {
              EditableTextField.rasterizeHalfAlphaFlatTriangle(param7, param6, param1, param5, param0, param3, SoftwareRasterizer.field_e, param4, (byte) 126);
            }
          }
        } else {
          if (param5 <= param3) {
            if (param6 < param5) {
              EditableTextField.rasterizeHalfAlphaFlatTriangle(param4, param3, param1, param6, param7, param5, SoftwareRasterizer.field_e, param0, (byte) 122);
            } else {
              EditableTextField.rasterizeHalfAlphaFlatTriangle(param7, param3, param1, param5, param4, param6, SoftwareRasterizer.field_e, param0, (byte) 116);
            }
          } else {
            EditableTextField.rasterizeHalfAlphaFlatTriangle(param4, param5, param1, param6, param0, param3, SoftwareRasterizer.field_e, param7, (byte) 119);
          }
        }
    }

    final void decodeParameter(PacketBuffer param0, int param1, int param2) {
        int var4_int = 0;
        int var5 = 0;
        boolean stackIn_13_1 = false;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var5 = Torquing.field_u;
        try {
          if (param1 != 35) {
            return;
          }
          var4_int = param2;
          if (0 == var4_int) {
            this.field_s = param0.readUnsignedByte((byte) -101);
          } else {
            if (var4_int != 1) {
              if (var4_int == 2) {
                stackIn_13_1 = (param0.readUnsignedByte((byte) -101) == 1);
                this.field_p = stackIn_13_1;
              }
            } else {
              this.field_u = param0.readUnsignedByte((byte) -101);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_17_0 = var4;
          stackIn_17_1 = new StringBuilder().append("te.H(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    static {
        Runtime.getRuntime();
        field_t = "Previous";
    }
}
