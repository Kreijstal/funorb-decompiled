/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CheckboxRenderer implements WidgetRenderer {
    private int field_b;
    private int field_e;
    private int field_n;
    private BitmapFont field_c;
    private int field_h;
    private int field_i;
    private int field_d;
    private int field_g;
    private int field_k;
    private int field_m;
    private int field_f;
    static EmailValidationError field_l;
    private int field_j;
    static String field_a;

    public final void paintWidget(int param0, int param1, int param2, boolean param3, UiWidget param4) {
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        CheckboxWidget var11 = null;
        try {
          if (param4 instanceof CheckboxWidget) {
            stackIn_3_0 = (UiWidget) (param4);
          } else {
            stackIn_3_0 = null;
          }
          var11 = (CheckboxWidget) (stackIn_3_0);
          if (var11 != null) {
            param3 = param3 & var11.field_x;
          }
          var7 = 5592405;
          SoftwareRasterizer.fillRectangle(param4.x + param2, param4.y + param1, param4.width, param4.height, this.field_d);
          if (param3) {
            var7 = 16777215;
          }
          var8 = param4.x + param2 + this.field_k;
          var9 = this.field_j + param4.y + param1;
          SoftwareRasterizer.drawRectangleShadow(var8, var9, this.field_i, this.field_e, 5592405);
          if (param0 <= 89) {
            return;
          }
          SoftwareRasterizer.fillRectangle(var8, var9, this.field_i, this.field_e, var7);
          if (var11.field_A) {
            SoftwareRasterizer.drawLine(var8, var9, var8 + this.field_i, this.field_e + var9, 1);
            SoftwareRasterizer.drawLine(this.field_i + var8, var9, var8, this.field_e + var9, 1);
          }
          if (null != this.field_c) {
            var10 = this.field_i + this.field_k + this.field_b;
            this.field_c.drawParagraph(param4.text, var10 + (param2 + param4.x), param4.y + (param1 + this.field_g), param4.width - var10 - this.field_b, -(this.field_b << 1) + param4.height, this.field_f, this.field_n, this.field_m, this.field_h, 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_18_0 = var6;
          stackIn_18_1 = new StringBuilder().append("oj.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    final static void addSubdividedMeshTriangle(int param0, short param1, int param2, boolean param3, boolean param4, int param5, int param6, short param7, int param8, Model param9) {
        int stackIn_6_0 = 0;
        int stackIn_9_0 = 0;
        int stackIn_12_0 = 0;
        RuntimeException stackIn_51_0 = null;
        StringBuilder stackIn_51_1 = null;
        String stackIn_52_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var10 = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26_int = 0;
        MeshRenderCache var26 = null;
        int var27 = 0;
        int var28 = 0;
        MeshGeometry var29 = null;
        MeshGeometry var30 = null;
        var28 = Torquing.field_u;
        try {
          var29 = param9.field_l;
          var30 = var29;
          var11 = var29.field_M[param5];
          if (!param4) {
            field_l = (EmailValidationError) null;
          }
          var12 = var29.field_M[param6];
          var13 = var29.field_M[param8];
          var14 = var29.field_B[param5];
          var15 = var29.field_B[param6];
          var16 = var29.field_B[param8];
          var17 = var29.field_E[param5];
          var18 = var29.field_E[param6];
          var19 = var29.field_E[param8];
          var20 = 40000;
          stackIn_6_0 = (var20 >= (-var18 + var17) * (-var18 + var17) + ((var11 - var12) * (var11 - var12) + (var14 - var15) * (-var15 + var14))) ? 0 : 1;
          var21 = stackIn_6_0;
          stackIn_9_0 = ((var15 - var16) * (-var16 + var15) + (-var13 + var12) * (-var13 + var12) + (-var19 + var18) * (-var19 + var18) <= var20) ? 0 : 1;
          var22 = stackIn_9_0;
          stackIn_12_0 = ((var13 - var11) * (var13 - var11) - (-((var16 - var14) * (var16 - var14)) - (-var17 + var19) * (-var17 + var19)) <= var20) ? 0 : 1;
          var23 = stackIn_12_0;
          if (!param3) {
            var23 = 0;
            var22 = 0;
            var21 = 0;
          }
          if (var21 == 0) {
            if (var22 == 0) {
              if (var23 != 0) {
                MeshVertexCapacitySupport.ensureMeshVertexCapacity(var30, -19729, 1);
                var24 = var30.findOrAddVertex((var13 + var11) / 2, (var16 + var14) / 2, (var17 + var19) / 2);
                CheckboxRenderer.addSubdividedMeshTriangle(param0, param1, param2, param3, true, param6, var24, param7, param5, param9);
                CheckboxRenderer.addSubdividedMeshTriangle(param0, param1, -param2 + 3, param3, true, param8, var24, param7, param6, param9);
              } else {
                var24 = -1;
                if ((2 & param0) != 0) {
                  WavePatternTextureOperation.ensureTextureTriangleCapacity(var30, 1, 0);
                  var25 = 415;
                  var26_int = 3680;
                  var27 = param2;
                  if (0 != var27) {
                    if (var27 != 1) {
                      if (2 != var27) {
                        if (var27 == 3) {
                          var24 = MeshTextureMappingSupport.findOrAddTextureTriangle(param6, param8, var26_int, var30, var26_int, var25, var25, param5, var26_int, 1, var26_int);
                        }
                      } else {
                        var24 = MeshTextureMappingSupport.findOrAddTextureTriangle(param6, param8, var25, var30, var26_int, var25, var26_int, param5, var26_int, 1, var25);
                      }
                    } else {
                      var24 = MeshTextureMappingSupport.findOrAddTextureTriangle(param6, param8, var26_int, var30, var25, var26_int, var25, param5, var25, 1, var26_int);
                    }
                  } else {
                    var24 = MeshTextureMappingSupport.findOrAddTextureTriangle(param6, param8, var25, var30, var25, var26_int, var26_int, param5, var25, 1, var25);
                  }
                }
                ReflectionCheckRequest.ensureMeshFaceCapacity(param9, -27226, 1);
                var25 = var30.addFace(param5, param6, param8, (byte)(param0 & 1), (byte)(var24 >> 24), param1, param7);
                var26 = param9.field_q;
                if (var26 != null) {
                  var26.field_q[var25] = (short)var24;
                  if (null != var26.field_u) {
                    var26.field_u[var25] = (byte)param2;
                  }
                }
              }
            } else {
              MeshVertexCapacitySupport.ensureMeshVertexCapacity(var30, -19729, 1);
              var24 = var30.findOrAddVertex((var12 + var13) / 2, (var16 + var15) / 2, (var18 + var19) / 2);
              if (var23 != 0) {
                MeshVertexCapacitySupport.ensureMeshVertexCapacity(var30, -19729, 1);
                var25 = var30.findOrAddVertex((var13 + var11) / 2, (var16 + var14) / 2, (var17 + var19) / 2);
                CheckboxRenderer.addSubdividedMeshTriangle(param0, param1, param2, param3, true, var25, var24, param7, param8, param9);
                DefaultTextWidgetRenderer.addSubdividedMeshQuad(param6, 5265, var24, var25, param5, param9, param7, param1, param0);
              } else {
                CheckboxRenderer.addSubdividedMeshTriangle(param0, param1, param2, param3, true, param5, param6, param7, var24, param9);
                CheckboxRenderer.addSubdividedMeshTriangle(param0, param1, -param2 + 3, param3, param4, param5, var24, param7, param8, param9);
              }
            }
          } else {
            MeshVertexCapacitySupport.ensureMeshVertexCapacity(var30, -19729, 1);
            var24 = var30.findOrAddVertex((var12 + var11) / 2, (var15 + var14) / 2, (var17 + var18) / 2);
            if (var22 == 0) {
              if (var23 == 0) {
                CheckboxRenderer.addSubdividedMeshTriangle(param0, param1, param2, param3, true, param5, var24, param7, param8, param9);
                CheckboxRenderer.addSubdividedMeshTriangle(param0, param1, -param2 + 3, param3, true, var24, param6, param7, param8, param9);
              } else {
                MeshVertexCapacitySupport.ensureMeshVertexCapacity(var30, -19729, 1);
                var25 = var30.findOrAddVertex((var11 + var13) / 2, (var14 + var16) / 2, (var17 + var19) / 2);
                CheckboxRenderer.addSubdividedMeshTriangle(param0, param1, param2, param3, true, param5, var24, param7, var25, param9);
                DefaultTextWidgetRenderer.addSubdividedMeshQuad(var25, 5265, var24, param6, param8, param9, param7, param1, param0);
              }
            } else {
              MeshVertexCapacitySupport.ensureMeshVertexCapacity(var30, -19729, 1);
              var25 = var30.findOrAddVertex((var13 + var12) / 2, (var15 + var16) / 2, (var19 + var18) / 2);
              if (var23 == 0) {
                CheckboxRenderer.addSubdividedMeshTriangle(param0, param1, param2, param3, true, var24, param6, param7, var25, param9);
                DefaultTextWidgetRenderer.addSubdividedMeshQuad(var24, 5265, var25, param8, param5, param9, param7, param1, param0);
              } else {
                MeshVertexCapacitySupport.ensureMeshVertexCapacity(var30, -19729, 1);
                var26_int = var30.findOrAddVertex((var13 + var11) / 2, (var16 + var14) / 2, (var17 + var19) / 2);
                CheckboxRenderer.addSubdividedMeshTriangle(param0, param1, param2, param3, param4, param5, var24, param7, var26_int, param9);
                CheckboxRenderer.addSubdividedMeshTriangle(param0, param1, param2, param3, true, var24, param6, param7, var25, param9);
                CheckboxRenderer.addSubdividedMeshTriangle(param0, param1, param2, param3, true, var25, param8, param7, var26_int, param9);
                CheckboxRenderer.addSubdividedMeshTriangle(param0, param1, 3 - param2, param3, param4, var25, var26_int, param7, var24, param9);
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10 = decompiledCaughtException;
          stackIn_51_0 = var10;
          stackIn_51_1 = new StringBuilder().append("oj.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',');
          if (param9 == null) {
            stackIn_52_2 = "null";
          } else {
            stackIn_52_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_51_0), ((StringBuilder) (Object) stackIn_51_1).append(stackIn_52_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 1) {
          field_a = (String) null;
        }
        field_l = null;
    }

    CheckboxRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        this.field_m = 1;
        this.field_h = 1;
        try {
          this.field_n = param4;
          this.field_f = param3;
          this.field_e = param7;
          this.field_j = param6;
          this.field_d = param9;
          this.field_i = param8;
          this.field_g = param2;
          this.field_k = param5;
          this.field_c = param0;
          this.field_b = param1;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "oj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ')');
        }
    }

    static {
        field_l = new EmailValidationError();
        field_a = "Please enter your age in years";
    }
}
