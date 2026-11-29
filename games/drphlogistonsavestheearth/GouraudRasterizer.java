/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GouraudRasterizer {
    static RgbSprite field_b;
    static MutableModelMesh[] field_c;
    static String field_a;
    static int field_d;
    static IndexedSprite[] field_e;

    final static void rasterizeHalfBlendedGradientTriangle(int param0, int param1, int param2, int param3, int param4, int[] param5, int param6, int param7, int param8, int param9, int param10, int param11, int param12, int param13, int param14, byte param15, int param16) {
        int var17_int = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        int var29 = 0;
        int var30 = 0;
        int var31 = 0;
        int var32 = 0;
        int var34 = 0;
        int var35 = 0;
        int var42 = 0;
        RuntimeException stackIn_79_0 = null;
        StringBuilder stackIn_79_1 = null;
        String stackIn_80_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var17 = null;
        int var33 = 0;
        int var36 = 0;
        int var37 = 0;
        int var38 = 0;
        int var39 = 0;
        int var40 = 0;
        int var41 = 0;
        int var35Lifetime1;
        int var36Lifetime1;
        int var37Lifetime1;
        int var38Lifetime1;
        int var39Lifetime1;
        int var40Lifetime1;
        int var36Lifetime2;
        int var36Lifetime3;
        int var37Lifetime2;
        int var38Lifetime2;
        int var39Lifetime2;
        int var40Lifetime2;
        var42 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (0 <= param11 &&
            param16 < RasterProjectionViewport.field_h) {
            if (param3 < 0 &&
              param12 < 0 &&
              param14 < 0) {
              return;
            }
            if (RasterProjectionViewport.field_f <= param3 &&
              param12 >= RasterProjectionViewport.field_f &&
              param14 >= RasterProjectionViewport.field_f) {
              return;
            }
            if (param15 > -23) {
              return;
            }
            var34 = -param16 + param11;
            if (param8 != param16) {
              var18 = param3 << 16;
              var17_int = param3 << 16;
              var30 = param7 << 16;
              var29 = param7 << 16;
              var26 = param4 << 16;
              var25 = param4 << 16;
              var22 = param9 << 16;
              var21 = param9 << 16;
              var35 = param8 - param16;
              var19 = (param12 - param3 << 16) / var35;
              var20 = (param14 - param3 << 16) / var34;
              if (var20 <= var19) {
                var23 = (-param9 + param1 << 16) / var34;
                var27 = (-param4 + param13 << 16) / var34;
                var24 = (-param9 + param2 << 16) / var35;
                var31 = (param6 - param7 << 16) / var34;
                var32 = (-param7 + param10 << 16) / var35;
                var36 = var19;
                var19 = var20;
                var20 = var36;
                var33 = 1;
                var28 = (param0 - param4 << 16) / var35;
              } else {
                var24 = (param1 - param9 << 16) / var34;
                var23 = (-param9 + param2 << 16) / var35;
                var32 = (-param7 + param6 << 16) / var34;
                var31 = (-param7 + param10 << 16) / var35;
                var27 = (-param4 + param0 << 16) / var35;
                var28 = (param13 - param4 << 16) / var34;
                var33 = 0;
              }
              boolean decompiledFrameRemainder0 = true;
              if (param16 < 0) {
                if (param8 < 0) {
                  param16 = param8 - param16;
                  var17_int = var17_int + param16 * var19;
                  var25 = var25 + param16 * var27;
                  var29 = var29 + param16 * var31;
                  var21 = var21 + param16 * var23;
                  var22 = var22 + var24 * param16;
                  var18 = var18 + param16 * var20;
                  var26 = var26 + param16 * var28;
                  var30 = var30 + var32 * param16;
                  param16 = param8;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  param16 = -param16;
                  var29 = var29 + param16 * var31;
                  var22 = var22 + param16 * var24;
                  var17_int = var17_int + var19 * param16;
                  var21 = var21 + var23 * param16;
                  var25 = var25 + param16 * var27;
                  var26 = var26 + param16 * var28;
                  var30 = var30 + param16 * var32;
                  var18 = var18 + param16 * var20;
                  param16 = 0;
                }
              }
              if (decompiledFrameRemainder0) {
                var36Lifetime2 = RasterProjectionViewport.field_g[param16];
                while (param8 > param16) {
                  var37 = var17_int >> 16;
                  if (RasterProjectionViewport.field_f > var37) {
                    var38 = (var18 >> 16) - (var17_int >> 16);
                    if (var38 != 0) {
                      var39 = (var22 - var21) / var38;
                      var40 = (var26 - var25) / var38;
                      var41 = (var30 - var29) / var38;
                      if (var37 + var38 >= RasterProjectionViewport.field_f) {
                        var38 = -1 + (-var37 + RasterProjectionViewport.field_f);
                      }
                      if (var37 >= 0) {
                        TrackedSoundEffect.drawGouraudSpanHalfBlend(var39, var37 + var36Lifetime2, var38, var25, param5, var40, (byte) -104, var29, var21, var41);
                      } else {
                        TrackedSoundEffect.drawGouraudSpanHalfBlend(var39, var36Lifetime2, var37 + var38, var25 - var37 * var40, param5, var40, (byte) 109, -(var41 * var37) + var29, -(var37 * var39) + var21, var41);
                      }
                    } else {
                      if (0 <= var37 &&
                        RasterProjectionViewport.field_f > var37) {
                        TrackedSoundEffect.drawGouraudSpanHalfBlend(0, var37 + var36Lifetime2, var38, var25, param5, 0, (byte) -128, var29, var21, 0);
                      }
                    }
                  }
                  param16++;
                  if (RasterProjectionViewport.field_h <= param16) {
                    return;
                  }
                  var30 = var30 + var32;
                  var26 = var26 + var28;
                  var17_int = var17_int + var19;
                  var18 = var18 + var20;
                  var25 = var25 + var27;
                  var21 = var21 + var23;
                  var36Lifetime2 = var36Lifetime2 + SoftwareRasterizer.field_k;
                  var29 = var29 + var31;
                  var22 = var22 + var24;
                }
              }
              var36Lifetime3 = -param8 + param11;
              if (var36Lifetime3 == 0) {
                var20 = 0;
                var31 = 0;
                var27 = 0;
                var23 = 0;
                var32 = 0;
                var19 = 0;
                var24 = 0;
                var28 = 0;
              } else {
                var37Lifetime2 = param14 << 16;
                var38Lifetime2 = param1 << 16;
                var39Lifetime2 = param13 << 16;
                if (var33 == 0) {
                  var21 = param2 << 16;
                  var29 = param10 << 16;
                  var17_int = param12 << 16;
                  var25 = param0 << 16;
                } else {
                  var26 = param0 << 16;
                  var22 = param2 << 16;
                  var18 = param12 << 16;
                  var30 = param10 << 16;
                }
                var40Lifetime2 = param6 << 16;
                var20 = (var37Lifetime2 - var18) / var36Lifetime3;
                var23 = (-var21 + var38Lifetime2) / var36Lifetime3;
                var27 = (-var25 + var39Lifetime2) / var36Lifetime3;
                var24 = (var38Lifetime2 - var22) / var36Lifetime3;
                var32 = (var40Lifetime2 - var30) / var36Lifetime3;
                var19 = (-var17_int + var37Lifetime2) / var36Lifetime3;
                var28 = (-var26 + var39Lifetime2) / var36Lifetime3;
                var31 = (var40Lifetime2 - var29) / var36Lifetime3;
              }
            } else {
              if (param11 == param16) {
                var24 = 0;
                var22 = param2;
                var18 = param12 << 16;
                var19 = 0;
                var26 = param0;
                var23 = 0;
                var30 = param10;
                var32 = 0;
                var20 = 0;
                var28 = 0;
                var31 = 0;
                var21 = param9;
                var27 = 0;
                var17_int = param3 << 16;
                var29 = param7;
                var25 = param4;
              } else {
                var35 = -param8 + param11;
                if (param3 >= param12) {
                  var32 = (-param7 + param6 << 16) / var34;
                  var19 = (param14 - param12 << 16) / var35;
                  var18 = param3 << 16;
                  var29 = param10 << 16;
                  var23 = (-param2 + param1 << 16) / var35;
                  var24 = (-param9 + param1 << 16) / var34;
                  var21 = param2 << 16;
                  var25 = param0 << 16;
                  var20 = (param14 - param3 << 16) / var34;
                  var22 = param9 << 16;
                  var31 = (-param10 + param6 << 16) / var35;
                  var30 = param7 << 16;
                  var28 = (param13 - param4 << 16) / var34;
                  var17_int = param12 << 16;
                  var26 = param4 << 16;
                  var27 = (-param0 + param13 << 16) / var35;
                } else {
                  var20 = (-param12 + param14 << 16) / var35;
                  var25 = param4 << 16;
                  var29 = param7 << 16;
                  var27 = (-param4 + param13 << 16) / var34;
                  var30 = param10 << 16;
                  var17_int = param3 << 16;
                  var28 = (param13 - param0 << 16) / var35;
                  var18 = param12 << 16;
                  var19 = (param14 - param3 << 16) / var34;
                  var22 = param2 << 16;
                  var21 = param9 << 16;
                  var32 = (-param10 + param6 << 16) / var35;
                  var24 = (param1 - param2 << 16) / var35;
                  var31 = (-param7 + param6 << 16) / var34;
                  var26 = param0 << 16;
                  var23 = (-param9 + param1 << 16) / var34;
                }
              }
              if (0 > param16) {
                param16 = Math.min(-param16, param8 - param16);
                var25 = var25 + param16 * var27;
                var17_int = var17_int + var19 * param16;
                var29 = var29 + var31 * param16;
                var26 = var26 + param16 * var28;
                var30 = var30 + param16 * var32;
                var18 = var18 + param16 * var20;
                var21 = var21 + var23 * param16;
                var22 = var22 + param16 * var24;
                param16 = 0;
              }
              var33 = 0;
            }
            if (0 > param16) {
              param16 = -param16;
              var17_int = var17_int + param16 * var19;
              var21 = var21 + var23 * param16;
              var29 = var29 + param16 * var31;
              var26 = var26 + var28 * param16;
              var22 = var22 + param16 * var24;
              var18 = var18 + param16 * var20;
              var30 = var30 + var32 * param16;
              var25 = var25 + param16 * var27;
              param16 = 0;
            }
            var35Lifetime1 = RasterProjectionViewport.field_g[param16];
            while (param16 < param11) {
              var36Lifetime1 = var17_int >> 16;
              if (var36Lifetime1 < RasterProjectionViewport.field_f) {
                var37Lifetime1 = -(var17_int >> 16) + (var18 >> 16);
                if (var37Lifetime1 == 0) {
                  if (0 <= var36Lifetime1 &&
                    var36Lifetime1 < RasterProjectionViewport.field_f) {
                    TrackedSoundEffect.drawGouraudSpanHalfBlend(0, var36Lifetime1 + var35Lifetime1, var37Lifetime1, var25, param5, 0, (byte) 104, var29, var21, 0);
                  }
                } else {
                  var38Lifetime1 = (-var21 + var22) / var37Lifetime1;
                  var39Lifetime1 = (var26 - var25) / var37Lifetime1;
                  var40Lifetime1 = (var30 - var29) / var37Lifetime1;
                  if (RasterProjectionViewport.field_f <= var36Lifetime1 + var37Lifetime1) {
                    var37Lifetime1 = -1 + (RasterProjectionViewport.field_f - var36Lifetime1);
                  }
                  if (var36Lifetime1 >= 0) {
                    TrackedSoundEffect.drawGouraudSpanHalfBlend(var38Lifetime1, var36Lifetime1 + var35Lifetime1, var37Lifetime1, var25, param5, var39Lifetime1, (byte) 115, var29, var21, var40Lifetime1);
                  } else {
                    TrackedSoundEffect.drawGouraudSpanHalfBlend(var38Lifetime1, var35Lifetime1, var37Lifetime1 + var36Lifetime1, -(var39Lifetime1 * var36Lifetime1) + var25, param5, var39Lifetime1, (byte) -104, -(var36Lifetime1 * var40Lifetime1) + var29, var21 - var36Lifetime1 * var38Lifetime1, var40Lifetime1);
                  }
                }
              }
              param16++;
              if (RasterProjectionViewport.field_h <= param16) {
                return;
              }
              var21 = var21 + var23;
              var30 = var30 + var32;
              var22 = var22 + var24;
              var29 = var29 + var31;
              var35Lifetime1 = var35Lifetime1 + SoftwareRasterizer.field_k;
              var18 = var18 + var20;
              var26 = var26 + var28;
              var17_int = var17_int + var19;
              var25 = var25 + var27;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var17 = decompiledCaughtException;
          stackIn_79_0 = var17;
          stackIn_79_1 = new StringBuilder().append("r.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_80_2 = "null";
          } else {
            stackIn_80_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_79_0), ((StringBuilder) (Object) stackIn_79_1).append(stackIn_80_2).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(',').append(param12).append(',').append(param13).append(',').append(param14).append(',').append(param15).append(',').append(param16).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_e = null;
        int var1 = -27 % ((param0 - 82) / 38);
        field_c = null;
        field_b = null;
    }

    static {
        field_a = "Loading music";
    }
}
